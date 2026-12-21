// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo$TileRating;

public class dkl
extends SFDurationSkillServer {
    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 9219: {
                this.aaa((fnl)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            assert (!this.vwm);
            assert (this.vul.TargetObjectGUID != null);
            assert (this.vum == null);
            SFGUID sFGUID = net.bmt(this.vul.TargetObjectGUID);
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, sFGUID);
            this.MessageDelegator.abd(ery2);
        } else if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            assert (!this.vwm);
            assert (this.vul.TargetObjectGUID != null);
            assert (this.vum == null);
            this.iww();
        }
    }

    private void aaa(erz erz2) {
        boolean bl;
        SFDarkfallConstants$PvpFlag sFDarkfallConstants$PvpFlag = SFDarkfallConstants$PvpFlag.getFlag(erz2.ayu());
        boolean bl2 = bl = erz2.aqf() < 0 || erz2.ayv();
        if (bl) {
            return;
        }
        afo afo2 = this.rcs.isy().gvx();
        if (afo2 == null) {
            return;
        }
        SFDarkfallConstants$PvpFlag sFDarkfallConstants$PvpFlag2 = SFDarkfallConstants$PvpFlag.getFlag(afo2.adj(11104));
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo$TileRating.valueByOrdinal(afo2.adj(9843));
    }

    private void aaa(fnl fnl2) {
        if (fnl2.hig <= 0) {
            nhv.aav(5, "SFMuggingSkill", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (fnl2.hig != this.ilv()) {
            nhv.aav(5, "SFMuggingSkill", "handleFunctionCompletionResultMessage() FunctionType are different.");
            nhv.aav(5, "SFMuggingSkill", "handleFunctionCompletionResultMessage() Message.FunctionType='" + nht.dww(fnl2.hig) + "'");
            nhv.aav(5, "SFMuggingSkill", "handleFunctionCompletionResultMessage() Skill.FunctionType='" + nht.dww(this.ilv()) + "'");
            return;
        }
        if (fnl2.ahuc) {
            this.iuk();
            this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
        } else {
            this.imi();
        }
    }

    private void iww() {
        assert (this.vul != null);
        fnz fnz2 = (fnz)this.MessageDelegator.aap(9254, this.GUID, this.MessageDelegator.getGUID());
        fnz2.ahvp = 8;
        fnz2.hig = this.ilv();
        fnz2.SourceObjectGUID = this.rcs.isy().getGUID();
        fnz2.TargetObjectGUID = this.vul.TargetObjectGUID;
        fnz2.hjk = this.rcs.isy().getGUID();
        fnz2.hjl = this.rcs.isy().getResourceType();
        fnz2.hjm = this.SkillType;
        fnz2.afnz = this.rcs.isy().gvx().adj(9843);
        fnz2.lgd = this.rcs.isy().gvx().adj(11104);
        fnz2.SkillLevel = this.ioo();
        this.MessageDelegator.abd(fnz2);
    }
}

