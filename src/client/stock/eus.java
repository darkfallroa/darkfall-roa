// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.util.SFGUID;

public class eus
extends eun {
    private SFGUID aom = null;
    private int agbx = SFDarkfallConstants$PvpFlag.red.ordinal();

    public eus() {
        super(2349);
    }

    public SFGUID aek() {
        return this.aom;
    }

    public void aam(SFGUID sFGUID) {
        this.aom = sFGUID;
    }

    public SFDarkfallConstants$PvpFlag dks() {
        return SFDarkfallConstants$PvpFlag.getFlag(this.agbx);
    }

    public void ckc(int n) {
        this.agbx = n;
    }
}

