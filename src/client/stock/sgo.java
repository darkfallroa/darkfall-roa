// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class sgo {
    private final SFGuiManagerDarkfall cvls;
    private final nde cvlt;
    private final nfo cvlu = new nfo();
    private rqk cvlv = null;
    private boolean aujg = false;
    private final ndk cvlw = new sgp(this);

    public sgo(SFGuiManagerDarkfall sFGuiManagerDarkfall, nde nde2) {
        this.cvls = sFGuiManagerDarkfall;
        this.cvlt = nde2;
        this.cvlt.rym().aaa(true, this.cvlw);
    }

    public void dispose() {
        if (this.aujg) {
            return;
        }
        this.aujg = true;
        this.cvlt.rym().aaa(false, this.cvlw);
    }

    public nfo vtd() {
        return this.cvlu;
    }

    public rqk ymr() {
        return this.cvlv;
    }

    void gix() {
        rqk rqk2;
        if (this.cvls.mkz() == null) {
            return;
        }
        sja sja2 = this.cvls.mkz().cric;
        if (sja2 == null) {
            return;
        }
        rqk rqk3 = rqk.cpwl;
        boolean bl = rqk3 != null && rqk3.xms();
        rqk rqk4 = rqk2 = bl ? rqk3 : null;
        if (rqk2 == this.cvlv && sja2.mfc() == bl) {
            return;
        }
        this.cvlv = rqk2;
        if (bl && !sja2.mfc()) {
            sja2.mfe();
        } else if (!bl && sja2.mfc()) {
            sja2.mff();
        }
        this.cvlu.say();
    }
}

