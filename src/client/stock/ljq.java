// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import spenefett.util.SFGameTime;

public class ljq
extends ljg {
    private final Set bcik = ner.rzl();
    private final Set bcil = ner.rzl();
    private List bcim = ner.rzo();
    private boolean bcin = false;

    public final void aaa(ljo ljo2, ljh ljh2) {
        if (this.bcin) {
            this.bcim.add(new ljr(ljo2, ljh2, true));
        } else {
            this.aac(ljo2, ljh2);
        }
    }

    public final void aab(ljo ljo2, ljh ljh2) {
        if (this.bcin) {
            this.bcim.add(new ljr(ljo2, ljh2, false));
        } else {
            this.aad(ljo2, ljh2);
        }
    }

    private final void aac(ljo ljo2, ljh ljh2) {
        assert (!ljo2.qco());
        assert (!this.bcik.contains(ljo2));
        assert (!this.bcil.contains(ljo2));
        ljo2.aaf(ljh2);
        this.bcik.add(ljo2);
        if (ljo2.qcq()) {
            this.bcil.add(ljo2);
        }
    }

    private final void aad(ljo ljo2, ljh ljh2) {
        assert (ljo2.qco());
        assert (this.bcik.contains(ljo2));
        if (ljo2.qcq()) assert (this.bcil.contains(ljo2));
        ljo2.aag(ljh2);
        this.bcik.remove(ljo2);
        if (ljo2.qcq()) {
            this.bcil.remove(ljo2);
        }
    }

    @Override
    public void tick(SFGameTime sFGameTime) {
        if (!this.bcil.isEmpty()) {
            this.bcin = true;
            for (Object object : this.bcil) {
                ((liq)object).tick(sFGameTime);
                if (!((ljo)object).qcr()) continue;
                this.aab((ljo)object, ((ljo)object).qcp());
            }
            this.bcin = false;
        }
        if (!this.bcim.isEmpty()) {
            Object object;
            List list = this.bcim;
            this.bcim = ner.rzo();
            object = list.iterator();
            while (object.hasNext()) {
                ljr ljr2 = (ljr)object.next();
                if (ljr2.bcir) {
                    this.aac(ljr2.bcip, ljr2.bciq);
                    if (!ljr2.bcip.qcq()) continue;
                    ljr2.bcip.tick(sFGameTime);
                    continue;
                }
                this.aad(ljr2.bcip, ljr2.bciq);
            }
        }
    }
}

