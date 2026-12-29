package be.ehb.cicd;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    static final String MESSAGE = "Hello, GitHub Actions!";

    public static String generateHtml(String message) {
        return """
                <!DOCTYPE html>
                <html lang="nl">
                <head>
                <meta charset="UTF-8">
                <title>CI/CD met GitHub Actions</title>
                </head>
                <body>
                <h2>%s</h2>
                </body>
                </html>
                """.formatted(message);
    }

    public static void main(String[] args) throws IOException {
        Path output = Path.of("target", "site", "index.html");
        Files.createDirectories(output.getParent());
        Files.writeString(output, generateHtml(MESSAGE));
        System.out.println("Website gegenereerd: " + output.toAbsolutePath());
    }
}