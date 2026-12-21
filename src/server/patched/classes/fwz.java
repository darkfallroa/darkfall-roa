// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.util.SFGUID;

public class fwz {
    private final beo aCY;
    private final imm eCn;
    private Map gXL = new EnumMap(SFSkillExtension.ExtensionType.class);
    private static final dux Xl = hsj.bvK();

    public fwz(beo beo2) {
        this.aCY = beo2;
        this.eCn = this.aCY.atA();
    }

    public void a(jgj[] jgjArray) {
        assert (jgjArray != null);
        block18: for (jgj jgj2 : jgjArray) {
            SFSkillExtension.ExtensionType extensionType = jgj2.fmD;
            switch (ajp.NT[extensionType.ordinal()]) {
                case 1: {
                    this.a(jgj2, mk.uD);
                    continue block18;
                }
                case 2: {
                    this.a(jgj2, mk.uM);
                    continue block18;
                }
                case 3: {
                    this.a(jgj2, mk.uG);
                    continue block18;
                }
                case 4: {
                    this.a(jgj2, mk.uE);
                    continue block18;
                }
                case 5: {
                    this.a(jgj2, mk.uF);
                    continue block18;
                }
                case 6: {
                    this.a(jgj2, mk.uJ);
                    continue block18;
                }
                case 7: {
                    this.a(jgj2, mk.uL);
                    continue block18;
                }
                case 8: {
                    this.a(jgj2, mk.uI);
                    continue block18;
                }
                case 9: {
                    this.a(jgj2, 354, 10.0f);
                    this.a(jgj2, 7.0f);
                    continue block18;
                }
                case 10: {
                    this.a(jgj2, mk.uK);
                    continue block18;
                }
                case 11: {
                    this.a(jgj2, 354, 10.0f);
                    this.a(jgj2, 3.0f);
                    continue block18;
                }
                case 12: {
                    this.a(jgj2, mk.uN);
                    continue block18;
                }
                case 13: {
                    this.a(jgj2, mk.uO);
                    continue block18;
                }
                case 14: {
                    this.a(jgj2, mk.uP);
                    continue block18;
                }
                case 15: {
                    this.a(jgj2, mk.uQ);
                    continue block18;
                }
                case 16: {
                    this.a(jgj2, mk.uR);
                    continue block18;
                }
                default: {
                    dkh.c((int)5, (String)"SFSkillExtensionEffectManager", (String)("handleSkillExtensionActivated() Invalid extensiontype provided: " + extensionType));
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
        int n = efc2.fil.length;
        block18: for (int i = 0; i < n; ++i) {
            SFSkillExtension.ExtensionType extensionType = efc2.fil[i];
            switch (ajp.NT[extensionType.ordinal()]) {
                case 1: {
                    float f = this.aCY.aup().pv(386) * -0.05f;
                    this.a(efc2, i, 386, f);
                    continue block18;
                }
                case 2: {
                    float f = this.aCY.aup().pv(386) * -0.1f;
                    this.a(efc2, i, 386, f);
                    continue block18;
                }
                case 3: {
                    continue block18;
                }
                case 4: {
                    float f = this.aCY.aup().pv(386) * -0.05f;
                    this.a(efc2, i, 386, f);
                    this.c(efc2.SkillType, extensionType);
                    continue block18;
                }
                case 5: {
                    float f = this.aCY.aup().pv(386) * -0.05f;
                    this.a(efc2, i, 386, f);
                    continue block18;
                }
                case 6: {
                    continue block18;
                }
                case 7: {
                    continue block18;
                }
                case 8: {
                    float f = this.aCY.aup().pv(386) * -0.1f;
                    this.a(efc2, i, 386, f);
                    continue block18;
                }
                case 9: {
                    float f = this.aCY.aup().pv(386) * -0.05f;
                    this.a(efc2, i, 386, f);
                    this.c(efc2.SkillType, extensionType);
                    continue block18;
                }
                case 10: {
                    continue block18;
                }
                case 11: {
                    float f = this.aCY.aup().pv(386) * -0.05f;
                    this.a(efc2, i, 386, f);
                    this.c(efc2.SkillType, extensionType);
                    continue block18;
                }
                case 12: {
                    float f = this.aCY.aup().pv(386) * -0.05f;
                    this.a(efc2, i, 386, f);
                    this.c(efc2.SkillType, extensionType);
                    continue block18;
                }
                case 13: {
                    continue block18;
                }
                case 14: {
                    continue block18;
                }
                case 15: {
                    float f = this.aCY.aup().pv(386) * 0.0f;
                    this.a(efc2, i, 386, f);
                    continue block18;
                }
                case 16: {
                    float f = this.aCY.aup().pv(386) * -0.1f;
                    this.a(efc2, i, 386, f);
                    continue block18;
                }
                default: {
                    dkh.c((int)5, (String)"SFSkillExtensionEffectManager", (String)("handleSkillExtensionAdded() Invalid extensiontype provided: " + extensionType));
                }
            }
        }
    }

    public void b(jgj[] jgjArray) {
        assert (jgjArray != null);
        block18: for (jgj jgj2 : jgjArray) {
            SFSkillExtension.ExtensionType extensionType = jgj2.fmD;
            switch (ajp.NT[extensionType.ordinal()]) {
                case 1: {
                    this.f(extensionType);
                    continue block18;
                }
                case 2: {
                    this.f(extensionType);
                    continue block18;
                }
                case 3: {
                    this.f(extensionType);
                    continue block18;
                }
                case 4: {
                    this.f(extensionType);
                    continue block18;
                }
                case 5: {
                    this.f(extensionType);
                    continue block18;
                }
                case 6: {
                    this.f(extensionType);
                    continue block18;
                }
                case 7: {
                    this.f(extensionType);
                    continue block18;
                }
                case 8: {
                    this.f(extensionType);
                    continue block18;
                }
                case 9: {
                    assert (this.eCn.iXq.size() == 8);
                    this.aXL();
                    continue block18;
                }
                case 10: {
                    this.f(extensionType);
                    continue block18;
                }
                case 11: {
                    assert (this.eCn.iXq.size() == 8);
                    this.aXL();
                    continue block18;
                }
                case 12: {
                    this.f(extensionType);
                    continue block18;
                }
                case 13: {
                    this.f(extensionType);
                    continue block18;
                }
                case 14: {
                    this.f(extensionType);
                    continue block18;
                }
                case 15: {
                    this.f(extensionType);
                    continue block18;
                }
                case 16: {
                    this.f(extensionType);
                    continue block18;
                }
                default: {
                    dkh.c((int)5, (String)"SFSkillExtensionEffectManager", (String)("handleSkillExtensionDeactivated() Invalid extensiontype provided: " + extensionType));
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
        block18: for (SFSkillExtension.ExtensionType extensionType : efc2.fil) {
            switch (ajp.NT[extensionType.ordinal()]) {
                case 1: {
                    this.g(extensionType);
                    continue block18;
                }
                case 2: {
                    this.g(extensionType);
                    continue block18;
                }
                case 3: {
                    continue block18;
                }
                case 4: {
                    this.g(extensionType);
                    this.d(efc2.SkillType, extensionType);
                    continue block18;
                }
                case 5: {
                    this.g(extensionType);
                    continue block18;
                }
                case 6: {
                    continue block18;
                }
                case 7: {
                    continue block18;
                }
                case 8: {
                    this.g(extensionType);
                    continue block18;
                }
                case 9: {
                    this.g(extensionType);
                    this.d(efc2.SkillType, extensionType);
                    continue block18;
                }
                case 10: {
                    continue block18;
                }
                case 11: {
                    this.g(extensionType);
                    this.d(efc2.SkillType, extensionType);
                    continue block18;
                }
                case 12: {
                    this.g(extensionType);
                    this.d(efc2.SkillType, extensionType);
                    continue block18;
                }
                case 13: {
                    continue block18;
                }
                case 14: {
                    continue block18;
                }
                case 15: {
                    this.g(extensionType);
                    continue block18;
                }
                case 16: {
                    this.g(extensionType);
                    continue block18;
                }
                default: {
                    dkh.c((int)5, (String)"SFSkillExtensionEffectManager", (String)("handleSkillExtensionRemoved() Invalid extensiontype provided: " + extensionType));
                }
            }
        }
    }

    private void a(SFSkillExtension.ExtensionType extensionType, SFGUID sFGUID) {
        ehm ehm2 = (ehm)this.gXL.get(extensionType);
        if (ehm2 == null) {
            ehm2 = new ehm(extensionType);
            this.gXL.put(extensionType, ehm2);
        }
        ehm2.fmE = sFGUID;
    }

    private void b(SFSkillExtension.ExtensionType extensionType, SFGUID sFGUID) {
        ehm ehm2 = (ehm)this.gXL.get(extensionType);
        if (ehm2 == null) {
            ehm2 = new ehm(extensionType);
            this.gXL.put(extensionType, ehm2);
        }
        if (ehm2.fmF == null) {
            ehm2.fmF = kvs.Il((int)5);
        }
        ehm2.fmF.add(sFGUID);
    }

    private void a(efc efc2, int n, int n2, float f) {
        assert (efc2 != null);
        assert (efc2.fil.length > n);
        this.a(efc2.SkillType, efc2.fil[n], n2, f);
    }

    private void a(jgj jgj2, int n, float f) {
        this.a(jgj2.SkillType, jgj2.fmD, n, f);
    }

    private void a(int n, SFSkillExtension.ExtensionType extensionType, int n2, float f) {
        assert (n > 0);
        assert (extensionType != null);
        assert (n2 > 0);
        assert (f != 0.0f);
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.aCY.getMessageDelegator().DT());
        dsr2.bm(-2.0);
        dsr2.Cb(1);
        dsr2.kF(2);
        dsr2.Cc(0);
        dsr2.jU(this.aCY.getGUID());
        dsr2.Cd(this.aCY.br());
        dsr2.Ce(n);
        dsr2.lR(1);
        dsr2.fU(n2);
        dsr2.fe(0.0f);
        dsr2.fd(f);
        dsr2.ff(f);
        boolean bl = true;
        switch (n2) {
            case 354: {
                dsr2.ab(mk.ut);
                break;
            }
            case 386: {
                dsr2.ab(mk.uu);
                bl = false;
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
                dkh.c((int)5, (String)"SFSkillExtensionEffectManager", (String)("createAttributeModifier() Invalid attributetype provided: '" + nc.bg(n2) + "'"));
                return;
            }
        }
        if (bl) {
            this.eCn.jZ(dsr2.getGUID());
        } else {
            this.b(extensionType, dsr2.getGUID());
        }
        this.aCY.a(dsr2, this.aCY.bu().getPosition());
    }

    private void a(int n, SFSkillExtension.ExtensionType extensionType, int n2) {
        assert (n > 0);
        assert (extensionType != null);
        assert (n2 > 0);
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.aCY.getMessageDelegator().DT());
        dsr2.bm(-2.0);
        dsr2.Cb(1);
        dsr2.kF(2);
        dsr2.Cc(0);
        dsr2.jU(this.aCY.getGUID());
        dsr2.Cd(this.aCY.br());
        dsr2.Ce(n);
        dsr2.ab(n2);
        dsr2.lR(1);
        dsr2.fU(10640);
        dsr2.fe(0.0f);
        dsr2.fd(1.0f);
        dsr2.ff(1.0f);
        this.a(extensionType, dsr2.getGUID());
        this.aCY.a(dsr2, this.aCY.bu().getPosition());
    }

    private void a(jgj jgj2, int n) {
        assert (jgj2 != null);
        this.a(jgj2.SkillType, jgj2.fmD, n);
    }

    private void a(jgj jgj2, float f) {
        assert (jgj2 != null);
        assert (jgj2.SkillType > 0);
        assert (f != 0.0f);
        this.a(jgj2, 1680, f);
        this.a(jgj2, 1744, f);
        this.a(jgj2, 2096, f);
        this.a(jgj2, 2704, f);
        this.a(jgj2, 3248, f);
        this.a(jgj2, 3536, f);
        this.a(jgj2, 5536, f);
    }

    private void f(SFSkillExtension.ExtensionType extensionType) {
        ehm ehm2 = (ehm)this.gXL.get(extensionType);
        if (ehm2 == null) {
            dkh.c((int)5, (String)"SFSkillExtensionEffectManager", (String)("removeDummyModifier() No extensioneffectdata mapped to " + extensionType));
            return;
        }
        if (ehm2.fmE == null) {
            dkh.c((int)5, (String)"SFSkillExtensionEffectManager", (String)("removeDummyModifier() DummyModifierGUID is null in extensioneffectdata mapped to " + extensionType));
            return;
        }
        SFGUID sFGUID = ehm2.fmE;
        ehm2.fmE = null;
        this.aCY.baZ().gu(sFGUID);
        if (ehm2.aCT()) {
            this.gXL.remove(extensionType);
        }
    }

    private void g(SFSkillExtension.ExtensionType extensionType) {
        ehm ehm2 = (ehm)this.gXL.get(extensionType);
        if (ehm2 == null) {
            dkh.c((int)5, (String)"SFSkillExtensionEffectManager", (String)("removeModifiers() No extensioneffectdata mapped to " + extensionType));
            return;
        }
        if (ehm2.fmF == null) {
            dkh.c((int)5, (String)"SFSkillExtensionEffectManager", (String)("removeModifiers() ModifierGUIDs list is null in extensioneffectdata mapped to " + extensionType));
            return;
        }
        int n = ehm2.fmF.size();
        for (int i = 0; i < n; ++i) {
            SFGUID sFGUID = (SFGUID)ehm2.fmF.get(i);
            this.aCY.baZ().gu(sFGUID);
        }
        ehm2.fmF = null;
        if (ehm2.aCT()) {
            this.gXL.remove(extensionType);
        }
    }

    private void aXL() {
        if (this.eCn.iXq.isEmpty()) {
            dkh.c((int)5, (String)"SFSkillExtensionEffectManager", (String)"removeSkillExtensionEffectModifiers() SkillExtensionEffectGUIDs list is empty.");
            return;
        }
        int n = this.eCn.iXq.size();
        for (int i = 0; i < n; ++i) {
            SFGUID sFGUID = (SFGUID)this.eCn.iXq.get(i);
            this.aCY.baZ().gu(sFGUID);
        }
        this.eCn.iXq.clear();
    }

    private boolean b(int n, SFSkillExtension.ExtensionType extensionType) {
        assert (n > 0);
        assert (extensionType != null);
        for (ehm ehm2 : this.gXL.values()) {
            if (ehm2.fmD == extensionType || ehm2.fmI != n) continue;
            return true;
        }
        return false;
    }

    private void c(int n, SFSkillExtension.ExtensionType extensionType) {
        assert (n > 0);
        assert (extensionType != null);
        ehm ehm2 = (ehm)this.gXL.get(extensionType);
        if (ehm2 == null) {
            ehm2 = new ehm(extensionType);
            this.gXL.put(extensionType, ehm2);
        }
        ehm2.fmI = n;
        if (this.b(n, extensionType)) {
            return;
        }
        this.aCY.aty().a(n, 3.14496E7, SFSkillConstants.BlockingGroupTypes.BLOCK_SPELLS_FOR_SKILLEXTENSIONS, false);
    }

    private void d(int n, SFSkillExtension.ExtensionType extensionType) {
        assert (n > 0);
        assert (extensionType != null);
        ehm ehm2 = (ehm)this.gXL.get(extensionType);
        if (ehm2 == null) {
            dkh.c((int)5, (String)"SFSkillExtensionEffectManager", (String)("unregisterGroupBlocking() No extensioneffectdata mapped to " + extensionType));
            return;
        }
        assert (ehm2.fmI == n);
        ehm2.fmI = 0;
        if (ehm2.aCT()) {
            this.gXL.remove(extensionType);
        }
        if (this.b(n, extensionType)) {
            return;
        }
        this.aCY.aty().a(n, SFSkillConstants.BlockingGroupTypes.BLOCK_SPELLS_FOR_SKILLEXTENSIONS);
    }
}

