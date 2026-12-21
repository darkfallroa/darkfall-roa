// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.duel.SFDuelStatus;
import spenefett.util.SFVector3;

class jng
implements ndf {
    final /* synthetic */ jnc avaj;

    jng(jnc jnc2) {
        this.avaj = jnc2;
    }

    public void aaa(fky fky2) {
        int n = this.avaj.auzk == null ? -1 : this.avaj.auzk.mim;
        this.avaj.auzk = fky2.ahot;
        if (this.avaj.auzk.miw == SFDuelStatus.FIGHTING) {
            this.avaj.cvjt.clear();
        }
        int n2 = this.avaj.auzk.mim;
        if (this.avaj.auzk.miw == SFDuelStatus.COUNTING_DOWN && n != n2 && this.avaj.auzh.containsKey(n2)) {
            gsk gsk2 = (gsk)this.avaj.auzj.btqa.atl(13057);
            gsk2.bfa(net.bpfw);
            gsk2.aal(this.avaj.auzi.bcan);
            gsk2.setSpecialEffectType((Integer)this.avaj.auzh.get(n2));
            gsk2.setTargetObjectGUID(null);
            gsk2.adm(new SFVector3());
            this.avaj.auzj.btqb.aah(gsk2);
        }
        this.avaj.auzo.abt(this.avaj.auzk);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fky)object);
    }
}

