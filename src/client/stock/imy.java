// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gui.darkfall.components.SFComponentInventory;

public final class imy
implements Comparator {
    private boolean arak;
    static final /* synthetic */ boolean aral;

    public imy(SFComponentInventory sFComponentInventory, boolean bl) {
        this.arak = bl;
    }

    public int aaa(hsc hsc2, hsc hsc3) {
        if (!aral && hsc2.aobs.Type != hsc3.aobs.Type) {
            throw new AssertionError();
        }
        float f = 0.0f;
        float f2 = 0.0f;
        afu afu2 = hsc2.adb(640);
        afu afu3 = hsc3.adb(640);
        if (this.arak && afu2 != null && afu3 != null) {
            f = afu2.aom();
            f2 = afu3.aom();
        } else {
            afu afu4 = hsc2.adb(1232);
            afu afu5 = hsc3.adb(1232);
            if (afu4 != null && afu5 != null) {
                f = afu4.aom();
                f2 = afu5.aom();
            }
        }
        return Float.compare(f, f2);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((hsc)object, (hsc)object2);
    }

    static {
        aral = !SFComponentInventory.class.desiredAssertionStatus();
    }
}

