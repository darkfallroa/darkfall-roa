// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.duel.SFDuelStatus;
import spenefett.gui.darkfall.SFGuiDarkfall;

class jco
implements ndq {
    final /* synthetic */ jcm atjc;

    jco(jcm jcm2) {
        this.atjc = jcm2;
    }

    public void aaa(bqz bqz2) {
        boolean bl = bqz2.miw == SFDuelStatus.COUNTING_DOWN;
        this.atjc.cvfg.bdx(bl && bqz2.mim > 0 ? Integer.toString(bqz2.mim) : "");
        this.atjc.atiu.bew(bl);
        if (bl && bqz2.mim <= 0) {
            this.atjc.cvfh.bdx(new nmc("DUEL_HUD_WAITING").fjh());
        } else if (bqz2.miw == SFDuelStatus.FIGHTING && this.atjc.cvfk != SFDuelStatus.FIGHTING) {
            this.atjc.cqo("DUEL_HUD_FIGHT");
        } else if (this.atjc.cvfk == SFDuelStatus.COUNTING_DOWN && !bl) {
            this.atjc.cvfh.bdx("");
        }
        this.atjc.cvfk = bqz2.miw;
        if (bqz2.cnaz > this.atjc.cvfj && bqz2.cnba >= 0) {
            this.atjc.cvfj = bqz2.cnaz;
            brc brc2 = ((SFGuiDarkfall)this.atjc.axfv).mfz().aohf.oij();
            this.atjc.cqo(bqz2.cnba == 0 ? "DUEL_HUD_DRAW" : (brc2 == null || bqx.axg(brc2.cav()) ? "DUEL_HUD_ROUND_OVER" : (brc2.cav() == bqz2.cnba ? "DUEL_HUD_VICTORY" : "DUEL_HUD_DEFEAT")));
        }
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aaa((bqz)object);
    }
}

