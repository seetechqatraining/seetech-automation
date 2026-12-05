package com.seetech.automation.utility;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class Test {
	public static String configFileName = System.getProperty("user.dir")+File.separator+"ConfigData"+File.separator+"config.properties";


	public static void main(String[] args) throws IOException {
		
		 FileReader reader=new FileReader(configFileName); 
		 
		 ArrayList<String> al = new ArrayList<String>();
		 LinkedList<String> ala=new LinkedList<String>(); 
	      
		    Properties p=new Properties();  
		    p.load(reader);  
		      
		    ////System.out.println(p.getProperty("username"));  
		   // System.out.println(p.getProperty("password"));  
		    
		    
		    Properties p1=System.getProperties();  
		    Set set=p1.entrySet();  
		      
		    Iterator itr=set.iterator();  
		    while(itr.hasNext()){  
		    Map.Entry entry=(Map.Entry)itr.next();  
		    System.out.println(entry.getKey()+" = "+entry.getValue());  
		    }  
	}
//
}
