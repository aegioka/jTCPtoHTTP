package dev.aegio;

import java.io.FileInputStream;
import java.io.IOException;

class Main {
    public static void main(String[] args) {
        try (
                FileInputStream fi = new FileInputStream("src/main/resources/messages.txt")
        ) {

            byte[] buffer = new byte[8];
            int n;
            StringBuilder currLine = new StringBuilder();
            while ((n = fi.read(buffer)) != -1) {
                String read = new String(buffer, 0, n);
                String[] parts = read.split("\n", -1);

                for (int i = 0; i < parts.length - 1; i++) {
                    currLine.append(parts[i]);
                    System.out.printf("read: %s%n", currLine);
                    currLine.setLength(0);
                }

                currLine.append(parts[parts.length - 1]);
            }
            if (!currLine.isEmpty()) {
                System.out.printf("read: %s%n", currLine);
            }
        } catch (IOException e) {
            String err = String.format("error: %s", e.getMessage());
            System.out.println(err);
        }
    }

}
