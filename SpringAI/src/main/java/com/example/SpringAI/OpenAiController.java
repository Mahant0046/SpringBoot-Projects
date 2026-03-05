//package com.example.SpringAI;
//
//import org.springframework.ai.openai.OpenAiChatModel;
//import org.springframework.ai.openai.api.OpenAiApi;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class OpenAiController {
//
//     OpenAiChatModel chatModel;
//
//    public OpenAiController(OpenAiChatModel chatModel) {
//        this.chatModel = chatModel;
//    }
//
//    @GetMapping("/{message}")
//    public String getAnswer(@PathVariable String message){
//        String response=chatModel.call(message);
//        return response;
//    }
//}
