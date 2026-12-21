// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public final class Home {
    public static final String PROPERTY = "dfhost.home";
    public static final String WORKSPACE = Home.findWorkspace();
    public static final String ROOT = Home.root(System.getProperty("dfhost.home"));
    private static final List<String[]> LAYOUT = WORKSPACE == null ? new ArrayList() : Home.layout64();

    private Home() {
    }

    static String root(String string) {
        if (string == null || string.trim().length() == 0) {
            return Home.defaultRoot();
        }
        String string2 = string.trim().replace('\\', '/');
        while (string2.length() > 1 && string2.endsWith("/") && !string2.endsWith(":/")) {
            string2 = string2.substring(0, string2.length() - 1);
        }
        return string2;
    }

    static String defaultRoot() {
        if (WORKSPACE != null) {
            return WORKSPACE + "/64bit/Client";
        }
        return Home.root(new File(System.getProperty("user.dir", ".")).getAbsolutePath());
    }

    public static String path(String string) {
        String string2 = string.replace('\\', '/');
        String string3 = Home.mapLegacy(string2);
        return string3 != null ? string3 : ROOT + "/" + string2;
    }

    public static String win(String string) {
        return (string == null ? ROOT : Home.path(string)).replace('/', '\\');
    }

    static String mapLegacy(String string) {
        if (WORKSPACE == null || LAYOUT.isEmpty()) {
            return null;
        }
        if (new File(ROOT, "Source/server_host").isDirectory()) {
            return null;
        }
        String string2 = "@32/" + string;
        for (String[] stringArray : LAYOUT) {
            String string3;
            String string4 = string3 = stringArray[0].endsWith("*") ? stringArray[0].substring(0, stringArray[0].length() - 1) : stringArray[0];
            boolean bl = stringArray[0].endsWith("*") ? string2.regionMatches(true, 0, string3, 0, string3.length()) : string2.equalsIgnoreCase(string3) || string2.regionMatches(true, 0, string3 + "/", 0, string3.length() + 1);
            if (!bl) continue;
            if (string3.equals("@32")) {
                return null;
            }
            return WORKSPACE + "/" + stringArray[1] + string2.substring(string3.length());
        }
        return null;
    }

    static String findWorkspace() {
        ArrayList<File> arrayList = new ArrayList<File>();
        try {
            arrayList.add(new File(Home.class.getProtectionDomain().getCodeSource().getLocation().toURI()));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        arrayList.add(new File(System.getProperty("user.dir", ".")));
        for (File file : arrayList) {
            for (File file2 = file.getAbsoluteFile(); file2 != null; file2 = file2.getParentFile()) {
                if (!new File(file2, "dfi_layout.tsv").isFile()) continue;
                return file2.getAbsolutePath().replace('\\', '/');
            }
        }
        return null;
    }

    static List<String[]> layout64() {
        ArrayList<String[]> arrayList = new ArrayList<String[]>();
        arrayList.add(new String[]{"@32/Source/server_host", "64bit/Server/server"});
        arrayList.add(new String[]{"@32/Source/catalog", "64bit/Server/catalog"});
        return arrayList;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static List<String[]> readLayout(File file) {
        String[] stringArray;
        ArrayList<String[]> arrayList = new ArrayList<String[]>();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((InputStream)new FileInputStream(file), "UTF-8"));
            try {
                String string;
                while ((string = bufferedReader.readLine()) != null) {
                    if (string.length() == 0 || string.startsWith("#") || !string.startsWith("@32") || (stringArray = string.split("\t")).length < 2) continue;
                    arrayList.add(new String[]{stringArray[0], stringArray[1]});
                }
            }
            finally {
                bufferedReader.close();
            }
        }
        catch (Exception exception) {
            return arrayList;
        }
        for (int i = 1; i < arrayList.size(); ++i) {
            for (int j = i; j > 0 && ((String[])arrayList.get(j))[0].length() > ((String[])arrayList.get(j - 1))[0].length(); --j) {
                stringArray = (String[])arrayList.get(j);
                arrayList.set(j, (String[])arrayList.get(j - 1));
                arrayList.set(j - 1, stringArray);
            }
        }
        return arrayList;
    }
}

