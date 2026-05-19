package embeddings;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.onnx.allminilml6v2.AllMiniLmL6V2EmbeddingModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.CosineSimilarity;

public class SimilitudMain {
    static void main() {
        AllMiniLmL6V2EmbeddingModel model = new AllMiniLmL6V2EmbeddingModel();

// Generar embeddings
        Embedding e1 = model.embed("Me gustan los perros").content();
        Embedding e2 = model.embed("Amo a los caninos").content();
        Embedding e3 = model.embed("El clima está soleado").content();

        // Generar embeddings
        Embedding e4 = model.embed("Que hora es?").content();
        Embedding e5 = model.embed("Obtiene la fecha y hora actual").content();
        Embedding e6 = model.embed("Calcula el area de un circulo dado su radio").content();

// Calcular similitud coseno
        double sim12 = CosineSimilarity.between(e1, e2);
        double sim13 = CosineSimilarity.between(e1, e3);
        double sim45 = CosineSimilarity.between(e4, e5);
        double sim46 = CosineSimilarity.between(e4, e6);
        double sim56 = CosineSimilarity.between(e5, e6);


        System.out.println("perros vs caninos: " + sim12); // ~0.85
        System.out.println("perros vs clima:   " + sim13); // ~0.15
        System.out.println("hora vs fecha:    " + sim45);
        System.out.println("hora vs area:     " + sim46);
        System.out.println("fecha vs area:    " + sim56);
    }
}
