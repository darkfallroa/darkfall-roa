// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bsv
extends gyl {
    private buk cOL = null;
    private ajo ahZ = null;
    private boolean cOM = false;
    private boolean fO = false;
    private gcu cON = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 6146: {
                this.a((ejw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected boolean a(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING && this.cOM) {
            this.fO = true;
            return true;
        }
        return super.a(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    @Override
    protected void a(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            float f2;
            Object object;
            if (this.loN.TargetObjectGUID == null) {
                for (int i2 = 0; i2 < this.dMO.length; ++i2) {
                    gkw[] gkwArray;
                    if (!(this.dMO[i2] instanceof gty) || ((gty)(object = (gty)this.dMO[i2])).Sa() == null || (gkwArray = ((gty)object).Sa().apb()) == null) continue;
                    for (int i3 = 0; i3 < gkwArray.length; ++i3) {
                        if (gkwArray[i3].ResourceType != ((gty)object).br()) continue;
                        this.loN.TargetObjectGUID = gkwArray[i3].GUID;
                        break;
                    }
                    if (this.loN.TargetObjectGUID != null) break;
                }
            }
            assert (!this.iGL);
            assert (this.loN.TargetObjectGUID != null);
            assert (this.loO == null);
            SFGUID sFGUID = this.loN.TargetObjectGUID;
            if (this.HM.bWI() != null && this.HM.bWI().bu() != null && (f2 = this.HM.bWI().bu().Js().y) < -1000.0f) {
                this.e(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_CANT_BIND_IN_DUNGEONS);
                this.blR();
                return;
            }
            object = (jua)this.HM.bWI().eR().rK();
            this.cOL = ((gxu)object).e(sFGUID);
            if (this.cOL == null) {
                this.blR();
                return;
            }
            this.ahZ = ((kna)object).ccX().iA(sFGUID);
            if (this.ahZ == null) {
                this.blR();
                return;
            }
        } else if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            assert (this.cOL != null);
            assert (this.ahZ != null);
            assert (this.cON == null);
            jua jua2 = (jua)this.HM.bWI().eR().rK();
            jua2.a(this.cOL.getGUID(), this.ahZ, 1);
            this.VO();
            this.cOM = true;
        }
    }

    @Override
    protected void ce() {
        super.ce();
        if (this.cOL != null) {
            assert (this.ahZ != null);
            this.HM.bWI().eR().rK().ccX().a(this.cOL.getGUID(), this.ahZ);
        }
        this.cOL = null;
        this.ahZ = null;
        this.cOM = false;
        this.fO = false;
        this.cON = null;
    }

    private buk g(gcu gcu2) {
        cex cex2 = (cex)ResourceTree.pi(gcu2.br());
        assert (cex2 != null);
        dsy dsy2 = gcu2.aup().js(1104);
        if (dsy2 == null) {
            return null;
        }
        buk buk2 = new buk();
        buk2.setGUID(gcu2.getGUID());
        buk2.S(gcu2.br());
        buk2.aa(gcu2.eo());
        buk2.a(cex2.zr());
        buk2.c(dsy2.FF());
        return buk2;
    }

    private void a(ejw ejw2) {
        eme eme2;
        if (ejw2.bu != this.hQ) {
            return;
        }
        assert (this.cOM);
        this.cOM = false;
        if (ejw2.aDe == null) {
            this.blR();
            return;
        }
        this.cON = ejw2.aDe;
        this.MessageDelegator.a(this.cON);
        avv avv2 = (avv)this.cON.baZ().js(9648);
        if (avv2 == null) {
            this.blR();
            return;
        }
        SFVector3 sFVector3 = this.HM.bWI().bu().getPosition();
        assert (sFVector3 != null);
        sFVector3.add(new SFVector3(0.0f, 0.5f, 0.0f));
        avv2.M(sFVector3);
        o o2 = hip.bX(sFVector3);
        if (o2 == null) {
            this.blR();
            return;
        }
        String string = hip.i(o2);
        if (string == null) {
            this.blR();
            return;
        }
        String string2 = (String)hsj.bwC().get(string.toLowerCase());
        if (string2 == null) {
            string2 = "Unknown Tile";
        }
        if ((eme2 = (eme)this.cON.baZ().js(9632)) == null) {
            this.blR();
            return;
        }
        eme2.ib(string2);
        biu biu2 = this.cON.baZ().ju(1248);
        if (biu2 == null) {
            this.blR();
            return;
        }
        biu2.hT(1);
        buk buk2 = this.g(this.cON);
        ((gxu)this.HM.bWI().eR().rK()).x(buk2);
        this.aOK();
        this.aOL();
        if (this.fO) {
            this.jZ();
        }
    }

    private void VO() {
        gzg gzg2 = (gzg)this.MessageDelegator.a(6145, this.GUID, bvd.cXv);
        gzg2.bu = this.hQ;
        gzg2.ResourceType = lft.leV;
        gzg2.aJF = 1;
        gzg2.UG = this.GUID.getOSGUID();
        gzg2.jW = 1;
        this.MessageDelegator.w(gzg2);
    }
}

