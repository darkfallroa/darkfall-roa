// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class iue
extends iuk {
    private final iuf asce;
    private nlg ahxs;
    private boolean ascf;

    public iue(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, iuf iuf2, nlg nlg2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, new ium(iuf2.asdh, iuf2.asdi, iuf2.asdj, iuf2.asdk), -1000.0f, 1000.0f, 0.0f, nlg2);
        this.asce = iuf2;
        this.ahxs = nlg2;
    }

    @Override
    public void aaf(nlg nlg2) {
        this.ahxs = nlg2;
    }

    public void bcx(boolean bl) {
        if (bl == this.ascf) {
            return;
        }
        this.ascf = bl;
        this.lzv();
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
        kdv kdv2 = this.lyt().axbi;
        kdv kdv3 = this.lyt().cfuh;
        kdv kdv4 = this.lyt().cfun;
        kdv kdv5 = this.lyt().axbt;
        float f = (float)this.pnu();
        float f2 = f >= 0.0f ? (float)this.pnt() : (float)this.pns();
        linkedList.add(new kdu(kdv2, nfb.cxqf.aad(new nme(f), new nme(f2)).fjh()));
        linkedList.add(new kdu(kdv5, " "));
        linkedList.add(new kdu(kdv3, nfb.clsk.fjh()));
        linkedList.add(new kdu(kdv4, nfb.cxqg.fjh()));
        linkedList.add(new kdu(kdv4, nfb.clti.fjh()));
        linkedList.add(new kdu(kdv5, " "));
        linkedList.add(new kdu(kdv3, nfb.cxqh.fjh()));
        linkedList.add(new kdu(kdv4, nfb.cxqi.fjh()));
        linkedList.add(new kdu(kdv4, nfb.cxqj.fjh()));
        linkedList.add(new kdu(kdv5, " "));
        linkedList.add(new kdu(kdv3, nfb.cxqk.fjh()));
        linkedList.add(new kdu(kdv4, nfb.cxql.fjh()));
        linkedList.add(new kdu(kdv4, nfb.cxqm.fjh()));
        linkedList.add(new kdu(kdv5, " "));
        linkedList.add(new kdu(kdv3, nfb.clsm.fjh()));
        linkedList.add(new kdu(kdv4, nfb.cltz.fjh()));
        this.axfv.aaa(null, linkedList);
    }

    @Override
    protected void lzv() {
        int n = 0;
        int n2 = 0;
        SFColorRGBA sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        nkh nkh2 = nkh.btxu;
        double d = this.pnu();
        int n3 = this.ahd(d);
        if (d < 0.0) {
            nkh2 = this.asce.asci;
            sFColorRGBA = this.asce.asck;
            n = n3;
            n2 = this.asdd.ovl().W / 2 - n;
        } else if (d > 0.0) {
            nkh2 = this.asce.asch;
            sFColorRGBA = this.asce.ascj;
            n = this.asdd.ovl().W / 2;
            n2 = n3 - n;
        }
        if (this.ascf) {
            sFColorRGBA = this.asce.ascl;
        }
        this.asde.aai(new SFRectangle(n, 0, n2, this.asdd.ovu()));
        this.asde.aag(nkh2);
        this.asde.abw(sFColorRGBA);
    }

    @Override
    public SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    @Override
    public SFGuiManagerDarkfall lyu() {
        return this.lyt().mfz();
    }

    protected final int ahd(double d) {
        int n;
        assert (d >= this.pns());
        assert (d <= this.pnt());
        int n2 = this.poa() / 2;
        if (d < 0.0) {
            double d2 = 0.0 - this.pns();
            double d3 = (double)n2 / d2;
            if (Double.isNaN(d3) || Double.isInfinite(d3)) {
                d3 = 0.0;
            }
            assert (d3 >= 0.0);
            n = n2 - (int)Math.round(-d * d3);
        } else if (d > 0.0) {
            double d4 = this.pnt() - 0.0;
            double d5 = (double)n2 / d4;
            if (Double.isNaN(d5) || Double.isInfinite(d5)) {
                d5 = 0.0;
            }
            assert (d5 >= 0.0);
            n = n2 + (int)Math.round(d * d5);
        } else {
            n = 0;
        }
        assert (n >= 0);
        assert (n <= this.poa());
        return n;
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

