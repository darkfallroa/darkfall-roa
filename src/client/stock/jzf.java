// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPoint;

public final class jzf
implements IPersistable {
    public static final IPersistor awtd = new jzg();
    public final String awte;
    public final SFPoint awtf;

    public jzf(int n, int n2, String string) {
        this.awte = string;
        this.awtf = new SFPoint(n, n2);
    }
}

