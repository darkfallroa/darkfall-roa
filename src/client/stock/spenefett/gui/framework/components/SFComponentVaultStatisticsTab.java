// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultSourceFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultTypeFilters;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.SFComponentVaultStatisticsTab$PageDirection;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.IObserverTableHeaderButton;
import spenefett.util.IObserverTableHeaderButton$SortOrder;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentVaultStatisticsTab
extends kgd {
    private final SFManagerForCharacter bazj;
    private final ndk bazk = new kzz(this);
    final kwy bazl = new kwz(new kbp("Arial", 9, 400, false), sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    private lev azeo;
    public laz azep;
    private SFComponentText azeq = null;
    private lbd azce;
    private SFGuiDarkfall anzq;
    private int axxb;
    private boolean azcf = false;
    private nkj axwm;
    private jdz axwt;
    kra bazm;
    public kvy awga;
    private EnumSet fyj;
    lfi bazn;
    lfi bazo;
    lfi bazp;
    kwe bazq;
    private lfp axwv;
    private lfp axww;
    private SFComponentText axwx;
    private fdh bazr;
    private int azia = 0;
    private final int bazs = 20;
    public int azcg = 3;
    private String[] azch = new String[]{"Resource", "Player", "Quantity", "Date", "Vault"};
    private String[] bazt = new String[]{nfb.bsdn.fjh(), nfb.bryw.fjh(), nfb.bsdo.fjh(), nfb.bsdp.fjh(), nfb.bsdq.fjh()};
    int azci = 13;
    int axwy = 1;
    int azcj = 0;
    int agtc = 1000;
    public IObserverTableHeaderButton$SortOrder azck = IObserverTableHeaderButton$SortOrder.Ascending;
    private static final kuw bazu = new kuw(nfb.bqla);
    private static final kuw bazv = new kuw(nfb.bqlb);
    String[] bazw = new String[]{nfb.bsdx.fjh(), nfb.bsdy.fjh(), nfb.bsdz.fjh(), nfb.bsea.fjh(), nfb.bseb.fjh(), nfb.bsec.fjh()};
    String[] bazx = new String[]{nfb.bsed.fjh(), nfb.bsee.fjh(), nfb.bsef.fjh(), nfb.bseg.fjh(), nfb.bseh.fjh(), nfb.bsei.fjh()};
    public int azcn = 0;
    public int azco = 0;
    public int azcp = 0;
    List tcg = new ArrayList();
    private ndk axwg = new lab(this);
    private ndk axwh = new lac(this);
    private final ndk bazy = new lad(this);
    private ndq bazz = new lae(this);
    private lfk azcs = new laf(this);
    private lfk azct = new lag(this);
    private lfk azcu = new lah(this);
    private ndk azcv = new lai(this);
    private IObserverTableHeaderButton azcw = new laa(this);

    public SFComponentVaultStatisticsTab(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.bazj = sFGuiDarkfall.mfz().aofz;
        this.axxb = 5;
        this.anzq = sFGuiDarkfall;
        this.fyj = this.bazj.obg();
        this.azce = new lbd(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFSize.W, 41));
        this.aal(this.azce);
        this.axwv = new lfp((kbr)sFGuiDarkfall, "prev page", new SFPoint(sFSize.W - 110, 5), new SFSize(40, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "<");
        this.azce.aal(this.axwv);
        this.axwx = new SFComponentText(sFGuiDarkfall, "page text", new SFPoint(sFSize.W - 68, 0), new SFSize(20, 41), sFGuiDarkfall.awwd, "0");
        this.azce.aal(this.axwx);
        this.axww = new lfp((kbr)sFGuiDarkfall, "next page", new SFPoint(sFSize.W - 48, 5), new SFSize(40, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, ">");
        this.azce.aal(this.axww);
        SFSize sFSize2 = sFGuiDarkfall.anrq.mfl().ovl();
        sFSize2 = sFSize2.aav(sFGuiDarkfall.anoz.aorp.axdw.axud.piq());
        this.axxb = 41;
        this.azeo = new lev((kbr)sFGuiDarkfall, "vault viewport", new SFPoint(107, this.axxb), new SFSize(sFSize2.W - 116, sFSize2.H - 75), sFGuiDarkfall.axad);
        this.aal(this.azeo);
        this.azep = new laz(sFGuiDarkfall, "member workspace", new SFPoint(1, 1), new SFSize(0, 0), sFGuiDarkfall.axac);
        this.azeo.pvk().ouf().aaa(this.azep);
        this.bazn = new lfi(sFGuiDarkfall, "buttons", new SFPoint(5, this.azce.ovu() + 5), new SFSize(100, 24), 2);
        for (String string2 : this.bazx) {
            this.bazn.cdr(string2);
        }
        this.bazn.dga(0);
        this.aal(this.bazn);
        int n = this.bazn.ovo() + this.bazn.ovu() + 20;
        this.bazo = new lfi(sFGuiDarkfall, "buttons", new SFPoint(5, n), new SFSize(100, 24), 2);
        this.bazo.cdr(nfb.bsdr.fjh());
        this.bazo.cdr(nfb.bsds.fjh());
        this.bazo.cdr(nfb.bsdt.fjh());
        this.bazo.cdr(nfb.bsdu.fjh());
        this.bazo.dga(0);
        this.aal(this.bazo);
        n = this.bazo.ovo() + this.bazo.ovu() + 20;
        this.bazp = new lfi(sFGuiDarkfall, "buttons", new SFPoint(5, n), new SFSize(100, 24), 2);
        this.bazp.cdr(nfb.bsdw.fjh());
        this.bazp.cdr(nfb.bsdv.fjh());
        this.bazp.dga(0);
        this.aal(this.bazp);
        int n2 = 90;
        int n3 = 145;
        int n4 = 90;
        int n5 = this.azeo.ovt() - 10;
        this.awga = new kvy(sFGuiDarkfall, this, "table", SFPoint.ZERO, new SFSize(n5, 38), this.bazl);
        this.awga.acq(new int[]{0, 10, 0, 10});
        this.awga.aaa(new lbe[]{new lbe(this.bazt[0]), new lbe(this.bazt[1]), new lbe(this.bazt[2], n4), new lbe(this.bazt[3], n3), new lbe(this.bazt[4], n2)});
        this.azep.aal(this.awga);
        this.azep.ddw(this.awga.ovt());
        this.axwt = kfa.aaj(sFGuiDarkfall);
        this.axwt.abk(new SFPoint(this.ovt() / 2 - 16, this.ovu() / 2 - 16));
        this.aal(this.axwt);
        if (!this.fyj.contains((Object)SFClanRole.AUDITOR)) {
            return;
        }
        this.axwt.bmb();
    }

    @Override
    public boolean cww(int n) {
        super.cww(n);
        if (this.azeo.own()) {
            int n2 = Math.abs(n) * this.anzq.pac() * 14;
            int n3 = n2 * n;
            if (this.anzq.ozc()) {
                this.azep.ddu(this.azep.ovn() + n3);
            } else {
                this.azep.ddv(this.azep.ovo() + n3);
            }
        }
        return true;
    }

    @Override
    public void lzw() {
        super.lzw();
        SFSize sFSize = this.anzq.anrq.mfl().ovl();
        sFSize = sFSize.aav(this.anzq.anoz.aorp.axdw.axud.piq());
        this.azeo.aak(new SFSize(sFSize.W - 116, sFSize.H - 75));
        int n = sFSize.W - 2;
        this.azce.ddw(n);
        n = this.azeo.ovt() - 10;
        if (this.azeo.pvk().aad(SFDimension.VERTICAL)) {
            n -= 20;
        }
        this.azep.ddw(n);
        this.awga.dhm(n);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bfw(true);
        if (this.fyj.contains((Object)SFClanRole.AUDITOR)) {
            this.prv();
        }
    }

    private void bfm(boolean bl) {
        if (bl) {
            this.axwt.bmb();
        } else {
            this.axwt.stop();
        }
    }

    public void prv() {
        this.bfm(true);
        Filters$VaultTypeFilters filters$VaultTypeFilters = Filters$VaultTypeFilters.Contributed;
        Filters$TimeFilters filters$TimeFilters = Filters$TimeFilters.getValueByOrdinal(this.azco);
        Filters$VaultSourceFilters filters$VaultSourceFilters = Filters$VaultSourceFilters.getValueByOrdinal(this.azcn);
        filters$VaultTypeFilters = Filters$VaultTypeFilters.getValueByOrdinal(this.azcp);
        String string = this.azch[this.azcg];
        if (string.equals("Player")) {
            if (this.azcn == 0) {
                string = "FullName";
            } else if (this.azcn == 1) {
                string = "StationName";
            } else if (this.azcn == 2) {
                string = "VillageName";
            } else if (this.azcn == 3) {
                string = "FortressName";
            } else if (this.azcn == 4) {
                string = "ClanName";
            } else if (this.azcn == 5) {
                string = "ClanName";
            }
        } else if (string.equals("Resource")) {
            string = "ResourceName";
        } else if (string.equals("Date")) {
            string = "TimeData";
        }
        this.bazj.aaa(filters$TimeFilters, filters$VaultSourceFilters, filters$VaultTypeFilters, "", this.azck.toString(), string, 0, this.agtc);
    }

    public void aaa(SFComponentVaultStatisticsTab$PageDirection sFComponentVaultStatisticsTab$PageDirection) {
        switch (sFComponentVaultStatisticsTab$PageDirection.ordinal()) {
            case 0: {
                ++this.azia;
                break;
            }
            case 1: {
                --this.azia;
            }
        }
        this.pjp();
    }

    private void pdw() {
        if (this.axwm == null) {
            this.axwm = new nkj(this.anzq.axkj.ryj(), 0.5);
        } else {
            this.axwm.aiq(this.anzq.axkj.ryj());
        }
    }

    public void bgf() {
        double d;
        if (this.axwm != null && this.axwm.aip(d = this.anzq.axkj.ryj())) {
            this.axwt.stop();
            this.azia = 0;
            this.pjp();
            this.axwm = null;
        }
    }

    public void aac(fdh fdh2) {
        this.bazr = fdh2;
        this.azia = 0;
        this.bfm(false);
        this.pjp();
    }

    private void pjp() {
        int n;
        int n2;
        int n3;
        int n4;
        Object object2;
        for (Object object2 : this.tcg) {
            ((SFComponent)object2).ous();
        }
        this.tcg.clear();
        if (this.bazr == null) {
            this.awga.aaa(new kwe[0]);
            this.aib(0, 0);
            return;
        }
        int n5 = this.awga.ovt();
        this.awga.aaz(1, this.bazw[this.azcn]);
        this.awga.aal(0, 10, 0, 10);
        object2 = this.azce.getText();
        boolean bl = object2 != null && !((String)object2).trim().isEmpty();
        String string = bl ? ((String)object2).trim().toLowerCase() : "";
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (n4 = 0; n4 < this.bazr.agtd.length; ++n4) {
            if (bl) {
                String string2 = this.bazr.agte != null && n4 < this.bazr.agte.length ? this.bazr.agte[n4] : null;
                String string3 = this.bazr.agtd != null && n4 < this.bazr.agtd.length ? this.bazr.agtd[n4] : null;
                int n6 = n3 = string2 != null && string2.toLowerCase().contains(string) || string3 != null && string3.toLowerCase().contains(string) ? 1 : 0;
                if (n3 == 0) continue;
            }
            arrayList.add(n4);
        }
        n4 = arrayList.size();
        int n7 = n2 = n4 == 0 ? 0 : (n4 - 1) / 20;
        if (this.azia > n2) {
            this.azia = n2;
        }
        if (this.azia < 0) {
            this.azia = 0;
        }
        int n8 = this.azia * 20;
        n3 = Math.min(n8 + 20, n4);
        int n9 = 90;
        int n10 = 145;
        int n11 = 90;
        for (n = n8; n < n3; ++n) {
            int n12 = (Integer)arrayList.get(n);
            kwe kwe2 = new kwe(this.anzq, "member " + n12, new SFSize(n5, 38), this.bazl);
            kwe2.aab(new lbe[]{new lbe(this.bazr.agte[n12]), new lbe(this.bazr.agtd[n12]), new lbe("" + this.bazr.agtf[n12], n11), new lbe(this.bazr.agtg[n12], n10), new lbe("?", n9)});
            this.tcg.add(kwe2);
        }
        this.awga.aaa(this.tcg.toArray(new kwe[0]));
        if (this.azep.ovu() < this.awga.ovu()) {
            this.azep.ddx(this.awga.ovu() + 50);
        }
        n = this.azeo.ovt() - 10;
        if (this.azeo.pvk().aad(SFDimension.VERTICAL)) {
            n -= 20;
        }
        this.azep.ddw(n);
        this.awga.dhm(n);
        this.aib(n4, n2);
    }

    private void aib(int n, int n2) {
        if (this.axwx != null) {
            this.axwx.bdx((String)(n == 0 ? "0" : this.azia + 1 + "/" + (n2 + 1)));
        }
        if (this.axwv != null) {
            this.axwv.bga(this.azia <= 0);
        }
        if (this.axww != null) {
            this.axww.bga(this.azia >= n2);
        }
    }

    @Override
    public void cne() {
        this.bfw(false);
        super.cne();
    }

    private void bfw(boolean bl) {
        this.anzq.axkj.rym().aaa(bl, this.bazk);
        this.azce.pen().aaa(bl, this.bazy);
        this.axwv.pti().aaa(bl, this.axwh);
        this.axww.pti().aaa(bl, this.axwg);
        if (this.fyj.contains((Object)SFClanRole.AUDITOR)) {
            this.bazj.oat().aaa(bl, this.bazz);
        }
        this.bazn.pvq().aaa(bl, this.azcs);
        this.bazo.pvq().aaa(bl, this.azct);
        this.bazp.pvq().aaa(bl, this.azcu);
        this.awga.ppr().aaa(bl, this.azcv);
        this.awga.pps().aaa(bl, this.azcw);
    }

    public void nuh() {
        this.pdw();
    }
}

