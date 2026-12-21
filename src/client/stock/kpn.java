// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.clan.glyph.SFGlyphRule;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class kpn
extends kay {
    private kvo aloe;
    private lfi azoe;
    private Map azof;
    private Map azog;
    private bpi afsv;
    final /* synthetic */ kph azoh;

    public kpn(kph kph2, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        this.azoh = kph2;
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.azof = new HashMap();
        this.azog = new HashMap();
        this.aloe = new kvo(this.axfv, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.awtk.awmb);
        this.aal(this.aloe);
        this.aloe.abw(sjj.cwcl);
        this.aloe.bew(true);
        int n = 0;
        int n2 = 0;
        int n3 = sFSize.H + 5;
        for (int i = 0; i < SFGlyphRule.values().length; ++i) {
            koc koc2;
            SFGlyphRule sFGlyphRule = SFGlyphRule.values()[i];
            if (sFGlyphRule.equals((Object)SFGlyphRule.TAX_AMOUNT)) {
                koc2 = new leg(sFGuiDarkfall, null, new SFPoint(n + kph2.axwf / 2 - 50, n2 + n3 / 2 - 14), new SFSize(100, 28), sFGuiDarkfall.axbz, 0.0, 10000.0, 0.0, 0, 100.0);
                this.azog.put(sFGlyphRule, koc2);
                koc2.bew(false);
                this.aal(koc2);
                n += kph2.axwf;
                if (!kph2.aznv) {
                    koc2.bga(true);
                    continue;
                }
                ((leg)koc2).pvh().oua().aaa(true, new kpo(this, kph2, sFGlyphRule));
                continue;
            }
            koc2 = new lez((kbr)sFGuiDarkfall, "ck", new SFPoint(n + kph2.axwf / 2 - 8, n2 + n3 / 2 - 8), new SFSize(16, 16), sFGuiDarkfall.awyt, SFGlyphRule.values()[i].name());
            this.azof.put(sFGlyphRule, koc2);
            this.aal(koc2);
            n += kph2.axwf;
            ((SFControlButton)koc2).bgn(false);
            koc2.bew(false);
            if (!kph2.aznv) {
                koc2.bga(true);
                continue;
            }
            if (sFGlyphRule.equals((Object)SFGlyphRule.TAX_OPTION)) {
                ((SFControlButton)koc2).pti().aaa(true, new kpp(this, kph2, sFGlyphRule));
                continue;
            }
            ((SFControlButton)koc2).pti().aaa(true, new kpq(this, kph2, sFGlyphRule));
        }
        this.ddw(n);
        this.aloe.ddw(n);
    }

    @Override
    public void mug() {
        super.mug();
        this.aloe.bew(false);
    }

    @Override
    public void muh() {
        super.muh();
        this.aloe.bew(true);
    }

    public void aaa(SFGlyphRule sFGlyphRule) {
        this.afsv.aww(sFGlyphRule.ordinal());
    }

    public void reset() {
        this.bew(true);
        for (lez lez2 : this.azof.values()) {
            lez2.bgn(false);
            lez2.bga(false);
        }
    }

    void aaa(SFGlyphRule sFGlyphRule, boolean bl) {
        ((lez)this.azof.get((Object)sFGlyphRule)).bgn(bl);
    }

    void aab(bpi bpi2) {
        this.afsv = bpi2;
    }

    void aab(SFGlyphRule sFGlyphRule) {
        for (Map.Entry entry : this.azof.entrySet()) {
            SFGlyphRule sFGlyphRule2 = (SFGlyphRule)((Object)entry.getKey());
            lez lez2 = (lez)entry.getValue();
            if (!sFGlyphRule2.equals((Object)sFGlyphRule)) continue;
            lez2.bgn(!lez2.ptk());
            this.afsv.aix(lez2.ptk());
            this.plg();
        }
        if (this.azoh.azev != null) {
            this.azoh.azev.bga(false);
        }
    }

    void aac(SFGlyphRule sFGlyphRule) {
        if (this.afsv == null) {
            return;
        }
        for (Map.Entry entry : this.azog.entrySet()) {
            SFGlyphRule sFGlyphRule2 = (SFGlyphRule)((Object)entry.getKey());
            if (!sFGlyphRule2.equals((Object)sFGlyphRule)) continue;
            leg leg2 = (leg)entry.getValue();
            double d = leg2.pvh().oub();
            this.afsv.awx((int)d);
            this.plg();
        }
    }

    void aad(SFGlyphRule sFGlyphRule) {
        if (this.afsv == null) {
            return;
        }
        this.afsv.aww(sFGlyphRule.ordinal());
        for (Map.Entry entry : this.azof.entrySet()) {
            SFGlyphRule sFGlyphRule2 = (SFGlyphRule)((Object)entry.getKey());
            lez lez2 = (lez)entry.getValue();
            lez2.bgn(sFGlyphRule2.ordinal() == this.afsv.erc());
        }
        this.plg();
    }

    void ahm(double d) {
        leg leg2 = (leg)this.azog.get((Object)SFGlyphRule.TAX_AMOUNT);
        if (leg2 == null) {
            return;
        }
        leg2.pvh().ahg(d);
        this.plg();
    }

    private void plg() {
        this.azoh.aznq.put(this.afsv.era(), this.afsv);
        if (this.azoh.azev != null) {
            this.azoh.azev.bga(false);
        }
    }
}

