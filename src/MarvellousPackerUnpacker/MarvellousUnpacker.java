package MarvellousPackerUnpacker;

import java.io.*;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class MarvellousUnpacker {
    private String PackName;

    public MarvellousUnpacker(String A) {
        this.PackName = A;
    }

    private byte[] decrypt(byte[] data, String password) throws Exception {
        SecretKeySpec key = new SecretKeySpec(password.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, key);
        return cipher.doFinal(data);
    }

    public void UnpackingActivity(String password) {
        try {
            FileInputStream fis = new FileInputStream(PackName);
            DataInputStream dis = new DataInputStream(fis);

            while (dis.available() > 0) {
                int nameLength = dis.readInt();
                byte[] nameBytes = new byte[nameLength];
                dis.readFully(nameBytes);
                String fileName = new String(nameBytes);

                int fileSize = dis.readInt();
                byte[] data = new byte[fileSize];
                dis.readFully(data);

                // 🔓 AES Decrypt
                data = decrypt(data, password);

                FileOutputStream fos = new FileOutputStream("output/" + fileName);
                fos.write(data);
                fos.close();
            }

            dis.close();
            System.out.println("Unpacking Done!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}