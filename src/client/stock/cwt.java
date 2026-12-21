// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cwt
extends cgf
implements cgj {
    private String hpa = "";
    private String hpb = "";
    private String hpc = "";
    private String hpd = "";
    private String hpe = "";
    private String hpf = "";
    private String hpg = "";
    private String hyu = "";
    private String hyv = "";
    private static final float sdo = 1.0f;
    private SFSpecialEffectAudio3DAtom scr = null;
    private SFSpecialEffectAudio3DAtom scs = null;
    private SFSpecialEffectAudio3DAtom sct = null;
    private SFSpecialEffectAudio3DAtom scu = null;
    private SFSpecialEffectAudio3DAtom scv = null;
    private SFSpecialEffectAudio3DAtom scw = null;
    private SFSpecialEffectAudio3DAtom scx = null;
    private SFSpecialEffectMeshAtom sdp = null;
    private SFSpecialEffectMeshAtom sdq = null;
    private static final int sdr = 0;
    private static final int sds = 1;
    private static final int sdt = 2;
    private static final int sdu = 3;
    private int sdc = 0;
    private List scc = ner.rzj();
    private List sdv = ner.rzj();
    private cjm sdd = null;
    private SFVector3 sde = null;
    private SFVector3 sdf = null;
    private static final int sdw = 25;
    private float[] sdh = new float[25];
    private boolean aih = true;
    private boolean sdj = false;
    private boolean sdx = false;
    private boolean sdy = false;
    private double fqg = -100.0;
    private static final double sdz = (double)0.1f;
    mnj sea = null;
    mnj seb = null;
    private static float MaxDistance = 50.0f;
    private static float MinDistance = 5.0f;
    private static int InsideConeAngle = 360;
    private static int OutsideConeAngle = 360;
    private static SFVector3 ConeOrientation = new SFVector3(0.0f, 1.0f, 0.0f);
    private static long ConeOutsideVolume = 0L;
    private static boolean Looping = false;
    private static boolean PlayingOnce = false;
    private bbm sec = null;

    public cwt(bbm bbm2) {
        assert (bbm2 != null);
        this.sec = bbm2;
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (this.sdd != null);
        this.hmo();
        this.hmt();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.aih) {
            assert (this.sdd != null);
            this.sde = this.sdd.gav();
            this.sdf = this.sdd.gav();
            this.sdf.y = 0.0f;
            for (int i = 0; i < 25; ++i) {
                this.sdh[i] = 0.0f;
            }
            this.aih = false;
            if (this.sdp != null) {
                this.sea = (mnj)this.MessageDelegator.aae(3589);
                this.sea.bjk(false);
                this.sea.avf(false);
                this.sea.blu(this.GUID);
                this.sea.ahm(this.sdp.getGUID());
                this.sea.aaa(new nmh());
                this.sea.aab(new nmh());
                this.sea.dtn(1);
            }
            if (this.sdq != null) {
                this.seb = (mnj)this.MessageDelegator.aae(3589);
                this.seb.bjk(false);
                this.seb.avf(false);
                this.seb.blu(this.GUID);
                this.seb.ahm(this.sdq.getGUID());
                this.seb.aaa(new nmh());
                this.seb.aab(new nmh());
                this.seb.dtn(1);
            }
        }
        this.hmu();
        this.hmr();
        if (this.fqg + (double)0.1f > sFGameTime.TotalTime) {
            return;
        }
        this.fqg = sFGameTime.TotalTime;
        this.bka();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        super.receiveResponse(sFResponseBase);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.hmp();
        this.hmv();
    }

    public void hmm() {
        this.sdj = true;
        this.bkx(2);
    }

    public void hmn() {
        this.sdj = false;
        this.bkx(1);
    }

    private void hmo() {
        if (this.hpa != null) {
            this.scr = this.aai(this.hpa, true);
            this.aaa(this.scr);
        }
        if (this.hpb != null) {
            this.scs = this.aai(this.hpb, true);
            this.aaa(this.scs);
        }
        if (this.hpc != null) {
            this.sct = this.aai(this.hpc, false);
            this.aaa(this.sct);
        }
        if (this.hpd != null) {
            this.scu = this.aai(this.hpd, false);
            this.aaa(this.scu);
        }
        if (this.hpe != null) {
            this.scv = this.aai(this.hpe, false);
            this.aaa(this.scv);
        }
        if (this.hpf != null) {
            this.scw = this.aai(this.hpf, false);
            this.aaa(this.scw);
        }
        if (this.hpg != null) {
            this.scx = this.aai(this.hpg, true);
            this.aaa(this.scx);
        }
    }

    private void hmt() {
        if (this.hyu != null && !this.hyu.equals("")) {
            this.sdp = this.apb(this.hyu);
        }
        if (this.hyv != null && !this.hyv.equals("")) {
            this.sdq = this.apb(this.hyv);
        }
    }

    private void hmu() {
        if (this.sdx) {
            return;
        }
        if (this.sdp != null && this.sdp.isResourceAssembledOK()) {
            this.sdx = true;
            this.aaa(this.sdp);
        }
        if (this.sdq != null && this.sdq.isResourceAssembledOK()) {
            this.sdx = true;
            this.aaa(this.sdq);
        }
    }

    private void hmp() {
        if (this.scr != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.scr);
        }
        if (this.scs != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.scs);
        }
        if (this.sct != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.sct);
        }
        if (this.scu != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.scu);
        }
        if (this.scv != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.scv);
        }
        if (this.scw != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.scw);
        }
        if (this.scx != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.scx);
        }
        this.hmq();
    }

    private void hmv() {
        if (this.sdq != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.sdq);
        }
        if (this.sdp != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.sdp);
        }
        this.hmw();
    }

    private SFSpecialEffectAudio3DAtom aai(String string, boolean bl) {
        if (SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector() == null) {
            nhv.aav(5, "SFWaterVesselSFXManager", "setupAudio(): SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector() == null");
            assert (false);
            return null;
        }
        if (SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator() == null) {
            nhv.aav(5, "SFWaterVesselSFXManager", "setupAudio(): SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator() == null");
            assert (false);
            return null;
        }
        SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(4);
        sFSpecialEffectAudio3DAtom.setGUID(SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator().kbu());
        sFSpecialEffectAudio3DAtom.setAutoStartPlayWhenAssembled(false);
        sFSpecialEffectAudio3DAtom.setActive(true);
        sFSpecialEffectAudio3DAtom.setConeOrientation(ConeOrientation);
        sFSpecialEffectAudio3DAtom.setConeOutsideVolume(ConeOutsideVolume);
        sFSpecialEffectAudio3DAtom.setInsideConeAngle(InsideConeAngle);
        sFSpecialEffectAudio3DAtom.setLooping(bl);
        sFSpecialEffectAudio3DAtom.setPlaying(false);
        sFSpecialEffectAudio3DAtom.setMaxDistance(MaxDistance);
        sFSpecialEffectAudio3DAtom.setMinDistance(MinDistance);
        sFSpecialEffectAudio3DAtom.setMode(0);
        sFSpecialEffectAudio3DAtom.setOutsideConeAngle(OutsideConeAngle);
        sFSpecialEffectAudio3DAtom.setPlayingOnce(PlayingOnce);
        sFSpecialEffectAudio3DAtom.setVelocity(new SFVector3());
        sFSpecialEffectAudio3DAtom.setXMLFileName(string);
        sFSpecialEffectAudio3DAtom.setAudioPosition(this.sdd.gav());
        SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator().aaa(sFSpecialEffectAudio3DAtom);
        return sFSpecialEffectAudio3DAtom;
    }

    private SFSpecialEffectMeshAtom apb(String string) {
        if (SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector() == null) {
            nhv.aav(5, "SFWaterVesselSFXManager", "setupMesh(): SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector() == null");
            assert (false);
            return null;
        }
        if (SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator() == null) {
            nhv.aav(5, "SFWaterVesselSFXManager", "setupMesh(): SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator() == null");
            assert (false);
            return null;
        }
        SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = (SFSpecialEffectMeshAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(11);
        sFSpecialEffectMeshAtom.setGUID(SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator().kbu());
        sFSpecialEffectMeshAtom.setActive(true);
        sFSpecialEffectMeshAtom.setDefaultValues();
        sFSpecialEffectMeshAtom.setMeshXML(string);
        if (this.sdd != null) {
            sFSpecialEffectMeshAtom.setPosition(this.sdd.gav());
            sFSpecialEffectMeshAtom.setRotation(this.sdd.gax());
        }
        sFSpecialEffectMeshAtom.setDiffuseColor(SFColorRGBA.BRIGHT_WHITE);
        SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator().aaa(sFSpecialEffectMeshAtom);
        return sFSpecialEffectMeshAtom;
    }

    private void aaa(SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom) {
        if (sFSpecialEffectAudio3DAtom == null) {
            return;
        }
        mld mld2 = (mld)this.MessageDelegator.aae(776);
        mld2.ayg(false);
        mld2.avf(false);
        mld2.bjk(false);
        mld2.bnb(true);
        mld2.blu(this.GUID);
        mld2.bim(this.sdd.getGUID());
        mld2.bin(sFSpecialEffectAudio3DAtom.getGUID());
        mld2.axs(this.MessageDelegator.kbu());
        mld2.abu(new SFVector3());
        mld2.aac(new nir());
        mld2.drp(9);
        this.scc.add(mld2.hlj());
        this.MessageDelegator.aaa(mld2);
    }

    private void aaa(SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom) {
        mlg mlg2 = (mlg)this.MessageDelegator.aae(782);
        mlg2.ayg(false);
        mlg2.blu(this.getGUID());
        mlg2.avf(false);
        mlg2.bjk(false);
        mlg2.bim(this.sdd.gau());
        mlg2.bin(sFSpecialEffectMeshAtom.getGUID());
        mlg2.axs(this.MessageDelegator.kbu());
        mlg2.blzl = 16;
        mlg2.DeltaPos = new SFVector3();
        mlg2.DeltaRot = new nir();
        mlg2.gsw = false;
        this.MessageDelegator.aaa(mlg2);
        mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
        mlh2.ayg(false);
        mlh2.blu(this.getGUID());
        mlh2.bjk(false);
        mlh2.avf(false);
        mlh2.bim(this.sdd.gau());
        mlh2.bin(sFSpecialEffectMeshAtom.getGUID());
        mlh2.axs(mlg2.hlj());
        mlh2.DeltaPos = mlg2.DeltaPos;
        mlh2.DeltaRot = mlg2.DeltaRot;
        mlh2.blzl = 128;
        this.sdv.add(mlh2);
    }

    private void hmw() {
        for (mlh mlh2 : this.sdv) {
            mlh2.blzl = 1;
            this.MessageDelegator.aaa(mlh2);
        }
        this.sdv.clear();
    }

    private void hmq() {
        for (SFGUID sFGUID : this.scc) {
            mld mld2 = (mld)this.MessageDelegator.aae(776);
            mld2.ayg(false);
            mld2.avf(false);
            mld2.bjk(false);
            mld2.blu(this.GUID);
            mld2.bim(this.sdd.getGUID());
            mld2.bin(this.sdd.getGUID());
            mld2.axs(sFGUID);
            mld2.drp(2);
            this.MessageDelegator.aaa(mld2);
        }
        this.scc.clear();
    }

    private void hmr() {
        nmh nmh2;
        float f;
        if (this.MessageDelegator.fcs().FrameTime <= 0.0) {
            return;
        }
        float f2 = this.sec.getMaxVelocity();
        this.sdf.subtract(this.sdd.gaw());
        this.sdf.y = 0.0f;
        this.sdf.multiply((float)(1.0 / this.MessageDelegator.fcs().FrameTime));
        float f3 = 0.0f;
        for (int i = 24; i > 0; --i) {
            this.sdh[i] = this.sdh[i - 1];
            f3 += this.sdh[i];
        }
        float f4 = this.sdf.length();
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 > f2) {
            f4 = f2;
        }
        this.sdh[0] = f = f4 / f2;
        f3 += f;
        assert ((f3 /= 25.0f) >= 0.0f);
        float f5 = nhd.lerp(0.15f, 1.0f, f3);
        float f6 = 0.2f;
        float f7 = nhd.lerp(0.1f, 0.8f, f3);
        float f8 = 1.0f;
        float f9 = nhd.lerp(0.15f, 1.0f, f3);
        float f10 = 0.3f;
        float f11 = nhd.lerp(0.1f, 1.0f, f3);
        float f12 = 1.0f;
        if (f3 <= 1.0E-5f) {
            f10 = 0.1f;
            f8 = 0.0f;
            f12 = 0.0f;
        }
        if (this.sea != null) {
            nmh2 = this.sea.kez();
            nmh2.x = f5;
            nmh2.y = f7;
            nmh2.z = f6;
            nmh2.btms = f8;
            this.MessageDelegator.aaa(this.sea);
        }
        if (this.seb != null) {
            nmh2 = this.seb.kez();
            nmh2.x = f9;
            nmh2.y = f11;
            nmh2.z = f10;
            nmh2.btms = f12;
            this.MessageDelegator.aaa(this.seb);
        }
        this.sdf = this.sdd.gav();
        this.sdf.y = 0.0f;
    }

    private void bka() {
        if (this.sdd.gaw().equals(this.sde)) {
            if (this.sdj) {
                this.bkx(2);
            } else {
                this.bkx(1);
            }
        } else {
            this.bkx(3);
            this.sde = this.sdd.gav();
        }
    }

    private void bkx(int n) {
        switch (n) {
            case 2: {
                if (this.sdc == 2) break;
                if (this.sdc == 3) {
                    if (this.scx != null) {
                        this.scx.stopAndReset();
                    }
                    if (this.scw != null) {
                        this.scw.play();
                    }
                    if (this.scs != null) {
                        this.scs.play();
                    }
                } else if (this.sdc == 1) {
                    if (this.scr != null) {
                        this.scr.stopAndReset();
                    }
                    if (this.scs != null) {
                        this.scs.play();
                    }
                    if (this.sct != null) {
                        this.sct.play();
                    }
                }
                this.sdc = 2;
                break;
            }
            case 1: {
                if (this.sdc == 1) break;
                if (this.sdc == 2) {
                    if (this.scu != null) {
                        this.scu.play();
                    }
                    if (this.scs != null) {
                        this.scs.stopAndReset();
                    }
                    if (this.scr != null) {
                        this.scr.play();
                    }
                } else if (this.sdc == 3) {
                    if (this.scx != null) {
                        this.scx.stopAndReset();
                    }
                    if (this.scu != null) {
                        this.scu.play();
                    }
                    if (this.scr != null) {
                        this.scr.play();
                    }
                }
                this.sdc = 1;
                break;
            }
            case 3: {
                if (this.sdc == 3) break;
                if (this.sdc == 2) {
                    if (this.scs != null) {
                        this.scs.stopAndReset();
                    }
                    if (this.scv != null) {
                        this.scv.play();
                    }
                    if (this.scx != null) {
                        this.scx.play();
                    }
                } else if (this.sdc == 1) {
                    if (this.scr != null) {
                        this.scr.stopAndReset();
                    }
                    if (this.sct != null) {
                        this.sct.play();
                    }
                    if (this.scx != null) {
                        this.scx.play();
                    }
                }
                this.sdc = 3;
                break;
            }
            default: {
                assert (false) : "UNKNOWN STATE";
                break;
            }
        }
    }

    public String cma() {
        return this.hpb;
    }

    public void afz(String string) {
        this.hpb = string;
    }

    public String cmb() {
        return this.hpa;
    }

    public void aga(String string) {
        this.hpa = string;
    }

    public String cmc() {
        return this.hpg;
    }

    public void agb(String string) {
        this.hpg = string;
    }

    public String cmd() {
        return this.hpc;
    }

    public void agc(String string) {
        this.hpc = string;
    }

    public String cme() {
        return this.hpe;
    }

    public void agd(String string) {
        this.hpe = string;
    }

    public String cmf() {
        return this.hpd;
    }

    public void age(String string) {
        this.hpd = string;
    }

    public String cmg() {
        return this.hpf;
    }

    public void agf(String string) {
        this.hpf = string;
    }

    public String cpf() {
        return this.hyv;
    }

    public void agr(String string) {
        this.hyv = string;
    }

    public String cpg() {
        return this.hyu;
    }

    public void ags(String string) {
        this.hyu = string;
    }

    public cjm hms() {
        return this.sdd;
    }

    public void aaa(cjm cjm2) {
        this.sdd = cjm2;
    }
}

