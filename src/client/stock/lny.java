// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.input.gamelogic.SFGamelogicActionHandler;

public class lny
implements Runnable {
    final /* synthetic */ SFGamelogicActionHandler bdzz;

    public lny(SFGamelogicActionHandler sFGamelogicActionHandler) {
        this.bdzz = sFGamelogicActionHandler;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(1500L);
        }
        catch (InterruptedException interruptedException) {
            // empty catch block
        }
        while (!this.bdzz.bdzk.qji().gok()) {
        }
        this.bdzz.dkp(SFSkillConstants.vyp);
        esq esq2 = (esq)SFGamelogicActionHandler.aaf(this.bdzz).aap(12810, SFGamelogicActionHandler.aae(this.bdzz), this.bdzz.eiy);
        esq2.SkillType = SFSkillConstants.vyp;
        esq2.afyr = 1;
        SFGamelogicActionHandler.aag(this.bdzz).abd(esq2);
        this.bdzz.bdzw = null;
    }
}

