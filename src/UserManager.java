package src;

import src.entities.User;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class UserManager {
    public static void showData() {
        File myFile = new File("data/data.txt");
        try {
            if (!myFile.exists()) {
                throw new FileNotFoundException("File not found: " + myFile.getAbsolutePath());
            }

            FileReader fr = new FileReader(myFile);
            BufferedReader br = new BufferedReader(fr);
            String line;
            List<User> users = new ArrayList<>();
            while ((line = br.readLine()) != null) {
                String[] text = line.split(",");
                User user = new User();
                user.setId(text[0]);
                user.setName(text[1]);
                user.setEmail(text[2]);
                user.setPhone(text[3]);
                user.setAddress(text[4]);
                users.add(user);
            }
            br.close();

            for (User u: users){
                System.out.println(u);
            }

        }catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void addUser() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter name: ");
        String name = scanner.nextLine();
        System.out.println("Enter email: ");
        String email = scanner.nextLine();
        System.out.println("Enter phone: ");
        String phone = scanner.nextLine();
        System.out.println("Enter address: ");
        String address = scanner.nextLine();
        UUID id = UUID.randomUUID();
        String line = id + "," + name + "," + email + "," + phone + "," + address;

        File myFile = new File("data/data.txt");
        try {
            if (!myFile.exists()) {
                throw new FileNotFoundException("File not found: " + myFile.getAbsolutePath());
            }
            FileWriter fw = new FileWriter(myFile, true);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write(line);
            bw.newLine();
            bw.close();

        }catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
