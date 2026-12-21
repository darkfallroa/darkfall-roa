// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGUID;

public class fwz {
    private final beo aCY;
    private final imm eCn;
    private Map gXL = new EnumMap(SFSkillExtension$ExtensionType.class);
    private static final dux Xl = hsj.bvK();

    public fwz(beo beo2) {
        this.aCY = beo2;
        this.eCn = this.aCY.atA();
    }

    public void a(jgj[] jgjArray) {
        assert (jgjArray != null);
        block18: for (jgj jgj2 : jgjArray) {
            SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = jgj2.fmD;
            switch (sFSkillExtension$ExtensionType) {
                case ALLOW_FIRING_UNDER_WATER: {
                    this.a(jgj2, mk.uD);
                    continue block18;
                }
                case ALLOW_JUMPING: {
                    this.a(jgj2, mk.uM);
                    continue block18;
                }
                case CONSUME_LESS_STAMINA: {
                    this.a(jgj2, mk.uG);
                    continue block18;
                }
                case DESTROYER: {
                    this.a(jgj2, mk.uE);
                    continue block18;
                }
                case DOUBLE_JUMP: {
                    this.a(jgj2, mk.uF);
                    continue block18;
                }
                case EXTRA_DAMAGE: {
                    this.a(jgj2, mk.uJ);
                    continue block18;
                }
                case FASTER_MISSILE: {
                    this.a(jgj2, mk.uL);
                    continue block18;
                }
                case GUARDSMAN: {
                    this.a(jgj2, mk.uI);
                    continue block18;
                }
                case INDESTRUCTIBLE: {
                    this.a(jgj2, 354, 10.0f);
                    this.a(jgj2, 7.0f);
                    continue block18;
                }
                case LONGER_MAX_TRAVEL: {
                    this.a(jgj2, mk.uK);
                    continue block18;
                }
                case MAGE_HUNTER: {
                    this.a(jgj2, 354, 10.0f);
                    this.a(jgj2, 3.0f);
                    continue block18;
                }
                case MAGE_KILLER: {
                    this.a(jgj2, mk.uN);
                    continue block18;
                }
                case MANA_SHIELD: {
                    this.a(jgj2, mk.uO);
                    continue block18;
                }
                case MASTER_SCOUT: {
                    this.a(jgj2, mk.uP);
                    continue block18;
                }
                case SIDE_STEP: {
                    this.a(jgj2, mk.uQ);
                    continue block18;
                }
                case UNFAZED: {
                    this.a(jgj2, mk.uR);
                    continue block18;
                }
                default: {
                    dkh.c(5, "SFSkillExtensionEffectManager", "handleSkillExtensionActivated() Invalid extensiontype provided: " + (Object)((Object)sFSkillExtension$ExtensionType));
                }
            }
        }
    }

    public void a(efc efc2) {
        assert (efc2 != null);
        assert (efc2.fil != null);
        if (hsj.bvK().isDescendant(efc2.SkillType, arc.aSL)) {
            return;
        }
        int n2 = efc2.fil.length;
        block18: for (int i2 = 0; i2 < n2; ++i2) {
            SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = efc2.fil[i2];
            switch (sFSkillExtension$ExtensionType) {
                case ALLOW_FIRING_UNDER_WATER: {
                    float f2 = this.aCY.aup().pv(386) * -0.05f;
                    this.a(efc2, i2, 386, f2);
                    continue block18;
                }
                case ALLOW_JUMPING: {
                    float f2 = this.aCY.aup().pv(386) * -0.1f;
                    this.a(efc2, i2, 386, f2);
                    continue block18;
                }
                case CONSUME_LESS_STAMINA: {
                    continue block18;
                }
                case DESTROYER: {
                    float f2 = this.aCY.aup().pv(386) * -0.05f;
                    this.a(efc2, i2, 386, f2);
                    this.c(efc2.SkillType, sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case DOUBLE_JUMP: {
                    float f2 = this.aCY.aup().pv(386) * -0.05f;
                    this.a(efc2, i2, 386, f2);
                    continue block18;
                }
                case EXTRA_DAMAGE: {
                    continue block18;
                }
                case FASTER_MISSILE: {
                    continue block18;
                }
                case GUARDSMAN: {
                    float f2 = this.aCY.aup().pv(386) * -0.1f;
                    this.a(efc2, i2, 386, f2);
                    continue block18;
                }
                case INDESTRUCTIBLE: {
                    float f2 = this.aCY.aup().pv(386) * -0.05f;
                    this.a(efc2, i2, 386, f2);
                    this.c(efc2.SkillType, sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case LONGER_MAX_TRAVEL: {
                    continue block18;
                }
                case MAGE_HUNTER: {
                    float f2 = this.aCY.aup().pv(386) * -0.05f;
                    this.a(efc2, i2, 386, f2);
                    this.c(efc2.SkillType, sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case MAGE_KILLER: {
                    float f2 = this.aCY.aup().pv(386) * -0.05f;
                    this.a(efc2, i2, 386, f2);
                    this.c(efc2.SkillType, sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case MANA_SHIELD: {
                    continue block18;
                }
                case MASTER_SCOUT: {
                    continue block18;
                }
                case SIDE_STEP: {
                    float f2 = this.aCY.aup().pv(386) * -0.05f;
                    this.a(efc2, i2, 386, f2);
                    continue block18;
                }
                case UNFAZED: {
                    float f2 = this.aCY.aup().pv(386) * -0.1f;
                    this.a(efc2, i2, 386, f2);
                    continue block18;
                }
                default: {
                    dkh.c(5, "SFSkillExtensionEffectManager", "handleSkillExtensionAdded() Invalid extensiontype provided: " + (Object)((Object)sFSkillExtension$ExtensionType));
                }
            }
        }
    }

    public void b(jgj[] jgjArray) {
        assert (jgjArray != null);
        block18: for (jgj jgj2 : jgjArray) {
            SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = jgj2.fmD;
            switch (sFSkillExtension$ExtensionType) {
                case ALLOW_FIRING_UNDER_WATER: {
                    this.f(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case ALLOW_JUMPING: {
                    this.f(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case CONSUME_LESS_STAMINA: {
                    this.f(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case DESTROYER: {
                    this.f(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case DOUBLE_JUMP: {
                    this.f(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case EXTRA_DAMAGE: {
                    this.f(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case FASTER_MISSILE: {
                    this.f(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case GUARDSMAN: {
                    this.f(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case INDESTRUCTIBLE: {
                    assert (this.eCn.iXq.size() == 8);
                    this.aXL();
                    continue block18;
                }
                case LONGER_MAX_TRAVEL: {
                    this.f(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case MAGE_HUNTER: {
                    assert (this.eCn.iXq.size() == 8);
                    this.aXL();
                    continue block18;
                }
                case MAGE_KILLER: {
                    this.f(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case MANA_SHIELD: {
                    this.f(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case MASTER_SCOUT: {
                    this.f(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case SIDE_STEP: {
                    this.f(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case UNFAZED: {
                    this.f(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                default: {
                    dkh.c(5, "SFSkillExtensionEffectManager", "handleSkillExtensionDeactivated() Invalid extensiontype provided: " + (Object)((Object)sFSkillExtension$ExtensionType));
                }
            }
        }
    }

    public void b(efc efc2) {
        assert (efc2 != null);
        assert (efc2.fil != null);
        if (hsj.bvK().isDescendant(efc2.SkillType, arc.aSL)) {
            return;
        }
        block18: for (SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType : efc2.fil) {
            switch (sFSkillExtension$ExtensionType) {
                case ALLOW_FIRING_UNDER_WATER: {
                    this.g(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case ALLOW_JUMPING: {
                    this.g(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case CONSUME_LESS_STAMINA: {
                    continue block18;
                }
                case DESTROYER: {
                    this.g(sFSkillExtension$ExtensionType);
                    this.d(efc2.SkillType, sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case DOUBLE_JUMP: {
                    this.g(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case EXTRA_DAMAGE: {
                    continue block18;
                }
                case FASTER_MISSILE: {
                    continue block18;
                }
                case GUARDSMAN: {
                    this.g(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case INDESTRUCTIBLE: {
                    this.g(sFSkillExtension$ExtensionType);
                    this.d(efc2.SkillType, sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case LONGER_MAX_TRAVEL: {
                    continue block18;
                }
                case MAGE_HUNTER: {
                    this.g(sFSkillExtension$ExtensionType);
                    this.d(efc2.SkillType, sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case MAGE_KILLER: {
                    this.g(sFSkillExtension$ExtensionType);
                    this.d(efc2.SkillType, sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case MANA_SHIELD: {
                    continue block18;
                }
                case MASTER_SCOUT: {
                    continue block18;
                }
                case SIDE_STEP: {
                    this.g(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                case UNFAZED: {
                    this.g(sFSkillExtension$ExtensionType);
                    continue block18;
                }
                default: {
                    dkh.c(5, "SFSkillExtensionEffectManager", "handleSkillExtensionRemoved() Invalid extensiontype provided: " + (Object)((Object)sFSkillExtension$ExtensionType));
                }
            }
        }
    }

    private void a(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType, SFGUID sFGUID) {
        ehm ehm2 = (ehm)this.gXL.get((Object)sFSkillExtension$ExtensionType);
        if (ehm2 == null) {
            ehm2 = new ehm(sFSkillExtension$ExtensionType);
            this.gXL.put(sFSkillExtension$ExtensionType, ehm2);
        }
        ehm2.fmE = sFGUID;
    }

    private void b(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType, SFGUID sFGUID) {
        ehm ehm2 = (ehm)this.gXL.get((Object)sFSkillExtension$ExtensionType);
        if (ehm2 == null) {
            ehm2 = new ehm(sFSkillExtension$ExtensionType);
            this.gXL.put(sFSkillExtension$ExtensionType, ehm2);
        }
        if (ehm2.fmF == null) {
            ehm2.fmF = kvs.Il(5);
        }
        ehm2.fmF.add(sFGUID);
    }

    private void a(efc efc2, int n2, int n3, float f2) {
        assert (efc2 != null);
        assert (efc2.fil.length > n2);
        this.a(efc2.SkillType, efc2.fil[n2], n3, f2);
    }

    private void a(jgj jgj2, int n2, float f2) {
        this.a(jgj2.SkillType, jgj2.fmD, n2, f2);
    }

    private void a(int n2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType, int n3, float f2) {
        assert (n2 > 0);
        assert (sFSkillExtension$ExtensionType != null);
        assert (n3 > 0);
        assert (f2 != 0.0f);
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.aCY.getMessageDelegator().DT());
        dsr2.bm(-2.0);
        dsr2.Cb(1);
        dsr2.kF(2);
        dsr2.Cc(0);
        dsr2.jU(this.aCY.getGUID());
        dsr2.Cd(this.aCY.br());
        dsr2.Ce(n2);
        dsr2.lR(1);
        dsr2.fU(n3);
        dsr2.fe(0.0f);
        dsr2.fd(f2);
        dsr2.ff(f2);
        boolean bl2 = true;
        switch (n3) {
            case 354: {
                dsr2.ab(mk.ut);
                break;
            }
            case 386: {
                dsr2.ab(mk.uu);
                bl2 = false;
                break;
            }
            case 1680: {
                dsr2.ab(mk.ug);
                break;
            }
            case 1744: {
                dsr2.ab(mk.uh);
                break;
            }
            case 2096: {
                dsr2.ab(mk.uk);
                break;
            }
            case 2704: {
                dsr2.ab(mk.um);
                break;
            }
            case 3248: {
                dsr2.ab(mk.up);
                break;
            }
            case 3536: {
                dsr2.ab(mk.ur);
                break;
            }
            case 5536: {
                dsr2.ab(mk.uB);
                break;
            }
            default: {
                dkh.c(5, "SFSkillExtensionEffectManager", "createAttributeModifier() Invalid attributetype provided: '" + nc.bg(n3) + "'");
                return;
            }
        }
        if (bl2) {
            this.eCn.jZ(dsr2.getGUID());
        } else {
            this.b(sFSkillExtension$ExtensionType, dsr2.getGUID());
        }
        this.aCY.a(dsr2, this.aCY.bu().getPosition());
    }

    private void a(int n2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType, int n3) {
        assert (n2 > 0);
        assert (sFSkillExtension$ExtensionType != null);
        assert (n3 > 0);
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.aCY.getMessageDelegator().DT());
        dsr2.bm(-2.0);
        dsr2.Cb(1);
        dsr2.kF(2);
        dsr2.Cc(0);
        dsr2.jU(this.aCY.getGUID());
        dsr2.Cd(this.aCY.br());
        dsr2.Ce(n2);
        dsr2.ab(n3);
        dsr2.lR(1);
        dsr2.fU(10640);
        dsr2.fe(0.0f);
        dsr2.fd(1.0f);
        dsr2.ff(1.0f);
        this.a(sFSkillExtension$ExtensionType, dsr2.getGUID());
        this.aCY.a(dsr2, this.aCY.bu().getPosition());
    }

    private void a(jgj jgj2, int n2) {
        assert (jgj2 != null);
        this.a(jgj2.SkillType, jgj2.fmD, n2);
    }

    private void a(jgj jgj2, float f2) {
        assert (jgj2 != null);
        assert (jgj2.SkillType > 0);
        assert (f2 != 0.0f);
        this.a(jgj2, 1680, f2);
        this.a(jgj2, 1744, f2);
        this.a(jgj2, 2096, f2);
        this.a(jgj2, 2704, f2);
        this.a(jgj2, 3248, f2);
        this.a(jgj2, 3536, f2);
        this.a(jgj2, 5536, f2);
    }

    private void f(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        ehm ehm2 = (ehm)this.gXL.get((Object)sFSkillExtension$ExtensionType);
        if (ehm2 == null) {
            dkh.c(5, "SFSkillExtensionEffectManager", "removeDummyModifier() No extensioneffectdata mapped to " + (Object)((Object)sFSkillExtension$ExtensionType));
            return;
        }
        if (ehm2.fmE == null) {
            dkh.c(5, "SFSkillExtensionEffectManager", "removeDummyModifier() DummyModifierGUID is null in extensioneffectdata mapped to " + (Object)((Object)sFSkillExtension$ExtensionType));
            return;
        }
        SFGUID sFGUID = ehm2.fmE;
        ehm2.fmE = null;
        this.aCY.baZ().gu(sFGUID);
        if (ehm2.aCT()) {
            this.gXL.remove((Object)sFSkillExtension$ExtensionType);
        }
    }

    private void g(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        ehm ehm2 = (ehm)this.gXL.get((Object)sFSkillExtension$ExtensionType);
        if (ehm2 == null) {
            dkh.c(5, "SFSkillExtensionEffectManager", "removeModifiers() No extensioneffectdata mapped to " + (Object)((Object)sFSkillExtension$ExtensionType));
            return;
        }
        if (ehm2.fmF == null) {
            dkh.c(5, "SFSkillExtensionEffectManager", "removeModifiers() ModifierGUIDs list is null in extensioneffectdata mapped to " + (Object)((Object)sFSkillExtension$ExtensionType));
            return;
        }
        int n2 = ehm2.fmF.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            SFGUID sFGUID = (SFGUID)ehm2.fmF.get(i2);
            this.aCY.baZ().gu(sFGUID);
        }
        ehm2.fmF = null;
        if (ehm2.aCT()) {
            this.gXL.remove((Object)sFSkillExtension$ExtensionType);
        }
    }

    private void aXL() {
        if (this.eCn.iXq.isEmpty()) {
            dkh.c(5, "SFSkillExtensionEffectManager", "removeSkillExtensionEffectModifiers() SkillExtensionEffectGUIDs list is empty.");
            return;
        }
        int n2 = this.eCn.iXq.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            SFGUID sFGUID = (SFGUID)this.eCn.iXq.get(i2);
            this.aCY.baZ().gu(sFGUID);
        }
        this.eCn.iXq.clear();
    }

    private boolean b(int n2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        assert (n2 > 0);
        assert (sFSkillExtension$ExtensionType != null);
        for (ehm ehm2 : this.gXL.values()) {
            if (ehm2.fmD == sFSkillExtension$ExtensionType || ehm2.fmI != n2) continue;
            return true;
        }
        return false;
    }

    private void c(int n2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        assert (n2 > 0);
        assert (sFSkillExtension$ExtensionType != null);
        ehm ehm2 = (ehm)this.gXL.get((Object)sFSkillExtension$ExtensionType);
        if (ehm2 == null) {
            ehm2 = new ehm(sFSkillExtension$ExtensionType);
            this.gXL.put(sFSkillExtension$ExtensionType, ehm2);
        }
        ehm2.fmI = n2;
        if (this.b(n2, sFSkillExtension$ExtensionType)) {
            return;
        }
        this.aCY.aty().a(n2, 3.14496E7, SFSkillConstants$BlockingGroupTypes.BLOCK_SPELLS_FOR_SKILLEXTENSIONS, false);
    }

    private void d(int n2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        assert (n2 > 0);
        assert (sFSkillExtension$ExtensionType != null);
        ehm ehm2 = (ehm)this.gXL.get((Object)sFSkillExtension$ExtensionType);
        if (ehm2 == null) {
            dkh.c(5, "SFSkillExtensionEffectManager", "unregisterGroupBlocking() No extensioneffectdata mapped to " + (Object)((Object)sFSkillExtension$ExtensionType));
            return;
        }
        assert (ehm2.fmI == n2);
        ehm2.fmI = 0;
        if (ehm2.aCT()) {
            this.gXL.remove((Object)sFSkillExtension$ExtensionType);
        }
        if (this.b(n2, sFSkillExtension$ExtensionType)) {
            return;
        }
        this.aCY.aty().a(n2, SFSkillConstants$BlockingGroupTypes.BLOCK_SPELLS_FOR_SKILLEXTENSIONS);
    }
}

