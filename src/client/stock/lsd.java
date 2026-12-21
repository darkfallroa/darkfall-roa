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
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfigTextTemplate;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

public class lsd {
    public static void qno() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setMode(1001);
        xStream.allowTypes(new Class[]{SFChatEntryConfig.class});
        xStream.processAnnotations(SFChatEntryConfig.class);
        xStream.useAttributeFor(SFChatEntryConfigTextTemplate.class, "Value");
        String string = xStream.toXML(SFGamelogicInfo.sdi());
        Document document = lrq.bfy(string);
        String string2 = SFDarkfallConfig.bprg + "xml-files/client/chat/chatlogconfig.xml";
        lrr.aaa(document, new lqo(string2));
    }

    public static void qnp() {
        Object object;
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        Class[] classArray = new Class[]{SFChatEntryConfig.class, SFChatEntryConfigTextTemplate.class};
        xStream.allowTypes(classArray);
        xStream.setMode(1001);
        xStream.processAnnotations(classArray);
        String string = "";
        try {
            object = "xml-files/client/chat/chatlogconfig.xml";
            string = lqq.bex((String)object);
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new acf(fileNotFoundException);
        }
        catch (IOException iOException) {
            throw new acf(iOException);
        }
        object = xStream.fromXML(string);
        assert (object instanceof SFChatEntryConfig);
        SFGamelogicInfo.sdi().copyFrom((SFChatEntryConfig)object);
    }
}

