// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.instrument.SFMidiInput;

class snc
implements Runnable {
    final /* synthetic */ smw cymc;

    snc(smw smw2) {
        this.cymc = smw2;
    }

    @Override
    public void run() {
        try {
            this.cymc.cylp.close();
        }
        catch (RuntimeException runtimeException) {
            SFMidiInput.brg("requestClose() failed: " + String.valueOf(runtimeException));
        }
        catch (LinkageError linkageError) {
            SFMidiInput.brg("requestClose() failed: " + String.valueOf(linkageError));
        }
        finally {
            this.cymc.aam(-1, null);
        }
    }
}

