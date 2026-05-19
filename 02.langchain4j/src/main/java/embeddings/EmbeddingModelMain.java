package embeddings;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.onnx.OnnxEmbeddingModel;
import dev.langchain4j.model.embedding.onnx.PoolingMode;
import dev.langchain4j.model.embedding.onnx.allminilml6v2.AllMiniLmL6V2EmbeddingModel;
import dev.langchain4j.model.output.Response;


import java.nio.file.Paths;

public class EmbeddingModelMain {
    static void main() {
//        var pathToModel = Paths.get("C:/tools/llama-models/model.onnx");
//        var pathToTokenizer = Paths.get("C:/tools/llama-models/tokenizer.json");
//
//   OnnxEmbeddingModel model = new OnnxEmbeddingModel(pathToModel,pathToTokenizer, PoolingMode.MEAN);

        AllMiniLmL6V2EmbeddingModel model = new AllMiniLmL6V2EmbeddingModel();

    Response<Embedding> response = model.embed("Hola, como estas?");

    Embedding embedding = response.content();

    System.out.println(embedding.vector().length);
    System.out.println(embedding);
    }
}
