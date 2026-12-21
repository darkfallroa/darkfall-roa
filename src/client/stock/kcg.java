// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;

public class kcg {
    public static final hhq axnw = hhq.akxy;
    final nko axnx;
    private final ndk axny = new kch(this);
    private final ndk axnz = new kci(this);
    kau alhi;
    private int axoa;
    double Duration;
    double axob;
    float axoc;
    float axod;

    public kcg(nde nde2) {
        this.axnx = new nko(nde2);
    }

    public final void aaa(SFComponent sFComponent, int n, double d, float f, float f2) {
        assert (this.alhi == null);
        assert (sFComponent != null);
        assert ((double)n > 0.0);
        assert (d > 0.0);
        this.alhi = new kau(null);
        this.aai(sFComponent);
        this.axoa = n;
        this.axob = d;
        this.axoc = f;
        this.axod = f2;
        this.alhi.abn(new SFColorRGBA(1.0f, 1.0f, 1.0f, this.axoc));
        this.Duration = (double)this.axoa * this.axob;
        assert (this.Duration > 0.0);
        this.axnx.aiu(this.Duration);
        this.bal(true);
    }

    private void aai(SFComponent sFComponent) {
        if (sFComponent instanceof kuo) {
            kuo kuo2 = (kuo)sFComponent;
            this.alhi.aaa(true, kuo2);
        }
        if (sFComponent instanceof kay) {
            for (SFComponent sFComponent2 : ((kay)sFComponent).oxp()) {
                this.aai(sFComponent2);
            }
        }
    }

    void pbj() {
        this.bal(false);
        this.alhi.ouq();
        this.alhi = null;
    }

    private void bal(boolean bl) {
        this.axnx.skr().aaa(bl, this.axny);
        this.axnx.sks().aaa(bl, this.axnz);
    }
}

