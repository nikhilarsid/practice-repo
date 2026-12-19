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
    void frozenSpend() throws Exception {
        long id = open("cards","Fuel",800);
        change("cards",id,"freeze",0)
            .andExpect(status().isOk());
        change("cards",id,"charge",100)
            .andExpect(status().isConflict());
        read(ana,"me")
            .andExpect(jsonPath("$.cents").value(10000));
    }

    @Test
    void cardAllowance() throws Exception {
        long id = open("cards","Daily",700);
        change("cards",id,"charge",100)
            .andExpect(jsonPath("$.cents").value(600));
        read(ana,"me")
            .andExpect(jsonPath("$.cents").value(9900));
    }

    @Test
    void cardCeiling() throws Exception {
        create("cards","Travel",5000)
            .andExpect(status().isCreated());
        create("cards","Other",5001)
            .andExpect(status().isBadRequest());
    }

    @Test
    void lostCredit() throws Exception {
        pay("ben",350,"food")
            .andExpect(status().isCreated());
        read(ben,"me")
            .andExpect(jsonPath("$.cents").value(10350));
        read(ana,"me")
            .andExpect(jsonPath("$.cents").value(9650));
    }

    @Test
    void thawCard() throws Exception {
        long id = open("cards","Transit",300);
        change("cards",id,"freeze",0)
            .andExpect(status().isOk());
        change("cards",id,"thaw",0)
            .andExpect(jsonPath("$.state").value("READY"));
        change("cards",id,"charge",10)
            .andExpect(status().isOk());
    }

    @Test
    void extraCard() throws Exception {
        open("cards","Work",100);
        open("cards","Trip",200);
        create("cards","Food",50)
            .andExpect(status().isConflict());
    }
}
