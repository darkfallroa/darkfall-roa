// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillXPChangeTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fgx
extends loa {
    protected boolean gcm = false;
    private SFSkillConstants$SkillXPChangeTypes gcn = SFSkillConstants$SkillXPChangeTypes.NO_XP_CHANGE;

    public final void a(SFSkillConstants$SkillXPChangeTypes sFSkillConstants$SkillXPChangeTypes) {
        assert (sFSkillConstants$SkillXPChangeTypes != null);
        assert (this.gcn == SFSkillConstants$SkillXPChangeTypes.NO_XP_CHANGE) : this.gcn;
        this.gcn = sFSkillConstants$SkillXPChangeTypes;
    }

    public final float aOK() {
        assert (this.HM != null);
        assert (this.HM instanceof hdb);
        return this.atU().bl(this);
    }

    @Override
    public final boolean aIG() {
        assert (this.cnO() != null);
        switch (this.cnO()) {
            case CHARGING: 
            case AWAITING_STOP_MESSAGE: 
            case PRE_ATTACK: 
            case PERFORMING: {
                return true;
            }
            case POST_ATTACK: {
                return true;
            }
        }
        return false;
    }

    public final void br(float f2) {
        assert (this.HM != null);
        assert (this.HM instanceof hdb);
        if (this.cdD() && f2 >= this.cdx()) {
            return;
        }
        if (f2 > this.cdx()) {
            f2 = this.cdx();
        }
        float f3 = this.cdw();
        this.cq(f2);
        if (this.atU().s(f3, this.cdw())) {
            edv edv2 = (edv)this.MessageDelegator.a(12048, this.GUID, bvd.cVY);
            edv2.RV = 1;
            edv2.SkillLevel = this.cdw();
            this.MessageDelegator.d(edv2);
        }
        if (this.HM.bWI() instanceof beo) {
            ((beo)this.HM.bWI()).Ku().bk(this);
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
        this.b(SFSkillConstants$SkillPartTypes.SKILLPART_SKILL_SUCCEEDED);
        if (this.HM.bWI() instanceof beo) {
            ((beo)this.HM.bWI()).Ku().b(this);
        }
    }

    public final void bs(float f2) {
        assert (this.HM != null);
        assert (this.HM instanceof hdb);
        float f3 = this.NM() + f2;
        this.br(f3);
    }

    public final void a(int n2, boolean bl2, boolean bl3) {
        if (n2 <= 0) {
            dkh.c(5, "SFServerSkill", "sendSkillStopMessage() SkillSessionID is invalid for " + this.jK());
        }
        aow aow2 = (aow)this.MessageDelegator.a(4618, this.GUID, this.atU().boz());
        aow2.SkillType = this.SkillType;
        aow2.hQ = n2;
        aow2.aNm = bl2;
        aow2.aNl = true;
        aow2.aNn = bl3;
        this.MessageDelegator.d(aow2);
    }

    public void iG(boolean bl2) {
        if (this.cnO() != SFActiveSkill$SkillStates.PERFORMING) {
            dkh.c(5, "SFServerSkill", "stopPerformingSkill() Skill '" + this.getName() + "' is not in performing state: " + (Object)((Object)this.cnO()));
            return;
        }
        this.b(SFActiveSkill$SkillStates.POST_ATTACK);
    }

    @Override
    protected boolean a(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.IDLE) {
            return false;
        }
        return sFActiveSkill$SkillStates2 == SFActiveSkill$SkillStates.PRE_ATTACK || sFActiveSkill$SkillStates2 == SFActiveSkill$SkillStates.PERFORMING;
    }

    protected final void aOM() {
        boolean bl2 = true;
        this.gcm = false;
        if (lji.KZ(this.SkillType)) {
            bl2 = false;
            this.gcm = false;
        } else if (lji.La(this.SkillType)) {
            bl2 = false;
            this.gcm = true;
        }
        if (bl2) {
            this.gcm = this.atv();
        }
    }

    protected final SFGUID gQ(SFGUID sFGUID) {
        assert (this.cdE());
        return bvd.i(sFGUID, this.atU().uD());
    }

    @Override
    protected void fc(boolean bl2) {
        bdk bdk2 = (bdk)this.k(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
        if (bdk2 != null && bdk2.bov() && !bdk2.JG()) {
            assert (bdk2.Ic() != null);
            this.a(bdk2.Ic(), bdk2.bos(), false);
            bdk2.reset();
        }
        super.fc(bl2);
    }

    protected final int e(float[] fArray) {
        assert (fArray != null);
        assert (fArray.length > 0);
        int n2 = 0;
        float f2 = fArray[0];
        for (int i2 = 1; i2 < fArray.length; ++i2) {
            if (!(fArray[i2] > f2)) continue;
            n2 = i2;
            f2 = fArray[i2];
        }
        return n2;
    }

    protected final int f(float[] fArray) {
        assert (fArray != null);
        assert (fArray.length > 0);
        int n2 = 0;
        float f2 = fArray[0];
        for (int i2 = 1; i2 < fArray.length; ++i2) {
            if (!(fArray[i2] < f2)) continue;
            n2 = i2;
            f2 = fArray[i2];
        }
        return n2;
    }

    protected final SFGUID aON() {
        assert (this.dMO != null);
        int n2 = this.dMO.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3;
            gty gty2;
            if (!(this.dMO[i2] instanceof gty) || (gty2 = (gty)this.dMO[i2]).Sa() == null || !ResourceTree.b(n3 = gty2.Sa().br(), lft.lcr, false)) continue;
            return gty2.Sa().apb()[0].GUID;
        }
        dkh.c(5, "SFServerSkill", "findToolItemGUID() Could not find tool item for skill '" + this.getName() + "'");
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
    protected void b(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates2 == SFActiveSkill$SkillStates.IDLE && Xl.isDescendant(this.SkillType, arc.aSH)) {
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
        switch (this.gcn) {
            case DOWNGRADE_XP: {
                assert (this.cdD()) : this.getName();
                assert (arc.fm(this.SkillType)) : this.getName();
                this.zM();
                break;
            }
            case GAIN_XP: {
                this.aOK();
                break;
            }
            case NO_XP_CHANGE: {
                break;
            }
            default: {
                dkh.c(5, "SFContainerSkill", "resetSkill() Invalid state provided: " + (Object)((Object)this.gcn));
                return;
            }
        }
        this.gcn = SFSkillConstants$SkillXPChangeTypes.NO_XP_CHANGE;
    }

    protected final void gR(SFGUID sFGUID) {
        assert (sFGUID != null);
        efi efi2 = (efi)this.MessageDelegator.a(9218, this.GUID, sFGUID);
        this.MessageDelegator.w(efi2);
    }

    protected final void a(SFActiveSkill$SkillStates sFActiveSkill$SkillStates) {
        switch (sFActiveSkill$SkillStates) {
            case PERFORMING: 
            case IDLE: {
                break;
            }
            default: {
                dkh.c(5, "SFServerSkill", "sendSkillStateChangeMessage() Message sent while in unhandled state: " + (Object)((Object)sFActiveSkill$SkillStates));
                assert (false);
                break;
            }
        }
        es es2 = (es)this.MessageDelegator.a(4620, this.GUID, this.atU().boz());
        es2.SkillType = this.SkillType;
        es2.hQ = this.hQ;
        es2.hR = sFActiveSkill$SkillStates.ordinal();
        es2.hS = false;
        this.MessageDelegator.d(es2);
    }

    protected final boolean a(int n2, SFVector3 sFVector3, SFVector3 sFVector32) {
        float f2;
        boolean bl2;
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        float f3 = sFVector3.distanceLength(sFVector32);
        boolean bl3 = bl2 = f3 <= (f2 = this.td(n2));
        if (!bl2) {
            // empty if block
        }
        return bl2;
    }

    private float td(int n2) {
        assert (n2 > 0);
        ecf ecf2 = (ecf)hsj.bwG().get(n2);
        if (ecf2 == null) {
            return 26.0f;
        }
        return ecf2.feb;
    }
}

