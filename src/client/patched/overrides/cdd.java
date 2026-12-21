// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public abstract class cdd {
    protected final cdl onf;
    protected ekm MessageDelegator = null;
    protected double ong = 0.0;
    protected double onh = 0.0;
    protected List oni = ner.rzj();
    protected fvw onj = null;
    protected fvw onk = null;
    protected fus onl = null;

    public cdd(cdl cdl2) {
        this.onf = cdl2;
    }

    public final boolean aam(cdi cdi2) {
        if (this.onf.foq().dpd()) {
            return true;
        }
        if (this.onj != null) {
            return false;
        }
        if (this.onk != null) {
            return false;
        }
        if (this.onl != null) {
            return false;
        }
        cnw cnw2 = ((cuu)this.onf.foq()).hfk().goy();
        if (!cnw2.fnf()) {
            return false;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        return d >= this.ong;
    }

    public final boolean fnf() {
        cnw cnw2 = ((cuu)this.onf.foq()).hfk().goy();
        return cnw2.fnf();
    }

    public final boolean aan(cdi cdi2) {
        if (this.onf.foq().dpd()) {
            return true;
        }
        if (this.onj != null) {
            return false;
        }
        if (this.onk != null) {
            return false;
        }
        if (this.onl != null) {
            return false;
        }
        cnw cnw2 = ((cuu)this.onf.foq()).hfk().goy();
        if (!cnw2.fnf()) {
            return false;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        return d >= this.onh;
    }

    public void aab(fvw fvw2) {
        for (fvw fvw3 : this.oni) {
            if (!fvw3.ahxo.equals((Object)fvw2.ahxo)) continue;
            return;
        }
        this.oni.add(fvw2);
    }

    public boolean aac(fvw fvw2) {
        return this.oni.remove(fvw2);
    }

    public boolean aad(fvw fvw2) {
        for (fvw fvw3 : this.oni) {
            if (!fvw3.ahxo.equals((Object)fvw2.ahxo)) continue;
            return true;
        }
        return false;
    }

    public void cleanUp() {
    }

    public final void abf(SFGameTime sFGameTime) {
        if (this.ong > 0.0 && sFGameTime.TotalTime > this.ong) {
            this.fni();
        }
        if (this.onh > 0.0 && sFGameTime.TotalTime > this.onh) {
            this.fnk();
        }
    }

    public final void aaa(fvw fvw2, cdi cdi2) {
        assert (fvw2 != null);
        assert (cdi2 != null);
        if (this.onj != null) {
            nhv.aav((int)5, (String)"SFInventoryConstraintManager", (String)"handleDelayedAttachMessage() DelayedMessage is already set.");
            return;
        }
        this.onj = fvw2;
        this.ong = this.MessageDelegator.fcs().TotalTime + this.aao(cdi2);
        this.fnh();
    }

    public final void aaa(fus fus2) {
        assert (fus2 != null);
        if (this.onk != null || this.onl != null) {
            return;
        }
        this.onl = fus2;
        this.onh = this.MessageDelegator.fcs().TotalTime + 20.0;
        this.fnj();
    }

    public void fng() {
        this.fnl();
    }

    public final void aab(fvw fvw2, cdi cdi2) {
        assert (fvw2 != null);
        assert (cdi2 != null);
        if (this.onk != null || this.onl != null) {
            nhv.aav((int)5, (String)"SFInventoryConstraintManager", (String)"handleDelayedDetachMessage() DelayedMessage is already set.");
            return;
        }
        this.onk = fvw2;
        this.onh = this.MessageDelegator.fcs().TotalTime + this.aap(cdi2);
        this.fnj();
    }

    public void initialize() {
        this.MessageDelegator = this.onf.getMessageDelegator();
    }

    public final void asm(SFGUID sFGUID) {
        if (this.onj != null && this.onj.ahxo.equalsWithoutNodeID(sFGUID)) {
            this.fnl();
            return;
        }
        if (this.onk != null && this.onk.ahxo.equalsWithoutNodeID(sFGUID)) {
            this.fnl();
            return;
        }
        if (this.onl != null) {
            this.fnl();
            return;
        }
    }

    public final void aaa(cnw cnw2) {
        if (this.onj == null && this.onk == null && this.onl == null) {
            return;
        }
    }

    public final void aae(SFActiveSkill sFActiveSkill) {
        if (this.onj == null && this.onk == null && this.onl == null) {
            return;
        }
        if (SFSkillConstants.bwz(sFActiveSkill.aod())) {
            return;
        }
        this.fnl();
    }

    protected abstract void fnh();

    protected void fni() {
        this.onj = null;
        this.ong = 0.0;
    }

    protected abstract void fnj();

    protected void fnk() {
        this.onl = null;
        this.onk = null;
        this.onh = 0.0;
    }

    protected void fnl() {
        this.onj = null;
        this.ong = 0.0;
        this.onl = null;
        this.onk = null;
        this.onh = 0.0;
        this.oni.clear();
    }

    private double aao(cdi cdi2) {
        return 0.0;
    }

    private double aap(cdi cdi2) {
        return 0.0;
    }

    private boolean aaq(cdi cdi2) {
        if (this.onf.ano()) {
            cdi cdi3 = ((cdx)this.onf.fgb()).aaj(cdi2.fnn());
            return cdi3 != null;
        }
        cdi cdi4 = ((cdw)this.onf.fgb()).aad(cdi2.fnn());
        return cdi4 != null;
    }
}

