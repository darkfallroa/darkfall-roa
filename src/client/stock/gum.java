// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gum
extends gup {
    public int dfe;

    gum() {
        super(28427);
    }

    public static gum aab(ndj ndj2, SFGUID sFGUID, String string, String string2, int n) {
        gum gum2 = (gum)ndj2.atl(28427);
        gum2.bfa(sFGUID);
        gum2.dfe = n;
        return gum2;
    }

    @Override
    public String toString() {
        return super.toString() + ", CharacterID=" + this.dfe + ", FromGUID=" + String.valueOf(this.aok) + ", ToGUID=" + String.valueOf(this.ssa);
    }
}

