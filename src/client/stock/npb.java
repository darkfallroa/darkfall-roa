// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class npb
extends noy {
    public static final npb bver;
    private final Class bves;
    protected final List bvet;
    protected final List bveu;
    static final /* synthetic */ boolean bvev;

    private npb() {
        this(noy.bvek);
    }

    protected npb(nov nov2) {
        super(nov2);
        this.bves = null;
        this.bvet = null;
        this.bveu = null;
    }

    public npb(Class clazz, List list) {
        this(bver, clazz, list);
    }

    protected npb(nov nov2, Class clazz, List list) {
        super(nov2);
        this.bves = clazz;
        this.bvet = list;
        List list2 = noa.afn(list);
        this.bveu = Collections.unmodifiableList(list2);
    }

    public final npa srj() {
        return this.srk();
    }

    protected npa srk() {
        if (this.bves == npa.class) {
            return new npa(this);
        }
        try {
            return (npa)this.bves.newInstance();
        }
        catch (Exception exception) {
            if (!bvev) {
                throw new AssertionError();
            }
            return null;
        }
    }

    @Override
    protected final nox srf() {
        return this.srj();
    }

    @Override
    protected String mcv() {
        return super.mcv();
    }

    @Override
    protected List srg() {
        return this.bveu;
    }

    public List srl() {
        return noa.afn(this.srd());
    }

    public ArrayList srm() {
        ArrayList<now> arrayList = new ArrayList<now>(this.srd().size());
        for (npc npc2 : this.srl()) {
            now now2 = npc2.bveo.sqp();
            if (npc2.bvex != null) {
                if (!bvev && !now2.sqv().aab(npc2.bvex.sqv())) {
                    throw new AssertionError();
                }
                now2.aai(npc2.bvex);
            }
            arrayList.add(now2);
        }
        return arrayList;
    }

    static {
        bvev = !npa.class.desiredAssertionStatus();
        bver = new npb();
    }
}

