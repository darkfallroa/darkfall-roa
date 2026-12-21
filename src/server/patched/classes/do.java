// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class do
extends gyl {
    private float fI = 0.0f;
    private float fJ = 0.0f;
    private float fK = 0.0f;
    private boolean fL = false;
    private boolean fM = false;
    private boolean fN = false;
    private boolean fO = false;

    public float cb() {
        return this.fI;
    }

    public void u(float f) {
        this.fI = f;
    }

    public float cc() {
        return this.fJ;
    }

    public void v(float f) {
        this.fJ = f;
    }

    public float cd() {
        return this.fK;
    }

    public void w(float f) {
        this.fK = f;
    }

    public float D(int n) {
        switch (n) {
            case 20: {
                return this.fI;
            }
            case 19: {
                return this.fJ;
            }
            case 21: {
                return this.fK;
            }
        }
        return super.D(n);
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 9219: {
                this.a((aw)sFMessageBase);
                break;
            }
            case 19461: {
                this.a((jzx)sFMessageBase);
                break;
            }
            case 6158: {
                this.a((kzg)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected final boolean a(SFActiveSkill.SkillStates skillStates, SFActiveSkill.SkillStates skillStates2) {
        if (skillStates == SFActiveSkill.SkillStates.PERFORMING && (this.fL || this.fM || this.fN)) {
            this.fO = true;
            return true;
        }
        return super.a(skillStates, skillStates2);
    }

    protected void a(kor kor2) {
        super.a(kor2);
        do do_ = (do)kor2;
        do_.u(this.fI);
        do_.v(this.fJ);
        do_.w(this.fK);
    }

    protected final void a(SFDurationSkillServer.PerformingStates performingStates) {
        if (performingStates != SFDurationSkillServer.PerformingStates.LAST_TIME) {
            return;
        }
        assert (this.getFunctionType() == lmr.lnS);
        if (this.loN.TargetObjectGUID == null) {
            dkh.c((int)5, (String)"SFHarvestingSkill", (String)"doPerform() TargetObjectGUID is null.");
            this.jZ();
            return;
        }
        float f = this.HG(1539);
        if (knm.kCf) {
            f = 1.0f;
        }
        if (this.bw(f)) {
            this.b(SFSkillConstants.SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
            if (ResourceTree.isDescendant(this.loN.TargetResourceType, lft.leA) || ResourceTree.isDescendant(this.loN.TargetResourceType, lft.lfK)) {
                float f2 = this.cdw();
                this.a(this.loN.TargetObjectGUID, f2);
            } else {
                this.a(this.loN.IU, this.loN.TargetResourceType);
            }
        } else {
            this.cnZ();
            this.cf();
        }
    }

    protected final void ce() {
        super.ce();
        this.fL = false;
        this.fM = false;
        this.fN = false;
        this.fO = false;
    }

    private void E(int n) {
        assert (n > 0);
        jhe jhe2 = lji.KW((int)n);
        if (jhe2 == null) {
            dkh.c((int)5, (String)"SFHarvestingSkill", (String)("createHarvestedResource() No resourceharvestinginfo found for resource '" + ResourceTree.getName(n) + "'"));
            return;
        }
        float f = lbh.ckg().nextFloat();
        lfh lfh2 = jhe2.iI(f);
        if (lfh2 == null) {
            dkh.c((int)5, (String)"SFHarvestingSkill", (String)"createHarvestedResource() HarvestingItem is null.");
            return;
        }
        ft ft2 = new ft();
        ft2.ResourceType = lfh2.ResourceType;
        ft2.jW = lfh2.jW;
        ft2.jX = false;
        this.a(new ft[]{ft2});
    }

    private void a(jzx jzx2) {
        assert (this.fL);
        if (jzx2.jXn == null && jzx2.jXo == null) {
            if (this.loN.TargetResourceType == lft.leG) {
                this.e(SFChatConstants.ChatNotificationType.NOTIFICATION_RESOURCE_MINE_FARM_EMPTY);
            } else if (this.loN.TargetResourceType == lft.leL) {
                this.e(SFChatConstants.ChatNotificationType.NOTIFICATION_RESOURCE_MINE_TIMBER_EMPTY);
            } else if (this.loN.TargetResourceType == lft.leK) {
                this.e(SFChatConstants.ChatNotificationType.NOTIFICATION_RESOURCE_MINE_STONE_EMPTY);
            } else if (this.loN.TargetResourceType == lft.leH) {
                this.e(SFChatConstants.ChatNotificationType.NOTIFICATION_RESOURCE_MINE_METAL_01_EMPTY);
            } else if (this.loN.TargetResourceType == lft.leI) {
                this.e(SFChatConstants.ChatNotificationType.NOTIFICATION_RESOURCE_MINE_METAL_02_EMPTY);
            } else if (this.loN.TargetResourceType == lft.leJ) {
                this.e(SFChatConstants.ChatNotificationType.NOTIFICATION_RESOURCE_MINE_METAL_03_EMPTY);
            } else {
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_RESOURCE_MINE_EMPTY, new hbe[]{lft.Jo(this.loN.TargetResourceType)});
            }
            this.fL = false;
            this.b(SFSkillConstants.SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
            this.cnZ();
            if (this.fO) {
                this.jZ();
            }
            return;
        }
        this.fL = false;
        this.aOK();
        ft[] ftArray = null;
        ftArray = jzx2.jXn == null ? new ft[]{jzx2.jXo} : (jzx2.jXo == null ? new ft[]{jzx2.jXn} : new ft[]{jzx2.jXn, jzx2.jXo});
        this.a(ftArray);
        this.cf();
    }

    private void a(aw aw2) {
        assert (this.fM);
        if (aw2.bt <= 0) {
            dkh.c((int)5, (String)"SFHarvestingSkill", (String)"handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (aw2.bt != this.getFunctionType()) {
            dkh.c((int)5, (String)"SFHarvestingSkill", (String)"handleFunctionCompletionResultMessage() FunctionType are different.");
            dkh.c((int)5, (String)"SFHarvestingSkill", (String)("handleFunctionCompletionResultMessage() Message.FunctionType='" + Oz.getName(aw2.bt) + "'"));
            dkh.c((int)5, (String)"SFHarvestingSkill", (String)("handleFunctionCompletionResultMessage() Skill.FunctionType='" + Oz.getName(this.getFunctionType()) + "'"));
            return;
        }
        this.fM = false;
        if (aw2.bs) {
            this.b(SFSkillConstants.SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
            do do_ = this;
            DfExperience.gather((kor)do_);
            do_.aOL();
        } else {
            this.cnZ();
        }
        if (this.fO) {
            this.jZ();
        }
    }

    private void a(kzg kzg2) {
        assert (this.fN);
        this.fN = false;
        if (kzg2.kQU) {
            this.aOK();
            this.E(this.loN.TargetResourceType);
            this.cf();
        } else {
            if (this.loN.TargetResourceType == lft.lfo) {
                this.e(SFChatConstants.ChatNotificationType.NOTIFICATION_RESOURCE_WATER_EMPTY);
            } else if (this.loN.TargetResourceType == lft.lfw) {
                this.e(SFChatConstants.ChatNotificationType.NOTIFICATION_RESOURCE_HERBS_EMPTY);
            } else if (this.loN.TargetResourceType == lft.lfx) {
                this.e(SFChatConstants.ChatNotificationType.NOTIFICATION_RESOURCE_ROCK_EMPTY);
            } else if (this.loN.TargetResourceType == lft.lfy) {
                this.e(SFChatConstants.ChatNotificationType.NOTIFICATION_RESOURCE_METAL_ROCK_EMPTY);
            } else if (this.loN.TargetResourceType == lft.lfz) {
                this.e(SFChatConstants.ChatNotificationType.NOTIFICATION_RESOURCE_LOGGING_TREE_EMPTY);
            } else {
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_RESOURCE_HARVESTING_EMPTY, new hbe[]{lft.Jo(this.loN.TargetResourceType)});
            }
            this.b(SFSkillConstants.SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
            this.cnZ();
            if (this.fO) {
                this.jZ();
            }
        }
    }

    private void a(SFGUID sFGUID, float f) {
        assert (sFGUID != null);
        assert (f >= 1.0f);
        lnj lnj2 = (lnj)this.MessageDelegator.a(19460, this.GUID, sFGUID);
        lnj2.SkillLevel = f;
        lnj2.kT = this.HM.bWI().Kw().getGUID();
        this.MessageDelegator.w((SFMessageBase)lnj2);
        this.fL = true;
    }

    private void a(ft[] ftArray) {
        DfTownProjects.gatherRewards((kor)this, ftArray);
        assert (this.Initialized);
        assert (ftArray != null);
        itz itz2 = (itz)this.MessageDelegator.a(9229, this.GUID, this.MessageDelegator.getGUID());
        itz2.aYS = 8;
        itz2.bt = this.getFunctionType();
        itz2.TargetObjectGUID = itz2.SourceObjectGUID = this.HM.bWI().getGUID();
        itz2.ctM = ftArray;
        itz2.ctN = false;
        itz2.jhq = true;
        this.MessageDelegator.w((SFMessageBase)itz2);
        this.fM = true;
    }

    private void a(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        assert (n >= 0);
        jik jik2 = (jik)this.MessageDelegator.a(6157, this.GUID, bvd.cZs);
        jik2.mG = sFGUID;
        jik2.ResourceType = n;
        this.MessageDelegator.w((SFMessageBase)jik2);
        this.fN = true;
    }

    private void cf() {
        jaw jaw2 = (jaw)this.MessageDelegator.a(4629, this.GUID, this.atU().boz());
        jaw2.SkillType = this.SkillType;
        this.MessageDelegator.w((SFMessageBase)jaw2);
    }
}

