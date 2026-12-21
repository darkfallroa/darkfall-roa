// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class noy
extends nrs {
    public static final noy bvek;
    public final boolean bvel;
    static final /* synthetic */ boolean bvem;

    private noy() {
        super(nov.bved);
        this.bvel = true;
    }

    protected noy(nov nov2) {
        super(nov2);
        this.bvel = false;
    }

    public final List srd() {
        if (!bvem && this.bvel) {
            throw new AssertionError();
        }
        return this.srg();
    }

    public final int bua(String string) {
        if (!bvem && this.bvel) {
            throw new AssertionError();
        }
        if (!bvem && string == null) {
            throw new AssertionError();
        }
        List list = this.srd();
        for (int i = 0; i < list.size(); ++i) {
            if (!((noz)list.get((int)i)).bvep.equals(string)) continue;
            return i;
        }
        return -1;
    }

    public final nox sre() {
        if (!bvem && this.bvel) {
            throw new AssertionError();
        }
        return this.srf();
    }

    protected nox srf() {
        if (!bvem) {
            throw new AssertionError();
        }
        return null;
    }

    protected List srg() {
        if (!bvem) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected final nrq srh() {
        if (!bvem && this.bvel) {
            throw new AssertionError();
        }
        return this.srf();
    }

    @Override
    public final boolean aaa(nrs nrs2) {
        if (nrs2 instanceof noy) {
            return this.aaa((noy)nrs2);
        }
        if (!bvem) {
            throw new AssertionError();
        }
        return false;
    }

    public boolean aaa(noy noy2) {
        List list = this.srd();
        List list2 = noy2.srd();
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); ++i) {
            nov nov2 = ((noz)list2.get((int)i)).bveo;
            if (((noz)list.get((int)i)).bveo.aab(nov2)) continue;
            return false;
        }
        return true;
    }

    static {
        bvem = !nox.class.desiredAssertionStatus();
        bvek = new noy();
    }
}

