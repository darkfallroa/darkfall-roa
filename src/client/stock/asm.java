// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class asm
extends asq {
    public SFGUID cxr = null;

    public asm() {
        super(21);
    }

    @Override
    public Object bzj() {
        if (this.cxr != null) {
            return new SFGUID(this.cxr.getGUID());
        }
        return null;
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        asm asm2 = (asm)asq2;
        if (this.cxr != null) {
            asm2.cxr = new SFGUID(this.cxr.getGUID());
        }
    }
}

