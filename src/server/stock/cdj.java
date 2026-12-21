// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

class cdj
extends ahe {
    final /* synthetic */ List dzp;
    final /* synthetic */ frh aNM;

    cdj(frh frh2, List list) {
        this.aNM = frh2;
        this.dzp = list;
    }

    @Override
    public Object a() {
        ha ha2 = new ha();
        ha2.lI = this.dzp;
        ha2.lL = true;
        ha2.lH = 1.0f;
        ha2.lG = true;
        ha2.lO = true;
        ha2.lN = 2048;
        jlp jlp2 = (jlp)this.aNM.g(4124);
        jlp2.hD(bvd.cVT);
        jlp2.jKb = ha2;
        this.aNM.a(jlp2);
        return "done";
    }

    @Override
    public void finished() {
        String string = "[" + this.dzp.size() + "] Structure(s) Processed.";
        this.aNM.jx(string);
    }
}

