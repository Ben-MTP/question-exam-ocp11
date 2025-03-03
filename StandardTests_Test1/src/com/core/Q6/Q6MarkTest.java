package com.core.Q6;

import java.io.*;

/**
 * @author manhkm
 * @created 27/2/2025
 * @project StandardTests_Test1
 * @description:
 */
public class Q6MarkTest {
    public static void main(String[] args) {
        try(Reader r = new BufferedReader(new FileReader("D:\\manhkm\\java-feature\\question-exam\\StandardTests_Test1\\temp\\test.txt"))) {
            if(r.markSupported()) {
                BufferedReader in = (BufferedReader) r;
                System.out.print(in.readLine());
                in.mark(1);
                System.out.print(in.readLine());
                System.out.print(in.readLine());
                System.out.print(in.readLine());
                System.out.print(in.readLine());
                System.out.print(in.readLine());
                System.out.print(in.readLine());
                System.out.print(in.readLine());
//                System.out.print(in.readLine());
//                System.out.print(in.readLine());
                in.reset();
                System.out.print(in.readLine());
                in.reset();
                System.out.println(in.readLine());
            } else {
                System.out.println("Mark Not Supported...");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
