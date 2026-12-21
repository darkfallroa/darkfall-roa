// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bib
extends gyl
implements dud {
    private boolean ctB = false;
    private fgx[] ctC = null;
    protected htj ctD = null;
    private int ctE = 0;
    private boolean ctF = false;
    private boolean ctG = false;
    private boolean ctH = false;
    private boolean ctI = false;

    public final boolean Na() {
        return this.ctB;
    }

    public final void cA(boolean bl) {
        this.ctB = bl;
    }

    public final fgx[] Nb() {
        return this.ctC;
    }

    public final void a(fgx[] fgxArray) {
        this.ctC = fgxArray;
    }

    public final htj Nc() {
        return this.ctD;
    }

    public final void b(htj htj2) {
        this.ctD = htj2;
    }

    public final int Nd() {
        return this.ctE;
    }

    public final void cleanUp() {
        super.cleanUp();
        if (this.ctC == null) {
            return;
        }
        int n = this.ctC.length;
        for (int i = 0; i < n; ++i) {
            this.MessageDelegator.bv(this.ctC[i].getGUID());
        }
    }

    public final boolean cU(SFGUID sFGUID) {
        if (this.GUID.equals((Object)sFGUID)) {
            return true;
        }
        if (this.ctC != null) {
            int n = this.ctC.length;
            for (int i = 0; i < n; ++i) {
                if (!this.ctC[i].cU(sFGUID)) continue;
                return true;
            }
        }
        return false;
    }

    public void initialize() {
        super.initialize();
        if (this.ctC == null) {
            dkh.c((int)5, (String)"SFContainerSkill", (String)("initialize() Skill '" + this.getName() + "' has no subskills."));
            assert (false);
            return;
        }
        int n = this.ctC.length;
        for (int i = 0; i < n; ++i) {
            this.ctC[i].setGUID(this.MessageDelegator.DT());
            this.ctC[i].a(this.aty(), false);
            this.MessageDelegator.a((kof)this.ctC[i]);
        }
    }

    public final void hN(int n) {
        assert (this.ctD != null);
        this.ctF = false;
        this.ctH = true;
        this.Nh();
        if (!this.ctD.bxe()) {
            hpi hpi2 = this.atU().boD();
            hpi2.Aa(this.SkillType);
            hpi2.zZ(this.SkillType);
        }
        this.HM.bWI().oJ(n);
        if (Xl.isDescendant(this.SkillType, arc.aRQ)) {
            this.HM.bWI().xI();
        }
        if (this.coc() && this.cor()) {
            if (this.ctI) {
                this.b(SFActiveSkill.SkillStates.POST_ATTACK);
            } else {
                this.jZ();
            }
        }
    }

    public final void a(lrp[] lrpArray) {
        int n;
        assert (this.loO == null);
        assert (this.ctD != null);
        if (lrpArray == null) {
            dkh.c((int)5, (String)"SFContainerSkill", (String)"notifyTargetObjectsFound() TargetObjectInfo array is null.");
            return;
        }
        if (arc.ff(this.SkillType) && (n = this.atU().a((fgx)((Object)this), lrpArray[0].hQ)) != 0) {
            this.hN(lrpArray[0].hQ);
            return;
        }
        this.ctF = false;
        this.ctH = true;
        int n2 = lrpArray.length;
        for (n = 0; n < n2; ++n) {
            if (lrpArray[n].aau == null) {
                dkh.c((int)5, (String)"SFContainerSkill", (String)("notifyTargetObjectsFound() PhysicalObjectGUID " + n + " is null."));
                return;
            }
            if (lrpArray[n].bp == null) {
                dkh.c((int)5, (String)"SFContainerSkill", (String)("notifyTargetObjectsFound() MeshObjectGUID " + n + " is null."));
                return;
            }
            if (lrpArray[n].ResourceType <= 0) {
                dkh.c((int)5, (String)"SFContainerSkill", (String)("notifyTargetObjectsFound() ResourceType " + n + " is invalid."));
                return;
            }
            if (lrpArray[n].brV == null) {
                dkh.c((int)5, (String)"SFContainerSkill", (String)("notifyTargetObjectsFound() ObjectPosition " + n + " is null."));
                return;
            }
            if (lrpArray[n].IV == null) {
                dkh.c((int)5, (String)"SFContainerSkill", (String)("notifyTargetObjectsFound() HitLocationType " + n + " is null."));
                return;
            }
            if (lrpArray[n].hQ <= 0) {
                dkh.c((int)5, (String)"SFContainerSkill", (String)("notifyTargetObjectsFound() SessionID " + n + " is invalid."));
                return;
            }
            if (!this.hO(lrpArray[n].ResourceType)) continue;
            if (this.loO == null) {
                float f;
                assert (!this.ctF);
                this.ctF = true;
                this.loO = this.a(lrpArray[n].hQ, lrpArray[n].aau, lrpArray[n].brV, lrpArray[n].ResourceType);
                if (this.loO == null) {
                    dkh.c((int)5, (String)"SFContainerSkill", (String)"notifyTargetObjectsFound() SubSkillParams could not be created.");
                    assert (false);
                    return;
                }
                if (arc.fh(this.SkillType) && (f = this.L(lrpArray[n].hQ, lrpArray[n].ResourceType)) > 0.0f) {
                    this.loO.Magnitude += f;
                }
                this.loO.IT = null;
                this.loO.IU = lrpArray[n].bp;
                this.loO.TargetPosition = lrpArray[n].brV;
                this.loO.IV = lrpArray[n].IV;
                this.loO.Power = lrpArray[n].SkillLevel >= 1.0f ? DfNoSpellSurge.effectPower(lrpArray[n].SkillLevel, (kor)this) : DfNoSpellSurge.effectPower(this.cdw(), (kor)this);
                if (this.loO.IV == null) {
                    this.loO.IV = SFSkillConstants.HitLocationTypes.HIT_IN_THE_FRONT;
                    dkh.c((int)5, (String)"SFContainerSkill", (String)("notifyTargetObjectsFound() '" + this.getName() + "' was provided null hitlocationtype."));
                    assert (false);
                }
                if (this.HM.bWI() instanceof beo) {
                    beo beo2 = (beo)((Object)this.HM.bWI());
                    beo2.Ku().a(this, this.loO.hQ, this.loO.TargetObjectGUID, this.loO.TargetResourceType);
                }
            } else {
                this.loO.TargetObjectGUID = lrpArray[n].aau;
                this.loO.IT = null;
                this.loO.IU = lrpArray[n].bp;
                this.loO.TargetResourceType = lrpArray[n].ResourceType;
                this.loO.TargetPosition = lrpArray[n].brV;
                this.loO.IV = lrpArray[n].IV;
            }
            if (lrpArray[n].Jb > 0) {
                this.loO.Jb = lrpArray[n].Jb;
            }
            this.b(lrpArray[n]);
            if (this.ctD.bxe()) continue;
            hpi hpi2 = this.atU().boD();
            hpi2.a(this.SkillType, lrpArray[n]);
        }
        if (this.ctF) {
            if (!this.ctD.bxe()) {
                hpi hpi3 = this.atU().boD();
                hpi3.zZ(this.SkillType);
            }
            this.loO = null;
            this.HM.bWI().oJ(lrpArray[0].hQ);
            if (this.ctI) {
                this.b(SFActiveSkill.SkillStates.POST_ATTACK);
            }
        } else {
            assert (lrpArray.length > 0);
            assert (lrpArray[0] != null);
            this.hN(lrpArray[0].hQ);
        }
    }

    protected final boolean a(SFActiveSkill.SkillStates skillStates, SFActiveSkill.SkillStates skillStates2) {
        if (skillStates == SFActiveSkill.SkillStates.PERFORMING && this.cor() && this.Ni() && !this.ctH) {
            this.ctI = true;
            return true;
        }
        return super.a(skillStates, skillStates2);
    }

    protected void a(oe oe2) {
        oe2.IW = this.HM.bWI().getGUID();
        oe2.IX = this.HM.bWI().getObjectType();
        oe2.IY = this.SkillType;
        oe2.IZ = 0.0f;
        oe2.Magnitude = dzg.bj((kor)this);
        oe2.Duration = 0.0f;
    }

    protected void a(kor kor2) {
        super.a(kor2);
        bib bib2 = (bib)kor2;
        bib2.cA(this.ctB);
        if (this.ctC != null) {
            fgx[] fgxArray = new fgx[this.ctC.length];
            int n = this.ctC.length;
            for (int i = 0; i < n; ++i) {
                fgxArray[i] = (fgx)this.ctC[i].cdv();
                fgxArray[i].lJ(true);
            }
            bib2.a(fgxArray);
        }
        if (this.ctD != null) {
            bib2.b(this.ctD.bxd());
        }
    }

    protected final void Ne() {
        assert (!this.iGL);
        this.HM.bWI().av(this.SkillType, this.hQ);
        if (this.Ni()) {
            this.qM();
        } else {
            SFGUID sFGUID = this.HM.bWI().getGUID();
            SFGUID sFGUID2 = this.HM.bWI().bu().Jr();
            SFGUID sFGUID3 = this.HM.bWI().bu().getGUID();
            int n = this.HM.bWI().br();
            SFVector3 sFVector3 = this.HM.Gz(this.SkillType);
            boolean bl = true;
            if (this.ctD != null && this.ctD instanceof bkn) {
                assert (this.loN.IU != null);
                assert (this.loN.TargetObjectGUID != null);
                assert (this.loN.TargetResourceType > 0);
                assert (this.loN.TargetPosition != null);
                sFGUID = this.loN.TargetObjectGUID;
                sFGUID2 = null;
                sFGUID3 = this.loN.IU;
                n = this.loN.TargetResourceType;
                sFVector3 = this.loN.TargetPosition;
                if (!sFGUID.equals((Object)this.HM.bWI().getGUID())) {
                    bl = false;
                }
            }
            this.loO = this.a(this.hQ, sFGUID, sFVector3, n);
            if (this.loO == null) {
                dkh.c((int)5, (String)"SFContainerSkill", (String)"doAction() SubSkillParameters could not be created.");
                return;
            }
            this.loO.IT = sFGUID2;
            this.loO.IU = sFGUID3;
            this.loO.TargetPosition = sFVector3;
            this.loO.IV = SFSkillConstants.HitLocationTypes.NO_HIT;
            this.loO.Power = DfNoSpellSurge.effectPower(this.cdw(), (kor)this);
            if (this.HM.bWI() instanceof beo) {
                beo beo2 = (beo)((Object)this.HM.bWI());
                if (beo2.Kw() != null) {
                    beo2.Kw().c(this.SkillType, this.loO.TargetResourceType, this.loO.TargetPosition);
                }
                if (bl) {
                    beo2.Ku().a(this, beo2.getGUID());
                } else {
                    beo2.Ku().a(this, this.loO.hQ, this.loO.TargetObjectGUID, this.loO.TargetResourceType);
                }
            }
            this.a(SFSkillConstants.SkillPartTypes.SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND, this.loO);
            this.a(SFSkillConstants.SkillPartTypes.SKILLPART_TARGETOBJECT_ANY_FOUND, this.loO);
            this.b(this.loO);
            if (arc.fc(this.SkillType)) {
                this.HM.bWI().oJ(this.hQ);
            }
        }
    }

    protected void a(SFDurationSkillServer.PerformingStates performingStates) {
        assert (!this.iGL);
        if (performingStates == SFDurationSkillServer.PerformingStates.FIRST_TIME) {
            this.HM.bWI().av(this.SkillType, this.hQ);
            if (this.Ni()) {
                this.qM();
            } else {
                SFGUID sFGUID = this.HM.bWI().getGUID();
                SFGUID sFGUID2 = this.HM.bWI().bu().Jr();
                SFGUID sFGUID3 = this.HM.bWI().bu().getGUID();
                int n = this.HM.bWI().br();
                SFVector3 sFVector3 = this.HM.Gz(this.SkillType);
                boolean bl = true;
                if (this.ctD != null && this.ctD instanceof bkn) {
                    assert (this.loN.IU != null);
                    assert (this.loN.TargetObjectGUID != null);
                    assert (this.loN.TargetResourceType > 0);
                    assert (this.loN.TargetPosition != null);
                    sFGUID = this.loN.TargetObjectGUID;
                    sFGUID2 = null;
                    sFGUID3 = this.loN.IU;
                    n = this.loN.TargetResourceType;
                    sFVector3 = this.loN.TargetPosition;
                    if (!sFGUID.equals((Object)this.HM.bWI().getGUID())) {
                        bl = false;
                    }
                }
                this.loO = this.a(this.hQ, sFGUID, sFVector3, n);
                if (this.loO == null) {
                    dkh.c((int)5, (String)"SFContainerSkill", (String)"doPerform() SubSkillParameters could not be created.");
                    return;
                }
                this.loO.IT = sFGUID2;
                this.loO.IU = sFGUID3;
                this.loO.TargetPosition = sFVector3;
                this.loO.IV = SFSkillConstants.HitLocationTypes.NO_HIT;
                this.loO.Power = DfNoSpellSurge.effectPower(this.cdw(), (kor)this);
                if (this.HM.bWI() instanceof beo) {
                    beo beo2 = (beo)((Object)this.HM.bWI());
                    if (beo2.Kw() != null) {
                        beo2.Kw().c(this.SkillType, this.loO.TargetResourceType, this.loO.TargetPosition);
                    }
                    if (bl) {
                        beo2.Ku().a(this, beo2.getGUID());
                    } else {
                        beo2.Ku().a(this, this.loO.hQ, this.loO.TargetObjectGUID, this.loO.TargetResourceType);
                    }
                }
                this.a(SFSkillConstants.SkillPartTypes.SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND, this.loO);
                this.a(SFSkillConstants.SkillPartTypes.SKILLPART_TARGETOBJECT_ANY_FOUND, this.loO);
                this.b(this.loO);
                if (arc.fc(this.SkillType)) {
                    this.HM.bWI().oJ(this.hQ);
                }
            }
        } else if (performingStates == SFDurationSkillServer.PerformingStates.LAST_TIME) {
            this.cB(false);
        }
    }

    protected void qM() {
        lmt[] lmtArray;
        hpi hpi2 = this.atU().boD();
        if (this.loN.hS) {
            assert (this.loN.brV != null);
            assert (this.loN.brW != null);
            hpi2.a((dud)this, this.ctD, this.loN.brV, this.loN.brW, true);
        } else {
            lmtArray = this.HM.bWI().bu().getPosition();
            jei jei2 = this.HM.bWI().bu().getRotation();
            hpi2.a((dud)this, this.ctD, (SFVector3)lmtArray, jei2, false);
        }
        if (this.k(SFSkillConstants.SkillPartTypes.SKILLPART_PERFORMING) != null) {
            int n;
            lmtArray = this.anD();
            if (lmtArray != null) {
                n = lmtArray.length;
                for (int i = 0; i < n; ++i) {
                    if (!(lmtArray[i] instanceof jmz)) continue;
                    hpi2.a((jmz)lmtArray[i]);
                }
            }
            if (this.dMO != null) {
                n = this.dMO.length;
                for (int i = 0; i < n; ++i) {
                    if (!(this.dMO[i] instanceof jmz)) continue;
                    hpi2.a((jmz)this.dMO[i]);
                }
            }
        }
    }

    protected final float Nf() {
        if (this.ctE <= 0) {
            dkh.c((int)5, (String)"SFContainerSkill", (String)("getDefaultWeaponDamageModifier() SessionIDForSkillFunction is not set for skill '" + this.getName() + "'"));
            return 0.0f;
        }
        kpw kpw2 = this.HM.bWI().oI(this.ctE);
        if (kpw2 == null) {
            dkh.c((int)5, (String)"SFContainerSkill", (String)("getDefaultWeaponDamageModifier() No weaponinfocache mapped to sessionID " + this.hQ + " for skill '" + this.getName() + "'"));
            return 0.0f;
        }
        return kpw2.iXo;
    }

    protected final SFGUID[] bQ() {
        assert (this.HM.bWI().isServerObject());
        if (hip.bqA()) {
            SFGUID sFGUID = this.HM.bWI().bu().getGUID();
            if (hip.ieg) {
                SFGUID[] sFGUIDArray = new SFGUID[]{this.HM.bWI().bu().Jr(), bvd.i((SFGUID)sFGUID, (int)this.atU().uD()), bvd.i((SFGUID)sFGUID, (int)7000)};
                return sFGUIDArray;
            }
            SFGUID[] sFGUIDArray = new SFGUID[]{this.HM.bWI().bu().Jr(), bvd.i((SFGUID)sFGUID, (int)this.atU().uD())};
            return sFGUIDArray;
        }
        SFGUID[] sFGUIDArray = new SFGUID[]{this.HM.bWI().bu().Jr()};
        return sFGUIDArray;
    }

    protected final void Ng() {
        this.cB(true);
    }

    protected void Ei() {
        boolean bl = this.HM.bWI().iH().LI().isAlive();
        this.cB(!bl);
        super.Ei();
    }

    protected void Cl() {
    }

    protected boolean Cm() {
        return false;
    }

    protected boolean cL(int n) {
        return true;
    }

    protected void ce() {
        super.ce();
        this.ctF = false;
        this.ctG = false;
        this.ctH = false;
        this.ctI = false;
    }

    private oe a(int n, SFGUID sFGUID, SFVector3 sFVector3, int n2) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFVector3 != null);
        assert (n2 > 0);
        this.ctE = n;
        oe oe2 = new oe();
        oe2.hQ = n;
        oe2.TargetObjectGUID = sFGUID;
        oe2.TargetPosition = sFVector3;
        oe2.TargetResourceType = n2;
        oe2.Ja = this.HM.bWI().bbf();
        this.a(oe2);
        this.ctE = 0;
        return oe2;
    }

    private float L(int n, int n2) {
        assert (n > 0);
        kpw kpw2 = this.HM.bWI().oI(this.ctE);
        if (kpw2 == null) {
            dkh.c((int)5, (String)"SFContainerSkill", (String)("getEnchantmentMagnitudeModifier() No weaponinfocache mapped to sessionID " + this.hQ + " for skill '" + this.getName() + "'"));
            return 0.0f;
        }
        if (lft.Jf(kpw2.ahJ)) {
            return kpw2.HI(n2);
        }
        return 0.0f;
    }

    private void b(lrp lrp2) {
        assert (!this.iGL);
        assert (this.loO != null);
        assert (this.ctD != null);
        assert (lrp2.bp != null);
        assert (lrp2.ResourceType >= 0);
        assert (lrp2.brV != null);
        assert (lrp2.IV != null);
        jis jis2 = this.HM.bWI().Kw();
        if (jis2 != null) {
            jis2.c(this.SkillType, lrp2.ResourceType, lrp2.brV);
            this.b(SFSkillConstants.SkillPartTypes.SKILLPART_ATTACK);
        }
        if (lrp2.aau != null) {
            this.a(SFSkillConstants.SkillPartTypes.SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND, this.loO);
            this.a(SFSkillConstants.SkillPartTypes.SKILLPART_TARGETOBJECT_ANY_FOUND, this.loO);
            if (this.Cm()) {
                this.Cl();
            } else {
                this.b(this.loO);
            }
        } else {
            this.a(SFSkillConstants.SkillPartTypes.SKILLPART_TARGETOBJECT_ANY_FOUND, this.loO);
        }
    }

    private void Nh() {
        assert (!this.iGL);
        assert (this.loO == null);
        assert (this.ctD != null);
        this.b(SFSkillConstants.SkillPartTypes.SKILLPART_TARGETOBJECT_NOT_FOUND);
    }

    private boolean Ni() {
        return this.ctD != null && !(this.ctD instanceof bkn);
    }

    private boolean hO(int n) {
        assert (this.ctD != null);
        assert (this.ctD.duZ > 0);
        bks bks2 = lji.Fr((int)this.ctD.duZ);
        if (bks2 == null) {
            dkh.c((int)5, (String)"SFContainerSkill", (String)("isValidTarget() Could not find targetgroup " + this.ctD.duZ));
            return false;
        }
        return bks2.im(n);
    }

    protected final void b(oe oe2) {
        assert (this.ctC != null);
        if (oe2 == null) {
            dkh.c((int)5, (String)"SFContainerSkill", (String)"startSubSkills() SubSkillParameters is null.");
            return;
        }
        int n = 0;
        int n2 = this.ctC.length;
        for (int i = 0; i < n2; ++i) {
            if (!this.cL(this.ctC[i].gQ())) continue;
            if (this.ctC[i] instanceof caj) {
                caj caj2 = (caj)this.ctC[i];
                float f = this.HG(caj2.aaE());
                if (f <= 0.0f && f != -2.0f && f != -3.0f) {
                    dkh.c((int)5, (String)"SFContainerSkill", (String)("startSubSkills() Computed duration is invalid for subskill '" + this.ctC[i].getName() + "'"));
                    continue;
                }
                oe2.Duration = f;
            } else {
                oe2.Duration = 0.0f;
            }
            int n3 = this.ctC[i].aaA();
            if (n3 > 0) {
                if (n > 0) {
                    if (n != n3) {
                        // empty if block
                    }
                } else {
                    n = n3;
                }
            }
            if (oe2.TargetObjectGUID != null) {
                if (oe2.IV == null) {
                    oe2.IV = SFSkillConstants.HitLocationTypes.HIT_IN_THE_FRONT;
                    dkh.c((int)5, (String)"SFContainerSkill", (String)("startSubSkills() HitLocationType is null for skill '" + this.getName() + "'"));
                    assert (false) : "Notify Lars Erik about this assert!";
                }
                if (this.cor()) {
                    this.ctC[i].h(oe2);
                    continue;
                }
                this.ctC[i].i(oe2);
                continue;
            }
            dkh.c((int)5, (String)"SFContainerSkill", (String)("startSubSkills() No targetobject provided in skill '" + this.getName() + "'"));
            return;
        }
        if (arc.fc(this.SkillType) && arc.fl(this.SkillType)) {
            this.atU().boB().a(this.SkillType, oe2, n);
        }
        if (this.cor()) {
            this.ctG = true;
        }
    }

    private void cB(boolean bl) {
        assert (this.ctC != null);
        if (this.ctG) {
            int n = this.ctC.length;
            for (int i = 0; i < n; ++i) {
                this.ctC[i].pg(bl);
            }
        }
    }

    protected final aod Nj() {
        int n = this.Nk();
        if (n <= 0) {
            dkh.c((int)5, (String)"SFContainerSkill", (String)"getMissileInfo() MissileResourceType is invalid.");
            return null;
        }
        htv htv2 = new htv(this.SkillType, n);
        return (aod)hsj.bvT().get(htv2);
    }

    private int Nk() {
        if (this.dMO == null) {
            dkh.c((int)5, (String)"SFContainerSkill", (String)("findMissileResourceType() No constraints defined for skill '" + this.getName() + "'"));
            return -1;
        }
        int n = this.dMO.length;
        for (int i = 0; i < n; ++i) {
            gty gty2;
            if (!(this.dMO[i] instanceof gty) || (gty2 = (gty)this.dMO[i]).Sa() == null) continue;
            iup iup2 = gty2.Sa();
            if (ResourceTree.isDescendant(iup2.br(), lft.kZS)) {
                assert (iup2.apb() != null);
                assert (iup2.apb().length == 1);
                return iup2.apb()[0].ResourceType;
            }
            if (!ResourceTree.isDescendant(iup2.br(), lft.kZv)) continue;
            assert (iup2.apb() != null);
            assert (iup2.apb().length == 1);
            return iup2.apb()[0].ResourceType;
        }
        dkh.c((int)5, (String)"SFContainerSkill", (String)("findMissileResourceType() Could not find ammunition resourcetype for skill '" + this.getName() + "'"));
        return -1;
    }
}

