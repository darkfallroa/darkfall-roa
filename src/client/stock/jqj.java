// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForTerritoryControl;

public class jqj
implements ndf {
    final /* synthetic */ SFManagerForTerritoryControl avmz;

    public jqj(SFManagerForTerritoryControl sFManagerForTerritoryControl) {
        this.avmz = sFManagerForTerritoryControl;
    }

    public void aab(exv exv2) {
        this.avmz.agfy = exv2.lem < 0;
        this.avmz.lem = exv2.lem;
        this.avmz.agkv = exv2.agkv;
        this.avmz.agku = exv2.agku;
        this.avmz.kvj = exv2.kvj;
        this.avmz.esz = exv2.aej();
        this.avmz.lms = exv2.lms;
        this.avmz.initialize();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((exv)object);
    }
}

