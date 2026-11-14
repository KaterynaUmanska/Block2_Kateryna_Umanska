package org.example.block2.messaging;

public record EmailMessage(
        String recipient,
        String subject,
        String content,
        String source,
        Long sourceId
) {
}