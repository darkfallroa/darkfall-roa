// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class kbn {
    public static final hhq axjn = hhq.akxy;
    final nde axjo;
    protected final kau axjp;
    final float axjq;
    final float axjr;
    private final ndk axjs = new kbo(this);
    boolean amkw;
    float axjt = 1.0f;
    float axju = 1.0f;
    private boolean ypm;

    public kbn(nde nde2, kau kau2, float f, float f2) {
        this.axjo = nde2;
        this.axjp = kau2;
        this.axjq = f;
        this.axjr = f2;
        this.bal(true);
        this.amkw = true;
    }

    public final void oyn() {
        assert (this.amkw);
        this.atp(this.axjt);
        this.oyr();
        this.bal(false);
        this.amkw = false;
    }

    public final void bfc(boolean bl) {
        assert (this.amkw);
        this.atn(bl ? 1.0f : 0.0f);
    }

    public final boolean oyo() {
        assert (this.amkw);
        return this.axjt == 1.0f;
    }

    private void atn(float f) {
        if (nfu.abs(f, this.axjt)) {
            return;
        }
        this.axjt = f;
        this.oyp();
    }

    private void oyp() {
        this.oyr();
    }

    void ato(float f) {
        float f2 = f >= Math.abs(this.axjt - this.axju) ? this.axjt : (this.axjt < this.axju ? this.axju - f : this.axju + f);
        this.atp(f2);
    }

    private void atp(float f) {
        if (nfu.abs(f, this.axju)) {
            return;
        }
        this.axju = f;
        this.oyq();
    }

    private void oyq() {
        this.axjp.abn(new SFColorRGBA(1.0f, 1.0f, 1.0f, this.axju));
        this.oyr();
    }

    private void oyr() {
        if (!nfu.abs(this.axju, this.axjt)) {
            if (!this.ypm) {
                this.axjo.rym().aaa(true, this.axjs);
                this.ypm = true;
            }
        } else if (this.ypm) {
            this.axjo.rym().aaa(false, this.axjs);
            this.ypm = false;
        }
        assert (this.axjo.rym().aaa(this.axjs) == !nfu.abs(this.axju, this.axjt));
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

