package cn.ruc.edu.server.impl;

import cn.ruc.edu.server.DDL;
import cn.ruc.edu.server.entity.DataBase;

public final class DDLImpl implements DDL {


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
