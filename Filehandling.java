package malaika;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class Filehandling {
	void filecreation() {
	File myfile=new File("caffe");
	try {
		myfile.createNewFile();
		System.out.println("File is created successfully");
		myfile.getAbsolutePath();
		FileWriter fw=new FileWriter("caffe");
	
	}
	catch(Exception a)
	{
		System.out.println("Error in file creation");
		a.printStackTrace();
	}

}}
