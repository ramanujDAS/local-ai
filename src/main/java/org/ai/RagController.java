package org.ai;

import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.MediaType;
import jakarta.inject.Inject;

import java.util.Map;

@Controller("/api/ai")
public class RagController {

        @Inject
        private RagService ragService;


        @Post(value = "/chat", consumes = MediaType.APPLICATION_JSON)
        public Map<String, String> chat(@Body Map<String, String> request) {
            String question = request.get("question");

            String answer = ragService.ask(question);

            return Map.of(
                    "question", question,
                    "answer", answer
            );
        }
    }

