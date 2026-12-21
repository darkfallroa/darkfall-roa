// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gui.darkfall.ActionObservers;
import spenefett.util.SFDarkfallConfig;

public class nfo
extends nfp
implements ndk {
    private static final nhy bszn = nhy.btjl;

    @Override
    public void observeEvent() {
        this.say();
    }

    public final void aam(lmi lmi2) {
        Collection collection = this.sbb();
        for (ndk ndk2 : collection) {
            if (SFDarkfallConfig.bpim) {
                try {
                    if (!(ndk2 instanceof ActionObservers)) continue;
                    ((ActionObservers)ndk2).aaa(lmi2);
                }
                catch (Throwable throwable) {
                    bszn.aac(throwable);
                }
                continue;
            }
            if (!(ndk2 instanceof ActionObservers)) continue;
            ((ActionObservers)ndk2).aaa(lmi2);
        }
    }

    public final void say() {
        this.bpe(false);
    }

    public final void bpe(boolean bl) {
        Collection collection = this.sbb();
        if (bl) {
            this.sbc();
        }
        for (ndk ndk2 : collection) {
            if (SFDarkfallConfig.bpim) {
                try {
                    ndk2.observeEvent();
                }
                catch (Throwable throwable) {
                    bszn.aac(throwable);
                }
                continue;
            }
            ndk2.observeEvent();
        }
    }
}

