package classob; 

import java.util.Scanner;

public class googleDrive {
    String fileName;

    void uploadFile(String name) {
        fileName = name;
        System.out.println("File uploaded: " + fileName);
    }

    void downloadFile() {
        if (fileName != null) {
            System.out.println("Downloading file: " + fileName);
            System.out.println("File downloaded.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        googleDrive myDrive = new googleDrive();

        System.out.print("Enter file name: ");
        String name = sc.nextLine();

        myDrive.uploadFile(name);
        myDrive.downloadFile();

        sc.close();
    }
}
