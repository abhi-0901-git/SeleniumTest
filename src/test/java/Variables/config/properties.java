package Variables.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class properties {

    public static Properties property;

    private static String configpath = "src/test/java/Variables/config/config.properties";

    public static void initPropertyFile() throws IOException {

        property = new Properties();
        InputStream instm = new FileInputStream(configpath);

        property.load(instm);
    }

}

