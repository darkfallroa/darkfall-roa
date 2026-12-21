// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.util.SFGUID;

final class qqk
implements Comparator {
    private final SFGUID chdd;

    qqk(SFGUID sFGUID) {
        this.chdd = sFGUID;
    }

    public int aaa(hue hue2, hue hue3) {
        String string;
        boolean bl;
        boolean bl2 = this.chdd != null && this.chdd.equals(hue2.moa());
        boolean bl3 = bl = this.chdd != null && this.chdd.equals(hue3.moa());
        if (bl2 != bl) {
            return bl2 ? -1 : 1;
        }
        String string2 = hue2.aooe == null ? null : hue2.aooe.fjh();
        String string3 = string = hue3.aooe == null ? null : hue3.aooe.fjh();
        int n = string2 == null && string == null ? 0 : (string2 == null ? -1 : (string == null ? 1 : string2.compareToIgnoreCase(string)));
        if (n != 0) {
            return n;
        }
        long l = hue2.moa() == null ? 0L : hue2.moa().getGUID();
        long l2 = hue3.moa() == null ? 0L : hue3.moa().getGUID();
        return Long.compare(l, l2);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((hue)object, (hue)object2);
    }
}

