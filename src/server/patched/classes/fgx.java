// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fgx
extends loa {
    protected boolean gcm = false;
    private SFSkillConstants.SkillXPChangeTypes gcn = SFSkillConstants.SkillXPChangeTypes.NO_XP_CHANGE;

    public final void a(SFSkillConstants.SkillXPChangeTypes skillXPChangeTypes) {
        assert (skillXPChangeTypes != null);
        assert (this.gcn == SFSkillConstants.SkillXPChangeTypes.NO_XP_CHANGE) : this.gcn;
        this.gcn = skillXPChangeTypes;
    }

    public final float aOK() {
        assert (this.HM != null);
        assert (this.HM instanceof hdb);
        return this.atU().bl(this);
    }

    @Override
    public final boolean aIG() {
        assert (this.cnO() != null);
        switch (jpw.aFd[this.cnO().ordinal()]) {
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                return true;
            }
            case 5: {
                return true;
            }
        }
        return false;
    }

    public final void br(float f) {
        if (DfProgressionLevels.prevent(this, f)) {
            return;
        }
        assert (this.HM != null);
        assert (this.HM instanceof hdb);
        if (this.cdD() && f >= this.cdx()) {
            return;
        }
        if (f > this.cdx()) {
            f = this.cdx();
        }
        float f2 = this.cdw();
        this.cq(f);
        if (this.atU().s(f2, this.cdw())) {
            edv edv2 = (edv)this.MessageDelegator.a(12048, this.GUID, bvd.cVY);
            edv2.RV = 1;
            edv2.SkillLevel = this.cdw();
            this.MessageDelegator.d((SFMessageBase)edv2);
        }
        if (this.HM.bWI() instanceof beo) {
            ((beo)((Object)this.HM.bWI())).Ku().bk(this);
        }
    }

    public final void zM() {
        assert (this.HM != null);
        assert (this.HM instanceof hdb);
        this.br(99.9f);
    }

    public int aaA() {
        return 0;
    }

    public final void aOL() {
        assert (this.cdE());
        if (this.cob()) {
            this.HM.m(this);
        }
        this.b(SFSkillConstants.SkillPartTypes.SKILLPART_SKILL_SUCCEEDED);
        if (this.HM.bWI() instanceof beo) {
            ((beo)((Object)this.HM.bWI())).Ku().b(this);
        }
    }

    public final void bs(float f) {
        assert (this.HM != null);
        assert (this.HM instanceof hdb);
        float f2 = this.NM() + f;
        this.br(f2);
    }

    public final void a(int n, boolean bl, boolean bl2) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFServerSkill", (String)("sendSkillStopMessage() SkillSessionID is invalid for " + this.jK()));
        }
        aow aow2 = (aow)this.MessageDelegator.a(4618, this.GUID, this.atU().boz());
        aow2.SkillType = this.SkillType;
        aow2.hQ = n;
        aow2.aNm = bl;
        aow2.aNl = true;
        aow2.aNn = bl2;
        this.MessageDelegator.d((SFMessageBase)aow2);
    }

    public void iG(boolean bl) {
        if (this.cnO() != SFActiveSkill.SkillStates.PERFORMING) {
            dkh.c((int)5, (String)"SFServerSkill", (String)("stopPerformingSkill() Skill '" + this.getName() + "' is not in performing state: " + this.cnO()));
            return;
        }
        this.b(SFActiveSkill.SkillStates.POST_ATTACK);
    }

    @Override
    protected boolean a(SFActiveSkill.SkillStates skillStates, SFActiveSkill.SkillStates skillStates2) {
        if (skillStates == SFActiveSkill.SkillStates.IDLE) {
            return false;
        }
        return skillStates2 == SFActiveSkill.SkillStates.PRE_ATTACK || skillStates2 == SFActiveSkill.SkillStates.PERFORMING;
    }

    protected final void aOM() {
        boolean bl = true;
        this.gcm = false;
        if (lji.KZ((int)this.SkillType)) {
            bl = false;
            this.gcm = false;
        } else if (lji.La((int)this.SkillType)) {
            bl = false;
            this.gcm = true;
        }
        if (bl) {
            this.gcm = this.atv();
        }
    }

    protected final SFGUID gQ(SFGUID sFGUID) {
        assert (this.cdE());
        return bvd.i((SFGUID)sFGUID, (int)this.atU().uD());
    }

    @Override
    protected void fc(boolean bl) {
        bdk bdk2 = (bdk)this.k(SFSkillConstants.SkillPartTypes.SKILLPART_ATTACK);
        if (bdk2 != null && bdk2.bov() && !bdk2.JG()) {
            assert (bdk2.Ic() != null);
            this.a(bdk2.Ic(), bdk2.bos(), false);
            bdk2.reset();
        }
        super.fc(bl);
    }

    protected final int e(float[] fArray) {
        assert (fArray != null);
        assert (fArray.length > 0);
        int n = 0;
        float f = fArray[0];
        for (int i = 1; i < fArray.length; ++i) {
            if (!(fArray[i] > f)) continue;
            n = i;
            f = fArray[i];
        }
        return n;
    }

    protected final int f(float[] fArray) {
        assert (fArray != null);
        assert (fArray.length > 0);
        int n = 0;
        float f = fArray[0];
        for (int i = 1; i < fArray.length; ++i) {
            if (!(fArray[i] < f)) continue;
            n = i;
            f = fArray[i];
        }
        return n;
    }

    protected final SFGUID aON() {
        assert (this.dMO != null);
        int n = this.dMO.length;
        for (int i = 0; i < n; ++i) {
            int n2;
            gty gty2;
            if (!(this.dMO[i] instanceof gty) || (gty2 = (gty)this.dMO[i]).Sa() == null || !ResourceTree.b(n2 = gty2.Sa().br(), lft.lcr, false)) continue;
            return gty2.Sa().apb()[0].GUID;
        }
        dkh.c((int)5, (String)"SFServerSkill", (String)("findToolItemGUID() Could not find tool item for skill '" + this.getName() + "'"));
        return null;
    }

    protected final int aiP() {
        if (this.HM.bWI() instanceof beo) {
            return this.atU().uD();
        }
        return 0;
    }

    @Override
    protected void c(cgs cgs2) {
        super.c(cgs2);
        this.a(cgs2.hQ, true, true);
    }

    @Override
    protected void a(cgs cgs2) {
        super.a(cgs2);
        this.atU().d(this);
    }

    @Override
    protected void b(SFActiveSkill.SkillStates skillStates, SFActiveSkill.SkillStates skillStates2) {
        if (skillStates2 == SFActiveSkill.SkillStates.IDLE && Xl.isDescendant(this.SkillType, arc.aSH)) {
            this.a(this.hQ, false, false);
        }
    }

    protected final boolean aIN() {
        if (this instanceof guc) {
            return true;
        }
        return this instanceof atw;
    }

    protected boolean atv() {
        return true;
    }

    @Override
    protected void ce() {
        super.ce();
        this.gcm = false;
        switch (jpw.jNK[this.gcn.ordinal()]) {
            case 1: {
                assert (this.cdD()) : this.getName();
                assert (arc.fm(this.SkillType)) : this.getName();
                this.zM();
                break;
            }
            case 2: {
                this.aOK();
                break;
            }
            case 3: {
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFContainerSkill", (String)("resetSkill() Invalid state provided: " + this.gcn));
                return;
            }
        }
        this.gcn = SFSkillConstants.SkillXPChangeTypes.NO_XP_CHANGE;
    }

    protected final void gR(SFGUID sFGUID) {
        assert (sFGUID != null);
        efi efi2 = (efi)this.MessageDelegator.a(9218, this.GUID, sFGUID);
        this.MessageDelegator.w((SFMessageBase)efi2);
    }

    protected final void a(SFActiveSkill.SkillStates skillStates) {
        switch (jpw.aFd[skillStates.ordinal()]) {
            case 4: 
            case 6: {
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFServerSkill", (String)("sendSkillStateChangeMessage() Message sent while in unhandled state: " + skillStates));
                assert (false);
                break;
            }
        }
        es es2 = (es)this.MessageDelegator.a(4620, this.GUID, this.atU().boz());
        es2.SkillType = this.SkillType;
        es2.hQ = this.hQ;
        es2.hR = skillStates.ordinal();
        es2.hS = false;
        this.MessageDelegator.d((SFMessageBase)es2);
    }

    protected final boolean a(int n, SFVector3 sFVector3, SFVector3 sFVector32) {
        float f;
        boolean bl;
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        float f2 = sFVector3.distanceLength(sFVector32);
        boolean bl2 = bl = f2 <= (f = this.td(n));
        if (!bl) {
            // empty if block
        }
        return bl;
    }

    private float td(int n) {
        assert (n > 0);
        ecf ecf2 = (ecf)hsj.bwG().get(n);
        if (ecf2 == null) {
            return 26.0f;
        }
        return ecf2.feb;
    }
}

