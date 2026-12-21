// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;

public class dmt
extends dmo {
    private static final float xph = 1.7f;
    private static final float xpi = 1.0f;
    private cux dwz = null;
    private double nku = 0.0;
    private double xpj = 0.0;

    public dmt() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_RESTING);
    }

    @Override
    public void bgf() {
        if (this.dwz == null) {
            return;
        }
        double d = this.hce.getMessageDelegator().fcs().TotalTime;
        while (d >= this.xpj) {
            this.xpj += 1.0;
            if (this.dwz.gvx().anp()) continue;
            ((djq)this.hce).iui();
        }
        if (this.nku <= 0.0) {
            return;
        }
        if (this.nku > d) {
            return;
        }
        this.nku = 0.0;
        if (this.hce.ioy()) {
            this.hce.inc();
        }
    }

    public boolean izo() {
        return this.nku > 0.0;
    }

    @Override
    public void izk() {
        css css2 = this.hce.ioi().isy();
        if (css2 instanceof cux) {
            this.dwz = (cux)css2;
            this.xpj = this.hce.getMessageDelegator().fcs().TotalTime + 1.0;
        }
        css2.hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_SITTING_DOWN);
    }

    public void izp() {
        if (this.izo()) {
            return;
        }
        this.nku = this.hce.getMessageDelegator().fcs().TotalTime + (double)1.7f;
        this.hce.ioi().isy().hah().gme().bff(655445);
    }

    @Override
    public void inh() {
        this.dwz = null;
        this.nku = 0.0;
        this.xpj = 0.0;
        this.hce.ioi().isy().hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_GETTING_UP);
    }
}

