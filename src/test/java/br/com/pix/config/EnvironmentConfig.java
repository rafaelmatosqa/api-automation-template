package br.com.pix.config;


import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class EnvironmentConfig {

    private static final Properties PROPERTIES = new Properties();

    static {
        String env = System.getProperty("env", "qa");
        String fileName = env + ".properties";

        try (InputStream input = EnvironmentConfig.class
                .getClassLoader()
                .getResourceAsStream(fileName)) {

            if (input == null) {
                throw new RuntimeException("Arquivo de ambiente não encontrado: " + fileName);
            }

            PROPERTIES.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar propriedades do ambiente", e);
        }
    }

    private EnvironmentConfig() {
    }

    public static String get(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new RuntimeException("Propriedade não encontrada: " + key);
        }
        return value;
    }
}
