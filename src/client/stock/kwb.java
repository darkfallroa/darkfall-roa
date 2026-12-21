// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.IObserverTableHeaderButton;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kwb
extends kwe {
    final List bamf = new ArrayList();
    final nke bamg = new nke();
    private IObserverTableHeaderButton bamh = new kwc(this);

    public kwb(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, kwy kwy2) {
        super(sFGuiDarkfall, string, sFSize, kwy2, bamr | bamo | bamq | bamp);
    }

    public kwb(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, kwy kwy2, int n) {
        super(sFGuiDarkfall, string, sFSize, kwy2, n);
    }

    @Override
    public void aab(lbe[] lbeArray) {
        this.bams.addAll(Arrays.asList(lbeArray));
        int n = 0;
        for (lbe lbe2 : lbeArray) {
            SFComponent sFComponent;
            if (lbe2.psr()) {
                sFComponent = new kwd(this.anzq, "sortbutton_" + lbe2.getText(), this.bams.indexOf(lbe2), SFPoint.ZERO, new SFSize(100, this.asmi.H), this.ayab, lbe2.getText());
                ((kwd)sFComponent).ppx().aaa(true, this.bamh);
                this.bamf.add((kwd)sFComponent);
            } else {
                sFComponent = new SFComponentText(this.anzq, lbe2.getText() + "_text", SFPoint.ZERO, new SFSize(100, this.asmi.H), this.ayab, lbe2.getText());
            }
            this.aal(sFComponent);
            this.bamt.put(lbe2.mor(), sFComponent);
            if (n < lbeArray.length - 1 && this.bana) {
                kvo kvo2 = new kvo((kbr)this.anzq, "background sprite", new SFPoint(sFComponent.ovn() + sFComponent.ovt(), 0), new SFSize(1, this.asmi.H), this.anzq.annr.awhl);
                kvo2.abw(sjj.cwbu);
                this.aal(kvo2);
                this.bamt.put(lbe2.mor() + this.banc, kvo2);
            }
            ++n;
        }
        this.imx();
    }

    public void aba(int n, String string) {
        ((kwd)this.bamf.get(n)).ppu().bdx(string);
    }

    public nke pps() {
        return this.bamg;
    }

    @Override
    public void cne() {
        for (kwd kwd2 : this.bamf) {
            kwd2.ppx().aaa(false, this.bamh);
        }
        super.cne();
    }

    @Override
    public void ppw() {
        super.ppw();
        for (kwd kwd2 : this.bamf) {
            kwd2.lzw();
        }
    }

    @Override
    protected void imx() {
        super.imx();
        int n = 0;
        for (lbe lbe2 : this.bams) {
            kwd kwd2;
            SFComponentText sFComponentText;
            int n2;
            SFComponent sFComponent = (SFComponent)this.bamt.get(lbe2.mor());
            if (!(sFComponent instanceof kwd) || n >= (n2 = this.anzq.aaa(sFComponentText.pqp().bapz, (sFComponentText = (kwd2 = (kwd)sFComponent).ppu()).pqo(), true, sFComponentText.ovt(), true))) continue;
            n = n2;
        }
        n = n + this.balw[1] + this.balw[3];
        this.ddx(n);
        this.ppw();
    }
}

