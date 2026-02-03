package com.Gmart.User.Gmart;

public class ApiResponse<T> {
    String status;
    String message;
    T body;
    public ApiResponse(String status, String message, T body)
    {
        this.status=status;
        this.message=message;
        this.body=body;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public T getBody() {
        return body;
    }

    public void setBody(T body) {
        this.body = body;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
