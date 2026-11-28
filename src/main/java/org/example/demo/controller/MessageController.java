
package org.example.demo.controller;

import org.example.demo.entity.Message;
import org.example.demo.service.MessageService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @GetMapping("/admin/uzenetek")
    public String messagesPage(Model model) {

        List<Message> messages = messageService.getAllMessages();

        model.addAttribute("messages", messages);
        model.addAttribute("messageCount", messages.size());

        return "messages";
    }
}
