// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dph
extends dpf {
    private SFVector3 czi = null;
    private SFVector3 ymz = new SFVector3();
    private SFVector3 yna = new SFVector3();

    public SFVector3 jel() {
        return this.czi;
    }

    public void acz(SFVector3 sFVector3) {
        this.czi = sFVector3;
    }

    public SFVector3 jem() {
        return this.ymz;
    }

    public void afm(SFVector3 sFVector3) {
        this.ymz = sFVector3;
    }

    public SFVector3 jen() {
        return this.yna;
    }

    public void afn(SFVector3 sFVector3) {
        this.yna = sFVector3;
    }

    @Override
    public dpf jeh() {
        dph dph2 = new dph();
        this.aaa(dph2);
        return dph2;
    }

    @Override
    protected void aaa(dpf dpf2) {
        super.aaa(dpf2);
        dph dph2 = (dph)dpf2;
        dph2.acz(new SFVector3(this.czi));
    }
}

