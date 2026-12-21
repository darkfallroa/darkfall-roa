// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iuk
extends kun {
    protected final kvo asdd;
    protected final kvo asde;
    private final ndk asdf = new iul(this);
    private nlg ahxs;

    public iuk(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ium ium2, float f, float f2, float f3, nlg nlg2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, f, f2, f3);
        this.ahxs = nlg2;
        this.asdd = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, ium2.asdh);
        this.asdd.abw(ium2.asdi);
        this.aal(this.asdd);
        this.asde = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, ium2.asdj);
        this.asde.abw(ium2.asdk);
        this.aal(this.asde);
        this.dhg(sFSize.W);
    }

    public kvo nmx() {
        return this.asde;
    }

    public kvo nmy() {
        return this.asdd;
    }

    public void aaf(nlg nlg2) {
        this.ahxs = nlg2;
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
        this.lzv();
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    @Override
    public void lzu() {
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        float f = (float)this.pnu();
        float f2 = (float)this.pnt();
        int n = f2 > 0.0f ? Math.round(f * 100.0f / f2) : 0;
        nlg nlg2 = nfb.cxqe.aad(new nme(f), new nme(f2), new nls(n), this.ahxs);
        linkedList.add(new kdu(this.lyt().axba, nlg2.fjh()));
        this.axfv.aaa(null, linkedList);
    }

    @Override
    protected void lzv() {
        this.asde.ddw(this.pod());
    }

    public void agu(int n, int n2) {
        this.ahm(n, n2);
        this.asdd.aaj(0, 0, n, n2);
        this.asde.aaj(0, 0, n, n2);
        this.lzv();
    }

    public SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    public SFGuiManagerDarkfall lyu() {
        return this.lyt().mfz();
    }

    private void bal(boolean bl) {
        this.asdd.ouz().aaa(bl, this.asdf);
    }

    static /* synthetic */ boolean aaa(iuk iuk2, int n) {
        return iuk2.dhg(n);
    }
}

