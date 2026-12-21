// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;
import spenefett.util.SFColorRGBA;

class idu
implements ndk {
    static final /* synthetic */ boolean aptp;
    final /* synthetic */ idt aptq;

    idu(idt idt2) {
        this.aptq = idt2;
    }

    @Override
    public final void observeEvent() {
        double d = this.aptq.aptm.skn();
        Objects.requireNonNull(this.aptq.lyt().annr);
        double d2 = d * 5.0;
        d2 = Math.sin(d2);
        d2 = Math.abs(d2);
        float f = (float)d2;
        f *= 1.5f;
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (!(aptp || f >= 0.0f && f <= 1.0f)) {
            throw new AssertionError();
        }
        this.aptq.aptj.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, f));
    }

    static {
        aptp = !idt.class.desiredAssertionStatus();
    }
}

