package cn.ruc.edu.server;

import cn.ruc.edu.server.entity.DataBase;
import cn.ruc.edu.server.utils.ResourceUtils;

/**
 * config hold for database
 */
public final class Config {
    public static String db_name;
    public static DataBase dataBase;

//    DataBase db = gson.fromJson(ResourceUtils.getContent(table.getDb_name()), DataBase.class);
}
