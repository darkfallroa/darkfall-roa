// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class bhb
extends npa {
    public boolean jkl = false;
    public static final String jkm = "MEMBER_MAX_NUM_3D_SOUNDS";
    public static final String jkn = "MEMBER_AMBIENCE_VOLUME";
    public static final String jko = "MEMBER_HITSOUND_ENABLED";
    public static final String jkp = "MEMBER_SOUND_VOLUME";
    public static final String jkq = "MEMBER_PRIVATE_MESSAGE_SOUND_ENABLED";
    public static final String cmkd = "MEMBER_INSTRUMENT_SOUND_ENABLED";
    public static final String jkr = "MEMBER_VOICE_ENABLED";
    public static final String jks = "MEMBER_VOICE_VOLUME";
    public static final String jkt = "MEMBER_VOICE_MIC_GAIN";
    public static final String jku = "MEMBER_VOICE_BITRATE";
    public static final String jkv = "MEMBER_VOICE_3D_POSITIONAL";
    public static final String jkw = "MEMBER_VOICE_MIC_DEVICE";
    public static final String cmke = "MEMBER_VOICE_PARTY_ACTIVATION";
    public static final String cmkf = "MEMBER_VOICE_ACTIVATION_SENSITIVITY";

    public bhb() {
        super(bhc.jld);
    }

    @Override
    protected boolean aaa(nrq nrq2) {
        this.jkl = ((bhb)nrq2).jkl;
        return super.aaa(nrq2);
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        this.jkl = true;
        boolean bl = super.persistentPersist(sFPersistence);
        this.jkl = false;
        return bl;
    }

    public nra dqw() {
        return (nra)this.btz(jkm);
    }

    public nra dqx() {
        return (nra)this.btz(jkn);
    }

    public npu dqy() {
        return (npu)this.btz(jko);
    }

    public npu dqz() {
        return (npu)this.btz(jkq);
    }

    public npu wpa() {
        return (npu)this.btz(cmkd);
    }

    public nra dra() {
        return (nra)this.btz(jkp);
    }

    public npu drb() {
        return (npu)this.btz(jkr);
    }

    public nra drc() {
        return (nra)this.btz(jks);
    }

    public nra drd() {
        return (nra)this.btz(jkt);
    }

    public nra dre() {
        return (nra)this.btz(jku);
    }

    public npu drf() {
        return (npu)this.btz(jkv);
    }

    public nrt drg() {
        return (nrt)this.btz(jkw);
    }

    public npu wpb() {
        return (npu)this.btz(cmke);
    }

    public nra wpc() {
        return (nra)this.btz(cmkf);
    }
}

