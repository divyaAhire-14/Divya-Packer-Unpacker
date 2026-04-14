package MarvellousPackerUnpacker;

import java.io.*;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class MarvellousPacker {
    private String PackName;
    private String DirName;

    public MarvellousPacker(String A, String B) {
        this.PackName = A;
        this.DirName = B;
    }

    private byte[] encrypt(byte[] data, String password) throws Exception {
        SecretKeySpec key = new SecretKeySpec(password.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, key);
        return cipher.doFinal(data);
    }

    public void PackingActivity(String password) {
        try {
            File folder = new File(DirName);
            File[] files = folder.listFiles();

            FileOutputStream fos = new FileOutputStream(PackName);
            DataOutputStream dos = new DataOutputStream(fos);

            for (File file : files) {
                if (file.isFile()) {
                    String name = file.getName();
                    byte[] nameBytes = name.getBytes();

                    FileInputStream fis = new FileInputStream(file);
                    byte[] data = new byte[(int) file.length()];
                    fis.read(data);

                    // 🔐 AES Encrypt
                    data = encrypt(data, password);

                    dos.writeInt(nameBytes.length);
                    dos.write(nameBytes);
                    dos.writeInt(data.length);
                    dos.write(data);

                    fis.close();
                }
            }

            dos.close();
            System.out.println("Packing Done!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}