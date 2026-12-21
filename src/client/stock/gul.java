// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gul
extends gup {
    public int dfe;
    public String ajwv;
    public String ajww;

    gul() {
        super(28424);
    }

    public static gul aaa(ndj ndj2, SFGUID sFGUID, String string, String string2, int n) {
        gul gul2 = (gul)ndj2.atl(28424);
        gul2.bfa(sFGUID);
        gul2.ajwv = string;
        gul2.ajww = string2;
        gul2.dfe = n;
        return gul2;
    }

    @Override
    public String toString() {
        return super.toString() + ", CharacterID=" + this.dfe + ", PreviousName=" + this.ajwv + ", NewName=" + this.ajww + ", FromGUID=" + String.valueOf(this.aok) + ", ToGUID=" + String.valueOf(this.ssa);
    }
}

