package org.ai;

import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.embedding.EmbeddingStore;
import jakarta.inject.Singleton;

@Singleton
public class RagService {

    private final Assistant assistant;

    public RagService(OllamaChatModel chatModel,
                      EmbeddingStore<TextSegment> embeddingStore,
                      EmbeddingModel embeddingModel) {


        ContentRetriever retriever = EmbeddingStoreContentRetriever.builder()
                .embeddingStore(embeddingStore)
                .embeddingModel(embeddingModel)
                .maxResults(3) // Top 3 relevant snippets
                .build();

        this.assistant = AiServices.builder(Assistant.class)
                .chatModel(chatModel)
                .contentRetriever(retriever)
                .build();
    }

    public String ask(String question) {
        return assistant.answer(question);
    }

    interface Assistant {
        String answer(String userMessage);
    }
}
