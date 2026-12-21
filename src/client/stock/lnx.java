// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.input.gamelogic.SFGamelogicActionHandler;

public class lnx
implements Runnable {
    final /* synthetic */ SFGamelogicActionHandler bdzy;

    public lnx(SFGamelogicActionHandler sFGamelogicActionHandler) {
        this.bdzy = sFGamelogicActionHandler;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1500L);
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
        while (!this.bdzy.bdzk.qji().gok()) {
        }
        this.bdzy.dkp(SFSkillConstants.vyq);
        esq esq2 = (esq)SFGamelogicActionHandler.aac(this.bdzy).aap(12810, SFGamelogicActionHandler.aab(this.bdzy), this.bdzy.eiy);
        esq2.SkillType = SFSkillConstants.vyq;
        esq2.afyr = 3;
        SFGamelogicActionHandler.aad(this.bdzy).abd(esq2);
        this.bdzy.bdzw = null;
    }
}

