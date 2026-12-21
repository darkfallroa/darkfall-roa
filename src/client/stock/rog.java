// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFVector3;
import spenefett.util.instrument.SFInstrumentType;

public class rog {
    private static final float cpay = 30.0f;
    private static final float cpaz = 5.0f;
    private static final int cpba = 360;
    private static final int cpbb = 360;
    private static final long cpbc = 0L;
    private static final int cpbd = 1;
    private static final Object cpbe = new Object();

    private rog() {
    }

    public static void aaa(ekm ekm2, SFInstrumentType sFInstrumentType, int n, SFVector3 sFVector3) {
        if (ekm2 == null) {
            nhv.aav(5, "SFInstrumentNotePlayer", "playNote() MessageDelegator is null.");
            return;
        }
        String string = sng.aaf(sFInstrumentType, n);
        if (string == null) {
            nhv.aav(5, "SFInstrumentNotePlayer", "playNote() No sample xml for type=" + String.valueOf((Object)sFInstrumentType) + " note=" + n);
            return;
        }
        SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom = (SFSpecialEffectAudio3DAtom)SFSpecialEffect.getAtomFactory().createSpecialEffectAtom(4);
        sFSpecialEffectAudio3DAtom.setGUID(ekm2.kbu());
        sFSpecialEffectAudio3DAtom.setActive(true);
        sFSpecialEffectAudio3DAtom.setConeOrientation(new SFVector3(0.0f, 1.0f, 0.0f));
        sFSpecialEffectAudio3DAtom.setConeOutsideVolume(0L);
        sFSpecialEffectAudio3DAtom.setInsideConeAngle(360);
        sFSpecialEffectAudio3DAtom.setLooping(false);
        sFSpecialEffectAudio3DAtom.setPlaying(true);
        sFSpecialEffectAudio3DAtom.setMaxDistance(30.0f);
        sFSpecialEffectAudio3DAtom.setMinDistance(5.0f);
        sFSpecialEffectAudio3DAtom.setMode(0);
        sFSpecialEffectAudio3DAtom.setOutsideConeAngle(360);
        sFSpecialEffectAudio3DAtom.setPlayingOnce(true);
        sFSpecialEffectAudio3DAtom.setRollOffType(1);
        sFSpecialEffectAudio3DAtom.setVelocity(new SFVector3());
        sFSpecialEffectAudio3DAtom.setXMLFileName(string);
        sFSpecialEffectAudio3DAtom.setAudioPosition(sFVector3);
        roh.aaa(sFInstrumentType, cpbe, new roi(sFSpecialEffectAudio3DAtom));
        ekm2.aaa(sFSpecialEffectAudio3DAtom);
    }
}

