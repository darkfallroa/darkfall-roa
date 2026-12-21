// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.clan.glyph.SFGlyphRule;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kph
extends kgd {
    private final ndk aznn = new kpi(this);
    final kwy azno = new kwz(new kbp("Arial", 9, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private ndk aznp = new kpj(this);
    private ndk axwi = new kpk(this);
    private final ndk cwxe = new kpl(this);
    private final ndk cwxf = new kpm(this);
    Map aznq = new HashMap();
    private kkc azas;
    private lev aznr;
    laz azns;
    lfp azev;
    kge axws;
    private kvo aznt;
    private leg aywf;
    private SFComponentText cghm;
    SFGuiDarkfall anzq;
    private EnumSet fyj;
    int axwf = 105;
    int axxb;
    private boolean aznu;
    boolean aznv;
    private int aznw;
    private List aznx = new ArrayList();
    kpr azny;

    public kph(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.anzq = sFGuiDarkfall;
        this.fyj = sFGuiDarkfall.mfz().aofz.obg();
        this.axxb = 5;
        this.azas = new kkc(sFGuiDarkfall, "", SFPoint.ZERO, new SFSize(sFSize.W, 41));
        this.aal(this.azas);
        this.aznu = this.fyj.contains((Object)SFClanRole.AUDITOR) || this.fyj.contains((Object)SFClanRole.DIRECTOR);
        this.aznv = this.fyj.contains((Object)SFClanRole.DIPLOMAT);
        if (!this.aznu) {
            return;
        }
        if (this.aznv) {
            this.azev = new lfp((kbr)sFGuiDarkfall, "roles button", new SFPoint(sFSize.W - 110, this.axxb), new SFSize(100, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brys.fjh());
            this.azas.aal(this.azev);
            this.azev.bga(true);
        }
        this.cghm = new SFComponentText(this.axfv, "", new SFPoint(sFSize.W - 355, this.axxb - 2), new SFSize(100, 30), sFGuiDarkfall.awwc, nfb.bsfo.fjh());
        this.azas.aal(this.cghm);
        this.aywf = new leg(sFGuiDarkfall, null, new SFPoint(sFSize.W - 250, this.axxb), new SFSize(100, 30), sFGuiDarkfall.axbz, 0.0, 10000.0, 0.0, 0, 100.0);
        this.azas.aal(this.aywf);
        this.aywf.bga(!this.aznv);
        this.axxb += this.azas.ovu();
        sFGuiDarkfall.mfz().aofz.odc();
        this.aznr = new lev((kbr)sFGuiDarkfall, "role viewport", new SFPoint(130, this.axxb + 51), new SFSize(sFSize.W - 130, sFSize.H - 100), sFGuiDarkfall.axad);
        this.aal(this.aznr);
        this.azns = new laz(sFGuiDarkfall, "workspace", new SFPoint(1, 1), new SFSize(0, 0), sFGuiDarkfall.axac);
        this.aznr.pvk().ouf().aaa(this.azns);
        int n = SFGlyphRule.getValuesArray().length;
        String[] stringArray = new String[n];
        String[] stringArray2 = new String[n];
        int n2 = 0;
        for (SFGlyphRule sFGlyphRule : SFGlyphRule.getValuesArray()) {
            stringArray[n2] = sFGlyphRule.getDisplayName();
            stringArray2[n2] = sFGlyphRule.getDescription();
            ++n2;
        }
        this.axws = new kge(sFGuiDarkfall, "header", new SFPoint(140, this.axxb), new SFSize(sFSize.W, 50), stringArray, stringArray2, this.axwf);
        this.aal(this.axws);
        this.axxb -= 20;
        this.azns.ddx(this.axxb);
        this.azns.ddw(this.axws.ovt());
        this.aznt = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(0, this.axxb + 15), new SFSize(133, 59), sFGuiDarkfall.annr.awhl);
        this.aal(this.aznt);
        this.aznt.abw(sFGuiDarkfall.awtk.awma);
    }

    @Override
    public void lzw() {
        super.lzw();
        if (this.aznr != null) {
            this.aznr.aak(new SFSize(this.ovt() - 130, this.ovu() - 100));
        }
        this.azas.ddw(this.ovj().ovt());
        if (this.azev != null) {
            this.azev.ddu(this.ovt() - 110);
        }
        if (this.cghm != null) {
            this.cghm.ddu(this.ovt() - 355);
        }
        if (this.aywf != null) {
            this.aywf.ddu(this.ovt() - 250);
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        super.cne();
        this.bal(false);
    }

    @Override
    public boolean cww(int n) {
        super.cww(n);
        if (this.aznr != null && this.aznr.own()) {
            int n2 = Math.abs(n) * this.anzq.pac() * 14;
            int n3 = n2 * n;
            if (this.anzq.ozc()) {
                this.azns.ddu(this.azns.ovn() + n3);
            } else {
                this.azns.ddv(this.azns.ovo() + n3);
            }
        }
        return true;
    }

    void ple() {
        int n = (int)this.aywf.pvh().oub();
        if (!this.ahl(n)) {
            this.anzq.mfz().aaa(new nlg[]{nfb.bsfp}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        if (n != this.aznw) {
            this.aznw = n;
            this.anzq.mfz().aofz.dca(this.aznw);
        }
        for (Map.Entry entry : this.aznq.entrySet()) {
            SFGUID sFGUID = (SFGUID)entry.getKey();
            bpi bpi2 = (bpi)entry.getValue();
            if (!this.ahl(bpi2.ere())) {
                nlg nlg2 = nfb.bsfq.aad(new nly(bpi2.erb()));
                this.anzq.mfz().aaa(new nlg[]{nlg2}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                continue;
            }
            this.anzq.mfz().aofz.aaa(entry);
        }
    }

    void aad(List list, int n) {
        this.aznw = n;
        this.aywf.pvh().ahg(this.aznw);
        int n2 = this.axxb - 25;
        for (kpn kpn2 : this.aznx) {
            kpn2.reset();
        }
        int n3 = 0;
        for (int i = 0; i < list.size(); ++i) {
            bpi bpi2 = (bpi)list.get(i);
            kpn kpn3 = null;
            if (this.aznx.size() > i) {
                kpn3 = (kpn)this.aznx.get(i);
            }
            if (kpn3 == null) {
                kpn3 = new kpn(this, this.anzq, "", new SFPoint(n3, n2), new SFSize(this.ovl().W, 30));
                this.azns.aal(kpn3);
                this.aznx.add(kpn3);
            }
            kpn3.aab(bpi2);
            SFGlyphRule sFGlyphRule = SFGlyphRule.getValuesArray()[bpi2.erc()];
            kpn3.aaa(sFGlyphRule);
            for (SFGlyphRule sFGlyphRule2 : SFGlyphRule.getValuesArray()) {
                if (sFGlyphRule2.equals((Object)SFGlyphRule.TAX_OPTION)) {
                    kpn3.aaa(sFGlyphRule2, bpi2.erd());
                    continue;
                }
                if (sFGlyphRule2.equals((Object)SFGlyphRule.TAX_AMOUNT)) {
                    kpn3.ahm(bpi2.ere());
                    continue;
                }
                kpn3.aaa(sFGlyphRule2, sFGlyphRule2.equals((Object)sFGlyphRule));
            }
            kpn3.bew(false);
            n2 += kpn3.ovu() + 10;
        }
        if (this.azny == null) {
            this.azny = new kpr(this, this.anzq, "", new SFPoint(0, this.azns.ovo() + 100), new SFSize(130, 30), list);
        } else {
            this.azny.aem(list);
        }
        this.aal(this.azny);
        this.azns.ddx(n2 + 50);
        this.azas.ovx();
        this.aznt.ovx();
    }

    private void bal(boolean bl) {
        if (!this.aznu) {
            return;
        }
        this.aywf.pvh().oua().aaa(bl, this.cwxe);
        if (this.azev != null) {
            this.azev.pti().aaa(bl, this.cwxf);
        }
        this.anzq.mfz().aofz.oao().aaa(bl, this.aznn);
        if (this.azns != null) {
            this.azns.ouy().aaa(bl, this.aznp);
        }
        if (this.azas != null) {
            this.azas.pen().aaa(bl, this.axwi);
        }
    }

    void plf() {
        if (this.azev == null) {
            return;
        }
        double d = this.aywf.pvh().oub();
        if (this.ahl(d)) {
            this.azev.bga(false);
        } else {
            this.azev.bga(true);
        }
    }

    private boolean ahl(double d) {
        return d % 100.0 == 0.0;
    }

    void nuh() {
        String string = this.azas.getText();
        this.anzq.mfz().aofz.aaa(20, 0, string, SFClanRole.MEMBER);
    }
}

