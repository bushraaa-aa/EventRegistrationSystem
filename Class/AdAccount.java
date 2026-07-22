package Class;
import java.lang.*;
import java.io.*; //package for file system
import java.util.*; //for scanning the text file (READ operation
import java.util.Scanner;
public class AdAccount
{
	
	String userName;
	String password;
	
	private File file;
	private FileWriter fwriter; //for write in the file (insert)
	//for READ operation
	
	public AdAccount() { }
	public AdAccount(String userName, String password)
	{
		this.userName = userName;
		this.password = password;
		
	}
	
	public void setUserName(String userName) { this.userName = userName; }
	public void setPassword(String password) { this.password = password; }
	
    
	public String getUserName() { return this.userName; }
	public String getPassword() { return this.password; }

	
	
		public boolean checkAdAccount(String userName)
	    {
			boolean flag = false;
		    file = new File("./AdAccountdata.txt");
		  try 
		  {
			 Scanner sc = new Scanner(file);
			
			  while(sc.hasNextLine())
			{
				String line = sc.nextLine();
				String[] value = line.split("\t");
				if(value[0].equals(userName))
				{
					flag = true;
				}
			}
		  }
		  catch(IOException ioe)
		  {
			//solution if error occures
			ioe.printStackTrace();
		  }
		 return flag;
			
		}
		public boolean checkAData(String userName, String password)
	{
		boolean flag = false;
		file = new File("AdAccountdata.txt");
		try 
		{
			Scanner sc = new Scanner(file);
			
			while(sc.hasNextLine())
			{
				String line = sc.nextLine();
				String[] value = line.split("\t");
				if(value[0].equals(userName) && value[1].equals(password))
				{
					flag = true;
				}
			}
		}
		catch(IOException ioe)
		{
			//solution if error occures
			ioe.printStackTrace();
		}
		return flag;
	}
			
	
}