package nomadmatch.config;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Converter
public class ListStringConverter implements AttributeConverter<List<String>, String> {

    private final ObjectMapper objectMapper = new ObjectMapper();


@Override
    public String convertToDatabaseColumn (List<String> lista) {
    // Se a lista estiver vazia, devolve um array JSON válido: "[]"
    if (lista == null || lista.isEmpty()) {
        return "[]";
    }

    try {
        // Transforma a lista ["foto1.png"] no texto JSON: "[\"foto1.png\"]"
        return objectMapper.writeValueAsString(lista);
    } catch (JsonProcessingException e) {
        throw new RuntimeException("Erro ao converter lista para string JSON", e);
    }
    }

    @Override
    public List<String> convertToEntityAttribute(String textoJson) {
        if (textoJson == null || textoJson.isBlank() || textoJson.equals("[]")) {
            return new ArrayList<>();
        }
        try {
            // Transforma o texto JSON de volta numa List<String> do Java
            return objectMapper.readValue(textoJson,
                    objectMapper.getTypeFactory().constructCollectionType(List.class, String.class));
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Erro ao converter string JSON para lista", e);
        }
    }
}
