import java.net.*;
import java.io.*;

class UCDemo {
    public static void main(String[] args) throws Exception {

        URI uri = new URI("https://beej.us/guide/bgnet/pdf/bgnet_usl_c_2.pdf");
        URL u = uri.toURL();

        URLConnection uc = u.openConnection();
        int len = uc.getContentLength();

        FileOutputStream fout = new FileOutputStream("test.pdf");

        System.out.println("Content-Length: " + len);

        if (len > 0) {
            System.out.println("Downloading PDF...");

            InputStream input = uc.getInputStream();
            int c;
            int i = 0;

            while ((c = input.read()) != -1 && i < len) {
                fout.write(c);
                i++;
            }

            input.close();
            fout.close();
            System.out.println("Download complete.");
        } else {
            System.out.println("No Content Available");
        }
    }
}