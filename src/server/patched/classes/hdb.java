// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class hdb
extends kcf {
    private SFGUID hUd = null;
    private bce hUe = null;
    private cri hUf = null;
    private hpi hUg = null;
    private float hUh = 0.0f;
    private iyn fIY = new iyn();
    private Map hUi = kvs.cgz();
    private tx hUj = null;

    public hdb(drx drx2) {
        super(drx2);
    }

    public SFGUID boz() {
        return this.hUd;
    }

    public void iJ(SFGUID sFGUID) {
        this.hUd = sFGUID;
    }

    public int uD() {
        return this.hUd.getNodeID();
    }

    @Override
    public boolean isServerObject() {
        return true;
    }

    public final boolean a(SFGUID sFGUID, fgx fgx2) {
        assert (sFGUID != null);
        assert (fgx2 != null);
        if (this.kiY.KL()) {
            return false;
        }
        jua jua2 = (jua)this.kiY.eR().rK();
        return jua2.a(sFGUID, fgx2);
    }

    public final boolean c(fgx fgx2) {
        assert (fgx2 != null);
        if (this.kiY.atA().Mb == null) {
            dkh.c((int)5, (String)"SFSkillManagerServer", (String)"consumeWeaponItemDurability() No itemGUID is set in weaponinfo.");
            return false;
        }
        return this.a(this.kiY.atA().Mb, fgx2);
    }

    public final boolean a(fgx fgx2, int n) {
        assert (fgx2 != null);
        assert (n > 0);
        kpw kpw2 = this.kiY.oI(n);
        if (kpw2 == null) {
            dkh.c((int)5, (String)"SFSkillManagerServer", (String)("consumeWeaponItemDurability() No weaponinfocache mapped to sessionID " + n + " for skill '" + fgx2.getName() + "'"));
            return true;
        }
        return this.a(kpw2.Mb, fgx2);
    }

    public jei C(int n, boolean bl) {
        if (bl) {
            assert (this.boD() != null);
            jei jei2 = this.boD().zY(n);
            return jei2;
        }
        return this.zY(n);
    }

    @Override
    public final void a(hhh hhh2) {
        if (hhh2.ConfigType <= 0) {
            dkh.c((int)5, (String)"SFSkillManagerServer", (String)"handleSkillConfigMessage() ConfigType is invalid.");
            return;
        }
        switch (hhh2.ConfigType) {
            case 1: {
                SFSkillExtension.ExtensionType extensionType = SFSkillExtension.ExtensionType.getExtensionType((int)hhh2.hnG);
                if (extensionType == null) {
                    dkh.c((int)5, (String)"SFSkillManagerServer", (String)"handleSkillConfigMessage(ADD_SKILL_EXTENSION) ExtensionTypeOrdinal is invalid.");
                    return;
                }
                efc efc2 = lji.f((int)hhh2.SkillType, (SFSkillExtension.ExtensionType)extensionType);
                if (efc2 == null) {
                    dkh.c((int)5, (String)"SFSkillManagerServer", (String)("handleSkillConfigMessage(ADD_SKILL_EXTENSION) No extension found for skill '" + Xl.getName(hhh2.SkillType) + "'"));
                    dkh.c((int)5, (String)"SFSkillManagerServer", (String)("handleSkillConfigMessage(ADD_SKILL_EXTENSION) No extension found with extensiontype " + extensionType));
                    return;
                }
                if (this.e(efc2.SkillType, extensionType)) {
                    dkh.c((int)5, (String)"SFSkillManagerServer", (String)("handleSkillConfigMessage(ADD_SKILL_EXTENSION) Creature already has extension for skill '" + efc2.getSkillName() + "'"));
                    dkh.c((int)5, (String)"SFSkillManagerServer", (String)("handleSkillConfigMessage(ADD_SKILL_EXTENSION) ExtensionType=" + extensionType));
                    return;
                }
                this.c(new efc(efc2.SkillType, extensionType));
                break;
            }
            case 3: {
                lji.cmE();
                break;
            }
            case 5: {
                SFSkillExtension.ExtensionType extensionType = SFSkillExtension.ExtensionType.getExtensionType((int)hhh2.hnG);
                if (extensionType == null) {
                    dkh.c((int)5, (String)"SFSkillManagerServer", (String)"handleSkillConfigMessage(REMOVE_SKILL_EXTENSION) ExtensionTypeOrdinal is invalid.");
                    return;
                }
                efc efc3 = lji.f((int)hhh2.SkillType, (SFSkillExtension.ExtensionType)extensionType);
                if (efc3 == null) {
                    dkh.c((int)5, (String)"SFSkillManagerServer", (String)("handleSkillConfigMessage(REMOVE_SKILL_EXTENSION) No extension found for skill '" + Xl.getName(hhh2.SkillType) + "'"));
                    dkh.c((int)5, (String)"SFSkillManagerServer", (String)("handleSkillConfigMessage(REMOVE_SKILL_EXTENSION) No extension found with extensiontype " + extensionType));
                    return;
                }
                if (!this.e(efc3.SkillType, extensionType)) {
                    dkh.c((int)5, (String)"SFSkillManagerServer", (String)("handleSkillConfigMessage(REMOVE_SKILL_EXTENSION) Creature doesn't have extension for skill '" + efc3.getSkillName() + "'"));
                    dkh.c((int)5, (String)"SFSkillManagerServer", (String)("handleSkillConfigMessage(REMOVE_SKILL_EXTENSION) ExtensionType=" + extensionType));
                    return;
                }
                this.b(efc3.SkillType, new SFSkillExtension.ExtensionType[]{extensionType});
                break;
            }
            case 6: {
                if (hhh2.SkillType < 0) {
                    dkh.c((int)5, (String)"SFSkillManagerServer", (String)"handleSkillConfigMessage(SET_ALWAYS_FAIL) SkillType is invalid.");
                    return;
                }
                ikj ikj2 = lji.KX((int)hhh2.SkillType);
                if (ikj2 == null) {
                    ikj2 = new ikj();
                    ikj2.SkillType = hhh2.SkillType;
                    ikj2.iUD = true;
                    lji.a((ikj)ikj2);
                    break;
                }
                ikj2.iUD = true;
                break;
            }
            case 7: {
                if (hhh2.SkillType < 0) {
                    dkh.c((int)5, (String)"SFSkillManagerServer", (String)"handleSkillConfigMessage(SET_ALWAYS_SUCCEED) SkillType is invalid.");
                    return;
                }
                ikj ikj3 = lji.KX((int)hhh2.SkillType);
                if (ikj3 == null) {
                    ikj3 = new ikj();
                    ikj3.SkillType = hhh2.SkillType;
                    ikj3.iUD = false;
                    lji.a((ikj)ikj3);
                    break;
                }
                ikj3.iUD = false;
                break;
            }
            case 8: {
                if (hhh2.SkillType < 0) {
                    dkh.c((int)5, (String)"SFSkillManagerServer", (String)"handleSkillConfigMessage(SET_LEVEL) SkillType is invalid.");
                    return;
                }
                if (hhh2.SkillLevel < 1.0f || hhh2.SkillLevel > 100.0f) {
                    dkh.c((int)5, (String)"SFSkillManagerServer", (String)"handleSkillConfigMessage(SET_LEVEL) SkillLevel is invalid.");
                    return;
                }
                for (kor kor2 : this.bWP().values()) {
                    if (!Xl.isDescendant(kor2.gQ(), hhh2.SkillType) || kor2.getAdvancementRate() <= 0.0f) continue;
                    if (kor2 instanceof aml) {
                        ((aml)kor2).br(hhh2.SkillLevel);
                        continue;
                    }
                    ((fgx)kor2).br(hhh2.SkillLevel);
                }
                break;
            }
            case 9: {
                if (hhh2.SkillLevel < 1.0f || hhh2.SkillLevel > 100.0f) {
                    dkh.c((int)5, (String)"SFSkillManagerServer", (String)"handleSkillConfigMessage(SET_LEVEL_FOR_ALL) SkillLevel is invalid.");
                    return;
                }
                for (kor kor3 : this.bWP().values()) {
                    if (kor3.getAdvancementRate() <= 0.0f) continue;
                    if (kor3 instanceof aml) {
                        ((aml)kor3).br(hhh2.SkillLevel);
                        continue;
                    }
                    ((fgx)kor3).br(hhh2.SkillLevel);
                }
                break;
            }
            default: {
                super.a(hhh2);
            }
        }
    }

    public final void a(kas kas2) {
        if (kas2.SkillType <= 0) {
            return;
        }
        if (kas2.hQ <= 0) {
            return;
        }
        fgx fgx2 = (fgx)this.jm(kas2.SkillType);
        if (fgx2 == null) {
            return;
        }
        if (!fgx2.coc()) {
            return;
        }
        if (fgx2.BO() != kas2.hQ) {
            return;
        }
        fgx2.iG(kas2.jYc);
    }

    @Override
    protected final SFGUID boA() {
        return bvd.i((SFGUID)bvd.cXO, (int)this.uD());
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.hUe != null) {
            this.kiY.getMessageDelegator().bv(this.hUe.getGUID());
        }
        if (this.hUf != null) {
            this.kiY.getMessageDelegator().bv(this.hUf.getGUID());
        }
        if (this.hUg != null) {
            this.kiY.getMessageDelegator().bv(this.hUg.getGUID());
        }
    }

    public bce boB() {
        if (this.hUe == null) {
            this.hUe = new bce(this);
            this.hUe.setGUID(this.kiY.getMessageDelegator().DT());
            this.kiY.getMessageDelegator().a((kof)this.hUe);
        }
        return this.hUe;
    }

    public cri boC() {
        if (this.hUf == null) {
            this.hUf = new cri(this);
            this.hUf.setGUID(this.kiY.getMessageDelegator().DT());
            this.kiY.getMessageDelegator().a((kof)this.hUf);
        }
        return this.hUf;
    }

    public hpi boD() {
        if (this.hUg == null) {
            this.hUg = new hpi(this);
            this.hUg.setGUID(this.kiY.getMessageDelegator().DT());
            this.kiY.getMessageDelegator().a((kof)this.hUg);
        }
        return this.hUg;
    }

    public final float yS(int n) {
        if (hsj.bvK().isDescendant(n, arc.aSD)) {
            return this.a(n, 1.1f, false, SFSkillConstants.XPGainParamTypes.NO_XP_GAIN);
        }
        return this.a(n, 1.0f, false, SFSkillConstants.XPGainParamTypes.NO_XP_GAIN);
    }

    public final float s(int n, float f) {
        return this.a(n, f, false, SFSkillConstants.XPGainParamTypes.NO_XP_GAIN);
    }

    public final float a(int n, float f, boolean bl, SFSkillConstants.XPGainParamTypes xPGainParamTypes) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFSkillManagerServer", (String)"calculateXPGain(4) SkillType is invalid.");
            return 0.0f;
        }
        kor kor2 = this.jm(n);
        if (kor2 == null) {
            return 0.0f;
        }
        return this.a(kor2, f, bl, xPGainParamTypes);
    }

    public final float bl(kor kor2) {
        if (hsj.bvK().isDescendant(kor2.gQ(), arc.aSD)) {
            return this.a(kor2.gQ(), 1.1f, false, SFSkillConstants.XPGainParamTypes.NO_XP_GAIN);
        }
        return this.a(kor2, 1.0f, false, SFSkillConstants.XPGainParamTypes.NO_XP_GAIN);
    }

    public final float a(kor kor2, float f) {
        return this.a(kor2, f, false, SFSkillConstants.XPGainParamTypes.NO_XP_GAIN);
    }

    public final float a(kor kor2, float f, boolean bl, SFSkillConstants.XPGainParamTypes xPGainParamTypes) {
        assert (kor2 != null);
        assert (kor2.getAdvancementRate() >= 0.0f);
        if (kor2.getAdvancementRate() == 0.0f) {
            return 0.0f;
        }
        if (!(kor2 instanceof aml) && !(kor2 instanceof fgx)) {
            dkh.c((int)5, (String)"SFSkillManagerServer", (String)("calculateXPGain() Skill '" + kor2.getName() + "' is not a passiveskill or a serverskill."));
            assert (false);
            return 0.0f;
        }
        this.boE();
        float f2 = this.fIY.o(kor2.NM(), kor2.getAdvancementRate(), this.hUh);
        if (f2 <= 0.0f) {
            dkh.c((int)5, (String)"SFSkillManagerServer", (String)("calculateXPGain() XP gained for skill '" + kor2.getName() + "' is invalid: " + f2));
            return 0.0f;
        }
        if (f > 0.0f) {
            f2 *= f;
            f = 0.0f;
            if (bl) {
                switch (btq.cQp[xPGainParamTypes.ordinal()]) {
                    case 1: {
                        f = 2.64f;
                        break;
                    }
                    case 2: {
                        f = 1.54f;
                        break;
                    }
                    case 3: {
                        f = 4.0656f;
                        break;
                    }
                    default: {
                        dkh.c((int)5, (String)"SFSkillManagerServer", (String)("calculateXPGain() Invalid paramtype provided: " + xPGainParamTypes));
                        assert (false);
                        f = 0.0f;
                    }
                }
            }
        }
        return this.a(kor2, f2, f);
    }

    public final boolean s(float f, float f2) {
        if (this.hb(f) != this.hb(f2)) {
            return true;
        }
        return this.hc(f) < this.hc(f2);
    }

    private void a(hxf hxf2, float f, float f2) {
        if (DfExperience.stopAttributeGain(this)) {
            return;
        }
        assert (hxf2 != null);
        assert (f2 >= 0.0f);
        bka bka2 = (bka)this.kiY.aup().jt(hxf2.DY());
        if (bka2 == null) {
            return;
        }
        efr efr2 = this.kiY.aup().jt(hxf2.byT());
        if (efr2 == null) {
            return;
        }
        float f3 = this.fIY.e(bka2.aBS(), efr2.OX(), f, hxf2.bFS());
        if (f3 < 0.0f) {
            return;
        }
        if (f2 > 0.0f) {
            f3 *= f2;
        }
        bka2.fw(f3);
    }

    private void a(cvz cvz2, float f, float f2, boolean bl) {
        if (DfExperience.stopInheritedSkillGain(this, cvz2)) {
            return;
        }
        assert (cvz2 != null);
        assert (f2 >= 0.0f);
        kor kor2 = this.jm(cvz2.gQ());
        if (kor2 == null) {
            return;
        }
        if (!(kor2 instanceof aml) && !(kor2 instanceof fgx)) {
            dkh.c((int)5, (String)"SFSkillManagerServer", (String)("calculateXPHeirSkillXPGain() Skill '" + kor2.getName() + "' is not a passiveskill or a serverskill."));
            assert (false);
            return;
        }
        float f3 = this.fIY.e(kor2.NM(), kor2.getAdvancementRate(), f, cvz2.bFS());
        if (f3 < 0.0f) {
            dkh.c((int)5, (String)"SFSkillManagerServer", (String)("calculateXPHeirSkillXPGain() XP gained for skill '" + kor2.getName() + "' is invalid."));
            assert (false);
            return;
        }
        if (f2 > 0.0f) {
            f3 *= f2;
        }
        if (kor2 instanceof aml) {
            ((aml)kor2).bs(f3);
        } else {
            ((fgx)kor2).bs(f3);
        }
        if (bl) {
            return;
        }
        ild[] ildArray = kor2.cdu();
        if (ildArray == null || ildArray.length == 0) {
            return;
        }
        int n = ildArray.length;
        for (int i = 0; i < n; ++i) {
            if (ildArray[i] instanceof hxf) {
                this.a((hxf)ildArray[i], f, f2);
                continue;
            }
            if (ildArray[i] instanceof cvz) {
                this.a((cvz)ildArray[i], f, f2, true);
                continue;
            }
            dkh.c((int)5, (String)"SFSkillManagerServer", (String)("calculateXPHeirSkillXPGain() XPHeir " + i + " for skill '" + kor2.getName() + "' has unknown type: " + ildArray[i]));
            assert (false);
            return;
        }
    }

    private void boE() {
        float f = 0.0f;
        for (kor kor2 : this.bWP().values()) {
            if (kor2.NM() < 0.0f) {
                dkh.c((int)5, (String)"SFSkillManagerServer", (String)("computeCompetenceLevel() Skill '" + kor2.getName() + "' has invalid level."));
                assert (false);
                continue;
            }
            if (kor2.bpO() < 0.0f) {
                dkh.c((int)5, (String)"SFSkillManagerServer", (String)("computeCompetenceLevel() Skill '" + kor2.getName() + "' has invalid importance."));
                continue;
            }
            if (kor2.bpO() == 0.0f) continue;
            f += kor2.bpO();
        }
        this.hUh = f;
    }

    private float ha(float f) {
        return f - this.hb(f);
    }

    private float hb(float f) {
        return (float)Math.floor(f);
    }

    private float hc(float f) {
        float f2 = this.ha(f) * 10.0f;
        return this.hb(f2);
    }

    private final float a(kor kor2, float f, float f2) {
        ild[] ildArray;
        if (DfExperience.stopSkillGain(kor2)) {
            return 0.0f;
        }
        assert (kor2 != null);
        assert (kor2.getAdvancementRate() > 0.0f);
        assert (f > 0.0f);
        assert (f2 >= 0.0f);
        if (this.kiY.aup().pr(1344)) {
            return 0.0f;
        }
        if (kor2.cdD()) {
            if (DfNoSpellSurge.canSurge(kor2.gQ())) {
                if (kor2 instanceof aml) {
                    ((aml)kor2).zM();
                } else {
                    ((fgx)kor2).zM();
                }
                return 0.0f;
            }
        } else if (kor2 instanceof aml) {
            ((aml)kor2).bs(f);
        } else {
            ((fgx)kor2).bs(f);
        }
        if ((ildArray = kor2.cdu()) == null || ildArray.length == 0) {
            return f;
        }
        int n = ildArray.length;
        for (int i = 0; i < n; ++i) {
            if (ildArray[i] instanceof hxf) {
                this.a((hxf)ildArray[i], this.hUh, f2);
                continue;
            }
            if (ildArray[i] instanceof cvz) {
                this.a((cvz)ildArray[i], this.hUh, f2, false);
                continue;
            }
            dkh.c((int)5, (String)"SFSkillManagerServer", (String)("giveXPToSkill() Xp heir " + i + " for skill '" + kor2.getName() + "' has unknown type: " + ildArray[i]));
            assert (false);
        }
        return f;
    }

    public final void a(euq euq2) {
        if (euq2 == null) {
            return;
        }
        if (this.hUi.containsKey(euq2.getGUID())) {
            return;
        }
        this.hUi.put(euq2.getGUID(), euq2);
        this.kiY.b(14, euq2.bDC(), euq2.bDD());
    }

    public final float yT(int n) {
        if (n <= 0) {
            return 0.0f;
        }
        if (this.hUi.isEmpty()) {
            return 0.0f;
        }
        float f = 0.0f;
        for (euq euq2 : this.hUi.values()) {
            dsv dsv2;
            if (euq2.gQ() != n || !(euq2 instanceof dsv) || !((dsv2 = (dsv)euq2).aue() > f)) continue;
            f = dsv2.aue();
        }
        return f;
    }

    public final void iK(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        euq euq2 = (euq)this.hUi.remove(sFGUID);
        if (euq2 == null) {
            return;
        }
        this.kiY.b(15, euq2.bDC(), euq2.bDD());
    }

    public final void d(fgx fgx2) {
        if (this.hUj != null) {
            this.hUj.c((loa)fgx2);
        }
    }

    public final void a(tx tx2) {
        this.hUj = tx2;
    }

    @Override
    protected void a(hoz hoz2) {
        assert (hoz2 != null);
        exv exv2 = this.kiY.getMessageDelegator();
        avi avi2 = (avi)exv2.a(12038, this.kiY.getGUID(), bvd.cVY);
        avi2.RV = 4;
        avi2.aGI = 1;
        avi2.bkF = hoz2;
        exv2.w((SFMessageBase)avi2);
    }

    @Override
    protected void b(hoz hoz2) {
        assert (hoz2 != null);
        exv exv2 = this.kiY.getMessageDelegator();
        avi avi2 = (avi)exv2.a(12038, this.kiY.getGUID(), bvd.cVY);
        avi2.RV = 4;
        avi2.aGI = 2;
        avi2.bkF = hoz2;
        exv2.w((SFMessageBase)avi2);
    }
}

