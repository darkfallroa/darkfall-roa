// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;
import spenefett.gui.darkfall.ActionObservers;

class jni
extends ActionObservers {
    final /* synthetic */ jnc aval;

    jni(jnc jnc2) {
        this.aval = jnc2;
    }

    @Override
    public void aaa(lmi lmi2) {
        if (this.aval.auzm == null) {
            return;
        }
        if (this.aval.auzk == null) {
            return;
        }
        if (this.aval.auzm.euz() != SFDuelMemberStatus.READY && bqx.aaa(this.aval.auzk.miw, this.aval.auzm.euz(), this.aval.auzm.cav()) && this.aval.cvjt.yku()) {
            this.aval.auzj.btqb.aah(this.aval.ato(4));
        }
    }
}

