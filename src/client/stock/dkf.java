// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFVector3;

public class dkf
extends SFDurationSkillServer {
    private float wzs = 0.0f;
    private float wzt = 0.0f;
    private float wzu = 0.0f;
    private boolean xhy = false;
    private boolean xhz = false;
    private boolean smn = false;
    private boolean xia = false;

    public float irs() {
        return this.wzs;
    }

    public void alp(float f) {
        this.wzs = f;
    }

    public float irt() {
        return this.wzt;
    }

    public void alq(float f) {
        this.wzt = f;
    }

    public float iru() {
        return this.wzu;
    }

    public void alr(float f) {
        this.wzu = f;
    }

    @Override
    public float bwk(int n) {
        switch (n) {
            case 20: {
                return this.wzs;
            }
            case 19: {
                return this.wzt;
            }
            case 21: {
                return this.wzu;
            }
        }
        return super.bwk(n);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 9219: {
                this.aaa((fnl)sFMessageBase);
                break;
            }
            case 19461: {
                this.aaa((eqo)sFMessageBase);
                break;
            }
            case 6158: {
                this.aaa((goe)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final boolean aab(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING && (this.xhy || this.xhz || this.smn)) {
            this.xia = true;
            return true;
        }
        return super.aab(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dkf dkf2 = (dkf)dhf2;
        dkf2.alp(this.wzs);
        dkf2.alq(this.wzt);
        dkf2.alr(this.wzu);
    }

    @Override
    public final void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.LAST_TIME) {
            return;
        }
        assert (this.ilv() == SFFunctionConstants.nin);
        if (this.vul.TargetObjectGUID == null) {
            nhv.aav(5, "SFHarvestingSkill", "doPerform() TargetObjectGUID is null.");
            this.inh();
            return;
        }
        this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
        if (ResourceTree.adz(this.vul.TargetResourceType, SFResourceConstants.uxw) || ResourceTree.adz(this.vul.TargetResourceType, SFResourceConstants.vdo)) {
            float f = this.ioo();
            this.aal(this.vul.TargetObjectGUID, f);
        } else {
            this.aby(this.vul.njt, this.vul.TargetResourceType);
        }
    }

    @Override
    public final void imm() {
        super.imm();
        this.xhy = false;
        this.xhz = false;
        this.smn = false;
        this.xia = false;
    }

    private void cat(int n) {
        Object object3;
        assert (n > 0);
        SFVector3 sFVector3 = this.rcs.isy().gdz().gaw();
        deq deq2 = dho.byg(n);
        if (deq2 == null) {
            nhv.aav(5, "SFHarvestingSkill", "createHarvestedResource() No resourceharvestinginfo found for resource '" + ResourceTree.dww(n) + "'");
            return;
        }
        Object object2 = "NONE";
        for (Object object3 : deq2.vjm.keySet()) {
            if (!this.aaa((String)object3, sFVector3)) continue;
            object2 = object3;
        }
        float f = niu.six().siy();
        object3 = deq2.aac((String)object2, f);
        if (object3 == null) {
            nhv.aav(5, "SFHarvestingSkill", "createHarvestedResource() HarvestingItem is null.");
            return;
        }
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo.ajq(sFVector3);
        int n2 = 1;
        int n3 = 0;
        if (SFResourceConstants.bsx(((ddx)object3).ResourceType)) {
            var10_11 = niu.six().siy();
            if (sFGamelogicInfo$TileRating.equals((Object)SFGamelogicInfo$TileRating.CAPITAL)) {
                if (var10_11 > 0.9f) {
                    n2 = 3;
                } else if (var10_11 > 0.75f) {
                    n2 = 2;
                }
            }
            if (sFGamelogicInfo$TileRating.ordinal() <= SFGamelogicInfo$TileRating.LAWFUL.ordinal()) {
                n2 = var10_11 > 0.9f ? 5 : (var10_11 > 0.75f ? 4 : 3);
            }
            if (sFGamelogicInfo$TileRating.ordinal() < SFGamelogicInfo$TileRating.MIDDLE.ordinal()) {
                n2 = var10_11 > 0.9f ? 6 : (var10_11 > 0.75f ? 5 : 4);
            }
        } else if (SFGamelogicInfo.sby().adz(((ddx)object3).ResourceType, SFResourceConstants.ulb)) {
            var10_11 = niu.six().siy();
            if (sFGamelogicInfo$TileRating.equals((Object)SFGamelogicInfo$TileRating.CAPITAL) && var10_11 > 0.5f) {
                ++n3;
            }
            if (sFGamelogicInfo$TileRating.ordinal() <= SFGamelogicInfo$TileRating.LAWFUL.ordinal()) {
                if (var10_11 > 0.5f) {
                    ++n3;
                }
                ++n3;
            }
            if (sFGamelogicInfo$TileRating.ordinal() < SFGamelogicInfo$TileRating.MIDDLE.ordinal()) {
                if (var10_11 > 0.5f) {
                    ++n3;
                }
                n3 += 2;
            }
        }
        ddr ddr2 = new ddr();
        if (this.rcs.isz() != null && this.rcs.isz().bes() != null && this.rcs.isz().bes().bas()) {
            ddr2.ResourceType = ((ddx)object3).ResourceType;
            ddr2.gjm = 1;
            ddr2.twr = false;
        } else {
            float f2;
            ddr2.ResourceType = ((ddx)object3).ResourceType;
            ddr2.gjm = ((ddx)object3).gjm * n2 + n3;
            ddr2.twr = false;
            aiq aiq2 = this.rcs.isy().bes();
            if (aiq2 != null && !SFResourceConstants.ekh(n) && (f2 = aiq2.egb(3)) != 1.0f) {
                int n4 = ddr2.gjm;
                ddr2.gjm = dkf.abm(n4, f2);
            }
        }
        this.aaa(new ddr[]{ddr2});
    }

    private static int abm(int n, float f) {
        int n2 = (int)Math.floor((float)n * f);
        return Math.max(n, n2);
    }

    public boolean aaj(float f, float f2, float f3) {
        return f2 > f ? f3 > f && f3 < f2 : f3 > f2 && f3 < f;
    }

    private boolean aaa(String string, SFVector3 sFVector3) {
        if (string.equals("NONE")) {
            return false;
        }
        dfd dfd2 = dff.aqn(string);
        if (dfd2 == null) {
            return false;
        }
        return this.aaj(dfd2.ihl(), dfd2.ihm(), sFVector3.x) && this.aaj(dfd2.ihn(), dfd2.iho(), sFVector3.z);
    }

    private void aaa(eqo eqo2) {
        assert (this.xhy);
        if (eqo2.afuj == null && eqo2.afuk == null) {
            if (this.vul.TargetResourceType == SFResourceConstants.uyc) {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_RESOURCE_MINE_FARM_EMPTY);
            } else if (this.vul.TargetResourceType == SFResourceConstants.uyk) {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_RESOURCE_MINE_TIMBER_EMPTY);
            } else if (this.vul.TargetResourceType == SFResourceConstants.uyj) {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_RESOURCE_MINE_STONE_EMPTY);
            } else if (this.vul.TargetResourceType == SFResourceConstants.uyd) {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_RESOURCE_MINE_METAL_01_EMPTY);
            } else if (this.vul.TargetResourceType == SFResourceConstants.uye) {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_RESOURCE_MINE_METAL_02_EMPTY);
            } else if (this.vul.TargetResourceType == SFResourceConstants.uyf) {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_RESOURCE_MINE_METAL_03_EMPTY);
            } else {
                this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_RESOURCE_MINE_EMPTY, SFResourceConstants.bru(this.vul.TargetResourceType));
            }
            this.xhy = false;
            this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
            this.imi();
            if (this.xia) {
                this.inh();
            }
            return;
        }
        this.xhy = false;
        this.iui();
        aiq aiq2 = this.rcs.isy().bes();
        boolean bl = aiq2 != null && aiq2.bas();
        ddr[] ddrArray = null;
        if (bl) {
            if (eqo2.afuj != null) {
                eqo2.afuj.gjm = 1;
            }
            if (eqo2.afuk != null) {
                eqo2.afuk.gjm = 1;
            }
        }
        ddrArray = eqo2.aful != null ? (eqo2.afuj == null ? new ddr[]{eqo2.afuk, eqo2.aful} : (eqo2.afuk == null ? new ddr[]{eqo2.afuj, eqo2.aful} : new ddr[]{eqo2.afuj, eqo2.afuk, eqo2.aful})) : (eqo2.afuj == null ? new ddr[]{eqo2.afuk} : (eqo2.afuk == null ? new ddr[]{eqo2.afuj} : new ddr[]{eqo2.afuj, eqo2.afuk}));
        this.aaa(ddrArray);
        this.iwj();
    }

    private void aaa(fnl fnl2) {
        assert (this.xhz);
        if (fnl2.hig <= 0) {
            nhv.aav(5, "SFHarvestingSkill", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (fnl2.hig != this.ilv()) {
            nhv.aav(5, "SFHarvestingSkill", "handleFunctionCompletionResultMessage() FunctionType are different.");
            nhv.aav(5, "SFHarvestingSkill", "handleFunctionCompletionResultMessage() Message.FunctionType='" + nht.dww(fnl2.hig) + "'");
            nhv.aav(5, "SFHarvestingSkill", "handleFunctionCompletionResultMessage() Skill.FunctionType='" + nht.dww(this.ilv()) + "'");
            return;
        }
        this.xhz = false;
        if (fnl2.ahuc) {
            this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
            this.iuk();
        } else {
            this.imi();
        }
        if (this.xia) {
            this.inh();
        }
    }

    private void aaa(goe goe2) {
        assert (this.smn);
        this.smn = false;
        if (goe2.ajmp) {
            this.iui();
            this.cat(this.vul.TargetResourceType);
            SFVector3 sFVector3 = this.vul.TargetResourceType == SFResourceConstants.vbm ? this.rcs.isy().gdz().gaw() : this.vul.TargetPosition.createCopy();
            this.rcs.isy().bes().aaa(0, sFVector3, this.vul.TargetResourceType);
            this.iwj();
        } else {
            if (this.vul.TargetResourceType == SFResourceConstants.vbm) {
                if (goe2.nhn == 1) {
                    this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_RESOURCE_WATER_NO_CATCH);
                    this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
                    this.iwj();
                    if (this.xia) {
                        this.inh();
                    }
                    return;
                }
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_RESOURCE_WATER_EMPTY);
            } else if (this.vul.TargetResourceType == SFResourceConstants.vbu) {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_RESOURCE_HERBS_EMPTY);
            } else if (this.vul.TargetResourceType == SFResourceConstants.vbw) {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_RESOURCE_ROCK_EMPTY);
            } else if (this.vul.TargetResourceType == SFResourceConstants.vbx) {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_RESOURCE_METAL_ROCK_EMPTY);
            } else if (this.vul.TargetResourceType == SFResourceConstants.vby || this.vul.TargetResourceType == SFResourceConstants.vbz) {
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_RESOURCE_LOGGING_TREE_EMPTY);
            } else {
                this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_RESOURCE_HARVESTING_EMPTY, SFResourceConstants.bru(this.vul.TargetResourceType));
            }
            this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_FUNCTION_COMPLETED);
            this.imi();
            if (this.xia) {
                this.inh();
            }
        }
    }

    private void aal(SFGUID sFGUID, float f) {
        assert (sFGUID != null);
        assert (f >= 1.0f);
        eqn eqn2 = (eqn)this.MessageDelegator.aap(19460, this.GUID, sFGUID);
        eqn2.SkillLevel = f;
        eqn2.dbz = this.rcs.isy().bes().getGUID();
        eqn2.ccrd = this.rcs.isy().bes().bas();
        this.MessageDelegator.abd(eqn2);
        this.xhy = true;
    }

    private void aaa(ddr[] ddrArray) {
        assert (this.Initialized);
        assert (ddrArray != null);
        fnr fnr2 = (fnr)this.MessageDelegator.aap(9229, this.GUID, this.MessageDelegator.getGUID());
        fnr2.ahvp = 8;
        fnr2.hig = this.ilv();
        fnr2.TargetObjectGUID = fnr2.SourceObjectGUID = this.rcs.isy().getGUID();
        fnr2.nra = ddrArray;
        fnr2.agxe = false;
        fnr2.ahuw = true;
        this.MessageDelegator.abd(fnr2);
        this.urg();
        hao hao2 = (hao)this.MessageDelegator.aap(28167, this.getGUID(), this.rcs.isy().bes().getGUID());
        hao2.nra = ddrArray;
        this.MessageDelegator.abd(hao2);
        this.rcs.isy().bes().aaa(ddrArray, this.SkillType);
        this.xhz = true;
    }

    private void aby(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        assert (n >= 0);
        god god2 = (god)this.MessageDelegator.aap(6157, this.GUID, net.bpgr);
        god2.ajg = sFGUID;
        god2.ResourceType = n;
        this.MessageDelegator.abd(god2);
        this.smn = true;
    }

    private void urg() {
        int n;
        SFVector3 sFVector3 = this.rcs.isy().gdz().gaw();
        String string = SFDarkfallConfig.ajj(sFVector3);
        int n2 = n = string == null ? -1 : pzz.bzb(string);
        if (string == null || n < 0) {
            return;
        }
        qal qal2 = (qal)this.MessageDelegator.aap(6172, this.GUID, net.acu(net.ccta, n));
        qal2.Position = sFVector3;
        qal2.ResourceType = this.vul.TargetResourceType;
        qal2.ccrg = 1;
        qal2.dqd = this.rcs.isy().getGUID();
        this.MessageDelegator.abc(qal2);
    }

    private void iwj() {
        grf grf2 = (grf)this.MessageDelegator.aap(4629, this.GUID, this.imh().ity());
        grf2.SkillType = this.SkillType;
        this.MessageDelegator.abd(grf2);
    }
}

