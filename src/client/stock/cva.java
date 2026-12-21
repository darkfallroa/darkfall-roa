// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class cva {
    private final cux rty;
    private final doi rtz;
    private Map rua = new EnumMap(SFSkillExtension$ExtensionType.class);
    private static final SFListItemTree rub = SFGamelogicInfo.sbz();

    public cva(cux cux2) {
        this.rty = cux2;
        this.rtz = this.rty.haf();
    }

    public void aaa(dnf[] dnfArray) {
        assert (dnfArray != null);
        block18: for (dnf dnf2 : dnfArray) {
            SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = dnf2.xrc;
            switch (sFSkillExtension$ExtensionType) {
                case ALLOW_FIRING_UNDER_WATER: {
                    this.aaa(dnf2, bsb.mqs);
                    continue block18;
                }
                case ALLOW_JUMPING: {
                    this.aaa(dnf2, bsb.mrb);
                    continue block18;
                }
                case CONSUME_LESS_STAMINA: {
                    this.aaa(dnf2, bsb.mqv);
                    continue block18;
                }
                case DESTROYER: {
                    this.aaa(dnf2, bsb.mqt);
                    continue block18;
                }
                case DOUBLE_JUMP: {
                    continue block18;
                }
                case EXTRA_DAMAGE: {
                    this.aaa(dnf2, bsb.mqy);
                    continue block18;
                }
                case FASTER_MISSILE: {
                    this.aaa(dnf2, bsb.mra);
                    continue block18;
                }
                case GUARDSMAN: {
                    this.aaa(dnf2, bsb.mqx);
                    continue block18;
                }
                case INDESTRUCTIBLE: {
                    this.aaa(dnf2, 354, 10.0f);
                    this.aaa(dnf2, 4.0f);
                    continue block18;
                }
                case LONGER_MAX_TRAVEL: {
                    this.aaa(dnf2, bsb.mqz);
                    continue block18;
                }
                case MAGE_HUNTER: {
                    this.aaa(dnf2, 354, 10.0f);
                    this.aaa(dnf2, 3.0f);
                    continue block18;
                }
                case MAGE_KILLER: {
                    this.aaa(dnf2, bsb.mrc);
                    continue block18;
                }
                case MANA_SHIELD: {
                    this.aaa(dnf2, bsb.mrd);
                    continue block18;
                }
                case MASTER_SCOUT: {
                    this.aaa(dnf2, bsb.mre);
                    continue block18;
                }
                case SIDE_STEP: {
                    continue block18;
                }
                case UNFAZED: {
                    this.aaa(dnf2, bsb.mrg);
                    continue block18;
                }
                default: {
                    nhv.aav(5, "SFSkillExtensionEffectManager", "handleSkillExtensionActivated() Invalid extensiontype provided: " + String.valueOf((Object)sFSkillExtension$ExtensionType));
                }
            }
        }
    }

    public void aaa(SFSkillExtension sFSkillExtension) {
        assert (sFSkillExtension != null);
        assert (sFSkillExtension.xqw != null);
        if (SFGamelogicInfo.sbz().adz(sFSkillExtension.xqv, SFSkillConstants.wdl)) {
            return;
        }
        int n = sFSkillExtension.xqw.length;
        block15: for (int i = 0; i < n; ++i) {
            SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = sFSkillExtension.xqw[i];
            switch (sFSkillExtension$ExtensionType) {
                case ALLOW_FIRING_UNDER_WATER: {
                    float f = this.rty.gvx().adg(386) * -0.05f;
                    this.aaa(sFSkillExtension, i, 386, f);
                    continue block15;
                }
                case CONSUME_LESS_STAMINA: {
                    continue block15;
                }
                case DESTROYER: {
                    float f = this.rty.gvx().adg(386) * -0.05f;
                    this.aaa(sFSkillExtension, i, 386, f);
                    this.aab(sFSkillExtension.xqv, sFSkillExtension$ExtensionType);
                    continue block15;
                }
                case EXTRA_DAMAGE: {
                    continue block15;
                }
                case FASTER_MISSILE: {
                    continue block15;
                }
                case GUARDSMAN: {
                    float f = this.rty.gvx().adg(386) * -0.1f;
                    this.aaa(sFSkillExtension, i, 386, f);
                    continue block15;
                }
                case INDESTRUCTIBLE: {
                    float f = this.rty.gvx().adg(386) * -0.05f;
                    this.aaa(sFSkillExtension, i, 386, f);
                    this.aab(sFSkillExtension.xqv, sFSkillExtension$ExtensionType);
                    continue block15;
                }
                case LONGER_MAX_TRAVEL: {
                    continue block15;
                }
                case MAGE_HUNTER: {
                    float f = this.rty.gvx().adg(386) * -0.05f;
                    this.aaa(sFSkillExtension, i, 386, f);
                    this.aab(sFSkillExtension.xqv, sFSkillExtension$ExtensionType);
                    continue block15;
                }
                case MAGE_KILLER: {
                    float f = this.rty.gvx().adg(386) * -0.05f;
                    this.aaa(sFSkillExtension, i, 386, f);
                    this.aab(sFSkillExtension.xqv, sFSkillExtension$ExtensionType);
                    continue block15;
                }
                case MANA_SHIELD: {
                    continue block15;
                }
                case MASTER_SCOUT: {
                    continue block15;
                }
                case UNFAZED: {
                    continue block15;
                }
                default: {
                    nhv.aav(5, "SFSkillExtensionEffectManager", "handleSkillExtensionAdded() Invalid extensiontype provided: " + String.valueOf((Object)sFSkillExtension$ExtensionType));
                }
            }
        }
    }

    public void aab(dnf[] dnfArray) {
        assert (dnfArray != null);
        block18: for (dnf dnf2 : dnfArray) {
            SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = dnf2.xrc;
            switch (sFSkillExtension$ExtensionType) {
                case ALLOW_FIRING_UNDER_WATER: {
                    this.aaa(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case ALLOW_JUMPING: {
                    this.aaa(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case CONSUME_LESS_STAMINA: {
                    this.aaa(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case DESTROYER: {
                    this.aaa(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case DOUBLE_JUMP: {
                    continue block18;
                }
                case EXTRA_DAMAGE: {
                    this.aaa(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case FASTER_MISSILE: {
                    this.aaa(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case GUARDSMAN: {
                    this.aaa(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case INDESTRUCTIBLE: {
                    assert (this.rtz.xut.size() == 8);
                    this.hhd();
                    continue block18;
                }
                case LONGER_MAX_TRAVEL: {
                    this.aaa(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case MAGE_HUNTER: {
                    assert (this.rtz.xut.size() == 8);
                    this.hhd();
                    continue block18;
                }
                case MAGE_KILLER: {
                    this.aaa(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case MANA_SHIELD: {
                    this.aaa(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case MASTER_SCOUT: {
                    this.aaa(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case SIDE_STEP: {
                    this.aaa(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case UNFAZED: {
                    this.aaa(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                default: {
                    nhv.aav(5, "SFSkillExtensionEffectManager", "handleSkillExtensionDeactivated() Invalid extensiontype provided: " + String.valueOf((Object)sFSkillExtension$ExtensionType));
                }
            }
        }
    }

    public void aab(SFSkillExtension sFSkillExtension) {
        assert (sFSkillExtension != null);
        assert (sFSkillExtension.xqw != null);
        if (SFGamelogicInfo.sbz().adz(sFSkillExtension.xqv, SFSkillConstants.wdl)) {
            return;
        }
        block18: for (SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType : sFSkillExtension.xqw) {
            switch (sFSkillExtension$ExtensionType) {
                case ALLOW_FIRING_UNDER_WATER: {
                    this.aab(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case ALLOW_JUMPING: {
                    this.aab(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case CONSUME_LESS_STAMINA: {
                    continue block18;
                }
                case DESTROYER: {
                    this.aab(sFSkillExtension$ExtensionType);
                    this.aac(sFSkillExtension.xqv, sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case DOUBLE_JUMP: {
                    this.aab(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case EXTRA_DAMAGE: {
                    continue block18;
                }
                case FASTER_MISSILE: {
                    continue block18;
                }
                case GUARDSMAN: {
                    this.aab(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case INDESTRUCTIBLE: {
                    this.aab(sFSkillExtension$ExtensionType);
                    this.aac(sFSkillExtension.xqv, sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case LONGER_MAX_TRAVEL: {
                    continue block18;
                }
                case MAGE_HUNTER: {
                    this.aab(sFSkillExtension$ExtensionType);
                    this.aac(sFSkillExtension.xqv, sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case MAGE_KILLER: {
                    this.aab(sFSkillExtension$ExtensionType);
                    this.aac(sFSkillExtension.xqv, sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case MANA_SHIELD: {
                    continue block18;
                }
                case MASTER_SCOUT: {
                    continue block18;
                }
                case SIDE_STEP: {
                    this.aab(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case UNFAZED: {
                    this.aab(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                default: {
                    nhv.aav(5, "SFSkillExtensionEffectManager", "handleSkillExtensionRemoved() Invalid extensiontype provided: " + String.valueOf((Object)sFSkillExtension$ExtensionType));
                }
            }
        }
    }

    private void aaa(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType, SFGUID sFGUID) {
        cuf cuf2 = (cuf)this.rua.get((Object)sFSkillExtension$ExtensionType);
        if (cuf2 == null) {
            cuf2 = new cuf(sFSkillExtension$ExtensionType);
            this.rua.put(sFSkillExtension$ExtensionType, cuf2);
        }
        cuf2.rll = sFGUID;
    }

    private void aab(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType, SFGUID sFGUID) {
        cuf cuf2 = (cuf)this.rua.get((Object)sFSkillExtension$ExtensionType);
        if (cuf2 == null) {
            cuf2 = new cuf(sFSkillExtension$ExtensionType);
            this.rua.put(sFSkillExtension$ExtensionType, cuf2);
        }
        if (cuf2.rlm == null) {
            cuf2.rlm = ner.dwb(5);
        }
        cuf2.rlm.add(sFGUID);
    }

    private void aaa(SFSkillExtension sFSkillExtension, int n, int n2, float f) {
        assert (sFSkillExtension != null);
        assert (sFSkillExtension.xqw.length > n);
        this.aaa(sFSkillExtension.xqv, sFSkillExtension.xqw[n], n2, f);
    }

    private void aaa(dnf dnf2, int n, float f) {
        this.aaa(dnf2.xrb, dnf2.xrc, n, f);
    }

    private void aaa(int n, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType, int n2, float f) {
        assert (n > 0);
        assert (sFSkillExtension$ExtensionType != null);
        assert (n2 > 0);
        assert (f != 0.0f);
        azz azz2 = new azz();
        azz2.aiu(this.rty.getMessageDelegator().kbu());
        azz2.abc(-2.0);
        azz2.aou(1);
        azz2.aov(2);
        azz2.aow(0);
        azz2.aiv(this.rty.getGUID());
        azz2.aox(this.rty.getResourceType());
        azz2.aoy(n);
        azz2.apa(1);
        azz2.aot(n2);
        azz2.acl(0.0f);
        azz2.ack(f);
        azz2.acm(f);
        boolean bl = true;
        switch (n2) {
            case 354: {
                azz2.aoz(bsb.mqg);
                break;
            }
            case 386: {
                azz2.aoz(bsb.mqh);
                bl = false;
                break;
            }
            case 1680: {
                azz2.aoz(bsb.mpr);
                break;
            }
            case 1744: {
                azz2.aoz(bsb.mps);
                break;
            }
            case 2096: {
                azz2.aoz(bsb.mpx);
                break;
            }
            case 2704: {
                azz2.aoz(bsb.mpz);
                break;
            }
            case 3248: {
                azz2.aoz(bsb.mqc);
                break;
            }
            case 3536: {
                azz2.aoz(bsb.mqe);
                break;
            }
            case 5536: {
                azz2.aoz(bsb.mqp);
                break;
            }
            default: {
                nhv.aav(5, "SFSkillExtensionEffectManager", "createAttributeModifier() Invalid attributetype provided: '" + SFAttributeTypes.adx(n2) + "'");
                return;
            }
        }
        if (bl) {
            this.rtz.bbx(azz2.cik());
        } else {
            this.aab(sFSkillExtension$ExtensionType, azz2.cik());
        }
        this.rty.aaa(azz2, this.rty.gdz().gav());
    }

    private void aaa(int n, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType, int n2) {
        assert (n > 0);
        assert (sFSkillExtension$ExtensionType != null);
        assert (n2 > 0);
        azz azz2 = new azz();
        azz2.aiu(this.rty.getMessageDelegator().kbu());
        azz2.abc(-2.0);
        azz2.aou(1);
        azz2.aov(2);
        azz2.aow(0);
        azz2.aiv(this.rty.getGUID());
        azz2.aox(this.rty.getResourceType());
        azz2.aoy(n);
        azz2.aoz(n2);
        azz2.apa(1);
        azz2.aot(10640);
        azz2.acl(0.0f);
        azz2.ack(1.0f);
        azz2.acm(1.0f);
        this.aaa(sFSkillExtension$ExtensionType, azz2.cik());
        if (azz2 != null && this.rty != null && this.rty.gdz() != null) {
            this.rty.aaa(azz2, this.rty.gdz().gav());
        }
    }

    private void aaa(dnf dnf2, int n) {
        assert (dnf2 != null);
        this.aaa(dnf2.xrb, dnf2.xrc, n);
    }

    private void aaa(dnf dnf2, float f) {
        assert (dnf2 != null);
        assert (dnf2.xrb > 0);
        assert (f != 0.0f);
        this.aaa(dnf2, 1680, f);
        this.aaa(dnf2, 1744, f);
        this.aaa(dnf2, 2096, f);
        this.aaa(dnf2, 2704, f);
        this.aaa(dnf2, 3248, f);
        this.aaa(dnf2, 3536, f);
        this.aaa(dnf2, 5536, f);
    }

    private void aaa(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        cuf cuf2 = (cuf)this.rua.get((Object)sFSkillExtension$ExtensionType);
        if (cuf2 == null) {
            nhv.aav(5, "SFSkillExtensionEffectManager", "removeDummyModifier() No extensioneffectdata mapped to " + String.valueOf((Object)sFSkillExtension$ExtensionType));
            return;
        }
        if (cuf2.rll == null) {
            nhv.aav(5, "SFSkillExtensionEffectManager", "removeDummyModifier() DummyModifierGUID is null in extensioneffectdata mapped to " + String.valueOf((Object)sFSkillExtension$ExtensionType));
            return;
        }
        SFGUID sFGUID = cuf2.rll;
        cuf2.rll = null;
        this.rty.gvz().abh(sFGUID);
        if (cuf2.hee()) {
            this.rua.remove((Object)sFSkillExtension$ExtensionType);
        }
    }

    private void aab(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        cuf cuf2 = (cuf)this.rua.get((Object)sFSkillExtension$ExtensionType);
        if (cuf2 == null) {
            nhv.aav(5, "SFSkillExtensionEffectManager", "removeModifiers() No extensioneffectdata mapped to " + String.valueOf((Object)sFSkillExtension$ExtensionType));
            return;
        }
        if (cuf2.rlm == null) {
            nhv.aav(5, "SFSkillExtensionEffectManager", "removeModifiers() ModifierGUIDs list is null in extensioneffectdata mapped to " + String.valueOf((Object)sFSkillExtension$ExtensionType));
            return;
        }
        int n = cuf2.rlm.size();
        for (int i = 0; i < n; ++i) {
            SFGUID sFGUID = (SFGUID)cuf2.rlm.get(i);
            this.rty.gvz().abh(sFGUID);
        }
        cuf2.rlm = null;
        if (cuf2.hee()) {
            this.rua.remove((Object)sFSkillExtension$ExtensionType);
        }
    }

    private void hhd() {
        if (this.rtz.xut.isEmpty()) {
            nhv.aav(5, "SFSkillExtensionEffectManager", "removeSkillExtensionEffectModifiers() SkillExtensionEffectGUIDs list is empty.");
            return;
        }
        int n = this.rtz.xut.size();
        for (int i = 0; i < n; ++i) {
            SFGUID sFGUID = (SFGUID)this.rtz.xut.get(i);
            this.rty.gvz().abh(sFGUID);
        }
        this.rtz.xut.clear();
    }

    private boolean aaa(int n, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        assert (n > 0);
        assert (sFSkillExtension$ExtensionType != null);
        for (cuf cuf2 : this.rua.values()) {
            if (cuf2.rlk == sFSkillExtension$ExtensionType || cuf2.rlp != n) continue;
            return true;
        }
        return false;
    }

    private void aab(int n, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        assert (n > 0);
        assert (sFSkillExtension$ExtensionType != null);
        cuf cuf2 = (cuf)this.rua.get((Object)sFSkillExtension$ExtensionType);
        if (cuf2 == null) {
            cuf2 = new cuf(sFSkillExtension$ExtensionType);
            this.rua.put(sFSkillExtension$ExtensionType, cuf2);
        }
        cuf2.rlp = n;
        if (this.aaa(n, sFSkillExtension$ExtensionType)) {
            return;
        }
        this.rty.had().aaa(n, 3.14496E7, SFSkillConstants$BlockingGroupTypes.BLOCK_SPELLS_FOR_SKILLEXTENSIONS, false);
    }

    private void aac(int n, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        assert (n > 0);
        assert (sFSkillExtension$ExtensionType != null);
        cuf cuf2 = (cuf)this.rua.get((Object)sFSkillExtension$ExtensionType);
        if (cuf2 == null) {
            nhv.aav(5, "SFSkillExtensionEffectManager", "unregisterGroupBlocking() No extensioneffectdata mapped to " + String.valueOf((Object)sFSkillExtension$ExtensionType));
            return;
        }
        assert (cuf2.rlp == n);
        cuf2.rlp = 0;
        if (cuf2.hee()) {
            this.rua.remove((Object)sFSkillExtension$ExtensionType);
        }
        if (this.aaa(n, sFSkillExtension$ExtensionType)) {
            return;
        }
        this.rty.had().aaa(n, SFSkillConstants$BlockingGroupTypes.BLOCK_SPELLS_FOR_SKILLEXTENSIONS);
    }
}

