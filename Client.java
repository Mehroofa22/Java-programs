import java.io.*;
import java.net.*;

class Client {
  public static void main(String args[]);
    Socket cs;
    DataInputStream sin,kin;
    DataOutputStream sout;
    String str = "";import java.io.*;
import java.net.*;

class Client {
    public static void main(String args[]) {   // ❗ removed ;

        Socket cs;
        DataInputStream sin, kin;
        DataOutputStream sout;
        String str = "";

        try {
            cs = new Socket("192.168.60.87", 1234);

            sin = new DataInputStream(cs.getInputStream());
            sout = new DataOutputStream(cs.getOutputStream());
            kin = new DataInputStream(System.in);

            while (true) {
                str = sin.readUTF();
                if (str.equals("quit"))
                    break;

                System.out.println("From server: " + str); // ❗ corrected
                System.out.println("Enter data/quit to terminate");

                str = kin.readLine();
                sout.writeUTF(str);

                if (str.equals("quit"))
                    break;
            }
        } 
        catch (Exception e) {
            System.out.println("error " + e); // ❗ corrected
        }
    }
}
    try {
     cs = new Socket("192.168.60.87",1234);
     sin = new DataInputStream(cs.getInputStream());
     sout = new DataOutputStream(cs.getOutputStream()); 
     kin = new DataInputStream(System.in);
     while(true) {
         str = sin.readUTF();
         if(str.equals("quit"))
              break;
         System.out.println("From server",+str);
         System.out.println("Enter data/quit to terminate");
         str = kin.readLine();
         sout.writeUTF(str);
         if(str.equals("quit"))
              break;
      }
    }
   catch(Exception e) {
          System.out.println("error",e);
       }
 }
}
