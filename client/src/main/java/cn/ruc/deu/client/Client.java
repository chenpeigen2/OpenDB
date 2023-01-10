package cn.ruc.deu.client;

import cn.ruc.deu.client.api.SQLConstant;
import cn.ruc.edu.opendb.rpc.OpenDBServiceGrpc;
import cn.ruc.edu.opendb.rpc.Reply;
import cn.ruc.edu.opendb.rpc.Request;
import io.grpc.Channel;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.StatusRuntimeException;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Client {
    private static final Logger logger = Logger.getLogger(Client.class.getName());
    private final OpenDBServiceGrpc.OpenDBServiceBlockingStub blockingStub;

    public Client(Channel channel) {
        blockingStub = OpenDBServiceGrpc.newBlockingStub(channel);
    }

    public String exec(String sql) {
        Request request = Request.newBuilder().setCommand(sql).build();
        Reply response;
        try {
            response = blockingStub.exec(request);
        } catch (StatusRuntimeException e) {
            logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());
            return null;
        }
        return response.getMessage();
    }

    public static void main(String[] args) throws Exception {
        String sql = SQLConstant.CREATE_DB;
        String target = "localhost:50051";

        ManagedChannel channel = ManagedChannelBuilder.forTarget(target)
                .usePlaintext()
                .build();
        try {
            Client client = new Client(channel);
            String ans = client.exec(sql);
            System.out.println(ans);
        } finally {
            channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
        }
    }
}
