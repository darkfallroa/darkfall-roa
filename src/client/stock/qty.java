// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class qty
extends koc {
    private final int ciok;
    final kvo ciol;
    final SFComponentText ciom;
    final SFComponentText cion;
    final SFComponentText cioo;
    final SFComponentText ciop;
    final iuk cioq;
    final /* synthetic */ qto cior;

    @Override
    public SFCursor mpq() {
        return this.axfv.axkp;
    }

    qty(qto qto2, SFGuiDarkfall sFGuiDarkfall, int n, SFPoint sFPoint, SFSize sFSize) {
        String string;
        this.cior = qto2;
        super(sFGuiDarkfall, null, sFPoint, sFSize, sFGuiDarkfall.awym);
        this.ciok = n;
        this.ciol = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, 6), new SFSize(4, sFSize.H - 12), sFGuiDarkfall.annr.awhl);
        this.aal(this.ciol);
        this.ciol.abw(qto.cilw);
        int n2 = Math.min(52, sFSize.H - 12);
        int n3 = (sFSize.H - n2) / 2;
        int n4 = 12 + n2 + 10;
        int n5 = Math.max(4, sFSize.H / 2 - 32);
        int n6 = n5 + 38 + 16 <= sFSize.H ? n5 + 38 : sFSize.H;
        int n7 = n5 + 60 + 8 <= sFSize.H ? n5 + 60 : sFSize.H;
        nkh nkh2 = new nkh(new SFSize(64, 64), qto.enj(n), true);
        this.aal(new kvo((kbr)sFGuiDarkfall, null, new SFPoint(12, n3), new SFSize(n2, n2), nkh2));
        String string2 = string = n >= 0 && n < qto.cmbo.length ? qto.cmbo[n] : null;
        if (string != null) {
            this.aal(new kvo((kbr)sFGuiDarkfall, null, new SFPoint(sFSize.W - 26 - 10, n5 - 3), new SFSize(26, 26), new nkh(new SFSize(64, 64), string, true)));
        }
        String[] stringArray = n >= 0 && n < qto.cung.length ? qto.cung[n] : null;
        for (int i = 0; stringArray != null && i < stringArray.length; ++i) {
            int n8 = sFSize.W - 26 - 10 - 6 - (stringArray.length - i) * 20;
            this.aal(new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n8, n5 - 1), new SFSize(18, 18), new nkh(new SFSize(64, 64), stringArray[i], true)));
        }
        this.ciom = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n4, n5), new SFSize(210, 16), sFGuiDarkfall.awvu, qto.eni(n));
        this.aal(this.ciom);
        this.cion = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n4, n5), new SFSize(210, 16), sFGuiDarkfall.awvw, "");
        this.aal(this.cion);
        this.cioo = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n4, n5 + 20), new SFSize(210, 16), sFGuiDarkfall.awvu, "");
        this.aal(this.cioo);
        this.ciop = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n4, n6), new SFSize(210, 16), sFGuiDarkfall.awvw, "");
        this.aal(this.ciop);
        this.cioq = new iuk(sFGuiDarkfall, null, new SFPoint(n4, n7), new SFSize(210, 8), qto.aab(sFGuiDarkfall, sFGuiDarkfall.annr.amyv), 0.0f, 1.0f, 0.0f, nly.bube);
        this.aal(this.cioq);
    }

    void abj(String string, boolean bl) {
        this.ciom.bdx(bl ? "" : string);
        this.cion.bdx(bl ? string : "");
    }

    @Override
    public void lyq() {
        super.lyq();
        this.cior.cint = this.ciok;
        this.cior.vlm();
        this.cior.vvg();
    }
}

