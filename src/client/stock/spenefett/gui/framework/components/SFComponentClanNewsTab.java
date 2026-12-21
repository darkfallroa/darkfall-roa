// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.webgate.Filters$NewsReelFilters;
import spenefett.gamelogic.framework.webgate.Filters$NewsReelTimeFilters;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentClanNewsTab$PageDirection;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.IObserverTableHeaderButton;
import spenefett.util.IObserverTableHeaderButton$SortOrder;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentClanNewsTab
extends kgd {
    private final SFManagerForCharacter azhv;
    private final ndk azhw = new knn(this);
    public final kwy azhx = new kwz(new kbp("Arial", 9, 400, false), sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    public static final kbp cgca = new kbp("Arial", 9, 400, false);
    public final kwy cgcb = new kxa(cgca, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    public final kwy cgcc = new kxa(cgca, sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private static final int cgcd = 14;
    private final List cgce = new ArrayList();
    private static final qnb[] cgcf = new qnb[]{new qnb(nfb.cgqz, Filters$NewsReelFilters.LoginLogout, Filters$NewsReelFilters.PromotionDemotion, Filters$NewsReelFilters.JoinLeft), new qnb(nfb.cgra, Filters$NewsReelFilters.Structures, Filters$NewsReelFilters.ControlPoints, Filters$NewsReelFilters.Fortresses, Filters$NewsReelFilters.Villages), new qnb(nfb.cgrb, Filters$NewsReelFilters.Resources, Filters$NewsReelFilters.Workstations), new qnb(nfb.cgrc, Filters$NewsReelFilters.Binding, Filters$NewsReelFilters.InOut, Filters$NewsReelFilters.Politics), new qnb(nfb.cgrd, Filters$NewsReelFilters.Misc)};
    private Filters$NewsReelFilters[] cgcg;
    private lev azeo;
    public laz azep;
    private SFComponentText azeq = null;
    private lbd azce;
    private SFGuiDarkfall anzq;
    private int axxb;
    private boolean azcf = false;
    private nkj axwm;
    private jdz axwt;
    private SFComponentText azaz;
    public kvy awga;
    lfi azhy;
    private lfp axwv;
    private lfp axww;
    private SFComponentText axwx;
    private fbo azhz;
    private int azia = 0;
    private final int azib = 20;
    public int azcg = 3;
    private String[] azch = new String[]{nfb.cgqw.fjh(), nfb.cgqx.fjh(), nfb.cgqy.fjh()};
    private static final int cgch = 110;
    int azci = 13;
    int axwy = 1;
    int azcj = 0;
    int agtc = 20;
    public IObserverTableHeaderButton$SortOrder azck = IObserverTableHeaderButton$SortOrder.Ascending;
    private static final kuw azic = new kuw(nfb.bqla);
    private static final kuw azid = new kuw(nfb.bqlb);
    public int azcn = 0;
    public int azco = 0;
    public int azcp = 0;
    List tcg = new ArrayList();
    private static final SimpleDateFormat cgci = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static final SimpleDateFormat cgcj = new SimpleDateFormat("h:mm a");
    private static final SimpleDateFormat cgck = new SimpleDateFormat("MMM d, h:mm a");
    private static final SimpleDateFormat cgcl = new SimpleDateFormat("MMM d, yyyy h:mm a");
    private ndk axwg = new knq(this);
    private ndk axwh = new knr(this);
    private final ndk azie = new kns(this);
    private lfk azcs = new knt(this);
    private lfk azct = new knu(this);
    private lfk azcu = new knv(this);
    private ndk azcv = new knw(this);
    private IObserverTableHeaderButton azcw = new knx(this);
    private ndq azif = new kno(this);
    private lfk azig = new knp(this);
    private final ndq cgcm = new qmx(this);

    public SFComponentClanNewsTab(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.azhv = sFGuiDarkfall.mfz().aofz;
        this.axxb = 0;
        this.anzq = sFGuiDarkfall;
        this.azce = new lbd(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFSize.W, 41));
        this.aal(this.azce);
        this.axwv = new lfp((kbr)sFGuiDarkfall, "prev page", new SFPoint(sFSize.W - 152, 5), new SFSize(40, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "<");
        this.azce.aal(this.axwv);
        this.axwx = new SFComponentText(sFGuiDarkfall, "page text", new SFPoint(sFSize.W - 110, 0), new SFSize(60, 41), sFGuiDarkfall.awwd, "0");
        this.azce.aal(this.axwx);
        this.axww = new lfp((kbr)sFGuiDarkfall, "next page", new SFPoint(sFSize.W - 48, 5), new SFSize(40, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, ">");
        this.azce.aal(this.axww);
        this.axxb += this.azce.ovu();
        kay kay2 = new kay(sFGuiDarkfall, "parent", new SFPoint(0, this.axxb), new SFSize(125, sFSize.H));
        this.aal(kay2);
        this.azhy = new lfi(sFGuiDarkfall, "buttons", new SFPoint(5, 10), new SFSize(kay2.ovt(), 24), 12);
        this.vcx();
        kay2.aal(this.azhy);
        SFSize sFSize2 = sFGuiDarkfall.anrq.mfl().ovl();
        sFSize2 = sFSize2.aav(sFGuiDarkfall.anoz.aorp.axdw.axud.piq());
        this.azeo = new lev((kbr)sFGuiDarkfall, "vault viewport", new SFPoint(kay2.ovt(), this.axxb), new SFSize(sFSize2.W - kay2.ovt() - 10, sFSize2.H - this.axxb), sFGuiDarkfall.axad);
        this.aal(this.azeo);
        this.azep = new laz(sFGuiDarkfall, "member workspace", new SFPoint(1, 1), this.azeo.ovl().dye(10), sFGuiDarkfall.axac);
        this.azeo.pvk().ouf().aaa(this.azep);
        int n = 90;
        int n2 = 145;
        int n3 = 90;
        int n4 = this.azeo.ovt() - 10;
        this.awga = new kvy(sFGuiDarkfall, this, "table", SFPoint.ZERO, new SFSize(n4, 38), this.azhx);
        this.awga.acq(new int[]{0, 10, 0, 10});
        this.awga.aaa(new lbe[]{new lbe(this.azch[0], n2), new lbe(this.azch[1], 110), new lbe(this.azch[2])});
        this.azep.aal(this.awga);
        this.azep.ddw(this.awga.ovt());
        this.axwt = kfa.aaj(sFGuiDarkfall);
        this.axwt.abk(new SFPoint(this.ovt() / 2 - 16, this.ovu() / 2 - 16));
        this.axwt.stop();
        this.aal(this.axwt);
        this.azaz = new SFComponentText(sFGuiDarkfall, "text", new SFPoint(kay2.ovt(), this.axxb + 40), new SFSize(n4, 30), sFGuiDarkfall.awwd, "");
        this.aal(this.azaz);
        this.azaz.bew(true);
        this.axwt.bmb();
        this.pdw();
    }

    private void vcx() {
        kxa kxa2 = new kxa(new kbp("Arial", 9, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        ArrayList<Filters$NewsReelFilters> arrayList = new ArrayList<Filters$NewsReelFilters>();
        int n = 24;
        int n2 = 20;
        int n3 = 0;
        for (qnb qnb2 : cgcf) {
            SFComponentText sFComponentText = new SFComponentText(this.anzq, "text", new SFPoint(0, n3), new SFSize(this.azhy.ovt(), n2), kxa2, qnb2.cgcr.fjh());
            this.azhy.aal(sFComponentText);
            n3 += n2;
            for (Filters$NewsReelFilters filters$NewsReelFilters : qnb2.cgcs) {
                lez lez2 = this.azhy.cdr(filters$NewsReelFilters.getUtterance().fjh());
                lez2.ahl(0, n3);
                if (filters$NewsReelFilters == Filters$NewsReelFilters.LoginLogout) {
                    lez2.bgn(false);
                }
                n3 += n;
                arrayList.add(filters$NewsReelFilters);
            }
            n3 += 6;
        }
        this.azhy.ddx(n3);
        this.cgcg = arrayList.toArray(new Filters$NewsReelFilters[0]);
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
        this.azeo.aak(new SFSize(sFSize.W - 9, sFSize.H));
        int n = sFSize.W - 2;
        n = this.azeo.ovt() - 10 - this.azhy.ovt();
        if (this.azeo.pvk().aad(SFDimension.VERTICAL)) {
            n -= 20;
        }
        this.azep.ddw(n);
        this.awga.dhm(n);
        this.pjp();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bfw(true);
    }

    private void bfm(boolean bl) {
        if (bl) {
            this.axwt.bmb();
        } else {
            this.axwt.stop();
        }
    }

    public void pjo() {
        this.bfm(true);
        this.azhv.aaa(Filters$NewsReelTimeFilters.MAXIMUM_DAYS.ordinal(), "", this.vcy());
    }

    private int[] vcy() {
        int[] nArray = this.azhy.pvr();
        int[] nArray2 = new int[nArray.length];
        for (int i = 0; i < nArray.length; ++i) {
            nArray2[i] = this.cgcg[nArray[i]].ordinal();
        }
        return nArray2;
    }

    public void aaa(SFComponentClanNewsTab$PageDirection sFComponentClanNewsTab$PageDirection) {
        switch (sFComponentClanNewsTab$PageDirection.ordinal()) {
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
            this.pjo();
            this.axwm = null;
        }
    }

    public void aab(fbo fbo2) {
        this.azhz = fbo2;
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
        if (this.azhz == null) {
            this.awga.aaa(new kwe[0]);
            this.azaz.bew(true);
            this.aib(0, 0);
            return;
        }
        int n5 = this.awga.ovt();
        this.awga.aal(0, 10, 0, 10);
        object2 = this.azce.getText();
        boolean bl = object2 != null && !((String)object2).trim().isEmpty();
        String string = bl ? ((String)object2).trim().toLowerCase() : "";
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (n4 = 0; n4 < this.azhz.agqa.length; ++n4) {
            if (bl) {
                String string2 = this.bdn(this.azhz.agqa[n4]);
                int n6 = n3 = string2 != null && string2.toLowerCase().contains(string) || this.azhz.agpz[n4] != null && this.azhz.agpz[n4].toLowerCase().contains(string) ? 1 : 0;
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
        n3 = this.azia * 20;
        int n8 = Math.min(n3 + 20, n4);
        int n9 = 145;
        for (n = n3; n < n8; ++n) {
            int n10 = (Integer)arrayList.get(n);
            String string3 = this.bdn(this.azhz.agqa[n10]);
            String string4 = this.eju(n10);
            qmz qmz2 = new qmz(this, this.anzq, "member " + n10, new SFSize(n5, 38));
            qmz2.aab(new lbe[]{new lbe(this.cdp(this.azhz.agpz[n10]), n9), new lbe(string4, 110), new lbe(string3)});
            int n11 = qmz2.aca(string3, n5 - n9 - 110);
            if (n11 > qmz2.ovu()) {
                qmz2.ddx(n11);
                qmz2.ppw();
            }
            this.tcg.add(qmz2);
        }
        this.awga.aaa(this.tcg.toArray(new kwe[0]));
        if (this.azep.ovu() < this.awga.ovu()) {
            this.azep.ddx(this.awga.ovu() + 50);
        }
        n = this.awga.ovt();
        if (this.azeo.pvk().aad(SFDimension.VERTICAL)) {
            n -= 20;
        }
        this.awga.dhm(n);
        this.aib(n4, n2);
        this.aai(bl, n4);
    }

    private void aai(boolean bl, int n) {
        nlg nlg2;
        if (n > 0) {
            this.azaz.bew(true);
            return;
        }
        if (this.azhz.agqa.length == 0) {
            boolean bl2 = this.azhy.pvr().length >= this.cgcg.length;
            nlg2 = bl2 ? nfb.cgre : nfb.cgrf;
        } else {
            nlg2 = nfb.cgrg;
        }
        this.azaz.bdx(nlg2.fjh());
        this.azaz.bew(false);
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

    private String bdn(String string) {
        if (string == null) {
            return string;
        }
        return string.replaceAll("\\^\\w+?\\^", "");
    }

    private String eju(int n) {
        if (this.azhz == null || this.azhz.cewc == null || n >= this.azhz.cewc.length) {
            return "";
        }
        Filters$NewsReelFilters filters$NewsReelFilters = Filters$NewsReelFilters.getValueByOrdinal(this.azhz.cewc[n]);
        return filters$NewsReelFilters == null ? "" : filters$NewsReelFilters.getUtterance().fjh();
    }

    private String cdp(String string) {
        Date date;
        Object object;
        if (string == null || string.isEmpty()) {
            return string;
        }
        try {
            object = string.indexOf(46) >= 0 ? string.substring(0, string.indexOf(46)) : string;
            date = cgci.parse(((String)object).trim());
        }
        catch (ParseException parseException) {
            return string;
        }
        object = Calendar.getInstance();
        ((Calendar)object).setTime(date);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = (Calendar)calendar.clone();
        calendar2.add(6, -1);
        if (SFComponentClanNewsTab.aab((Calendar)object, calendar)) {
            return "Today, " + cgcj.format(date);
        }
        if (SFComponentClanNewsTab.aab((Calendar)object, calendar2)) {
            return "Yesterday, " + cgcj.format(date);
        }
        if (((Calendar)object).get(1) == calendar.get(1)) {
            return cgck.format(date);
        }
        return cgcl.format(date);
    }

    private static boolean aab(Calendar calendar, Calendar calendar2) {
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public List cdq(String string) {
        ArrayList<qna> arrayList = new ArrayList<qna>();
        if (string == null || string.isEmpty()) {
            return arrayList;
        }
        if (this.cgce.isEmpty()) {
            arrayList.add(new qna(string, false));
            return arrayList;
        }
        String string2 = string.toLowerCase();
        int n = string.length();
        int n2 = 0;
        int n3 = 0;
        while (n2 < n) {
            String string3 = null;
            for (String string4 : this.cgce) {
                int n4 = string4.length();
                if (n4 == 0 || n2 + n4 > n || !string2.regionMatches(n2, string4.toLowerCase(), 0, n4)) continue;
                string3 = string.substring(n2, n2 + n4);
                break;
            }
            if (string3 != null) {
                if (n2 > n3) {
                    arrayList.add(new qna(string.substring(n3, n2), false));
                }
                arrayList.add(new qna(string3, true));
                n3 = n2 += string3.length();
                continue;
            }
            ++n2;
        }
        if (n3 < n) {
            arrayList.add(new qna(string.substring(n3), false));
        }
        return arrayList;
    }

    @Override
    public void cne() {
        this.bfw(false);
        super.cne();
    }

    public void aag(fbe fbe2) {
        this.cgce.clear();
        if (fbe2.agpo != null) {
            for (String string : fbe2.agpo) {
                if (string == null || string.trim().isEmpty()) continue;
                this.cgce.add(string.trim());
            }
        }
        Collections.sort(this.cgce, new qmy(this));
        this.pjp();
    }

    private void bfw(boolean bl) {
        this.azhv.oau().aaa(bl, this.azif);
        this.azhv.oed().aaa(bl, this.cgcm);
        this.anzq.axkj.rym().aaa(bl, this.azhw);
        this.azce.pen().aaa(bl, this.azie);
        this.azhy.pvq().aaa(bl, this.azig);
        this.awga.ppr().aaa(bl, this.azcv);
        this.awga.pps().aaa(bl, this.azcw);
        this.axwv.pti().aaa(bl, this.axwh);
        this.axww.pti().aaa(bl, this.axwg);
        if (bl) {
            this.azhv.aaa(500, 0, "", SFClanRole.MEMBER);
        }
    }

    public void nuh() {
        this.pdw();
    }
}

