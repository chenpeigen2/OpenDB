package cn.ruc.edu.server;

import cn.ruc.edu.server.impl.DDLImpl;
import cn.ruc.edu.server.impl.DMLImpl;

public final class Factory {
    private Factory() { }

    public static synchronized DDL getDDL() {
        return new DDLImpl();
    }

    public static synchronized DML getDML() {
        return new DMLImpl();
    }
}
