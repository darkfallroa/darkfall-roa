// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class qxs {
    public static final int cjxv = 50;
    public static final qxs cjxw = new qxs();
    private final Deque cjxx = new ArrayDeque();
    private int cjxy = 0;
    private long cruu = 1L;
    private final nfo cjxz = new nfo();

    private qxs() {
    }

    public final nfo vwm() {
        return this.cjxz;
    }

    public final void aek(String string, String string2) {
        this.aam(string, string2, null);
    }

    public final void aam(String string, String string2, String string3) {
        if (string == null || string.length() == 0) {
            return;
        }
        this.cjxx.addFirst(new qxt(string, string2, System.currentTimeMillis(), string3, this.cruu++));
        while (this.cjxx.size() > 50) {
            this.cjxx.removeLast();
        }
        ++this.cjxy;
        this.cjxz.say();
    }

    public final List vwn() {
        return new ArrayList(this.cjxx);
    }

    public final int vwo() {
        return this.cjxy;
    }

    public final boolean vwp() {
        return this.cjxy > 0;
    }

    public final void vwq() {
        if (this.cjxy == 0) {
            return;
        }
        this.cjxy = 0;
        this.cjxz.say();
    }

    public final void vwr() {
        if (this.cjxx.isEmpty() && this.cjxy == 0) {
            return;
        }
        this.cjxx.clear();
        this.cjxy = 0;
        this.cjxz.say();
    }
}

