// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class lgd
extends lfz {
    hhq akvo = hhq.akxy;
    public final lgr bbvu;
    public final Set bbvv = new HashSet();
    private final ndk bbvw = new lge(this);
    private final lgg bbvx;
    public boolean amkw;

    public lgd(lgr lgr2) {
        this(lgr2, new lgg());
    }

    private lgd(lgr lgr2, lgg lgg2) {
        super(lgr2.nqw(), lgg2);
        this.bbvu = lgr2;
        this.bbvx = lgg2;
        this.amkw = true;
        this.bat(true);
    }

    public final void pvz() {
        assert (this.amkw);
        this.bat(false);
        this.amkw = false;
    }

    public final boolean abc(Object object) {
        assert (this.amkw);
        if (!this.bbvu.abk(object)) {
            return false;
        }
        return this.bbvu.abl(object) != null;
    }

    public final boolean abd(Object object) {
        assert (this.amkw);
        assert (this.abc(object));
        return this.bbvv.contains(object);
    }

    public final void aaa(Object object, boolean bl) {
        assert (this.amkw);
        assert (this.abc(object));
        if (this.bbvv.contains(object) == bl) {
            return;
        }
        if (bl) {
            this.bbvv.add(object);
        } else {
            this.bbvv.remove(object);
        }
        assert (this.bbvv.contains(object) == bl);
        this.pwd();
    }

    public final void abe(Object object) {
        assert (this.amkw);
        assert (object != null);
        if ((object = this.bbvu.abj(object)) == null) {
            return;
        }
        boolean bl = false;
        while (object != null) {
            if (!this.bbvv.contains(object)) {
                bl = true;
                this.bbvv.add(object);
            }
            object = this.bbvu.abj(object);
        }
        if (bl) {
            this.pwd();
        }
    }

    public final void pwa() {
        if (this.bbvv.isEmpty()) {
            return;
        }
        this.bbvv.clear();
        this.pwd();
    }

    public final int abf(Object object) {
        return this.bbvx.abi(object);
    }

    public final Object abg(Object object) {
        Object object2;
        if ((object = this.bbvu.abl(object)) == null) {
            return null;
        }
        while ((object2 = this.bbvu.abm(object)) != null) {
            object = object2;
        }
        return object;
    }

    public int diq(int n) {
        return this.bbvx.dir((int)n).aamw;
    }

    @Override
    public Object cxb(int n) {
        assert (this.amkw);
        return this.bbvx.dir((int)n).bayu;
    }

    @Override
    public Object aaa(Object object, int n) {
        return this.bbvu.aaa(object, n);
    }

    void pwb() {
        assert (this.amkw);
        this.pwc();
        this.bgs(true);
    }

    private boolean pwc() {
        boolean bl = false;
        Iterator iterator = this.bbvv.iterator();
        while (iterator.hasNext()) {
            Object e = iterator.next();
            assert (e != null);
            if (this.bbvu.abk(e)) continue;
            iterator.remove();
            bl = true;
        }
        return bl;
    }

    private void pwd() {
        this.bgs(false);
    }

    private void bgs(boolean bl) {
        boolean bl2 = bl;
        int n = 0;
        Object object = this.bbvu.abl(null);
        int n2 = 0;
        while (object != null) {
            block8: {
                lgf lgf2 = this.bbvx.dis(n);
                if (lgf2.bayu != object || lgf2.aamw != n2) {
                    lgf2.bayu = object;
                    lgf2.aamw = n2;
                    bl2 = true;
                }
                if (this.bbvu.abl(object) != null && this.abd(object)) {
                    ++n2;
                    object = this.bbvu.abl(object);
                } else {
                    Object object2 = this.bbvu.abm(object);
                    if (object2 != null) {
                        object = object2;
                    } else {
                        do {
                            --n2;
                            if ((object = this.bbvu.abj(object)) == null) break block8;
                        } while ((object2 = this.bbvu.abm(object)) == null);
                        object = object2;
                    }
                }
            }
            ++n;
        }
        this.bbvx.dit(n);
        if (bl2) {
            this.bbvo.say();
        }
    }

    private boolean abh(Object object) {
        if (object == null) {
            return false;
        }
        if ((object = this.bbvu.abj(object)) == null) {
            return false;
        }
        if (!this.bbvv.contains(object)) {
            return true;
        }
        return this.abh(object);
    }

    private void bat(boolean bl) {
        this.bbvu.mih().aaa(bl, this.bbvw);
    }
}

