// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.webgate;

import dfhost.Home;
import dfhost.webgate.ClanHtml;
import dfhost.webgate.ClanWebHost;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.LinkedHashMap;

public final class ClanSamples {
    private ClanSamples() {
    }

    public static void main(String[] stringArray) throws Exception {
        int n;
        Object[] objectArray;
        File file = new File(stringArray.length > 0 ? stringArray[0] : Home.path("data/webgate_xml"));
        File file2 = new File(stringArray.length > 1 ? stringArray[1] : Home.path("Source/server_host/webgate_samples"));
        File file3 = new File(stringArray.length > 2 ? stringArray[2] : Home.path("Source/server_host/webgate_static"));
        file2.mkdirs();
        File file4 = new File(file2, "static");
        file4.mkdirs();
        Object[] objectArray2 = file3.listFiles();
        if (objectArray2 != null) {
            objectArray = objectArray2;
            int n2 = objectArray.length;
            for (n = 0; n < n2; ++n) {
                Object[] objectArray3 = objectArray[n];
                if (!objectArray3.getName().endsWith(".png")) continue;
                ClanSamples.write(new File(file4, objectArray3.getName()), ClanWebHost.readFile((File)objectArray3));
            }
        }
        if ((objectArray = file.listFiles()) == null) {
            System.err.println("no such directory: " + file);
            return;
        }
        Arrays.sort(objectArray);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<!DOCTYPE html>\n<html><head><meta http-equiv='Content-Type' content='text/html; charset=UTF-8'/><title>Web gate pages</title>").append("<style>body{background:#111316;color:#e8ecf1;font-family:'Segoe UI',Tahoma,Arial,sans-serif;margin:20px;}h1{font-weight:normal;}").append(".p{display:inline-block;vertical-align:top;margin:0 18px 22px 0;}.p div{font-size:12px;color:#9aa4b1;margin-bottom:5px;}").append("iframe{width:490px;height:480px;border:1px solid #4a5260;border-radius:6px;background:#1a1d22;}a{color:#9cc3ff;}</style></head><body>").append("<h1>Darkfall Infinite - journal and clan pages</h1><p>Each frame is the in-game window size (490 x 480). Rendered by ClanSamples from ").append(ClanHtml.h(file.getPath())).append(".</p>");
        n = 0;
        for (Object object : objectArray) {
            Object object2;
            if (!((File)object).getName().endsWith(".xml")) continue;
            String string = new String(ClanWebHost.readFile((File)object), "UTF-8");
            LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
            int n3 = string.indexOf("<!-- params:");
            if (n3 >= 0) {
                int n4 = string.indexOf("-->", n3);
                ClanWebHost.parseQuery(string.substring(n3 + 12, n4).trim(), linkedHashMap);
            }
            String string2 = ((File)object).getName().substring(0, ((File)object).getName().length() - 4);
            if (!linkedHashMap.containsKey("RequestOwner")) {
                linkedHashMap.put("RequestOwner", string2.startsWith("WRYIP") ? "WRYIP" : "QETUO");
            }
            if (!linkedHashMap.containsKey("WebGateRequest")) {
                object2 = string2.split("_");
                linkedHashMap.put("WebGateRequest", ((String[])object2).length > 1 ? object2[1] : "1");
            }
            linkedHashMap.put("CharacterKey", "SAMPLE");
            object2 = (String)linkedHashMap.remove("page");
            String string3 = "nokey".equals(object2) ? ClanHtml.noKeyPage() : ("error".equals(object2) ? ClanHtml.errorPage("The clan server (WebGate node) did not answer within 20 s.", linkedHashMap) : ClanHtml.render(string, linkedHashMap, "true".equals(linkedHashMap.remove("raw"))));
            string3 = ClanSamples.standalone(string3);
            ClanSamples.write(new File(file2, string2 + ".html"), string3.getBytes("UTF-8"));
            stringBuilder.append("<div class='p'><div><a href='").append(string2).append(".html'>").append(ClanHtml.h(string2)).append("</a></div><iframe src='").append(string2).append(".html'></iframe></div>");
            ++n;
        }
        stringBuilder.append("</body></html>");
        ClanSamples.write(new File(file2, "index.html"), stringBuilder.toString().getBytes("UTF-8"));
        System.out.println("rendered " + n + " pages into " + file2);
    }

    static String standalone(String string) {
        int n = string.indexOf("<link rel='stylesheet'");
        if (n >= 0) {
            int n2 = string.indexOf("/>", n) + 2;
            string = string.substring(0, n) + "<style type='text/css'>" + ClanHtml.css() + "</style>" + string.substring(n2);
        }
        return string.replace("src='/static/", "src='static/");
    }

    static void write(File file, byte[] byArray) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            ((OutputStream)fileOutputStream).write(byArray);
        }
        finally {
            ((OutputStream)fileOutputStream).close();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static byte[] read(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int n;
            byte[] byArray = new byte[(int)file.length()];
            for (int i = 0; i < byArray.length && (n = ((InputStream)fileInputStream).read(byArray, i, byArray.length - i)) >= 0; i += n) {
            }
            byte[] byArray2 = byArray;
            return byArray2;
        }
        finally {
            ((InputStream)fileInputStream).close();
        }
    }
}

