// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;

public class kxa
extends kwy {
    public final SFComponentText$ALIGNMENT_X baqd;
    public final SFComponentText$ALIGNMENT_Y baqe;
    static final /* synthetic */ boolean baqf;

    public kxa(kbp kbp2, SFColorRGBA sFColorRGBA, SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X, SFComponentText$ALIGNMENT_Y sFComponentText$ALIGNMENT_Y) {
        super(kbp2, sFColorRGBA);
        this.baqd = sFComponentText$ALIGNMENT_X;
        this.baqe = sFComponentText$ALIGNMENT_Y;
    }

    public final boolean aaa(kxa kxa2) {
        return super.aac(kxa2) && this.baqd == kxa2.baqd && this.baqe == kxa2.baqe;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof kxa) {
            return this.aaa((kxa)object);
        }
        if (!baqf) {
            throw new AssertionError();
        }
        return false;
    }

    @Override
    public String toString() {
        return "Singleline: " + super.toString() + ", AlignmentX=" + String.valueOf((Object)this.baqd) + ", AlignmentY=" + String.valueOf((Object)this.baqe);
    }

    static {
        baqf = !SFComponentText.class.desiredAssertionStatus();
    }
}

