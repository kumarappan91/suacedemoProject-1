package com.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileUtility {
       public String getpropertyfile(String key) throws IOException {
    	   //create object for FileInputStream(get the java representation object of physical)
    	   FileInputStream fis=new FileInputStream("./src/test/resources/commondata.properties");
    	   //load keys
    	   Properties p=new Properties();
    	   p.load(fis);
    	   String value = p.getProperty(key);
    	   return value;
       }
}
