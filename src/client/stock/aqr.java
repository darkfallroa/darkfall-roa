// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;

public class aqr {
    public SFGUID GUID = null;
    public int fxn = 0;
    public int fxo = 1;
    public boolean fxp = false;
    public boolean fxq = false;
    public boolean fxr = false;
    public boolean fxs = false;
    public List fxt = ner.rzj();
    public SFGUID fxu = null;
    public SFGUID aoji = null;
    public List fxv = ner.rzj();
    public SFRaceAlliance fxw = SFRaceAlliance.UNKNOWN;
    public boolean fxx = false;

    public SFGUID vek() {
        return this.aoji != null ? this.aoji : this.fxu;
    }

    public boolean btd() {
        return this.fxq || this.fxr;
    }

    public boolean bdd() {
        return this.GUID != null;
    }

    public boolean aec(SFGUID sFGUID) {
        assert (sFGUID != null);
        if (this.GUID == null) {
            return false;
        }
        return this.GUID.equals(sFGUID);
    }

    public void reset() {
        this.GUID = null;
        this.fxn = 0;
        this.fxo = 1;
        this.fxp = false;
        this.fxq = false;
        this.fxr = false;
        this.fxs = false;
        this.fxt.clear();
        this.aoji = null;
        this.fxw = SFRaceAlliance.UNKNOWN;
        this.fxx = false;
    }

    public void ahn(SFGUID sFGUID) {
        this.fxv.remove(sFGUID);
        if (this.fxu != null && sFGUID.getObjectSpaceGUID() == this.fxu.getObjectSpaceGUID() && !this.fxv.isEmpty()) {
            this.fxu = (SFGUID)this.fxv.get(0);
        }
    }
}

