// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;

public class kwz
extends kxa {
    public final boolean baqc;

    public kwz(kbp kbp2, SFColorRGBA sFColorRGBA, SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X, SFComponentText$ALIGNMENT_Y sFComponentText$ALIGNMENT_Y, boolean bl) {
        super(kbp2, sFColorRGBA, sFComponentText$ALIGNMENT_X, sFComponentText$ALIGNMENT_Y);
        this.baqc = bl;
    }

    public final boolean aaa(kwz kwz2) {
        return super.aaa(kwz2) && this.baqc == kwz2.baqc;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof kwz) {
            return this.aaa((kwz)object);
        }
        return false;
    }

    @Override
    public String toString() {
        return "Multiline: " + super.toString() + ", Wordbreak=" + this.baqc;
    }
}

