// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class dtw {
    private static final String eEo = "dflauncher.conf";
    private static final boolean bX = false;

    public static void ava() {
        try {
            int n2;
            String string = "cmd.exe /c \".\\Darkfall\\scripts\\commit-zones.bat\"";
            Process process = Runtime.getRuntime().exec("cmd.exe /c \".\\Darkfall\\scripts\\commit-zones.bat\"");
            InputStream inputStream = process.getInputStream();
            while ((n2 = inputStream.read()) != -1) {
                System.out.print((char)n2);
            }
            inputStream.close();
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public static void a(String string, Map map2, int n2, jra jra2) {
        Object object;
        jtz jtz2;
        if (!(string = string.toLowerCase()).endsWith("_empty")) {
            string = string + "_empty";
        }
        if (!(jtz2 = new jtz(hip.igT + "level/" + "empty/" + string + ".lvl")).exists()) {
            return;
        }
        ArrayList arrayList = kvs.cgy();
        kic kic2 = new kic("empty/" + jtz2.getName(), n2);
        kic2.a(jra2);
        arrayList.add(kic2);
        fzs fzs2 = new fzs();
        fzs2.ax(arrayList);
        fzs2.kd(string);
        if (map2.containsKey(string) && fzs2.equals(object = (fzs)map2.get(string))) {
            return;
        }
        map2.put(fzs2.aZM(), fzs2);
        object = new aah();
        ((aah)object).a(map2);
    }

    public static void b(String string, Map map2, int n2, jra jra2) {
        Object object;
        List list;
        string = string.toLowerCase();
        jtz jtz2 = new jtz(hip.igT + "level/" + string + ".lvl");
        if (!jtz2.exists()) {
            return;
        }
        fzs fzs2 = (fzs)map2.get(string);
        if (fzs2 == null) {
            fzs2 = new fzs();
        }
        if ((list = fzs2.aZL()) == null) {
            list = kvs.cgy();
        }
        kic kic2 = new kic(jtz2.getName(), n2);
        kic2.a(jra2);
        list.remove(kic2);
        list.add(0, kic2);
        fzs2.ax(list);
        fzs2.kd(string);
        map2.put(fzs2.aZM(), fzs2);
        if (string.contains("_dungeon")) {
            object = string.substring(0, string.indexOf("_dungeon"));
            fzs fzs3 = (fzs)map2.get(object);
            List list2 = fzs3.aZL();
            list2.remove(kic2);
            list2.add(kic2);
            fzs3.ax(list2);
            map2.put(object, fzs3);
        }
        object = new aah();
        ((aah)object).a(map2);
    }

    public static exw avb() {
        jtz jtz2 = new jtz(eEo);
        if (!jtz2.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(eEo);
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            exw exw2 = (exw)objectInputStream.readObject();
            return exw2;
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        catch (ClassNotFoundException classNotFoundException) {
            classNotFoundException.printStackTrace();
        }
        return null;
    }

    public static boolean i(String string, boolean bl2) {
        string = string.toLowerCase();
        boolean bl3 = false;
        jtz jtz2 = null;
        jtz2 = bl2 ? new jtz(hip.igT + "level/" + "empty/" + string + "_empty.lvl") : new jtz(hip.igT + "level/" + string + ".lvl");
        return jtz2.exists();
    }

    public static void a(exw exw2) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(eEo);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(exw2);
            objectOutputStream.flush();
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }
}

