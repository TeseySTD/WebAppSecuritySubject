package edu.skoreiko.simplewebapp;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.http.MediaType;

import static edu.skoreiko.simplewebapp.book.BookRestController.basePath;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * @author Rout
 * @version 1.0.0
 * @project SimpleWebApp
 * @class AccessTests
 * @since 08.11.2025 - 15.43
 */

@SpringBootTest
@ExtendWith(SpringExtension.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class AccessTests {
    @Autowired
    private WebApplicationContext webApplicationContext;
    private MockMvc mockMvc;

    @BeforeEach
    void beforeAll() {
        this.mockMvc = MockMvcBuilders
                .webAppContextSetup(webApplicationContext)
                .apply(springSecurity())
                .build();
    }

    @Test
    @WithAnonymousUser
    public void whenAnonymThenStatusUnautorized() throws Exception {
        mockMvc.perform(get(basePath))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"})
    void whenAuthenticatedThenStatusOk() throws Exception {
        mockMvc.perform(get(basePath + "/lib/admin"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"})
    void whenAuthenticatedThenStatus403() throws Exception {
        mockMvc.perform(get(basePath + "/lib/user"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithAnonymousUser
    public void whenAnonymousAccessLibUnknownThenOk() throws Exception {
        mockMvc.perform(get(basePath + "/lib/unknown"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "user", password = "user", roles = {"USER"})
    public void whenUserGetAllBooksThenOk() throws Exception {
        // USER should be allowed to GET list of books
        mockMvc.perform(get(basePath))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "user", password = "user", roles = {"USER"})
    public void whenUserAccessLibAdminThenForbidden() throws Exception {
        mockMvc.perform(get(basePath + "/lib/admin"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"})
    public void whenAdminCreateBookThenOk() throws Exception {
        String payload = "{ \"title\": \"Кобзар\", \"author\": \"Тарас Шевченко\", \"genre\": \"Поезія\" }";

        mockMvc.perform(post(basePath)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "user", password = "user", roles = {"USER"})
    public void whenUserCreateBookThenForbidden() throws Exception {
        String payload = "{ \"title\": \"Кобзар\", \"author\": \"Тарас Шевченко\", \"genre\": \"Поезія\" }";

        mockMvc.perform(post(basePath)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(username = "superadmin", password = "superadmin", roles = {"SUPERADMIN"})
    public void whenSuperadminDeleteThenOk() throws Exception {
        mockMvc.perform(delete(basePath + "/3"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(username = "admin", password = "admin", roles = {"ADMIN"})
    public void whenAdminDeleteThenForbidden() throws Exception {
        // ADMIN must not be allowed to DELETE (only SUPERADMIN can)
        mockMvc.perform(delete(basePath + "/3"))
                .andExpect(status().isForbidden());
    }
}