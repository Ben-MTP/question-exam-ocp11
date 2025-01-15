package com.core.storingdata;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author manhkm
 * @created 15/1/2025
 * @project question-exam
 * @description:
 */
public class StoringDataEx {
    public static void main(String[] args) {
        // Tạo danh sách dữ liệu:
//         List<Gorilla> list = generateSourceData();

        // Tạo file số liệu đích:
        File dataFile = new File("2-chapter-8-nio/data/gorilla-data.cer");

        // Chuyển dữ liệu vào file:
//         saveToFile(list, dataFile);

        // Lấy dữ liệu từ file:
        List<Gorilla> result = readFromFile(dataFile);

        // In ra thông tin dữ liệu:
        printSourceData(result);
    }

    /**
     * Đọc dữ liệu từ file số liệu:
     * Từ dòng tổng số bản ghi ghi trong data -> duyệt dữ liệu chính -> in ra màn hình
     * @param dataFile
     * @return
     */
    private static List<Gorilla> readFromFile(File dataFile) {
        var gorillas = new ArrayList<Gorilla>();
        try (var in = new ObjectInputStream(new BufferedInputStream(new FileInputStream(dataFile)))) {
            int count = in.readInt(); // Đọc số lượng object
            for (int i = 0; i < count; i++) {
                var object = in.readObject();
                if (object instanceof Gorilla) {
                    gorillas.add((Gorilla) object);
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        return gorillas;
    }

    private static void printSourceData(List<Gorilla> result) {
        for (Gorilla gorilla : result) {
            System.out.println(gorilla);
        }
        System.out.println("Print Source Data total: " + result.size() + " item");
    }

    private static List<Gorilla> readFromFileBK(File dataFile) {
        var gorillas = new ArrayList<Gorilla>();
        try (var in = new ObjectInputStream(new BufferedInputStream(new FileInputStream(dataFile)))) {
            while (true) {
                try {
                    var object = in.readObject();
                    if (object instanceof Gorilla) {
                        gorillas.add((Gorilla) object);
                    }
                } catch (EOFException e) {
                    // Kết thúc đọc file:
                    System.out.println("Ending of file");
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        return gorillas;
    }

    private static void saveToFile(List<Gorilla> gorillas, File dataFile) {
        try (var out = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(dataFile)))) {
            /**
             * TODO: Ghi thêm tổng số bản ghi được tạo:
             * Từ đó lấy được tổng số bản ghi, phục vụ cho việc đọc sau này.
             */
            out.writeInt(gorillas.size());
            for (Gorilla gorilla : gorillas) {
                out.writeObject(gorilla);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static List<Gorilla> generateSourceData() {
        int size = 10;
        List<Gorilla> data = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            Gorilla gorilla = new Gorilla("Name_" + i, 18 + i);
            data.add(gorilla);
        }

        System.out.println("Total Generated: " + data.size() + " , detail: " + data);
        return data;
    }
}
