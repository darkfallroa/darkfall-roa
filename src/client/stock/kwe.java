// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kwe
extends kay {
    private final List bamm = new ArrayList();
    final nkf bamn = new nkf();
    public static int bamo = 2;
    public static int bamp = 4;
    public static int bamq = 8;
    public static int bamr = 16;
    protected SFGuiDarkfall anzq;
    protected kvo axhh;
    protected List bams = new ArrayList();
    protected Map bamt = new HashMap();
    protected int[] balw = new int[4];
    protected SFSize asmi;
    protected kwy ayab;
    private kvo bamu;
    protected boolean bamv;
    private kvo apay;
    protected boolean bamw;
    private kvo bamx;
    protected boolean bamy;
    private kvo bamz;
    protected boolean bana;
    protected int bamb = -1;
    private nds banb = new kwf(this);
    protected int banc = 1000;

    public nkf ppy() {
        return this.bamn;
    }

    public kwe(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, kwy kwy2) {
        this(sFGuiDarkfall, string, sFSize, kwy2, bamo | bamp | bamq | bamr);
    }

    public kwe(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize, kwy kwy2, int n) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.anzq = sFGuiDarkfall;
        this.asmi = sFSize;
        this.ayab = kwy2;
        this.axhh = new kvo((kbr)sFGuiDarkfall, "background sprite", SFPoint.ZERO, sFSize, sFGuiDarkfall.annr.awhl);
        this.aal(this.axhh);
        this.axhh.abw(new SFColorRGBA(new Color(0, 75, 2)));
        this.axhh.bew(true);
        this.bamv = (n & bamo) > 0;
        this.bamy = (n & bamq) > 0;
        this.bamw = (n & bamp) > 0;
        boolean bl = this.bana = (n & bamr) > 0;
        if (this.bamv) {
            this.bamu = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(sFSize.W, 0), new SFSize(1, sFSize.H), sFGuiDarkfall.annr.awhl);
            this.bamu.abw(sjj.cwbu);
            this.aal(this.bamu);
        }
        if (this.bamw) {
            this.apay = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(0, sFSize.H - 1), new SFSize(sFSize.W, 1), sFGuiDarkfall.annr.awhl);
            this.apay.abw(sjj.cwbu);
            this.aal(this.apay);
        }
        if (this.bamy) {
            this.bamx = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(0, 0), new SFSize(1, sFSize.H), sFGuiDarkfall.annr.awhl);
            this.bamx.abw(sjj.cwbu);
            this.aal(this.bamx);
        }
    }

    @Override
    public void cnd() {
        super.cnd();
    }

    public void dhn(int n) {
        this.bamb = n;
    }

    public void acr(int[] nArray) {
        this.balw = nArray;
    }

    public void ppw() {
        int n = this.ovu();
        this.axhh.ddx(n);
        for (SFComponent sFComponent : this.bamt.values()) {
            sFComponent.ddx(n);
        }
        if (this.bamv) {
            this.bamu.ddx(n);
        }
        if (this.bamy) {
            this.bamx.ddx(n);
        }
        if (this.bamw) {
            this.apay.ddv(n - 1);
        }
        for (SFComponent sFComponent : this.bamm) {
            ((kwa)sFComponent).lzw();
        }
    }

    public void dhm(int n) {
        this.ddw(n);
        this.axhh.ddw(n);
        if (this.bamw) {
            this.apay.ddw(n);
        }
        if (this.bamv) {
            this.bamu.ddu(n - 1);
        }
        this.imx();
    }

    public void aab(lbe[] lbeArray) {
        int n;
        for (n = 0; n < lbeArray.length; ++n) {
            lbeArray[n].cxw(n);
        }
        this.bams.addAll(Arrays.asList(lbeArray));
        n = 0;
        for (lbe lbe2 : lbeArray) {
            SFComponent sFComponent;
            if (lbe2.psr()) {
                sFComponent = new kwa(this.anzq, lbe2.getText() + "_text", n, SFPoint.ZERO, new SFSize(100, this.asmi.H), this.ayab, lbe2.getText());
                ((kwa)sFComponent).ppt().aaa(true, this.banb);
                this.bamm.add((kwa)sFComponent);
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

    @Override
    public void cne() {
        for (kwa kwa2 : this.bamm) {
            kwa2.ppt().aaa(false, this.banb);
        }
        super.cne();
    }

    protected void imx() {
        int n = 0;
        int n2 = this.ovt();
        int n3 = 0;
        int n4 = 0;
        for (Object object : this.bams) {
            Object object2 = (SFComponent)this.bamt.get(((lbe)object).mor());
            if (object2 == null) continue;
            if (((lbe)object).psq() > 0) {
                ((SFComponent)object2).ddw(((lbe)object).psq());
                n4 += ((lbe)object).psq();
                continue;
            }
            ++n3;
        }
        int n5 = (n2 - n4) / n3;
        for (Object object2 : this.bams) {
            Object object;
            if (((lbe)object2).psq() > -1 || (object = (SFComponent)this.bamt.get(((lbe)object2).mor())) == null || !this.bamt.containsKey(((lbe)object2).mor())) continue;
            ((SFComponent)object).ddw(n5);
        }
        int n6 = 0;
        for (Object object : this.bams) {
            int n7;
            SFComponent sFComponent = (SFComponent)this.bamt.get(((lbe)object).mor());
            if (sFComponent == null) continue;
            sFComponent.ddu(n);
            n += sFComponent.ovt();
            SFComponent sFComponent2 = (SFComponent)this.bamt.get(((lbe)object).mor() + this.banc);
            if (sFComponent2 != null) {
                sFComponent2.ddu(sFComponent.ovn() + sFComponent.ovt());
            }
            SFComponentText sFComponentText = null;
            if (sFComponent instanceof SFComponentText) {
                sFComponentText = (SFComponentText)sFComponent;
            } else if (sFComponent instanceof kwa) {
                sFComponentText = ((kwa)sFComponent).ppu();
            }
            if (sFComponentText == null || n6 >= (n7 = this.anzq.aaa(sFComponentText.pqp().bapz, sFComponentText.pqo(), true, sFComponentText.ovt(), true))) continue;
            n6 = n7;
        }
        n6 = n6 + this.balw[1] + this.balw[3];
        this.ddx(n6);
        this.ppw();
    }
}

