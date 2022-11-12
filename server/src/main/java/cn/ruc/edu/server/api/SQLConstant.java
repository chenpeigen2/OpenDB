package cn.ruc.edu.server.api;

/**
 * constant for execute
 */
public interface SQLConstant {
    /**
     * ddl impl
     */
    String CREATE_DB = "create monkey";
    String DROP_DB = "drop monkey";
    String CREATE_TABLE = """
            create table
            """;
    String DROP_TABLE = "drop table banana";
    String ALTER_TABLE = """
            alter table
            """;
}
