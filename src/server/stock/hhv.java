// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class hhv
extends mm {
    public static final hhv hYJ;
    private final Class hYK;
    protected final List hYL;
    protected final List hYM;
    static final /* synthetic */ boolean s;

    private hhv() {
        this(mm.uT);
    }

    protected hhv(chz chz2) {
        super(chz2);
        this.hYK = null;
        this.hYL = null;
        this.hYM = null;
    }

    public hhv(Class clazz, List list) {
        this(hYJ, clazz, list);
    }

    protected hhv(chz chz2, Class clazz, List list) {
        super(chz2);
        this.hYK = clazz;
        this.hYL = list;
        List list2 = lrm.bq(list);
        this.hYM = Collections.unmodifiableList(list2);
    }

    public final fse bqb() {
        return this.bqc();
    }

    protected fse bqc() {
        if (this.hYK == fse.class) {
            return new fse(this);
        }
        try {
            return (fse)this.hYK.newInstance();
        }
        catch (Exception exception) {
            if (!s) {
                throw new AssertionError();
            }
            return null;
        }
    }

    @Override
    protected final dvn ix() {
        return this.bqb();
    }

    @Override
    protected String BT() {
        return super.BT();
    }

    @Override
    protected List iy() {
        return this.hYM;
    }

    public List bqd() {
        return lrm.bq(this.iv());
    }

    public ArrayList bqe() {
        ArrayList<iya> arrayList = new ArrayList<iya>(this.iv().size());
        for (byl byl2 : this.bqd()) {
            iya iya2 = byl2.bkK.aeg();
            if (byl2.dpq != null) {
                if (!s && !iya2.bLE().b(byl2.dpq.bLE())) {
                    throw new AssertionError();
                }
                iya2.i(byl2.dpq);
            }
            arrayList.add(iya2);
        }
        return arrayList;
    }

    static {
        s = !fse.class.desiredAssertionStatus();
        hYJ = new hhv();
    }
}

