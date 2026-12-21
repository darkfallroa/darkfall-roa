// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import spenefett.gamelogic.framework.object.event.SFGlobalEvent;
import spenefett.util.SFDarkfallConfig;

public class dwo
extends duw {
    private String aaaq = "";
    private boolean aaar = true;
    private SFGlobalEvent aaas = null;

    public dwo() {
        this.ObjectType = 140;
    }

    public dwo(SFGlobalEvent sFGlobalEvent) {
        this.aaas = sFGlobalEvent;
        this.ObjectType = 140;
    }

    @Override
    public void initialize() {
        if (!SFDarkfallConfig.bpli) {
            nhv.aav(5, this.getClass().getName(), "initialize() : Represantation objects should only be created from the worldbuilder");
            return;
        }
        this.ObjectDescriptionFilename = "gizmos\\gizmo_spawnpoint_01.xml";
        this.Rotation = new nir();
        super.initialize();
    }

    public String jyh() {
        return this.aaaq;
    }

    public void ash(String string) {
        this.aaaq = string;
    }

    public boolean jyi() {
        return this.aaar;
    }

    public void aud(boolean bl) {
        this.aaar = bl;
    }

    public void aab(SFGlobalEvent sFGlobalEvent) {
        this.aaas = sFGlobalEvent;
    }

    public SFGlobalEvent jyj() {
        return this.aaas;
    }

    @Override
    public void aab(duz duz2) {
        this.aaas.setPosition(this.getPosition());
        XStream xStream = bsq.ajk(true);
        String string = xStream.toXML(this.aaas);
        XStream xStream2 = bsq.ajk(false);
        SFGlobalEvent sFGlobalEvent = (SFGlobalEvent)xStream2.fromXML(string);
        dwo dwo2 = (dwo)duz2;
        dwo2.aab(sFGlobalEvent);
        dwo2.ash(this.aaaq);
        dwo2.aud(this.aaar);
        super.aab(duz2);
    }

    public void aab(lqo lqo2) {
        this.aaas.setPosition(this.getPosition());
        XStream xStream = bsq.ajk(true);
        String string = xStream.toXML(this.aaas);
        lqq.aab(lqo2, "<SFGlobalEventTemplate>\r\n" + string + "\r\n</SFGlobalEventTemplate>");
    }

    public static dwo asi(String string) {
        String string2 = null;
        try {
            string2 = lqq.bex(string);
        }
        catch (Exception exception) {
            nhv.aav(5, "SFGlobalEventRepresentationObject", "createFromTemplate() : faliled to load template file " + string);
            return null;
        }
        int n = string2.indexOf(">");
        int n2 = string2.indexOf("</SFGlobalEventTemplate>");
        string2 = string2.substring(n + 1, n2 - 1);
        XStream xStream = bsq.ajk(false);
        SFGlobalEvent sFGlobalEvent = (SFGlobalEvent)xStream.fromXML(string2);
        if (sFGlobalEvent == null) {
            nhv.aav(5, "SFGlobalEventRepresentationObject", "createFromTemplate() : failed to parse global event  ");
            return null;
        }
        dwo dwo2 = new dwo(sFGlobalEvent);
        dwo2.ash(string);
        dwo2.aud(false);
        return dwo2;
    }
}

