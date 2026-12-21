// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public class bhc
extends npb {
    public static final nrd jkx = new nrd(8, 512, 1);
    public static final nrd jky = new nrd(0, 100, 1);
    public static final nrd jkz = new nrd(0, 100, 1);
    public static final nrd jla = new nrd(0, 100, 1);
    public static final nrd jlb = new nrd(0, 100, 1);
    public static final nrd jlc = new nrd(6000, 32000, 1000);
    public static final nrd cmkg = new nrd(0, 100, 1);
    public static final bhc jld = new bhc();

    public bhc() {
        super(bhb.class, Arrays.asList(new npc(jkx, "MEMBER_MAX_NUM_3D_SOUNDS", new nrc(45)), new npc(jky, "MEMBER_AMBIENCE_VOLUME", new nrc(bhe.jlm)), new npc(npx.bvgg, "MEMBER_HITSOUND_ENABLED", new npw(true)), new npc(jkz, "MEMBER_SOUND_VOLUME", new nrc(100)), new npc(npx.bvgg, "MEMBER_PRIVATE_MESSAGE_SOUND_ENABLED", new npw(true)), new npc(npx.bvgg, "MEMBER_INSTRUMENT_SOUND_ENABLED", new npw(true)), new npc(npx.bvgg, "MEMBER_VOICE_ENABLED", new npw(true)), new npc(jla, "MEMBER_VOICE_VOLUME", new nrc(80)), new npc(jlb, "MEMBER_VOICE_MIC_GAIN", new nrc(80)), new npc(jlc, "MEMBER_VOICE_BITRATE", new nrc(24000)), new npc(npx.bvgg, "MEMBER_VOICE_3D_POSITIONAL", new npw(true)), new npc(nrw.bvke, "MEMBER_VOICE_MIC_DEVICE", new nrv("")), new npc(npx.bvgg, "MEMBER_VOICE_PARTY_ACTIVATION", new npw(false)), new npc(cmkg, "MEMBER_VOICE_ACTIVATION_SENSITIVITY", new nrc(50))));
    }
}

