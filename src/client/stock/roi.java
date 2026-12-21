// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudioAtom;

public final class roi
implements roj {
    private final SFSpecialEffectAudioAtom cpbg;

    public roi(SFSpecialEffectAudioAtom sFSpecialEffectAudioAtom) {
        this.cpbg = sFSpecialEffectAudioAtom;
    }

    @Override
    public void xit() {
        this.cpbg.setAutoStartPlayWhenAssembled(false);
        this.cpbg.stop();
    }
}

