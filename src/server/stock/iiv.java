// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.IdentityHashMap;
import spenefett.util.SFColorRGBA;

public class iiv {
    private final IdentityHashMap iTF = new IdentityHashMap();
    public final String bup;
    private SFColorRGBA Color;

    public iiv(String string) {
        this.bup = string;
        this.Color = SFColorRGBA.COLORSHIFT_NEUTRAL;
    }

    public final boolean isEmpty() {
        return this.iTF.isEmpty();
    }

    public final void cleanup() {
        while (!this.iTF.isEmpty()) {
            ifs ifs2 = (ifs)this.iTF.keySet().iterator().next();
            this.a(false, ifs2);
        }
    }

    public final void a(boolean bl2, ifs ifs2) {
        kch kch2;
        if (this.b(ifs2) == bl2) {
            return;
        }
        if (bl2) {
            kch2 = new kch(this, ifs2);
            this.iTF.put(ifs2, kch2);
        } else {
            kch2 = this.c(ifs2);
            this.iTF.remove(ifs2);
        }
        ifs2.aFO().a(bl2, kch2);
        ifs2.c(bl2, this);
        assert (this.b(ifs2) == bl2);
    }

    public final boolean b(ifs ifs2) {
        return this.c(ifs2) != null;
    }

    public final boolean T(SFColorRGBA sFColorRGBA) {
        if (sFColorRGBA.equals(this.Color)) {
            return false;
        }
        this.Color = sFColorRGBA;
        for (kch kch2 : this.iTF.values()) {
            ifs ifs2 = kch2.fqF;
            ifs2.bCA();
        }
        return true;
    }

    public final SFColorRGBA getColor() {
        return this.Color;
    }

    public String toString() {
        return null;
    }

    private kch c(ifs ifs2) {
        return (kch)this.iTF.get(ifs2);
    }
}

