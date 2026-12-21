// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

class coo
extends ahe {
    final /* synthetic */ List e;
    final /* synthetic */ String dRG;
    final /* synthetic */ lfk dQX;

    coo(lfk lfk2, List list, String string) {
        this.dQX = lfk2;
        this.e = list;
        this.dRG = string;
    }

    @Override
    public Object a() {
        return lfk.a(this.dQX, this.e, this.dRG);
    }

    @Override
    public void finished() {
        lfk.b(this.dQX).setEnabled(true);
    }
}

