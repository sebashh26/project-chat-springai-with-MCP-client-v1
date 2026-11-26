package com.matecomp.mcpclient.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service//siempre decorar para usarlo en el controlador
public class WeatherAiServiceImpl implements  WeatherAiService {

    final private ChatClient chatClient;

    public  WeatherAiServiceImpl(ChatClient chatClient) {
        this.chatClient = chatClient;
    }



    @Override
    public String ask(String question) {
        return chatClient.prompt()
                .system("""
                        Eres un asistente de clima. 
                        Si necesitas datos de clima o recomendaciones de ropa usa las tools diponibles.
                        Responde siempre en Español.                        
                        """)
                .user(question)
                .call()
                .content();
    }
}
