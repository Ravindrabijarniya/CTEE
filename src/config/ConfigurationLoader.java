package config;

import exception.ConfigurationException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


public class ConfigurationLoader {

    public EngineConfiguration load() {
        

        Properties properties = new Properties();

        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream("engine.properties")) {
       

            if (input == null) {

                throw new ConfigurationException(
                        "engine.properties file not found.");

            }

            properties.load(input);

            return new EngineConfiguration(
                

                    Integer.parseInt(
                            properties.getProperty(
                                    ConfigKeys.THREAD_POOL_SIZE)),
                                                    
                                

                    Integer.parseInt(
                            properties.getProperty(
                                    ConfigKeys.QUEUE_CAPACITY)),

                    Integer.parseInt(
                            properties.getProperty(
                                    ConfigKeys.RETRY_COUNT)),

                    properties.getProperty(
                            ConfigKeys.LOG_LEVEL)

            );

        } catch (IOException ex) {

            throw new ConfigurationException(
                    "Unable to load configuration.");

        }

    }

}