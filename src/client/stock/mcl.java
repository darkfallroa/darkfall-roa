// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mcl
extends mbb {
    private SFGUID gaf = null;
    private SFVector3 gag = null;
    private SFVector3 gah = null;
    private boolean gam = false;
    private int gan = -1;
    private String gao = null;
    private boolean gap = false;

    public mcl() {
    }

    public mcl(aqz aqz2) {
        if (aqz2 == null) {
            this.gao = "no spawnpoint";
            return;
        }
        this.gao = aqz2.bvv();
        this.gan = aqz2.bvu();
        this.gap = aqz2.bwc();
        this.gaf = aqz2.bvx();
        this.gah = aqz2.bvz();
        this.gag = aqz2.bvy();
        this.gam = aqz2.bwb();
    }

    public SFGUID bvx() {
        return this.gaf;
    }

    public void ahu(SFGUID sFGUID) {
        this.gaf = sFGUID;
    }

    public SFVector3 bvy() {
        return this.gag;
    }

    public void abh(SFVector3 sFVector3) {
        this.gag = sFVector3;
    }

    public SFVector3 bvz() {
        return this.gah;
    }

    public void abi(SFVector3 sFVector3) {
        this.gah = sFVector3;
    }

    public boolean bwb() {
        return this.gam;
    }

    public void aep(boolean bl) {
        this.gam = bl;
    }

    public int bvu() {
        return this.gan;
    }

    public void ajy(int n) {
        this.gan = n;
    }

    public String bvv() {
        return this.gao;
    }

    public void aeo(String string) {
        this.gao = string;
    }

    public boolean bwc() {
        return this.gap;
    }

    public void aeq(boolean bl) {
        this.gap = bl;
    }

    public aqz aak(aiq aiq2) {
        aqz aqz2 = new aqz(aiq2);
        aqz2.aeo(this.gao);
        aqz2.ajy(this.gan);
        aqz2.aeq(this.gap);
        aqz2.ahu(this.gaf);
        aqz2.abi(this.gah);
        aqz2.abh(this.gag);
        aqz2.aep(this.gam);
        return aqz2;
    }
}

