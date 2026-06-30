package Entities;
import java.lang.*;
import java.util.*;
import java.io.*;
import Frames.*;
public class Account
{
    private String uname;
    private String upass;
    
    private File myfile;
    private FileWriter fwrite;
    private Scanner sc;
    
    public Account()
    {
        
    }
    
    public Account(String uname, String upass)
    {
        this.uname = uname;
        this.upass = upass;
    }
    
    public void setUname(String uname)
    {
        this.uname = uname;
    }
    
    public void setUpass(String upass)
    {
        this.upass = upass;
    }
    
    public String getUname()
    {
        return uname;
    }
    
    public String getUpass()
    {
        return upass;
    }
    
    public void addAccount()
    {
        try
        {
            myfile = new File("./Data.txt");
            myfile.createNewFile();
            fwrite = new FileWriter(myfile, true);
            
            fwrite.write(getUname() + "\t");
            fwrite.write(getUpass() + "\n");
            
            fwrite.flush();
            fwrite.close();
        }
        catch(IOException ioe)
        {
            ioe.printStackTrace();
        }
    }
    
    public boolean getAccount(String username, String userpass)
    {
        boolean flag = false;
        try
        {
            myfile = new File("./Data.txt");
            sc = new Scanner(myfile);
            
            while(sc.hasNextLine())
            {
                String line = sc.nextLine();
                String[] value = line.split("\t");
                if(value[0].equals(username) && value[1].equals(userpass))
                {
                    flag = true;
                }
            }
        }
        catch(IOException ioe)
        {
            ioe.printStackTrace();
        }
        return flag;
    }
}