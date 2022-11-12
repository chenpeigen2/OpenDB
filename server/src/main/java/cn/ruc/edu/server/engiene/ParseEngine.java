package cn.ruc.edu.server.engiene;

import cn.ruc.edu.server.api.SQLConstant;

public class ParseEngine {
    public void execute(String sql) {
        switch (sql) {
            case SQLConstant.CREATE_DB -> {
                System.out.println(5);
            }
            case SQLConstant.DROP_DB -> {
                System.out.println(4);
            }
            case SQLConstant.CREATE_TABLE -> {
                System.out.println(3);
            }
            case SQLConstant.DROP_TABLE -> {
                System.out.println(2);
            }
            case SQLConstant.ALTER_TABLE -> {
                System.out.println(1);
            }
            default -> {
                throw new IllegalArgumentException("do not support");
            }
        }
    }
}
