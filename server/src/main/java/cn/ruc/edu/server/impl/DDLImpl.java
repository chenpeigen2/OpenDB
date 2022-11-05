package cn.ruc.edu.server.impl;

import cn.ruc.edu.server.DDL;
import cn.ruc.edu.server.entity.DataBase;
import cn.ruc.edu.server.utils.JsonUtils;
import com.google.gson.Gson;

public final class DDLImpl implements DDL {

    private final Gson gson = JsonUtils.getJson();

    @Override
    public boolean createDB(DataBase db) {
        return false;
    }

    @Override
    public boolean alterDB(DataBase db) {
        return false;
    }

    @Override
    public boolean dropDB(DataBase db) {
        return false;
    }
}
