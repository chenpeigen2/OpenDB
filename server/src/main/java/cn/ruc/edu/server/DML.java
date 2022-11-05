package cn.ruc.edu.server;

import cn.ruc.edu.server.entity.Table;

public interface DML {

    boolean insert(Table.Column<?> column);

    boolean update(Table.Column<?> column);

    boolean delete(Table.Column<?> column);
}
