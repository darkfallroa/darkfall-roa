// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;

public class hbq
extends ilv {
    public final boolean axO;

    public hbq(dhe dhe2, SFColorRGBA sFColorRGBA, SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X, SFComponentText$ALIGNMENT_Y sFComponentText$ALIGNMENT_Y, boolean bl2) {
        super(dhe2, sFColorRGBA, sFComponentText$ALIGNMENT_X, sFComponentText$ALIGNMENT_Y);
        this.axO = bl2;
    }

    public final boolean a(hbq hbq2) {
        return super.b(hbq2) && this.axO == hbq2.axO;
    }

    @Override
    public boolean equals(Object object) {
        if (object instanceof hbq) {
            return this.a((hbq)object);
        }
        return false;
    }

    @Override
    public String toString() {
        return "Multiline: " + super.toString() + ", Wordbreak=" + this.axO;
    }
}

