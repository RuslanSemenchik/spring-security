package de.ait.training.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc

public class PersonalControllerIT  {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("Публичный api доступен для всех")
     void testPublicEndpointSchouldBeOpenForAll () throws Exception {
        mockMvc.perform(get("/api/public/hello"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("публичный")));

    }
    @Test
    @DisplayName("Попытка доступа без логина")
    void testUserEndpointWithoutAuth () throws Exception {
        mockMvc.perform(get("/api/user/hello"))
                .andExpect(status().isUnauthorized());

    }

    @Test
    @DisplayName("Логин как user")
    void testUserEndpointWithAuth () throws Exception {
        mockMvc.perform(get("/api/user/hello")
                .with(httpBasic("user", "password")))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("USER")));
    }

}
