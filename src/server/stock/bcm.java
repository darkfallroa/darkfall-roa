// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer$LimboStates;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bcm
extends gyl {
    private buk bxQ = null;
    private ajo ahZ = null;
    private SFVector3 Position = null;
    private int bxR = 0;

    @Override
    protected void a(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            assert (!this.iGL);
            assert (this.loN.TargetObjectGUID != null);
            assert (this.loO == null);
            SFGUID sFGUID = this.loN.TargetObjectGUID;
            jua jua2 = (jua)this.HM.bWI().eR().rK();
            this.bxQ = jua2.e(sFGUID);
            if (this.bxQ == null) {
                dkh.c(5, "SFTeleportSkill", "doPerform() Could not find item " + sFGUID);
                this.blR();
                return;
            }
            this.ahZ = jua2.ccX().iA(sFGUID);
            if (this.ahZ == null) {
                dkh.c(5, "SFTeleportSkill", "doPerform() Could not lock item " + sFGUID);
                this.blR();
                return;
            }
            biu biu2 = this.bxQ.ju(1248);
            if (biu2 == null) {
                dkh.c(5, "SFTeleportSkill", "doPerform() Usage Count attribute was not found.");
                this.blR();
                return;
            }
            this.bxR = biu2.NS() - 1;
            avv avv2 = (avv)this.bxQ.js(9648);
            if (avv2 == null) {
                dkh.c(5, "SFTeleportSkill", "doPerform() Could not find attribute 'Teleport Rune Position'");
                this.blR();
                return;
            }
            this.Position = avv2.FD();
        } else if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            Cloneable cloneable;
            Object object;
            assert (this.bxQ != null);
            assert (this.ahZ != null);
            jua jua3 = (jua)this.HM.bWI().eR().rK();
            if (this.Position.equals(SFVector3.ZERO)) {
                dkh.c(5, "SFTeleportSkill", "doPerform() Position is [0,0,0]");
                jua3.y(this.bxQ);
                this.blR();
                return;
            }
            if (this.bxR == 0) {
                jua3.y(this.bxQ);
            } else {
                object = new biu();
                ((dsy)object).setType(1248);
                ((biu)object).hT(this.bxR);
                cloneable = (cn)this.MessageDelegator.a(10757, this.GUID, this.bxQ.getGUID());
                cloneable.dF = object;
                this.MessageDelegator.w((SFMessageBase)cloneable);
            }
            object = this.HM.bWI().yg().getGUID();
            this.cG((SFGUID)object);
            this.aOK();
            this.aOL();
            cloneable = this.HM.bWI().bu().getGUID();
            SFVector3 sFVector3 = this.HM.bWI().bu().getPosition();
            this.a((SFGUID)cloneable, sFVector3);
        }
    }

    @Override
    protected void ce() {
        super.ce();
        if (this.bxQ != null) {
            assert (this.ahZ != null);
            this.HM.bWI().eR().rK().ccX().a(this.bxQ.getGUID(), this.ahZ);
        }
        this.bxQ = null;
        this.ahZ = null;
        this.Position = null;
    }

    private void a(SFGUID sFGUID, SFVector3 sFVector3) {
        assert (sFGUID != null);
        assert (sFVector3 != null);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZc);
        gmp2.SpecialEffectType = lut.lxJ;
        gmp2.TargetObjectGUID = sFGUID;
        gmp2.TargetPosition = sFVector3;
        this.MessageDelegator.w(gmp2);
    }

    private void cG(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (this.Position != null);
        bts bts2 = (bts)this.MessageDelegator.a(11052, this.GUID, sFGUID);
        bts2.a(SFSessionObjectPlayer$LimboStates.TELEPORTING);
        bts2.Position = this.Position;
        this.MessageDelegator.w(bts2);
    }
}

