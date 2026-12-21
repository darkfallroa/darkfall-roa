// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;

public class axx
extends axn {
    private boolean hdg = false;
    private ccw hdh = null;
    private ccx[] hdi = null;
    private cey hdj = null;
    private int hdk = 0;
    private final Map cmds = ner.rzk();
    private double cmdt = 0.0;
    private static final double cmdu = 5.0;

    public axx() {
        this.hcb = SFConstraintConstants$ConstraintTypes.ENCHANTING_INGREDIENT_CONSTRAINT;
    }

    public final ccw cfh() {
        return this.hdh;
    }

    public final ccx[] cfi() {
        return this.hdi;
    }

    public final int cfj() {
        return this.hdk;
    }

    public final void cfk() {
        assert (this.hdj != null);
        assert (this.hdj.fqw() != null);
        assert (this.hdj.ftl() != null);
        assert (this.hdj.fqw().length == this.hdj.ftl().length);
        cec cec2 = (cec)this.hce.ioi().isy().hag().fgb();
        if (cec2 == null) {
            return;
        }
        cec2.aac(this.hdj);
    }

    @Override
    public final void reset() {
        super.reset();
        cdk cdk2 = this.hce.ioi().isy().hag().fgb().fmj();
        if (this.hdh != null && this.hdh.ohs != null) {
            cel cel2 = this.hdh.ohs;
            assert (cel2.orc != null);
            assert (cel2.ord != null);
            if (!cdk2.aaa(cel2.orc, cel2.ord)) {
                // empty if block
            }
            this.hdh.ohs = null;
        }
        if (this.hdi != null) {
            for (ccx object : this.hdi) {
                if (object == null) continue;
                for (ccw ccw2 : object.ohu) {
                    if (ccw2.ohs == null) continue;
                    cel cel2 = ccw2.ohs;
                    assert (cel2.orc != null);
                    assert (cel2.ord != null);
                    if (!cdk2.aaa(cel2.orc, cel2.ord)) {
                        // empty if block
                    }
                    ccw2.ohs = null;
                }
            }
        }
        if (this.hdj != null && this.hdj.ftl() != null) {
            assert (this.hdj.fqw() != null);
            assert (this.hdj.fqw().length > 0);
            assert (this.hdj.ftl().length > 0);
            assert (this.hdj.fqw().length == this.hdj.ftl().length);
            int n = this.hdj.fqw().length;
            for (int i = 0; i < n; ++i) {
                SFGUID sFGUID = this.hdj.fqw()[i].GUID;
                ngg ngg2 = this.hdj.ftl()[i];
                if (cdk2.aaa(sFGUID, ngg2)) continue;
            }
        }
        this.wmv();
        this.hdg = false;
        this.hdh = null;
        this.hdi = null;
        this.hdj = null;
        this.hdk = 0;
    }

    private void wmv() {
        if (this.cmds.isEmpty()) {
            return;
        }
        cdk cdk2 = this.hce.ioi().isy().hag().fgb().fmj();
        for (Map.Entry entry : this.cmds.entrySet()) {
            axx.aaa(cdk2, (ccw)entry.getKey(), (cel)entry.getValue());
        }
        this.cmds.clear();
    }

    private static void aaa(cdk cdk2, ccw ccw2, cel cel2) {
        if (cel2 == null || ccw2.ohs != cel2) {
            return;
        }
        if (!cdk2.aaa(cel2.orc, cel2.ord)) {
            // empty if block
        }
        ccw2.ohs = null;
    }

    @Override
    protected final boolean cdn() {
        if (!this.hdg) {
            this.hcf = null;
            this.hcg = null;
            if (this.cfl()) {
                this.hdg = true;
            } else {
                this.wmv();
                this.hdh = null;
                this.hdi = null;
                this.hdj = null;
            }
        }
        return this.hdg;
    }

    private boolean aaa(ccw ccw2, cdb cdb2, boolean bl) {
        assert (ccw2 != null);
        assert (cdb2 != null);
        float f = this.hce.ioo();
        ayz ayz2 = ccw2.ahg(f);
        if (!ayz2.hez) {
            this.hcf = ayz2.hcf;
            this.hcg = ayz2.hcg;
            return false;
        }
        if (!bl) {
            return true;
        }
        ngg ngg2 = cdb2.fmj().aax(ccw2.ohr.getGUID(), true);
        if (ngg2 == null) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_ITEM_IS_LOCKED;
            this.hcg = new nlg[]{SFResourceConstants.bru(ccw2.ohr.getResourceType())};
            return false;
        }
        ccw2.ohs = new cel(ccw2.ohr.getGUID(), ngg2);
        this.cmds.put(ccw2, ccw2.ohs);
        return true;
    }

    private boolean aaa(ccx ccx2, cdb cdb2, boolean bl) {
        assert (ccx2 != null);
        assert (cdb2 != null);
        float f = this.hce.ioo();
        ayz ayz2 = ccx2.ahh(f);
        if (!ayz2.hez) {
            this.hcf = ayz2.hcf;
            this.hcg = ayz2.hcg;
            return false;
        }
        if (!bl) {
            return true;
        }
        cdk cdk2 = cdb2.fmj();
        int n = ccx2.ohu.length;
        for (int i = 0; i < n; ++i) {
            ccw ccw2 = ccx2.ohu[i];
            ngg ngg2 = cdk2.aax(ccw2.ohr.getGUID(), true);
            if (ngg2 == null) {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_INGREDIENT_IS_LOCKED;
                this.hcg = new nlg[]{SFResourceConstants.bru(ccw2.ohr.getResourceType())};
                for (int j = 0; j < i; ++j) {
                    axx.aaa(cdk2, ccx2.ohu[j], (cel)this.cmds.remove(ccx2.ohu[j]));
                }
                return false;
            }
            ccw2.ohs = new cel(ccw2.ohr.getGUID(), ngg2);
            this.cmds.put(ccw2, ccw2.ohs);
        }
        return true;
    }

    private boolean cfl() {
        int n;
        assert (!this.hdg);
        assert (this.hdh == null);
        assert (this.hdi == null);
        assert (this.hdj == null);
        cdb cdb2 = this.hce.ioi().isy().hag().fgb();
        if (cdb2 == null) {
            return false;
        }
        boolean bl = this.hce.ioy();
        cdv cdv2 = (cdv)((Object)cdb2);
        this.hdh = cdv2.aac(SFEnchantmentConstants$EnchantmentSlotTypes.ITEM);
        if (!this.aaa(this.hdh, cdb2, bl)) {
            this.aaa(cdv2, new SFChatConstants$ChatNotificationType[0], new boolean[0]);
            return false;
        }
        this.hdi = new ccx[3];
        this.hdi[0] = cdv2.aac((SFEnchantmentConstants$EnchantmentSlotTypes)SFEnchantmentConstants$EnchantmentSlotTypes.TRANSMUTATION_RARE_INGREDIENT).ohq;
        this.hdi[1] = cdv2.aac((SFEnchantmentConstants$EnchantmentSlotTypes)SFEnchantmentConstants$EnchantmentSlotTypes.PREFIX_RARE_INGREDIENT).ohq;
        this.hdi[2] = cdv2.aac((SFEnchantmentConstants$EnchantmentSlotTypes)SFEnchantmentConstants$EnchantmentSlotTypes.POSTFIX_RARE_INGREDIENT).ohq;
        SFChatConstants$ChatNotificationType[] sFChatConstants$ChatNotificationTypeArray = new SFChatConstants$ChatNotificationType[this.hdi.length];
        nlg[][] nlgArray = new nlg[this.hdi.length][];
        boolean[] blArray = new boolean[this.hdi.length];
        boolean bl2 = false;
        int n2 = this.hdi.length;
        for (n = 0; n < n2; ++n) {
            blArray[n] = this.hdi[n].fma();
            if (n == 1) {
                if (this.hdh.ohr.acw(1600) && this.hdi[n].fma()) {
                    this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_ENCHANTMENT_PREFIX_ALREADY_FOUND;
                    this.hcg = new nlg[]{SFResourceConstants.bru(this.hdh.ohr.getResourceType())};
                    return false;
                }
            } else if (n == 2 && this.hdh.ohr.acw(1584) && this.hdi[n].fma()) {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_ENCHANTMENT_POSTFIX_ALREADY_FOUND;
                this.hcg = new nlg[]{SFResourceConstants.bru(this.hdh.ohr.getResourceType())};
                return false;
            }
            this.hcf = null;
            this.hcg = null;
            if (this.aaa(this.hdi[n], cdb2, bl)) {
                bl2 = true;
                continue;
            }
            sFChatConstants$ChatNotificationTypeArray[n] = this.hcf;
            nlgArray[n] = this.hcg;
            this.hdi[n] = null;
        }
        if (!bl2) {
            this.aaa(sFChatConstants$ChatNotificationTypeArray, nlgArray, blArray);
            this.aaa(cdv2, sFChatConstants$ChatNotificationTypeArray, blArray);
            return false;
        }
        n = 50;
        for (ccx ccx2 : this.hdi) {
            if (ccx2 == null) continue;
            n += 50;
        }
        int n3 = this.hce.imd().xeq + 1;
        if (n3 > 1) {
            n *= n3;
        }
        this.hdj = this.aaa(cdb2, n);
        if (this.hdj == null) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_ENCHANTING_GOLD_NOT_FOUND;
            this.hcg = new nlg[]{new nlp(n)};
            return false;
        }
        this.hdk = n;
        return true;
    }

    private void aaa(SFChatConstants$ChatNotificationType[] sFChatConstants$ChatNotificationTypeArray, nlg[][] nlgArray, boolean[] blArray) {
        int n;
        int n2 = -1;
        int n3 = blArray.length;
        for (n = 0; n < n3; ++n) {
            if (!blArray[n] || sFChatConstants$ChatNotificationTypeArray[n] == null) continue;
            n2 = n;
            break;
        }
        if (n2 < 0) {
            n3 = sFChatConstants$ChatNotificationTypeArray.length;
            for (n = 0; n < n3; ++n) {
                if (sFChatConstants$ChatNotificationTypeArray[n] == null) continue;
                n2 = n;
                break;
            }
        }
        if (n2 < 0) {
            return;
        }
        this.hcf = sFChatConstants$ChatNotificationTypeArray[n2];
        this.hcg = nlgArray[n2];
    }

    private void aaa(cdv cdv2, SFChatConstants$ChatNotificationType[] sFChatConstants$ChatNotificationTypeArray, boolean[] blArray) {
        int n;
        double d = this.hce.ioi().isy().getMessageDelegator().fcs().TotalTime;
        if (d < this.cmdt + 5.0) {
            return;
        }
        this.cmdt = d;
        nhv.aav(5, "SFEnchantingIngredientConstraint", "logRefusalDiagnostics() Enchant refused for " + String.valueOf(this.hce.ioi().isy().getGUID()) + " at skill level " + this.hce.ioo());
        int n2 = SFEnchantmentConstants$EnchantmentSlotTypes.ListOfValue.size();
        for (n = 0; n < n2; ++n) {
            SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = (SFEnchantmentConstants$EnchantmentSlotTypes)((Object)SFEnchantmentConstants$EnchantmentSlotTypes.ListOfValue.get(n));
            ccw ccw2 = cdv2.aac(sFEnchantmentConstants$EnchantmentSlotTypes);
            if (ccw2 == null) {
                nhv.aav(5, "SFEnchantingIngredientConstraint", "    " + String.valueOf((Object)sFEnchantmentConstants$EnchantmentSlotTypes) + ": no slot");
                continue;
            }
            if (ccw2.ohr == null) {
                nhv.aav(5, "SFEnchantingIngredientConstraint", "    " + String.valueOf((Object)sFEnchantmentConstants$EnchantmentSlotTypes) + ": empty");
                continue;
            }
            nhv.aav(5, "SFEnchantingIngredientConstraint", "    " + String.valueOf((Object)sFEnchantmentConstants$EnchantmentSlotTypes) + ": '" + ccw2.ohr.getResourceName() + "' quantity " + ccw2.ohr.byd() + " of " + ccw2.ohp.hhb + " required, quality " + ccw2.flz() + ", locked " + (ccw2.ohs != null));
        }
        n2 = sFChatConstants$ChatNotificationTypeArray.length;
        for (n = 0; n < n2; ++n) {
            nhv.aav(5, "SFEnchantingIngredientConstraint", "    row " + n + (blArray[n] ? " loaded" : " empty") + " -> " + String.valueOf((Object)sFChatConstants$ChatNotificationTypeArray[n]));
        }
    }

    private cey aaa(cdb cdb2, int n) {
        assert (cdb2 != null);
        assert (n > 0);
        cea cea2 = this.hce.ioi().isy().hag().fgb().fmk();
        if (cea2 == null) {
            return null;
        }
        boolean bl = this.hce.ioy();
        if (bl && cdb2.fme() instanceof cff) {
            ((cff)cdb2.fme()).eyw(n);
        }
        return cea2.aaa(SFResourceConstants.ukv, n, SFInventoryConstants$ItemStateTypes.ITEM_DETACHED, bl);
    }
}

