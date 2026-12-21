// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;
import spenefett.util.SFPoint;

public final class lpy
implements IPersistable {
    public static final IPersistor Persistor = new klz();
    public final String TextureName;
    public final SFPoint jja;

    public lpy(int n2, int n3, String string) {
        this.TextureName = string;
        this.jja = new SFPoint(n2, n3);
    }
}

