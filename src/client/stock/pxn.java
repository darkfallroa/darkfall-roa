// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.w3c.dom.Document;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFMinimapGeneratorConfig;
import spenefett.util.SFDarkfallConfig;

public class pxn {
    public static void aaa(SFMinimapGeneratorConfig sFMinimapGeneratorConfig) {
        XStream xStream = new XStream(new DomDriver());
        pxn.aab(xStream);
        String string = xStream.toXML(sFMinimapGeneratorConfig);
        Document document = lrq.bfy(string);
        String string2 = SFDarkfallConfig.bprh + "xml-files/worldbuilder/minimap_config.xml";
        lrr.aaa(document, new lqo(string2));
    }

    public static SFMinimapGeneratorConfig ugr() {
        Object object;
        XStream xStream = new XStream(new DomDriver());
        pxn.aab(xStream);
        String string = "";
        try {
            object = SFDarkfallConfig.bprh + "xml-files/worldbuilder/minimap_config.xml";
            string = lqq.bez((String)object);
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new acf(fileNotFoundException);
        }
        catch (IOException iOException) {
            throw new acf(iOException);
        }
        object = xStream.fromXML(string);
        assert (object instanceof SFMinimapGeneratorConfig);
        return (SFMinimapGeneratorConfig)object;
    }

    private static void aab(XStream xStream) {
        xStream.setMode(1001);
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{SFMinimapGeneratorConfig.class});
        xStream.processAnnotations(SFMinimapGeneratorConfig.class);
    }
}

