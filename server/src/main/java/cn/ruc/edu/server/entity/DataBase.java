package cn.ruc.edu.server.entity;


import java.util.Date;
import java.util.List;

public final class DataBase {

    private String db_name;

    private Date lastModify;

    private List<Table> tables;

    public DataBase(String db_name, Date lastModify, List<Table> tables) {
        this.db_name = db_name;
        this.lastModify = lastModify;
        this.tables = tables;
    }

    public String getDb_name() {
        return db_name;
    }

    public void setDb_name(String db_name) {
        this.db_name = db_name;
    }

    public Date getLastModify() {
        return lastModify;
    }

    public void setLastModify(Date lastModify) {
        this.lastModify = lastModify;
    }

    public List<Table> getTables() {
        return tables;
    }

    public void setTables(List<Table> tables) {
        this.tables = tables;
    }
}
