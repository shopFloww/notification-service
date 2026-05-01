package com.shopflow.notification_service.controller;


import com.shopflow.notification_service.dto.request.NotificationRequest;
import com.shopflow.notification_service.model.Channel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import tools.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.http.MediaType.APPLICATION_JSON;

@SpringBootTest
@AutoConfigureMockMvc
public class NotificationControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser
    void testCanSendNotification() {
        try {
            NotificationRequest notificationRequest = new NotificationRequest();
            notificationRequest.setChannel(Channel.EMAIL);
            mockMvc.perform(MockMvcRequestBuilders.post("/api/v1/notification")
                            .contentType(APPLICATION_JSON)
                            .content(objectMapper.writeValueAsBytes(notificationRequest)))
                    .andExpect(MockMvcResultMatchers.status().is4xxClientError())
                    .andExpect(MockMvcResultMatchers.jsonPath("$.message")
                            .value("invalid request sent to the server"))
                    .andDo(MockMvcResultHandlers.print());
        }catch (Exception ex) {
            assertNull(ex);
            ex.printStackTrace();
        }
    }
}
