// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class epa
extends epb {
    public boolean afsn = false;
    public SFGUID jmw = null;
    public int gan = -1;
    public String gao = null;
    public int jmz = -1;
    public SFVector3 jmx = null;
    public nir jmy = null;

    epa() {
        super(17413);
    }

    public SFGUID ehs() {
        return this.jmw;
    }

    public void alr(SFGUID sFGUID) {
        this.jmw = sFGUID;
    }

    public int bvu() {
        return this.gan;
    }

    public void ajy(int n) {
        this.gan = n;
    }

    public boolean kqj() {
        return this.afsn;
    }

    public void avo(boolean bl) {
        this.afsn = bl;
    }

    public String bvv() {
        return this.gao;
    }

    public void aeo(String string) {
        this.gao = string;
    }

    public int kqk() {
        return this.jmz;
    }

    public void civ(int n) {
        this.jmz = n;
    }

    public SFVector3 gwv() {
        return this.jmx;
    }

    public void aej(SFVector3 sFVector3) {
        this.jmx = sFVector3;
    }

    public nir kql() {
        return this.jmy;
    }

    public void abu(nir nir2) {
        this.jmy = nir2;
    }
}

