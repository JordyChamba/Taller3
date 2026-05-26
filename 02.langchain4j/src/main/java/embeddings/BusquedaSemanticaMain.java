package embeddings;

import dev.langchain4j.data.embedding.Embedding; // Importación correcta para el tipo de dato
import dev.langchain4j.model.embedding.onnx.allminilml6v2.AllMiniLmL6V2EmbeddingModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.CosineSimilarity;

import java.util.List;

public class BusquedaSemanticaMain {

    // Corrección: Añadido 'public' y 'String[] args'
    public static void main(String[] args) {
        var documentos = List.of(
                "Java is an object-oriented programming language",
                "Python is popular for artificial intelligence",
                "The coffee machine is in the kitchen",
                "Embeddings represent text as vectors"
        );

        // Inicializa el modelo local de ONNX (AllMiniLmL6V2)
        var model = new AllMiniLmL6V2EmbeddingModel();

        // Generar embeddings para la lista de documentos
        List<Embedding> embeddings = documentos.stream()
                .map(model::embed)
                .map(Response::content)
                .toList();

        // Buscar el documento más similar a una consulta
        //String consulta = "numerical vectors";
        String consulta = "object oriented programming language";
        Embedding query = model.embed(consulta).content();

        System.out.println("Resultados de similitud para: '" + consulta + "'\n");

        var index = 0;
        int mejorIndice =0;
        double mejorScore = -1.0;

        // Corrección: Sintaxis del for-each modificada a 'var it'
        for (var it : embeddings) {
            double score = CosineSimilarity.between(query, it);

            // Corrección: Formateador '%.2f' y corrección de las variables 'index' y 'score'
            System.out.printf("Documento [%d]: \"%s\"%n -> Similitud: %.4f%n%n",
                    index, documentos.get(index), score);


            if(score>mejorScore){
                mejorScore = score;
                mejorIndice = index;
            }
            index++;
        }

        System.out.println("Este es el mejor similitud es: "+documentos.get(mejorIndice));;
        System.out.println("Similaridad: " + mejorScore);
    }
}