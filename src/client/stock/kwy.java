// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;

public abstract class kwy {
    public final kbp bapz;
    public final SFColorRGBA baqa;
    static final /* synthetic */ boolean baqb;

    public kwy(kbp kbp2, SFColorRGBA sFColorRGBA) {
        if (!baqb && kbp2 == null) {
            throw new AssertionError();
        }
        if (!baqb && sFColorRGBA == null) {
            throw new AssertionError();
        }
        this.bapz = kbp2;
        this.baqa = sFColorRGBA;
    }

    public final boolean aac(kwy kwy2) {
        return this.bapz.aac(kwy2.bapz) && this.baqa.equals(kwy2.baqa);
    }

    public boolean equals(Object object) {
        if (object instanceof kwy) {
            return this.aac((kwy)object);
        }
        if (!baqb) {
            throw new AssertionError();
        }
        return false;
    }

    public String toString() {
        return "Font=" + String.valueOf(this.bapz) + ", Color=" + String.valueOf(this.baqa);
    }

    static {
        baqb = !SFComponentText.class.desiredAssertionStatus();
    }
}

