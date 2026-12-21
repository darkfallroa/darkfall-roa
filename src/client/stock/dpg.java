// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dpg
extends dpf {
    private nir gnn = null;
    private nir ymx = new nir();
    private nir ymy = new nir();

    public nir jei() {
        return this.gnn;
    }

    public void abh(nir nir2) {
        this.gnn = nir2;
    }

    public nir jej() {
        return this.ymx;
    }

    public void abi(nir nir2) {
        this.ymx = nir2;
    }

    public nir jek() {
        return this.ymy;
    }

    public void abj(nir nir2) {
        this.ymy = nir2;
    }

    @Override
    public dpf jeh() {
        dpg dpg2 = new dpg();
        this.aaa(dpg2);
        return dpg2;
    }

    @Override
    protected void aaa(dpf dpf2) {
        super.aaa(dpf2);
        dpg dpg2 = (dpg)dpf2;
        dpg2.abh(new nir(this.gnn));
    }
}

