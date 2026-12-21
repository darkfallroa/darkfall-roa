// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public abstract class izr
extends gcu
implements lct {
    private String jqX = null;

    public izr(boolean bl2) {
        super(bl2);
        this.ObjectType = 124;
    }

    public final String bMQ() {
        return this.jqX;
    }

    public final void oU(String string) {
        this.jqX = string;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }
}

