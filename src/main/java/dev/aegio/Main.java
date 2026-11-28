package dev.aegio;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Main {
    public static void main(String []args){
        try(
                FileInputStream fi = new FileInputStream("src/main/resources/messages.txt");
                ){

            byte[] buffer = new byte[8];
            int n;
            while ((n = fi.read(buffer,0,8))!= -1){
                System.out.print(new String(buffer, 0, n));
            }
        }
        catch (IOException e){
            String err = String.format("error: %s", e.getMessage());
            System.out.println(err);
        }
    }

}
