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

public class lcm
extends esw
implements lct {
    private String iwm = null;
    private String iwn = null;
    private String iwo = null;
    private String iwp = null;
    private String iwq = null;
    private String iwr = null;
    private String iws = null;
    private static final float kLU = 1.0f;
    private SFSpecialEffectAudio3DAtom kLV = null;
    private SFSpecialEffectAudio3DAtom kLW = null;
    private SFSpecialEffectAudio3DAtom kLX = null;
    private SFSpecialEffectAudio3DAtom kLY = null;
    private SFSpecialEffectAudio3DAtom kLZ = null;
    private SFSpecialEffectAudio3DAtom kMa = null;
    private SFSpecialEffectAudio3DAtom kMb = null;
    private static final int kMe = 0;
    private static final int kMf = 1;
    private static final int cFt = 2;
    private static final int kMg = 3;
    private int kMh = 0;
    private List iI = kvs.cgy();
    private um kMj = null;
    private SFVector3 clQ = null;
    private SFVector3 kMk = null;
    private static final int kMl = 25;
    private float[] kMm = new float[25];
    private float kUS = 1.0f;
    private boolean vJ = true;
    private boolean kMn = false;
    private double ins = -100.0;
    private static final double kMq = (double)0.1f;
    private boolean kUT = true;
    private float kUU = 0.1f;
    li ShaderMaterialRequest = null;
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
        assert (this.kMj != null);
        this.cgQ();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vJ) {
            assert (this.kMj != null);
            this.clQ = this.kMj.getPosition();
            this.kMk = this.kMj.getPosition();
            this.kMk.y = 0.0f;
            for (int i2 = 0; i2 < 25; ++i2) {
                this.kMm[i2] = this.kUU;
            }
            this.vJ = false;
            this.ShaderMaterialRequest = (li)this.MessageDelegator.ef(3589);
            this.ShaderMaterialRequest.ey(false);
            this.ShaderMaterialRequest.mP(false);
            this.ShaderMaterialRequest.i(this.GUID);
            this.ShaderMaterialRequest.c(this.kMj.getGUID());
            this.ShaderMaterialRequest.aK(2);
        }
        this.cgX();
        if (this.ins + (double)0.1f > sFGameTime.TotalTime) {
            return;
        }
        this.ins = sFGameTime.TotalTime;
        this.cgY();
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
        this.cgT();
    }

    public void cgO() {
        this.kMn = true;
        this.Io(2);
    }

    public void cgP() {
        this.kMn = false;
        this.Io(1);
    }

    private void cgQ() {
        if (this.iwm != null) {
            this.kLV = this.t(this.iwm, true);
            this.a(this.kLV);
        }
        if (this.iwn != null) {
            this.kLW = this.t(this.iwn, true);
            this.a(this.kLW);
        }
        if (this.iwo != null) {
            this.kLX = this.t(this.iwo, false);
            this.a(this.kLX);
        }
        if (this.iwp != null) {
            this.kLY = this.t(this.iwp, false);
            this.a(this.kLY);
        }
        if (this.iwq != null) {
            this.kLZ = this.t(this.iwq, false);
            this.a(this.kLZ);
        }
        if (this.iwr != null) {
            this.kMa = this.t(this.iwr, false);
            this.a(this.kMa);
        }
        if (this.iws != null) {
            this.kMb = this.t(this.iws, true);
            this.a(this.kMb);
        }
    }

    private void cgT() {
        if (this.kLV != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.kLV);
        }
        if (this.kLW != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.kLW);
        }
        if (this.kLX != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.kLX);
        }
        if (this.kLY != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.kLY);
        }
        if (this.kLZ != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.kLZ);
        }
        if (this.kMa != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.kMa);
        }
        if (this.kMb != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.kMb);
        }
        this.cgW();
    }

    private SFSpecialEffectAudio3DAtom t(String string, boolean bl2) {
        if (SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector() == null) {
            dkh.c(5, "SFVehicleSFXManager", "setupAudio(): SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector() == null");
            assert (false);
            return null;
        }
        if (SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator() == null) {
            dkh.c(5, "SFVehicleSFXManager", "setupAudio(): SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator() == null");
            assert (false);
            return null;
        }
        SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(4);
        sFSpecialEffectAudio3DAtom.setGUID(SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator().DT());
        sFSpecialEffectAudio3DAtom.setAutoStartPlayWhenAssembled(false);
        sFSpecialEffectAudio3DAtom.setActive(true);
        sFSpecialEffectAudio3DAtom.setConeOrientation(ConeOrientation);
        sFSpecialEffectAudio3DAtom.setConeOutsideVolume(ConeOutsideVolume);
        sFSpecialEffectAudio3DAtom.setInsideConeAngle(InsideConeAngle);
        sFSpecialEffectAudio3DAtom.setLooping(bl2);
        sFSpecialEffectAudio3DAtom.setPlaying(false);
        sFSpecialEffectAudio3DAtom.setMaxDistance(MaxDistance);
        sFSpecialEffectAudio3DAtom.setMinDistance(MinDistance);
        sFSpecialEffectAudio3DAtom.setMode(0);
        sFSpecialEffectAudio3DAtom.setOutsideConeAngle(OutsideConeAngle);
        sFSpecialEffectAudio3DAtom.setPlayingOnce(PlayingOnce);
        sFSpecialEffectAudio3DAtom.setVelocity(new SFVector3());
        sFSpecialEffectAudio3DAtom.setXMLFileName(string);
        sFSpecialEffectAudio3DAtom.setAudioPosition(this.kMj.getPosition());
        SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator().a(sFSpecialEffectAudio3DAtom);
        return sFSpecialEffectAudio3DAtom;
    }

    private void a(SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom) {
        if (sFSpecialEffectAudio3DAtom == null) {
            return;
        }
        ixf ixf2 = (ixf)this.MessageDelegator.ef(776);
        ixf2.b(false);
        ixf2.mP(false);
        ixf2.ey(false);
        ixf2.my(true);
        ixf2.i(this.GUID);
        ixf2.bh(this.kMj.getGUID());
        ixf2.bi(sFSpecialEffectAudio3DAtom.getGUID());
        ixf2.G(this.MessageDelegator.DT());
        ixf2.setDeltaPos(new SFVector3());
        ixf2.setDeltaRot(new jei());
        ixf2.Eo(9);
        this.iI.add(ixf2.jh());
        this.MessageDelegator.a(ixf2);
    }

    private void cgW() {
        for (SFGUID sFGUID : this.iI) {
            ixf ixf2 = (ixf)this.MessageDelegator.ef(776);
            ixf2.b(false);
            ixf2.mP(false);
            ixf2.ey(false);
            ixf2.i(this.GUID);
            ixf2.bh(this.kMj.getGUID());
            ixf2.bi(this.kMj.getGUID());
            ixf2.G(sFGUID);
            ixf2.Eo(2);
            this.MessageDelegator.a(ixf2);
        }
    }

    private void cgX() {
        if (this.MessageDelegator.yx().FrameTime <= 0.0) {
            return;
        }
        this.kMk.subtract(this.kMj.Js());
        this.kMk.y = 0.0f;
        this.kMk.multiply((float)(1.0 / this.MessageDelegator.yx().FrameTime));
        float f2 = 0.0f;
        for (int i2 = 24; i2 > 0; --i2) {
            this.kMm[i2] = this.kMm[i2 - 1];
            f2 += this.kMm[i2];
        }
        float f3 = this.kMk.length();
        float f4 = f3 * this.kUS;
        if (f4 < this.kUU) {
            f4 = this.kUU;
        }
        this.kMm[0] = f4;
        f2 += f4;
        assert ((f2 /= 25.0f) >= 0.0f);
        this.ShaderMaterialRequest.setPower(f2);
        this.MessageDelegator.a(this.ShaderMaterialRequest);
        this.kMk = this.kMj.getPosition();
        this.kMk.y = 0.0f;
    }

    private void cgY() {
        if (this.kMj.Js().equals(this.clQ)) {
            if (this.kMn) {
                this.Io(2);
            } else {
                this.Io(1);
            }
        } else {
            this.Io(3);
            this.clQ = this.kMj.getPosition();
        }
    }

    private void Io(int n2) {
        switch (n2) {
            case 2: {
                if (this.kMh == 2) break;
                if (this.kMh == 3) {
                    if (this.kMb != null) {
                        this.kMb.stopAndReset();
                    }
                    if (this.kMa != null) {
                        this.kMa.play();
                    }
                    if (this.kLW != null) {
                        this.kLW.play();
                    }
                } else if (this.kMh == 1) {
                    if (this.kLV != null) {
                        this.kLV.stopAndReset();
                    }
                    if (this.kLW != null) {
                        this.kLW.play();
                    }
                    if (this.kLX != null) {
                        this.kLX.play();
                    }
                } else if (this.kMh == 0 && this.kLW != null) {
                    this.kLW.play();
                }
                this.kMh = 2;
                break;
            }
            case 1: {
                if (this.kMh == 1) break;
                if (this.kMh == 2) {
                    if (this.kLY != null) {
                        this.kLY.play();
                    }
                    if (this.kLW != null) {
                        this.kLW.stopAndReset();
                    }
                    if (this.kLV != null) {
                        this.kLV.play();
                    }
                } else if (this.kMh == 3) {
                    if (this.kMb != null) {
                        this.kMb.stopAndReset();
                    }
                    if (this.kLY != null) {
                        this.kLY.play();
                    }
                    if (this.kLV != null) {
                        this.kLV.play();
                    }
                } else if (this.kMh == 0 && this.kLV != null) {
                    this.kLV.play();
                }
                this.kMh = 1;
                break;
            }
            case 3: {
                if (this.kMh == 3) break;
                if (this.kMh == 2) {
                    if (this.kLW != null) {
                        this.kLW.stopAndReset();
                    }
                    if (this.kLZ != null) {
                        this.kLZ.play();
                    }
                    if (this.kMb != null) {
                        this.kMb.play();
                    }
                } else if (this.kMh == 1) {
                    if (this.kLV != null) {
                        this.kLV.stopAndReset();
                    }
                    if (this.kLX != null) {
                        this.kLX.play();
                    }
                    if (this.kMb != null) {
                        this.kMb.play();
                    }
                } else if (this.kMh == 0 && this.kMb != null) {
                    this.kMb.play();
                }
                this.kMh = 3;
                break;
            }
            default: {
                assert (false) : "UNKNOWN STATE";
                break;
            }
        }
    }

    public String bvg() {
        return this.iwn;
    }

    public void mv(String string) {
        this.iwn = string;
    }

    public String bvh() {
        return this.iwm;
    }

    public void mw(String string) {
        this.iwm = string;
    }

    public String bvi() {
        return this.iws;
    }

    public void mx(String string) {
        this.iws = string;
    }

    public String bvj() {
        return this.iwo;
    }

    public void my(String string) {
        this.iwo = string;
    }

    public String bvk() {
        return this.iwq;
    }

    public void mz(String string) {
        this.iwq = string;
    }

    public String bvl() {
        return this.iwp;
    }

    public void mA(String string) {
        this.iwp = string;
    }

    public String bvm() {
        return this.iwr;
    }

    public void mB(String string) {
        this.iwr = string;
    }

    public um cgZ() {
        return this.kMj;
    }

    public void a(um um2) {
        this.kMj = um2;
    }
}

