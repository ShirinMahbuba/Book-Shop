
package Classes;
import java.lang.*;
import java.util.*;
import java.io.*;

public class Account
{
	private String fusername;
	private String lusername;
	private String usermail;
	private String userdob;
	private String userreligion;
	
	private String userpass;
	
	private File f;
	private FileWriter fw;
	private Scanner scane;
	
	public Account(String fusername,String lusername,String usermail,String userdob,String userreligion,String userpass)
	{ this.fusername=fusername;
	  this.lusername= lusername;
	  this.usermail=usermail;
	  this.userdob=userdob;
	  this.userreligion=userreligion;
	 
	  this.userpass=userpass;
	}
	public void setfusername(String fusername)
	{ this.fusername=fusername;
	}
	public void setlusername(String lusername)
	{
		this.lusername=lusername;
	}
	public void setusermail(String usermail)
	{ this.usermail=usermail;
	}
	public void setuserdob(String userdob)
	{ this.userdob=userdob;
	}
    public void setuserreligion(String userreligion)
	{ this.userreligion=userreligion;
	}
	
	
	public void setuserpass(String userpass)
	{this.userpass=userpass;
	}
	private String getfusername()
	{ return fusername;
	}
	private String getlusername()
	{ return lusername;
	}
    private String getusermail()
	{
		return usermail;
	}
	public String getuserdob()
	{ return userdob;
	}
	
    public String getuserreligion()
    { return userreligion;
     }
	private String getuserpass()
	{ return userpass;
	
	}
public void addaccount()
{
try
{ f =new File("./data.txt");
  f.createNewFile();
fw=new FileWriter(f,true);
		
		fw.write(getusermail()+"\t");
		fw.write(getuserpass()+"\n");
		
		fw.flush();
		fw.close();

  
}
catch(IOException ioe)
		{
			ioe.printStackTrace();
		}
}

public boolean getAccount(String usermail,String userpass)
	{
		boolean flag=false;
		
		f=new File("./data.txt");
		try{
		scane=new Scanner(f);
		
		while(scane.hasNextLine())
		{
			String line=scane.nextLine();
			String[] value=line.split("\t");
			if(value[0].equals(usermail)&&value[1].equals(userpass))
			{
				flag=true;
			}
		}
		}




catch(IOException ioe)
{ ioe.printStackTrace();
}
    return flag;
}
}