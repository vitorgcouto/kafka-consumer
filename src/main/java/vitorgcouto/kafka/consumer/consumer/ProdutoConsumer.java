package vitorgcouto.kafka.consumer.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ProdutoConsumer {

    @KafkaListener(topics = "produto", groupId = "grupo-produto")
    public void consumirMensagem(String mensagem) {
        System.out.println("Mensagem recebida com sucesso: " + mensagem);
    }
}
