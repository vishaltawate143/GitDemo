package Vishaltawateacademy.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Datareader {
	
	public  List<HashMap<String, String>> getjsondataTomap(String FilePath) throws IOException
	{
		String jsoncontent=FileUtils.readFileToString(new File(FilePath)
				,StandardCharsets.UTF_8);
	ObjectMapper Mapper=new ObjectMapper();
	List<HashMap<String,String>>Data=Mapper.readValue(jsoncontent, new TypeReference<List<HashMap<String,String>>>(){});
	return Data;	
		
	}

}
