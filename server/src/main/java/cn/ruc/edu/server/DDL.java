package cn.ruc.edu.server;

/**
 * Data Definition Language
 */
public interface DDL {

    /** create the db **/
    boolean createDB();

    /** alter the db **/
    boolean alterDB();

    /** drop the db **/
    boolean dropDB();
}
