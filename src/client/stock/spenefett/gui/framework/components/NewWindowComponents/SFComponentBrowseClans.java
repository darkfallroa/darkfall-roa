// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components.NewWindowComponents;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanTag;
import spenefett.gamelogic.framework.object.clan.SFClanTag$Category;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentBrowseClans$PageDirection;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentBrowseClans
extends kgd {
    private ndk axwg = new kfc(this);
    private ndk axwh = new kfd(this);
    private ndk axwi = new kfe(this);
    private ndk cfvi = new kff(this);
    private ndk clrj = new kfg(this);
    private ndk clrk = new kfh(this);
    private ndk ckgy = new qmj(this);
    private ndk ckgz = new qmk(this);
    private ndk cfvj = new qml(this);
    private ndk axwj = new qmi(this);
    private ndk axwk = new qzi(this);
    private final ndk axwl = new qzj(this);
    private nkj axwm;
    private nkj cwgd;
    public final SFGuiDarkfall axwn;
    private final kkc axwo;
    private kfq axwp;
    private lev axwq;
    private laz axwr;
    private kge axws;
    private jdz axwt;
    private lfp axwu;
    private lfp axwv;
    private lfp axww;
    private SFComponentText axwx;
    private String auty = "ClanName";
    private String agrx = "ASC";
    public int axwy = 1;
    private static final int cefk = 45;
    private int axwz = 10;
    private int axxa = 0;
    private int axxb;
    private int[] cfvk = new int[]{115, 165, 175, 80, 145, 220};
    private String axxc = "";
    private SFComponentText clrl;
    private kay cfvm;
    private lfp cfvn;
    private lfp cfvo;
    private final Map cfvp = new EnumMap(SFClanTag.class);
    private int[] cfvq = new int[0];
    private kay ckhb;
    private lfp ckhc;
    private lfp ckhd;
    private final Map ckhe = new LinkedHashMap();
    private int[] ckhf = new int[0];
    public static final int clrm = -1;
    public static final int clrn = -2;
    private kay clro;
    public lez clrp;
    public lez clrq;
    private lfp clrr;
    private lfp clrs;
    private int[] clrt = new int[0];
    private static final int[] ckhg = new int[]{1, 2, 3, 4, 5, 6};
    private List axxd = new ArrayList();

    public SFComponentBrowseClans(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.axwn = sFGuiDarkfall;
        this.axxb = 5;
        this.axwo = new kkc(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFSize.W, 41));
        this.aal(this.axwo);
        this.clrl = new SFComponentText(sFGuiDarkfall, "filter hint", new SFPoint(210, this.axxb), new SFSize(380, 30), sFGuiDarkfall.awvu, nfb.clsd.fjh());
        this.axwo.aal(this.clrl);
        this.axwv = new lfp((kbr)sFGuiDarkfall, "applications button", new SFPoint(sFSize.W - 150, this.axxb), new SFSize(40, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "<");
        this.axwo.aal(this.axwv);
        this.axwx = new SFComponentText(sFGuiDarkfall, "text", new SFPoint(sFSize.W - 108, this.axxb), new SFSize(60, 30), sFGuiDarkfall.awwd, String.valueOf(this.axwy));
        this.axwo.aal(this.axwx);
        this.axww = new lfp((kbr)sFGuiDarkfall, "applications button", new SFPoint(sFSize.W - 45, this.axxb), new SFSize(40, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, ">");
        this.axwo.aal(this.axww);
        boolean bl = sFGuiDarkfall.mfz().aofz.oal();
        jls jls2 = sFGuiDarkfall.mfz().aofz.oam();
        if (!(bl || sFGuiDarkfall.mfz().aofz.bas() || SFComponentBrowseClans.umg())) {
            this.axwu = new lfp((kbr)sFGuiDarkfall, "applications button", new SFPoint(this.axwv.ovn() - 128, this.axxb), new SFSize(100, 30), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bryt.fjh());
            this.axwo.aal(this.axwu);
        }
        this.axxb += this.axwo.ovu();
        this.axwq = new lev((kbr)sFGuiDarkfall, null, new SFPoint(0, this.axxb + 51), new SFSize(sFSize.W, sFSize.H - 100), sFGuiDarkfall.axad);
        this.aal(this.axwq);
        this.axwr = new laz(sFGuiDarkfall, null, new SFPoint(1, 1), SFSize.btwg, sFGuiDarkfall.axac);
        this.axwq.pvk().ouf().aaa(this.axwr);
        this.axwp = new kfq(sFGuiDarkfall, null, new SFPoint(0, this.axxb), this.pdu());
        this.aal(this.axwp);
        this.axwp.bew(true);
        String[] stringArray = new String[]{nfb.bsaa.fjh(), nfb.bsgq.fjh(), nfb.bsgr.fjh(), nfb.bsgs.fjh(), nfb.bryz.fjh(), nfb.cgpp.fjh()};
        this.axws = new kge(sFGuiDarkfall, "header", new SFPoint(0, this.axxb), new SFSize(sFSize.W, 50), stringArray, stringArray, this.cfvk);
        this.aal(this.axws);
        this.axws.chm(nfb.bsaa.fjh());
        this.axws.chm(nfb.cgpp.fjh());
        this.axws.chm(nfb.bryz.fjh());
        this.axws.aeu(nfb.bsgq.fjh(), this.agrx);
        this.cfvm = this.acq(new SFPoint(210, this.axwo.ovu()));
        this.aal(this.cfvm);
        this.ckhb = this.acr(new SFPoint(306, this.axwo.ovu()));
        this.aal(this.ckhb);
        this.clro = this.acu(new SFPoint(0, this.axwo.ovu()));
        this.aal(this.clro);
        this.clro.bew(true);
        this.cfvm.bew(true);
        this.ckhb.bew(true);
        this.axxb -= 20;
        this.axwr.ddx(this.axxb - 5);
        this.axwr.ddw(sFSize.W - 5);
        this.axxb += this.axws.ovu() + 20;
        this.axwt = kfa.aaj(sFGuiDarkfall);
        this.axwt.abk(new SFPoint(this.ovt() / 2 - 16, this.ovu() / 2 - 16));
        this.aal(this.axwt);
        this.axwt.bmb();
        this.axwz = this.uvu();
        this.pdw();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.axwq.aak(new SFSize(this.ovt(), this.ovu() - 100));
        this.axwo.ddw(this.ovt());
        int n = this.ovt() - 5;
        int n2 = 0;
        for (kfb kfb2 : this.axxd) {
            if (n < kfb2.pdq()) {
                n = kfb2.pdq();
            }
            kfb2.ddw(n);
            kfb2.pdr().ddw(n);
            kfb2.pds().ddw(n);
            n2 += kfb2.ovu();
        }
        this.axwr.ddw(n);
        this.axwr.ddx(n2);
        int n3 = this.uvu();
        if (n3 != this.axwz) {
            this.axwz = n3;
            this.axwy = 1;
            this.uvv();
            this.pdw();
        }
    }

    @Override
    public boolean cww(int n) {
        super.cww(n);
        if (this.axwq.own()) {
            int n2 = Math.abs(n) * this.axwn.pac() * 14;
            int n3 = n2 * n;
            if (this.axwn.ozc()) {
                this.axwr.ddu(this.axwr.ovn() + n3);
            } else {
                this.axwr.ddv(this.axwr.ovo() + n3);
            }
        }
        return true;
    }

    @Override
    public void lyq() {
        super.lyq();
        this.whl();
        if (this.axwq.own()) {
            for (SFComponent sFComponent : this.axxd) {
                if (!sFComponent.own()) continue;
                this.aab(((kfb)sFComponent).pdt());
                break;
            }
        }
        if (this.axws.own()) {
            for (SFComponent sFComponent : this.axws.peo()) {
                if (!sFComponent.own()) continue;
                String string = ((kgf)sFComponent).pep();
                if (string.equalsIgnoreCase(nfb.bsgs.fjh())) {
                    this.auty = "MembersNumber";
                    this.agrx = ((kgf)sFComponent).kkr().equalsIgnoreCase("") ? "ASC" : (((kgf)sFComponent).kkr().equals("ASC") ? "DESC" : "ASC");
                    this.axws.aaa((kgf)sFComponent);
                    ((kgf)sFComponent).auv(this.agrx);
                    this.pdw();
                }
                if (string.equalsIgnoreCase(nfb.bsaa.fjh())) {
                    this.whm();
                    return;
                }
                if (string.equalsIgnoreCase(nfb.cgpp.fjh())) {
                    this.vcf();
                    return;
                }
                if (string.equalsIgnoreCase(nfb.bryz.fjh())) {
                    this.vzg();
                    return;
                }
                if (!string.equalsIgnoreCase(nfb.bsgq.fjh())) continue;
                this.auty = "ClanName";
                this.agrx = ((kgf)sFComponent).kkr().equalsIgnoreCase("") ? "ASC" : (((kgf)sFComponent).kkr().equals("ASC") ? "DESC" : "ASC");
                this.axws.aaa((kgf)sFComponent);
                ((kgf)sFComponent).auv(this.agrx);
                this.pdw();
            }
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bdb(true);
        this.pdx();
    }

    @Override
    public void cne() {
        super.cne();
        this.bdb(false);
    }

    public SFSize pdu() {
        SFSize sFSize = this.axwq.ovl();
        return sFSize.aau(new SFSize(0, 50));
    }

    private void aab(jlt jlt2) {
        this.axwp.bew(false);
        this.axwp.ovx();
        this.axwp.aab(jlt2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void pdv() {
        try {
            int n = 0;
            for (kfb kfb2 : this.axxd) {
                kfb2.reset();
            }
            List list = this.axwn.mfz().aofz.ocs();
            if (this.auty.equalsIgnoreCase("ClanName")) {
                Collections.sort(list, this.agrx.equals("ASC") ? new kfj(this) : new kfk(this));
            } else if (this.auty.equalsIgnoreCase("MembersNumber")) {
                Collections.sort(list, new kfi(this, this.agrx.equals("ASC"), new kfl(this), new kfj(this)));
            }
            int n2 = 0;
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                jlt jlt2 = (jlt)iterator.next();
                try {
                    this.axxa = jlt2.abal;
                    kfb kfb3 = null;
                    if (this.axxd.size() > n2) {
                        kfb3 = (kfb)this.axxd.get(n2);
                    }
                    if (kfb3 == null) {
                        kfb3 = new kfb(this.axwn, null, new SFPoint(0, n), new SFSize(this.ovt(), 45), this.cfvk);
                        this.axwr.aal(kfb3);
                        this.axxd.add(kfb3);
                    }
                    kfb3.aaa(jlt2);
                    kfb3.bew(false);
                    ++n2;
                    n += kfb3.ovu();
                }
                catch (RuntimeException runtimeException) {
                    nhv.aav(5, "SFComponentBrowseClans", "updateClanList() skipping a clan that failed to render: name=" + (jlt2 == null ? "<null info>" : String.valueOf(jlt2.amo)) + " guid=" + (jlt2 == null ? "?" : String.valueOf(jlt2.autk)) + " leader=" + (jlt2 == null ? "?" : String.valueOf(jlt2.autx)) + " members=" + (jlt2 == null ? "?" : String.valueOf(jlt2.autw)) + " races=" + (jlt2 == null || jlt2.agrm == null ? "<null>" : String.valueOf(jlt2.agrm.length)) + " tags=" + (jlt2 == null || jlt2.cfrt == null ? "<null>" : jlt2.cfrt.toString()) + " -> " + String.valueOf(runtimeException));
                    nhv.aad("SFComponentBrowseClans", runtimeException);
                }
            }
            this.axwr.ddx(n + 50);
            this.axwo.ovx();
            this.uvv();
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFComponentBrowseClans", "updateClanList() failed outside the per-row guard -> " + String.valueOf(runtimeException));
            nhv.aad("SFComponentBrowseClans", runtimeException);
        }
        finally {
            this.cwgd = null;
            this.bfm(false);
        }
    }

    public void aaa(SFComponentBrowseClans$PageDirection sFComponentBrowseClans$PageDirection) {
        switch (sFComponentBrowseClans$PageDirection.ordinal()) {
            case 0: {
                if (this.axwy * this.axwz >= this.axxa) break;
                ++this.axwy;
                break;
            }
            case 1: {
                if (this.axwy <= 1) break;
                --this.axwy;
            }
        }
        this.uvv();
        this.pdx();
    }

    private int uvu() {
        int n = this.ovu() - 100;
        int n2 = n / 45;
        if (n2 < 10) {
            n2 = 10;
        }
        return n2;
    }

    private void uvv() {
        int n;
        int n2 = n = this.axwz > 0 ? (this.axxa + this.axwz - 1) / this.axwz : 1;
        if (n < 1) {
            n = 1;
        }
        if (this.axwy > n) {
            this.axwy = n;
        }
        this.axwx.bdx(this.axwy + "/" + n);
    }

    public void pdw() {
        if (this.axwm == null) {
            this.axwm = new nkj(this.axwn.axkj.ryj(), 0.5);
        } else {
            this.axwm.aiq(this.axwn.axkj.ryj());
        }
    }

    public void bgf() {
        double d;
        if (this.axwm != null && this.axwm.aip(d = this.axwn.axkj.ryj())) {
            this.axwt.stop();
            this.pdx();
            this.axwm = null;
        }
        if (this.cwgd != null && this.cwgd.aip(this.axwn.axkj.ryj())) {
            this.cwgd = null;
            this.bfm(false);
        }
    }

    private void bfm(boolean bl) {
        if (bl) {
            this.axwt.bmb();
            this.axwv.bga(true);
            this.axww.bga(true);
        } else {
            this.axwt.stop();
            this.axwv.bga(this.axwy <= 1);
            this.axww.bga(this.axwy * this.axwz >= this.axxa);
        }
    }

    private void pdx() {
        this.bfm(true);
        this.cwgd = new nkj(this.axwn.axkj.ryj(), 12.0);
        int[] nArray = new int[this.cfvq.length + this.clrt.length];
        System.arraycopy(this.cfvq, 0, nArray, 0, this.cfvq.length);
        System.arraycopy(this.clrt, 0, nArray, this.cfvq.length, this.clrt.length);
        this.axwn.mfz().aofz.aaa(this.axwz, this.axwy, this.axwo.getText(), this.auty, this.agrx, nArray, this.ckhf);
    }

    private kay acq(SFPoint sFPoint) {
        int n = 360;
        int n2 = 210;
        kay kay2 = new kay(this.axwn, "tags filter panel", sFPoint, new SFSize(360, 210));
        kvo kvo2 = new kvo((kbr)this.axwn, "background sprite", SFPoint.ZERO, new SFSize(360, 210), this.axwn.annr.awhl);
        kay2.aal(kvo2);
        kvo2.abw(sjj.cwbs);
        SFComponentBorder sFComponentBorder = new SFComponentBorder(this.axwn, "filter panel border", SFPoint.ZERO, kvo2.ovl(), this.axwn.awyn);
        kay2.aal(sFComponentBorder);
        SFComponentText sFComponentText = new SFComponentText(this.axwn, "text", new SFPoint(10, 6), new SFSize(340, 22), this.axwn.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true), nfb.cgpr.fjh());
        kay2.aal(sFComponentText);
        int n3 = 113;
        int n4 = 34;
        int n5 = 0;
        for (SFClanTag$Category sFClanTag$Category : SFClanTag$Category.values()) {
            int n6 = 10 + 113 * sFClanTag$Category.ordinal();
            int n7 = 34;
            SFComponentText sFComponentText2 = new SFComponentText(this.axwn, "text", new SFPoint(n6, n7), new SFSize(107, 16), this.axwn.aab(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true), sFClanTag$Category.label().fjh());
            kay2.aal(sFComponentText2);
            n7 += 18;
            int n8 = 0;
            for (SFClanTag sFClanTag : SFClanTag.Values) {
                if (sFClanTag.category() != sFClanTag$Category) continue;
                lez lez2 = new lez((kbr)this.axwn, "tag filter checkbox", new SFPoint(n6, n7), new SFSize(107, 16), this.axwn.awyt, sFClanTag.displayName().fjh());
                kay2.aal(lez2);
                this.cfvp.put(sFClanTag, lez2);
                lez2.pti().aaa(true, new qzk(this, lez2));
                n7 += 17;
                ++n8;
            }
            n5 = Math.max(n5, n8);
        }
        int n9 = 52 + n5 * 17 + 12;
        this.cfvn = new lfp((kbr)this.axwn, "tags filter clear", new SFPoint(10, n9), new SFSize(90, 26), SFControlButton$Mode.Click, this.axwn.awyx, nfb.cgps.fjh());
        kay2.aal(this.cfvn);
        this.cfvo = new lfp((kbr)this.axwn, "tags filter apply", new SFPoint(260, n9), new SFSize(90, 26), SFControlButton$Mode.Click, this.axwn.awyx, nfb.cgpt.fjh());
        kay2.aal(this.cfvo);
        kay2.ddx(n9 + 36);
        kvo2.ddx(n9 + 36);
        sFComponentBorder.ddx(n9 + 36);
        return kay2;
    }

    private kay acr(SFPoint sFPoint) {
        int n;
        int n2 = 200;
        kay kay2 = new kay(this.axwn, "races filter panel", sFPoint, new SFSize(200, 40));
        kvo kvo2 = new kvo((kbr)this.axwn, "background sprite", SFPoint.ZERO, new SFSize(200, 40), this.axwn.annr.awhl);
        kay2.aal(kvo2);
        kvo2.abw(sjj.cwbs);
        SFComponentBorder sFComponentBorder = new SFComponentBorder(this.axwn, "filter panel border", SFPoint.ZERO, kvo2.ovl(), this.axwn.awyn);
        kay2.aal(sFComponentBorder);
        SFComponentText sFComponentText = new SFComponentText(this.axwn, "text", new SFPoint(10, 6), new SFSize(180, 22), this.axwn.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true), nfb.ckif.fjh());
        kay2.aal(sFComponentText);
        int n3 = 34;
        for (n = 0; n < ckhg.length; ++n) {
            int n4 = ckhg[n];
            lez lez2 = new lez((kbr)this.axwn, "race filter checkbox", new SFPoint(10, n3), new SFSize(180, 16), this.axwn.awyt, SFDarkfallConstants.aal(n4));
            kay2.aal(lez2);
            this.ckhe.put(n4, lez2);
            lez2.pti().aaa(true, new qzl(this, lez2));
            n3 += 17;
        }
        n = n3 + 12;
        this.ckhc = new lfp((kbr)this.axwn, "races filter clear", new SFPoint(10, n), new SFSize(80, 26), SFControlButton$Mode.Click, this.axwn.awyx, nfb.cgps.fjh());
        kay2.aal(this.ckhc);
        this.ckhd = new lfp((kbr)this.axwn, "races filter apply", new SFPoint(110, n), new SFSize(80, 26), SFControlButton$Mode.Click, this.axwn.awyx, nfb.cgpt.fjh());
        kay2.aal(this.ckhd);
        kay2.ddx(n + 36);
        kvo2.ddx(n + 36);
        sFComponentBorder.ddx(n + 36);
        return kay2;
    }

    private void vzg() {
        boolean bl = this.ckhb.ovr();
        if (bl) {
            this.aaa(this.ckhb, nfb.bryz.fjh());
        }
        this.ckhb.bew(!bl);
        if (bl) {
            this.ckhb.ovx();
        }
    }

    public void vzh() {
        for (lez lez2 : this.ckhe.values()) {
            lez2.bgn(false);
        }
        this.ckhf = new int[0];
        this.axws.abl(nfb.bryz.fjh(), this.ckhf.length > 0);
        this.axwy = 1;
        this.pdx();
    }

    public void vzi() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (Map.Entry entry : this.ckhe.entrySet()) {
            if (!((lez)entry.getValue()).ptk()) continue;
            arrayList.add((Integer)entry.getKey());
        }
        this.ckhf = new int[arrayList.size()];
        this.axws.abl(nfb.bryz.fjh(), this.ckhf.length > 0);
        for (int i = 0; i < this.ckhf.length; ++i) {
            this.ckhf[i] = (Integer)arrayList.get(i);
        }
        this.axwy = 1;
        this.pdx();
        this.ckhb.bew(true);
    }

    private boolean chl(String string) {
        if (this.axws == null) {
            return false;
        }
        for (kgf kgf2 : this.axws.peo()) {
            if (!kgf2.ovz() || !kgf2.pep().equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    private void whl() {
        if (!(this.cfvm == null || this.cfvm.ovr() || this.cfvm.ovz() || this.chl(nfb.cgpp.fjh()))) {
            this.cfvm.bew(true);
        }
        if (!(this.clro == null || this.clro.ovr() || this.clro.ovz() || this.chl(nfb.bsaa.fjh()))) {
            this.clro.bew(true);
        }
        if (!(this.ckhb == null || this.ckhb.ovr() || this.ckhb.ovz() || this.chl(nfb.bryz.fjh()))) {
            this.ckhb.bew(true);
        }
    }

    private kay acu(SFPoint sFPoint) {
        int n = 170;
        kay kay2 = new kay(this.axwn, "alignment filter panel", sFPoint, new SFSize(170, 40));
        kvo kvo2 = new kvo((kbr)this.axwn, "background sprite", SFPoint.ZERO, new SFSize(170, 40), this.axwn.annr.awhl);
        kay2.aal(kvo2);
        kvo2.abw(sjj.cwbs);
        SFComponentBorder sFComponentBorder = new SFComponentBorder(this.axwn, "filter panel border", SFPoint.ZERO, kvo2.ovl(), this.axwn.awyn);
        kay2.aal(sFComponentBorder);
        SFComponentText sFComponentText = new SFComponentText(this.axwn, "text", new SFPoint(10, 6), new SFSize(150, 22), this.axwn.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true), nfb.clse.fjh());
        kay2.aal(sFComponentText);
        int n2 = 34;
        this.clrp = new lez((kbr)this.axwn, "alignment lawful checkbox", new SFPoint(10, n2), new SFSize(150, 16), this.axwn.awyt, nfb.clsf.fjh());
        kay2.aal(this.clrp);
        this.clrp.pti().aaa(true, new rdq(this));
        this.clrq = new lez((kbr)this.axwn, "alignment lawless checkbox", new SFPoint(10, n2 += 17), new SFSize(150, 16), this.axwn.awyt, nfb.clsg.fjh());
        kay2.aal(this.clrq);
        this.clrq.pti().aaa(true, new rdr(this));
        int n3 = (n2 += 17) + 12;
        this.clrr = new lfp((kbr)this.axwn, "alignment filter clear", new SFPoint(10, n3), new SFSize(70, 26), SFControlButton$Mode.Click, this.axwn.awyx, nfb.cgps.fjh());
        kay2.aal(this.clrr);
        this.clrs = new lfp((kbr)this.axwn, "alignment filter apply", new SFPoint(90, n3), new SFSize(70, 26), SFControlButton$Mode.Click, this.axwn.awyx, nfb.cgpt.fjh());
        kay2.aal(this.clrs);
        kay2.ddx(n3 + 36);
        kvo2.ddx(n3 + 36);
        sFComponentBorder.ddx(n3 + 36);
        return kay2;
    }

    private void aaa(kay kay2, String string) {
        if (kay2 == null || this.axws == null) {
            return;
        }
        for (kgf kgf2 : this.axws.peo()) {
            int n;
            if (!kgf2.pep().equalsIgnoreCase(string)) continue;
            int n2 = this.axws.ovn() + kgf2.ovn();
            if (n2 > (n = this.ovt() - kay2.ovt() - 4)) {
                n2 = n;
            }
            if (n2 < 0) {
                n2 = 0;
            }
            kay2.ahl(n2, this.axws.ovo() + this.axws.ovu());
            return;
        }
    }

    private void whm() {
        boolean bl = this.clro.ovr();
        if (bl) {
            this.aaa(this.clro, nfb.bsaa.fjh());
        }
        this.clro.bew(!bl);
        if (bl) {
            this.clro.ovx();
        }
    }

    public void whn() {
        this.clrp.bgn(false);
        this.clrq.bgn(false);
        this.clrt = new int[0];
        this.axws.abl(nfb.bsaa.fjh(), false);
        this.axwy = 1;
        this.pdw();
    }

    public void who() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        if (this.clrp.ptk()) {
            arrayList.add(-1);
        }
        if (this.clrq.ptk()) {
            arrayList.add(-2);
        }
        if (arrayList.size() == 2) {
            arrayList.clear();
        }
        this.clrt = new int[arrayList.size()];
        for (int i = 0; i < this.clrt.length; ++i) {
            this.clrt[i] = (Integer)arrayList.get(i);
        }
        this.axws.abl(nfb.bsaa.fjh(), this.clrt.length > 0);
        this.clro.bew(true);
        this.axwy = 1;
        this.pdw();
    }

    private void vcf() {
        boolean bl = this.cfvm.ovr();
        if (bl) {
            this.aaa(this.cfvm, nfb.cgpp.fjh());
        }
        this.cfvm.bew(!bl);
        if (bl) {
            this.cfvm.ovx();
        }
    }

    public void vcg() {
        for (lez lez2 : this.cfvp.values()) {
            lez2.bgn(false);
        }
        this.cfvq = new int[0];
        this.axws.abl(nfb.cgpp.fjh(), this.cfvq.length > 0);
        this.axwy = 1;
        this.pdx();
    }

    public void vch() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (Map.Entry entry : this.cfvp.entrySet()) {
            if (!((lez)entry.getValue()).ptk()) continue;
            arrayList.add(((SFClanTag)((Object)entry.getKey())).ordinal());
        }
        this.cfvq = new int[arrayList.size()];
        this.axws.abl(nfb.cgpp.fjh(), this.cfvq.length > 0);
        for (int i = 0; i < this.cfvq.length; ++i) {
            this.cfvq[i] = (Integer)arrayList.get(i);
        }
        this.axwy = 1;
        this.pdx();
        this.cfvm.bew(true);
    }

    private void bdb(boolean bl) {
        if (this.ckhc != null) {
            this.ckhc.pti().aaa(bl, this.ckgy);
        }
        if (this.clrr != null) {
            this.clrr.pti().aaa(bl, this.clrj);
        }
        if (this.clrs != null) {
            this.clrs.pti().aaa(bl, this.clrk);
        }
        if (this.ckhd != null) {
            this.ckhd.pti().aaa(bl, this.ckgz);
        }
        if (this.axww != null) {
            this.axww.pti().aaa(bl, this.axwg);
        }
        if (this.axwv != null) {
            this.axwv.pti().aaa(bl, this.axwh);
        }
        if (this.axwo != null) {
            this.axwo.pen().aaa(bl, this.axwi);
        }
        if (this.axwu != null) {
            this.axwu.pti().aaa(bl, this.axwk);
        }
        if (this.cfvn != null) {
            this.cfvn.pti().aaa(bl, this.cfvi);
        }
        if (this.cfvo != null) {
            this.cfvo.pti().aaa(bl, this.cfvj);
        }
        this.axwn.mfz().aofz.oel().aaa(bl, this.axwj);
        this.axwn.axkj.rym().aaa(bl, this.axwl);
    }

    public static boolean umg() {
        if (rep.wmp()) {
            return true;
        }
        String string = SFDarkfallConfig.ajj(SFManagerForCharacter.cbw());
        return string != null && SFDarkfallConstants.ayl(string);
    }
}

