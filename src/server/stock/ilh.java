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
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfigTextTemplate;

public class ilh {
    public static void bFU() {
        XStream xStream = new XStream(new DomDriver());
        xStream.setMode(1001);
        Annotations.configureAliases(xStream, SFChatEntryConfig.class);
        xStream.useAttributeFor(SFChatEntryConfigTextTemplate.class, "Value");
        String string = xStream.toXML(hsj.bwt());
        Document document = jqv.pM(string);
        String string2 = hip.igS + "xml-files/client/chat/" + "chatlogconfig.xml";
        gbw.b(document, new jtz(string2));
    }

    public static void bFV() {
        Object object;
        XStream xStream = new XStream(new DomDriver());
        xStream.setClassLoader(igi.iQm);
        xStream.setMode(1001);
        Annotations.configureAliases(xStream, SFChatEntryConfig.class);
        Annotations.configureAliases(xStream, SFChatEntryConfigTextTemplate.class);
        String string = "";
        try {
            object = "xml-files/client/chat/chatlogconfig.xml";
            string = kqo.qF((String)object);
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new iyg(fileNotFoundException);
        }
        catch (IOException iOException) {
            throw new iyg(iOException);
        }
        object = xStream.fromXML(string);
        assert (object instanceof SFChatEntryConfig);
        hsj.bwt().copyFrom((SFChatEntryConfig)object);
    }
}

