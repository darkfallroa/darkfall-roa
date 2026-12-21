// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jln
implements ndf {
    final /* synthetic */ SFManagerForCharacter autf;

    public jln(SFManagerForCharacter sFManagerForCharacter) {
        this.autf = sFManagerForCharacter;
    }

    public void aaa(rsm rsm2) {
        boolean bl;
        if (rsm2.Active) {
            bab bab2 = new bab();
            bab2.aiv(rsm2.aisq);
            bab2.ans(-1);
            bab2.apb(0);
            bab2.abd(this.autf.auqq.bcal.ryj());
            bab2.abe(-2.0);
            bl = this.autf.cvjh.aaa(new sft("road_speed", this.autf.cvjj, nfb.cxtj, nfb.cxtk, bab2));
        } else {
            bl = this.autf.cvjh.cqr("road_speed");
        }
        if (bl) {
            this.autf.auni.say();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((rsm)object);
    }
}

