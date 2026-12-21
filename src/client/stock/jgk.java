// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jgk
extends kay {
    private final nkc attb = new nkc();
    private List attc = ner.rzj();
    private kvo attd;
    private kvo atte;

    public nkc nvn() {
        return this.attb;
    }

    public jgk(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.attd = new kvo(this.axfv, null, new SFPoint(0, 4), new SFSize(Math.max(1, sFSize.W), 32), new nkh(4, 32, "gui/tabpanel/tab_border_top.dds", true, true));
        this.attd.abi((float)Math.max(1, sFSize.W) / 4.0f, 1.0f);
        this.aal(this.attd);
        this.atte = new kvo(this.axfv, null, new SFPoint(40, 0), new SFSize(4, 40), new nkh(4, 32, "gui/tabpanel/tab_border_top.dds", true, true));
        this.aal(this.atte);
        this.atte.bew(true);
        this.attd.bew(true);
    }

    @Override
    public void cnd() {
        super.cnd();
        for (jgm jgm2 : this.attc) {
            jgm2.czy(0);
        }
        this.nvo();
    }

    public jgm bbr(String string) {
        Object object = this.axfv.aaa(SFMarketConstants.exh.bapz, string);
        int n = ((SFSize)object).W;
        object = new jgm((SFGuiDarkfall)this.axfv, null, SFPoint.ZERO, new SFSize(n += 45, 40), string, 1, new jgl(this));
        this.aal((SFComponent)object);
        this.attc.add(object);
        ((jgm)object).dbl(this.attc.size() - 1);
        return object;
    }

    void dbk(int n) {
        for (jgm jgm2 : this.attc) {
            jgm2.czy(n);
            this.attb.dyi(n + 1);
        }
        this.nvo();
    }

    private void nvo() {
        if (this.attc != null) {
            int n = 12;
            for (jgm jgm2 : this.attc) {
                jgm2.ddu(n);
                n += jgm2.ovt() + 2;
            }
            this.aab((SFComponent)this.atte, 0);
            this.aab((SFComponent)this.attd, 0);
        }
    }

    private void aaa(jgm jgm2, int n) {
        this.aab((SFComponent)jgm2, n);
    }

    public boolean aaa(jgg jgg2, String string) {
        if (jgg2 == null) {
            return false;
        }
        for (jgm jgm2 : this.attc) {
            if (!jgm2.nvq().contains(jgg2)) continue;
            jgm2.amo(string);
        }
        this.nvo();
        return false;
    }
}

