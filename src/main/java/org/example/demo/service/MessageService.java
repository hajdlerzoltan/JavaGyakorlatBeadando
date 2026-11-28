
package org.example.demo.service;

import org.example.demo.entity.Message;
import org.example.demo.repository.MessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {

    private final MessageRepository messageRepository;

    public MessageService(MessageRepository messageRepository) {
        this.messageRepository = messageRepository;
    }

    public void saveMessage(String name, String email,
                            String subject, String content) {

        Message message = new Message(
                name,
                email,
                subject,
                content
        );

        messageRepository.save(message);
    }

    public List<Message> getAllMessages() {
        return messageRepository
                .findAllByOrderByCreatedAtDescIdDesc();
    }

    public long getMessageCount() {
        return messageRepository.count();
    }
}
