// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.util.SFColorRGBA;

public class fbz
extends ivp {
    private final iiv bd = new iiv(null);
    private final List fVL = new LinkedList();

    public fbz(hnf hnf2, bnf bnf2, an an2) {
        super(hnf2.JP, bnf2, an2);
        this.s(this.jjc);
        this.d(true);
    }

    @Override
    protected void ah() {
        assert (this.isConstructed());
        this.d(false);
        super.ah();
    }

    @Override
    protected void a(double d2) {
        assert (this.isConstructed());
        this.bd.T(new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)d2));
        super.a(d2);
    }

    @Override
    protected void a(boolean bl2, eqi eqi2) {
        assert (this.isConstructed());
        super.a(bl2, eqi2);
        if (eqi2 instanceof ifs) {
            if (bl2) {
                this.a((ifs)eqi2);
            } else {
                for (ekz ekz2 : this.fVL) {
                    if (ekz.a(ekz2) != eqi2) continue;
                    this.fVL.remove(ekz2);
                    ekz2.cleanup();
                    break;
                }
            }
        }
    }

    private void s(eqi eqi2) {
        if (eqi2 instanceof ifs) {
            this.a((ifs)eqi2);
        } else if (eqi2 instanceof alc) {
            alc alc2 = (alc)eqi2;
            for (eqi eqi3 : alc2.yk()) {
                this.s(eqi3);
            }
        }
    }

    private void a(ifs ifs2) {
        this.fVL.add(new ekz(this, ifs2));
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }

    static /* synthetic */ iiv a(fbz fbz2) {
        return fbz2.bd;
    }
}

