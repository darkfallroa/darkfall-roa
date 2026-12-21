// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$PerformingObjectTypes;

public class ehg
extends lmt {
    private static final float fmw = 1.7f;
    private static final float aFa = 1.0f;
    private beo aCY = null;
    private double dze = 0.0;
    private double fmx = 0.0;

    public ehg() {
        super(SFSkillConstants$PerformingObjectTypes.PERFORMING_OBJECT_RESTING);
    }

    @Override
    public void xc() {
        if (this.aCY == null) {
            return;
        }
        double d2 = this.ezX.getMessageDelegator().yx().TotalTime;
        while (d2 >= this.fmx) {
            this.fmx += 1.0;
            if (this.aCY.aup().axo()) continue;
            ((fgx)this.ezX).aOK();
        }
        if (this.dze <= 0.0) {
            return;
        }
        if (this.dze > d2) {
            return;
        }
        this.dze = 0.0;
        if (this.ezX.cdE()) {
            this.ezX.col();
        }
    }

    public boolean aCO() {
        return this.dze > 0.0;
    }

    @Override
    public void jY() {
        drx drx2 = this.ezX.aty().bWI();
        if (drx2 instanceof beo) {
            this.aCY = (beo)drx2;
            this.fmx = this.ezX.getMessageDelegator().yx().TotalTime + 1.0;
        }
        drx2.iH().a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_SITTING_DOWN);
    }

    public void startTimer() {
        if (this.aCO()) {
            return;
        }
        this.dze = this.ezX.getMessageDelegator().yx().TotalTime + (double)1.7f;
        this.ezX.aty().bWI().iH().pW().BJ(655445);
    }

    @Override
    public void jZ() {
        this.aCY = null;
        this.dze = 0.0;
        this.fmx = 0.0;
        this.ezX.aty().bWI().iH().a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_GETTING_UP);
    }
}

