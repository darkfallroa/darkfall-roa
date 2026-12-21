// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.alignment.SFAlignmentInteractionType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class dku
extends SFDurationSkillServer {
    private boolean xic = false;
    private boolean corq = false;
    private boolean corr = false;
    ely xjx = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1028: {
                this.aaa((gde)sFMessageBase);
                break;
            }
            case 9219: {
                this.aaa((fnl)sFMessageBase);
                break;
            }
            case 16902: {
                this.aaa((fmm)sFMessageBase);
                break;
            }
            case 23312: {
                this.aaa((elz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public boolean aab(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING && this.xic) {
            return true;
        }
        return super.aab(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    @Override
    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        assert (!this.xic);
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            assert (!this.vwm);
            assert (this.vul.TargetObjectGUID != null);
            assert (this.vum == null);
            boolean bl = this.rcs.isy().gwg();
            if (bl && SFResourceConstants.bti(this.vul.TargetResourceType)) {
                nlg[] nlgArray = new nlg[]{new nly(this.ios())};
                if (this.ioy()) {
                    ((cux)this.rcs.isy()).aad(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ATTRIBUTE_NEWBIE_PROTECTION_PREVENTS_SKILL, nlgArray);
                }
                this.inh();
                return;
            }
            fml fml2 = (fml)this.MessageDelegator.aap(16901, this.getGUID(), this.vul.TargetObjectGUID);
            fml2.bea(this.vul.TargetObjectGUID);
            this.MessageDelegator.abd(fml2);
        } else if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            gde gde2 = (gde)this.MessageDelegator.aap(1028, this.GUID, this.vul.njt);
            gde2.acom = true;
            gde2.nhn = this.hjo;
            this.MessageDelegator.abd(gde2);
            this.xic = true;
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        if (!this.xic) {
            return;
        }
        this.xic = false;
        this.inh();
    }

    @Override
    public void imm() {
        super.imm();
        this.xic = false;
        this.xjx = null;
        this.corq = false;
        this.corr = false;
    }

    private void aaa(fmm fmm2) {
        if (fmm2.sse == null) {
            return;
        }
        aiq aiq2 = this.rcs.isy().bes();
        if (aiq2 == null) {
            return;
        }
        SFGUID sFGUID = aiq2.getGUID();
        if (sFGUID == null) {
            return;
        }
        if (sFGUID.equals(fmm2.sse)) {
            return;
        }
        this.corq = true;
        if (SFResourceConstants.brg(this.vul.TargetResourceType) && this.ioy()) {
            this.aag(sFGUID, fmm2.sse, aiq2.avu());
        }
    }

    private boolean and(SFVector3 sFVector3) {
        afo afo2 = this.rcs.isy().gvx();
        if (afo2 == null) {
            return false;
        }
        SFVector3 sFVector32 = sFVector3;
        if (sFVector32 == null && this.rcs.isy().gdz() != null) {
            sFVector32 = this.rcs.isy().gdz().gav();
        }
        if (sFVector32 == null) {
            return false;
        }
        return SFDarkfallAlignmentRules.aaa(afo2.adj(9843), SFGamelogicInfo.ajq(sFVector32));
    }

    private boolean ane(SFVector3 sFVector3) {
        if (!this.corq) {
            return false;
        }
        if (SFDarkfallConstants.ayl(SFDarkfallConfig.ajj(sFVector3))) {
            return true;
        }
        return this.corr && !this.and(sFVector3);
    }

    private void xgv() {
        if (!(this.rcs.isy() instanceof cux)) {
            return;
        }
        ((cux)this.rcs.isy()).aad(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc("You cannot take another player's mount, ship or warhulk with your current PVP settings."));
    }

    private void aag(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        this.xjx = (ely)this.MessageDelegator.aap(23311, this.getGUID(), net.bpcj);
        this.xjx.afnx = sFGUID;
        this.xjx.afny = sFGUID2;
        this.xjx.ana = SFAlignmentInteractionType.UNSPAWN_OWNED_OBJECT.ordinal();
        this.xjx.afnz = n;
        this.MessageDelegator.abd(this.xjx);
    }

    private void aaa(elz elz2) {
        if (this.xjx == null) {
            return;
        }
        SFGUID sFGUID = this.xjx.afny;
        this.xjx = null;
        aiq aiq2 = this.rcs.isy().bes();
        if (aiq2 == null) {
            return;
        }
        if (elz2.afob) {
            if (this.and(null)) {
                this.corr = true;
                return;
            }
            this.xgv();
            this.inh();
        }
    }

    private void aaa(fnl fnl2) {
        if (fnl2.hig <= 0) {
            return;
        }
        if (fnl2.ahuc) {
            this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
            this.iuk();
            if (this.ioy() && this.rcs.isy() != null && this.rcs.isy().gdz() != null && this.rcs.isy().bes() != null) {
                this.rcs.isy().bes().aaa(this.SkillType, SFResourceConstants.ucs, this.rcs.isy().gdz().gav());
            }
        } else {
            this.imi();
        }
    }

    private void aaa(gde gde2) {
        if (!this.xic) {
            return;
        }
        if (gde2.nhn != this.hjo) {
            return;
        }
        this.xic = false;
        if (gde2.Position != null) {
            if (this.ane(gde2.Position)) {
                this.xgv();
            } else if (this.aaa(this.vul.TargetResourceType, this.rcs.isy().gdz().gav(), gde2.Position)) {
                this.bbo(this.vul.TargetObjectGUID);
            }
        }
        this.inh();
    }

    private void bbo(SFGUID sFGUID) {
        assert (sFGUID != null);
        fos fos2 = (fos)this.MessageDelegator.aap(9238, this.GUID, this.MessageDelegator.getGUID());
        fos2.ahvp = 8;
        fos2.hig = this.ilv();
        fos2.SourceObjectGUID = this.rcs.isy().getGUID();
        fos2.TargetObjectGUID = sFGUID;
        fos2.hjk = fos2.SourceObjectGUID;
        fos2.hjl = this.rcs.isy().getResourceType();
        fos2.hjm = this.SkillType;
        fos2.pyg = this.rcs.isy().getResourceType();
        fos2.mvz = this.rcs.isy().gdz().gav();
        fos2.odg = this.rcs.isy().hag().fgb().getGUID();
        this.MessageDelegator.abd(fos2);
    }
}

