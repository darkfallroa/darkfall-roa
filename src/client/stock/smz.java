// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import javax.sound.midi.MidiDevice;
import spenefett.util.instrument.SFMidiInput;

class smz
implements Runnable {
    final /* synthetic */ snf cylx;

    smz(snf snf2) {
        this.cylx = snf2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        ArrayList<String> arrayList = new ArrayList<String>();
        try {
            List list = this.cylx.ysk();
            for (int i = 0; i < list.size(); ++i) {
                arrayList.add(((MidiDevice)list.get(i)).getDeviceInfo().getName());
            }
        }
        catch (RuntimeException runtimeException) {
            arrayList.clear();
            SFMidiInput.brg("requestDeviceNames() listing failed: " + String.valueOf(runtimeException));
        }
        catch (LinkageError linkageError) {
            arrayList.clear();
            SFMidiInput.brg("requestDeviceNames() listing failed: " + String.valueOf(linkageError));
        }
        finally {
            smw.cylm.offer(new sna(this, arrayList));
        }
    }
}

