// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public abstract class kee
extends dvn {
    public final Object jC;

    public kee(fdg fdg2, List list, Object object) {
        super(fdg2, list);
        this.jC = object;
    }

    public final fdg bYm() {
        return (fdg)this.awn();
    }

    public final void notifyChanged() {
        super.bLH();
    }

    @Override
    protected String av() {
        return this.jC.toString();
    }
}

