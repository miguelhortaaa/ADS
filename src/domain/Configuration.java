package domain;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Configuration {
    private static Configuration INSTANCE = new Configuration();
    private static Logger LOGGER = Logger.getLogger(Configuration.class.getName());
    private Properties prop = new Properties();

    private Configuration() {
        try(InputStream input = new FileInputStream("config.properties")) {
            prop.load(input);
        } catch (FileNotFoundException e) {
            LOGGER.log(Level.CONFIG, "Failed to load config file", e);
        } catch (IOException e) {
            LOGGER.log(Level.CONFIG, "Error reading config file", e);
        }
    }

    public static Configuration getInstance() {
        return INSTANCE;
    }

    public boolean cativarDuranteReservas() {
        return Boolean.parseBoolean(prop.getProperty("cativar", "false"));
    }

    public double valorDuranteReservas() {
        return Double.parseDouble(prop.getProperty("retirar", "10"));
    }

    public String valorPropriedade(String key) {
        return prop.getProperty(key);
    }
}