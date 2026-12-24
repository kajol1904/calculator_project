package config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Map;

public class ConfigReader {

    private static final Logger logger = LoggerFactory.getLogger(ConfigReader.class);
    private static final String CONFIG_FILE = "env/environmentConfig.json";

    public static RootConfig config ;

    static{
        loadConfiguration();
    }
    private static void loadConfiguration(){
        try(InputStream stream = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)){

            if(stream == null){
                //logger
                System.err.println("config file is not found"); //replace with logger
                logger.error("config file is not found");
                throw new RuntimeException("Configuration file - environmentConfig.json is not found");
            }
            ObjectMapper mapper = new ObjectMapper();
            config = mapper.readValue(stream, RootConfig.class);
            System.out.println("Configuration is loaded successfully");  //replace with logger
            logger.info("Configuration is loaded successfully");

        } catch (Exception e){
            logger.info("Failed to load the configuration from environmentConfig file");
            System.err.println("Failed to load the configuration from environmentConfig file"); //need to replace with logger
            throw new RuntimeException("configuration loading failed", e);
        }
    }

    public static EnvironmentConfig getActiveEnvironment(){

        String runtime = System.getProperty("env"); //env is the parameter in run configuration | env = stage

        //        String selectedEnv ;
//        if (runtime != null)
//        {
//            selectedEnv = runtime ;
//        }
//        else{
//            selectedEnv = config.getDefaultEnv() ;
//        }
        // OR
        // ? :- ternary operator => variable = (condition) ? value_if_condition_true : value_if_condition_false
        String selectedEnv = (runtime != null) ? runtime : config.getDefaultEnv();
        System.out.println("Selected environment is" + selectedEnv); //logger
        logger.info("Selected environment is" + selectedEnv);

        Map<String,EnvironmentConfig> environments = config.getEnvironment();
        //enviornments.get("QA");
        EnvironmentConfig environmentConfig = getActiveEnvironmentOrNull(environments,selectedEnv);

        if(environmentConfig == null)
        {
            System.err.println("Environment is not found in configuration, for " + selectedEnv
                    + "and the available environments are " +environments.keySet() );  // logger
            logger.error("Environment is not found in configuration, for " + selectedEnv
                    + "and the available environments are " +environments.keySet());

        }
        else {
            System.out.println("Environment is successfully loaded for selected environment - " + selectedEnv);  //logger
            logger.info("Environment is successfully loaded for selected environment - " + selectedEnv);
        }

        return environmentConfig ;
    }
    public static EnvironmentConfig getActiveEnvironmentOrNull(Map<String,EnvironmentConfig> environments, String envName){

        // check if the collection object null or not
        if(environments == null || environments.isEmpty()){
            System.err.println("Environments map is null or empty");  //logger
            logger.error("Environments map is null or empty");
            return null;
        }

        EnvironmentConfig env = environments.get(envName);

        if (env == null)
        {
            System.err.println("Environment is not found for" + envName);  //logger
            logger.error("Environment is not found for" + envName);
        }

        return env ;
    }
}
