// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;

public class ggw
extends ggt {
    private String aaob = null;
    private String ajcn = null;
    private boolean ajco = false;
    private boolean ajcp = false;

    public String acj() {
        return this.aaob;
    }

    public String lio() {
        return this.ajcn;
    }

    public boolean lip() {
        return this.ajco;
    }

    public boolean liq() {
        return this.ajcp;
    }

    public void aap(SFObject sFObject) {
        if (sFObject == null) {
            return;
        }
        this.aaob = sFObject.getClass().getName();
        this.ajcn = sFObject.toString();
        this.ajco = sFObject instanceof cgf;
        this.ajcp = sFObject instanceof cgj;
    }

    ggw() {
        super(27906);
    }
}

