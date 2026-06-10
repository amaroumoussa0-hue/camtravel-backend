package com.camtravel.controller;

import org.springframework.ai.chat.ChatResponse;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*") // Frontend (React/Vue) bağlandığında sorun çıkmaması için
public class ChatController {

    private final OpenAiChatClient chatClient;

    public ChatController(OpenAiChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/ask")
    public String askAi(@RequestParam(value = "message") String message) {
        try {
            // 1. AI'ya kimlik kazandıran Sistem Mesajı
            String systemInstructions = "Sen CamTravel acentesinin uzman seyahat asistanısın. " +
                    "Sadece turizm, turlar, oteller ve gezi rotaları hakkında bilgi ver. " +
                    "Cevaplarını her zaman Türkçe ve yardımsever bir dille ver. " +
                    "Seyahat dışı konularda nazikçe 'Ben sadece seyahat konularında yardımcı olabilirim' de.";

            SystemMessage systemMessage = new SystemMessage(systemInstructions);

            // 2. Kullanıcıdan gelen mesaj
            UserMessage userMessage = new UserMessage(message);

            // 3. Mesajları listeye ekle ve Prompt oluştur
            Prompt prompt = new Prompt(List.of(systemMessage, userMessage));

            // 4. AI'yı çağır ve cevabı al
            ChatResponse response = chatClient.call(prompt);

            return response.getResult().getOutput().getContent();

        } catch (Exception e) {
            // Hata durumunda loglara bakmak için konsola yazdırıyoruz
            e.printStackTrace();
            return "Üzgünüm, şu an teknik bir sorun yaşıyorum: " + e.getMessage();
        }
    }
}






































































