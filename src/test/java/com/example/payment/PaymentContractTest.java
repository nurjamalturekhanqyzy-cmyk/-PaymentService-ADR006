package com.example.payment;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
class PaymentContractTest {
    @Autowired MockMvc mvc;
    @Test void paid() throws Exception {
        mvc.perform(post("/payments").contentType("application/json").content("{\"orderId\":1,\"amount\":10000}"))
          .andExpect(status().isCreated()).andExpect(jsonPath("$.orderId").value(1)).andExpect(jsonPath("$.status").value("PAID"));
        for(String version : new String[]{"v1","v2"}) mvc.perform(get("/api/"+version+"/payments/1")).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("PAID"));
    }
    @Test void declined() throws Exception {
        mvc.perform(post("/payments").contentType("application/json").content("{\"orderId\":2,\"amount\":10001}"))
          .andExpect(status().isCreated()).andExpect(jsonPath("$.status").value("DECLINED"));
    }
    @Test void invalid() throws Exception {
        mvc.perform(post("/payments").contentType("application/json").content("{\"orderId\":3,\"amount\":-1}" )).andExpect(status().isBadRequest());
    }
    @Test void missing() throws Exception { mvc.perform(get("/payments/999")).andExpect(status().isNotFound()); }
}
