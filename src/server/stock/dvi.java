// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.regex.Pattern;
import org.w3c.dom.Document;

public class dvi {
    public static String[] egH;

    public static boolean I(jtz jtz2) {
        if (egH == null) {
            try {
                dvi.awk();
            }
            catch (iyg iyg2) {
                iyg2.printStackTrace();
                return false;
            }
        }
        jtz jtz3 = new jtz(hip.igT + "xml/shader/");
        jtz[] jtzArray = jtz3.a(new fyp("xml"));
        String string = jtz2.getName().toLowerCase();
        for (String string2 : egH) {
            if (!Pattern.matches(string2, string)) continue;
            return true;
        }
        return false;
    }

    public static void awj() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        String string = xStream.toXML(egH);
        Document document = jqv.pM(string);
        String string2 = hip.igT + "xml-files/worldbuilder/object_blacklist.xml";
        gbw.b(document, new jtz(string2));
    }

    public static void awk() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        String string = hip.igT + "xml-files/worldbuilder/object_blacklist.xml";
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

