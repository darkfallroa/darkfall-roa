// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.dflauncher.SFDarkfallLauncherConstants;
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
import spenefett.util.SFDarkfallConfig;

public class aaa {
    private static final String abe = "dflauncher.conf";
    private static final boolean abf = false;

    public static void aab() {
        try {
            int n;
            String string = "cmd.exe /c \".\\Darkfall\\scripts\\commit-zones.bat\"";
            Process process = Runtime.getRuntime().exec("cmd.exe /c \".\\Darkfall\\scripts\\commit-zones.bat\"");
            InputStream inputStream = process.getInputStream();
            while ((n = inputStream.read()) != -1) {
                System.out.print((char)n);
            }
            inputStream.close();
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    public static void aaa(String object, Map map2, int n, cfo cfo2) {
        Object object2;
        lqo lqo2;
        if (!((String)(object = ((String)object).toLowerCase())).endsWith("_empty")) {
            object = (String)object + "_empty";
        }
        if (!(lqo2 = new lqo(SFDarkfallConfig.bprh + "level/empty/" + (String)object + ".lvl")).exists()) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        cfp cfp2 = new cfp("empty/" + lqo2.getName(), n);
        cfp2.aaa(cfo2);
        arrayList.add(cfp2);
        cgb cgb2 = new cgb();
        cgb2.ach(arrayList);
        cgb2.amg((String)object);
        if (map2.containsKey(object) && cgb2.equals(object2 = (cgb)map2.get(object))) {
            return;
        }
        map2.put(cgb2.fuy(), cgb2);
        object2 = new lwl();
        ((lwl)object2).abd(map2);
    }

    public static void aab(String string, Map map2, int n, cfo cfo2) {
        Object object;
        List list;
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "level/" + (string = string.toLowerCase()) + ".lvl");
        if (!lqo2.exists()) {
            return;
        }
        cgb cgb2 = (cgb)map2.get(string);
        if (cgb2 == null) {
            cgb2 = new cgb();
        }
        if ((list = cgb2.fux()) == null) {
            list = ner.rzj();
        }
        cfp cfp2 = new cfp(lqo2.getName(), n);
        cfp2.aaa(cfo2);
        list.remove(cfp2);
        list.add(0, cfp2);
        cgb2.ach(list);
        cgb2.amg(string);
        map2.put(cgb2.fuy(), cgb2);
        if (string.contains("_dungeon")) {
            object = string.substring(0, string.indexOf("_dungeon"));
            cgb cgb3 = (cgb)map2.get(object);
            List list2 = cgb3.fux();
            list2.remove(cfp2);
            list2.add(cfp2);
            cgb3.ach(list2);
            map2.put(object, cgb3);
        }
        object = new lwl();
        ((lwl)object).abd(map2);
    }

    public static SFDarkfallLauncherConstants aac() {
        lqo lqo2 = new lqo(abe);
        if (!lqo2.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(abe);
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            SFDarkfallLauncherConstants sFDarkfallLauncherConstants = (SFDarkfallLauncherConstants)objectInputStream.readObject();
            return sFDarkfallLauncherConstants;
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

    public static boolean aaa(String string, boolean bl) {
        string = string.toLowerCase();
        boolean bl2 = false;
        lqo lqo2 = null;
        lqo2 = bl ? new lqo(SFDarkfallConfig.bprh + "level/empty/" + string + "_empty.lvl") : new lqo(SFDarkfallConfig.bprh + "level/" + string + ".lvl");
        return lqo2.exists();
    }

    public static void aaa(SFDarkfallLauncherConstants sFDarkfallLauncherConstants) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(abe);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(sFDarkfallLauncherConstants);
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

