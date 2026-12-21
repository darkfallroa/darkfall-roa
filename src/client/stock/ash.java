// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColor;

public class ash
extends asq {
    public SFColor gln = null;

    public ash() {
        super(10);
    }

    @Override
    public Object bzj() {
        return new SFColor(this.gln);
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        ash ash2 = (ash)asq2;
        ash2.gln = new SFColor(this.gln);
    }
}

