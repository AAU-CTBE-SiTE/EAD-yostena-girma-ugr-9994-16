package com.urica.aiservice;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class AiController {

    private final QaService qaService;

    public AiController(QaService qaService) {
        this.qaService = qaService;
    }

    @GetMapping("/ask")
    public Map<String, String> askGet(@RequestParam String question) {
        return answer(question);
    }

    @PostMapping("/ask")
    public Map<String, String> askPost(@RequestBody Map<String, String> body) {
        return answer(body.getOrDefault("question", ""));
    }

    private Map<String, String> answer(String question) {
        Map<String, String> response = new LinkedHashMap<>();
        response.put("question", question);
        response.put("answer", qaService.ask(question));
        return response;
    }

}
