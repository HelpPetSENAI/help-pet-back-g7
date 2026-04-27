package helppet.com.server;


import jakarta.websocket.OnMessage;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;

@ServerEndpoint("/chat")
public class NotificationsServer {

    @OnMessage
    public void onMessage(String message, Session session) {

    }
}
