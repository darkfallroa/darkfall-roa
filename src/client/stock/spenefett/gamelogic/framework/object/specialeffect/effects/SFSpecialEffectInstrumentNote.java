// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectSingle3DAudio;
import spenefett.util.instrument.SFInstrumentType;

public class SFSpecialEffectInstrumentNote
extends SFSpecialEffectSingle3DAudio {
    private roj Voice = null;

    SFSpecialEffectInstrumentNote() {
        this.EffectClassType = 109;
    }

    @Override
    protected void createAudio() {
        SFInstrumentType sFInstrumentType = SFInstrumentType.fromId(this.getInstrumentId());
        String string = sng.aaf(sFInstrumentType, this.getNoteIndex());
        if (string == null) {
            nhv.aav(5, "SFSpecialEffectInstrumentNote", "createAudio() Could not resolve note sample for InstrumentId=" + this.getInstrumentId() + " NoteIndex=" + this.getNoteIndex() + "; using the default sample.");
        } else {
            this.setXMLFileName(string);
        }
        this.setLooping(false);
        super.createAudio();
        if (!bhf.wpd()) {
            new roi(this.Audio3D).xit();
            return;
        }
        this.Voice = new roi(this.Audio3D);
        roh.aaa(sFInstrumentType, this.getTargetObjectGUID(), this.Voice);
    }

    @Override
    public void play() {
        if (bhf.wpd()) {
            super.play();
        }
    }

    @Override
    protected void cleanUpSpecialEffect() {
        roh.aaa(this.getTargetObjectGUID(), this.Voice);
        this.Voice = null;
        super.cleanUpSpecialEffect();
    }
}

