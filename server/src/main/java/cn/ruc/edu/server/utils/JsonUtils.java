package cn.ruc.edu.server.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public final class JsonUtils {
    private JsonUtils() { }

    private static Gson gson;

    public static synchronized Gson getJson() {
        if (gson == null) {
            gson = new GsonBuilder()
                    .setPrettyPrinting()
                    .create();
        }
        return gson;
    }

}
