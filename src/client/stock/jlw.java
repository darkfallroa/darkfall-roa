// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFGUID;

public class jlw {
    private SFGUID autk;
    private int auun = 0;
    private int autq = 0;
    private boolean auuo = false;
    private SFRaceAlliance auup;

    public jlw(SFManagerForCharacter sFManagerForCharacter) {
    }

    public boolean isLawful() {
        return this.auuo;
    }

    public void avu(boolean bl) {
        this.auuo = bl;
    }

    public SFRaceAlliance bbc() {
        return this.auup;
    }

    public void aai(SFRaceAlliance sFRaceAlliance) {
        this.auup = sFRaceAlliance;
    }

    public SFGUID ehf() {
        return this.autk;
    }

    public int ofm() {
        return this.auun;
    }

    public void bkl(SFGUID sFGUID) {
        this.autk = sFGUID;
    }

    public void dch(int n) {
        this.auun = n;
    }

    public int efk() {
        return this.autq;
    }

    public void clc(int n) {
        this.autq = n;
    }
}

