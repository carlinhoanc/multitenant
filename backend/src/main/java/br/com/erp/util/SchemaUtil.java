package br.com.erp.util;

import java.text.Normalizer;

public class SchemaUtil {

    public static String sanitize(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }

        // Remove acentos e caracteres especiais
        String normalized = Normalizer.normalize(name, Normalizer.Form.NFD)
            .replaceAll("[\\p{InCombiningDiacriticalMarks}]", "");

        // Substitui espaços e caracteres inválidos por underline
        String sanitized = normalized.toLowerCase()
            .replaceAll("[^a-z0-9_]", "_");

        // Remove underscores duplicados
        sanitized = sanitized.replaceAll("_+", "_");

        // Remove underscores do início ou fim
        sanitized = sanitized.replaceAll("^_+", "").replaceAll("_+$", "");

        // Garante que não fique vazio depois de tudo
        if (sanitized.isBlank()) {
            throw new IllegalArgumentException("Sanitized name is invalid");
        }

        return sanitized;
    }
}
