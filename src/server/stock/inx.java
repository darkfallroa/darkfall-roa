// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class inx
extends hhv {
    public static final inx iZN;
    private final jyn iZO = new jyn(null);
    private final bml iZP = new bml(null);
    protected final String Name;
    static final /* synthetic */ boolean s;

    private inx() {
        super(hhv.hYJ);
        this.Name = null;
    }

    public inx(String string) {
        this(string, inx.bHN());
    }

    public inx(String string, List list) {
        this(string, new ArrayList(list));
    }

    private inx(String string, ArrayList arrayList) {
        super(iZN, kbv.class, arrayList);
        this.Name = string;
    }

    gve bHJ() {
        return this.iZO;
    }

    gve bHK() {
        return this.iZP;
    }

    public final kbv bHL() {
        return this.bHM();
    }

    @Override
    protected final fse bqc() {
        return this.bHL();
    }

    protected kbv bHM() {
        return new kbv(this);
    }

    public final int a(String string, chz chz2, iya iya2) {
        if (!s && chz2 == null) {
            throw new AssertionError();
        }
        if (!s && this.ae(string) != -1) {
            throw new AssertionError();
        }
        byl byl2 = new byl(chz2, string, iya2);
        int n2 = this.hYL.size();
        this.hYL.add(n2, byl2);
        this.iZO.Gf(n2);
        return n2;
    }

    public final int a(String string, iya iya2) {
        return this.a(string, iya2.bLE(), iya2);
    }

    public final void removeField(String string) {
        int n2 = this.ae(string);
        if (!s && n2 == -1) {
            throw new AssertionError();
        }
        this.hYL.remove(n2);
        this.iZP.iw(n2);
    }

    @Override
    protected String BT() {
        return this.Name;
    }

    private static List bHN() {
        return Collections.emptyList();
    }

    static {
        s = !kbv.class.desiredAssertionStatus();
        iZN = new inx();
    }
}

