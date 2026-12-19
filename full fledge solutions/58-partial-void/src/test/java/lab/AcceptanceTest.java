package lab;

import com.fasterxml.jackson.databind.*;
import lab.config.SampleData;
import lab.repository.*;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.*;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Map;

@SpringBootTest
@AutoConfigureMockMvc(printOnlyOnFailure = false, print = org.springframework.boot.test.autoconfigure.web.servlet.MockMvcPrint.NONE)
class AcceptanceTest {
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper json;
    @Autowired Wallets wallets;
    @Autowired Journal journal;
    @Autowired Entries entries;
    @Autowired SampleData fixtures;
    String ana, ben, ops;
    static final String WINDOW = "?from=2026-01-01&to=2026-01-31";

    @BeforeEach
    void reset() throws Exception {
        entries.deleteAllInBatch();
        journal.deleteAllInBatch();
        wallets.deleteAllInBatch();
        fixtures.run();
        ana = login("ana");
        ben = login("ben");
        ops = login("ops");
    }

    ResultActions session(String user) throws Exception {
        return mvc.perform(post("/api/session").contentType("application/json")
            .content(json.writeValueAsString(Map.of("email",user+"@lab.test","password","harbor-demo"))));
    }

    String login(String user) throws Exception {
        var result = session(user).andExpect(status().isOk()).andReturn();
        return "Bearer " + json.readTree(result.getResponse().getContentAsString()).get("token").asText();
    }

    ResultActions call(String token, MockHttpServletRequestBuilder request) throws Exception {
        return mvc.perform(request.header("Authorization", token).accept("application/json"));
    }

    ResultActions read(String token, String route) throws Exception {
        return call(token, get("/api/" + route));
    }

    ResultActions send(String token, String route, Object body) throws Exception {
        return call(token, post("/api/" + route).contentType("application/json")
                .content(json.writeValueAsString(body)));
    }

    ResultActions pay(String to, long cents, String key) throws Exception {
        return send(ana, "payments", Map.of("to",to,"cents",cents,"reference",key));
    }

    ResultActions create(String kind, String label, long amount) throws Exception {
        return send(ana, kind, Map.of("label", label, "cents", amount));
    }

    long open(String kind, String label, long amount) throws Exception {
        var result = create(kind,label,amount).andExpect(status().isCreated()).andReturn();
        return json.readTree(result.getResponse().getContentAsString()).get("id").asLong();
    }

    ResultActions change(String kind, long id, String action, long amount) throws Exception {
        return call(ana,post("/api/"+kind+"/"+id+"/"+action).param("cents", Long.toString(amount)));
    }

    void archive() throws Exception {
        call(ops,delete("/api/staff/wallets/cy")).andExpect(status().isOk())
            .andExpect(jsonPath("$.archived").value(true)).andExpect(jsonPath("$.archivedAt").isNotEmpty());
    }

    ResultActions summary() throws Exception {
        return read(ana,"summary"+WINDOW).andExpect(status().isOk());
    }

    @Test
    void emptyInvoice() throws Exception {
        create("invoices","INV1",0)
            .andExpect(status().isBadRequest());
        open("invoices","INV2",1);
    }

    @Test
    void partialVoid() throws Exception {
        long id = open("invoices","P",90);
        change("invoices",id,"collect",20)
            .andExpect(status().isOk());
        change("invoices",id,"void",0)
            .andExpect(status().isConflict());
    }

    @Test
    void remainingInvoice() throws Exception {
        long id = open("invoices","B",500);
        change("invoices",id,"collect",120)
            .andExpect(jsonPath("$.cents").value(380))
            .andExpect(jsonPath("$.state").value("PARTIAL"));
        change("invoices",id,"collect",381)
            .andExpect(status().isBadRequest());
    }

    @Test
    void finalSettlement() throws Exception {
        long id = open("invoices","C",200);
        change("invoices",id,"collect",200)
            .andExpect(jsonPath("$.state").value("PAID"));
        change("invoices",id,"collect",1)
            .andExpect(status().isConflict());
    }

    @Test
    void operatorLockout() throws Exception {
        call(ops,delete("/api/staff/wallets/ops"))
            .andExpect(status().isConflict());
        read(ops,"me")
            .andExpect(status().isOk());
    }

    @Test
    void voidedCollection() throws Exception {
        long id = open("invoices","A",80);
        change("invoices",id,"void",0)
            .andExpect(status().isOk());
        change("invoices",id,"collect",15)
            .andExpect(status().isConflict());
    }
}
