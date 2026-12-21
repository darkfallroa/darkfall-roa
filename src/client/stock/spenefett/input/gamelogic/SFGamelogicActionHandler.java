// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.input.gamelogic;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$RespawnTypes;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.input.gamelogic.SFCameraManager;
import spenefett.input.gamelogic.SFCameraManager$CameraControllerTypes;
import spenefett.input.gamelogic.SFGamelogicActionHandler$States;
import spenefett.input.gamelogic.camera.SFCameraPathPlayer$State;
import spenefett.input.gamelogic.camera.SFDirectorCamera;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFGamelogicActionHandler
extends cgf
implements cgj {
    public static final float bdza = 0.001f;
    public static final float bdzb = (float)Math.PI * 2;
    private boolean bdzc = false;
    private double bdzd = 0.0;
    private static final double bdze = 1.0;
    private boolean bdzf = false;
    private SFGamelogicActionHandler$States bdzg = SFGamelogicActionHandler$States.INACTIVE;
    private lnk bdzh = null;
    private SFCameraManager bdzi = null;
    private lnp bdzj = null;
    private double cxff = 0.0;
    public lod bdzk = null;
    private log bdzl = null;
    private SFSystemObjectSpace kpo = null;
    private cho ozu = null;
    private dox bdzm = null;
    private loc bdzn = null;
    public SFGUID eiy = null;
    private float bdzo = 0.0f;
    private double akbn = 0.0;
    private double akbo = 0.0;
    private double akbs = 0.0;
    private double cxfg = 0.0;
    private double cxfh = 0.0;
    private boolean bdzp = false;
    private boolean akbp = false;
    private final int bdzq = 50;
    private final List bdzr = ner.dwb(10);
    private final SFListItemTree bdzs = SFGamelogicInfo.sbu();
    private Map bdzt = ner.rzt();
    private Map bdzu = ner.rzt();
    private List bdzv = ner.rzo();
    public Thread bdzw = null;
    private static final long cxfi = 500L;
    private long cxfj = 0L;
    private long cxfk = 0L;
    private double pdk;

    public SFGamelogicActionHandler() {
        this.bdzh = new lnk(this);
        this.bdzi = new SFCameraManager();
        for (int i = 0; i < 50; ++i) {
            this.bdzr.add(new SFVector3(0.0f, 0.0f, 0.01f));
        }
    }

    public final SFGamelogicActionHandler$States qip() {
        return this.bdzg;
    }

    public final boolean qiq() {
        return this.bdzc;
    }

    public final void bib(boolean bl) {
        this.bdzc = bl;
    }

    public final SFCameraManager qir() {
        return this.bdzi;
    }

    public final lod qis() {
        return this.bdzk;
    }

    public void aaa(cho cho2) {
        this.ozu = cho2;
    }

    public void aaa(doy doy2) {
        this.bdzm = doy2;
    }

    public final loc qit() {
        return this.bdzn;
    }

    public void bic(boolean bl) {
        this.bdzp = bl;
    }

    private void aaa(SFGameTime sFGameTime, Throwable throwable) {
        if (sFGameTime.TotalTime < this.cxff) {
            return;
        }
        this.cxff = sFGameTime.TotalTime + 10.0;
        nhv.aav(5, "SFGamelogicActionHandler", "doTick() MIDI tick failed: " + String.valueOf(throwable));
        nhv.aad("SFGamelogicActionHandler", throwable);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.qiw();
        if (this.bdzj != null) {
            try {
                this.bdzj.yrd();
            }
            catch (RuntimeException runtimeException) {
                this.aaa(sFGameTime, runtimeException);
            }
            catch (LinkageError linkageError) {
                this.aaa(sFGameTime, linkageError);
            }
        }
        this.bdzh.acr(sFGameTime);
        if (this.bdzg == SFGamelogicActionHandler$States.GANKMODE && this.akbn > 0.0 && sFGameTime.TotalTime > this.akbn) {
            this.bdzk.qje().har().fwy();
            this.akbn = 0.0;
            this.akbo = 0.0;
        }
        if (this.bdzg == SFGamelogicActionHandler$States.SPAWNSELECTION && this.akbs > 0.0 && sFGameTime.TotalTime > this.akbs) {
            this.bdzk.qje().har().fwy();
            this.akbs = 0.0;
        }
    }

    public final void aab(double d, double d2, boolean bl) {
        assert (d > 0.0);
        assert (d2 > 0.0);
        if (this.bdzg == SFGamelogicActionHandler$States.GANKMODE && d == this.cxfg && d2 == this.cxfh) {
            this.akbp = bl;
            nhv.aav(2, "SFGamelogicActionHandler", "enterGankMode() [#478] duplicate enter for the gankmode already shown (re-sent after a reconnect) - ignored.");
            return;
        }
        this.cxfg = d;
        this.cxfh = d2;
        this.aaa(SFGamelogicActionHandler$States.GANKMODE);
        this.bdzi.aaa(SFCameraManager$CameraControllerTypes.GANKMODE);
        this.akbn = d;
        this.akbo = d2;
        this.akbp = bl;
        chk chk2 = this.bdzk.qje().har();
        chk2.aaa(this.MessageDelegator.fcs().TotalTime, this.akbo, this.akbn);
        this.ajc(this.eiy.getNodeID(), this.eiy.getObjectSpaceGUID());
    }

    @Override
    public void initialize() {
        this.bdzi = new SFCameraManager();
        this.bdzi.setGUID(net.bpbh);
        this.bdzi.aaa(this);
        this.MessageDelegator.aaa(this.bdzi);
        this.bdzk = new lod(this, this.bdzi);
        this.bdzk.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.bdzk);
        if (SFDarkfallConfig.bpye) {
            this.bdzj = new lnp();
            this.bdzj.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.bdzj);
        }
        this.bdzl = new log(this);
        this.bdzl.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.bdzl);
        this.kpo = (SFSystemObjectSpace)this.MessageDelegator;
        this.bdzn = this.bdzk.qjf();
        if (SFDarkfallConfig.sah() && !SFDarkfallConfig.bpla) {
            this.bdzn.beau = true;
        }
    }

    public final void bid(boolean bl) {
        if (this.akbn == 0.0 || this.akbo == 0.0) {
            nhv.aav(5, "SFGamelogicActionHandler", "leaveGankMode() GankModeTimer is not running.");
            return;
        }
        this.aaa(SFGamelogicActionHandler$States.NORMAL);
        if (bl) {
            this.bdzi.qhv();
        } else {
            this.bdzi.qhw();
        }
        this.akbn = 0.0;
        this.akbo = 0.0;
        this.bdzk.qje().har().fwy();
        nhv.aav(0, "SFGamelogicActionHandler", "leaveGankMode() Removed gankmode timer and progressbar.");
    }

    public void qht() {
        if (!SFDarkfallConfig.bpla) {
            return;
        }
        this.bdzi.qht();
        dxb dxb2 = this.kpo.kdm();
        if (SFDarkfallConfig.sah()) {
            this.bdzi.acw(dxb2.aady, dxb2.gft);
        } else {
            this.bdzi.acw(dxb2.aady, null);
        }
        chn.aaa(dxb2.aadx, this.bdzi.kan());
    }

    public void aam(cuv cuv2) {
        this.eiy = cuv2.getGUID();
        this.bdzk.aao(cuv2);
        if (SFDarkfallConfig.bpye) {
            this.bdzj.aip(this.eiy);
        }
        this.aaa(SFGamelogicActionHandler$States.NORMAL);
    }

    public void aan(cuv cuv2) {
        this.eiy = cuv2.getGUID();
        this.bdzk.aao(cuv2);
        if (SFDarkfallConfig.bpye) {
            this.bdzj.aip(this.eiy);
        }
        this.aaa(SFGamelogicActionHandler$States.NORMAL);
        dxb dxb2 = this.kpo.kdm();
        if (SFDarkfallConfig.sah()) {
            this.bdzi.acw(dxb2.aady, dxb2.gft);
        } else {
            this.bdzi.acw(dxb2.aady, null);
        }
        this.bdzk.qjf().beap = false;
        this.bdzn.qjl[5] = false;
    }

    public final void qiu() {
        this.aaa(SFGamelogicActionHandler$States.RESPAWNING);
    }

    public final void qiv() {
        this.aaa(SFGamelogicActionHandler$States.ZOONING);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.bdzp) {
            return;
        }
        if (this.bdzg == SFGamelogicActionHandler$States.INACTIVE) {
            return;
        }
        if (SFDarkfallConfig.bpye && this.bdzj.acg(sFMessageBase)) {
            return;
        }
        switch (sFMessageBase.kor()) {
            case 2818: {
                fsk fsk2 = (fsk)sFMessageBase;
                this.bdzf = fsk2.aicm;
                this.abu(fsk2.agur, fsk2.aicl);
                break;
            }
            case 2817: {
                fsj fsj2 = (fsj)sFMessageBase;
                this.abh(fsj2.agur, fsj2.aick);
                break;
            }
            case 2820: {
                this.qiy();
                break;
            }
            case 18180: {
                nhv.aav(0, "SFGamelogicActionHandler", "receiveMessage() Received SFCONFIRMATION_RESPONSE_MESSAGE.");
                this.aae((ffd)sFMessageBase);
                break;
            }
            case 16662: {
                if (this.bdzj == null || ((rsl)sFMessageBase).NoteIndex != -3) break;
                this.bdzj.yrb();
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
            case 4869: {
                this.aaa((mrl)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private nir blg(SFGUID sFGUID) {
        SFObject sFObject = ((dxg)this.MessageDelegator).kbs().aad(sFGUID);
        if (sFObject == null) {
            return null;
        }
        if (sFObject instanceof cjc) {
            return ((cjc)sFObject).gax();
        }
        return ((SFPhysicalObject)sFObject).gdz().gax();
    }

    private void bie(boolean bl) {
        if (this.bdzn.Rotation.x != 0.0f || this.bdzn.Rotation.y != 0.0f || this.bdzn.Rotation.z != 0.0f) {
            Object object;
            SFVector3 sFVector3 = this.bdzi.kan().shq();
            sFVector3.z = 0.0f;
            sFVector3.add(this.bdzn.Rotation);
            SFVector2 sFVector2 = this.bdzi.qia();
            sFVector3.x = nhd.aax(sFVector3.x, sFVector2.x, sFVector2.y);
            cnw cnw2 = this.bdzk.qji();
            if (cnw2.gnm() != 1) {
                this.bdzi.acg(new nir(sFVector3));
            } else if (SFClientStateInfo.kaj().hdv() == 1) {
                this.bdzi.acg(new nir(sFVector3));
            } else if (SFClientStateInfo.kaj().hdv() == 4 && this.bdzi.aab(SFCameraManager$CameraControllerTypes.GUNTANK_ALTERNATIVE_VIEW)) {
                this.bdzi.acg(new nir(sFVector3));
            }
            if (this.eiy != null) {
                object = this.bdzi.kan();
                chn.aaa(this.eiy, (nir)object);
            }
            if (bl) {
                this.bdzn.Rotation = new SFVector3();
                return;
            }
            object = new SFVector3(0.0f, this.bdzn.Rotation.y, 0.0f);
            this.bdzo += this.bdzn.Rotation.x;
            if (this.bdzo <= 0.0f) {
                this.bdzo = 0.001f;
            } else if (this.bdzo >= (float)Math.PI * 2) {
                this.bdzo = 6.2821856f;
            }
            dpv dpv2 = (dpv)this.MessageDelegator.aad(net.bbr);
            assert (dpv2 != null);
            SFVector3 sFVector32 = new SFVector3(this.bdzn.Rotation.x, this.bdzn.Rotation.y, this.bdzn.Rotation.z);
            this.aaa(this.eiy, (SFVector3)object, sFVector32, dpv2.getRotation().shq());
            this.bdzn.Rotation = new SFVector3();
        }
    }

    private void aaa(mrl mrl2) {
        if (mrl2.ajev == null) {
            nhv.aav(5, "SFGamelogicActionHandler", "handleGUIDContainmentResponse() ObjectGUIDs array is null.");
            return;
        }
        if (mrl2.bncs == null) {
            nhv.aav(5, "SFGamelogicActionHandler", "handleGUIDContainmentResponse() OwnerObjectGUIDs array is null.");
            return;
        }
        if (mrl2.ResourceTypes == null) {
            nhv.aav(5, "SFGamelogicActionHandler", "handleGUIDContainmentResponse() ResourceTypes array is null.");
            return;
        }
        if (mrl2.bncu == null) {
            nhv.aav(5, "SFGamelogicActionHandler", "handleGUIDContainmentResponse() XMLFiles array is null.");
            return;
        }
        SFGUID[] sFGUIDArray = mrl2.ajev;
        SFGUID[] sFGUIDArray2 = mrl2.bncs;
        int[] nArray = mrl2.ResourceTypes;
        String[] stringArray = mrl2.bncu;
        assert (sFGUIDArray.length == sFGUIDArray2.length);
        assert (sFGUIDArray2.length == nArray.length);
        assert (nArray.length == stringArray.length);
        nhv.aav(3, "SFGamelogicActionHandler", "handleGUIDContainmentResponse() Printing GUIDContainmentResponse data:");
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        StringBuilder stringBuilder = new StringBuilder();
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            stringBuilder.append("[");
            stringBuilder.append(i);
            stringBuilder.append("] ObjectGUID=");
            stringBuilder.append(sFGUIDArray[i]);
            stringBuilder.append(" OwnerObjectGUID=");
            stringBuilder.append(sFGUIDArray2[i]);
            stringBuilder.append(" ResourceType='");
            stringBuilder.append(sFListItemTree.dww(nArray[i]));
            stringBuilder.append("' XMLFile='");
            stringBuilder.append(stringArray[i]);
            stringBuilder.append("'\n");
            nhv.aav(0, "", " " + stringBuilder.toString());
            stringBuilder.delete(0, stringBuilder.length());
        }
        nhv.aav(0, "SFGamelogicActionHandler", "handleGUIDContainmentResponse() " + stringBuilder.toString());
    }

    public void aaa(ned ned2, boolean bl) {
        if (this.bdzs.adz(ned2.getType(), lnj.bdtr)) {
            this.aab(ned2, bl);
        } else if (this.bdzs.adz(ned2.getType(), lnj.bdts)) {
            this.aac(ned2, bl);
        } else if (this.bdzs.adz(ned2.getType(), lnj.bdtt)) {
            this.abh(ned2.getType(), ned2.ryz());
        } else if (this.bdzs.adz(ned2.getType(), lnj.bdtu)) {
            this.bdzl.aae(ned2, bl);
        } else {
            this.aad(ned2, bl);
        }
    }

    private void abh(int n, float f) {
        if (n == lnj.bdvb) {
            this.bdzn.Rotation.y += f;
        } else if (n == lnj.bdvc) {
            this.bdzn.Rotation.x += f;
        } else if (n != lnj.bdvd) {
            if (n == lnj.bdve || n == lnj.bdvf) {
                this.bdzn.Rotation.x = f;
            } else if (n == lnj.bdvg || n == lnj.bdvh) {
                this.bdzn.Rotation.y = f;
            } else {
                nhv.aav(5, "SFGamelogicActionHandler", "checkAxisAction() Unhandled action provided: '" + this.bdzs.dww(n) + "' AxisValue=" + f);
                assert (false);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void abu(int n, boolean bl) {
        ned ned2;
        block16: {
            ned2 = this.dkn(n);
            if (ned2 == null) {
                nhv.aav(5, "SFGamelogicActionHandler", "checkBooleanAction() No ActionListItem mapped to ActionType " + n);
                return;
            }
            if (ned2.rze()) {
                if (ned2.rzc() > 0.0) {
                    if (bl) {
                        assert (ned2.rza());
                        if (this.bdzh.dkj(n)) {
                            return;
                        }
                        this.bdzh.aaa(n, ned2.rzc(), ned2.rzd());
                        break block16;
                    } else {
                        if (ned2.rzd()) {
                            this.bdzh.dkl(n);
                        }
                        return;
                    }
                }
                if (!(ned2.rzc() < 0.0)) {
                    nhv.aav(5, "SFGamelogicActionHandler", "checkBooleanAction() Action '" + ned2.getName() + "' has invalid timerlength.");
                    return;
                }
                if (bl) {
                    this.bdzh.aaa(n, ned2.rzc(), ned2.rzd());
                    if (!ned2.rza()) {
                        return;
                    }
                } else {
                    this.bdzh.dkk(n);
                    if (!ned2.rzb()) {
                        return;
                    }
                }
            } else if (!ned2.rza() || !ned2.rzb()) {
                nhv.aav(5, "SFGamelogicActionHandler", "checkBooleanAction() Action '" + ned2.getName() + "' should be triggered on both action start and stop.");
                assert (false);
                return;
            }
        }
        this.aaa(ned2, bl);
    }

    private ned dkn(int n) {
        return (ned)this.bdzs.dxj(n);
    }

    /*
     * Enabled aggressive block sorting
     */
    private void aab(ned ned2, boolean bl) {
        int n = ned2.getType();
        if (n == lnj.bdtv) {
            mhn mhn2 = (mhn)this.MessageDelegator.aae(2822);
            mhn2.blu(this.GUID);
            mhn2.bjk(true);
            mhn2.bkrm = 3;
            mhn2.bkrn = false;
            mhn2.dpj = null;
            this.MessageDelegator.aaa(mhn2);
            return;
        }
        if (n == lnj.bdtw) {
            if (this.bdzd + 1.0 > this.MessageDelegator.fcs().TotalTime) {
                return;
            }
            this.bdzd = this.MessageDelegator.fcs().TotalTime;
            mfd mfd2 = new mfd();
            mfd2.blt(SFGUID.DUMMY_GUID);
            mfd2.blu(SFGUID.DUMMY_GUID);
            mfd2.setType(2);
            mfd2.blr("roa_");
            mfd2.blq("");
            this.MessageDelegator.aab(mfd2);
            return;
        }
        if (n == lnj.bdtx) {
            esq esq2 = (esq)this.MessageDelegator.aap(12810, this.GUID, this.eiy);
            esq2.afyr = 1;
            this.MessageDelegator.abd(esq2);
            return;
        }
        if (n == lnj.bdty) {
            esq esq3 = (esq)this.MessageDelegator.aap(12810, this.GUID, this.eiy);
            esq3.afyr = 3;
            esq3.SkillType = SFSkillConstants.vzk;
            this.MessageDelegator.abd(esq3);
            return;
        }
        if (n == lnj.bdtz) {
            esq esq4 = (esq)this.MessageDelegator.aap(12810, this.GUID, this.eiy);
            esq4.afyr = 2;
            this.MessageDelegator.abd(esq4);
            return;
        }
        if (n == lnj.bdua) {
            esq esq5 = (esq)this.MessageDelegator.aap(12810, this.GUID, this.eiy);
            esq5.afyr = 3;
            esq5.SkillType = SFSkillConstants.web;
            this.MessageDelegator.abd(esq5);
            return;
        }
        if (n == lnj.bdud) {
            if (!SFDarkfallConfig.sah()) {
                if (!SFDarkfallConfig.dep.canPerformCameraHack()) return;
                this.bdzi.aaa(ned2);
                return;
            }
            this.bdzi.aaa(ned2);
            return;
        }
        if (n == lnj.bdub) {
            if (this.bdzi.wck().isEnabled()) {
                this.bdzi.wck().erw(1);
            } else {
                this.bdzi.aui(100.0f);
            }
            this.bdzi.auj(-0.1f);
            return;
        }
        if (n == lnj.bduc) {
            if (this.bdzi.wck().isEnabled()) {
                this.bdzi.wck().erw(-1);
            } else {
                this.bdzi.aui(-100.0f);
            }
            this.bdzi.auj(0.1f);
            return;
        }
        if (n == lnj.bdue) {
            if (this.bdzk.qje() == null) {
                return;
            }
            if (!this.bdzk.qje().hfm().hds()) {
                if (!this.qis().qji().gok()) return;
                if (this.qis().qji().gnz()) return;
                this.bdzi.duf();
                return;
            }
            boolean bl2 = this.bdzi.aab(SFCameraManager$CameraControllerTypes.GUNTANK);
            if (bl2) {
                this.bdzi.aaa(SFCameraManager$CameraControllerTypes.GUNTANK_ALTERNATIVE_VIEW);
            } else {
                this.bdzi.aaa(SFCameraManager$CameraControllerTypes.GUNTANK);
            }
            cym cym2 = (cym)this.bdzk.qje().hfm().dtp();
            cym2.apr(!bl2);
            return;
        }
        if (n == lnj.bduf) {
            this.dko(1);
            return;
        }
        if (n == lnj.bduh) {
            if (this.bdzi.wck().isEnabled()) {
                this.bdzi.wck().cqy();
                return;
            }
            if (!SFDarkfallConfig.sah()) {
                if (!SFDarkfallConfig.dep.canPerformCameraHack()) return;
                this.bdzn.beau = !this.bdzn.beau;
                return;
            }
            this.bdzn.beau = !this.bdzn.beau;
            return;
        }
        if (n == lnj.ckwl) {
            SFDirectorCamera sFDirectorCamera = this.bdzi.wck();
            if (sFDirectorCamera.isEnabled()) {
                sFDirectorCamera.cqy();
                return;
            }
            if (sFDirectorCamera.wdm()) return;
            return;
        } else {
            if (n == lnj.ckwm) {
                if (!this.bdzi.wck().isEnabled()) return;
                this.bdzi.wck().wdq();
                return;
            }
            if (n == lnj.ckwn) {
                SFDirectorCamera sFDirectorCamera = this.bdzi.wck();
                if (!sFDirectorCamera.isEnabled()) return;
                if (sFDirectorCamera.wdi().wdc() == SFCameraPathPlayer$State.PLAYING) {
                    sFDirectorCamera.wdb();
                    return;
                }
                sFDirectorCamera.wda();
                return;
            }
            if (n == lnj.ckwo) {
                if (!this.bdzi.wck().isEnabled()) return;
                this.bdzi.wck().stop();
                return;
            }
            if (n == lnj.ckwp) {
                this.bdzi.wck().erv(bl ? -1 : 0);
                return;
            }
            if (n == lnj.ckwq) {
                this.bdzi.wck().erv(bl ? 1 : 0);
                return;
            }
            if (n == lnj.bdui) {
                if (!SFDarkfallConfig.sah()) {
                    if (!SFDarkfallConfig.dep.canPerformCameraHack()) return;
                    if (this.bdzi.qhy()) {
                        this.bdzi.qhv();
                        return;
                    }
                    this.bdzi.qhw();
                    return;
                }
                if (this.bdzi.qhy()) {
                    this.bdzi.qhv();
                    return;
                }
                this.bdzi.qhw();
                return;
            }
            if (n == lnj.bduj) {
                if (!bl) return;
                if (this.bdzk.qji().gok()) {
                    this.dkp(SFSkillConstants.vyd);
                    return;
                }
                this.dkp(SFSkillConstants.vya);
                return;
            }
            if (n == lnj.bduk) {
                this.abn(this.eiy, bl);
                if (!bl) return;
                if (!this.bdzk.qji().gok()) return;
                if (this.bdzk.qji().dpb()) return;
                this.dkp(SFSkillConstants.vyd);
                return;
            }
            if (n == lnj.bdum) {
                if (!bl) return;
                if (!this.bdzk.qji().gok()) return;
                this.dkp(SFSkillConstants.vyd);
                return;
            }
            nhv.aav(5, "SFGamelogicActionHandler", "triggerCoordinatorAction() Unhandled action provided: '" + ned2.getName() + "'");
        }
    }

    private void aac(ned ned2, boolean bl) {
        if (ned2.getType() == lnj.cxdx) {
            this.bdzn.aah(bl, this.MessageDelegator.fcs().TotalTime);
            return;
        }
        ngx ngx2 = this.bdzs.aai(ned2);
        int n = ned2.getType();
        int n2 = ngx2.getType();
        if (n == lnj.bduw || n == lnj.bdux || n == lnj.bduy || n == lnj.bduz || n == lnj.bdva) {
            n2 = n;
        }
        if (!ned2.rzb() || !ned2.rza()) {
            loa loa2 = new loa();
            loa2.beab = n2;
            loa2.aicl = bl;
            this.bdzv.add(loa2);
        } else {
            this.bdzt.put(n2, bl);
        }
        this.qiw();
    }

    private void qiw() {
        if (this.bdzn.beaz.aib(this.MessageDelegator.fcs().TotalTime)) {
            return;
        }
        if (this.bdzn.beay.aia(this.MessageDelegator.fcs().TotalTime)) {
            return;
        }
        for (Object object : this.bdzv) {
            this.abv(((loa)object).beab, ((loa)object).aicl);
        }
        this.bdzv.clear();
        for (Object object : this.bdzt.keySet()) {
            Boolean bl = (Boolean)this.bdzt.get(object);
            Boolean bl2 = (Boolean)this.bdzu.get(object);
            if (bl2 == null) {
                bl2 = Boolean.FALSE;
            }
            if (bl.booleanValue() == bl2.booleanValue()) continue;
            this.abv((Integer)object, bl);
            this.bdzu.put(object, bl);
        }
    }

    public void qix() {
        for (Integer n : this.bdzu.keySet()) {
            if (!((Boolean)this.bdzu.get(n)).booleanValue()) continue;
            this.abv(n, false);
        }
        this.bdzu.clear();
    }

    public void etu() {
        for (Integer n : this.bdzu.keySet()) {
            if (!((Boolean)this.bdzu.get(n)).booleanValue()) continue;
            this.abv(n, false);
        }
        this.bdzu.clear();
    }

    private void abv(int n, boolean bl) {
        if (this.bdzc && (bl || n == lnj.bdux) && n != lnj.bduy) {
            fpo fpo2 = (fpo)this.MessageDelegator.aap(2586, this.GUID, net.bpct);
            fpo2.awz(false);
            this.MessageDelegator.abd(fpo2);
            this.bdv(SFSkillConstants.vyq);
        }
        if (n == lnj.bduo) {
            if (this.bdzg == SFGamelogicActionHandler$States.RESTING && bl) {
                this.qja();
                return;
            }
            this.bdzn.qjl[0] = bl;
            if (bl) {
                this.bdzn.aad(0, this.MessageDelegator.fcs().TotalTime);
            }
            if (this.bdzn.beaq && bl) {
                this.bdzn.beaq = false;
            }
        } else if (n == lnj.bdup) {
            if (this.bdzg == SFGamelogicActionHandler$States.RESTING && bl) {
                this.qja();
                return;
            }
            this.bdzn.qjl[1] = bl;
            if (bl) {
                this.bdzn.aad(1, this.MessageDelegator.fcs().TotalTime);
            }
            if (this.bdzn.beaq && bl) {
                this.bdzn.beaq = false;
            }
        } else if (n == lnj.bduq) {
            if (this.bdzg == SFGamelogicActionHandler$States.RESTING && bl) {
                this.qja();
                return;
            }
            this.bdzn.qjl[2] = bl;
            if (bl) {
                this.bdzn.aad(2, this.MessageDelegator.fcs().TotalTime);
            }
        } else if (n == lnj.bdur) {
            if (this.bdzg == SFGamelogicActionHandler$States.RESTING && bl) {
                this.qja();
                return;
            }
            this.bdzn.qjl[3] = bl;
            if (bl) {
                this.bdzn.aad(3, this.MessageDelegator.fcs().TotalTime);
            }
        } else if (n == lnj.bdus) {
            if (this.bdzn.beap && bl) {
                this.bdzn.beap = false;
                this.bdzn.qjl[5] = false;
            }
            if (this.qiz()) {
                this.bdzn.qjl[4] = bl;
                if (bl && this.bdzk.qje().hfk().goy().god()) {
                    this.bdzn.aad(4, this.MessageDelegator.fcs().TotalTime);
                }
            } else if (this.bdzg == SFGamelogicActionHandler$States.GANKMODE) {
                if (bl && this.akbo > 0.0 && this.MessageDelegator.fcs().TotalTime >= this.akbo) {
                    ((dxx)this.kpo).hgy();
                    this.bdzk.qje().har().fwy();
                    this.akbn = 0.0;
                    this.akbo = 0.0;
                }
            } else if (this.bdzg == SFGamelogicActionHandler$States.RESTING && bl) {
                this.qja();
            }
        } else if (n == lnj.bdut) {
            this.bdzn.qjl[5] = bl;
        } else if (n == lnj.bduu) {
            this.bdzn.beav = bl;
        } else if (n == lnj.bduv) {
            this.bdzn.beaw = bl;
        } else if (n == lnj.bduw) {
            this.bdzn.qjl[5] = this.bdzn.beap = !this.bdzn.beap;
        } else if (n == lnj.bdux) {
            this.bdzn.beaq = !this.bdzn.beaq;
        } else if (n == lnj.bduy) {
            this.bdzn.beav = this.bdzn.bear = !this.bdzn.bear;
        } else if (n == lnj.bduz) {
            if (this.bdzk.qji() != null && this.bdzk.qji().goe() && bl) {
                this.aaj(this.eiy, 2, 1);
            }
        } else if (n == lnj.bdva && this.bdzk.qji() != null && this.bdzk.qji().goe() && bl) {
            this.aaj(this.eiy, 2, 2);
        }
    }

    private void cav(boolean bl) {
        if (net.bpgc == null) {
            return;
        }
        ggs ggs2 = (ggs)this.MessageDelegator.aap(17945, this.GUID, net.bpgc);
        ggs2.agtj = false;
        ggs2.ccrg = bl ? 1 : 0;
        this.MessageDelegator.abd(ggs2);
    }

    private static SFGUID vgs() {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = SFGuiManagerDarkfall.aoff;
        return sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aogl == null ? null : sFGuiManagerDarkfall.aogl.vgs();
    }

    private void aad(ned ned2, boolean bl) {
        int n = ned2.getType();
        if (n == lnj.bdvj) {
            if (bl) {
                this.dkp(SFSkillConstants.vzk);
            } else {
                this.bdv(SFSkillConstants.vzk);
            }
        } else if (n == lnj.bdvl) {
            if (bl) {
                this.dkp(SFSkillConstants.web);
            } else {
                this.bdv(SFSkillConstants.web);
            }
        } else if (n == lnj.bdul || n == lnj.cxdw) {
            boolean bl2;
            long l;
            boolean bl3;
            boolean bl4 = bl3 = n == lnj.cxdw;
            if (bl) {
                if (bl3) {
                    this.cxfk = System.currentTimeMillis();
                } else {
                    this.cxfj = System.currentTimeMillis();
                }
                return;
            }
            long l2 = l = bl3 ? this.cxfk : this.cxfj;
            if (bl3) {
                this.cxfk = 0L;
            } else {
                this.cxfj = 0L;
            }
            if (l == 0L) {
                return;
            }
            if (System.currentTimeMillis() - l >= 500L) {
                this.cav(bl3);
                return;
            }
            roo roo2 = ron.bws(this.bdzm.xja());
            boolean bl5 = roo2 != null && (bl3 ? roo2.cpgl == 6 : smv.fso(roo2.cpgl)) ? true : (bl2 = false);
            if (bl2 && roo2.bwu(SFGamelogicActionHandler.vgs())) {
                this.cav(bl3);
                return;
            }
            if (bl3) {
                this.ozu.wwn();
            } else {
                this.ozu.fxj();
            }
        } else if (n == lnj.bdvm) {
            cnw cnw2 = this.bdzk.qji();
            if (cnw2.dpb() || cnw2.goe()) {
                if (bl) {
                    this.aad(SFSkillConstants.vyf, this.bdzk.qjg(), cnw2.gok());
                } else {
                    this.bdv(SFSkillConstants.vyf);
                }
            } else {
                this.ozu.alv(bl);
            }
        } else if (n == lnj.bdvi) {
            if (bl) {
                this.ozu.abs(this.eiy, true);
            }
        } else if (n == lnj.bdvk) {
            cnw cnw3 = this.bdzk.qji();
            if (!cnw3.fnf()) {
                return;
            }
            if (this.bdzk == null) {
                return;
            }
            if (this.bdzk.qje() == null) {
                return;
            }
            if (this.bdzk.qje().gdz() == null) {
                return;
            }
            if (bl) {
                dxb dxb2 = this.kpo.kdm();
                SFVector3 sFVector3 = this.bdzk.qje().gdz().gav();
                this.aaa(SFSkillConstants.wdz, this.eiy, dxb2.aady, dxb2.drp, sFVector3);
                ActionObservers$EVENT.PARRYING.triggerEvent();
            } else {
                this.bdv(SFSkillConstants.wdz);
            }
        } else if (n == lnj.bdvo) {
            if (this.bdzg == SFGamelogicActionHandler$States.GANKMODE) {
                nsf.sum().shutdown();
                return;
            }
            if (this.bdzg != SFGamelogicActionHandler$States.INACTIVE && this.bdzg != SFGamelogicActionHandler$States.NORMAL && this.bdzg != SFGamelogicActionHandler$States.RESTING) {
                return;
            }
            if (bl) {
                Object object;
                if (!this.bdzk.qji().gok()) {
                    this.dkp(SFSkillConstants.vya);
                    object = new lnx(this);
                    if (this.bdzw == null) {
                        this.bdzw = new Thread((Runnable)object);
                        this.bdzw.start();
                    }
                } else {
                    this.dkp(SFSkillConstants.vyq);
                    object = (esq)this.MessageDelegator.aap(12810, this.GUID, this.eiy);
                    ((esq)object).SkillType = SFSkillConstants.vyq;
                    ((esq)object).afyr = 3;
                    this.MessageDelegator.abd((SFMessageBase)object);
                }
                object = (fpo)this.MessageDelegator.aap(2586, this.GUID, net.bpct);
                ((fpo)object).awz(true);
                this.MessageDelegator.abd((SFMessageBase)object);
                this.bdzc = true;
            }
        } else if (n == lnj.bdvn) {
            if (this.bdzg != SFGamelogicActionHandler$States.INACTIVE && this.bdzg != SFGamelogicActionHandler$States.NORMAL) {
                return;
            }
            cnw cnw4 = this.bdzk.qji();
            if (cnw4.goh() || cnw4.dpb() || cnw4.gny() || cnw4.gnz() || cnw4.goa() || cnw4.gob() || cnw4.goc() || cnw4.god() || cnw4.goe() || cnw4.dca() || cnw4.goi()) {
                return;
            }
            if (bl) {
                if (!this.bdzk.qji().gok()) {
                    this.dkp(SFSkillConstants.vya);
                    lny lny2 = new lny(this);
                    if (this.bdzw == null) {
                        this.bdzw = new Thread(lny2);
                        this.bdzw.start();
                    }
                } else {
                    this.dkp(SFSkillConstants.vyp);
                    esq esq2 = (esq)this.MessageDelegator.aap(12810, this.GUID, this.eiy);
                    esq2.SkillType = SFSkillConstants.vyp;
                    esq2.afyr = 1;
                    this.MessageDelegator.abd(esq2);
                }
            }
        } else {
            nhv.aav(5, "SFGamelogicActionHandler", "triggerSkillAction() Unhandled action provided: '" + ned2.getName() + "'");
            return;
        }
    }

    private void ady(double d) {
        this.pdk = d;
    }

    private void qiy() {
        if (this.bdzn.beau) {
            if (this.bdzi.qhu()) {
                if (this.qiz()) {
                    this.bie(false);
                    this.bdzk.qjj();
                } else {
                    this.bie(true);
                }
            } else {
                this.bdzi.aaa(this.bdzn);
            }
        } else if (this.qiz()) {
            this.bie(false);
            this.bdzk.qjk();
        } else {
            this.bie(true);
        }
    }

    private float abq(float f, float f2) {
        float f3 = (f2 - f) / f2;
        f3 = (float)((double)f3 + 1.0);
        return f3;
    }

    public final void aaa(SFGamelogicActionHandler$States sFGamelogicActionHandler$States) {
        assert (sFGamelogicActionHandler$States != null);
        if (sFGamelogicActionHandler$States == SFGamelogicActionHandler$States.RESTING) {
            ActionObservers$EVENT.REST.triggerEvent();
        } else if (this.bdzg == SFGamelogicActionHandler$States.RESTING) {
            ActionObservers$EVENT.UNREST.triggerEvent();
        }
        block0 : switch (this.bdzg.ordinal()) {
            case 0: {
                switch (sFGamelogicActionHandler$States.ordinal()) {
                    case 1: {
                        this.aab(sFGamelogicActionHandler$States);
                        break block0;
                    }
                }
                this.aaa(this.bdzg, sFGamelogicActionHandler$States);
                break;
            }
            case 1: {
                switch (sFGamelogicActionHandler$States.ordinal()) {
                    case 2: 
                    case 3: 
                    case 4: 
                    case 5: 
                    case 6: {
                        this.aab(sFGamelogicActionHandler$States);
                        break block0;
                    }
                }
                this.aaa(this.bdzg, sFGamelogicActionHandler$States);
                break;
            }
            case 2: {
                switch (sFGamelogicActionHandler$States.ordinal()) {
                    case 1: 
                    case 3: 
                    case 5: {
                        this.aab(sFGamelogicActionHandler$States);
                        break block0;
                    }
                }
                this.aaa(this.bdzg, sFGamelogicActionHandler$States);
                break;
            }
            case 5: {
                switch (sFGamelogicActionHandler$States.ordinal()) {
                    case 3: {
                        this.aab(sFGamelogicActionHandler$States);
                        break block0;
                    }
                }
                this.aaa(this.bdzg, sFGamelogicActionHandler$States);
                break;
            }
            case 3: {
                switch (sFGamelogicActionHandler$States.ordinal()) {
                    case 1: {
                        this.aab(sFGamelogicActionHandler$States);
                        break block0;
                    }
                }
                this.aaa(this.bdzg, sFGamelogicActionHandler$States);
                break;
            }
            case 4: {
                switch (sFGamelogicActionHandler$States.ordinal()) {
                    case 1: {
                        this.aab(sFGamelogicActionHandler$States);
                        break block0;
                    }
                }
                this.aaa(this.bdzg, sFGamelogicActionHandler$States);
                break;
            }
            case 6: {
                switch (sFGamelogicActionHandler$States.ordinal()) {
                    case 1: 
                    case 2: {
                        this.aab(sFGamelogicActionHandler$States);
                        break block0;
                    }
                }
                this.aaa(this.bdzg, sFGamelogicActionHandler$States);
                break;
            }
            default: {
                nhv.aav(5, "SFGamelogicActionHandler", "enterState() Invalid state provided: " + String.valueOf((Object)this.bdzg));
                assert (false);
                return;
            }
        }
    }

    private void aaa(SFGamelogicActionHandler$States sFGamelogicActionHandler$States, SFGamelogicActionHandler$States sFGamelogicActionHandler$States2) {
        assert (sFGamelogicActionHandler$States != null);
        assert (sFGamelogicActionHandler$States2 != null);
        nhv.aav(5, "SFGamelogicActionHandler", "handleInvalidTransition() Transition from '" + String.valueOf((Object)sFGamelogicActionHandler$States) + "' to '" + String.valueOf((Object)sFGamelogicActionHandler$States2) + "' is invalid.");
    }

    private boolean qiz() {
        return this.bdzg == SFGamelogicActionHandler$States.NORMAL;
    }

    private void aab(SFGamelogicActionHandler$States sFGamelogicActionHandler$States) {
        assert (sFGamelogicActionHandler$States != null);
        assert (this.bdzg != sFGamelogicActionHandler$States);
        this.bdzg = sFGamelogicActionHandler$States;
    }

    private void abn(SFGUID sFGUID, boolean bl) {
        esl esl2 = (esl)this.MessageDelegator.aap(12803, this.GUID, sFGUID);
        esl2.afyg = bl;
        this.MessageDelegator.abc(esl2);
    }

    private void dko(int n) {
        fiw fiw2 = (fiw)this.MessageDelegator.aap(23553, this.GUID, this.eiy);
        fiw2.ahmy = n;
        this.MessageDelegator.abc(fiw2);
    }

    private void aaa(SFGUID sFGUID, SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        fsq fsq2 = (fsq)this.MessageDelegator.aap(2823, this.GUID, this.eiy);
        fsq2.ahd(sFVector3);
        fsq2.setDeltaRotation(sFVector32);
        fsq2.ahe(sFVector33);
        this.MessageDelegator.abc(fsq2);
    }

    private void aaj(SFGUID sFGUID, int n, int n2) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (n2 > 0);
        fsp fsp2 = (fsp)this.MessageDelegator.aap(2822, this.GUID, sFGUID);
        fsp2.hdp = n;
        fsp2.hdt = n2;
        fsp2.aicm = this.bdzf;
        nhv.aav(0, "SFGamelogicActionHandler", "sendObjectStateChangedMessage() Sending message to " + String.valueOf(fsp2.ess()));
        nhv.aav(0, "SFGamelogicActionHandler", "sendObjectStateChangedMessage() ModeValue='" + SFObjectStateConstants.add(n, n2) + "'");
        this.MessageDelegator.abd(fsp2);
    }

    private void qja() {
        grb grb2 = (grb)this.MessageDelegator.aap(4627, this.GUID, this.eiy);
        grb2.SkillType = SFSkillConstants.vyp;
        this.MessageDelegator.abd(grb2);
    }

    public void dkp(int n) {
        assert (n > 0);
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.eiy);
        grh2.SkillType = n;
        this.MessageDelegator.abd(grh2);
    }

    private void aad(int n, SFGUID sFGUID, boolean bl) {
        assert (n > 0);
        assert (sFGUID != null);
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.eiy);
        grh2.SkillType = n;
        grh2.ConfigType = 4;
        grh2.TargetObjectGUID = sFGUID;
        if (bl) {
            this.MessageDelegator.abd(grh2);
        } else {
            grg grg2 = (grg)this.MessageDelegator.aap(4631, this.GUID, this.eiy);
            grg2.xbw = grh2;
            this.MessageDelegator.abd(grg2);
        }
    }

    private void aaa(int n, SFGUID sFGUID, SFGUID sFGUID2, int n2, SFVector3 sFVector3) {
        assert (n > 0);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (n2 > 0);
        assert (sFVector3 != null);
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.eiy);
        grh2.SkillType = n;
        grh2.ConfigType = 12;
        grh2.TargetObjectGUID = sFGUID;
        grh2.njt = sFGUID2;
        grh2.TargetResourceType = n2;
        grh2.TargetPosition = sFVector3;
        this.MessageDelegator.abd(grh2);
    }

    private void bdv(int n) {
        assert (n > 0);
        grj grj2 = (grj)this.MessageDelegator.aap(4618, this.GUID, this.eiy);
        grj2.SkillType = n;
        grj2.ajry = false;
        grj2.ajrz = false;
        this.MessageDelegator.abd(grj2);
    }

    private void ajc(int n, int n2) {
        double d = this.MessageDelegator.fcs().TotalTime + 45.0;
        String[] stringArray = SFConfirmationDialogConstants.meq;
        if (!this.akbp) {
            stringArray = Arrays.copyOf(stringArray, stringArray.length - 1);
        }
        bpy bpy2 = new bpy(this.GUID, d, "Select your spawn point.", stringArray);
        bpy2.Title = "";
        SFGUID sFGUID = net.aal(net.nlu, n, n2);
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.GUID, sFGUID);
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
    }

    private void aae(ffd ffd2) {
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa) {
            int n = ((bqa)bpz2).mfe;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getSpawnSelectionButtonType(n);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.Closest;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case Bindstone: {
                    ((dxx)this.kpo).cfz(SFDarkfallConstants$RespawnTypes.Bindstone.ordinal());
                    return;
                }
                case House: {
                    ((dxx)this.kpo).cfz(SFDarkfallConstants$RespawnTypes.House.ordinal());
                    return;
                }
                case Closest: {
                    ((dxx)this.kpo).cfz(SFDarkfallConstants$RespawnTypes.Nearest.ordinal());
                    return;
                }
            }
            ((dxx)this.kpo).cfz(SFDarkfallConstants$RespawnTypes.Bindstone.ordinal());
            ((dxx)this.kpo).hgy();
            this.bdzk.qje().har().fwy();
            this.akbs = 0.0;
        }
    }

    public static /* synthetic */ SFGUID aab(SFGamelogicActionHandler sFGamelogicActionHandler) {
        return sFGamelogicActionHandler.GUID;
    }

    public static /* synthetic */ ekm aac(SFGamelogicActionHandler sFGamelogicActionHandler) {
        return sFGamelogicActionHandler.MessageDelegator;
    }

    public static /* synthetic */ ekm aad(SFGamelogicActionHandler sFGamelogicActionHandler) {
        return sFGamelogicActionHandler.MessageDelegator;
    }

    public static /* synthetic */ SFGUID aae(SFGamelogicActionHandler sFGamelogicActionHandler) {
        return sFGamelogicActionHandler.GUID;
    }

    public static /* synthetic */ ekm aaf(SFGamelogicActionHandler sFGamelogicActionHandler) {
        return sFGamelogicActionHandler.MessageDelegator;
    }

    public static /* synthetic */ ekm aag(SFGamelogicActionHandler sFGamelogicActionHandler) {
        return sFGamelogicActionHandler.MessageDelegator;
    }
}

