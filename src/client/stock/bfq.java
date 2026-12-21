// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.util.SFGUID;

public class bfq
implements bge {
    private int dak = 0;
    private boolean izm = false;
    private boolean izn = false;
    private boolean izo = false;
    private final SFGUID izp;
    private final SFDarkfallConstants$PvpFlag izq;

    public bfq(Integer n, Boolean bl, SFGUID sFGUID, boolean bl2, boolean bl3, SFDarkfallConstants$PvpFlag sFDarkfallConstants$PvpFlag) {
        if (n != null) {
            this.dak = n;
        }
        if (bl != null) {
            this.izm = bl;
        }
        this.izp = sFGUID;
        this.izn = bl2;
        this.izo = bl3;
        this.izq = sFDarkfallConstants$PvpFlag;
    }

    public SFGUID dkn() {
        return this.izp;
    }

    public boolean dko() {
        return this.dak >= -200 && !this.izm;
    }

    public int aqf() {
        return this.dak;
    }

    public boolean dkp() {
        return this.izm;
    }

    public boolean isGM() {
        return this.izn;
    }

    public boolean dkq() {
        return this.izo;
    }

    @Override
    public boolean dkr() {
        return this.izp != null;
    }

    public SFDarkfallConstants$PvpFlag dks() {
        return this.izq;
    }
}

