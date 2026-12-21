// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class ckq
extends cgf {
    protected final cjc ptd;
    protected SFGUID pte = null;

    public ckq(cjc cjc2) {
        assert (cjc2 != null);
        assert (cjc2.isInitialized());
        this.ptd = cjc2;
    }

    @Override
    public final void cleanUp() {
        super.cleanUp();
        if (this.pte != null) {
            this.gdt();
            this.gdu();
        }
    }

    public abstract void gdr();

    public abstract void gds();

    public abstract void gdt();

    public abstract void gdu();

    public abstract void aac(nip var1);

    public abstract void aad(nip var1);
}

