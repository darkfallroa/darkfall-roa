// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iun
extends kun {
    private final iuo asdm;
    private final kvo asdn;
    private final kvo asdo;
    private nlg ahxs;

    public iun(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, iuo iuo2, float f, float f2, float f3, nlg nlg2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, f, f2, f3);
        this.asdm = iuo2;
        this.ahxs = nlg2;
        this.asdn = new kvo((kbr)sFGuiDarkfall, null, this.asdm.asdv, null, this.asdm.asds);
        this.asdn.abw(this.asdm.asdt);
        this.aal(this.asdn);
        this.asdo = new kvo((kbr)sFGuiDarkfall, null, this.asdm.asdu, null, this.asdm.asdq);
        this.asdo.abw(this.asdm.asdr);
        this.aal(this.asdo);
        this.dhg(this.asdm.asdq.btxx.W);
        this.lzv();
    }

    public void aaf(nlg nlg2) {
        this.ahxs = nlg2;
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
        nlg nlg2 = nfb.brca.aad(new nme((float)this.pnu()), new nme((float)this.pnt()), this.ahxs);
        linkedList.add(new kdu(this.lyt().axba, nlg2.fjh()));
        this.axfv.aaa(null, linkedList);
    }

    @Override
    protected void lzv() {
        this.asdo.ahm(this.pod(), this.asdo.ovu());
    }

    public SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    public SFGuiManagerDarkfall lyu() {
        return this.lyt().mfz();
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

