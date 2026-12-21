// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.LinkedList;
import java.util.Locale;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iad
extends isn {
    private final ndn apil = new iae(this);
    private final ndn apim = new iaf(this);
    final ndk apin = new iag(this);
    private final ndk apio = new iah(this);
    private leg apgu;
    private lfr apip;
    private lfr apiq;
    private sfi csyq;
    final SFGuiDarkfall csyr;
    private final ndk apir = new iai(this);
    double apis = 0.0;

    public iad(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.csyr = sFGuiDarkfall;
        this.apip = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(this.arvg.ovn() - 200, 4), new SFSize(75, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "Withdraw");
        this.aal(this.apip);
        this.apip.bga(false);
        this.apiq = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(this.arvg.ovn() - 300, 4), new SFSize(95, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bsla.fjh());
        this.aal(this.apiq);
        this.apiq.bga(false);
        this.csyq = new sfi((kbr)sFGuiDarkfall, this.apiq, sFGuiDarkfall.awyx.bbug);
        this.apgu = new iaj(this, this.amkp, null, new SFPoint(0, 2), new SFSize(125, 31), sFGuiDarkfall.axbz, 0.0, 1.0E9, 0.0, 0, 1.0);
        this.aal(this.apgu);
        this.muf();
    }

    @Override
    public void cnd() {
        this.bbp(true);
        super.cnd();
        this.xyc();
    }

    @Override
    public void cne() {
        this.bbp(false);
        if (this.csyq != null) {
            this.csyq.setActive(false);
        }
        this.apip = null;
        this.apgu = null;
        super.cne();
    }

    public void xyc() {
        if (this.csyq == null || this.apiq == null) {
            return;
        }
        this.csyq.setActive(this.csyr.xty());
    }

    @Override
    public void aaa(SFSize sFSize, SFPoint sFPoint) {
        super.aaa(sFSize, sFPoint);
        this.muf();
        this.apip.ddu(this.arvg.ovn() - 200);
        this.apgu.ddu(this.apip.ovn() - this.apgu.ovt() - 20);
        this.apiq.ddu(this.apgu.ovn() - this.apiq.ovt() - 10);
        this.vyn();
    }

    @Override
    protected int epu(int n) {
        int n2 = super.epu(n);
        if (this.apiq != null) {
            n2 = Math.min(n2, this.apiq.ovn());
        } else if (this.apgu != null) {
            n2 = Math.min(n2, this.apgu.ovn());
        }
        return n2;
    }

    @Override
    public SFCursor mpq() {
        if (this.arvg.ovz() || this.arvh.ovz()) {
            return this.amkp.axkp;
        }
        return super.mpq();
    }

    private void bbp(boolean bl) {
        this.apgu.aaa(bl, this.apil, 13, SFKeyModifier.SetOfNone);
        this.apgu.aaa(bl, this.apim, 27, SFKeyModifier.SetOfNone);
        this.apip.pti().aaa(bl, this.apin);
        this.apiq.pti().aaa(bl, this.apir);
        this.amkp.ansa.ork().aaa(bl, this.apio);
    }

    void muc() {
        this.muf();
        if (this.apgu.pvh().oub() < 1.0) {
            this.apip.bga(true);
            this.apgu.pvh().ahg(0.0);
            return;
        }
        if (this.amkp.ansa.mfm()) {
            this.apip.bga(true);
            return;
        }
        this.apip.bga(this.apgu.pvh().oub() > this.mue());
    }

    void mud() {
        if (this.amkp.axkj.ryj() < this.apis) {
            return;
        }
        this.apis = this.amkp.axkj.ryj() + 0.3;
        if (this.apgu.pvh().oub() < 1.0 || this.amkp.ansa.mfm()) {
            this.muf();
            return;
        }
        this.amkp.mfz().aofz.bcb(Double.toString(this.apgu.pvh().oub()));
        this.muc();
    }

    private double mue() {
        BigDecimal bigDecimal;
        try {
            bigDecimal = new BigDecimal(this.amkp.mfz().aofz.obh());
        }
        catch (NumberFormatException numberFormatException) {
            bigDecimal = new BigDecimal("0");
        }
        return bigDecimal.doubleValue();
    }

    public void muf() {
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        double d = this.apgu.pvh().oub();
        boolean bl = this.amkp.ansa.mfm();
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        String string = numberFormat.format(d) + " Gold";
        linkedList.add(new kdu(this.amkp.axba, "Global Bank Account:"));
        linkedList.add(new kdu(this.amkp.axbg, (String)(d > 0.0 && !bl ? "Withdraw " + string : "")));
        linkedList.add(new kdu(this.amkp.axbg, "\n\r"));
        this.apip.bga(true);
        if (d == 0.0) {
            linkedList.add(new kdu(this.amkp.axbq, "Input the amount of gold you wish to withdraw then click the Withdraw button to transfer it from your Global Wallet to your Backpack."));
        } else if (d < 0.0 || d > this.mue()) {
            linkedList.add(new kdu(this.amkp.axbq, string + " is not available."));
        } else if (bl) {
            linkedList.add(new kdu(this.amkp.axbq, "Crafting window must be closed to withdraw any Gold."));
        } else {
            this.apip.bga(false);
            linkedList.add(new kdu(this.amkp.axbq, "Press the Withdraw Button to transfer " + string + " from your Global Wallet to your Backpack."));
        }
        this.apip.aab(this.arvg.pph(), linkedList);
    }

    @Override
    public void mug() {
        this.muf();
        super.mug();
    }

    @Override
    public void muh() {
        this.muf();
        super.muh();
    }
}

