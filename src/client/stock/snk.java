// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.sound.midi.MidiMessage;
import javax.sound.midi.Receiver;
import javax.sound.midi.ShortMessage;
import spenefett.util.instrument.SFMidiInput;

public class snk
implements Receiver {
    final /* synthetic */ SFMidiInput cynu;

    public snk(SFMidiInput sFMidiInput) {
        this.cynu = sFMidiInput;
    }

    @Override
    public void send(MidiMessage midiMessage, long l) {
        if (!(midiMessage instanceof ShortMessage)) {
            return;
        }
        ShortMessage shortMessage = (ShortMessage)midiMessage;
        if (shortMessage.getCommand() != 144 || shortMessage.getData2() == 0) {
            return;
        }
        if (this.cynu.cynq.incrementAndGet() > 256) {
            this.cynu.cynq.decrementAndGet();
            return;
        }
        this.cynu.cynp.offer(shortMessage.getData1());
    }

    @Override
    public void close() {
    }
}

