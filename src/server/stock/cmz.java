// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class cmz {
    private gea dNB = null;
    private htj ctD = null;
    private SFVector3 dNC = null;
    private jei dND = null;
    private boolean dNE = false;
    private int hQ = 0;
    private dud dNF = null;
    private List dNG = null;

    public final gea ahM() {
        return this.dNB;
    }

    public final void a(gea gea2) {
        this.dNB = gea2;
    }

    public final htj Nc() {
        return this.ctD;
    }

    public final void b(htj htj2) {
        this.ctD = htj2;
    }

    public final SFVector3 ahN() {
        return this.dNC;
    }

    public final void ak(SFVector3 sFVector3) {
        this.dNC = sFVector3;
    }

    public final jei ahO() {
        return this.dND;
    }

    public final void t(jei jei2) {
        this.dND = jei2;
    }

    public final boolean ahP() {
        return this.dNE;
    }

    public final void eD(boolean bl2) {
        this.dNE = bl2;
    }

    public final int BO() {
        return this.hQ;
    }

    public final void lR(int n2) {
        this.hQ = n2;
    }

    public final dud ahQ() {
        return this.dNF;
    }

    public final void a(dud dud2) {
        this.dNF = dud2;
    }

    public final void a(jmz jmz2) {
        if (this.dNG == null) {
            this.dNG = kvs.Il(1);
        }
        this.dNG.add(jmz2);
    }

    public final jmz[] ahR() {
        if (this.dNG == null) {
            return null;
        }
        return this.dNG.toArray(new jmz[this.dNG.size()]);
    }

    public abstract void a(lrp var1);

    public abstract boolean Cu();

    public abstract lrp bD(SFGUID var1);

    public abstract void bE(SFGUID var1);

    public abstract void bF(SFGUID var1);
}

