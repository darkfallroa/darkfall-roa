// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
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

    public final void cA(boolean bl2) {
        this.ctB = bl2;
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

    @Override
    public final void cleanUp() {
        super.cleanUp();
        if (this.ctC == null) {
            return;
        }
        int n2 = this.ctC.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.MessageDelegator.bv(this.ctC[i2].getGUID());
        }
    }

    @Override
    public final boolean cU(SFGUID sFGUID) {
        if (this.GUID.equals(sFGUID)) {
            return true;
        }
        if (this.ctC != null) {
            int n2 = this.ctC.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!this.ctC[i2].cU(sFGUID)) continue;
                return true;
            }
        }
        return false;
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.ctC == null) {
            dkh.c(5, "SFContainerSkill", "initialize() Skill '" + this.getName() + "' has no subskills.");
            assert (false);
            return;
        }
        int n2 = this.ctC.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.ctC[i2].setGUID(this.MessageDelegator.DT());
            this.ctC[i2].a(this.aty(), false);
            this.MessageDelegator.a(this.ctC[i2]);
        }
    }

    @Override
    public final void hN(int n2) {
        assert (this.ctD != null);
        this.ctF = false;
        this.ctH = true;
        this.Nh();
        if (!this.ctD.bxe()) {
            hpi hpi2 = this.atU().boD();
            hpi2.Aa(this.SkillType);
            hpi2.zZ(this.SkillType);
        }
        this.HM.bWI().oJ(n2);
        if (Xl.isDescendant(this.SkillType, arc.aRQ)) {
            this.HM.bWI().xI();
        }
        if (this.coc() && this.cor()) {
            if (this.ctI) {
                this.b(SFActiveSkill$SkillStates.POST_ATTACK);
            } else {
                this.jZ();
            }
        }
    }

    @Override
    public final void a(lrp[] lrpArray) {
        int n2;
        assert (this.loO == null);
        assert (this.ctD != null);
        if (lrpArray == null) {
            dkh.c(5, "SFContainerSkill", "notifyTargetObjectsFound() TargetObjectInfo array is null.");
            return;
        }
        if (arc.ff(this.SkillType) && (n2 = this.atU().a(this, lrpArray[0].hQ)) != 0) {
            this.hN(lrpArray[0].hQ);
            return;
        }
        this.ctF = false;
        this.ctH = true;
        int n3 = lrpArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            if (lrpArray[n2].aau == null) {
                dkh.c(5, "SFContainerSkill", "notifyTargetObjectsFound() PhysicalObjectGUID " + n2 + " is null.");
                return;
            }
            if (lrpArray[n2].bp == null) {
                dkh.c(5, "SFContainerSkill", "notifyTargetObjectsFound() MeshObjectGUID " + n2 + " is null.");
                return;
            }
            if (lrpArray[n2].ResourceType <= 0) {
                dkh.c(5, "SFContainerSkill", "notifyTargetObjectsFound() ResourceType " + n2 + " is invalid.");
                return;
            }
            if (lrpArray[n2].brV == null) {
                dkh.c(5, "SFContainerSkill", "notifyTargetObjectsFound() ObjectPosition " + n2 + " is null.");
                return;
            }
            if (lrpArray[n2].IV == null) {
                dkh.c(5, "SFContainerSkill", "notifyTargetObjectsFound() HitLocationType " + n2 + " is null.");
                return;
            }
            if (lrpArray[n2].hQ <= 0) {
                dkh.c(5, "SFContainerSkill", "notifyTargetObjectsFound() SessionID " + n2 + " is invalid.");
                return;
            }
            if (!this.hO(lrpArray[n2].ResourceType)) continue;
            if (this.loO == null) {
                float f2;
                assert (!this.ctF);
                this.ctF = true;
                this.loO = this.a(lrpArray[n2].hQ, lrpArray[n2].aau, lrpArray[n2].brV, lrpArray[n2].ResourceType);
                if (this.loO == null) {
                    dkh.c(5, "SFContainerSkill", "notifyTargetObjectsFound() SubSkillParams could not be created.");
                    assert (false);
                    return;
                }
                if (arc.fh(this.SkillType) && (f2 = this.L(lrpArray[n2].hQ, lrpArray[n2].ResourceType)) > 0.0f) {
                    this.loO.Magnitude += f2;
                }
                this.loO.IT = null;
                this.loO.IU = lrpArray[n2].bp;
                this.loO.TargetPosition = lrpArray[n2].brV;
                this.loO.IV = lrpArray[n2].IV;
                this.loO.Power = lrpArray[n2].SkillLevel >= 1.0f ? lrpArray[n2].SkillLevel : this.cdw();
                if (this.loO.IV == null) {
                    this.loO.IV = SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT;
                    dkh.c(5, "SFContainerSkill", "notifyTargetObjectsFound() '" + this.getName() + "' was provided null hitlocationtype.");
                    assert (false);
                }
                if (this.HM.bWI() instanceof beo) {
                    beo beo2 = (beo)this.HM.bWI();
                    beo2.Ku().a(this, this.loO.hQ, this.loO.TargetObjectGUID, this.loO.TargetResourceType);
                }
            } else {
                this.loO.TargetObjectGUID = lrpArray[n2].aau;
                this.loO.IT = null;
                this.loO.IU = lrpArray[n2].bp;
                this.loO.TargetResourceType = lrpArray[n2].ResourceType;
                this.loO.TargetPosition = lrpArray[n2].brV;
                this.loO.IV = lrpArray[n2].IV;
            }
            if (lrpArray[n2].Jb > 0) {
                this.loO.Jb = lrpArray[n2].Jb;
            }
            this.b(lrpArray[n2]);
            if (this.ctD.bxe()) continue;
            hpi hpi2 = this.atU().boD();
            hpi2.a(this.SkillType, lrpArray[n2]);
        }
        if (this.ctF) {
            if (!this.ctD.bxe()) {
                hpi hpi3 = this.atU().boD();
                hpi3.zZ(this.SkillType);
            }
            this.loO = null;
            this.HM.bWI().oJ(lrpArray[0].hQ);
            if (this.ctI) {
                this.b(SFActiveSkill$SkillStates.POST_ATTACK);
            }
        } else {
            assert (lrpArray.length > 0);
            assert (lrpArray[0] != null);
            this.hN(lrpArray[0].hQ);
        }
    }

    @Override
    protected final boolean a(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING && this.cor() && this.Ni() && !this.ctH) {
            this.ctI = true;
            return true;
        }
        return super.a(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    protected void a(oe oe2) {
        oe2.IW = this.HM.bWI().getGUID();
        oe2.IX = this.HM.bWI().getObjectType();
        oe2.IY = this.SkillType;
        oe2.IZ = 0.0f;
        oe2.Magnitude = dzg.bj(this);
        oe2.Duration = 0.0f;
    }

    @Override
    protected void a(kor kor2) {
        super.a(kor2);
        bib bib2 = (bib)kor2;
        bib2.cA(this.ctB);
        if (this.ctC != null) {
            fgx[] fgxArray = new fgx[this.ctC.length];
            int n2 = this.ctC.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                fgxArray[i2] = (fgx)this.ctC[i2].cdv();
                fgxArray[i2].lJ(true);
            }
            bib2.a(fgxArray);
        }
        if (this.ctD != null) {
            bib2.b(this.ctD.bxd());
        }
    }

    @Override
    protected final void Ne() {
        assert (!this.iGL);
        this.HM.bWI().av(this.SkillType, this.hQ);
        if (this.Ni()) {
            this.qM();
        } else {
            SFGUID sFGUID = this.HM.bWI().getGUID();
            SFGUID sFGUID2 = this.HM.bWI().bu().Jr();
            SFGUID sFGUID3 = this.HM.bWI().bu().getGUID();
            int n2 = this.HM.bWI().br();
            SFVector3 sFVector3 = this.HM.Gz(this.SkillType);
            boolean bl2 = true;
            if (this.ctD != null && this.ctD instanceof bkn) {
                assert (this.loN.IU != null);
                assert (this.loN.TargetObjectGUID != null);
                assert (this.loN.TargetResourceType > 0);
                assert (this.loN.TargetPosition != null);
                sFGUID = this.loN.TargetObjectGUID;
                sFGUID2 = null;
                sFGUID3 = this.loN.IU;
                n2 = this.loN.TargetResourceType;
                sFVector3 = this.loN.TargetPosition;
                if (!sFGUID.equals(this.HM.bWI().getGUID())) {
                    bl2 = false;
                }
            }
            this.loO = this.a(this.hQ, sFGUID, sFVector3, n2);
            if (this.loO == null) {
                dkh.c(5, "SFContainerSkill", "doAction() SubSkillParameters could not be created.");
                return;
            }
            this.loO.IT = sFGUID2;
            this.loO.IU = sFGUID3;
            this.loO.TargetPosition = sFVector3;
            this.loO.IV = SFSkillConstants$HitLocationTypes.NO_HIT;
            this.loO.Power = this.cdw();
            if (this.HM.bWI() instanceof beo) {
                beo beo2 = (beo)this.HM.bWI();
                if (beo2.Kw() != null) {
                    beo2.Kw().c(this.SkillType, this.loO.TargetResourceType, this.loO.TargetPosition);
                }
                if (bl2) {
                    beo2.Ku().a(this, beo2.getGUID());
                } else {
                    beo2.Ku().a(this, this.loO.hQ, this.loO.TargetObjectGUID, this.loO.TargetResourceType);
                }
            }
            this.a(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND, this.loO);
            this.a(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_ANY_FOUND, this.loO);
            this.b(this.loO);
            if (arc.fc(this.SkillType)) {
                this.HM.bWI().oJ(this.hQ);
            }
        }
    }

    @Override
    protected void a(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        assert (!this.iGL);
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            this.HM.bWI().av(this.SkillType, this.hQ);
            if (this.Ni()) {
                this.qM();
            } else {
                SFGUID sFGUID = this.HM.bWI().getGUID();
                SFGUID sFGUID2 = this.HM.bWI().bu().Jr();
                SFGUID sFGUID3 = this.HM.bWI().bu().getGUID();
                int n2 = this.HM.bWI().br();
                SFVector3 sFVector3 = this.HM.Gz(this.SkillType);
                boolean bl2 = true;
                if (this.ctD != null && this.ctD instanceof bkn) {
                    assert (this.loN.IU != null);
                    assert (this.loN.TargetObjectGUID != null);
                    assert (this.loN.TargetResourceType > 0);
                    assert (this.loN.TargetPosition != null);
                    sFGUID = this.loN.TargetObjectGUID;
                    sFGUID2 = null;
                    sFGUID3 = this.loN.IU;
                    n2 = this.loN.TargetResourceType;
                    sFVector3 = this.loN.TargetPosition;
                    if (!sFGUID.equals(this.HM.bWI().getGUID())) {
                        bl2 = false;
                    }
                }
                this.loO = this.a(this.hQ, sFGUID, sFVector3, n2);
                if (this.loO == null) {
                    dkh.c(5, "SFContainerSkill", "doPerform() SubSkillParameters could not be created.");
                    return;
                }
                this.loO.IT = sFGUID2;
                this.loO.IU = sFGUID3;
                this.loO.TargetPosition = sFVector3;
                this.loO.IV = SFSkillConstants$HitLocationTypes.NO_HIT;
                this.loO.Power = this.cdw();
                if (this.HM.bWI() instanceof beo) {
                    beo beo2 = (beo)this.HM.bWI();
                    if (beo2.Kw() != null) {
                        beo2.Kw().c(this.SkillType, this.loO.TargetResourceType, this.loO.TargetPosition);
                    }
                    if (bl2) {
                        beo2.Ku().a(this, beo2.getGUID());
                    } else {
                        beo2.Ku().a(this, this.loO.hQ, this.loO.TargetObjectGUID, this.loO.TargetResourceType);
                    }
                }
                this.a(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND, this.loO);
                this.a(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_ANY_FOUND, this.loO);
                this.b(this.loO);
                if (arc.fc(this.SkillType)) {
                    this.HM.bWI().oJ(this.hQ);
                }
            }
        } else if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            this.cB(false);
        }
    }

    protected void qM() {
        lmt[] lmtArray;
        hpi hpi2 = this.atU().boD();
        if (this.loN.hS) {
            assert (this.loN.brV != null);
            assert (this.loN.brW != null);
            hpi2.a(this, this.ctD, this.loN.brV, this.loN.brW, true);
        } else {
            lmtArray = this.HM.bWI().bu().getPosition();
            jei jei2 = this.HM.bWI().bu().getRotation();
            hpi2.a(this, this.ctD, (SFVector3)lmtArray, jei2, false);
        }
        if (this.k(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING) != null) {
            int n2;
            lmtArray = this.anD();
            if (lmtArray != null) {
                n2 = lmtArray.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    if (!(lmtArray[i2] instanceof jmz)) continue;
                    hpi2.a((jmz)((Object)lmtArray[i2]));
                }
            }
            if (this.dMO != null) {
                n2 = this.dMO.length;
                for (int i3 = 0; i3 < n2; ++i3) {
                    if (!(this.dMO[i3] instanceof jmz)) continue;
                    hpi2.a((jmz)((Object)this.dMO[i3]));
                }
            }
        }
    }

    protected final float Nf() {
        if (this.ctE <= 0) {
            dkh.c(5, "SFContainerSkill", "getDefaultWeaponDamageModifier() SessionIDForSkillFunction is not set for skill '" + this.getName() + "'");
            return 0.0f;
        }
        kpw kpw2 = this.HM.bWI().oI(this.ctE);
        if (kpw2 == null) {
            dkh.c(5, "SFContainerSkill", "getDefaultWeaponDamageModifier() No weaponinfocache mapped to sessionID " + this.hQ + " for skill '" + this.getName() + "'");
            return 0.0f;
        }
        return kpw2.iXo;
    }

    protected final SFGUID[] bQ() {
        assert (this.HM.bWI().isServerObject());
        if (hip.bqA()) {
            SFGUID sFGUID = this.HM.bWI().bu().getGUID();
            if (hip.ieg) {
                SFGUID[] sFGUIDArray = new SFGUID[]{this.HM.bWI().bu().Jr(), bvd.i(sFGUID, this.atU().uD()), bvd.i(sFGUID, 7000)};
                return sFGUIDArray;
            }
            SFGUID[] sFGUIDArray = new SFGUID[]{this.HM.bWI().bu().Jr(), bvd.i(sFGUID, this.atU().uD())};
            return sFGUIDArray;
        }
        SFGUID[] sFGUIDArray = new SFGUID[]{this.HM.bWI().bu().Jr()};
        return sFGUIDArray;
    }

    @Override
    protected final void Ng() {
        this.cB(true);
    }

    @Override
    protected void Ei() {
        boolean bl2 = this.HM.bWI().iH().LI().isAlive();
        this.cB(!bl2);
        super.Ei();
    }

    protected void Cl() {
    }

    protected boolean Cm() {
        return false;
    }

    protected boolean cL(int n2) {
        return true;
    }

    @Override
    protected void ce() {
        super.ce();
        this.ctF = false;
        this.ctG = false;
        this.ctH = false;
        this.ctI = false;
    }

    private oe a(int n2, SFGUID sFGUID, SFVector3 sFVector3, int n3) {
        assert (n2 > 0);
        assert (sFGUID != null);
        assert (sFVector3 != null);
        assert (n3 > 0);
        this.ctE = n2;
        oe oe2 = new oe();
        oe2.hQ = n2;
        oe2.TargetObjectGUID = sFGUID;
        oe2.TargetPosition = sFVector3;
        oe2.TargetResourceType = n3;
        oe2.Ja = this.HM.bWI().bbf();
        this.a(oe2);
        this.ctE = 0;
        return oe2;
    }

    private float L(int n2, int n3) {
        assert (n2 > 0);
        kpw kpw2 = this.HM.bWI().oI(this.ctE);
        if (kpw2 == null) {
            dkh.c(5, "SFContainerSkill", "getEnchantmentMagnitudeModifier() No weaponinfocache mapped to sessionID " + this.hQ + " for skill '" + this.getName() + "'");
            return 0.0f;
        }
        if (lft.Jf(kpw2.ahJ)) {
            return kpw2.HI(n3);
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
            this.b(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
        }
        if (lrp2.aau != null) {
            this.a(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND, this.loO);
            this.a(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_ANY_FOUND, this.loO);
            if (this.Cm()) {
                this.Cl();
            } else {
                this.b(this.loO);
            }
        } else {
            this.a(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_ANY_FOUND, this.loO);
        }
    }

    private void Nh() {
        assert (!this.iGL);
        assert (this.loO == null);
        assert (this.ctD != null);
        this.b(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_NOT_FOUND);
    }

    private boolean Ni() {
        return this.ctD != null && !(this.ctD instanceof bkn);
    }

    private boolean hO(int n2) {
        assert (this.ctD != null);
        assert (this.ctD.duZ > 0);
        bks bks2 = lji.Fr(this.ctD.duZ);
        if (bks2 == null) {
            dkh.c(5, "SFContainerSkill", "isValidTarget() Could not find targetgroup " + this.ctD.duZ);
            return false;
        }
        return bks2.im(n2);
    }

    protected final void b(oe oe2) {
        assert (this.ctC != null);
        if (oe2 == null) {
            dkh.c(5, "SFContainerSkill", "startSubSkills() SubSkillParameters is null.");
            return;
        }
        int n2 = 0;
        int n3 = this.ctC.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!this.cL(this.ctC[i2].gQ())) continue;
            if (this.ctC[i2] instanceof caj) {
                caj caj2 = (caj)this.ctC[i2];
                float f2 = this.HG(caj2.aaE());
                if (f2 <= 0.0f && f2 != -2.0f && f2 != -3.0f) {
                    dkh.c(5, "SFContainerSkill", "startSubSkills() Computed duration is invalid for subskill '" + this.ctC[i2].getName() + "'");
                    continue;
                }
                oe2.Duration = f2;
            } else {
                oe2.Duration = 0.0f;
            }
            int n4 = this.ctC[i2].aaA();
            if (n4 > 0) {
                if (n2 > 0) {
                    if (n2 != n4) {
                        // empty if block
                    }
                } else {
                    n2 = n4;
                }
            }
            if (oe2.TargetObjectGUID != null) {
                if (oe2.IV == null) {
                    oe2.IV = SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT;
                    dkh.c(5, "SFContainerSkill", "startSubSkills() HitLocationType is null for skill '" + this.getName() + "'");
                    assert (false) : "Notify Lars Erik about this assert!";
                }
                if (this.cor()) {
                    this.ctC[i2].h(oe2);
                    continue;
                }
                this.ctC[i2].i(oe2);
                continue;
            }
            dkh.c(5, "SFContainerSkill", "startSubSkills() No targetobject provided in skill '" + this.getName() + "'");
            return;
        }
        if (arc.fc(this.SkillType) && arc.fl(this.SkillType)) {
            this.atU().boB().a(this.SkillType, oe2, n2);
        }
        if (this.cor()) {
            this.ctG = true;
        }
    }

    private void cB(boolean bl2) {
        assert (this.ctC != null);
        if (this.ctG) {
            int n2 = this.ctC.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                this.ctC[i2].pg(bl2);
            }
        }
    }

    protected final aod Nj() {
        int n2 = this.Nk();
        if (n2 <= 0) {
            dkh.c(5, "SFContainerSkill", "getMissileInfo() MissileResourceType is invalid.");
            return null;
        }
        htv htv2 = new htv(this.SkillType, n2);
        return (aod)hsj.bvT().get(htv2);
    }

    private int Nk() {
        if (this.dMO == null) {
            dkh.c(5, "SFContainerSkill", "findMissileResourceType() No constraints defined for skill '" + this.getName() + "'");
            return -1;
        }
        int n2 = this.dMO.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            gty gty2;
            if (!(this.dMO[i2] instanceof gty) || (gty2 = (gty)this.dMO[i2]).Sa() == null) continue;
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
        dkh.c(5, "SFContainerSkill", "findMissileResourceType() Could not find ammunition resourcetype for skill '" + this.getName() + "'");
        return -1;
    }
}

