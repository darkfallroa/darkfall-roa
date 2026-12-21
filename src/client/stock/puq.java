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
import org.w3c.dom.Document;
import spenefett.util.SFDarkfallConfig;

public class puq {
    public static final String cbom = SFDarkfallConfig.bprh + "xml-files/server/quests/StoryLines.xml";
    public static final String cbon = "xml-files/server/quests/StoryLines.xml";
    public List cboo = ner.rzj();
    private XStream bhsw;

    public puq() {
        this.uew();
    }

    private void aeo() {
        if (this.bhsw != null) {
            return;
        }
        this.bhsw = new XStream(new DomDriver());
        this.bhsw.setClassLoader(NativeClassLoader.Instance);
        this.bhsw.allowTypes(new Class[]{puq.class});
        this.bhsw.processAnnotations(puq.class);
    }

    private void byd(String string) {
        if (!this.cboo.contains(string)) {
            this.cboo.add(string);
        }
    }

    private void bye(String string) {
        if (!this.cboo.contains(string)) {
            this.cboo.remove(string);
        }
    }

    private void uev() {
        this.aeo();
        String string = this.bhsw.toXML(this.cboo);
        Document document = lrq.bfy(string);
        lrr.aaa(document, new lqo(cbom));
    }

    public void uew() {
        this.aeo();
        String string = "";
        try {
            string = lqq.bex(cbon);
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        Object object = this.bhsw.fromXML(string);
        assert (object instanceof ArrayList);
        this.cboo = (ArrayList)object;
    }
}

