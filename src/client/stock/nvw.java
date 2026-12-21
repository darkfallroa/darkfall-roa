// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.worldbuilder.managers.SFObjectPreprocessor;

class nvw
extends nvb {
    final /* synthetic */ List bwbe;
    final /* synthetic */ nvt bwbf;

    nvw(nvt nvt2, List list) {
        this.bwbf = nvt2;
        this.bwbe = list;
    }

    @Override
    public Object cqc() {
        SFObjectPreprocessor sFObjectPreprocessor = new SFObjectPreprocessor();
        sFObjectPreprocessor.bzdp = this.bwbe;
        sFObjectPreprocessor.cbxs = true;
        sFObjectPreprocessor.cbxq = 1.0f;
        sFObjectPreprocessor.cbxp = true;
        sFObjectPreprocessor.cbxt = true;
        sFObjectPreprocessor.akdz = 2048;
        hfy hfy2 = (hfy)this.bwbf.aac(4124);
        hfy2.bfa(net.boyu);
        hfy2.aknb = sFObjectPreprocessor;
        this.bwbf.aaa(hfy2);
        return "done";
    }

    @Override
    public void cqd() {
        String string = "[" + this.bwbe.size() + "] Structure(s) Processed.";
        this.bwbf.buv(string);
    }
}

