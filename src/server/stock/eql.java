// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class eql
extends dox {
    private SFGUID fvP = null;
    private SFVector3 fvQ = null;
    private SFVector3 fvR = null;
    private boolean fvS = false;
    private int azg = -1;
    private String qo = null;
    private boolean fvT = false;

    public eql() {
    }

    public eql(kpe kpe2) {
        if (kpe2 == null) {
            this.qo = "no spawnpoint";
            return;
        }
        this.qo = kpe2.wC();
        this.azg = kpe2.ta();
        this.fvT = kpe2.aGO();
        this.fvP = kpe2.aGK();
        this.fvR = kpe2.aGM();
        this.fvQ = kpe2.aGL();
        this.fvS = kpe2.aGN();
    }

    public SFGUID aGK() {
        return this.fvP;
    }

    public void gm(SFGUID sFGUID) {
        this.fvP = sFGUID;
    }

    public SFVector3 aGL() {
        return this.fvQ;
    }

    public void aR(SFVector3 sFVector3) {
        this.fvQ = sFVector3;
    }

    public SFVector3 aGM() {
        return this.fvR;
    }

    public void aS(SFVector3 sFVector3) {
        this.fvR = sFVector3;
    }

    public boolean aGN() {
        return this.fvS;
    }

    public void hx(boolean bl2) {
        this.fvS = bl2;
    }

    public int ta() {
        return this.azg;
    }

    public void dP(int n2) {
        this.azg = n2;
    }

    public String wC() {
        return this.qo;
    }

    public void ca(String string) {
        this.qo = string;
    }

    public boolean aGO() {
        return this.fvT;
    }

    public void hy(boolean bl2) {
        this.fvT = bl2;
    }

    public kpe c(jis jis2) {
        kpe kpe2 = new kpe(jis2);
        kpe2.ca(this.qo);
        kpe2.dP(this.azg);
        kpe2.hy(this.fvT);
        kpe2.gm(this.fvP);
        kpe2.aS(this.fvR);
        kpe2.aR(this.fvQ);
        kpe2.hx(this.fvS);
        return kpe2;
    }
}

