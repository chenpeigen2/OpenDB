package cn.ruc.edu.server.engine;


import cn.ruc.edu.server.Config;
import cn.ruc.edu.server.DDL;
import cn.ruc.edu.server.DML;
import cn.ruc.edu.server.Factory;
import cn.ruc.edu.server.api.SQLConstant;
import cn.ruc.edu.server.entity.DataBase;
import cn.ruc.edu.server.entity.Table;

import java.util.*;

public class ParseEngine {

    private final DDL ddl = Factory.getDDL();

    private final DML dml = Factory.getDML();

    public boolean execute(String sql) {
        switch (sql) {
            case SQLConstant.USE_DB -> {
                return ddl.useDB("monkey");
            }
            case SQLConstant.CREATE_DB -> {
                DataBase dataBase = new DataBase("monkey", new Date(), null);
                return ddl.createDB(dataBase);
            }
            case SQLConstant.DROP_DB -> {
                DataBase dataBase = new DataBase("monkey", null, null);
                return ddl.dropDB(dataBase);
            }
            case SQLConstant.CREATE_TABLE -> {
                Map<Integer, Table.Column> columnMap = new HashMap<>();
                columnMap.put(0, new Table.Column("stuId", Integer.class, false));
                columnMap.put(1, new Table.Column("stuName", String.class, false));
                columnMap.put(2, new Table.Column("gender", Character.class, false));
                columnMap.put(3, new Table.Column("bornDate", Date.class, false));
                Table table = new Table("stuinfo", new Date(), columnMap, Config.db_name);
                return ddl.createTable(table);
            }
            case SQLConstant.DROP_TABLE -> {
                return ddl.dropTable(new Table("stuinfo", null, null, Config.db_name));
            }
            case SQLConstant.ALTER_TABLE -> {
                Map<Integer, Table.Column> columnMap = new HashMap<>();
                columnMap.put(4, new Table.Column("stuId", Integer.class, false));
                Table table = new Table("stuinfo", new Date(), columnMap, Config.db_name);
                return ddl.alterTable(table);
            }
            case SQLConstant.INSERT -> {
                List<Object> values = new ArrayList<>();
                values.add(1);
                values.add("peter");
                values.add('a'); // a means 男 b means 女
                values.add(new Date());
                Table.Row row = new Table.Row(values, "stuinfo", 1);
                return dml.insert(row);
            }
            case SQLConstant.UPDATE -> {
                List<Object> values = new ArrayList<>();
                values.add(1);
                values.add("chan");
                values.add('b'); // a means 男 b means 女
                values.add(new Date());
                Table.Row row = new Table.Row(values, "stuinfo", 1);
                return dml.update(row);
            }
            case SQLConstant.DELETE -> {
                Table.Row row = new Table.Row(null, "stuinfo", 1);
                return dml.delete(row);
            }
            default -> {
                throw new IllegalArgumentException("do not support");
            }
        }
    }
}
