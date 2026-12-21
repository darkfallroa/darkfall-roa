// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public class bhl
extends drk {
    private int Jb = 0;
    private SFVector3 SourcePosition = null;

    public int qg() {
        return this.Jb;
    }

    public void cB(int n) {
        this.Jb = n;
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
        assert (this.SourcePosition != null);
        super.a(oe2);
        oe2.SourcePosition = this.SourcePosition;
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        bhl bhl2 = (bhl)kor2;
        bhl2.cB(this.Jb);
    }

    @Override
    protected void qM() {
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
        sFVector3 = DfNativeRayRange.mobOrigin(this, sFVector3);
        assert (this.ctD != null);
        assert (this.ctD instanceof akz);
        akz akz2 = (akz)this.ctD;
        if (knm.kCh) {
            SFVector3 sFVector32 = this.HM.bWI().bu().getPosition();
            luz luz2 = (luz)this.MessageDelegator.a(14081, this.GUID, this.GUID);
            luz2.aKM = 2;
            luz2.Jb = this.Jb;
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
        ddg2.cB(this.Jb);
        ddg2.setPosition(sFVector3);
        ddg2.setRotation(jei2);
        ddg2.t(this.MessageDelegator.yx().TotalTime);
        ddg2.setStartDirection(akz2.StartDirection);
        ddg2.setPower(this.cdw() / 100.0f);
        ddg2.a(this.bQ());
        if (this.HM.e(this.SkillType, SFSkillExtension.ExtensionType.FASTER_MISSILE)) {
            ddg2.t(1.4f);
        }
        if (this.HM.e(this.SkillType, SFSkillExtension.ExtensionType.LONGER_MAX_TRAVEL)) {
            ddg2.p(2.0f);
        }
        ddg ddg3 = ddg2;
        DfMobProjectileLock.bind(ddg3, this);
        this.MessageDelegator.a((kof)ddg3);
    }

    private void a(luz luz2) {
        if (luz2.hQ <= 0) {
            dkh.c((int)5, (String)"SFContainerMissileSpell", (String)"handleMissileNotificationMessage() SessionID is invalid.");
            return;
        }
        switch (luz2.aKM) {
            case 1: {
                this.hN(luz2.hQ);
                break;
            }
            case 2: {
                if (luz2.Jb <= 0) {
                    dkh.c((int)5, (String)"SFContainerMissileSpell", (String)"handleMissileNotificationMessage() MissileInfoType is invalid.");
                    return;
                }
                if (luz2.SkillLevel < 1.0f) {
                    dkh.c((int)5, (String)"SFContainerMissileSpell", (String)"handleMissileNotificationMessage() SkillLevel is invalid.");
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
                dkh.c((int)5, (String)"SFContainerMissileSpell", (String)("handleMissileNotificationMessage() Invalid NotificationType provided: " + luz2.aKM));
                return;
            }
        }
    }
}

