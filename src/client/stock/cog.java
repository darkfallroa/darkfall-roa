// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.physicalobject.useableobject.SFGunTank;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public abstract class cog
extends cnx {
    protected final cuu qkz;
    protected cmg qla = null;
    private static SFListItemTree kps = SFGamelogicInfo.sbz();

    public cog(cuu cuu2) {
        this.qkz = cuu2;
    }

    public final cuu gpr() {
        return this.qkz;
    }

    @Override
    public final clz gme() {
        return this.qla;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.MessageDelegator.aoi(this.qla.getGUID());
    }

    public void doTick(SFGameTime sFGameTime) {
        assert (this.qkz != null);
        this.qla.bgf();
    }

    public final cmg gps() {
        return this.qla;
    }

    @Override
    public final SFPhysicalObject gmj() {
        return this.qkz;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.qla = new cmg(this);
        this.qla.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.qla);
    }

    @Override
    public final boolean ano() {
        return this.qkz.gvu();
    }

    @Override
    public void aaa(cnw cnw2, boolean bl) {
        this.qla.glb();
        this.qkz.aab(cnw2, bl);
    }

    @Override
    public final void aaa(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        double d = (double)sFVector33.x + 1.5707963267948966;
        double d2 = d / Math.PI;
        d2 = 1.0 - d2;
        ((SFAnimatedMeshObjectClient)this.qkz.gdz()).aeg(d2);
        if (sFVector3 != null && sFVector3.y != 0.0f) {
            nir nir2 = new nir(0.0f, sFVector33.y + (float)Math.PI, 0.0f);
            this.qkz.gdz().aag(nir2);
            if (this.qjj.goy().gnl() == 1) {
                // empty if block
            }
        }
    }

    @Override
    public final void aaa(int n, boolean[] blArray) {
        if (n <= 0) {
            return;
        }
        if (blArray == null) {
            return;
        }
        boolean bl = false;
        int n2 = blArray.length;
        for (int i = 0; i < n2; ++i) {
            if (!blArray[i]) continue;
            bl = true;
            break;
        }
        if (!bl) {
            return;
        }
        assert (this.qjl.length == blArray.length);
        if (this.qjm != n) {
            cux cux2;
            this.qjm = n;
            this.aad(blArray);
            if (this.ano() && (this.qjm == SFSkillConstants.vyk || this.qjm == SFSkillConstants.vyz) && this.qkz instanceof cux && (cux2 = (cux)this.qkz).bes() != null && cux2.bes().axi() != null && cux2.bes().axi().gdz() != null) {
                cux2.bes().aaa(this.qjm, SFResourceConstants.ucs, cux2.bes().axi().gdz().gav());
            }
            if (this.goy().dpb()) {
                if (!this.ano()) {
                    if (this.qkz.hfm().hdq()) {
                        cya cya2 = (cya)this.qkz.hfm().dtp();
                        cya2.hpm().aaa(n, blArray);
                    } else if (this.qkz.hfm().hds()) {
                        SFGunTank sFGunTank = (SFGunTank)this.qkz.hfm().dtp();
                        sFGunTank.hsb().aaa(n, blArray);
                    }
                }
            } else {
                if (this.goy().goe() && !this.ano()) {
                    cyp cyp2 = (cyp)this.qkz.hfm().dtp();
                    cyp2.hsr().aaa(n, blArray);
                }
                this.aab(SFObjectStateConstants$EventTypes.EVENT_MOVEMENTSKILL_STARTED);
            }
        }
    }

    @Override
    public final void bfn(int n) {
        if (n <= 0) {
            return;
        }
        if (this.qjm == n) {
            this.qjm = 0;
            this.aad(new boolean[6]);
            if (this.goy().dpb()) {
                if (!this.ano()) {
                    if (this.qkz.hfm().hdq()) {
                        cya cya2 = (cya)this.qkz.hfm().dtp();
                        cya2.hpm().bfn(n);
                    } else if (this.qkz.hfm().hds()) {
                        SFGunTank sFGunTank = (SFGunTank)this.qkz.hfm().dtp();
                        sFGunTank.hsb().bfn(n);
                    }
                }
            } else if (this.goy().goe()) {
                if (!this.ano()) {
                    cyp cyp2 = (cyp)this.qkz.hfm().dtp();
                    cyp2.hsr().bfn(n);
                }
            } else {
                this.aab(SFObjectStateConstants$EventTypes.EVENT_MOVEMENTSKILL_STOPPED);
            }
        }
    }

    @Override
    protected void aaa(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, coa coa2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case HANDLE_OBJECT_STOPPED_MOVING: {
                this.qla.glb();
                break;
            }
            case HANDLE_FLYINGMODE_CHANGED: {
                this.aaa(coa2);
                break;
            }
            case HANDLE_LEANINGMODE_CHANGED: {
                break;
            }
            case HANDLE_LIFEMODE_CHANGED: {
                this.adb(coa2.qjs, coa2.qjt);
                break;
            }
            case HANDLE_POSTUREMODE_CHANGED: {
                this.aac(coa2);
                break;
            }
            case HANDLE_WEAPONMODE_CHANGED: {
                this.aad(coa2);
                break;
            }
            case START_FLYING_ANIMATION: {
                this.aae(coa2);
                break;
            }
            case STOP_CLIMBING: {
                if (this.ano()) break;
                this.aaf(coa2);
                break;
            }
            case STOP_CURRENT_MOVEMENTSKILL: {
                this.aab(coa2);
                break;
            }
            default: {
                super.aaa(sFObjectStateConstants$OperationTypes, coa2);
            }
        }
    }

    protected abstract void aaa(coa var1);

    private void aac(coa coa2) {
        if (coa2.qjs == 1 || coa2.qjs == 4) {
            if (this.ano()) {
                this.qkz.had().itj();
            } else {
                ((cuv)this.qkz).hfx().hhh();
            }
        }
        switch (coa2.qjt) {
            case 1: {
                if (this.ano()) {
                    cdx cdx2 = (cdx)this.qkz.hag().fgb();
                    cdx2.fpv();
                    break;
                }
                if (this.qkz.hfm().hdr()) {
                    dhs dhs2 = (dhs)this.qkz.had().bzj(SFSkillConstants.wgx);
                    if (this.qkz.hfm().dtp().getResourceType() == SFResourceConstants.uwg) {
                        dhs2 = (dhs)this.qkz.had().bzj(SFSkillConstants.wgy);
                    }
                    if (dhs2 == null) {
                        return;
                    }
                    ((cuv)this.qkz).aab(dhs2);
                    break;
                }
                if (this.qkz.hfm().hds()) {
                    dhs dhs3 = (dhs)this.qkz.had().bzj(SFSkillConstants.wgx);
                    if (dhs3 == null) {
                        return;
                    }
                    ((cuv)this.qkz).aab(dhs3);
                    break;
                }
                if (!this.qkz.hfm().hdq()) break;
                dhs dhs4 = (dhs)this.qkz.had().bzj(SFSkillConstants.wgu);
                if (dhs4 == null) {
                    return;
                }
                ((cuv)this.qkz).aab(dhs4);
                break;
            }
            case 2: {
                if (this.ano()) break;
                this.qkz.haq().bil(5);
                break;
            }
            case 3: {
                break;
            }
            case 4: {
                if (this.ano()) {
                    cdx cdx3 = (cdx)this.qkz.hag().fgb();
                    cdx3.fpv();
                    break;
                }
                if (!this.goy().dca()) break;
                cod cod2 = this.gmk().gpk();
                cod2.qkh = true;
                cod2.qkj = true;
                this.aab(cod2);
                break;
            }
            case 5: {
                break;
            }
            case 6: {
                if (this.ano()) break;
                switch (coa2.qjs) {
                    case 1: {
                        this.qkz.haq().bil(1);
                        break;
                    }
                    case 4: {
                        this.qkz.haq().bil(1);
                        break;
                    }
                    case 7: {
                        this.qkz.haq().bil(1);
                    }
                }
                break;
            }
            case 7: {
                if (this.ano()) break;
                this.qkz.haq().bil(3);
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerStateManager", "handlePostureModeChanged() Invalid posturemode provided: '" + SFObjectStateConstants.bgc(coa2.qjt) + "'");
                assert (false);
                return;
            }
        }
        this.qkz.hap().bik(coa2.qjt);
        if (!this.ano()) {
            this.aah(coa2.hdp, coa2.qjs, coa2.qjt);
            if (coa2.qjs == 1 || coa2.qjs == 4) {
                this.aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STRAIGHTENED);
            }
        }
    }

    private void aad(coa coa2) {
        assert (coa2.hdp == 7);
        this.gps().anj(coa2.qjs, coa2.qjt);
        switch (coa2.qjt) {
            case 2: 
            case 3: 
            case 4: {
                this.qla.glk();
                break;
            }
            case 1: {
                switch (coa2.qjs) {
                    case 2: 
                    case 3: 
                    case 4: {
                        this.qla.gly();
                    }
                }
            }
        }
    }

    private void aae(coa coa2) {
        assert (coa2.hdp == 1);
        cnw cnw2 = this.qjj.goy();
        if (!cnw2.fnf()) {
            return;
        }
        if (!this.ano() && this.qkz.hat()) {
            if (coa2.qjt == 3) {
                this.qkz.hav();
            }
            return;
        }
        switch (coa2.qjt) {
            case 1: {
                if (cnw2.goe()) break;
                this.qla.bff(589905);
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                switch (coa2.qjs) {
                    case 1: 
                    case 2: 
                    case 5: {
                        if (cnw2.goe()) break;
                        this.qla.bff(590123);
                    }
                }
                break;
            }
            case 4: {
                break;
            }
            case 5: {
                if (cnw2.goe()) {
                    this.qla.bff(262383);
                    break;
                }
                this.qla.bff(590134);
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerStateManager", "startFlyingAnimation() Invalid flyingmode found: " + coa2.qjt);
                return;
            }
        }
    }

    private void aaf(coa coa2) {
        assert (!this.ano());
        switch (coa2.qjt) {
            case 3: 
            case 6: {
                this.qkz.haq().bil(1);
                break;
            }
            case 7: {
                this.qkz.haq().bil(3);
            }
        }
    }

    protected final void aah(int n, int n2, int n3) {
        assert (!this.ano());
        assert (n > 0);
        assert (n2 > 0);
        assert (n3 > 0);
        cuv cuv2 = (cuv)this.qkz;
        if (!cuv2.hal()) {
            return;
        }
        assert (cuv2.hfy() != null);
        switch (n) {
            case 1: {
                cuv2.hfy().bjo(n3);
                break;
            }
            case 5: {
                if (this.goy().dpb() || this.goy().goe()) {
                    cuc cuc2 = (cuc)this.qkz.hap();
                    cuv2.hfy().aab(n2, n3, cuc2.hdn(), cuc2.hdv());
                    break;
                }
                cuv2.hfy().aab(n2, n3, null, 0);
                break;
            }
            case 6: {
                cuv2.hfy().adk(n2, n3);
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerStateManager", "notifyObjectStateListener() Invalid modetype provided: " + n);
                assert (false);
                return;
            }
        }
    }

    private void adb(int n, int n2) {
        this.gps().ezc(n2);
        block0 : switch (n2) {
            case 1: {
                if (n == 2) {
                    if (this.qkz.gdz() == null) {
                        return;
                    }
                    this.qla.bff(196686);
                    this.qkz.hfr();
                } else if (n == 4) {
                    this.gmn();
                    this.qkz.hfq();
                }
                this.qkz.hap().bij(n2);
                break;
            }
            case 2: {
                if (this.qkz.gdz() == null) {
                    return;
                }
                if (this.qkz.gvx().acs(SFSpecialEffectConstants.ycy)) {
                    this.qkz.aai(SFSpecialEffectConstants.ycy, this.qkz.gdz().gaw());
                } else if (this.qkz.gvx().acs(SFSpecialEffectConstants.ycz)) {
                    this.qkz.aai(SFSpecialEffectConstants.ycz, this.qkz.gdz().gaw());
                } else {
                    this.qkz.aai(SFSpecialEffectConstants.cci(this.qkz.getResourceType()), this.qkz.gdz().gaw());
                }
                this.qla.bff(1442063);
                this.qkz.hfo();
                this.qkz.hap().bij(n2);
                if (this.qjj.goy().gni() != 3) break;
                this.qla.glc();
                break;
            }
            case 3: {
                if (n == 1) {
                    this.qla.bff(1442110);
                    this.qkz.aov(true);
                    break;
                }
                this.qla.bff(1442189);
                this.qkz.aov(false);
                break;
            }
            case 4: {
                switch (n) {
                    case 2: {
                        this.qkz.hfn();
                        break;
                    }
                    case 3: {
                        this.qkz.hfn();
                        if (!this.ano()) break block0;
                        this.gna();
                        break;
                    }
                }
                break;
            }
            case 5: {
                this.qjj.goy().anr(false);
                this.qkz.hfp();
                break;
            }
            case 6: {
                break;
            }
            default: {
                return;
            }
        }
    }

    private void bfm(int n) {
        if (n == SFSkillConstants.vyz) {
            n = SFSkillConstants.vyx;
        }
        this.qkz.had().aaa(n, (grj)null);
    }

    private void aab(coa coa2) {
        cnw cnw2 = this.goy();
        block0 : switch (cnw2.gnm()) {
            case 1: 
            case 2: {
                break;
            }
            case 3: {
                switch (coa2.qjs) {
                    case 2: {
                        this.bfm(SFSkillConstants.vyk);
                        break block0;
                    }
                    case 3: {
                        this.bfm(SFSkillConstants.vyx);
                        break block0;
                    }
                }
                return;
            }
            case 4: {
                switch (coa2.qjs) {
                    case 2: {
                        this.bfm(SFSkillConstants.vyw);
                        break block0;
                    }
                    case 3: {
                        this.bfm(SFSkillConstants.vyu);
                        break block0;
                    }
                    case 4: {
                        this.bfm(SFSkillConstants.vyu);
                        break block0;
                    }
                }
                return;
            }
            case 6: {
                switch (coa2.qjs) {
                    case 2: {
                        this.bfm(SFSkillConstants.vzc);
                        break block0;
                    }
                    case 3: {
                        this.bfm(SFSkillConstants.vyx);
                        break block0;
                    }
                    case 4: {
                        this.bfm(SFSkillConstants.vyz);
                        break block0;
                    }
                }
                return;
            }
            case 7: {
                break;
            }
            default: {
                return;
            }
        }
    }
}

