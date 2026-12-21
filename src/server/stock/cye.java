// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.w3c.dom.Document;

public class cye {
    public static String[] egH;

    public static List alO() {
        if (egH == null) {
            try {
                cye.alQ();
            }
            catch (iyg iyg2) {
                iyg2.printStackTrace();
                return kvs.cgy();
            }
        }
        jtz jtz2 = new jtz(hip.igT + "xml/shader/");
        jtz[] jtzArray = jtz2.a(new fyp("xml"));
        ArrayList arrayList = kvs.cgy();
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            String string = jtzArray[i2].getName().toLowerCase();
            boolean bl2 = true;
            if (!string.startsWith("shader")) {
                bl2 = false;
            } else {
                for (String string2 : egH) {
                    if (!Pattern.matches(string2, string)) continue;
                    bl2 = false;
                }
            }
            if (!bl2) continue;
            arrayList.add(string);
        }
        return arrayList;
    }

    public static void alP() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        String string = xStream.toXML(egH);
        Document document = jqv.pM(string);
        String string2 = hip.igT + "xml-files/worldbuilder/shaderexclusion.xml";
        gbw.b(document, new jtz(string2));
    }

    private static void alQ() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        String string = hip.igT + "xml-files/worldbuilder/shaderexclusion.xml";
        string = string.toLowerCase();
        String string2 = "";
        try {
            string2 = kqo.qH(string);
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
        assert (string2.length() > 0);
        Object object = xStream.fromXML(string2);
        assert (object instanceof String[]);
        egH = (String[])object;
    }
}

