package cn.ruc.edu.server;

import cn.ruc.edu.server.entity.DataBase;

/**
 * Data Definition Language
 */
public interface DDL {

    /** create the db **/
    boolean createDB(DataBase db);

    /** alter the db **/
    boolean alterDB(DataBase db);

    /** drop the db **/
    boolean dropDB(DataBase db);
}
