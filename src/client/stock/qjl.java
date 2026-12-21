// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qjl
extends kay {
    private final ndk cfhr;
    private ndk cfhs;

    public qjl(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, ndk ndk2) {
        super(kbr2, string, sFPoint, sFSize);
        this.cfhr = ndk2;
    }

    public void aaj(ndk ndk2) {
        this.cfhs = ndk2;
    }

    @Override
    public void lxz() {
        super.lxz();
        this.cfhr.observeEvent();
    }

    @Override
    public void mug() {
        super.mug();
        if (this.cfhs != null) {
            this.cfhs.observeEvent();
        }
    }

    @Override
    public void muh() {
        super.muh();
        if (this.cfhs != null) {
            this.cfhs.observeEvent();
        }
    }
}

