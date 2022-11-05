package cn.ruc.edu.server.impl;

import cn.ruc.edu.server.DDL;
import cn.ruc.edu.server.entity.DataBase;
import cn.ruc.edu.server.entity.Table;
import cn.ruc.edu.server.utils.JsonUtils;
import cn.ruc.edu.server.utils.ResourceUtils;
import com.google.gson.Gson;

public final class DDLImpl implements DDL {

    private final Gson gson = JsonUtils.getJson();

    @Override
    public boolean createDB(DataBase db) {
        String content = gson.toJson(db);
        return ResourceUtils.writeContent(db.getName(), content);
    }

    @Override
    public boolean dropDB(DataBase db) {
        return ResourceUtils.deleteContent(db.getName());
    }

    @Override
    public boolean createTable(Table db) {
        return false;
    }

    @Override
    public boolean dropTable(Table db) {
        return false;
    }

    @Override
    public boolean alterTable(Table db) {
        return false;
    }
}
