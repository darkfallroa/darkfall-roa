// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class fiq {
    private SFGUID gdS;
    private SFGUID gdT;
    private String gdU;
    private String gdV;
    private boolean gdW;
    private SFVector3 gdX;
    private SFVector3 gdY;
    private bdf gdZ;
    final /* synthetic */ yg gea;

    public fiq(yg yg2) {
        this.gea = yg2;
    }

    public SFGUID aPo() {
        return this.gdS;
    }

    public void gS(SFGUID sFGUID) {
        this.gdS = sFGUID;
    }

    public SFGUID aPp() {
        return this.gdT;
    }

    public void gT(SFGUID sFGUID) {
        this.gdT = sFGUID;
    }

    public boolean aPq() {
        return this.gdW;
    }

    public void iI(boolean bl2) {
        this.gdW = bl2;
    }

    public String aPr() {
        return this.gdU;
    }

    public void jb(String string) {
        this.gdU = string;
    }

    public final String aPs() {
        return this.gdV;
    }

    public final void jc(String string) {
        this.gdV = string;
    }

    public final SFVector3 aPt() {
        return this.gdX;
    }

    public final void bd(SFVector3 sFVector3) {
        this.gdX = sFVector3;
    }

    public final SFVector3 aPu() {
        return this.gdY;
    }

    public final void be(SFVector3 sFVector3) {
        this.gdY = sFVector3;
    }

    static /* synthetic */ bdf a(fiq fiq2, bdf bdf2) {
        fiq2.gdZ = bdf2;
        return fiq2.gdZ;
    }

    static /* synthetic */ bdf e(fiq fiq2) {
        return fiq2.gdZ;
    }
}

