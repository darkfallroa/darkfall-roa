// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.input.SFCameraControllerTypes;
import spenefett.input.gamelogic.SFCameraManager;
import spenefett.input.gamelogic.SFCameraManager$CameraControllerTypes;
import spenefett.input.gamelogic.SFGamelogicActionHandler;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cyk
extends cyj {
    private nso soc = null;
    private float sod = 0.0f;
    private float soe = 0.0f;
    private SFGUID sof = null;
    private SFGUID sog = null;
    private SFGUID soh = null;
    private nir soi = new nir();
    private SFVector3 soj = new SFVector3();
    private static float sok = 0.06666667f;
    private float sol = 0.0f;
    private cki som = null;
    private cki son = null;
    List soo = ner.rzj();
    SFGUID sop = null;
    private rmq cobt = null;
    private rmi cobu = null;
    private rmg cobv = null;
    private SFVector3 cobw = null;
    private boolean cobx = false;
    private rml coby = null;
    private boolean cobz = false;
    private float coca = 0.0f;
    private float cocb = 0.0f;
    private double cocc = 0.0;
    private boolean cocd = true;
    private double coce = -1.0;
    private float cocf = Float.NaN;
    private float cocg = Float.NaN;

    public cyk() {
        super(false);
        if (!SFDarkfallConfig.saf() || SFDarkfallConfig.sah()) {
            this.som = new cki(false);
            this.son = new cki(false);
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.xbs();
        if (this.som != null) {
            this.som.cleanUp();
        }
        if (this.son != null) {
            this.son.cleanUp();
        }
        for (SFGUID sFGUID : this.soo) {
            gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
            gsm2.ajtn = 1;
            gsm2.hjp = sFGUID;
            this.MessageDelegator.abd(gsm2);
        }
        this.soo.clear();
        if (this.sop != null) {
            gsm gsm3 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
            gsm3.ajtn = 1;
            gsm3.hjp = this.sop;
            this.MessageDelegator.abd(gsm3);
            this.sop = null;
        }
    }

    private SFGUID ayj(SFGUID sFGUID) {
        return net.acu(sFGUID, this.adp);
    }

    @Override
    public SFCameraControllerTypes hpo() {
        return SFCameraControllerTypes.CAMERA_POS_ROT_RELATION;
    }

    public void ayl(SFGUID sFGUID) {
        if (this.hrl() == null) {
            return;
        }
        if (this.hrl().ghg() > 0) {
            this.sop = this.MessageDelegator.azx(net.bpfw);
            gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
            gsk2.SpecialEffectType = this.hrl().ghg();
            gsk2.hjp = this.sop;
            gsk2.TargetObjectGUID = this.gdz().getGUID();
            gsk2.TargetPosition = this.gdz().gav();
            gsk2.SourceObjectGUID = sFGUID;
            gsk2.ajtk = 1;
            this.MessageDelegator.abd(gsk2);
        }
    }

    public void hro() {
        if (this.sop != null) {
            gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
            gsm2.ajtn = 1;
            gsm2.hjp = this.sop;
            this.MessageDelegator.abd(gsm2);
            this.sop = null;
        }
    }

    @Override
    public void gwm() {
        super.gwm();
        cks cks2 = (cks)SFGamelogicInfo.scj().get(this.getResourceType());
        if (cks2 == null) {
            assert (false) : "No CannonInfo for this: " + this.gwa();
            return;
        }
        this.aaa(cks2);
        if (this.som != null) {
            this.som.setMessageDelegator(this.MessageDelegator);
            this.som.aad(this.gdz());
            this.som.aaf("AttachPoint_Gun Damage 01", 10, this.snz.ggo());
            float f = this.gvx().adc(352);
            afu afu2 = this.gvx().adb(352);
            if (afu2 != null) {
                this.som.aab(afu2, f);
            }
        }
    }

    @Override
    public void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, SFVector3 sFVector3, nir nir2, cjc cjc2) {
        afk afk2;
        this.sof = sFGUID;
        this.sog = sFGUID2;
        this.soh = sFGUID3;
        super.aaa(sFGUID, sFGUID2, sFGUID3, sFVector3, nir2, cjc2);
        Map map2 = afl.acb(cjc2.getFileName());
        if (map2 != null && (afk2 = (afk)map2.get("AttachPoint_Gun Base Gun")) != null) {
            this.aer(afk2.amy());
            this.aat(new nir(afk2.getRotation()));
        }
        if (this.son != null) {
            this.son.setMessageDelegator(this.MessageDelegator);
            this.son.aad(cjc2);
            this.son.aaf("AttachPoint_Gun Damage 01", 10, this.snz.ggo());
            float f = this.gvx().adc(352);
            afu afu2 = this.gvx().adb(352);
            if (afu2 != null) {
                this.son.aab(afu2, f);
            }
        }
    }

    @Override
    public void aad(afu afu2, float f) {
        if (afu2.getType() == 352) {
            this.aag(afu2);
        }
        super.aad(afu2, f);
    }

    private void aag(afu afu2) {
        float f = this.gvx().adc(352);
        if (this.som != null) {
            this.som.aab(afu2, f);
        }
        if (this.son != null) {
            this.son.aab(afu2, f);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.amq(sFGameTime.TotalTime);
        if (this.soc != null) {
            if (this.sof == null) {
                return;
            }
            this.soc.azn((float)sFGameTime.FrameTime);
            this.cocb = this.coca > 0.0f ? this.soc.svg() : 0.0f;
            float f = this.coca > 0.0f ? 0.0f : this.soc.svg();
            SFVector3 sFVector3 = new SFVector3(f, this.soc.svf(), 0.0f);
            if (!sFVector3.equals(this.soj)) {
                nir nir2;
                this.soj = new SFVector3(sFVector3);
                SFVector3 sFVector32 = this.hlf().shq();
                sFVector3.add(sFVector32);
                this.soi = nir2 = new nir(sFVector3);
                mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
                mlh2.acom = false;
                mlh2.ajnu = false;
                mlh2.DeltaRot = nir2;
                mlh2.RelationGUID = this.sof;
                mlh2.qqb = this.sog;
                mlh2.qqc = this.soh;
                mlh2.DeltaPos = this.hle();
                mlh2.afs = this.getGUID();
                mlh2.blzl = 256;
                this.MessageDelegator.aaa(mlh2);
            }
        }
        this.fcd();
    }

    private void abp(SFGameTime sFGameTime) {
        if ((double)(this.sol + sok) > sFGameTime.TotalTime) {
            return;
        }
        this.sol = (float)sFGameTime.TotalTime;
        this.ssh = true;
        gnr gnr2 = (gnr)this.MessageDelegator.aap(777, this.getGUID(), this.ayj(this.getGUID()));
        gnr2.Rotation = this.soi;
        this.MessageDelegator.abd(gnr2);
    }

    @Override
    public void aap(SFVector3 sFVector3, nir nir2) {
        this.ssf = sFVector3;
        this.ssg = nir2;
        this.abp(this.MessageDelegator.fcs());
    }

    private void fcd() {
        if (this.sku) {
            return;
        }
        if (this.snz == null) {
            return;
        }
        if (this.snz.ggw()) {
            this.sku = true;
            return;
        }
        if (this.gdz() == null) {
            return;
        }
        Map map2 = afl.acb(this.gdz().getFileName());
        assert (map2 != null);
        afk afk2 = (afk)map2.get("AttachPoint_Gun Camera");
        assert (afk2 != null);
        this.ssi = afk2.amy();
        this.ssk = new nir(afk2.getRotation());
        this.sku = true;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (this.cobu != null && this.cobu.aaf(sFResponseBase)) {
            return;
        }
        if (this.coby != null && this.coby.aaf(sFResponseBase)) {
            return;
        }
        super.receiveResponse(sFResponseBase);
    }

    public SFVector3 xbp() {
        nir nir2 = this.xbq();
        if (this.ssf == null || nir2 == null) {
            return null;
        }
        SFVector3 sFVector3 = new SFVector3(this.ssf);
        SFVector3 sFVector32 = this.xbx();
        if (sFVector32 != null) {
            sFVector3.add(nir2.akc(new SFVector3(sFVector32)));
        }
        return sFVector3;
    }

    public nir xbq() {
        if (this.ssg == null) {
            return null;
        }
        if (this.coca > 0.0f && this.cocb != 0.0f) {
            return rmr.aaa(this.ssg, this.cocb);
        }
        return this.ssg;
    }

    public void bwy(boolean bl) {
        this.cobz = bl;
    }

    public rmg xbr() {
        return this.cobv;
    }

    public void xbs() {
        if (this.cobu != null) {
            this.cobu.xch();
        }
        this.cobu = null;
        this.cobv = null;
        if (this.coby != null) {
            this.coby.xch();
        }
        this.coby = null;
        this.cocb = 0.0f;
        if (this.soc != null && this.soc.xzp()) {
            this.soc.yss();
        }
    }

    private void xbt() {
        this.xbs();
        this.cobt = rmq.aaa(this.snz, null);
        if (this.cobt.coff != 1) {
            return;
        }
        SFGUID[] sFGUIDArray = this.xby();
        this.cobu = new rmi(rmn.aaf(this.MessageDelegator), this.getGUID(), sFGUIDArray);
        if (this.cobz) {
            this.coby = new rml(rmn.aaf(this.MessageDelegator), this.getGUID(), sFGUIDArray);
        }
    }

    private void amq(double d) {
        if (this.cobu == null) {
            return;
        }
        SFVector3 sFVector3 = this.xbp();
        if (sFVector3 == null) {
            return;
        }
        nir nir2 = this.xbq();
        SFVector3 sFVector32 = nir2.akc(new SFVector3(0.0f, 0.0f, 1.0f));
        sFVector32.normalize();
        this.cobv = rmg.aaa(this.cobt, sFVector3, sFVector32, 24);
        int n = 0;
        if (this.soc != null && this.coby != null && rmf.aaa(this.cobz, this.xbw(), this.snz.ggf(), this.xbv())) {
            n = this.aaa(d, sFVector3, nir2, sFVector32);
        } else if (this.soc != null && this.soc.xzp()) {
            this.soc.yss();
        }
        this.cobu.aaa(d, this.cobv, n);
    }

    private int aaa(double d, SFVector3 sFVector3, nir nir2, SFVector3 sFVector32) {
        dou dou2 = SFSpecialEffect.getSpecialEffectCameraManager();
        if (dou2 == null || dou2.jcs() == null) {
            return 0;
        }
        SFVector3 sFVector33 = dou2.getCameraReadOnlyPosition();
        SFVector3 sFVector34 = dou2.getCameraDirectionReadOnly();
        if (sFVector33 == null || sFVector34 == null) {
            return 0;
        }
        float f = this.cobt.cofi > 0.0f ? this.cobt.cofi : 400.0f;
        this.coby.aaa(d, sFVector33, sFVector34, f);
        SFVector3 sFVector35 = this.coby.aaf(sFVector33, sFVector34, f);
        rms rms2 = rmr.aaa(sFVector3, sFVector35, this.cobt, sFVector32);
        float[] fArray = rmr.aaa(this.soc, this.aaa(d, nir2), rms2.cofs);
        rmh rmh2 = this.cobu.xcg();
        int n = rmr.aaa(true, rms2.coft, this.soc.yst(), rmh2 == null ? null : rmh2.cocv, sFVector35, this.cobt.cofj);
        return n;
    }

    private nir aaa(double d, nir nir2) {
        nir nir3 = this.xbu();
        if (!this.cocd || nir3 == null || this.soc == null) {
            return nir2;
        }
        float f = this.coca > 0.0f ? 0.0f : this.soc.svg();
        nir nir4 = rmr.aaa(nir3, this.hlf().shq(), f, this.soc.svf());
        if (this.coca > 0.0f && this.soc.svg() != 0.0f) {
            nir4 = rmr.aaa(nir4, this.soc.svg());
        }
        boolean bl = this.soc.svf() == this.cocf && this.soc.svg() == this.cocg;
        this.cocf = this.soc.svf();
        this.cocg = this.soc.svg();
        if (!bl) {
            this.coce = -1.0;
        } else if (nir2 != null) {
            boolean bl2;
            SFVector3 sFVector3 = nir4.akc(new SFVector3(0.0f, 0.0f, 1.0f));
            SFVector3 sFVector32 = nir2.akc(new SFVector3(0.0f, 0.0f, 1.0f));
            float f2 = (sFVector3.x * sFVector32.x + sFVector3.y * sFVector32.y + sFVector3.z * sFVector32.z) / Math.max(1.0E-6f, sFVector3.length() * sFVector32.length());
            boolean bl3 = bl2 = Math.acos(Math.max(-1.0f, Math.min(1.0f, f2))) > 0.05;
            if (!bl2) {
                this.coce = -1.0;
            } else if (this.coce < 0.0) {
                this.coce = d;
            } else if (d - this.coce > 1.0) {
                this.cocd = false;
                nhv.aav(4, "SFGunClient", "commandedBarrel() predicted barrel disagrees with the engine pose for " + this.gwa() + " - following the reported pose from now on");
                return nir2;
            }
        }
        return nir4;
    }

    private nir xbu() {
        SFObject sFObject;
        SFObject sFObject2 = sFObject = this.hlg() == null ? null : this.MessageDelegator.aad(this.hlg());
        if (!(sFObject instanceof SFPhysicalObject) || ((SFPhysicalObject)sFObject).gdz() == null) {
            return null;
        }
        return ((SFPhysicalObject)sFObject).gdz().gax();
    }

    private float xbv() {
        return this.coca > 0.0f ? this.coca : this.snz.gge();
    }

    private boolean xbw() {
        try {
            SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.bpbg);
            if (!(sFObject instanceof SFGamelogicActionHandler)) {
                return false;
            }
            SFCameraManager sFCameraManager = ((SFGamelogicActionHandler)sFObject).qir();
            return sFCameraManager != null && sFCameraManager.aab(SFCameraManager$CameraControllerTypes.GUNTANK_ALTERNATIVE_VIEW);
        }
        catch (RuntimeException runtimeException) {
            return false;
        }
    }

    private SFVector3 xbx() {
        if (this.cobx) {
            return this.cobw;
        }
        if (this.gdz() == null) {
            return null;
        }
        this.cobx = true;
        Map map2 = afl.acb(this.gdz().getFileName());
        afk afk2 = map2 == null ? null : (afk)map2.get("AttachPoint_Gun Shoot");
        this.cobw = afk2 == null ? null : new SFVector3(afk2.amy());
        return this.cobw;
    }

    private SFGUID[] xby() {
        ArrayList arrayList = ner.rzj();
        cyk.aae(arrayList, this.sog);
        cyk.aae(arrayList, this.soh);
        if (this.gdz() != null) {
            cyk.aae(arrayList, this.gdz().gau());
        }
        cyk.aae(arrayList, this.bwh(this.hlg()));
        try {
            SFSystemObjectSpace sFSystemObjectSpace = (SFSystemObjectSpace)this.MessageDelegator.kbw().kbs().beo(net.bowd);
            if (sFSystemObjectSpace != null && sFSystemObjectSpace.kdm() != null) {
                cyk.aae(arrayList, this.bwh(sFSystemObjectSpace.kdm().aadx));
            }
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
        return arrayList.toArray(new SFGUID[arrayList.size()]);
    }

    private SFGUID bwh(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        SFObject sFObject = this.MessageDelegator.aad(sFGUID);
        if (!(sFObject instanceof SFPhysicalObject) || ((SFPhysicalObject)sFObject).gdz() == null) {
            return null;
        }
        return ((SFPhysicalObject)sFObject).gdz().gau();
    }

    private static void aae(List list, SFGUID sFGUID) {
        if (sFGUID != null && !list.contains(sFGUID)) {
            list.add(sFGUID);
        }
    }

    public boolean hrp() {
        return this.soa + this.snx < this.MessageDelegator.fcs().TotalTime;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 8452: {
                if (!this.hrp()) break;
                if (this.ssg == null) {
                    return;
                }
                if (this.ssf == null) {
                    return;
                }
                fqn fqn2 = (fqn)this.MessageDelegator.aap(8452, this.getGUID(), net.acu(this.getGUID(), this.adp));
                fqn2.Rotation = this.ssg;
                fqn2.Position = this.ssf;
                this.MessageDelegator.abc(fqn2);
                this.soa = this.MessageDelegator.fcs().TotalTime;
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public boolean ggw() {
        assert (this.snz != null);
        return this.snz.ggw();
    }

    @Override
    public void hpu() {
        mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
        mlh2.acom = false;
        mlh2.ajnu = false;
        mlh2.DeltaRot = this.hlf();
        mlh2.RelationGUID = this.sof;
        mlh2.qqb = this.sog;
        mlh2.qqc = this.soh;
        mlh2.DeltaPos = this.hle();
        mlh2.afs = this.getGUID();
        mlh2.blzl = 256;
        this.MessageDelegator.aaa(mlh2);
        this.soc = new nso();
        assert (this.snz != null);
        this.soc.azd(this.snz.ggf());
        this.soc.azi(this.snz.gge());
        this.coca = rmm.aab(this.snz);
        if (this.coca > 0.0f) {
            this.soc.azi(this.coca);
        }
        this.soc.azj(this.snz.ggb());
        this.soc.aze(this.snz.ggb());
        this.soc.azk(this.snz.ggb());
        this.soc.azf(this.snz.ggb());
        this.soc.azc(this.snz.ggd());
        this.soc.azh(this.snz.ggd());
        float f = 40.0f;
        this.soc.azb(f);
        this.soc.azg(f);
        cjm cjm2 = (cjm)this.gdz();
        assert (cjm2.gdb() != null);
        cjm2.gdb().ges();
        this.sod = 0.0f;
        this.soe = 0.0f;
        this.xbt();
    }

    @Override
    public void hpv() {
        this.soc = null;
        this.xbs();
        cjm cjm2 = (cjm)this.gdz();
        if (cjm2 == null) {
            return;
        }
        if (cjm2.gdb() == null) {
            return;
        }
        cjm2.gdb().get();
        mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
        mlh2.acom = false;
        mlh2.ajnu = false;
        mlh2.DeltaRot = this.hlf();
        mlh2.RelationGUID = this.sof;
        mlh2.qqb = this.sog;
        mlh2.qqc = this.soh;
        mlh2.DeltaPos = this.hle();
        mlh2.afs = this.getGUID();
        mlh2.blzl = 256;
        this.MessageDelegator.aaa(mlh2);
    }

    @Override
    public void acx(SFVector3 sFVector3) {
    }

    @Override
    public void aab(SFVector3 sFVector3, SFVector3 sFVector32, SFVector3 sFVector33) {
        if (this.soc != null) {
            float f = sFVector32.y;
            float f2 = sFVector32.x;
            this.soe = sFVector32.y;
            this.sod = sFVector32.x;
            this.soc.ayz(f);
            this.soc.aza(f2);
        }
    }
}

