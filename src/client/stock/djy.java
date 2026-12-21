// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillFunctionConstants;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer;
import spenefett.gamelogic.framework.object.skill.server.duration.SFDurationSkillServer$PerformingStates;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class djy
extends SFDurationSkillServer
implements dma {
    private boolean xgp = false;
    private static final float cork = 2.0f;
    private SFVector3 corl = null;
    private double corm = 0.0;
    private boolean corn = false;
    private djq[] xgq = null;
    protected dnx xgr = null;
    private int xgs = 0;
    private boolean xgt = false;
    private boolean xgu = false;
    private boolean xgv = false;
    private boolean xgw = false;
    private int xgx = 0;
    private int xgy = 0;
    private int xgz = 0;
    private int xha = 0;
    private int xhb = 0;
    private int xhc = 0;

    public final boolean ivi() {
        return this.xgp;
    }

    public final void arg(boolean bl) {
        this.xgp = bl;
    }

    public final djq[] ivj() {
        return this.xgq;
    }

    public final void aaa(djq[] djqArray) {
        this.xgq = djqArray;
    }

    public final dnx ivk() {
        return this.xgr;
    }

    public final void aaa(dnx dnx2) {
        this.xgr = dnx2;
    }

    public final int ivl() {
        return this.xgs;
    }

    @Override
    public final void cleanUp() {
        super.cleanUp();
        if (this.xgq == null) {
            return;
        }
        int n = this.xgq.length;
        for (int i = 0; i < n; ++i) {
            this.MessageDelegator.aoi(this.xgq[i].getGUID());
        }
    }

    @Override
    public final boolean bav(SFGUID sFGUID) {
        if (this.GUID.equals(sFGUID)) {
            return true;
        }
        if (this.xgq != null) {
            int n = this.xgq.length;
            for (int i = 0; i < n; ++i) {
                if (!this.xgq[i].bav(sFGUID)) continue;
                return true;
            }
        }
        return false;
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.xgq == null) {
            nhv.aav(5, "SFContainerSkill", "initialize() Skill '" + this.ioq() + "' has no subskills.");
            assert (false);
            return;
        }
        int n = this.xgq.length;
        for (int i = 0; i < n; ++i) {
            this.xgq[i].setGUID(this.MessageDelegator.kbu());
            this.xgq[i].aaa(this.ioi(), false);
            this.MessageDelegator.aaa(this.xgq[i]);
        }
    }

    @Override
    public final void can(int n) {
        assert (this.xgr != null);
        if (this.corn) {
            this.xgs();
            return;
        }
        this.xgt = false;
        this.xgv = true;
        this.ivo();
        if (!this.xgr.jbm()) {
            dlo dlo2 = this.imh().iub();
            dlo2.cbe(this.SkillType);
            dlo2.cbd(this.SkillType);
        }
        this.rcs.isy().biv(n);
        if (kps.adz(this.SkillType, SFSkillConstants.wap)) {
            this.rcs.isy().han();
        }
        if (this.iml() && this.inq()) {
            if (this.xgw) {
                this.aaa(SFActiveSkill$SkillStates.POST_ATTACK);
            } else {
                this.inh();
            }
        }
    }

    @Override
    public final void aaa(dog[] dogArray) {
        int n;
        int n2;
        int n3;
        assert (this.vum == null);
        assert (this.xgr != null);
        if (dogArray == null) {
            nhv.aav(5, "SFContainerSkill", "notifyTargetObjectsFound() TargetObjectInfo array is null.");
            return;
        }
        if (dogArray.length > 0) {
            int n4;
            n3 = 0;
            for (n4 = 0; n4 < dogArray.length; ++n4) {
                if (dogArray[n4] == null || SFResourceConstants.egh(dogArray[n4].ResourceType)) continue;
                ++n3;
            }
            if (n3 != dogArray.length) {
                n4 = dogArray[0].hjo;
                if (n3 == 0) {
                    this.can(n4);
                    return;
                }
                dog[] dogArray2 = new dog[n3];
                n2 = 0;
                for (n = 0; n < dogArray.length; ++n) {
                    if (dogArray[n] == null || SFResourceConstants.egh(dogArray[n].ResourceType)) continue;
                    dogArray2[n2++] = dogArray[n];
                }
                dogArray = dogArray2;
            }
        }
        if (dogArray.length > 1 && dlo.aah(this.rcs.isy(), this.SkillType) && this.rcs.isy().gdz() != null) {
            SFVector3 sFVector3 = this.rcs.isy().gdz().gav();
            dog dog2 = null;
            float f = Float.MAX_VALUE;
            n2 = 0;
            for (n = 0; n < dogArray.length; ++n) {
                int n5;
                if (dogArray[n] == null || dogArray[n].nev == null) continue;
                int n6 = n5 = dogArray[n].ResourceType > 0 && SFGamelogicInfo.sby().adz(dogArray[n].ResourceType, SFResourceConstants.ucs) ? 1 : 0;
                if (n2 != 0 && n5 == 0) continue;
                float f2 = dogArray[n].nev.x - sFVector3.x;
                float f3 = dogArray[n].nev.y - sFVector3.y;
                float f4 = dogArray[n].nev.z - sFVector3.z;
                float f5 = f2 * f2 + f3 * f3 + f4 * f4;
                if ((n5 == 0 || n2 != 0) && !(f5 < f)) continue;
                f = f5;
                dog2 = dogArray[n];
                n2 = n5;
            }
            if (dog2 != null) {
                dogArray = new dog[]{dog2};
            }
        }
        if (this.corn) {
            SFVector3 sFVector3 = dogArray.length > 0 && dogArray[0] != null ? dogArray[0].nev : null;
            this.xgs();
            if (sFVector3 != null) {
                this.aak(new SFVector3(sFVector3), this.corm);
            }
            return;
        }
        if (SFSkillConstants.bxa(this.SkillType) && (n3 = (int)(this.imh().aaa(this, dogArray[0].hjo) ? 1 : 0)) != 0) {
            this.can(dogArray[0].hjo);
            return;
        }
        this.xgt = false;
        this.xgv = true;
        Float f = null;
        int n7 = dogArray.length;
        for (int i = 0; i < n7; ++i) {
            float f6;
            if (dogArray[i].nla == null) {
                nhv.aav(5, "SFContainerSkill", "notifyTargetObjectsFound() PhysicalObjectGUID " + i + " is null.");
                return;
            }
            if (dogArray[i].dho == null) {
                nhv.aav(5, "SFContainerSkill", "notifyTargetObjectsFound() MeshObjectGUID " + i + " is null.");
                return;
            }
            if (dogArray[i].ResourceType <= 0) {
                nhv.aav(5, "SFContainerSkill", "notifyTargetObjectsFound() ResourceType " + i + " is invalid.");
                return;
            }
            if (dogArray[i].nev == null) {
                nhv.aav(5, "SFContainerSkill", "notifyTargetObjectsFound() ObjectPosition " + i + " is null.");
                return;
            }
            if (dogArray[i].njz == null) {
                nhv.aav(5, "SFContainerSkill", "notifyTargetObjectsFound() HitLocationType " + i + " is null.");
                return;
            }
            if (dogArray[i].hjo <= 0) {
                nhv.aav(5, "SFContainerSkill", "notifyTargetObjectsFound() SessionID " + i + " is invalid.");
                return;
            }
            if (!this.bbj(dogArray[i].ResourceType)) continue;
            if (this.vum == null) {
                assert (!this.xgt);
                this.xgt = true;
                this.vum = this.aab(dogArray[i].hjo, dogArray[i].nla, dogArray[i].nev, dogArray[i].ResourceType);
                f = Float.valueOf(this.vum.Magnitude);
                if (this.vum == null) {
                    nhv.aav(5, "SFContainerSkill", "notifyTargetObjectsFound() SubSkillParams could not be created.");
                    assert (false);
                    return;
                }
                this.vum.xsu = null;
                this.vum.njt = dogArray[i].dho;
                this.vum.TargetPosition = this.corl != null ? this.corl : dogArray[i].nev;
                this.vum.targetObjectPvpFlag = SFDarkfallConstants$PvpFlag.red.ordinal();
                this.vum.njz = dogArray[i].njz;
                this.vum.Power = dogArray[i].SkillLevel >= 1.0f ? dogArray[i].SkillLevel : this.ioo();
                if (this.vum.njz == null) {
                    this.vum.njz = SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT;
                    nhv.aav(5, "SFContainerSkill", "notifyTargetObjectsFound() '" + this.ioq() + "' was provided null hitlocationtype.");
                    assert (false);
                }
                if (this.rcs.isy() instanceof cux) {
                    cux cux2 = (cux)this.rcs.isy();
                    cux2.hgq().aaa(this, this.vum.hjo, this.vum.TargetObjectGUID, this.vum.TargetResourceType);
                }
            } else {
                this.vum.TargetObjectGUID = dogArray[i].nla;
                this.vum.xsu = null;
                this.vum.njt = dogArray[i].dho;
                this.vum.TargetResourceType = dogArray[i].ResourceType;
                this.vum.TargetPosition = this.corl != null ? this.corl : dogArray[i].nev;
                this.vum.njz = dogArray[i].njz;
                this.vum.Magnitude = f.floatValue();
            }
            if (SFSkillConstants.bxc(this.SkillType) && (f6 = this.aex(dogArray[i].hjo, dogArray[i].ResourceType)) > 0.0f) {
                this.vum.Magnitude += f6;
            }
            if (dogArray[i].gsl > 0) {
                this.vum.gsl = dogArray[i].gsl;
            }
            this.aab(dogArray[i]);
            if (this.xgr.jbm()) continue;
            dlo dlo2 = this.imh().iub();
            dlo2.aaa(this.SkillType, dogArray[i]);
        }
        if (this.xgt) {
            if (!this.xgr.jbm()) {
                dlo dlo3 = this.imh().iub();
                dlo3.cbd(this.SkillType);
            }
            this.vum = null;
            this.rcs.isy().biv(dogArray[0].hjo);
            if (this.xgw) {
                this.aaa(SFActiveSkill$SkillStates.POST_ATTACK);
            }
        } else {
            assert (dogArray.length > 0);
            assert (dogArray[0] != null);
            this.can(dogArray[0].hjo);
        }
    }

    @Override
    public final boolean aab(SFActiveSkill$SkillStates sFActiveSkill$SkillStates, SFActiveSkill$SkillStates sFActiveSkill$SkillStates2) {
        if (sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.PERFORMING && this.inq() && this.ivp() && !this.xgv) {
            this.xgw = true;
            return true;
        }
        return super.aab(sFActiveSkill$SkillStates, sFActiveSkill$SkillStates2);
    }

    protected void aac(dnq dnq2) {
        dnq2.hjk = this.rcs.isy().getGUID();
        dnq2.xsv = this.rcs.isy().getObjectType();
        dnq2.hjm = this.SkillType;
        dnq2.xsw = 0.0f;
        dnq2.Magnitude = SFSkillFunctionConstants.aew(this);
        dnq2.Duration = 0.0f;
    }

    @Override
    public void aae(dhf dhf2) {
        super.aae(dhf2);
        djy djy2 = (djy)dhf2;
        djy2.arg(this.xgp);
        if (this.xgq != null) {
            djq[] djqArray = new djq[this.xgq.length];
            int n = this.xgq.length;
            for (int i = 0; i < n; ++i) {
                djqArray[i] = (djq)this.xgq[i].ion();
                djqArray[i].aqz(true);
            }
            djy2.aaa(djqArray);
        }
        if (this.xgr != null) {
            djy2.aaa(this.xgr.jbk());
        }
    }

    @Override
    public final void imp() {
        assert (!this.vwm);
        this.rcs.isy().adi(this.SkillType, this.hjo);
        this.rcs.isy().adj(this.SkillType, this.hjo);
        if (this.ivp()) {
            this.ivg();
        } else {
            SFGUID sFGUID = this.rcs.isy().getGUID();
            SFGUID sFGUID2 = this.rcs.isy().gdz().gau();
            SFGUID sFGUID3 = this.rcs.isy().gdz().getGUID();
            int n = this.rcs.isy().getResourceType();
            SFVector3 sFVector3 = this.rcs.bzy(this.SkillType);
            int n2 = this.rcs.isy().ayu();
            boolean bl = true;
            if (this.xgr != null && this.xgr instanceof doe) {
                assert (this.vul.njt != null);
                assert (this.vul.TargetObjectGUID != null);
                assert (this.vul.TargetResourceType > 0);
                assert (this.vul.TargetPosition != null);
                sFGUID = this.vul.TargetObjectGUID;
                sFGUID2 = null;
                sFGUID3 = this.vul.njt;
                n = this.vul.TargetResourceType;
                sFVector3 = this.vul.TargetPosition;
                if (!sFGUID.equals(this.rcs.isy().getGUID())) {
                    bl = false;
                }
            }
            this.vum = this.aab(this.hjo, sFGUID, sFVector3, n);
            if (this.vum == null) {
                nhv.aav(5, "SFContainerSkill", "doAction() SubSkillParameters could not be created.");
                return;
            }
            this.vum.xsu = sFGUID2;
            this.vum.njt = sFGUID3;
            this.vum.TargetPosition = sFVector3;
            this.vum.njz = SFSkillConstants$HitLocationTypes.NO_HIT;
            this.vum.Power = this.ioo();
            this.vum.xta = this.vul.xop;
            if (this.rcs.isy() instanceof cux) {
                cux cux2 = (cux)this.rcs.isy();
                if (cux2.bes() != null) {
                    cux2.bes().aaa(this.SkillType, this.vum.TargetResourceType, this.vum.TargetPosition);
                }
                if (bl) {
                    cux2.hgq().aaa(this, cux2.getGUID());
                } else {
                    cux2.hgq().aaa(this, this.vum.hjo, this.vum.TargetObjectGUID, this.vum.TargetResourceType);
                }
            }
            this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND, this.vum);
            this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_ANY_FOUND, this.vum);
            this.aad(this.vum);
            if (SFSkillConstants.bws(this.SkillType)) {
                this.rcs.isy().biv(this.hjo);
            }
        }
    }

    @Override
    public void aaa(SFDurationSkillServer$PerformingStates sFDurationSkillServer$PerformingStates) {
        assert (!this.vwm);
        if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.FIRST_TIME) {
            this.rcs.isy().adi(this.SkillType, this.hjo);
            this.rcs.isy().adj(this.SkillType, this.hjo);
            if (this.ivp()) {
                this.ivg();
            } else {
                SFGUID sFGUID = this.rcs.isy().getGUID();
                SFGUID sFGUID2 = this.rcs.isy().gdz().gau();
                SFGUID sFGUID3 = this.rcs.isy().gdz().getGUID();
                int n = this.rcs.isy().getResourceType();
                SFVector3 sFVector3 = this.rcs.bzy(this.SkillType);
                boolean bl = true;
                if (this.xgr != null && this.xgr instanceof doe) {
                    assert (this.vul.njt != null);
                    assert (this.vul.TargetObjectGUID != null);
                    assert (this.vul.TargetResourceType > 0);
                    assert (this.vul.TargetPosition != null);
                    sFGUID = this.vul.TargetObjectGUID;
                    sFGUID2 = null;
                    sFGUID3 = this.vul.njt;
                    n = this.vul.TargetResourceType;
                    sFVector3 = this.vul.TargetPosition;
                    if (!sFGUID.equals(this.rcs.isy().getGUID())) {
                        bl = false;
                    }
                }
                this.vum = this.aab(this.hjo, sFGUID, sFVector3, n);
                if (this.vum == null) {
                    nhv.aav(5, "SFContainerSkill", "doPerform() SubSkillParameters could not be created.");
                    return;
                }
                this.vum.xsu = sFGUID2;
                this.vum.njt = sFGUID3;
                this.vum.TargetPosition = sFVector3;
                this.vum.njz = SFSkillConstants$HitLocationTypes.NO_HIT;
                this.vum.Power = this.ioo();
                if (this.rcs.isy() instanceof cux) {
                    cux cux2 = (cux)this.rcs.isy();
                    if (cux2.bes() != null) {
                        cux2.bes().aaa(this.SkillType, this.vum.TargetResourceType, this.vum.TargetPosition);
                    }
                    if (bl) {
                        cux2.hgq().aaa(this, cux2.getGUID());
                    } else {
                        cux2.hgq().aaa(this, this.vum.hjo, this.vum.TargetObjectGUID, this.vum.TargetResourceType);
                    }
                }
                this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND, this.vum);
                this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_ANY_FOUND, this.vum);
                this.aad(this.vum);
                if (SFSkillConstants.bws(this.SkillType)) {
                    this.rcs.isy().biv(this.hjo);
                }
            }
        } else if (sFDurationSkillServer$PerformingStates == SFDurationSkillServer$PerformingStates.LAST_TIME) {
            this.arh(false);
        }
    }

    @Override
    public void amu(double d) {
        SFObject sFObject;
        boolean bl;
        this.corl = null;
        boolean bl2 = bl = rkj.cnjo && rkj.eyl(this.SkillType);
        if (this.vwm || d <= 0.0) {
            if (bl) {
                nhv.aav(2, "SFContainerSkill", "telegraph: NO (" + (String)(this.vwm ? "this is the SUB-skill, the parent carries the telegraph" : "the cast has no charge time (ChargingLength " + d + ") - there is no wind-up to warn during") + ") on '" + this.ioq() + "'");
            }
            return;
        }
        if (this.rcs == null || this.rcs.isy() == null) {
            if (bl) {
                nhv.aav(2, "SFContainerSkill", "telegraph: NO (no skill owner) on '" + this.ioq() + "'");
            }
            return;
        }
        if (!rkj.aaa(this.SkillType, this.rcs.isy().dpd(), this.rcs.isy().getGUID())) {
            return;
        }
        if (!this.ivp()) {
            if (bl) {
                nhv.aav(2, "SFContainerSkill", "telegraph: NO (the skill does not FIND a target, so there is no landing point to commit to yet) on '" + this.ioq() + "'");
            }
            return;
        }
        SFVector3 sFVector3 = this.vul.TargetPosition;
        if (sFVector3 == null && this.vul.TargetObjectGUID != null && this.MessageDelegator != null && this.MessageDelegator.kbw() != null && (sFObject = this.MessageDelegator.kbw().kbs().aad(this.vul.TargetObjectGUID)) instanceof SFPhysicalObject && ((SFPhysicalObject)sFObject).gdz() != null) {
            sFVector3 = ((SFPhysicalObject)sFObject).gdz().gav();
        }
        this.corm = d;
        if (sFVector3 != null) {
            this.aak(new SFVector3(sFVector3), d);
            return;
        }
        if (dlo.aah(this.rcs.isy(), this.SkillType) && this.xgu() > 0.0f) {
            this.xgr();
        } else if (bl) {
            nhv.aav(2, "SFContainerSkill", "telegraph: NO ('" + this.ioq() + "' - no AoE sphere on this caster, or no area sub-skill to size the ring with, so there is nothing to aim)");
        }
    }

    private void xgr() {
        this.ivg();
        this.corn = true;
    }

    private void xgs() {
        this.corn = false;
        if (this.imh() != null && this.imh().iub() != null) {
            this.imh().iub().cbf(this.SkillType);
        }
    }

    private void aak(SFVector3 sFVector3, double d) {
        float f = this.xgu();
        if (f <= 0.0f) {
            return;
        }
        if (rkj.aaa(this.MessageDelegator, this.getGUID(), sFVector3, f, d)) {
            this.corl = sFVector3;
        }
    }

    public final SFVector3 xgt() {
        return this.corl;
    }

    private float xgu() {
        djq[] djqArray = this.ivj();
        if (djqArray == null) {
            return 0.0f;
        }
        for (int i = 0; i < djqArray.length; ++i) {
            if (!(djqArray[i] instanceof dky)) continue;
            djq djq2 = djqArray[i];
            float f = this.vla();
            if (f <= 0.0f) {
                return 0.0f;
            }
            return djq2.akp(f);
        }
        return 0.0f;
    }

    protected void ivg() {
        dmo[] dmoArray;
        if (this.corn) {
            this.xgs();
        }
        dlo dlo2 = this.imh().iub();
        if (this.vul.xoo) {
            assert (this.vul.nev != null);
            assert (this.vul.nex != null);
            dlo2.aaa(this, this.xgr, this.vul.nev, this.vul.nex, true, this.vul);
        } else {
            dmoArray = this.rcs.isy().gdz().gav();
            nir nir2 = this.rcs.isy().gdz().gax();
            dlo2.aaa(this, this.xgr, (SFVector3)dmoArray, nir2, false, this.vul);
        }
        if (this.aae(SFSkillConstants$SkillPartTypes.SKILLPART_PERFORMING) != null) {
            int n;
            dmoArray = this.iur();
            if (dmoArray != null) {
                n = dmoArray.length;
                for (int i = 0; i < n; ++i) {
                    if (!(dmoArray[i] instanceof dlz)) continue;
                    dlo2.aaa((dlz)((Object)dmoArray[i]));
                }
            }
            if (this.vui != null) {
                n = this.vui.length;
                for (int i = 0; i < n; ++i) {
                    if (!(this.vui[i] instanceof dlz)) continue;
                    dlo2.aaa((dlz)((Object)this.vui[i]));
                }
            }
        }
    }

    protected final float ivm() {
        if (this.xgs <= 0) {
            nhv.aav(5, "SFContainerSkill", "getDefaultWeaponDamageModifier() SessionIDForSkillFunction is not set for skill '" + this.ioq() + "'");
            return 0.0f;
        }
        doj doj2 = this.rcs.isy().bit(this.xgs);
        if (doj2 == null) {
            nhv.aav(5, "SFContainerSkill", "getDefaultWeaponDamageModifier() No weaponinfocache mapped to sessionID " + this.hjo + " for skill '" + this.ioq() + "'");
            return 0.0f;
        }
        return doj2.xur;
    }

    protected final SFGUID[] ivn() {
        assert (this.rcs.isy().gvu());
        if (SFDarkfallConfig.sah()) {
            SFGUID sFGUID = this.rcs.isy().gdz().getGUID();
            if (SFDarkfallConfig.bpkz) {
                SFGUID[] sFGUIDArray = new SFGUID[]{this.rcs.isy().gdz().gau(), net.acu(sFGUID, this.imh().axt()), net.acu(sFGUID, 7000)};
                return sFGUIDArray;
            }
            SFGUID[] sFGUIDArray = new SFGUID[]{this.rcs.isy().gdz().gau(), net.acu(sFGUID, this.imh().axt())};
            return sFGUIDArray;
        }
        SFGUID[] sFGUIDArray = new SFGUID[]{this.rcs.isy().gdz().gau()};
        return sFGUIDArray;
    }

    @Override
    public final void iri() {
        this.arh(true);
    }

    @Override
    public void ing() {
        boolean bl = this.rcs.isy().hah().goy().fnf();
        this.arh(!bl);
        super.ing();
    }

    protected void iuv() {
    }

    protected boolean iuw() {
        return false;
    }

    protected boolean cao(int n) {
        return true;
    }

    @Override
    public void imm() {
        super.imm();
        this.xgt = false;
        this.xgu = false;
        this.xgv = false;
        this.xgw = false;
    }

    private dnq aab(int n, SFGUID sFGUID, SFVector3 sFVector3, int n2) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFVector3 != null);
        assert (n2 > 0);
        this.xgs = n;
        dnq dnq2 = new dnq();
        dnq2.hjo = n;
        dnq2.TargetObjectGUID = sFGUID;
        dnq2.TargetPosition = sFVector3;
        dnq2.TargetResourceType = n2;
        dnq2.xsx = this.rcs.isy().gwg();
        dnq2.xta = this.ils();
        if (this.rcs.isy().dph() && this.rcs.isy().has() instanceof SFSessionObjectPlayer) {
            Object object;
            aiq aiq2 = this.rcs.isz().bes();
            if (aiq2 != null) {
                object = aiq2.auz();
                if (object != null) {
                    dnq2.pey = object;
                }
                dnq2.xsz = aiq2.azj();
            }
            if ((object = (SFSessionObjectPlayer)this.rcs.isy().has()) != null) {
                dnq2.egp = ((SFSessionObjectPlayer)object).bfa();
                dnq2.hjn = ((SFSessionObjectPlayer)object).bes().azx().isAdmin();
            }
            if (this.rcs.isy().ham()) {
                dnq2.lgd = SFDarkfallConstants$PvpFlag.red.ordinal();
                dnq2.CauseObjectLawful = false;
                dnq2.CauseObjectRaceAlliance = SFRaceAlliance.UNKNOWN.ordinal();
                dnq2.CauseObjectAlignmentSuspicious = false;
            } else if (this.rcs.isy().gvz() != null) {
                dnq2.lgd = this.rcs.isy().gvz().adj(11104);
                if (aiq2 != null) {
                    dnq2.CauseObjectLawful = aiq2.isLawful();
                    dnq2.CauseObjectRaceAlliance = aiq2.bbc().ordinal();
                    dnq2.CauseObjectAlignmentSuspicious = aiq2.ayv();
                    dnq2.CauseObjectDuelData = aiq2.bbf();
                }
            }
        }
        dnq2.cljz = this.wfw();
        this.aac(dnq2);
        this.xgs = 0;
        return dnq2;
    }

    private float aex(int n, int n2) {
        assert (n > 0);
        doj doj2 = this.rcs.isy().bit(this.xgs);
        if (doj2 == null) {
            nhv.aav(5, "SFContainerSkill", "getEnchantmentMagnitudeModifier() No weaponinfocache mapped to sessionID " + this.hjo + " for skill '" + this.ioq() + "'");
            return 0.0f;
        }
        if (SFResourceConstants.brh(doj2.gdu)) {
            return doj2.cbt(n2);
        }
        return 0.0f;
    }

    private void aab(dog dog2) {
        assert (!this.vwm);
        assert (this.vum != null);
        assert (this.xgr != null);
        assert (dog2.dho != null);
        assert (dog2.ResourceType >= 0);
        assert (dog2.nev != null);
        assert (dog2.njz != null);
        aiq aiq2 = this.rcs.isy().bes();
        if (aiq2 != null) {
            aiq2.aaa(this.SkillType, dog2.ResourceType, dog2.nev);
            this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
        }
        if (dog2.nla != null) {
            this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_PHYSICALOBJECT_FOUND, this.vum);
            this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_ANY_FOUND, this.vum);
            if (this.iuw()) {
                this.iuv();
            } else {
                this.aad(this.vum);
            }
        } else {
            this.aaa(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_ANY_FOUND, this.vum);
        }
    }

    private void ivo() {
        assert (!this.vwm);
        assert (this.vum == null);
        assert (this.xgr != null);
        this.aab(SFSkillConstants$SkillPartTypes.SKILLPART_TARGETOBJECT_NOT_FOUND);
    }

    private boolean ivp() {
        return this.xgr != null && !(this.xgr instanceof doe);
    }

    private boolean bbj(int n) {
        assert (this.xgr != null);
        assert (this.xgr.hfj > 0);
        dnw dnw2 = dho.byu(this.xgr.hfj);
        if (dnw2 == null) {
            nhv.aav(5, "SFContainerSkill", "isValidTarget() Could not find targetgroup " + this.xgr.hfj);
            return false;
        }
        return dnw2.cbr(n) || dlq.afc(this.rcs.isy().getResourceType(), n);
    }

    protected final void aad(dnq dnq2) {
        aiq aiq2;
        assert (this.xgq != null);
        if (dnq2 == null) {
            nhv.aav(5, "SFContainerSkill", "startSubSkills() SubSkillParameters is null.");
            return;
        }
        int n = 0;
        int n2 = this.xgq.length;
        for (int i = 0; i < n2; ++i) {
            if (!this.cao(this.xgq[i].aod())) continue;
            if (this.xgq[i] instanceof dle) {
                dle dle2 = (dle)this.xgq[i];
                float f = this.bwi(dle2.ivx());
                if (f <= 0.0f && f != -2.0f && f != -3.0f) {
                    nhv.aav(5, "SFContainerSkill", "startSubSkills() Computed duration is invalid for subskill '" + this.xgq[i].ioq() + "'");
                    continue;
                }
                dnq2.Duration = f;
            } else {
                dnq2.Duration = 0.0f;
            }
            int n3 = this.xgq[i].cha();
            if (n3 > 0) {
                if (n > 0) {
                    if (n != n3) {
                        // empty if block
                    }
                } else {
                    n = n3;
                }
            }
            if (dnq2.TargetObjectGUID != null) {
                if (dnq2.njz == null) {
                    dnq2.njz = SFSkillConstants$HitLocationTypes.HIT_IN_THE_FRONT;
                    nhv.aav(5, "SFContainerSkill", "startSubSkills() HitLocationType is null for skill '" + this.ioq() + "'");
                    assert (false) : "Notify Lars Erik about this assert!";
                }
                if (this.inq()) {
                    this.xgq[i].aaa(dnq2);
                    continue;
                }
                this.xgq[i].aab(dnq2);
                continue;
            }
            nhv.aav(5, "SFContainerSkill", "startSubSkills() No targetobject provided in skill '" + this.ioq() + "'");
            return;
        }
        if (SFSkillConstants.bws(this.SkillType) && SFSkillConstants.bxg(this.SkillType)) {
            this.imh().itz().aab(this.SkillType, dnq2, n);
        }
        if (this.cap(dnq2.hjo)) {
            if (SFSkillConstants.bws(this.SkillType) && SFSkillConstants.bwt(this.SkillType)) {
                this.imh().itz().aaa(this.SkillType, dnq2, n);
            }
            this.aaa(n, dnq2);
        }
        if (this.rcs.isy() instanceof cux && (aiq2 = ((cux)this.rcs.isy()).bes()) != null) {
            aiq2.vin().aaa(this.imh().itz(), n, dnq2);
        }
        if (this.inq()) {
            this.xgu = true;
        }
    }

    private boolean cap(int n) {
        doj doj2 = this.rcs.isy().bit(n);
        return doj2 != null && doj2.xux != null;
    }

    private void ivq() {
        this.xgx = 0;
        this.xgy = 0;
        this.xgz = 0;
        this.xha = 0;
        this.xhb = 0;
        this.xhc = 0;
    }

    private void aaa(int n, dnq dnq2) {
        int n2;
        if (this.rcs.isy() == null) {
            return;
        }
        if (!this.rcs.isy().dph()) {
            return;
        }
        if (this.rcs.isy().gvz() == null) {
            return;
        }
        doj doj2 = this.rcs.isy().bit(dnq2.hjo);
        if (doj2 != null && doj2.xux != null && (n2 = doj2.xux.aod()) != SFSkillConstants.vxn && n2 != SFSkillConstants.vxo && n2 != SFSkillConstants.vxp && n2 != SFSkillConstants.vxq && n2 != SFSkillConstants.vxr && n2 != SFSkillConstants.vxs) {
            this.imh().itz().aaa(n2, doj2.xux.aoe(), doj2.xux.kee(), false, n, dnq2);
            return;
        }
        afq afq2 = this.rcs.isy().gvz();
        if (!afq2.ans().app()) {
            this.ivq();
            return;
        }
        doj doj3 = this.rcs.isy().bit(dnq2.hjo);
        if (doj3 == null) {
            return;
        }
        if (kps.adz(this.SkillType, SFSkillConstants.vze)) {
            if (afq2.ans().aew(3073)) {
                if (doj3.xux != null && doj3.xux.aod() == SFSkillConstants.vxn) {
                    this.imh().itz().aaa(SFSkillConstants.vxe, 5, 1.0f, false, n, dnq2);
                    ++this.xhc;
                    if (this.xhc >= 4) {
                        this.imh().itz().aaa(SFSkillConstants.vwz, 5, 1.0f, false, n, dnq2);
                        this.xhc = 0;
                    }
                } else {
                    this.xhc = 0;
                }
            }
        } else if (kps.adz(this.SkillType, SFSkillConstants.wap)) {
            if (afq2.ans().aew(3075)) {
                if (doj3.xux != null && doj3.xux.aod() == SFSkillConstants.vxo) {
                    this.imh().itz().aaa(SFSkillConstants.vxb, 5, 1.0f, false, n, dnq2);
                    ++this.xgy;
                    if (this.xgy >= 4) {
                        this.xgy = 0;
                        this.imh().itz().aaa(SFSkillConstants.vxg, 5, 1.0f, false, n, dnq2);
                    }
                } else {
                    this.xgy = 0;
                }
            } else {
                this.xgy = 0;
            }
            if (afq2.ans().aew(3077)) {
                if (doj3.xux != null && doj3.xux.aod() == SFSkillConstants.vxp) {
                    this.imh().itz().aaa(SFSkillConstants.vxd, 5, 1.0f, false, n, dnq2);
                    ++this.xgz;
                    if (this.xgz >= 4) {
                        this.xgz = 0;
                        this.imh().itz().aaa(SFSkillConstants.vxm, 5, 1.0f, false, n, dnq2);
                    }
                } else {
                    this.xgz = 0;
                }
            } else {
                this.xgz = 0;
            }
            if (afq2.ans().aew(3076)) {
                if (doj3.xux != null && doj3.xux.aod() == SFSkillConstants.vxq) {
                    this.imh().itz().aaa(SFSkillConstants.vwx, 5, 1.0f, false, n, dnq2);
                    ++this.xha;
                    if (this.xha >= 4) {
                        this.xha = 0;
                        this.imh().itz().aaa(SFSkillConstants.vxc, 3, 1.0f, false, n, dnq2);
                    }
                } else {
                    this.xha = 0;
                }
            } else {
                this.xha = 0;
            }
            if (afq2.ans().aew(3074)) {
                if (doj3.xux != null && doj3.xux.aod() == SFSkillConstants.vxr) {
                    this.imh().itz().aaa(SFSkillConstants.vww, 5, 1.0f, false, n, dnq2);
                    ++this.xgx;
                    if (this.xgx >= 4) {
                        this.xgx = 0;
                        this.imh().itz().aaa(SFSkillConstants.vwy, 5, 1.0f, false, n, dnq2);
                    }
                } else {
                    this.xgx = 0;
                }
            } else {
                this.xgx = 0;
            }
            if (afq2.ans().aew(3078)) {
                if (doj3.xux != null && doj3.xux.aod() == SFSkillConstants.vxs) {
                    this.imh().itz().aaa(SFSkillConstants.vxf, 5, 1.0f, false, n, dnq2);
                    ++this.xhb;
                    if (this.xhb >= 4) {
                        this.xhb = 0;
                        this.imh().itz().aaa(SFSkillConstants.vxa, 5, 1.0f, false, n, dnq2);
                    }
                } else {
                    this.xhb = 0;
                }
            }
        }
    }

    private void arh(boolean bl) {
        assert (this.xgq != null);
        if (this.xgu) {
            int n = this.xgq.length;
            for (int i = 0; i < n; ++i) {
                this.xgq[i].aqy(bl);
            }
        }
    }

    protected final cku ivr() {
        int n = this.ivs();
        if (n <= 0) {
            nhv.aav(5, "SFContainerSkill", "getMissileInfo() MissileResourceType is invalid.");
            return null;
        }
        ckv ckv2 = new ckv(this.SkillType, n);
        return (cku)SFGamelogicInfo.sch().get(ckv2);
    }

    private int ivs() {
        if (this.vui == null) {
            nhv.aav(5, "SFContainerSkill", "findMissileResourceType() No constraints defined for skill '" + this.ioq() + "'");
            return -1;
        }
        int n = this.vui.length;
        for (int i = 0; i < n; ++i) {
            aym aym2;
            if (!(this.vui[i] instanceof aym) || (aym2 = (aym)this.vui[i]).cgi() == null) continue;
            cey cey2 = aym2.cgi();
            if (ResourceTree.adz(cey2.getResourceType(), SFResourceConstants.uiz)) {
                assert (cey2.fqw() != null);
                assert (cey2.fqw().length == 1);
                return cey2.fqw()[0].ResourceType;
            }
            if (!ResourceTree.adz(cey2.getResourceType(), SFResourceConstants.ugw)) continue;
            assert (cey2.fqw() != null);
            assert (cey2.fqw().length == 1);
            return cey2.fqw()[0].ResourceType;
        }
        nhv.aav(5, "SFContainerSkill", "findMissileResourceType() Could not find ammunition resourcetype for skill '" + this.ioq() + "'");
        return -1;
    }
}

