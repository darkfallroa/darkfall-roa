// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lhk
extends kuo {
    private boolean Initialized;
    private final lii bbyv;

    public lhk(lhy lhy2, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID) {
        this(lhy2, string, sFPoint, sFSize, new lii(lhy2, sFGUID));
    }

    private lhk(lhy lhy2, String string, SFPoint sFPoint, SFSize sFSize, lii lii2) {
        super(lhy2, string, sFPoint, sFSize, lii2);
        this.bbyv = lii2;
    }

    public final lii pxi() {
        return (lii)this.poe();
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

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.poi();
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

