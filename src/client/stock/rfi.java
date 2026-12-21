// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.util.SFGUID;

public class rfi {
    public static final double cmjx = 60.0;
    private final rfj cmjy;
    private final Set cmjz = ner.rzl();
    private int cmjr = 0;
    private int cmka = 0;
    private boolean cmkb = false;
    private boolean cmkc = false;

    public rfi(rfj rfj2) {
        this.cmjy = rfj2;
    }

    public void reset() {
        ++this.cmjr;
        this.cmjz.clear();
        this.cmka = 0;
        this.cmkb = false;
        this.cmkc = false;
    }

    public void woy() {
        this.cmkc = true;
    }

    public void acf(SFGUID sFGUID, boolean bl) {
        if (!bl || sFGUID == null) {
            this.cmkc = true;
            return;
        }
        this.cmkb = true;
        this.buu(sFGUID);
    }

    public void aaa(Map map2, double d, SFGUID sFGUID) {
        if (map2 == null) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            SFGUID sFGUID2;
            if (rfi.aaa((Double)entry.getValue(), d) || (sFGUID2 = (SFGUID)entry.getKey()) == null || sFGUID2.equals(sFGUID)) continue;
            this.buu(sFGUID2);
        }
    }

    public static void aaa(Map map2, double d) {
        Iterator iterator = map2.entrySet().iterator();
        while (iterator.hasNext()) {
            if (!rfi.aaa((Double)iterator.next().getValue(), d)) continue;
            iterator.remove();
        }
    }

    private static boolean aaa(Double d, double d2) {
        return d == null || d2 > d + 60.0;
    }

    public void ack(int n, boolean bl) {
        if (n != this.cmjr) {
            return;
        }
        if (this.cmka > 0) {
            --this.cmka;
        }
        if (!bl) {
            this.cmkc = true;
        }
    }

    public boolean woz() {
        return this.cmkb && !this.cmkc && this.cmka == 0;
    }

    private void buu(SFGUID sFGUID) {
        if (this.cmkc) {
            return;
        }
        if (!this.cmjz.add(sFGUID)) {
            return;
        }
        ++this.cmka;
        this.cmjy.abm(this.cmjr, sFGUID);
    }
}

