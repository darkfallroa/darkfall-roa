// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class hrd
extends dcm {
    private float ivl = 0.0f;
    private SFVector3 SourcePosition = null;

    public float bug() {
        return this.ivl;
    }

    public void hm(float f) {
        this.ivl = f;
    }

    @Override
    public float D(int n) {
        switch (n) {
            case 18: {
                return this.ivl;
            }
        }
        return super.D(n);
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 14081: {
                this.a((luz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(oe oe2) {
        float f;
        assert (this.SourcePosition != null);
        oe2.SourcePosition = this.SourcePosition;
        oe2.IW = this.HM.bWI().getGUID();
        oe2.IX = this.HM.bWI().getObjectType();
        oe2.IY = this.SkillType;
        oe2.IZ = djw.c((kor)this, 1029);
        oe2.Magnitude = djw.c((kor)this, 1028);
        oe2.Duration = 0.0f;
        if (this.aoG()) {
            f = djw.c((kor)this, 513);
            oe2.Magnitude += f;
        }
        if ((f = this.Nf()) > 0.0f) {
            oe2.Magnitude *= f;
        }
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        hrd hrd2 = (hrd)kor2;
        hrd2.hm(this.ivl);
    }

    @Override
    protected void qM() {
        boolean bl;
        if (Xl.isDescendant(this.SkillType, arc.aRE) && (bl = this.atU().c((fgx)((Object)this)))) {
            return;
        }
        if (this.loN.hS) {
            assert (this.loN.brV != null);
            assert (this.loN.brW != null);
            this.d(this.loN.brV, this.loN.brW);
        } else {
            this.d(this.HM.Gz(this.SkillType), this.HM.bWI().bu().getRotation());
        }
    }

    @Override
    protected void ce() {
        super.ce();
        this.SourcePosition = null;
    }

    private void d(SFVector3 sFVector3, jei jei2) {
        assert (this.ctD != null);
        assert (this.ctD instanceof akz);
        akz akz2 = (akz)this.ctD;
        aod aod2 = this.Nj();
        if (aod2 == null) {
            dkh.c((int)5, (String)"SFContainerMissileSkill", (String)"createMissileObject() Missileinfo is null.");
            return;
        }
        if (knm.kCh) {
            SFVector3 sFVector32 = this.HM.bWI().bu().getPosition();
            luz luz2 = (luz)this.MessageDelegator.a(14081, this.GUID, this.GUID);
            luz2.aKM = 2;
            luz2.Jb = aod2.getType();
            luz2.SourcePosition = sFVector32;
            luz2.aau = this.HM.bWI().getGUID();
            luz2.bp = this.HM.bWI().bu().getGUID();
            luz2.ResourceType = this.HM.bWI().br();
            luz2.TargetPosition = sFVector32;
            luz2.hQ = this.hQ;
            luz2.SkillLevel = this.cdw();
            luz2.a(SFSkillConstants.HitLocationTypes.NO_HIT);
            this.MessageDelegator.d((SFMessageBase)luz2);
            return;
        }
        ddg ddg2 = new ddg();
        ddg2.setGUID(this.MessageDelegator.bk(bvd.cVv));
        ddg2.fj(this.GUID);
        ddg2.mg(this.aiP());
        ddg2.lR(this.hQ);
        ddg2.cq(this.cdw());
        ddg2.cB(aod2.getType());
        ddg2.setPosition(sFVector3);
        ddg2.setRotation(jei2);
        ddg2.t(this.MessageDelegator.yx().TotalTime);
        ddg2.setStartDirection(akz2.StartDirection);
        ddg2.a(this.bQ());
        ddg ddg3 = ddg2;
        DfNativeArrowReplay.tag(ddg3, this);
        this.MessageDelegator.a((kof)ddg3);
    }

    private void a(luz luz2) {
        if (luz2.hQ <= 0) {
            dkh.c((int)5, (String)"SFContainerMissileSkill", (String)"handleMissileNotificationMessage() SessionID is invalid.");
            return;
        }
        switch (luz2.aKM) {
            case 1: {
                this.hN(luz2.hQ);
                break;
            }
            case 2: {
                if (luz2.Jb <= 0) {
                    dkh.c((int)5, (String)"SFContainerMissileSkill", (String)"handleMissileNotificationMessage() MissileInfoType is invalid.");
                    return;
                }
                if (luz2.SkillLevel < 1.0f) {
                    dkh.c((int)5, (String)"SFContainerMissileSkill", (String)"handleMissileNotificationMessage() SkillLevel is invalid.");
                    return;
                }
                this.SourcePosition = luz2.SourcePosition;
                lrp lrp2 = new lrp();
                lrp2.aau = luz2.aau;
                lrp2.bp = luz2.bp;
                lrp2.ResourceType = luz2.ResourceType;
                lrp2.brV = luz2.TargetPosition;
                lrp2.IV = luz2.bjk();
                lrp2.hQ = luz2.hQ;
                lrp2.Jb = luz2.Jb;
                lrp2.SkillLevel = luz2.SkillLevel;
                this.a(new lrp[]{lrp2});
                break;
            }
            case 3: {
                this.hN(luz2.hQ);
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFContainerMissileSkill", (String)("handleMissileNotificationMessage() Invalid NotificationType provided: " + luz2.aKM));
                return;
            }
        }
    }
}

