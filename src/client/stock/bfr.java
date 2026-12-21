// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.util.SFGUID;

public class bfr
implements bge {
    private int dak = 0;
    private boolean izm = false;
    private final SFGUID izr;
    private final SFGUID izs;
    private final SFGUID izt;
    private boolean izn = false;
    private final SFDarkfallConstants$PvpFlag izu;

    public bfr(Integer n, Boolean bl, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, boolean bl2, SFDarkfallConstants$PvpFlag sFDarkfallConstants$PvpFlag) {
        if (n != null) {
            this.dak = n;
        }
        if (bl != null) {
            this.izm = bl;
        }
        this.izr = sFGUID;
        this.izt = sFGUID2;
        this.izs = sFGUID3;
        this.izn = bl2;
        this.izu = sFDarkfallConstants$PvpFlag;
    }

    public int aqf() {
        return this.dak;
    }

    public boolean ayv() {
        return this.izm;
    }

    public SFGUID auz() {
        return this.izr;
    }

    public SFGUID dkn() {
        return this.izs;
    }

    public SFGUID boo() {
        return this.izt;
    }

    public boolean isGM() {
        return this.izn;
    }

    public SFDarkfallConstants$PvpFlag dks() {
        return this.izu;
    }

    @Override
    public boolean dkr() {
        return this.izt != null && this.izs != null;
    }
}

