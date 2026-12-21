// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

class cdm
extends ahe {
    final /* synthetic */ boolean dzs;
    final /* synthetic */ boolean dzt;
    final /* synthetic */ float dzu;
    final /* synthetic */ boa dzv;
    final /* synthetic */ boolean dzw;
    final /* synthetic */ boolean dzx;
    final /* synthetic */ boolean dzy;
    final /* synthetic */ List dzz;
    final /* synthetic */ frh aNM;

    cdm(frh frh2, boolean bl2, boolean bl3, float f2, boa boa2, boolean bl4, boolean bl5, boolean bl6, List list) {
        this.aNM = frh2;
        this.dzs = bl2;
        this.dzt = bl3;
        this.dzu = f2;
        this.dzv = boa2;
        this.dzw = bl4;
        this.dzx = bl5;
        this.dzy = bl6;
        this.dzz = list;
    }

    @Override
    public Object a() {
        frh.a(this.aNM, this.dzs, this.dzt, this.dzu, this.dzv, this.dzw, this.dzx, this.dzy, this.dzz);
        return "done";
    }

    @Override
    public void finished() {
        String string = "[" + this.dzz.size() + "] File(s) Processed.";
        this.aNM.jx(string);
    }
}

