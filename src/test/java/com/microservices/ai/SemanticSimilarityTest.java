package com.microservices.ai;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.CosineSimilarity;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestConstructor;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Demonstrates semantic similarity testing for LLM outputs.
 * <p>
 * The Challenge:
 * LLMs are non-deterministic. Traditional assertEquals() fails because
 * the exact wording changes between runs, even when the meaning is identical.
 * <p>
 * The Solution:
 * Use embedding models to convert text into vectors, then calculate
 * cosine similarity to verify semantic equivalence.
 */
@SpringBootTest
@ActiveProfiles("local")
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
public class SemanticSimilarityTest {

    private final EmbeddingModel embeddingModel;

    public SemanticSimilarityTest(EmbeddingModel embeddingModel) {
        this.embeddingModel = embeddingModel;
    }

    @Test
    public void testLLMOutputSemantics() {
        String expectedMeaning = "The customer is extremely dissatisfied with the service.";

        String actualLlmOutput = "The client is very unhappy with the support they received.";

        // uncommenting this breaks the build
        // assertEquals(expectedMeaning, actualLlmOutput);

        // convert both sentences into high-dimensional float arrays
        Embedding expectedEmbedding = embeddingModel.embed(expectedMeaning).content();
        Embedding actualEmbedding = embeddingModel.embed(actualLlmOutput).content();

        // calculate the cosine similarity (returns a score from -1.0 to 1.0)
        double similarityScore = CosineSimilarity.between(expectedEmbedding, actualEmbedding);

        System.out.println("Semantic Similarity Score: " + similarityScore);

        // set a threshold for "close enough" meaning
        double PASSING_THRESHOLD = 0.80;

        assertTrue(similarityScore > PASSING_THRESHOLD,
                "The LLM output deviated too far from the expected semantic meaning.");
    }

    /**
     * Additional test demonstrating different similarity thresholds.
     */
    @Test
    public void testSimilarityThresholds() {
        String reference = "The order was cancelled successfully.";

        String similar = "The purchase has been successfully canceled.";
        double highScore = CosineSimilarity.between(
            embeddingModel.embed(reference).content(),
            embeddingModel.embed(similar).content()
        );

        String different = "The payment failed due to insufficient funds.";
        double lowScore = CosineSimilarity.between(
            embeddingModel.embed(reference).content(),
            embeddingModel.embed(different).content()
        );

        System.out.println("High similarity score: " + highScore);
        System.out.println("Low similarity score: " + lowScore);
        
        assertTrue(highScore > 0.80, "Similar meanings should have high scores");
        assertTrue(lowScore < 0.70, "Different meanings should have low scores");
    }
}
