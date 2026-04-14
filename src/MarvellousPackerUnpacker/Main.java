package MarvellousPackerUnpacker;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter Directory Name:");
        String dir = sobj.nextLine();

        System.out.println("Enter Packed File Name:");
        String pack = sobj.nextLine();

        System.out.println("Enter Password:");
        String password = sobj.nextLine();

        MarvellousPacker mobj = new MarvellousPacker(pack, dir);
        mobj.PackingActivity(password);

        System.out.println("Packing Done Successfully!");

        MarvellousUnpacker uobj = new MarvellousUnpacker(pack);
        uobj.UnpackingActivity(password);

        System.out.println("Unpacking Done Successfully!");

        // ✅ close scanner (removes warning)
        sobj.close();
    }
}