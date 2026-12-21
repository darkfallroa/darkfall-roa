// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.regex.Pattern;
import org.w3c.dom.Document;
import spenefett.util.SFDarkfallConfig;

public class pxi {
    public static String[] cbta;

    public static boolean acn(lqo lqo2) {
        if (cbta == null) {
            try {
                pxi.ugp();
            }
            catch (acf acf2) {
                acf2.printStackTrace();
                return false;
            }
        }
        lqo lqo3 = new lqo(SFDarkfallConfig.bprh + "xml/shader/");
        lqo[] lqoArray = lqo3.aaa(new lrb("xml"));
        String string = lqo2.getName().toLowerCase();
        for (String string2 : cbta) {
            if (!Pattern.matches(string2, string)) continue;
            return true;
        }
        return false;
    }

    public static void ugo() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        String string = xStream.toXML(cbta);
        Document document = lrq.bfy(string);
        String string2 = SFDarkfallConfig.bprh + "xml-files/worldbuilder/object_blacklist.xml";
        lrr.aaa(document, new lqo(string2));
    }

    public static void ugp() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        Object object = SFDarkfallConfig.bprh + "xml-files/worldbuilder/object_blacklist.xml";
        object = ((String)object).toLowerCase();
        String string = "";
        try {
            string = lqq.bez((String)object);
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
        assert (string.length() > 0);
        Object object2 = xStream.fromXML(string);
        assert (object2 instanceof String[]);
        cbta = (String[])object2;
    }
}

