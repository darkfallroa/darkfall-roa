// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class asi
extends asq {
    public SFColorRGBA glo = null;

    public asi() {
        super(11);
    }

    @Override
    public Object bzj() {
        return this.glo;
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        asi asi2 = (asi)asq2;
        asi2.glo = new SFColorRGBA(this.glo);
    }
}

