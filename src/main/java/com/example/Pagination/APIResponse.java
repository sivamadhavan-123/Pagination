package com.example.Pagination;

public class APIResponse <T>{
    private int recordCount;
    private T response;

    public int getRecordCount() {
        return recordCount;
    }

    public T getResponse() {
        return response;
    }

    public APIResponse(int recordCount, T response) {
        this.recordCount = recordCount;
        this.response = response;
    }
}
