// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.sound.midi.MidiDevice;
import javax.sound.midi.MidiSystem;

public class snl
implements snm {
    @Override
    public MidiDevice aaa(MidiDevice.Info info) {
        return MidiSystem.getMidiDevice(info);
    }
}

