package com.example.SpringAI;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.Embedding;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.*;
import java.util.List;
import java.util.Map;

@RestController
public class HomeController {

    public ChatClient chatClient;
    ChatMemory ChatMemory= MessageWindowChatMemory.builder().build();

    @Autowired
    VectorStore vectorStore;

    @Autowired
    EmbeddingModel embeddingModel;

    public HomeController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.defaultAdvisors(MessageChatMemoryAdvisor.builder(ChatMemory).build()).build();
    }

//    public HomeController(OllamaChatModel chatModel) {
//        this.chatClient = ChatClient.create(chatModel);
//    }


    @GetMapping("/{message}")
    public ResponseEntity<String> getAnswer(@PathVariable String message){
        ChatResponse chatResponse =chatClient.
                prompt(message).
                call().chatResponse();
        String response=chatResponse.getResults().getFirst().getOutput().getText();
        System.out.println(chatResponse.getMetadata().getModel());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/api/recommend")
    public String recommendation(@RequestParam String type,@RequestParam  String year,@RequestParam String lang){
        String temp= """
                     I want to watch a {type} movie with good rating,
                     looking for movies around this year {year}.
                     The language i am looking for is {lang}
                     suggest one specific movie and tell me the cast and length of the movie.
                """;
        PromptTemplate promptTemplate=new PromptTemplate(temp);
        Prompt prompt=promptTemplate.create(Map.of("type",type,"year",year,"lang",lang));
        String response=chatClient
                .prompt(prompt).call().content();
        return  response;
    }

    @PostMapping("/api/embeddings")
    public float[] embeddings(@RequestParam String text){
        return embeddingModel.embed(text);
    }

    @PostMapping("/api/similarity")
    public double similarity(@RequestParam String text1,@RequestParam  String text2){
        float[] embedding1=embeddingModel.embed(text1);
        float[] embedding2=embeddingModel.embed(text2);

        double dotProduct = 0;
        double norm1 = 0;
        double norm2 = 0;

        for (int i = 0; i < embedding1.length; i++) {
            dotProduct += embedding1[i] * embedding2[i];
            norm1 += Math.pow(embedding1[i], 2);
            norm2 += Math.pow(embedding2[i], 2);
        }

        return dotProduct*100 / (Math.sqrt(norm1) * Math.sqrt(norm2));
    }

    @PostMapping("/api/Product")
    public List<Document> getProducts(@RequestParam String text){
        SearchRequest request = SearchRequest.builder()
                .query(text)
                .topK(3)
                .similarityThreshold(0.0)  // Accept ALL matches
                .build();
        return vectorStore.similaritySearch(request);
    }

    @PostMapping("/api/ask")
    public String RAG(@RequestParam String query){

        return chatClient.
                prompt(query).
                advisors(QuestionAnswerAdvisor.builder(vectorStore).build()).
                call().
                content();
    }
}
