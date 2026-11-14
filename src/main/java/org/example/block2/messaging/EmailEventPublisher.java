
package org.example.block2.messaging;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.transaction.event.TransactionPhase;

@Slf4j
@Component
@RequiredArgsConstructor
public class EmailEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    @Value("${email.rabbit.exchange}")
    private String exchange;

    @TransactionalEventListener(
            phase = TransactionPhase.AFTER_COMMIT
    )
    public void publish(EmailMessage message) {
        try {
            rabbitTemplate.convertAndSend(
                    exchange,
                    "",
                    message
            );

            log.info(
                    "Email notification published for {} with ID {}",
                    message.source(),
                    message.sourceId()
            );

        } catch (Exception e) {
            log.error(
                    "Failed to publish email notification for {} with ID {}",
                    message.source(),
                    message.sourceId(),
                    e
            );
        }
    }
}
