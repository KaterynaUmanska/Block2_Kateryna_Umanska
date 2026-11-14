
package org.example.block2.messaging;

import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMessagingConfig {

    public static final String EMAIL_EXCHANGE =
            "email-created-exchange";

    @Bean
    public MessageConverter messageConverter() {
        Jackson2JsonMessageConverter converter =
                new Jackson2JsonMessageConverter();

        converter.setCreateMessageIds(true);

        return converter;
    }

    @Bean
    public FanoutExchange emailExchange() {
        return new FanoutExchange(
                EMAIL_EXCHANGE,
                true,
                false
        );
    }
}
