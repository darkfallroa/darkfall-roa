// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;

public class kvo
extends kuo {
    private boolean Initialized;
    private nkh Texture;
    private float Rotation;
    private final SFVector2 bakh;
    private final ndd baki;

    public kvo(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2) {
        this(kbr2, string, sFPoint, sFSize, nkh2, null);
    }

    public kvo(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, nkh nkh2, ndd ndd2) {
        super(kbr2, string, sFPoint, sFSize != null ? sFSize : nkh2.btxx, (kad)kbr2.ozg());
        this.Texture = nkh2;
        this.bakh = new SFVector2(1.0f, 1.0f);
        this.Rotation = 0.0f;
        this.baki = ndd2;
        this.ppl();
        this.ppg().aaa(this.Texture);
        this.ppg().aag(this.bakh);
        this.ppg().setRotation(this.Rotation);
    }

    public final kae ppg() {
        return (kae)this.poe();
    }

    public final nkh pph() {
        return this.Texture;
    }

    public final void aag(nkh nkh2) {
        if (nkh2.aam(this.Texture)) {
            return;
        }
        this.Texture = nkh2;
        this.ppk();
    }

    public final SFVector2 ppi() {
        return new SFVector2(this.bakh);
    }

    public final void abi(float f, float f2) {
        if (nfu.abs((float)f, (float)this.bakh.x) && nfu.abs((float)f2, (float)this.bakh.y)) {
            return;
        }
        this.bakh.x = f;
        this.bakh.y = f2;
        this.ppg().aag(this.bakh);
    }

    public final void aal(SFVector2 sFVector2) {
        this.abi(sFVector2.x, sFVector2.y);
    }

    public final float ppj() {
        return this.Rotation;
    }

    public final void ats(float f) {
        if (nfu.abs((float)f, (float)this.Rotation)) {
            return;
        }
        this.Rotation = f;
        this.ppg().setRotation(this.Rotation);
    }

    protected void ppk() {
        this.ppg().aaa(this.Texture);
        this.ppl();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void aei(List list) {
    }

    public String toString() {
        return super.toString();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.ppl();
    }

    public boolean agi(int n, int n2) {
        if (!super.agi(n, n2)) {
            return false;
        }
        if (this.baki != null) {
            int n3 = this.Texture.btxy ? (int)((float)n * this.bakh.x) : n % this.Texture.btxx.W;
            int n4 = this.Texture.btxz ? (int)((float)n2 * this.bakh.y) : n2 % this.Texture.btxx.H;
            return !this.baki.ajn(n3, n4);
        }
        return true;
    }

    private void ppl() {
        float f = this.Texture.btxy ? (float)this.ovt() / (float)this.Texture.btxx.W : 1.0f;
        float f2 = this.Texture.btxz ? (float)this.ovu() / (float)this.Texture.btxx.H : 1.0f;
        this.abi(f, f2);
    }

    private void bal(boolean bl) {
        assert (nfe.bpc((boolean)bl));
    }
}

