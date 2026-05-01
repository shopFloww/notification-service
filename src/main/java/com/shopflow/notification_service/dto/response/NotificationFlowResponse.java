package com.shopflow.notification_service.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class NotificationFlowResponse<T> {
    private T data;
    private String message;
    private List<String> errors;


    public NotificationFlowResponse<T> buildSuccessResponse(T data, String message) {
        NotificationFlowResponse<T> response = new NotificationFlowResponse<>();
        response.setData(data);
        response.setMessage(message);
        return response;
    }

    public NotificationFlowResponse<T> buildErrorResponse(List<String> errors) {
        NotificationFlowResponse<T> response = new NotificationFlowResponse<>();
        response.setErrors(errors);
        return response;
    }
}
