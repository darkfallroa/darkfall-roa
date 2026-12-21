// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceGroup;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFItemInteractionDispatcher$InteractionEvent;
import spenefett.gui.framework.SFItemInteractionDispatcher$InteractionType;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class jno
implements kaa {
    public static final nhw avbb = hhq.akxy;
    private final njj avbc;
    private final SFManagerForCharacter avbd;
    private final jjx avbe;
    private final nfo avbf = new nfo();
    private final nfo avbg = new nfo();
    private final ndf avbh = new jnp(this);
    private final ndk avbi = new jnq(this);
    private SFGUID avbj;
    hsa avbk;
    private boolean avbl;
    private jzz avbm;
    private hsc avbn;
    private aft avbo;
    private SFResourceGroup avbp;
    private int TargetResourceType;
    private SFRecipeTransmutation cvjw;

    public jno(njj njj2, SFManagerForCharacter sFManagerForCharacter, jjx jjx2) {
        this.avbc = njj2;
        this.avbd = sFManagerForCharacter;
        this.avbe = jjx2;
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
        assert (this.avbf.saz());
    }

    public final boolean aae(gko gko2) {
        if (this.avbj == null) {
            return false;
        }
        if (!gko2.aej().equals(this.avbj)) {
            return false;
        }
        this.avbk = null;
        this.avbf.say();
        return true;
    }

    public final boolean ojc() {
        return this.avbk != null;
    }

    public final hsa ojd() {
        assert (this.ojc());
        return this.avbk;
    }

    public final boolean aab(nky nky2, hsf hsf2, hry hry2) {
        hry hry3 = (hry)nky2.abw(hry2);
        if (hry3 == null) {
            return this.aab(hsf2, hry2);
        }
        while (hry3 != null) {
            if (this.aab(nky2, hsf2, hry3)) {
                return true;
            }
            hry3 = (hry)nky2.abx(hry3);
        }
        return false;
    }

    public final boolean aab(hsf hsf2, hry hry2) {
        return hsf2 != null && hry2 != null;
    }

    public final void oje() {
        gkp gkp2 = gkp.aaq(this.avbc.btqa, this.avbd.aumn);
        gkp2.ajgi = true;
        this.avbc.btqb.aah(gkp2);
    }

    public final ndi ojf() {
        return this.avbf;
    }

    public final ndi ojg() {
        return this.avbg;
    }

    public final void aah(hsa hsa2) {
        this.aaa(hsa2, 1, 0);
    }

    public final void aaa(hsa hsa2, int n, int n2) {
        grh grh2 = grh.aae(this.avbc.btqa);
        grh2.SkillType = hsa2.Type;
        if (n > 1 && n2 > 0) {
            grh2.ConfigType = 16;
            grh2.xep = n2;
            grh2.xeq = n - 1;
        }
        grh2.bfa(this.avbd.aumn);
        this.avbc.btqb.aah(grh2);
    }

    public final void aaa(hsc hsc2, SFGUID sFGUID) {
        if (hsc2 == null || sFGUID == null) {
            return;
        }
        grh grh2 = grh.aae(this.avbc.btqa);
        grh2.SkillType = SFSkillConstants.wdq;
        grh2.ConfigType = 132;
        grh2.TargetObjectGUID = hsc2.mkj().getGUID();
        grh2.xok = sFGUID;
        grh2.bfa(this.avbd.aumn);
        this.avbc.btqb.aah(grh2);
    }

    public final boolean ojh() {
        return this.avbl;
    }

    @Override
    public boolean aaa(jzz jzz2, fps fps2) {
        assert (fps2.ahxq == SFItemInteractionDispatcher$InteractionType.CLICK);
        assert (SFGamelogicInfo.sby().adz(fps2.ahxp, SFResourceConstants.umi));
        if (this.avbd.oeq().aoft.omm()) {
            this.avbd.oeq().aaa(new nlg[]{new nly("This action cannot be performed while market is open!")}, SFChatConstants$ChatNotificationType.NOTIFICATION_MARKET);
            return false;
        }
        hsc hsc2 = null;
        for (hsc hsc3 : nle.aaa(this.avbd.aumq.mmo(), hsc.class)) {
            if (hsc3 == null || !hsc3.mkj().getGUID().equals(fps2.ahxo)) continue;
            hsc2 = hsc3;
            break;
        }
        if (hsc2 == null) {
            SFGuiManagerDarkfall.aoff.aaa(null, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_GEM_ENCHANTING_INTERACTION_COULD_NOT_START);
            return false;
        }
        Object object = null;
        int n = 0;
        int[] nArray = new int[]{1600, 1584, 1616, 1483, 1468, 1451};
        for (int n2 : nArray) {
            object = hsc2.cxr(n2);
            if (object == null || ((aft)object).getEnchantmentInfo() == null && n2 != 1616) continue;
            this.avbo = object;
            ++n;
        }
        if (n != 1) {
            this.avbn = null;
            this.avbo = null;
            SFGuiManagerDarkfall.aoff.aaa(null, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_GEM_ENCHANTING_INTERACTION_COULD_NOT_START);
            return false;
        }
        Object object2 = hsc2.adl(11072);
        if (object2 == null || ((agi)object2).aqc().isEmpty() || dho.arc(((agi)object2).aqc()) == null) {
            SFGuiManagerDarkfall.aoff.aaa(null, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_GEM_ENCHANTING_INTERACTION_COULD_NOT_START);
            return false;
        }
        this.cvjw = null;
        if (this.avbo.getType() == 1616) {
            this.cvjw = SFRecipeTransmutation.getGemRecipe(((agi)object2).aqc());
        }
        if (this.avbo.getType() == 1616 && this.cvjw == null) {
            afx afx2 = hsc2.adi(11056);
            if (afx2 == null || !SFGamelogicInfo.sby().dxh(afx2.aop())) {
                SFGuiManagerDarkfall.aoff.aaa(null, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_GEM_ENCHANTING_INTERACTION_COULD_NOT_START);
                return false;
            }
            this.TargetResourceType = afx2.aop();
        }
        this.avbm = jzz2;
        this.avbn = hsc2;
        this.avbp = dho.arc(((agi)object2).aqc());
        SFGuiDarkfall sFGuiDarkfall = SFGuiManagerDarkfall.aoff.mkz();
        if (sFGuiDarkfall != null) {
            sFGuiDarkfall.aac(sFGuiDarkfall.annr.amtk);
        }
        return true;
    }

    @Override
    public void oji() {
        SFGuiDarkfall sFGuiDarkfall = SFGuiManagerDarkfall.aoff.mkz();
        if (sFGuiDarkfall != null) {
            sFGuiDarkfall.ozt();
        }
        this.avbo = null;
        this.avbn = null;
        this.avbp = null;
        this.TargetResourceType = 0;
        this.cvjw = null;
        if (this.avbm != null) {
            this.avbm.aaa(SFItemInteractionDispatcher$InteractionType.CLICK, this);
            this.avbm = null;
        }
    }

    @Override
    public boolean aaa(SFItemInteractionDispatcher$InteractionType sFItemInteractionDispatcher$InteractionType, SFItemInteractionDispatcher$InteractionEvent sFItemInteractionDispatcher$InteractionEvent, Object[] objectArray) {
        switch (sFItemInteractionDispatcher$InteractionEvent) {
            case LEFT_CLICK_PRESSED: {
                if (objectArray.length != 1 || !(objectArray[0] instanceof ipi)) break;
                if (this.avbm == null || this.avbp == null) {
                    return false;
                }
                ipi ipi2 = (ipi)objectArray[0];
                hsc hsc2 = ipi2.ngb();
                if (hsc2 == null) {
                    SFGuiManagerDarkfall.aoff.aaa(null, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_GEM_ENCHANTING_INTERACTION_COULD_NOT_START);
                    return false;
                }
                if (!SFResourceConstants.brh(hsc2.aobs.Type)) {
                    SFGuiManagerDarkfall.aoff.aaa(new nlg[]{hsc2.aobs.miq()}, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_ENCHANTING_NOT_ALLOWED);
                    return false;
                }
                if (this.cvjw == null && !this.avbp.containsResource(hsc2.aobs.Type)) {
                    SFGuiManagerDarkfall.aoff.aaa(new nlg[]{new nmc(this.avbp.Name)}, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_GEM_ENCHANTING_INTERACTION_WRONG_TARGET_GROUP);
                    return false;
                }
                if (this.TargetResourceType > 0 || this.cvjw != null) {
                    if (hsc2.cxr(1616) != null) {
                        SFGuiManagerDarkfall.aoff.aaa(new nlg[]{hsc2.aobs.miq()}, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_GEM_ENCHANTING_INTERACTION_TARGET_ALREADY_TRANSMUT);
                        return false;
                    }
                    if (this.cvjw != null && this.cvjw.getGemTarget(hsc2.aobs.Type) <= 0) {
                        SFGuiManagerDarkfall.aoff.aaa(new nlg[]{new nly(this.cvjw.getGemWeaponTypeNames())}, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_GEM_ENCHANTING_INTERACTION_WRONG_TARGET_PARENT);
                        return false;
                    }
                    int n = SFGamelogicInfo.sby().dxi(hsc2.aobs.Type);
                    if (this.cvjw == null && !SFGamelogicInfo.sby().adz(this.TargetResourceType, n)) {
                        ngx ngx2 = SFGamelogicInfo.sby().dxj(SFGamelogicInfo.sby().dxi(this.TargetResourceType));
                        SFGuiManagerDarkfall.aoff.aaa(new nlg[]{ngx2.getNameUtterance()}, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_GEM_ENCHANTING_INTERACTION_WRONG_TARGET_PARENT);
                        return false;
                    }
                } else {
                    SFEnchantmentConstants$EnchantmentType[] sFEnchantmentConstants$EnchantmentTypeArray = SFEnchantmentConstants.aol(hsc2.aobs.Type);
                    int n = 0;
                    boolean bl = false;
                    boolean bl2 = false;
                    if (sFEnchantmentConstants$EnchantmentTypeArray.length == 1 && sFEnchantmentConstants$EnchantmentTypeArray[0] == SFEnchantmentConstants$EnchantmentType.POSTFIX && this.avbo.getType() == 1600 && this.avbo.getEnchantmentInfo().PostfixName != null) {
                        this.avbo.setType(1584);
                    }
                    for (SFEnchantmentConstants$EnchantmentType sFEnchantmentConstants$EnchantmentType : sFEnchantmentConstants$EnchantmentTypeArray) {
                        aft aft2;
                        if (sFEnchantmentConstants$EnchantmentType.AttributeType == 1616) {
                            ++n;
                            continue;
                        }
                        if (sFEnchantmentConstants$EnchantmentType.AttributeType == this.avbo.getType()) {
                            bl2 = true;
                        }
                        if ((aft2 = hsc2.cxr(sFEnchantmentConstants$EnchantmentType.AttributeType)) == null) continue;
                        ++n;
                        if (aft2.aoc() != this.avbo.aoc()) continue;
                        bl = true;
                    }
                    if (!bl2) {
                        SFGuiManagerDarkfall.aoff.aaa(new nlg[]{hsc2.aobs.miq()}, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_ENCHANTING_NOT_ALLOWED);
                        return false;
                    }
                    if (SFGamelogicInfo.sby().adz(hsc2.aobs.Type, SFResourceConstants.ujc) && n >= 1) {
                        SFGuiManagerDarkfall.aoff.aaa(new nlg[]{hsc2.aobs.miq()}, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_GEM_ENCHANTING_INTERACTION_TARGET_TOO_MANY);
                        return false;
                    }
                    if (n >= sFEnchantmentConstants$EnchantmentTypeArray.length) {
                        SFGuiManagerDarkfall.aoff.aaa(new nlg[]{hsc2.aobs.miq()}, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_GEM_ENCHANTING_INTERACTION_TARGET_TOO_MANY);
                        return false;
                    }
                    if (n >= sFEnchantmentConstants$EnchantmentTypeArray.length) {
                        SFGuiManagerDarkfall.aoff.aaa(new nlg[]{hsc2.aobs.miq()}, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_GEM_ENCHANTING_INTERACTION_TARGET_TOO_MANY);
                        return false;
                    }
                    if (bl) {
                        SFGuiManagerDarkfall.aoff.aaa(new nlg[]{new nmc(this.avbo.getEnchantmentName())}, SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_GEM_ENCHANTING_INTERACTION_TARGET_ALREADY_HAS);
                        return false;
                    }
                }
                SFGUID sFGUID = this.avbn.mkj().getGUID();
                this.oji();
                this.aaa(hsc2, sFGUID);
                return true;
            }
            case RIGHT_CLICK_PRESSED: {
                if (this.avbm != null) {
                    this.oji();
                    return true;
                }
                return false;
            }
            case KEY_PRESSED: {
                if (objectArray.length != 2 || !(objectArray[0] instanceof Integer)) {
                    return false;
                }
                int n = (Integer)objectArray[0];
                if (this.avbm != null && n == 27) {
                    this.oji();
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    void aaa(SFGUID sFGUID, hsa hsa2) {
        this.avbj = sFGUID;
        this.avbk = hsa2;
        this.avbf.say();
    }

    void mxz() {
        boolean bl = false;
        hjv hjv2 = this.avbe.oaf();
        if (hjv2.aljo && hjv2.aljn.aobs.aab(hsa.aoeh)) {
            bl = true;
        }
        if (bl != this.avbl) {
            this.avbl = bl;
            this.ojj();
        }
    }

    private void ojj() {
        this.avbg.say();
    }

    private void bal(boolean bl) {
        this.avbc.btpz.aab(bl, gkc.class, this.avbh);
        this.avbe.oae().aaa(bl, this.avbi);
    }
}

