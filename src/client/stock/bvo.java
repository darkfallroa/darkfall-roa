// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.fortresssystem.SFFortressSystemType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bvo
extends cgf
implements cgj,
cqp {
    private final bvt nfl;
    private cvk nez;
    public cru nfm;
    private cvk nfn;
    private cvk nfo;
    private static final int nfp = 1;
    private static final int nfq = 2;
    private static final int nfr = 3;
    private static final int nfs = 4;
    private static final int nft = 5;
    private double nfu = 0.0;
    private SFGUID nfv = null;
    private bsc nfw = null;
    private static final float nfx = 1.0f;
    public static final double nfy = 518400.0;
    public static final double nfz = 172800.0;
    private static final double nga = 300.0;
    private double ngb = 10.0;
    private double ngc = 0.0;
    private SFVector3 ngd;
    private nir nge;

    public bvo(bvt bvt2) {
        this.nfl = bvt2;
        this.ngb = 60.0;
    }

    private boolean eca() {
        return this.ngb > 0.0;
    }

    public final void aab(cvk cvk2) {
        this.nez = cvk2;
        this.fbb();
    }

    private void fbb() {
        Map map2 = afl.acb(this.nez.gdz().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        afk afk2 = (afk)map2.get("AttachPoint Fortress Main");
        if (afk2 == null) {
            assert (false);
            return;
        }
        SFVector3 sFVector3 = new SFVector3();
        nir nir2 = new nir();
        afk2.aaa(this.nez.gdz().gaw(), this.nez.gdz().gay(), sFVector3, nir2);
        this.ngd = sFVector3;
        this.nge = nir2;
    }

    public void fbc() {
        assert (this.ngd != null);
        assert (this.nge != null);
        if (this.eca()) {
            this.fbd();
        } else {
            this.fbg();
        }
    }

    private void fbd() {
        assert (this.nez != null);
        String string = this.nez.gwa();
        string = string.replace(" Base", " Invulnerable");
        int n = SFGamelogicInfo.sby().arm(string);
        assert (n > 0);
        assert (this.ngd != null);
        assert (this.nge != null);
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), net.bpaz);
        fpa2.blt(3);
        fpa2.col(n);
        fpa2.aha(this.ngd);
        fpa2.abw(this.nge);
        fpa2.aww(true);
        fpa2.bhj(this.getGUID());
        this.MessageDelegator.abd(fpa2);
    }

    private void fbe() {
        assert (this.nez != null);
        String string = this.nez.gwa();
        string = string.replace(" Base", " Invulnerable");
        int n = SFGamelogicInfo.sby().arm(string);
        assert (n > 0);
        assert (this.ngd != null);
        assert (this.nge != null);
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), net.bpaz);
        fpa2.blt(2);
        fpa2.col(n);
        fpa2.aha(this.ngd);
        fpa2.abw(this.nge);
        fpa2.aww(true);
        fpa2.bhj(this.getGUID());
        this.MessageDelegator.abd(fpa2);
    }

    private void fbf() {
        assert (this.nez != null);
        String string = this.nez.gwa();
        string = string.replace(" Base", " Main Rubble");
        int n = SFGamelogicInfo.sby().arm(string);
        assert (n > 0);
        assert (this.ngd != null);
        assert (this.nge != null);
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), net.bpaz);
        fpa2.blt(1);
        fpa2.col(n);
        fpa2.aha(this.ngd);
        fpa2.abw(this.nge);
        fpa2.aww(true);
        fpa2.bhj(this.getGUID());
        this.MessageDelegator.abd(fpa2);
        this.ngc = this.MessageDelegator.fcs().TotalTime;
    }

    private void fbg() {
        assert (this.nez != null);
        String string = this.nez.gwa();
        string = this.nfl.fce().faz() == SFFortressSystemType.LAND_TOWER ? string.replace(" Base", " Main Land") : string.replace(" Base", " Main");
        int n = SFGamelogicInfo.sby().arm(string);
        assert (n > 0);
        assert (this.ngd != null);
        assert (this.nge != null);
        eqj eqj2 = (eqj)this.MessageDelegator.aap(19457, this.getGUID(), net.bpae);
        eqj2.blt(5);
        eqj2.aai(n);
        eqj2.setPosition(this.ngd);
        eqj2.setRotation(this.nge);
        eqj2.avn(true);
        eqj2.bgj(this.getGUID());
        this.MessageDelegator.abd(eqj2);
    }

    private void fbh() {
        assert (this.nez != null);
        String string = this.nez.gwa();
        string = this.nfl.fce().faz() == SFFortressSystemType.LAND_TOWER ? string.replace(" Base", " Main Land") : string.replace(" Base", " Main");
        int n = SFGamelogicInfo.sby().arm(string);
        assert (n > 0);
        assert (this.ngd != null);
        assert (this.nge != null);
        eqj eqj2 = (eqj)this.MessageDelegator.aap(19457, this.getGUID(), net.bpae);
        eqj2.blt(4);
        eqj2.aai(n);
        eqj2.setPosition(this.ngd);
        eqj2.setRotation(this.nge);
        eqj2.avn(true);
        eqj2.bgj(this.getGUID());
        this.MessageDelegator.abd(eqj2);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.ngb -= sFGameTime.FrameTime;
        this.fbq();
        this.eeb();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19458: {
                this.aaa((eqk)sFMessageBase);
                break;
            }
            case 25346: {
                this.aaa((fpb)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void aaa(eqk eqk2) {
        assert (eqk2.kra() != null);
        this.nfm = eqk2.kra();
        this.MessageDelegator.aaa(this.nfm);
        this.nfm.aaa(this);
        if (eqk2.hqo() == 4) {
            assert (SFSpecialEffectConstants.ygm > 0);
            this.nfm.aaj(SFSpecialEffectConstants.ygm, this.nfl.fck());
        } else {
            assert (eqk2.hqo() == 5);
            this.ngb = 0.0;
            this.fbm();
        }
    }

    private void aaa(fpb fpb2) {
        assert (fpb2.lck() != null);
        if (fpb2.hqo() == 1) {
            this.nfn = fpb2.lck();
            this.MessageDelegator.aaa(this.nfn);
            assert (SFSpecialEffectConstants.ygk > 0);
            this.nfn.aaj(SFSpecialEffectConstants.ygk, this.nfl.fck());
        } else if (fpb2.hqo() == 2) {
            this.nfo = fpb2.lck();
            this.MessageDelegator.aaa(this.nfo);
            assert (SFSpecialEffectConstants.ygl > 0);
            this.nfo.aaj(SFSpecialEffectConstants.ygl, this.nfl.fck());
            this.fbl();
        } else if (fpb2.hqo() == 3) {
            this.nfo = fpb2.lck();
            this.MessageDelegator.aaa(this.nfo);
            this.fbm();
        } else assert (false);
    }

    private void fbi() {
        if (this.nfm == null) {
            return;
        }
        eqp eqp2 = (eqp)this.MessageDelegator.aap(19459, this.getGUID(), net.bpae);
        eqp2.qze = this.nfm.getGUID();
        eqp2.afum = true;
        this.MessageDelegator.abd(eqp2);
        this.MessageDelegator.aoi(this.nfm.getGUID());
        this.nfm = null;
    }

    private void fbj() {
        if (this.nfn == null) {
            return;
        }
        fpe fpe2 = (fpe)this.MessageDelegator.aap(25347, this.getGUID(), net.bpaz);
        fpe2.ahxc = this.nfn.getGUID();
        fpe2.ahmv = true;
        this.MessageDelegator.abd(fpe2);
        this.MessageDelegator.aoi(this.nfn.getGUID());
        this.nfn = null;
    }

    private void fbk() {
        if (this.nfo == null) {
            return;
        }
        fpe fpe2 = (fpe)this.MessageDelegator.aap(25347, this.getGUID(), net.bpaz);
        fpe2.ahxc = this.nfo.getGUID();
        fpe2.ahmv = true;
        this.MessageDelegator.abd(fpe2);
        this.MessageDelegator.aoi(this.nfo.getGUID());
        this.nfo = null;
    }

    @Override
    public void aad(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject == this.nfm);
    }

    @Override
    public boolean aab(SFPhysicalObject sFPhysicalObject, afu afu2) {
        if (sFPhysicalObject != this.nfm) {
            return true;
        }
        if (afu2.getType() != 352) {
            return true;
        }
        bsc bsc2 = (bsc)this.nfm.gwl().exz();
        if (bsc2 == null) {
            nhv.aav(5, "SFFortressSystemMainElementManager", "handleFloatAttributeBelowMin() LastEventOccured is null.");
            nhv.aav(5, "SFFortressSystemMainElementManager", "handleFloatAttributeBelowMin() Either a bug or someone changed the health through a chatcommand.");
            return false;
        }
        assert (bsc2.hjk != null);
        if (this.nfv != null) {
            return false;
        }
        if (bsc2.hjk == null) {
            this.fbp();
            afu2.aak(1.0f);
            return false;
        }
        this.nfw = bsc2;
        if (SFGamelogicInfo.sby().adz(bsc2.hjl, SFResourceConstants.ucn)) {
            this.fbp();
            afu2.aak(1.0f);
            return false;
        }
        this.nfv = net.bmt(bsc2.hjk);
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), this.nfv);
        this.MessageDelegator.abd(ery2);
        return false;
    }

    private void aaa(erz erz2) {
        fng fng2;
        if (erz2.auz() == null || SFGUID.RESERVED_GUID.equals(erz2.auz())) {
            this.aab(this.nfv, SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_CAN_NOT_CONQUER_BECAUSE_OF_CLAN);
            this.nfv = null;
            this.nfw = null;
            afu afu2 = (afu)this.nfm.gvx().acx(352);
            this.fbp();
            afu2.aak(1.0f);
            return;
        }
        if (erz2.bas()) {
            // empty if block
        }
        if (this.nfw != null) {
            this.nfm.gwl().aaa(5, this.nfw);
        }
        this.fbo();
        this.ajp(true);
        if (this.nfl.fcj() != null && !this.nfl.fcj().equals(erz2.auz())) {
            fng2 = (fmu)this.MessageDelegator.aap(24838, this.getGUID(), this.nfl.fcj());
            ((fmu)fng2).ahmc = erz2.awc();
            ((fmu)fng2).ahmb = 2;
            ((fmu)fng2).lzm = this.nfl.getGUID();
            this.MessageDelegator.abd(fng2);
        }
        fng2 = (fmt)this.MessageDelegator.aap(24837, this.getGUID(), erz2.auz());
        fng2.ahlx = this.nfv;
        fng2.lzm = this.nfl.getGUID();
        fng2.lzo = this.nfl.fcg();
        fng2.lzn = this.nfm.gdz().gav();
        fng2.agoz = this.nfl.fcj() != null && this.nfl.fcj().equals(erz2.auz()) ? 1 : 2;
        this.MessageDelegator.abd(fng2);
        SFGUID sFGUID = this.nfv;
        this.nfv = null;
        this.nfu = this.MessageDelegator.fcs().TotalTime;
        this.aaa(erz2.auz(), erz2.awc(), sFGUID);
    }

    private void fbl() {
        if (this.nfl.fce().faz() == SFFortressSystemType.SEA_FORTRESS) {
            this.ngb = 518400.0 + this.nfl.aaa(518400.0, this.nfl.fcg(), false);
        } else if (this.nfl.fce().faz() == SFFortressSystemType.LAND_TOWER) {
            this.ngb = 172800.0 + this.nfl.aaa(172800.0, this.nfl.fcg(), false);
        }
        this.fbm();
        this.nfl.fcc();
    }

    private void fbm() {
        gwk gwk2 = (gwk)this.MessageDelegator.aap(11099, this.getGUID(), net.bpgu);
        gwk2.Position = this.nfl.fca();
        gwk2.Duration = this.ngb;
        gwk2.dnr = this.MessageDelegator.fcs().TotalTime;
        gwk2.ajwp = 0;
        gwk2.pjv = this.nfl.getGUID();
        gwk2.DisplayName = this.nfl.fcg();
        gwk2.ResourceType = SFResourceConstants.upc;
        this.MessageDelegator.abd(gwk2);
    }

    private void fbn() {
        this.ngb = 0.0;
    }

    private void aaa(SFGUID sFGUID, String string, SFGUID sFGUID2) {
        this.nfl.aaa(string, sFGUID, sFGUID2);
        this.fbi();
        this.fbf();
    }

    private void aad(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aab(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = null;
        this.MessageDelegator.abd(euj2);
    }

    private void ajp(boolean bl) {
        aga aga2 = (aga)this.nfm.gvx().acx(352);
        assert (aga2 != null);
        if (bl) {
            aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        } else {
            aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
        }
    }

    private void fbo() {
        this.fbp();
        ((aga)this.nfm.gvz().adb(352)).aoy();
    }

    protected void fbp() {
        afm afm2 = this.nfm.gvx().acx(352);
        if (afm2 == null) {
            nhv.aav(5, "SFFortressSystemMainElementManager", "enableAttributeNotification() No Health Attribute!");
            return;
        }
        if (!(afm2 instanceof afy)) {
            nhv.aav(5, "SFFortressSystemMainElementManager", "enableAttributeNotification() Health NOT limited float attribute");
            return;
        }
        afy afy2 = (afy)afm2;
        afy2.acd(true);
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
        if (afu2.getType() != 352) {
            return;
        }
        if (sFPhysicalObject.gvz() != null) {
            float f = afu2.aom() / sFPhysicalObject.gvz().adc(352);
        }
    }

    private void fbq() {
        if (this.nfn == null) {
            return;
        }
        if (this.ngc + 300.0 > this.MessageDelegator.fcs().TotalTime) {
            return;
        }
        this.fbj();
        this.fbe();
    }

    private void eeb() {
        if (this.nfo == null) {
            return;
        }
        if (this.ngb > 0.0) {
            return;
        }
        this.fbn();
        assert (this.nfo != null);
        this.fbk();
        this.nfl.fbz();
        this.fbh();
        if (this.nfl.fcj() != null) {
            fmw fmw2 = (fmw)this.MessageDelegator.aap(24839, this.getGUID(), this.nfl.fcj());
            fmw2.afnn = 1;
            fmw2.lzm = this.getGUID();
            this.MessageDelegator.abd(fmw2);
        }
    }

    public final double fbr() {
        return this.ngb;
    }

    public final void adq(double d) {
        this.ngb = d;
    }

    public boolean ehz() {
        return this.ngb <= 0.0;
    }

    public boolean fbs() {
        return this.nfn != null;
    }

    public void adr(double d) {
        if (this.ehz() || this.fbs()) {
            return;
        }
        this.ngb += d;
        if (this.ngb < 0.0) {
            this.ngb = 60.0;
        }
        this.fbm();
        this.nfl.fcc();
    }
}

