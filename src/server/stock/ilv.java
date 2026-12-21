// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;

public class ilv
extends evp {
    public final SFComponentText$ALIGNMENT_X axM;
    public final SFComponentText$ALIGNMENT_Y axN;
    static final /* synthetic */ boolean s;

    public ilv(dhe dhe2, SFColorRGBA sFColorRGBA, SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X, SFComponentText$ALIGNMENT_Y sFComponentText$ALIGNMENT_Y) {
        super(dhe2, sFColorRGBA);
        this.axM = sFComponentText$ALIGNMENT_X;
        this.axN = sFComponentText$ALIGNMENT_Y;
    }

    public final boolean b(ilv ilv2) {
        return super.c(ilv2) && this.axM == ilv2.axM && this.axN == ilv2.axN;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof ilv) {
            return this.b((ilv)object);
        }
        if (!s) {
            throw new AssertionError();
        }
        return false;
    }

    @Override
    public String toString() {
        return "Singleline: " + super.toString() + ", AlignmentX=" + (Object)((Object)this.axM) + ", AlignmentY=" + (Object)((Object)this.axN);
    }

    static {
        s = !dck.class.desiredAssertionStatus();
    }
}

