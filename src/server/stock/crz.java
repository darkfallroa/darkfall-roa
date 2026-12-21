// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class crz
extends gyr {
    xr bK = xr.Xf;
    public final eck aJJ;
    public final Set dYq = new HashSet();
    private final hcz dYr = new lqs(this);
    private final ixu dYs;
    public boolean bO;

    public crz(eck eck2) {
        this(eck2, new ixu(null));
    }

    private crz(eck eck2, ixu ixu2) {
        super(eck2.getFieldCount(), ixu2);
        this.aJJ = eck2;
        this.dYs = ixu2;
        this.bO = true;
        this.k(true);
    }

    public final void dispose() {
        assert (this.bO);
        this.k(false);
        this.bO = false;
    }

    public final boolean J(Object object) {
        assert (this.bO);
        return this.aJJ.S(object) != null;
    }

    public final boolean K(Object object) {
        assert (this.bO);
        assert (this.J(object));
        return this.dYq.contains(object);
    }

    public final void b(Object object, boolean bl2) {
        assert (this.bO);
        assert (this.J(object));
        if (this.dYq.contains(object) == bl2) {
            return;
        }
        if (bl2) {
            this.dYq.add(object);
        } else {
            this.dYq.remove(object);
        }
        assert (this.dYq.contains(object) == bl2);
        this.ajj();
    }

    public final void L(Object object) {
        assert (this.bO);
        assert (object != null);
        if ((object = this.aJJ.Q(object)) == null) {
            return;
        }
        boolean bl2 = false;
        while (object != null) {
            if (!this.dYq.contains(object)) {
                bl2 = true;
                this.dYq.add(object);
            }
            object = this.aJJ.Q(object);
        }
        if (bl2) {
            this.ajj();
        }
    }

    public final void Ai() {
        if (this.dYq.isEmpty()) {
            return;
        }
        this.dYq.clear();
        this.ajj();
    }

    public final int M(Object object) {
        return this.dYs.M(object);
    }

    public final Object N(Object object) {
        Object object2;
        if ((object = this.aJJ.S(object)) == null) {
            return null;
        }
        while ((object2 = this.aJJ.T(object)) != null) {
            object = object2;
        }
        return object;
    }

    public int mj(int n2) {
        return this.dYs.Es((int)n2).ks;
    }

    @Override
    public Object cb(int n2) {
        assert (this.bO);
        return this.dYs.Es((int)n2).Lm;
    }

    @Override
    public Object b(Object object, int n2) {
        return this.aJJ.b(object, n2);
    }

    private void ajh() {
        assert (this.bO);
        this.aji();
        this.eP(true);
    }

    private boolean aji() {
        boolean bl2 = false;
        Iterator iterator = this.dYq.iterator();
        while (iterator.hasNext()) {
            Object e2 = iterator.next();
            assert (e2 != null);
            if (this.aJJ.R(e2)) continue;
            iterator.remove();
            bl2 = true;
        }
        return bl2;
    }

    private void ajj() {
        this.eP(false);
    }

    private void eP(boolean bl2) {
        boolean bl3 = bl2;
        int n2 = 0;
        Object object = this.aJJ.S(null);
        int n3 = 0;
        while (object != null) {
            block8: {
                lbb lbb2 = this.dYs.Et(n2);
                if (lbb2.Lm != object || lbb2.ks != n3) {
                    lbb2.Lm = object;
                    lbb2.ks = n3;
                    bl3 = true;
                }
                if (this.aJJ.S(object) != null && this.K(object)) {
                    ++n3;
                    object = this.aJJ.S(object);
                } else {
                    Object object2 = this.aJJ.T(object);
                    if (object2 != null) {
                        object = object2;
                    } else {
                        do {
                            --n3;
                            if ((object = this.aJJ.Q(object)) == null) break block8;
                        } while ((object2 = this.aJJ.T(object)) == null);
                        object = object2;
                    }
                }
            }
            ++n2;
        }
        this.dYs.Eu(n2);
        if (bl3) {
            this.pw.aKM();
        }
    }

    private boolean O(Object object) {
        if (object == null) {
            return false;
        }
        if ((object = this.aJJ.Q(object)) == null) {
            return false;
        }
        if (!this.dYq.contains(object)) {
            return true;
        }
        return this.O(object);
    }

    private void k(boolean bl2) {
        this.aJJ.gO().a(bl2, this.dYr);
    }

    static /* synthetic */ void a(crz crz2) {
        crz2.ajh();
    }
}

