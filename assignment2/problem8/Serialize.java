package assignment2.problem8;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class Serialize {
	static Scanner sc = new Scanner(System.in);
	final static String PATH ="C:\\Users\\Coditas-Admin\\eclipse-workspace\\dada\\src\\assignment2\\problem8\\SerializeObject.txt";
	
	public static void main(String[] args)   {
		
		User s=new User("dc01","Devendra","dc@gmail.com");
		try {
			serializeFile(s);
			try {
				deserializeFile();
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			}catch (IOException e) {
				e.printStackTrace();
			}
		}
		
		
		
		
	
	
	public static void serializeFile(User s) throws IOException{
		System.out.println("Enter the file path to Serilaize the object ");
		String path=sc.next();
		if(path.isEmpty())
		{
			path=PATH;
		}
		FileOutputStream f= new FileOutputStream(path);
		ObjectOutputStream ob= new ObjectOutputStream(f);
		ob.writeObject(s);
		System.out.println("File is serilaize");
	}
	
public static void deserializeFile() throws ClassNotFoundException, IOException{

	FileInputStream f= new FileInputStream(PATH);
	ObjectInputStream ob= new ObjectInputStream(f);
	User s=(User)ob.readObject();
		System.out.println("File is deserilaize"+s);
	}

}
