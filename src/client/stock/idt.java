// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class idt
extends kay {
    final kvo aptj;
    private final kvo aptk;
    private final kvo aptl;
    final nkm aptm;
    private final ndk aptn = new idu(this);
    private boolean apto;
    private nlg ahxs;
    private nlg arz;

    public idt(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, boolean bl, nlg nlg2, nlg nlg3) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.apto = bl;
        this.ahxs = nlg2;
        this.arz = nlg3;
        this.aptm = new nkm(sFGuiDarkfall.axkj);
        this.aptk = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.annr.anji);
        this.aal(this.aptk);
        this.aptl = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.annr.anjj);
        this.aal(this.aptl);
        this.aptl.abw(sFGuiDarkfall.annr.amvy);
        this.aptj = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.annr.anjk);
        this.aal(this.aptj);
        this.imx();
    }

    public void aaf(nlg nlg2) {
        this.ahxs = nlg2;
    }

    public void aai(nlg nlg2) {
        this.arz = nlg2;
    }

    public void bar(boolean bl) {
        if (bl == this.apto) {
            return;
        }
        this.apto = bl;
        this.imx();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    @Override
    public void lzu() {
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        if (this.ahxs != null) {
            linkedList.add(new kdu(this.lyt().axbn, this.ahxs.fjh()));
        }
        linkedList.add(new kdu(this.lyt().axbq, this.arz.fjh()));
        this.axfv.aaa(null, linkedList);
    }

    private void imx() {
        if (this.apto != this.aptm.ski()) {
            this.aptj.bew(!this.apto);
            this.aptm.bpn(this.apto);
        }
    }

    public SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    public SFGuiManagerDarkfall lyu() {
        return this.lyt().mfz();
    }

    private void bal(boolean bl) {
        this.aptm.skh().aaa(bl, this.aptn);
    }
}

