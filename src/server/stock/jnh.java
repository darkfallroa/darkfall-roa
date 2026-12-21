// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.w3c.dom.Document;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFMinimapGeneratorConfig;

public class jnh {
    public static void a(SFMinimapGeneratorConfig sFMinimapGeneratorConfig) {
        XStream xStream = new XStream(new DomDriver());
        jnh.b(xStream);
        String string = xStream.toXML(sFMinimapGeneratorConfig);
        Document document = jqv.pM(string);
        String string2 = hip.igT + "xml-files/worldbuilder/minimap_config.xml";
        gbw.b(document, new jtz(string2));
    }

    public static SFMinimapGeneratorConfig bSF() {
        Object object;
        XStream xStream = new XStream(new DomDriver());
        jnh.b(xStream);
        String string = "";
        try {
            object = hip.igT + "xml-files/worldbuilder/minimap_config.xml";
            string = kqo.qH((String)object);
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new iyg(fileNotFoundException);
        }
        catch (IOException iOException) {
            throw new iyg(iOException);
        }
        object = xStream.fromXML(string);
        assert (object instanceof SFMinimapGeneratorConfig);
        return (SFMinimapGeneratorConfig)object;
    }

    private static void b(XStream xStream) {
        xStream.setMode(1001);
        xStream.setClassLoader(igi.iQm);
        Annotations.configureAliases(xStream, SFMinimapGeneratorConfig.class);
    }
}

