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

public class kvu
extends esw
implements lct {
    private String iwm = "";
    private String iwn = "";
    private String iwo = "";
    private String iwp = "";
    private String iwq = "";
    private String iwr = "";
    private String iws = "";
    private String iUe = "";
    private String iUf = "";
    private static final float kLU = 1.0f;
    private SFSpecialEffectAudio3DAtom kLV = null;
    private SFSpecialEffectAudio3DAtom kLW = null;
    private SFSpecialEffectAudio3DAtom kLX = null;
    private SFSpecialEffectAudio3DAtom kLY = null;
    private SFSpecialEffectAudio3DAtom kLZ = null;
    private SFSpecialEffectAudio3DAtom kMa = null;
    private SFSpecialEffectAudio3DAtom kMb = null;
    private SFSpecialEffectMeshAtom kMc = null;
    private SFSpecialEffectMeshAtom kMd = null;
    private static final int kMe = 0;
    private static final int kMf = 1;
    private static final int cFt = 2;
    private static final int kMg = 3;
    private int kMh = 0;
    private List iI = kvs.cgy();
    private List kMi = kvs.cgy();
    private um kMj = null;
    private SFVector3 clQ = null;
    private SFVector3 kMk = null;
    private static final int kMl = 25;
    private float[] kMm = new float[25];
    private boolean vJ = true;
    private boolean kMn = false;
    private boolean kMo = false;
    private boolean kMp = false;
    private double ins = -100.0;
    private static final double kMq = (double)0.1f;
    li kMr = null;
    li kMs = null;
    private static float MaxDistance = 50.0f;
    private static float MinDistance = 5.0f;
    private static int InsideConeAngle = 360;
    private static int OutsideConeAngle = 360;
    private static SFVector3 ConeOrientation = new SFVector3(0.0f, 1.0f, 0.0f);
    private static long ConeOutsideVolume = 0L;
    private static boolean Looping = false;
    private static boolean PlayingOnce = false;
    private ijq cFA = null;

    public kvu(ijq ijq2) {
        assert (ijq2 != null);
        this.cFA = ijq2;
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (this.kMj != null);
        this.cgQ();
        this.cgR();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vJ) {
            assert (this.kMj != null);
            this.clQ = this.kMj.getPosition();
            this.kMk = this.kMj.getPosition();
            this.kMk.y = 0.0f;
            for (int i2 = 0; i2 < 25; ++i2) {
                this.kMm[i2] = 0.0f;
            }
            this.vJ = false;
            if (this.kMc != null) {
                this.kMr = (li)this.MessageDelegator.ef(3589);
                this.kMr.ey(false);
                this.kMr.mP(false);
                this.kMr.i(this.GUID);
                this.kMr.c(this.kMc.getGUID());
                this.kMr.a(new lkp());
                this.kMr.b(new lkp());
                this.kMr.aK(1);
            }
            if (this.kMd != null) {
                this.kMs = (li)this.MessageDelegator.ef(3589);
                this.kMs.ey(false);
                this.kMs.mP(false);
                this.kMs.i(this.GUID);
                this.kMs.c(this.kMd.getGUID());
                this.kMs.a(new lkp());
                this.kMs.b(new lkp());
                this.kMs.aK(1);
            }
        }
        this.cgS();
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
        this.cgU();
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

    private void cgR() {
        if (this.iUe != null && !this.iUe.equals("")) {
            this.kMc = this.rb(this.iUe);
        }
        if (this.iUf != null && !this.iUf.equals("")) {
            this.kMd = this.rb(this.iUf);
        }
    }

    private void cgS() {
        if (this.kMo) {
            return;
        }
        if (this.kMc != null && this.kMc.isResourceAssembledOK()) {
            this.kMo = true;
            this.b(this.kMc);
        }
        if (this.kMd != null && this.kMd.isResourceAssembledOK()) {
            this.kMo = true;
            this.b(this.kMd);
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

    private void cgU() {
        if (this.kMd != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.kMd);
        }
        if (this.kMc != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.kMc);
        }
        this.cgV();
    }

    private SFSpecialEffectAudio3DAtom t(String string, boolean bl2) {
        if (SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector() == null) {
            dkh.c(5, "SFWaterVesselSFXManager", "setupAudio(): SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector() == null");
            assert (false);
            return null;
        }
        if (SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator() == null) {
            dkh.c(5, "SFWaterVesselSFXManager", "setupAudio(): SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator() == null");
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

    private SFSpecialEffectMeshAtom rb(String string) {
        if (SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector() == null) {
            dkh.c(5, "SFWaterVesselSFXManager", "setupMesh(): SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector() == null");
            assert (false);
            return null;
        }
        if (SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator() == null) {
            dkh.c(5, "SFWaterVesselSFXManager", "setupMesh(): SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator() == null");
            assert (false);
            return null;
        }
        SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom = (SFSpecialEffectMeshAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(11);
        sFSpecialEffectMeshAtom.setGUID(SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator().DT());
        sFSpecialEffectMeshAtom.setActive(true);
        sFSpecialEffectMeshAtom.setDefaultValues();
        sFSpecialEffectMeshAtom.setMeshXML(string);
        if (this.kMj != null) {
            sFSpecialEffectMeshAtom.setPosition(this.kMj.getPosition());
            sFSpecialEffectMeshAtom.setRotation(this.kMj.getRotation());
        }
        sFSpecialEffectMeshAtom.setDiffuseColor(SFColorRGBA.BRIGHT_WHITE);
        SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().getMessageDelegator().a(sFSpecialEffectMeshAtom);
        return sFSpecialEffectMeshAtom;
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

    private void b(SFSpecialEffectMeshAtom sFSpecialEffectMeshAtom) {
        lcu lcu2 = (lcu)this.MessageDelegator.ef(782);
        lcu2.b(false);
        lcu2.i(this.getGUID());
        lcu2.mP(false);
        lcu2.ey(false);
        lcu2.bh(this.kMj.Jr());
        lcu2.bi(sFSpecialEffectMeshAtom.getGUID());
        lcu2.G(this.MessageDelegator.DT());
        lcu2.dIO = 16;
        lcu2.DeltaPos = new SFVector3();
        lcu2.DeltaRot = new jei();
        lcu2.fWp = false;
        this.MessageDelegator.a(lcu2);
        clc clc2 = (clc)this.MessageDelegator.ef(778);
        clc2.b(false);
        clc2.i(this.getGUID());
        clc2.ey(false);
        clc2.mP(false);
        clc2.bh(this.kMj.Jr());
        clc2.bi(sFSpecialEffectMeshAtom.getGUID());
        clc2.G(lcu2.jh());
        clc2.DeltaPos = lcu2.DeltaPos;
        clc2.DeltaRot = lcu2.DeltaRot;
        clc2.dIO = 128;
        this.kMi.add(clc2);
    }

    private void cgV() {
        for (clc clc2 : this.kMi) {
            clc2.dIO = 1;
            this.MessageDelegator.a(clc2);
        }
        this.kMi.clear();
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
        this.iI.clear();
    }

    private void cgX() {
        lkp lkp2;
        float f2;
        if (this.MessageDelegator.yx().FrameTime <= 0.0) {
            return;
        }
        float f3 = this.cFA.getMaxVelocity();
        this.kMk.subtract(this.kMj.Js());
        this.kMk.y = 0.0f;
        this.kMk.multiply((float)(1.0 / this.MessageDelegator.yx().FrameTime));
        float f4 = 0.0f;
        for (int i2 = 24; i2 > 0; --i2) {
            this.kMm[i2] = this.kMm[i2 - 1];
            f4 += this.kMm[i2];
        }
        float f5 = this.kMk.length();
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f5 > f3) {
            f5 = f3;
        }
        this.kMm[0] = f2 = f5 / f3;
        f4 += f2;
        assert ((f4 /= 25.0f) >= 0.0f);
        float f6 = izc.lerp(0.15f, 1.0f, f4);
        float f7 = 0.2f;
        float f8 = izc.lerp(0.1f, 0.8f, f4);
        float f9 = 1.0f;
        float f10 = izc.lerp(0.15f, 1.0f, f4);
        float f11 = 0.3f;
        float f12 = izc.lerp(0.1f, 1.0f, f4);
        float f13 = 1.0f;
        if (f4 <= 1.0E-5f) {
            f11 = 0.1f;
            f9 = 0.0f;
            f13 = 0.0f;
        }
        if (this.kMr != null) {
            lkp2 = this.kMr.hJ();
            lkp2.x = f6;
            lkp2.y = f8;
            lkp2.z = f7;
            lkp2.jxk = f9;
            this.MessageDelegator.a(this.kMr);
        }
        if (this.kMs != null) {
            lkp2 = this.kMs.hJ();
            lkp2.x = f10;
            lkp2.y = f12;
            lkp2.z = f11;
            lkp2.jxk = f13;
            this.MessageDelegator.a(this.kMs);
        }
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

    public String bFp() {
        return this.iUf;
    }

    public void nH(String string) {
        this.iUf = string;
    }

    public String bFq() {
        return this.iUe;
    }

    public void nI(String string) {
        this.iUe = string;
    }

    public um cgZ() {
        return this.kMj;
    }

    public void a(um um2) {
        this.kMj = um2;
    }
}

