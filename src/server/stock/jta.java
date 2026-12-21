// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import spenefett.gamelogic.framework.object.event.SFGlobalEvent;

public class jta
extends izh {
    private String jPY = "";
    private boolean jPZ = true;
    private SFGlobalEvent jQa = null;

    public jta() {
        this.ObjectType = 140;
    }

    public jta(SFGlobalEvent sFGlobalEvent) {
        this.jQa = sFGlobalEvent;
        this.ObjectType = 140;
    }

    @Override
    public void initialize() {
        if (!hip.iep) {
            dkh.c(5, this.getClass().getName(), "initialize() : Represantation objects should only be created from the worldbuilder");
            return;
        }
        this.ObjectDescriptionFilename = "gizmos\\gizmo_spawnpoint_01.xml";
        this.Rotation = new jei();
        super.initialize();
    }

    public String bUm() {
        return this.jPY;
    }

    public void pP(String string) {
        this.jPY = string;
    }

    public boolean bUn() {
        return this.jPZ;
    }

    public void nm(boolean bl2) {
        this.jPZ = bl2;
    }

    public void b(SFGlobalEvent sFGlobalEvent) {
        this.jQa = sFGlobalEvent;
    }

    public SFGlobalEvent bUo() {
        return this.jQa;
    }

    @Override
    public void a(lzg lzg2) {
        this.jQa.setPosition(this.getPosition());
        XStream xStream = itf.ms(true);
        String string = xStream.toXML(this.jQa);
        XStream xStream2 = itf.ms(false);
        SFGlobalEvent sFGlobalEvent = (SFGlobalEvent)xStream2.fromXML(string);
        jta jta2 = (jta)lzg2;
        jta2.b(sFGlobalEvent);
        jta2.pP(this.jPY);
        jta2.nm(this.jPZ);
        super.a(lzg2);
    }

    public void am(jtz jtz2) {
        this.jQa.setPosition(this.getPosition());
        XStream xStream = itf.ms(true);
        String string = xStream.toXML(this.jQa);
        kqo.c(jtz2, "<SFGlobalEventTemplate>\r\n" + string + "\r\n</SFGlobalEventTemplate>");
    }

    public static jta pQ(String string) {
        String string2 = null;
        try {
            string2 = kqo.qF(string);
        }
        catch (Exception exception) {
            dkh.c(5, "SFGlobalEventRepresentationObject", "createFromTemplate() : faliled to load template file " + string);
            return null;
        }
        int n2 = string2.indexOf(">");
        int n3 = string2.indexOf("</SFGlobalEventTemplate>");
        string2 = string2.substring(n2 + 1, n3 - 1);
        XStream xStream = itf.ms(false);
        SFGlobalEvent sFGlobalEvent = (SFGlobalEvent)xStream.fromXML(string2);
        if (sFGlobalEvent == null) {
            dkh.c(5, "SFGlobalEventRepresentationObject", "createFromTemplate() : failed to parse global event  ");
            return null;
        }
        jta jta2 = new jta(sFGlobalEvent);
        jta2.pP(string);
        jta2.nm(false);
        return jta2;
    }
}

