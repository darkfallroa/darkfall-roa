// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;

public class dty {
    private final SFGUID zgc;
    private final String zgd;
    private final boolean zge;
    private final boolean zgf;
    private final SFGUID zgg;
    private final SFRaceAlliance zgh;
    private final SFGUID zgi;

    private dty(SFGUID sFGUID, String string, boolean bl, boolean bl2, SFGUID sFGUID2, SFRaceAlliance sFRaceAlliance, SFGUID sFGUID3) {
        this.zgc = sFGUID;
        this.zgd = string;
        this.zge = bl;
        this.zgf = bl2;
        this.zgg = sFGUID2;
        this.zgh = sFRaceAlliance;
        this.zgi = sFGUID3;
    }

    public static dty aad(emd emd2) {
        return new dty(emd2.esz, emd2.iad(), emd2.fxx, emd2.izm, emd2.aej(), emd2.bbc(), emd2.jik);
    }

    public SFGUID auz() {
        return this.zgc;
    }

    public String euy() {
        return this.zgd;
    }

    public boolean isLawful() {
        return this.zge;
    }

    public boolean ayv() {
        return this.zgf;
    }

    public SFGUID boo() {
        return this.zgg;
    }

    public SFRaceAlliance bbc() {
        return this.zgh;
    }

    public SFGUID azj() {
        return this.zgi;
    }

    public dty bcx(SFGUID sFGUID) {
        return new dty(sFGUID, this.zgd, this.zge, this.zgf, this.zgg, this.zgh, this.zgi);
    }

    public dty asp(boolean bl) {
        return new dty(this.zgc, this.zgd, bl, this.zgf, this.zgg, this.zgh, this.zgi);
    }

    public dty asq(boolean bl) {
        return new dty(this.zgc, this.zgd, this.zge, bl, this.zgg, this.zgh, this.zgi);
    }

    public dty cdt(int n) {
        return this.aag(SFRaceAlliance.getRaceAllianceFromOrdinal(n));
    }

    public dty aag(SFRaceAlliance sFRaceAlliance) {
        return new dty(this.zgc, this.zgd, this.zge, this.zgf, this.zgg, sFRaceAlliance, this.zgi);
    }

    public dty bcy(SFGUID sFGUID) {
        return new dty(this.zgc, this.zgd, this.zge, this.zgf, this.zgg, this.zgh, sFGUID);
    }
}

