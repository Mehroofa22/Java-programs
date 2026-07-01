import java.io.*;
import java.net.*;

class Server{
   public static void main(String args[]) {
   ServerSocket ss;
   Socket as;
   DataInputStream sin,kin;
   DataOutputStream sout;
   String str = "WELCOME";
   try {
      ss = new ServerSocket(1234);
      as = ss.accept();
      sin = new DataInputStream(as.getInputStream());
      sout = new DataOutputStream(as.getOutputStream());
      kin = new DataInputStream(System.in);
      while(true) {
            sout.writeUTF(str);
            if(str.equals("quit"))
                 break;
            str = sin.readUTF();
            if(str.equals("quit"))
                 break;
            System.out.println("from Client:"+str);
            System.out.println("enter data/quit to terminate");
            str = kin.readLine();
       } 
    }
    catch(Exception e){
            System.out.println("error"+e);
     }
   }
}