// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.IdentityHashMap;
import spenefett.util.SFColorRGBA;

public class kau {
    private final IdentityHashMap axfp = new IdentityHashMap();
    public final String axfq;
    private SFColorRGBA Color;

    public kau(String string) {
        this.axfq = string;
        this.Color = SFColorRGBA.COLORSHIFT_NEUTRAL;
    }

    public final boolean oup() {
        return this.axfp.isEmpty();
    }

    public final void ouq() {
        while (!this.axfp.isEmpty()) {
            kuo kuo2 = (kuo)this.axfp.keySet().iterator().next();
            this.aaa(false, kuo2);
        }
    }

    public final void aaa(boolean bl, kuo kuo2) {
        kav kav2;
        if (this.aab(kuo2) == bl) {
            return;
        }
        if (bl) {
            kav2 = new kav(this, kuo2);
            this.axfp.put(kuo2, kav2);
        } else {
            kav2 = this.aac(kuo2);
            this.axfp.remove(kuo2);
        }
        kuo2.oux().aaa(bl, kav2);
        kuo2.aac(bl, this);
        assert (this.aab(kuo2) == bl);
    }

    public final boolean aab(kuo kuo2) {
        return this.aac(kuo2) != null;
    }

    public final boolean abn(SFColorRGBA sFColorRGBA) {
        if (sFColorRGBA.equals(this.Color)) {
            return false;
        }
        this.Color = sFColorRGBA;
        for (kav kav2 : this.axfp.values()) {
            kuo kuo2 = kav2.axft;
            kuo2.poh();
        }
        return true;
    }

    public final SFColorRGBA our() {
        return this.Color;
    }

    public String toString() {
        return null;
    }

    private kav aac(kuo kuo2) {
        return (kav)this.axfp.get(kuo2);
    }
}

