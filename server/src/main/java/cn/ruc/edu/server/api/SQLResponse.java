package cn.ruc.edu.server.api;

public final class SQLResponse {
    private final boolean success;

    private String data;

    public SQLResponse(boolean success, String data) {
        this.success = success;
        this.data = data;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getData() {
        return data;
    }
}
