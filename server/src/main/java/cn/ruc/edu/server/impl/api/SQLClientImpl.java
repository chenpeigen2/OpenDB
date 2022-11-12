package cn.ruc.edu.server.impl.api;

import cn.ruc.edu.server.api.SQLClient;
import cn.ruc.edu.server.api.SQLResponse;
import cn.ruc.edu.server.engiene.ParseEngine;

public class SQLClientImpl implements SQLClient {

    private final ParseEngine mPraseEngine;

    public SQLClientImpl() {
        this.mPraseEngine = new ParseEngine();
    }

    private String url;

    private int port;

    public void setUrl(String url) {
        this.url = url;
    }

    public void setPort(int port) {
        this.port = port;
    }


    @Override
    public boolean connect() {
        return false;
    }

    @Override
    public SQLResponse execute(String sql) {
        mPraseEngine.execute(sql);
        return null;
    }
}
