// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import spenefett.util.instrument.SFMidiInput$OpenResult;
import spenefett.util.instrument.SFMidiInput$OpenResult$Status;

public final class sni {
    public static final double cync = 5.0;
    private final smw cynd;
    private final Set cyne = new HashSet();
    private double cynf = 0.0;
    private int cyng = -1;
    private boolean cynh = false;

    public sni(smw smw2) {
        this.cynd = smw2;
    }

    public void aaa(boolean bl, int n, String string, double d, snj snj2) {
        List list;
        smw.ysf();
        if (this.cynd.isActive() && (!bl || n != this.cyng)) {
            this.cynd.ysh();
            this.cynf = 0.0;
        }
        if (!bl) {
            this.cyne.clear();
        }
        if ((list = this.cynd.ysi()) != null) {
            if (!this.cynd.bii()) {
                this.cynf = d + 5.0;
            }
            for (int i = 0; i < list.size(); ++i) {
                SFMidiInput$OpenResult sFMidiInput$OpenResult = (SFMidiInput$OpenResult)list.get(i);
                if (sFMidiInput$OpenResult.cynw != SFMidiInput$OpenResult$Status.BUSY || !this.cyne.add(sFMidiInput$OpenResult.cynv)) continue;
                snj2.crr(sFMidiInput$OpenResult.cynv);
            }
            if (this.cynd.bii() && !this.cynh) {
                this.cynh = true;
                snj2.ajk(this.cynd.ysj());
            }
        }
        if (bl && !this.cynd.isActive() && d >= this.cynf) {
            this.cynf = d + 5.0;
            if (n != this.cyng) {
                this.cyne.clear();
            }
            this.cyng = n;
            this.cynd.csb(string);
        }
    }
}

