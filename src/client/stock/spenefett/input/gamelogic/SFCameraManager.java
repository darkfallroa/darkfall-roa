// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.gamelogic;

import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.input.gamelogic.SFCameraManager$CameraControllerTypes;
import spenefett.input.gamelogic.SFCameraManager$ControllerStates;
import spenefett.input.gamelogic.SFGamelogicActionHandler;
import spenefett.input.gamelogic.camera.SFDirectorCamera;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFCameraManager
extends cgf
implements cgj,
rbp {
    private static final boolean bdwk = false;
    private SFCameraManager$ControllerStates bdwl = SFCameraManager$ControllerStates.NOT_CREATED;
    private final lnm bdwm = new lnm();
    private final lnm bdwn = new lnm();
    private dpv rha = null;
    private SFGamelogicActionHandler pcz = null;
    private SFGUID bdwo = null;
    private SFGUID bdwp = null;
    private boolean bdwq = false;
    private boolean bdwr = false;
    private boolean bdws = true;
    private boolean bdwt = true;
    private boolean bdwu = false;
    private final SFClientStateInfo bdwv = SFClientStateInfo.kaj();
    private boolean cxdy = false;
    private lno bdww = null;
    private SFVector3 bdwx = null;
    private nir bdwy = null;
    private final SFDirectorCamera ckwr = new SFDirectorCamera(this);
    private static final float bdwz = 0.3f;
    private static final float bdxa = 0.5f;
    private static final float bdxb = 3.5f;

    public void aaa(SFGamelogicActionHandler sFGamelogicActionHandler) {
        this.pcz = sFGamelogicActionHandler;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.bdww != null) {
            this.MessageDelegator.aoi(this.bdww.getGUID());
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        boolean bl;
        if (this.ckwr.isEnabled()) {
            this.ckwr.beu((float)sFGameTime.FrameTime);
        }
        if (this.bdwv.xfg() != this.cxdy) {
            this.cxdy = this.bdwv.xfg();
            this.yra();
        }
        if (this.bdwn.rjq == 0) {
            if (this.bdwu && this.bdwl != SFCameraManager$ControllerStates.NOT_CREATED) {
                this.bhz(true);
            }
            return;
        }
        if ((this.bdwn.rjq & 4) > 0) {
            assert (this.bdwn.afuq != null);
            if (this.ckwr.isEnabled()) {
                this.ckwr.wdn();
            }
            if (this.bdwl != SFCameraManager$ControllerStates.NOT_CREATED) {
                this.qid();
            }
            if (this.bdwr) {
                this.qif();
            }
            SFCameraManager$CameraControllerTypes sFCameraManager$CameraControllerTypes = this.bdwm.afuq;
            SFCameraManager$CameraControllerTypes sFCameraManager$CameraControllerTypes2 = this.bdwn.afuq;
            switch (sFCameraManager$CameraControllerTypes2.ordinal()) {
                case 0: 
                case 2: 
                case 3: 
                case 5: 
                case 6: 
                case 7: 
                case 9: {
                    cuv cuv2 = this.pcz.qis().qje();
                    if (cuv2.gdz() == null) break;
                    nir nir2 = cuv2.gdz().gax();
                    this.acg(nir2);
                    break;
                }
                case 11: 
                case 12: {
                    cuv cuv2 = this.pcz.qis().qje();
                    if (cuv2.gdz() == null || this.rha == null) break;
                    nir nir3 = this.rha.getRotation();
                    SFVector3 sFVector3 = nir3.shq();
                    sFVector3.y += (float)Math.PI;
                    sFVector3.y = 0.0f;
                    nir3 = new nir(nir3);
                    SFVector3 sFVector32 = nir3.shq();
                    this.acg(nir3);
                    break;
                }
            }
            boolean bl2 = true;
            if (sFCameraManager$CameraControllerTypes != null) {
                switch (sFCameraManager$CameraControllerTypes.ordinal()) {
                    case 1: 
                    case 4: 
                    case 8: 
                    case 10: {
                        bl2 = false;
                    }
                }
            }
            if (sFCameraManager$CameraControllerTypes2 == SFCameraManager$CameraControllerTypes.BARBER_CAM || sFCameraManager$CameraControllerTypes2 == SFCameraManager$CameraControllerTypes.DYE_CAM) {
                bl2 = false;
            }
            this.bdwm.afuq = this.bdwn.afuq;
            this.bdwv.aac(this.bdwm.afuq);
            this.bhx(bl2);
            if ((this.bdwn.rjq & 1) > 0) {
                this.bhy(true);
            }
            if ((this.bdwn.rjq & 2) > 0) {
                assert (this.bdwn.gsp != null);
                assert (this.bdwn.gsp.length == 1);
                this.ble(this.bdwn.gsp[0]);
            }
            if ((this.bdwn.rjq & 8) > 0) {
                this.bhy(false);
            }
            if ((this.bdwn.rjq & 0x20) > 0 && this.bdwm.afuq == SFCameraManager$CameraControllerTypes.FIRST_PERSON) {
                this.bhz(this.bdwn.bdxl);
            }
        } else if ((this.bdwn.rjq & 0x10) > 0) {
            if (this.bdwl != SFCameraManager$ControllerStates.NOT_CREATED) {
                this.qid();
            }
            if (this.bdwr) {
                this.qif();
            }
            this.abm(this.bdwo, true);
        } else if ((this.bdwn.rjq & 0x20) > 0) {
            if (this.bdwl != SFCameraManager$ControllerStates.NOT_CREATED) {
                this.bhz(this.bdwn.bdxl);
            }
        } else {
            nhv.aav(5, "SFCameraManager", "doTick() ManagerInfoNew.OperationType=" + this.bdwn.rjq);
            assert (false);
        }
        boolean bl3 = bl = this.qhz() == 7;
        if (this.bdwm.afuq == SFCameraManager$CameraControllerTypes.FIRST_PERSON) {
            if ((this.bdwn.rjq & 0x20) > 0) {
                this.bdwu = this.bdwn.bdxl;
            } else if (bl) {
                this.bdwu = false;
            } else if (this.pcz.qit().beap) {
                this.bdwu = true;
            }
        } else if (this.bdwm.afuq == SFCameraManager$CameraControllerTypes.THIRD_PERSON) {
            if ((this.bdwn.rjq & 0x20) > 0) {
                this.bdwu = this.bdwn.bdxl;
            } else if (bl) {
                this.bdwu = false;
            } else if (this.pcz.qit().beap) {
                this.bdwu = true;
            }
        } else {
            this.bdwu = false;
        }
        this.bdwn.reset();
    }

    public boolean qhs() {
        return this.bdwm.afuq == SFCameraManager$CameraControllerTypes.THIRD_PERSON;
    }

    public void qht() {
        assert (this.rha == null);
        assert (this.bdwl == SFCameraManager$ControllerStates.NOT_CREATED);
        this.rha = (dpv)this.MessageDelegator.aad(net.bbr);
        if (this.rha == null) {
            nhv.aav(5, "SFCameraManager", "notifyCameraObjectCreated() Could not find cameraobject.");
            assert (false);
            return;
        }
        this.bdww = new lno();
        this.bdww.setGUID(this.MessageDelegator.kbu());
        this.bdww.aab(this.rha);
        this.MessageDelegator.aaa(this.bdww);
        if (this.bdws) {
            this.aaa(SFCameraManager$CameraControllerTypes.THIRD_PERSON);
        } else {
            this.aaa(SFCameraManager$CameraControllerTypes.FIRST_PERSON);
        }
    }

    public void abp(float f, float f2) {
        if (this.rha == null) {
            return;
        }
        assert (f >= 0.0f);
        assert (f2 >= 0.0f);
        mhe mhe2 = (mhe)this.MessageDelegator.aae(2056);
        mhe2.dpk(64);
        mhe2.blu(this.GUID);
        mhe2.bgk(this.rha.getGUID());
        mhe2.aak(net.bpbi);
        mhe2.ahm(this.bdwo);
        this.MessageDelegator.aaa(mhe2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12294: {
                this.aaa((get)sFMessageBase);
                break;
            }
            case 2052: {
                this.aaa((eqr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 768: {
                this.aab((mrb)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void acw(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (!this.bdwq);
        this.bdwn.rjq |= 0x10;
        this.bdwo = sFGUID;
        this.bdwp = sFGUID2;
        this.asf(this.bdwo);
        this.bdwq = true;
    }

    private void aaa(eqr eqr2) {
        switch (eqr2.ConfigType) {
            case 1: {
                if (eqr2.afuq == null) {
                    return;
                }
                if (!eqr2.afur) {
                    this.aaa(eqr2.afuq);
                    break;
                }
                if (this.bdwm.afuq == eqr2.afus) {
                    this.aaa(eqr2.afuq);
                    break;
                }
                return;
            }
            case 2: {
                if (!eqr2.afur) {
                    this.aaa(SFCameraManager$CameraControllerTypes.FIRST_PERSON);
                    break;
                }
                if (this.bdwm.afuq == eqr2.afus) {
                    if (!this.bdws) {
                        this.aaa(SFCameraManager$CameraControllerTypes.FIRST_PERSON);
                        break;
                    }
                    this.aaa(SFCameraManager$CameraControllerTypes.THIRD_PERSON);
                    break;
                }
                return;
            }
            case 3: {
                this.duf();
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(get get2) {
        if (get2.aixj == null) {
            nhv.aav(5, "SFCameraManager", "handleObserveStatusMessage() ObservedObjectGUID is null.");
            return;
        }
        if (this.bdwo == null) {
            nhv.aav(5, "SFCameraManager", "handleObserveStatusMessage() MeshObjectClientGUID is null.");
            return;
        }
        if (!this.bdwo.equals(get2.aixj)) {
            nhv.aav(5, "SFCameraManager", "handleObserveStatusMessage() ObservedObjectGUID=" + String.valueOf(get2.aixj));
            nhv.aav(5, "SFCameraManager", "handleObserveStatusMessage() MeshObjectClientGUID=" + String.valueOf(this.bdwo));
            return;
        }
        assert (this.bdwq);
        if (this.bdws && this.pcz.qis().qji().gok()) {
            this.aaa(SFCameraManager$CameraControllerTypes.THIRD_PERSON);
        } else {
            this.aaa(SFCameraManager$CameraControllerTypes.FIRST_PERSON);
        }
        this.bdwq = false;
    }

    private void aab(mrb mrb2) {
        if (mrb2.kph() != 0) {
            // empty if block
        }
    }

    private void asf(SFGUID sFGUID) {
        assert (sFGUID != null);
        gep gep2 = (gep)this.MessageDelegator.aap(12292, this.GUID, net.bowd);
        gep2.aake = 1;
        gep2.aakf = sFGUID;
        this.MessageDelegator.abd(gep2);
    }

    private void abm(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        this.bdwt = bl;
        gdf gdf2 = (gdf)this.MessageDelegator.aap(1029, this.GUID, sFGUID);
        gdf2.cqm(2);
        gdf2.setVisible(this.bdwt);
        this.MessageDelegator.abd(gdf2);
    }

    public void duf() {
        this.bdws = !this.bdws;
        boolean bl = this.pcz.qis().qji().gok();
        if ((this.bdwn.rjq & 4) > 0) {
            switch (this.bdwn.afuq.ordinal()) {
                case 4: {
                    if (!this.bdws || !bl) break;
                    this.qhw();
                    break;
                }
                case 10: {
                    if (this.bdws || !bl) break;
                    this.qhv();
                }
            }
            return;
        }
        switch (this.bdwm.afuq.ordinal()) {
            case 4: {
                if (!this.bdws || !bl) break;
                this.qhw();
                break;
            }
            case 10: {
                if (this.bdws || !bl) break;
                this.qhv();
            }
        }
    }

    @Override
    public SFVector3 getCameraPosition() {
        assert (this.rha != null);
        return this.rha.getPosition();
    }

    @Override
    public nir kan() {
        assert (this.rha != null);
        return this.rha.getRotation();
    }

    public void acg(nir nir2) {
        assert (this.rha != null);
        this.rha.abm(nir2);
    }

    public void aaa(loc loc2) {
        assert (this.rha != null);
        assert (this.bdwo != null);
        if (this.ckwr.isEnabled()) {
            this.ckwr.aad(loc2);
        } else {
            this.aab(loc2);
        }
    }

    public boolean qhu() {
        return this.bdwr;
    }

    private void aab(loc loc2) {
        SFVector3 sFVector3 = null;
        Object var3_3 = null;
        boolean bl = false;
        if (loc2.qjc()) {
            float f = lob.beaj;
            if (loc2.qjd()) {
                if (loc2.beav) {
                    f = lob.beak;
                } else {
                    assert (loc2.beaw);
                    f = lob.beai;
                }
            } else {
                f = lob.beaj;
            }
            f *= (float)this.MessageDelegator.fcs().FrameTime;
            sFVector3 = new SFVector3();
            if (loc2.qjl[0]) {
                sFVector3.x += f;
            }
            if (loc2.qjl[1]) {
                sFVector3.x -= f;
            }
            if (loc2.qjl[2]) {
                sFVector3.y -= f;
            }
            if (loc2.qjl[3]) {
                sFVector3.y += f;
            }
            if (loc2.qjl[4]) {
                sFVector3.z += f;
            }
            if (loc2.qjl[5]) {
                sFVector3.z -= f;
            }
            bl = true;
        }
        if (loc2.Rotation.x != 0.0f || loc2.Rotation.y != 0.0f || loc2.Rotation.z != 0.0f) {
            this.aac(loc2);
        }
        if (bl) {
            equ equ2 = (equ)this.MessageDelegator.aap(2049, this.GUID, net.bbr);
            if (sFVector3 != null) {
                equ2.cjg(16);
                float f = sFVector3.x;
                float f2 = sFVector3.y;
                float f3 = sFVector3.z;
                sFVector3.x = f2;
                sFVector3.y = f3;
                sFVector3.z = f;
                equ2.setPosition(sFVector3);
            }
            this.MessageDelegator.abf(equ2);
        }
    }

    private void aac(loc loc2) {
        SFVector3 sFVector3 = this.rha.getRotation().shq();
        sFVector3.z = 0.0f;
        sFVector3.add(loc2.Rotation);
        this.rha.abm(new nir(sFVector3));
        if (this.bdwo != null) {
            nir nir2 = this.rha.getRotation();
            chn.aaa(this.bdwo, nir2);
        }
        loc2.Rotation = new SFVector3();
    }

    public void bld(SFGUID sFGUID) {
        assert (this.bdwn.gsp == null);
        this.bdwn.rjq |= 2;
        this.bdwn.gsp = new SFGUID[]{sFGUID};
    }

    public void aaa(SFCameraManager$CameraControllerTypes sFCameraManager$CameraControllerTypes) {
        assert (sFCameraManager$CameraControllerTypes != null);
        this.bdwn.rjq |= 4;
        this.bdwn.afuq = sFCameraManager$CameraControllerTypes;
    }

    public void qhv() {
        if (this.bdws && this.pcz.qis().qji().gok()) {
            this.qhw();
            return;
        }
        if (this.qhx() && this.bdwn.afuq != SFCameraManager$CameraControllerTypes.FIRST_PERSON) {
            if (this.bdwn.afuq == null) {
                return;
            }
            if (this.bdwn.afuq != SFCameraManager$CameraControllerTypes.FIRST_PERSON) {
                this.bdwn.rjq ^= 4;
                this.bdwn.afuq = null;
                return;
            }
        }
        this.bdwn.rjq |= 4;
        this.bdwn.afuq = SFCameraManager$CameraControllerTypes.FIRST_PERSON;
    }

    public void qhw() {
        if (this.qhy()) {
            if (this.bdwn.afuq == null) {
                return;
            }
            if (this.bdwn.afuq != SFCameraManager$CameraControllerTypes.THIRD_PERSON) {
                this.bdwn.rjq ^= 4;
                this.bdwn.afuq = null;
                return;
            }
        }
        this.bdwn.rjq |= 4;
        this.bdwn.afuq = SFCameraManager$CameraControllerTypes.THIRD_PERSON;
    }

    public boolean aab(SFCameraManager$CameraControllerTypes sFCameraManager$CameraControllerTypes) {
        return this.bdwm.afuq == sFCameraManager$CameraControllerTypes;
    }

    public boolean qhx() {
        return this.aab(SFCameraManager$CameraControllerTypes.FIRST_PERSON);
    }

    public boolean qhy() {
        return this.aab(SFCameraManager$CameraControllerTypes.THIRD_PERSON);
    }

    public void bhw(boolean bl) {
        if (bl && this.bdwn.afuq != SFCameraManager$CameraControllerTypes.FIRST_PERSON && !this.qhx()) {
            return;
        }
        this.bdwn.rjq |= 0x20;
        this.bdwn.bdxl = bl;
    }

    private int qhz() {
        if (this.pcz == null) {
            return -1;
        }
        lod lod2 = this.pcz.qis();
        if (lod2 == null) {
            return -1;
        }
        cnw cnw2 = lod2.qji();
        if (cnw2 == null) {
            return -1;
        }
        return cnw2.gnm();
    }

    public SFVector2 qia() {
        SFVector2 sFVector2 = new SFVector2();
        sFVector2.x = -1.5607964f;
        sFVector2.y = 1.5607964f;
        if (this.bdwm == null || this.bdwm.afuq == null) {
            return sFVector2;
        }
        switch (this.bdwm.afuq.ordinal()) {
            case 0: 
            case 9: {
                sFVector2.x = (float)(-Math.PI);
                sFVector2.y = (float)Math.PI;
                break;
            }
            case 1: {
                sFVector2.x = 0.0f;
                sFVector2.y = 1.5607964f;
                break;
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 10: {
                break;
            }
            case 7: 
            case 8: {
                sFVector2.x = -0.7853982f;
                sFVector2.y = 1.4707963f;
            }
        }
        return sFVector2;
    }

    private void bhx(boolean bl) {
        assert (this.bdwm != null);
        assert (this.bdwm.afuq != null);
        assert (this.bdwl == SFCameraManager$ControllerStates.NOT_CREATED);
        assert (!this.bdwr);
        this.pcz.bic(false);
        switch (this.bdwm.afuq.ordinal()) {
            case 0: {
                this.pcz.bic(true);
                this.qib();
                this.abm(this.bdwo, true);
                break;
            }
            case 1: {
                this.aaa(this.bdwv.kav(), this.bdwv.kau(), this.bdwv.hdn());
                this.abm(this.bdwo, true);
                break;
            }
            case 2: {
                this.qie();
                this.abm(this.bdwo, false);
                break;
            }
            case 3: {
                this.aaa(this.bdwv.whh(), 0.3f, 0.5f, 3.5f);
                this.bia(bl);
                this.abm(this.bdwo, true);
                if (this.bdww == null) break;
                this.bdww.qil();
                break;
            }
            case 4: {
                this.aap(this.bdwv.kap(), this.bdwv.kaq());
                this.bia(bl);
                this.abm(this.bdwo, false);
                break;
            }
            case 5: {
                this.aaa(this.bdwv.whh(), 0.3f, 0.5f, 3.5f);
                this.bia(bl);
                this.abm(this.bdwo, true);
                break;
            }
            case 6: {
                this.qie();
                this.abm(this.bdwo, false);
                break;
            }
            case 7: {
                this.aaa(this.bdwv.kav(), this.bdwv.hdn(), this.bdwv.kau());
                this.abm(this.bdwo, true);
                break;
            }
            case 8: {
                this.aaa(this.bdwv.kav(), this.bdwv.kau(), this.bdwv.hdn());
                this.abm(this.bdwo, true);
                break;
            }
            case 9: {
                this.pcz.bic(true);
                this.qic();
                this.abm(this.bdwo, true);
                break;
            }
            case 10: {
                this.aaa(this.bdwv.whh(), 0.3f, 0.5f, 3.5f);
                this.bia(bl);
                this.abm(this.bdwo, true);
                break;
            }
            case 11: {
                SFVector3 sFVector3 = this.bdwv.kap();
                float f = 0.1f;
                float f2 = 0.2f;
                float f3 = 1.3f;
                this.aaa(sFVector3, 0.1f, 0.2f, 1.3f);
                this.aaa(bl, new SFVector3(0.0f, 0.0f, 0.0f), false);
                this.abm(this.bdwo, true);
                break;
            }
            case 12: {
                SFVector3 sFVector3 = this.bdwv.kap();
                this.aaa(sFVector3, 0.3f, 0.5f, 3.5f);
                this.aaa(bl, new SFVector3(0.0f, 0.0f, 0.0f), false);
                this.abm(this.bdwo, true);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(SFVector3 sFVector3, float f, float f2, float f3) {
        assert (this.bdwm.afuq != null);
        assert (this.bdwl == SFCameraManager$ControllerStates.NOT_CREATED);
        assert (this.rha != null);
        assert (this.bdwo != null);
        mhi mhi2 = (mhi)this.MessageDelegator.aae(2052);
        mhi2.bkqo = 7195;
        mhi2.afs = this.GUID;
        mhi2.ayg = this.rha.getGUID();
        mhi2.aob = net.bpbi;
        mhi2.eer = this.bdwo;
        mhi2.bkoy = 2040030;
        mhi2.ssj = f;
        mhi2.bkqt = f2;
        mhi2.bkqu = f3;
        if (SFDarkfallConfig.sah()) {
            assert (this.bdwp != null);
            mhi2.bkqo |= 0x80;
            SFGUID[] sFGUIDArray = new SFGUID[]{this.bdwp};
            mhi2.gsp = sFGUIDArray;
        }
        mhi2.bkqp = false;
        mhi2.Active = true;
        mhi2.aicu = sFVector3;
        this.bdwv.aun(true);
        this.bdwv.auq(false);
        this.bdwl = SFCameraManager$ControllerStates.ACTIVE;
        this.MessageDelegator.aaa(mhi2);
    }

    private void qib() {
        assert (this.bdwm.afuq != null);
        assert (this.bdwl == SFCameraManager$ControllerStates.NOT_CREATED);
        assert (this.rha != null);
        assert (this.bdwo != null);
        int[] nArray = new int[]{1};
        SFVector3[] sFVector3Array = new SFVector3[]{new SFVector3()};
        nir[] nirArray = new nir[]{new nir(0.0f, 0.0f, 0.0f)};
        mgw mgw2 = (mgw)this.MessageDelegator.aae(2053);
        mgw2.dpa(37);
        mgw2.blu(this.GUID);
        mgw2.bgk(this.rha.getGUID());
        mgw2.aak(net.bpbi);
        mgw2.acu(nArray);
        mgw2.aai(sFVector3Array);
        mgw2.aaa(nirArray);
        mgw2.dpb(nArray[0]);
        this.bdwv.aun(true);
        this.bdwv.auq(false);
        this.bdwl = SFCameraManager$ControllerStates.ACTIVE;
        this.MessageDelegator.aaa(mgw2);
    }

    private void aaa(SFVector3 sFVector3, float f, SFGUID sFGUID) {
        assert (this.bdwm.afuq != null);
        assert (this.bdwl == SFCameraManager$ControllerStates.NOT_CREATED);
        assert (this.rha != null);
        assert (this.bdwo != null);
        assert (sFGUID != null);
        if (this.bdwm.afuq != SFCameraManager$CameraControllerTypes.BOAT) {
            mhi mhi2 = (mhi)this.MessageDelegator.aae(2052);
            mhi2.bkqo = 7179;
            mhi2.afs = this.GUID;
            mhi2.ayg = this.rha.getGUID();
            mhi2.aob = net.bpbi;
            mhi2.eer = sFGUID;
            mhi2.bkoy = 2040030;
            if (SFDarkfallConfig.sah()) {
                assert (this.bdwp != null);
                SFGUID[] sFGUIDArray = new SFGUID[]{this.bdwo, this.bdwp, net.acu(sFGUID, 3)};
                mhi2.bkqo |= 0x80;
                mhi2.gsp = sFGUIDArray;
            } else {
                SFGUID[] sFGUIDArray = new SFGUID[]{this.bdwo};
                mhi2.bkqo |= 0x80;
                mhi2.gsp = sFGUIDArray;
            }
            mhi2.bkqp = false;
            mhi2.Active = true;
            mhi2.aicu = sFVector3;
            mhi2.bkqt = 0.1f * f;
            mhi2.bkqu = f;
            this.bdwv.auq(true);
            this.bdwv.aun(false);
            this.bdwl = SFCameraManager$ControllerStates.ACTIVE;
            this.MessageDelegator.aaa(mhi2);
        } else {
            float f2;
            float f3;
            mhf mhf2 = (mhf)this.MessageDelegator.aae(2055);
            mhf2.bkor = 735;
            mhf2.afs = this.GUID;
            mhf2.ayg = this.rha.getGUID();
            mhf2.aob = net.bpbi;
            mhf2.eer = sFGUID;
            mhf2.Active = true;
            mhf2.bkoy = 2040030;
            this.bdwv.auq(true);
            this.bdwv.aun(false);
            this.bdwl = SFCameraManager$ControllerStates.ACTIVE;
            mhf2.aicu = sFVector3;
            mhf2.bkot = f3 = f * 2.0f;
            mhf2.bkos = f2 = f3 * 0.7f;
            mhf2.bkow = 1.5707964f;
            mhf2.bkov = 0.0f;
            this.MessageDelegator.aaa(mhf2);
        }
    }

    private void aap(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (this.bdwm.afuq != null);
        assert (this.bdwl == SFCameraManager$ControllerStates.NOT_CREATED);
        assert (this.rha != null);
        assert (this.bdwo != null);
        assert (sFVector3 != null);
        assert (sFVector32 != null);
        mhe mhe2 = (mhe)this.MessageDelegator.aae(2056);
        mhe2.dpk(2089349);
        mhe2.blu(this.GUID);
        mhe2.bgk(this.rha.getGUID());
        mhe2.aak(net.bpbi);
        mhe2.ahm(this.bdwo);
        mhe2.setActive(true);
        mhe2.ahc(sFVector3);
        mhe2.aic(sFVector32);
        mhe2.awh(1.0f);
        mhe2.awi(50.0f);
        mhe2.awj(0.1f);
        mhe2.awk(1.0f);
        mhe2.awl(0.025f);
        mhe2.awm(0.2f);
        mhe2.awn(1.0f);
        mhe2.awo(5.0f);
        this.bdwv.aun(true);
        this.bdwv.auq(false);
        this.bdwl = SFCameraManager$ControllerStates.ACTIVE;
        this.MessageDelegator.aaa(mhe2);
    }

    private void qic() {
        assert (this.bdwm.afuq != null);
        assert (this.bdwl == SFCameraManager$ControllerStates.NOT_CREATED);
        assert (this.rha != null);
        assert (this.bdwo != null);
        mhg mhg2 = (mhg)this.MessageDelegator.aae(2058);
        mhg2.bkpj = 511;
        mhg2.afs = this.GUID;
        mhg2.ayg = this.rha.getGUID();
        mhg2.aob = net.bpbi;
        mhg2.Position = this.rha.getPosition();
        mhg2.Rotation = this.rha.getRotation();
        mhg2.bkpk = 0.0f;
        mhg2.puj = 15.0f;
        mhg2.Acceleration = 20.0f;
        mhg2.bkpl = false;
        mhg2.bkpm = 25.0f;
        mhg2.bkpn = 5.0f;
        mhg2.bkoy = 2040030;
        this.bdwv.aun(true);
        this.bdwv.auq(false);
        this.bdwl = SFCameraManager$ControllerStates.ACTIVE;
        this.MessageDelegator.aaa(mhg2);
    }

    private void aaa(SFVector3 sFVector3, SFGUID sFGUID, float f) {
        float f2;
        float f3;
        assert (this.bdwm.afuq != null);
        assert (this.bdwl == SFCameraManager$ControllerStates.NOT_CREATED);
        assert (this.rha != null);
        assert (this.bdwo != null);
        assert (sFVector3 != null);
        assert (sFGUID != null);
        mhh mhh2 = (mhh)this.MessageDelegator.aae(2059);
        mhh2.bkpz = 735;
        mhh2.afs = this.GUID;
        mhh2.ayg = this.rha.getGUID();
        mhh2.aob = net.bpbi;
        mhh2.eer = sFGUID;
        mhh2.Active = true;
        mhh2.bkoy = 2040030;
        this.bdwv.auq(true);
        this.bdwv.aun(false);
        this.bdwl = SFCameraManager$ControllerStates.ACTIVE;
        mhh2.aicu = sFVector3;
        mhh2.bkot = f3 = f;
        mhh2.bkos = f2 = f3 * 0.3f;
        mhh2.bkow = 1.5707964f;
        mhh2.bkov = 0.0f;
        this.bdwv.aun(false);
        this.bdwv.auq(true);
        this.bdwl = SFCameraManager$ControllerStates.ACTIVE;
        this.MessageDelegator.aaa(mhh2);
    }

    private void qid() {
        assert (this.bdwm.afuq != null);
        assert (this.bdwl != SFCameraManager$ControllerStates.NOT_CREATED);
        assert (this.rha != null);
        assert (this.bdwo != null);
        mgx mgx2 = (mgx)this.MessageDelegator.aae(2057);
        mgx2.dpd(2);
        mgx2.blu(this.GUID);
        mgx2.bgk(this.rha.getGUID());
        mgx2.aak(net.bpbi);
        this.MessageDelegator.aaa(mgx2);
        this.bdwv.aun(false);
        this.bdwv.auq(false);
        this.bdwl = SFCameraManager$ControllerStates.NOT_CREATED;
    }

    private void bhy(boolean bl) {
        assert (this.bdwl != SFCameraManager$ControllerStates.NOT_CREATED);
        this.bdwv.aun(!bl);
        this.bdwv.auq(!bl);
        switch (this.bdwm.afuq.ordinal()) {
            case 1: 
            case 2: 
            case 6: 
            case 7: 
            case 8: {
                this.bdwv.auq(bl);
                break;
            }
            default: {
                this.bdwv.aun(bl);
            }
        }
        mhi mhi2 = (mhi)this.MessageDelegator.aae(2052);
        mhi2.bkqo = 2;
        mhi2.afs = this.GUID;
        mhi2.ayg = this.rha.getGUID();
        mhi2.aob = net.bpbi;
        mhi2.Active = bl;
        this.MessageDelegator.aaa(mhi2);
        this.bdwl = bl ? SFCameraManager$ControllerStates.ACTIVE : SFCameraManager$ControllerStates.INACTIVE;
    }

    private void yra() {
        if (this.bdwl == SFCameraManager$ControllerStates.NOT_CREATED || this.rha == null) {
            return;
        }
        if (this.bdwm.afuq != SFCameraManager$CameraControllerTypes.THIRD_PERSON && this.bdwm.afuq != SFCameraManager$CameraControllerTypes.GANKMODE && this.bdwm.afuq != SFCameraManager$CameraControllerTypes.DEATH) {
            return;
        }
        mhi mhi2 = (mhi)this.MessageDelegator.aae(2052);
        mhi2.bkqo = 8;
        mhi2.afs = this.GUID;
        mhi2.ayg = this.rha.getGUID();
        mhi2.aob = net.bpbi;
        mhi2.aicu = this.bdwv.whh();
        this.MessageDelegator.aaa(mhi2);
    }

    private void bhz(boolean bl) {
        assert (this.bdwm.afuq != null);
        assert (this.bdwm.afuq == SFCameraManager$CameraControllerTypes.FIRST_PERSON || this.bdwm.afuq == SFCameraManager$CameraControllerTypes.THIRD_PERSON);
        assert (this.bdwl != SFCameraManager$ControllerStates.NOT_CREATED);
        assert (this.rha != null);
        assert (this.bdwo != null);
        mhe mhe2 = (mhe)this.MessageDelegator.aae(2056);
        mhe2.dpk(8);
        mhe2.blu(this.GUID);
        mhe2.bgk(this.rha.getGUID());
        mhe2.aak(net.bpbi);
        mhe2.blz(bl);
        this.MessageDelegator.aaa(mhe2);
    }

    private void ble(SFGUID sFGUID) {
        assert (this.bdwm.afuq != null);
        assert (this.bdwl != SFCameraManager$ControllerStates.NOT_CREATED);
        assert (this.rha != null);
        assert (this.bdwo != null);
        mhi mhi2 = (mhi)this.MessageDelegator.aae(2052);
        mhi2.bkqo = 128;
        mhi2.afs = this.GUID;
        mhi2.ayg = this.rha.getGUID();
        mhi2.aob = net.bpbi;
        mhi2.eer = this.bdwo;
        mhi2.gsp = new SFGUID[]{sFGUID};
        this.MessageDelegator.aaa(mhi2);
    }

    private void aaa(boolean bl, SFVector3 sFVector3, boolean bl2) {
        assert (!this.bdwr);
        assert (this.rha != null);
        assert (this.bdwo != null);
        assert (net.CameraRelationGUID == null);
        mkw mkw2 = (mkw)this.MessageDelegator.aae(773);
        mkw2.ajnu = true;
        mkw2.blwz = bl2 ? 1 | 0x40 : 1 | 0x80;
        mkw2.afs = this.GUID;
        mkw2.RelationGUID = this.MessageDelegator.kbu();
        mkw2.qqb = this.bdwo;
        mkw2.qqc = net.bbr;
        mkw2.DeltaPos = this.bdwv.kar();
        mkw2.pdc = sFVector3;
        this.MessageDelegator.aaa(mkw2);
        this.bdwr = true;
        this.bdwv.auo(true);
        net.CameraRelationGUID = mkw2.hlj();
        cjc cjc2 = (cjc)this.aad(this.bdwo);
        if (cjc2 == null) {
            return;
        }
        if (bl) {
            SFVector3 sFVector32 = cjc2.gax().shq();
            SFVector3 sFVector33 = new SFVector3(0.0f, (float)Math.PI, 0.0f);
            sFVector32.add(sFVector33);
            this.rha.abm(new nir(sFVector32));
            chn.aaa(this.pcz.qis().qje().getGUID(), new nir(sFVector32));
        }
    }

    private void bia(boolean bl) {
        this.aaa(bl, new SFVector3(0.0f, (float)Math.PI, 0.0f), true);
    }

    private void qie() {
        assert (this.rha != null);
        assert (!this.bdwr);
        assert (this.bdwo != null);
        assert (this.bdwv.hdn() != null);
        assert (net.CameraRelationGUID == null);
        mkw mkw2 = (mkw)this.MessageDelegator.aae(773);
        mkw2.ajnu = true;
        mkw2.blwz = 1 | 0x100 | 8 | 0x10;
        mkw2.qqb = this.bdwv.hdn();
        mkw2.qqc = net.bbr;
        mkw2.afs = this.GUID;
        mkw2.RelationGUID = this.MessageDelegator.kbu();
        mkw2.DeltaPos = this.bdwv.kav();
        mkw2.pdc = this.bdwv.kat().shq();
        this.MessageDelegator.aaa(mkw2);
        this.bdwr = true;
        this.bdwv.aup(true);
        net.CameraRelationGUID = mkw2.hlj();
    }

    private void qif() {
        assert (this.rha != null);
        assert (this.bdwo != null);
        assert (this.bdwr);
        assert (net.CameraRelationGUID != null);
        mkw mkw2 = (mkw)this.MessageDelegator.aae(773);
        mkw2.ajnu = true;
        mkw2.blwz = 32;
        mkw2.afs = this.GUID;
        mkw2.qqb = this.bdwo;
        mkw2.qqc = net.bbr;
        mkw2.RelationGUID = net.CameraRelationGUID;
        this.MessageDelegator.aaa(mkw2);
        this.bdwr = false;
        this.bdwv.auo(false);
        this.bdwv.aup(false);
        net.CameraRelationGUID = null;
    }

    public void dtz() {
        if (this.bdwr || this.bdwx == null) {
            return;
        }
        this.rha.aam(this.bdwx, this.bdwy.shq());
    }

    public void dua() {
        if (this.bdwr) {
            return;
        }
        this.bdwx = this.rha.getPosition();
        this.bdwy = this.rha.getRotation();
    }

    public SFDirectorCamera wck() {
        return this.ckwr;
    }

    @Override
    public void wcl() {
        if (this.bdwl != SFCameraManager$ControllerStates.NOT_CREATED || this.bdwr) {
            this.bdwn.rjq |= 0x10;
            cho cho2 = (cho)this.MessageDelegator.aad(net.bpbf);
            if (cho2 != null) {
                cho2.fxi();
            }
        }
    }

    @Override
    public void wcm() {
        if (this.bdwl == SFCameraManager$ControllerStates.NOT_CREATED && !this.bdwr && this.bdwm.afuq != null) {
            this.aaa(this.bdwm.afuq);
            cho cho2 = (cho)this.MessageDelegator.aad(net.bpbf);
            if (cho2 != null) {
                cho2.fxg();
            }
        }
    }

    @Override
    public boolean wcn() {
        return this.rha != null && SFDarkfallConfig.dep != null && SFDarkfallConfig.dep.canPerformCameraHack();
    }

    @Override
    public boolean wco() {
        return this.bdwr || this.bdwl != SFCameraManager$ControllerStates.NOT_CREATED;
    }

    @Override
    public boolean wcp() {
        return this.pcz != null && this.pcz.qit().beau;
    }

    @Override
    public void bva(boolean bl) {
        if (this.pcz != null) {
            this.pcz.qit().beau = bl;
        }
    }

    @Override
    public float wcq() {
        return ddf.tsp;
    }

    @Override
    public float getCameraFarPlane() {
        return this.rha != null ? this.rha.jhg() : 760.0f;
    }

    @Override
    public void amg(SFVector3 sFVector3) {
        if (this.rha == null) {
            return;
        }
        equ equ2 = (equ)this.MessageDelegator.aap(2049, this.GUID, net.bbr);
        equ2.cjg(16);
        equ2.setPosition(new SFVector3(sFVector3));
        this.MessageDelegator.abf(equ2);
    }

    @Override
    public void acu(nir nir2) {
        if (this.rha == null) {
            return;
        }
        this.rha.abm(nir2);
        if (this.bdwo != null) {
            chn.aaa(this.bdwo, this.rha.getRotation());
        }
    }

    @Override
    public void abg(SFVector3 sFVector3, nir nir2) {
        if (this.rha == null) {
            return;
        }
        this.rha.abf(sFVector3, nir2);
        if (this.bdwo != null) {
            chn.aaa(this.bdwo, this.rha.getRotation());
        }
    }

    @Override
    public void beq(float f) {
        if (this.rha == null) {
            return;
        }
        float f2 = (float)Math.toRadians(f) / 2.0f;
        this.rha.aof(f2);
        mha mha2 = (mha)this.MessageDelegator.aae(2054);
        mha2.blu(this.GUID);
        mha2.bgk(net.bbr);
        mha2.dpg(16);
        mha2.aof(f2);
        this.MessageDelegator.aaa(mha2);
    }

    @Override
    public void ber(float f) {
        if (this.rha == null) {
            return;
        }
        this.rha.aoe(f);
        mha mha2 = (mha)this.MessageDelegator.aae(2054);
        mha2.blu(this.GUID);
        mha2.bgk(net.bbr);
        mha2.dpg(2);
        mha2.aoe(f);
        this.MessageDelegator.aaa(mha2);
    }

    @Override
    public void bvb(boolean bl) {
        if (this.bdwo != null) {
            this.abm(this.bdwo, bl);
        }
    }

    @Override
    public void bvc(boolean bl) {
        if (SFGuiManagerDarkfall.aoff != null && SFGuiManagerDarkfall.aoff.mkz() != null) {
            SFGuiManagerDarkfall.aoff.mkz().buz(bl);
        }
    }

    @Override
    public SFGUID wcr() {
        return this.bdwo;
    }

    @Override
    public SFGUID wcs() {
        chm chm2 = chn.fxa();
        if (chm2 == null || chm2.dho == null || chm2.nla == null) {
            return null;
        }
        if (chm2.nla.equals(net.boys)) {
            return null;
        }
        return chm2.dho;
    }

    @Override
    public SFVector3 bta(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        SFObject sFObject = this.aad(sFGUID);
        return sFObject instanceof cjc ? new SFVector3(((cjc)sFObject).gav()) : null;
    }

    @Override
    public nir btb(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        SFObject sFObject = this.aad(sFGUID);
        return sFObject instanceof cjc ? new nir(((cjc)sFObject).gax()) : null;
    }

    @Override
    public void cgm(String string) {
        nhv.aav(2, "SFCameraManager", string);
    }

    public void aaa(ned ned2) {
        assert (this.rha != null);
        assert (ned2 != null);
        int n = ned2.getType();
        if (n == lnj.bdvr) {
            this.aaa(new SFVector3(0.0f, 0.0f, 1.0f), -4.0f, 1.5f, new SFVector3(0.0f, (float)(-Math.PI), 0.0f));
        } else if (n == lnj.bdvs) {
            this.aaa(new SFVector3(0.0f, 0.0f, 1.0f), 4.0f, 1.5f, new SFVector3(0.0f, 0.0f, 0.0f));
        } else if (n == lnj.bdvt) {
            this.aaa(new SFVector3(1.0f, 0.0f, 0.0f), 4.0f, 1.5f, new SFVector3(0.0f, 1.5707964f, 0.0f));
        } else if (n == lnj.bdvu) {
            this.aaa(new SFVector3(1.0f, 0.0f, 0.0f), -4.0f, 1.5f, new SFVector3(0.0f, -1.5707964f, 0.0f));
        } else if (n == lnj.bdud) {
            if (this.wco()) {
                this.wcl();
            } else {
                this.wcm();
            }
        } else {
            return;
        }
    }

    public void aui(float f) {
        float f2 = lob.beaj;
        f2 = f > 0.0f ? (f2 += lob.beaf) : (f2 -= lob.beaf);
        if (f2 > lob.bead) {
            f2 = lob.bead;
        } else if (f2 < 0.0f) {
            f2 = 1.0f;
        }
        lob.beaj = f2;
    }

    private SFObject aad(SFGUID sFGUID) {
        assert (sFGUID != null);
        return this.MessageDelegator.kbw().kbs().aad(sFGUID);
    }

    private void aab(SFVector3 sFVector3, nir nir2) {
        equ equ2 = (equ)this.MessageDelegator.aap(2049, this.GUID, net.bbr);
        equ2.cjg(12);
        equ2.setPosition(sFVector3);
        equ2.setRotation(nir2);
        this.MessageDelegator.abf(equ2);
    }

    private void aaa(SFVector3 sFVector3, float f, float f2, SFVector3 sFVector32) {
        cjc cjc2 = (cjc)this.aad(this.bdwo);
        if (cjc2 == null) {
            return;
        }
        SFVector3 sFVector33 = cjc2.gav();
        nir nir2 = cjc2.gax();
        nir2.sho();
        nsk nsk2 = new nsk(nir2);
        sFVector3 = nsk2.akl(sFVector3);
        sFVector3.normalize();
        sFVector3.scale(f);
        sFVector3.y = f2;
        sFVector33.add(sFVector3);
        SFVector3 sFVector34 = cjc2.gax().shq();
        sFVector34.y += (float)Math.PI;
        sFVector34.add(sFVector32);
        this.aab(sFVector33, new nir(sFVector34));
    }

    public void auj(float f) {
        if (this.bdwm == null) {
            return;
        }
        if (this.bdwm.afuq == null) {
            return;
        }
        switch (this.bdwm.afuq.ordinal()) {
            case 1: {
                mhf mhf2 = (mhf)this.MessageDelegator.aae(2055);
                mhf2.bkor = 1024;
                mhf2.afs = this.GUID;
                mhf2.ayg = this.rha.getGUID();
                mhf2.aob = net.bpbi;
                mhf2.bkoz += f;
                this.MessageDelegator.aaa(mhf2);
                break;
            }
            case 7: {
                mhh mhh2 = (mhh)this.MessageDelegator.aae(2059);
                mhh2.bkpz = 1024;
                mhh2.afs = this.GUID;
                mhh2.ayg = this.rha.getGUID();
                mhh2.aob = net.bpbi;
                mhh2.bkoz += f;
                this.MessageDelegator.aaa(mhh2);
                break;
            }
            case 8: 
            case 10: {
                mhi mhi2 = (mhi)this.MessageDelegator.aae(2052);
                mhi2.bkqo = 8192;
                mhi2.afs = this.GUID;
                mhi2.ayg = this.rha.getGUID();
                mhi2.aob = net.bpbi;
                mhi2.bkoz += f;
                this.MessageDelegator.aaa(mhi2);
                break;
            }
        }
    }
}

