// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cws
extends cgf
implements cgj {
    private String hpa = null;
    private String hpb = null;
    private String hpc = null;
    private String hpd = null;
    private String hpe = null;
    private String hpf = null;
    private String hpg = null;
    private static final float scq = 1.0f;
    private SFSpecialEffectAudio3DAtom scr = null;
    private SFSpecialEffectAudio3DAtom scs = null;
    private SFSpecialEffectAudio3DAtom sct = null;
    private SFSpecialEffectAudio3DAtom scu = null;
    private SFSpecialEffectAudio3DAtom scv = null;
    private SFSpecialEffectAudio3DAtom scw = null;
    private SFSpecialEffectAudio3DAtom scx = null;
    private static final int scy = 0;
    private static final int scz = 1;
    private static final int sda = 2;
    private static final int sdb = 3;
    private int sdc = 0;
    private List scc = ner.rzj();
    private cjm sdd = null;
    private SFVector3 sde = null;
    private SFVector3 sdf = null;
    private static final int sdg = 25;
    private float[] sdh = new float[25];
    private float sdi = 1.0f;
    private boolean aih = true;
    private boolean sdj = false;
    private double fqg = -100.0;
    private static final double sdk = (double)0.1f;
    private boolean sdl = true;
    private float sdm = 0.1f;
    mnj ShaderMaterialRequest = null;
    private static float MaxDistance = 50.0f;
    private static float MinDistance = 5.0f;
    private static int InsideConeAngle = 360;
    private static int OutsideConeAngle = 360;
    private static SFVector3 ConeOrientation = new SFVector3(0.0f, 1.0f, 0.0f);
    private static long ConeOutsideVolume = 0L;
    private static boolean Looping = false;
    private static boolean PlayingOnce = false;

    @Override
    public void initialize() {
        super.initialize();
        assert (this.sdd != null);
        this.hmo();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.aih) {
            assert (this.sdd != null);
            this.sde = this.sdd.gav();
            this.sdf = this.sdd.gav();
            this.sdf.y = 0.0f;
            for (int i = 0; i < 25; ++i) {
                this.sdh[i] = this.sdm;
            }
            this.aih = false;
            this.ShaderMaterialRequest = (mnj)this.MessageDelegator.aae(3589);
            this.ShaderMaterialRequest.bjk(false);
            this.ShaderMaterialRequest.avf(false);
            this.ShaderMaterialRequest.blu(this.GUID);
            this.ShaderMaterialRequest.ahm(this.sdd.getGUID());
            this.ShaderMaterialRequest.dtn(2);
        }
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

    private SFSpecialEffectAudio3DAtom aai(String string, boolean bl) {
        if (SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector() == null) {
            nhv.aav(5, "SFVehicleSFXManager", "setupAudio(): SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector() == null");
            assert (false);
            return null;
        }
        if (SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator() == null) {
            nhv.aav(5, "SFVehicleSFXManager", "setupAudio(): SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator() == null");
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
    }

    private void hmr() {
        if (this.MessageDelegator.fcs().FrameTime <= 0.0) {
            return;
        }
        this.sdf.subtract(this.sdd.gaw());
        this.sdf.y = 0.0f;
        this.sdf.multiply((float)(1.0 / this.MessageDelegator.fcs().FrameTime));
        float f = 0.0f;
        for (int i = 24; i > 0; --i) {
            this.sdh[i] = this.sdh[i - 1];
            f += this.sdh[i];
        }
        float f2 = this.sdf.length();
        float f3 = f2 * this.sdi;
        if (f3 < this.sdm) {
            f3 = this.sdm;
        }
        this.sdh[0] = f3;
        f += f3;
        assert ((f /= 25.0f) >= 0.0f);
        this.ShaderMaterialRequest.abu(f);
        this.MessageDelegator.aaa(this.ShaderMaterialRequest);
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
                } else if (this.sdc == 0 && this.scs != null) {
                    this.scs.play();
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
                } else if (this.sdc == 0 && this.scr != null) {
                    this.scr.play();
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
                } else if (this.sdc == 0 && this.scx != null) {
                    this.scx.play();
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

    public cjm hms() {
        return this.sdd;
    }

    public void aaa(cjm cjm2) {
        this.sdd = cjm2;
    }
}

