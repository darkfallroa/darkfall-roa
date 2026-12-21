// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kyo
extends kay {
    private final SFComponentText batw;
    private final SFComponentText batx;
    private boolean Initialized;

    public int pra() {
        return this.batx.pqk();
    }

    public kyo(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kyp kyp2, String string2) {
        super(kbr2, string, sFPoint, sFSize);
        this.batx = new SFComponentText(this.axfv, null, SFPoint.ZERO.newTranslated(kyp2.bauf), sFSize, kyo.aaa(kyp2, true), string2);
        this.aal(this.batx);
        this.batw = new SFComponentText(this.axfv, null, SFPoint.ZERO, sFSize, kyo.aaa(kyp2, false), string2);
        this.aal(this.batw);
    }

    public final String prb() {
        return this.batw.pqo();
    }

    public final void aaa(kyp kyp2) {
        this.batx.aab(kyo.aaa(kyp2, true));
        this.batx.ahl(-1, -1);
    }

    public final void aab(kyp kyp2) {
        this.batw.aab(kyo.aaa(kyp2, false));
    }

    public final void aac(kyp kyp2) {
        this.batw.aab(kyo.aaa(kyp2, false));
        this.batx.aab(kyo.aaa(kyp2, true));
    }

    public final boolean bdy(String string) {
        assert (string != null);
        if (!this.batw.bdx(string)) {
            return false;
        }
        this.batx.bdx(string);
        return true;
    }

    public final kwy prc() {
        return this.batw.pqp();
    }

    public final void aaa(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2) {
        this.batw.abw(sFColorRGBA);
        this.batx.abw(sFColorRGBA2);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        SFSize sFSize = this.ovl();
        this.batx.aak(sFSize);
        this.batw.aak(sFSize);
    }

    @Override
    public String toString() {
        return null;
    }

    private static kwy aaa(kyp kyp2, boolean bl) {
        SFColorRGBA sFColorRGBA = bl ? kyp2.baub : kyp2.baua;
        return new kwz(kyp2.batz, sFColorRGBA, kyp2.bauc, kyp2.baud, kyp2.baue);
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

