package nomadmatch.controller;

import nomadmatch.model.Mensagem;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller

public class ChatController {

    @MessageMapping("/chat.send")
    @SendTo("/topic/mensagens")
    public Mensagem enviarMensagem(Mensagem mensagem) {
        return mensagem;
    }
}
