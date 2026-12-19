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
    void residualSavings() throws Exception {
        long id = open("pockets","Books",150);
        change("pockets",id,"close",0)
            .andExpect(jsonPath("$.cents").value(0));
        read(ana,"me")
            .andExpect(jsonPath("$.cents").value(10000));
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
    void emptyPocket() throws Exception {
        open("pockets","Trip",0);
        create("pockets","Debt",-1)
            .andExpect(status().isBadRequest());
    }

    @Test
    void openingDeposit() throws Exception {
        open("pockets","Rent",200);
        read(ana,"me")
            .andExpect(jsonPath("$.cents").value(9800));
        read(ana,"pockets")
            .andExpect(jsonPath("$[0].cents").value(200));
    }

    @Test
    void addSavings() throws Exception {
        long id = open("pockets","Gym",60);
        change("pockets",id,"deposit",20)
            .andExpect(status().isOk());
        read(ana,"pockets")
            .andExpect(jsonPath("$[0].cents").value(80));
    }

    @Test
    void drainPocket() throws Exception {
        long id = open("pockets","Trip",80);
        change("pockets",id,"withdraw",80)
            .andExpect(jsonPath("$.cents").value(0));
        change("pockets",id,"withdraw",1)
            .andExpect(status().isConflict());
    }
}
