// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import spenefett.util.SFGameTime;

public class aoc
extends hog {
    private final Set aLM = kvs.cgA();
    private final Set aLN = kvs.cgA();
    private List aLO = kvs.cgD();
    private boolean aLP = false;

    public final void a(jti jti2, ify ify2) {
        if (this.aLP) {
            this.aLO.add(new fpe(jti2, ify2, true));
        } else {
            this.c(jti2, ify2);
        }
    }

    public final void b(jti jti2, ify ify2) {
        if (this.aLP) {
            this.aLO.add(new fpe(jti2, ify2, false));
        } else {
            this.d(jti2, ify2);
        }
    }

    private final void c(jti jti2, ify ify2) {
        assert (!jti2.bUr());
        assert (!this.aLM.contains(jti2));
        assert (!this.aLN.contains(jti2));
        jti2.f(ify2);
        this.aLM.add(jti2);
        if (jti2.aaa()) {
            this.aLN.add(jti2);
        }
    }

    private final void d(jti jti2, ify ify2) {
        assert (jti2.bUr());
        assert (this.aLM.contains(jti2));
        if (jti2.aaa()) assert (this.aLN.contains(jti2));
        jti2.g(ify2);
        this.aLM.remove(jti2);
        if (jti2.aaa()) {
            this.aLN.remove(jti2);
        }
    }

    @Override
    public void tick(SFGameTime sFGameTime) {
        if (!this.aLN.isEmpty()) {
            this.aLP = true;
            for (Object object : this.aLN) {
                ((hmr)object).tick(sFGameTime);
                if (!((jti)object).aab()) continue;
                this.b((jti)object, ((jti)object).bUs());
            }
            this.aLP = false;
        }
        if (!this.aLO.isEmpty()) {
            Object object;
            List list = this.aLO;
            this.aLO = kvs.cgD();
            object = list.iterator();
            while (object.hasNext()) {
                fpe fpe2 = (fpe)object.next();
                if (fpe2.gls) {
                    this.c(fpe2.ewH, fpe2.glr);
                    if (!fpe2.ewH.aaa()) continue;
                    fpe2.ewH.tick(sFGameTime);
                    continue;
                }
                this.d(fpe2.ewH, fpe2.glr);
            }
        }
    }
}

