// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util.instrument;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import javax.sound.midi.MidiDevice;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Receiver;
import javax.sound.midi.Sequencer;
import javax.sound.midi.Synthesizer;
import javax.sound.midi.Transmitter;
import spenefett.util.instrument.SFMidiInput$OpenResult;
import spenefett.util.instrument.SFMidiInput$OpenResult$Status;

public class SFMidiInput {
    public static final int cynl = 256;
    private static final int cynm = 64;
    private static final ConcurrentLinkedQueue cynn = new ConcurrentLinkedQueue();
    private static final AtomicInteger cyno = new AtomicInteger(0);
    public final ConcurrentLinkedQueue cynp = new ConcurrentLinkedQueue();
    public final AtomicInteger cynq = new AtomicInteger(0);
    private final List cynr = new ArrayList();
    private final List cyns = new ArrayList();
    private final Receiver cynt = new snk(this);

    public static void brg(String string) {
    }

    public static void yso() {
        String string;
        while ((string = (String)cynn.poll()) != null) {
            cyno.decrementAndGet();
            nhv.aav(0, "SFMidiInput", string);
        }
    }

    public static List ysk() {
        MidiDevice.Info[] infoArray;
        try {
            infoArray = MidiSystem.getMidiDeviceInfo();
        }
        catch (RuntimeException runtimeException) {
            SFMidiInput.brg("listInputDevices() enumeration failed: " + runtimeException.getMessage());
            return new ArrayList();
        }
        return SFMidiInput.aaa(infoArray, new snl());
    }

    public static List aaa(MidiDevice.Info[] infoArray, snm snm2) {
        ArrayList<MidiDevice> arrayList = new ArrayList<MidiDevice>();
        for (int i = 0; i < infoArray.length; ++i) {
            try {
                MidiDevice midiDevice = snm2.aaa(infoArray[i]);
                if (midiDevice instanceof Sequencer || midiDevice instanceof Synthesizer || midiDevice.getMaxTransmitters() == 0) continue;
                arrayList.add(midiDevice);
                continue;
            }
            catch (MidiUnavailableException midiUnavailableException) {
                SFMidiInput.brg("listInputDevices() skipped " + infoArray[i].getName() + ": " + midiUnavailableException.getMessage());
                continue;
            }
            catch (RuntimeException runtimeException) {
                SFMidiInput.brg("listInputDevices() skipped " + infoArray[i].getName() + ": " + String.valueOf(runtimeException));
            }
        }
        return arrayList;
    }

    public List aam(List list, String string) {
        this.close();
        ArrayList<SFMidiInput$OpenResult> arrayList = new ArrayList<SFMidiInput$OpenResult>();
        boolean bl = string == null || string.length() == 0;
        for (int i = 0; i < list.size(); ++i) {
            MidiDevice midiDevice = (MidiDevice)list.get(i);
            String string2 = midiDevice.getDeviceInfo().getName();
            if (!bl && !string2.equals(string)) continue;
            arrayList.add(new SFMidiInput$OpenResult(string2, this.aaa(midiDevice)));
            if (!bl) break;
        }
        return arrayList;
    }

    private SFMidiInput$OpenResult$Status aaa(MidiDevice midiDevice) {
        try {
            midiDevice.open();
        }
        catch (MidiUnavailableException midiUnavailableException) {
            return SFMidiInput$OpenResult$Status.BUSY;
        }
        catch (RuntimeException runtimeException) {
            return SFMidiInput$OpenResult$Status.UNAVAILABLE;
        }
        try {
            Transmitter transmitter = midiDevice.getTransmitter();
            transmitter.setReceiver(this.cynt);
            this.cynr.add(midiDevice);
            this.cyns.add(transmitter);
            return SFMidiInput$OpenResult$Status.OPENED;
        }
        catch (MidiUnavailableException midiUnavailableException) {
            SFMidiInput.aab(midiDevice);
            return SFMidiInput$OpenResult$Status.UNAVAILABLE;
        }
        catch (RuntimeException runtimeException) {
            SFMidiInput.aab(midiDevice);
            return SFMidiInput$OpenResult$Status.UNAVAILABLE;
        }
    }

    public void close() {
        int n;
        for (n = 0; n < this.cyns.size(); ++n) {
            try {
                ((Transmitter)this.cyns.get(n)).close();
                continue;
            }
            catch (RuntimeException runtimeException) {
                // empty catch block
            }
        }
        for (n = 0; n < this.cynr.size(); ++n) {
            SFMidiInput.aab((MidiDevice)this.cynr.get(n));
        }
        this.cyns.clear();
        this.cynr.clear();
    }

    private static void aab(MidiDevice midiDevice) {
        try {
            midiDevice.close();
        }
        catch (RuntimeException runtimeException) {
            SFMidiInput.brg("closeQuietly() " + midiDevice.getDeviceInfo().getName() + ": " + runtimeException.getMessage());
        }
    }

    public boolean bii() {
        return !this.cynr.isEmpty();
    }

    public List ysj() {
        ArrayList<String> arrayList = new ArrayList<String>();
        for (int i = 0; i < this.cynr.size(); ++i) {
            arrayList.add(((MidiDevice)this.cynr.get(i)).getDeviceInfo().getName());
        }
        return arrayList;
    }

    public Receiver ysp() {
        return this.cynt;
    }

    public int ajm(List list) {
        Integer n;
        int n2 = 0;
        while ((n = (Integer)this.cynp.poll()) != null) {
            this.cynq.decrementAndGet();
            list.add(n);
            ++n2;
        }
        return n2;
    }
}

