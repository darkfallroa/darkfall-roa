// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

class kch
implements ndk {
    static final /* synthetic */ boolean axof;
    final /* synthetic */ kcg axog;

    kch(kcg kcg2) {
        this.axog = kcg2;
    }

    @Override
    public final void observeEvent() {
        if (!axof && !this.axog.axnx.skp()) {
            throw new AssertionError();
        }
        if (!axof && this.axog.alhi == null) {
            throw new AssertionError();
        }
        double d = this.axog.axnx.skv();
        if (!(axof || d >= 0.0 && d <= this.axog.Duration)) {
            throw new AssertionError();
        }
        double d2 = Math.cos(d / this.axog.axob * Math.PI);
        if (!(axof || d2 >= -1.0 && d2 <= 1.0)) {
            throw new AssertionError();
        }
        d2 = (1.0 + d2) / 2.0;
        d2 = (double)this.axog.axoc + d2 * (double)(this.axog.axod - this.axog.axoc);
        if (!(axof || d2 >= (double)this.axog.axoc && d2 <= (double)this.axog.axod)) {
            throw new AssertionError();
        }
        SFColorRGBA sFColorRGBA = new SFColorRGBA(1.0f, 1.0f, 1.0f, (float)d2, true);
        this.axog.alhi.abn(sFColorRGBA);
    }

    static {
        axof = !kcg.class.desiredAssertionStatus();
    }
}

