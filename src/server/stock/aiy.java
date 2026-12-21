// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;

public class aiy {
    public static final String aCf = hip.igT + "xml-files/server/quests/" + "StoryLines.xml";
    public static final String aCg = "xml-files/server/quests/StoryLines.xml";
    public List aCh = kvs.cgy();
    private XStream nc;

    public aiy() {
        this.xb();
    }

    private void wZ() {
        if (this.nc != null) {
            return;
        }
        this.nc = new XStream(new DomDriver());
        this.nc.setClassLoader(igi.iQm);
        Annotations.configureAliases(this.nc, aiy.class);
    }

    private void cg(String string) {
        if (!this.aCh.contains(string)) {
            this.aCh.add(string);
        }
    }

    private void ch(String string) {
        if (!this.aCh.contains(string)) {
            this.aCh.remove(string);
        }
    }

    private void xa() {
        this.wZ();
        String string = this.nc.toXML(this.aCh);
        Document document = jqv.pM(string);
        gbw.b(document, new jtz(aCf));
    }

    public void xb() {
        this.wZ();
        String string = "";
        try {
            string = kqo.qF(aCg);
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        Object object = this.nc.fromXML(string);
        assert (object instanceof ArrayList);
        this.aCh = (ArrayList)object;
    }
}

