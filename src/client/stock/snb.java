// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.util.instrument.SFMidiInput;

class snb
implements Runnable {
    final /* synthetic */ String cylz;
    final /* synthetic */ int cyma;
    final /* synthetic */ smw cymb;

    snb(smw smw2, String string, int n) {
        this.cymb = smw2;
        this.cylz = string;
        this.cyma = n;
    }

    /*
     * Loose catch block
     */
    @Override
    public void run() {
        List list = Collections.emptyList();
        try {
            list = this.cymb.cylp.aam(this.cymb.cylq.ysk(), this.cylz);
        }
        catch (RuntimeException runtimeException) {
            SFMidiInput.brg("requestOpen() failed: " + String.valueOf(runtimeException));
            this.cymb.aam(this.cyma, list);
        }
        catch (LinkageError linkageError) {
            SFMidiInput.brg("requestOpen() failed: " + String.valueOf(linkageError));
            this.cymb.aam(this.cyma, list);
            {
                catch (Throwable throwable) {
                    this.cymb.aam(this.cyma, list);
                    throw throwable;
                }
            }
        }
        this.cymb.aam(this.cyma, list);
    }
}

