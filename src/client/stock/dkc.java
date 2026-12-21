// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;

public class dkc
extends SFDurationSkillServer {
    private float wzq = 0.0f;
    private float wzr = 0.0f;
    private float wzs = 0.0f;
    private float wzt = 0.0f;
    private float wzu = 0.0f;
    private deh hcs = null;
    private axq xhn = null;
    private int vkw = 0;
    private SFGUID vqt = null;

    public final float iwa() {
        return this.wzq;
    }

    public final void amo(float f) {
        this.wzq = f;
    }

    public final float iwb() {
        return this.wzr;
    }

    public final void amp(float f) {
        this.wzr = f;
    }

    public final float iwc() {
        return this.wzs;
    }

    public final void amq(float f) {
        this.wzs = f;
    }

    public final float iwd() {
        return this.wzt;
    }

    public final void amr(float f) {
        this.wzt = f;
    }

    public final float iwe() {
        return this.wzu;
    }

    public final void ams(float f) {
        this.wzu = f;
    }

    @Override
    public float bwk(int n) {
        switch (n) {
            case 5: {
                return this.wzq;
            }
            case 6: {
                return this.wzr;
            }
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
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        dkc dkc2 = (dkc)dhf2;
        dkc2.amo(this.wzq);
        dkc2.amp(this.wzr);
        dkc2.amq(this.wzs);
        dkc2.amr(this.wzt);
        dkc2.ams(this.wzu);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            assert (this.hcs == null);
            int n = this.vul.xep;
            if (n <= 0) {
                nhv.aav(5, "SFCraftingSkillServer", "doPerform() CraftingResourceType is invalid.");
                this.inh();
                return;
            }
            this.hcs = dhc.aeb(this.SkillType, n);
            if (this.hcs == null) {
                nhv.aav(5, "SFCraftingSkillServer", "doPerform() No craftingrecipe found for resource '" + ResourceTree.dww(n) + "'");
                this.inh();
                return;
            }
            this.xhn = this.iwf();
            if (this.xhn == null) {
                nhv.aav(5, "SFCraftingSkillServer", "doPerform() No ingredientconstraint found in skill '" + this.ioq() + "'");
                this.inh();
                return;
            }
            cux cux2 = (cux)this.rcs.isy();
            dfv dfv2 = (dfv)cux2.hgr().aab(SFSessionConstants$SessionTypes.SESSION_CRAFTING);
            if (dfv2 == null) {
                nhv.aav(5, "SFCraftingSkillServer", "doPerform() No crafting sessionhandler found for skill '" + this.ioq() + "'");
                this.inh();
                return;
            }
            this.vkw = dfv2.iiz();
            if (this.vkw <= 0) {
                nhv.aav(5, "SFCraftingSkillServer", "doPerform() No workstationresourcetype found for skill '" + this.ioq() + "'");
                this.inh();
                return;
            }
            this.vqt = dfv2.ija();
            boolean bl = ResourceTree.adz(this.vkw, SFResourceConstants.uyb);
            if (bl && this.vqt == null) {
                nhv.aav(5, "SFCraftingSkillServer", "doPerform() No workstationphysicalobjectguid found for skill '" + this.ioq() + "'");
                this.inh();
                return;
            }
            dek[] dekArray = this.hcs.igb();
            this.hcs.igb();
            if (cux2.bes() == null || cux2.bes().bas()) {
                // empty if block
            }
            if (!this.aaa(cux2, bl)) {
                for (dek dek2 : dekArray) {
                    if (dhc.aqp(dek2.igg())) {
                        nhv.acy("SFCraftingSkillServer", "doFunction() Cannot craft mastery skills on this tile!");
                        this.inh();
                        this.imi();
                        this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_INVALID_NO_MASTERY_IN_THIS_TILE);
                        return;
                    }
                    nhv.acy("SFCraftingSkillServer", "doFunction() Not mastery skill name: " + dek2.igg());
                }
            }
            if (this.hcs.igc() && (cux2.bes() == null || !cux2.bes().agt(this.hcs.getResourceType()))) {
                nhv.aav(5, "SFCraftingSkillServer", "doPerform() Recipe for '" + this.hcs.igd() + "' is locked for this player.");
                this.inh();
                this.imi();
                this.aai(SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_CRAFTING_RECIPE_LOCKED);
                return;
            }
            SFGUID sFGUID = this.ium();
            if (sFGUID == null) {
                return;
            }
            int n2 = this.imh().aab(sFGUID, this) ? 1 : 0;
        } else if (sFDurationSkillServer$PerformingStates != SFDurationSkillServer$PerformingStates.NTH_TIME && sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            int n4;
            assert (this.hcs != null);
            float f = dhc.aaa(this, this.hcs);
            if (f <= 0.0f) {
                nhv.aav(5, "SFCraftingSkillServer", "doPerform() CraftingSkillLevel is invalid.");
                this.inh();
                return;
            }
            if (!this.ari(true)) {
                this.imi();
                return;
            }
            cux cux3 = (cux)this.rcs.isy();
            if (cux3 == null || cux3.bes() == null || cux3.bes().bas()) {
                // empty if block
            }
            nhv.aav(5, "SFCraftingSkillServer", "doFunction() POS null 2");
            dek[] dekArray = this.hcs.igb();
            if (dekArray != null) {
                void var7_16;
                dek[] dekArray2 = dekArray;
                n4 = dekArray2.length;
                boolean fdn2 = false;
                while (var7_16 < n4) {
                    dek dek3 = dekArray2[var7_16];
                    if (!(dek3.ubr <= 0.0f)) {
                        int n = dek3.SkillType;
                        dhf dhf2 = this.rcs.bzj(n);
                        if (dhf2 == null) {
                            nhv.aav(5, "SFCraftingSkillServer", "doPerform() Required skill '" + kps.dww(n) + "' was not found.");
                            assert (false);
                        } else {
                            float f2 = 1.0f;
                            if (this.cce() < 99.0f) {
                                f2 = SFSkillConstants.wnn;
                            }
                            int n3 = this.vul.xeq + 1;
                            for (int i = 0; i < n3; ++i) {
                                if (dhf2.cce() > dek3.SkillLevel + 25.0f) {
                                    float f3 = new dhr().aay(dhf2.cce(), dek3.SkillLevel);
                                    nlg[] nlgArray = new nlg[]{new nly(dhf2.ios()), new nly(String.format("%1.0f", Float.valueOf(f3 * 100.0f)) + "%")};
                                    this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_CRAFTING_SKILL_GAINED_LESS_XP, nlgArray);
                                    this.imh().aab(dhf2, dek3.ubr * SFSkillConstants.wnp * f2 * f3);
                                    continue;
                                }
                                this.imh().aab(dhf2, dek3.ubr * SFSkillConstants.wnp * f2);
                            }
                        }
                    }
                    ++var7_16;
                }
            }
            int n = this.vul.xeq + 1;
            n4 = this.aac(cux3, n);
            this.iuk();
            this.aab(this.hcs.getResourceType(), this.ioo(), n + n4);
            if (n4 > 0) {
                this.aaa(cux3, n4, n);
            }
            if (ResourceTree.adz(this.vkw, SFResourceConstants.uyb)) {
                assert (this.vqt != null);
                fdn fdn2 = (fdn)this.MessageDelegator.aap(13914, this.GUID, this.vqt);
                fdn2.agtl = this.hcs.getResourceType();
                this.MessageDelegator.abd(fdn2);
            }
        }
    }

    private boolean aaa(cux cux2, boolean bl) {
        if (cux2 == null) {
            return false;
        }
        if (cux2.bes() == null) {
            return false;
        }
        if (cux2.bes().ayx() == null) {
            return false;
        }
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = cux2.bes().ayx().adf();
        if (sFGamelogicInfo$TileRating == null) {
            return false;
        }
        return SFGamelogicInfo.aaa(sFGamelogicInfo$TileRating, bl);
    }

    @Override
    public final void imm() {
        super.imm();
        this.hcs = null;
        this.xhn = null;
        this.vkw = 0;
        this.vqt = null;
    }

    private boolean aaa(int n, cey cey2, cec cec2) {
        assert (n > 0);
        assert (cey2 != null);
        assert (n <= cey2.byd());
        assert (cey2.fqw() != null);
        assert (cey2.ftl() != null);
        assert (cey2.fqw().length == cey2.ftl().length);
        cej[] cejArray = cey2.fqw();
        ngg[] nggArray = cey2.ftl();
        int n2 = cejArray.length;
        for (int i = 0; i < n2; ++i) {
            if (cejArray[i].ResourceType == SFResourceConstants.ukv) {
                return ((cff)cec2.fme()).aac(nggArray[i]);
            }
            if (n > cejArray[i].gjm) {
                nhv.brk("Consuming Ingredient: " + cejArray[i].ResourceType);
                if (!cec2.aaa(cejArray[i].GUID, nggArray[i], cejArray[i].gjm)) {
                    return false;
                }
                n -= cejArray[i].gjm;
                continue;
            }
            if (cejArray[i].GUID == null) {
                nhv.aav(5, "SFCraftingSkillServer", "consumeIngredient() ItemInfo[" + i + "] is null!");
                return false;
            }
            if (nggArray == null) {
                nhv.aav(5, "SFCraftingSkillServer", "consumeIngredient() ItemLockID is null!!");
                return false;
            }
            if (nggArray[i] == null) {
                nhv.aav(5, "SFCraftingSkillServer", "consumeIngredient() ItemLockID[" + i + "] is null!");
                return false;
            }
            return cec2.aaa(cejArray[i].GUID, nggArray[i], n);
        }
        return true;
    }

    private axq iwf() {
        if (this.vui == null) {
            nhv.aav(5, "SFCraftingSkillServer", "getCraftingIngredientConstraint() No constraints added to skill '" + this.ioq() + "'");
            return null;
        }
        int n = this.vui.length;
        for (int i = 0; i < n; ++i) {
            if (!(this.vui[i] instanceof axq)) continue;
            return (axq)this.vui[i];
        }
        return null;
    }

    private boolean amt(float f) {
        assert (f > 0.0f);
        float f2 = dhc.aab((dhf)this, this.hcs);
        if (f2 < 0.0f || f2 > 1.0f) {
            nhv.aav(5, "SFCraftingSkillServer", "performCraftingCheck() ChanceOfSuccess is invalid: " + f2);
            f2 = 0.0f;
        }
        boolean bl = niu.six().agu(f2);
        return bl;
    }

    private boolean ari(boolean bl) {
        assert (this.hcs != null);
        assert (this.hcs.Ingredients != null);
        assert (this.hcs.Ingredients.length > 0);
        ddz[] ddzArray = this.xhn.wmu();
        if (ddzArray == null) {
            nhv.aav(5, "SFCraftingSkillServer", "performIngredientLoss() The ingredient constraint holds no ingredients.");
            return false;
        }
        cec cec2 = (cec)this.rcs.isy().hag().fgb();
        assert (cec2 != null);
        cey[] ceyArray = this.xhn.cfa();
        assert (ceyArray != null);
        int n = ddzArray.length;
        for (int i = 0; i < n; ++i) {
            if (!bl || this.aaa(ddzArray[i].gjm * (this.vul.xeq + 1), ceyArray[i], cec2)) continue;
            return false;
        }
        return true;
    }

    private int aac(cux cux2, int n) {
        if (cux2 == null || cux2.bes() == null) {
            return 0;
        }
        int n2 = cux2.bes().erb(4);
        int n3 = rpg.aaa(n, n2, rpg.cpko);
        return n3;
    }

    private void aaa(cux cux2, int n, int n2) {
        int n3 = n * bwv.aaa(this.hcs, cux2.hbg());
        nly nly2 = new nly(Integer.toString(n3));
        nlg nlg2 = SFResourceConstants.bru(this.hcs.getResourceType());
        if (n2 <= 1) {
            this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_TERRITORY_DOUBLE_CRAFT, nly2, nlg2);
            return;
        }
        nlg[] nlgArray = new nlg[]{new nly(Integer.toString(n)), new nly(Integer.toString(n2)), nly2, nlg2};
        this.aav(SFChatConstants$ChatNotificationType.NOTIFICATION_TERRITORY_DOUBLE_CRAFT_BATCH, nlgArray);
    }

    protected void aab(int n, float f, int n2) {
        assert (n > 0);
        assert (f > 0.0f);
        fnn fnn2 = (fnn)this.MessageDelegator.aap(9226, this.GUID, this.MessageDelegator.getGUID());
        fnn2.hig = this.ilv();
        fnn2.SourceObjectGUID = this.rcs.isy().getGUID();
        fnn2.TargetObjectGUID = this.rcs.isy().getGUID();
        fnn2.hjk = this.rcs.isy().getGUID();
        fnn2.hjl = this.rcs.isy().getResourceType();
        fnn2.hjm = this.SkillType;
        fnn2.ResourceType = n;
        fnn2.gjm = n2;
        fnn2.ahuf = f;
        fnn2.mvz = this.rcs.isy().gdz().gav();
        this.MessageDelegator.abg(fnn2);
    }

    private void aey(int n, int n2) {
        grf grf2 = (grf)this.MessageDelegator.aap(4629, this.GUID, this.imh().ity());
        grf2.SkillType = this.SkillType;
        grf2.xep = n;
        grf2.xeq = rne.aol(n2, this.vul.cory);
        grf2.corj = this.vul.corj;
        this.MessageDelegator.abd(grf2);
    }

    protected final void aax(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }
}

