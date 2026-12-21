// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.w3c.dom.Document;
import spenefett.util.SFDarkfallConfig;

public class pxw {
    public static String[] cbta;

    public static List ugt() {
        if (cbta == null) {
            try {
                pxw.ugv();
            }
            catch (acf acf2) {
                acf2.printStackTrace();
                return ner.rzj();
            }
        }
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml/shader/");
        lqo[] lqoArray = lqo2.aaa(new lrb("xml"));
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < lqoArray.length; ++i) {
            String string = lqoArray[i].getName().toLowerCase();
            boolean bl = true;
            if (!string.startsWith("shader")) {
                bl = false;
            } else {
                for (String string2 : cbta) {
                    if (!Pattern.matches(string2, string)) continue;
                    bl = false;
                }
            }
            if (!bl) continue;
            arrayList.add(string);
        }
        return arrayList;
    }

    public static void ugu() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        String string = xStream.toXML(cbta);
        Document document = lrq.bfy(string);
        String string2 = SFDarkfallConfig.bprh + "xml-files/worldbuilder/shaderexclusion.xml";
        lrr.aaa(document, new lqo(string2));
    }

    private static void ugv() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        Object object = SFDarkfallConfig.bprh + "xml-files/worldbuilder/shaderexclusion.xml";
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

