package com.example.frankenstein.security;

import com.example.frankenstein.config.jwt.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.http.MediaType.APPLICATION_JSON;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JwtUtil jwtUtil;

    @Test
    void deleteSemAutenticacao_retorna401() throws Exception {
        mockMvc.perform(delete("/authors/999"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void deleteComTokenUsuarioComum_retorna403() throws Exception {
        String token = jwtUtil.generateToken("user", "ROLE_USER");

        mockMvc.perform(delete("/authors/999")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }

    @Test
    void deleteComTokenAdmin_naoRetorna401Nem403() throws Exception {
        String token = jwtUtil.generateToken("admin", "ROLE_ADMIN");

        mockMvc.perform(delete("/authors/999")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().is2xxSuccessful());
    }

    @Test
    void login_comCredenciaisValidas_retornaToken() throws Exception {
        mockMvc.perform(post("/auth/login")
                        .contentType(APPLICATION_JSON)
                        .content("{\"username\":\"admin\",\"password\":\"admin123\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty());
    }
}
