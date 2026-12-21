// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentClanRoster$SortMode;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentClanRoster
extends kgd {
    private static final int cgdl = 41;
    private static final int cgdm = 34;
    private static final float cgdn = 0.72f;
    private static final int cgdo = 8;
    private static final int cgdp = 240;
    public final SFGuiDarkfall cgdq;
    public final SFManagerForCharacter cgdr;
    private EnumSet fyj;
    private SFClanAccessLevelType auog;
    public kny cgds;
    private kgb ayuy;
    public lez cgdt;
    private SFComponentText cgdu;
    private SFComponentText cgdw;
    private SFComponentText cgdx;
    private lfp cgdy;
    private lfp cgdz;
    private SFComponentText cgea;
    private lev cgeb;
    private laz cgec;
    private qnz cged;
    private SFComponentText atgl;
    private jdz axwt;
    private final List cgee = new ArrayList();
    private int cgef = 400;
    private int cgeg = 400;
    private boolean cfzc = false;
    private kay cfxv;
    private SFComponentText cfxw;
    private kay cfxx;
    private lev cgih;
    private laz clhm;
    private static final int clhn = 10;
    private static final int clho = 16;
    public List cgeh = new ArrayList();
    private SFGUID cfze;
    private int cgei = 0;
    private final Map cgej = new HashMap();
    private final Set cgek = new HashSet();
    private let cgel;
    private lfp cgem;
    public int axwy = 1;
    private static final int cgen = 100;
    public boolean cgeo = false;
    public SFComponentClanRoster$SortMode cgep = SFComponentClanRoster$SortMode.RANK;
    public boolean clhp = true;
    public boolean cgeq = false;
    private nkj cgbq;
    public static final kuw cger = new kuw(nfb.bqla);
    private static final kuw cges = new kuw(nfb.bqlb);
    public final kwy cget = new kwz(new kbp("Arial", 9, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    public final kwy cgeu = new kwz(new kbp("Arial", 9, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    final kwy cgev = new kwz(new kbp("Arial", 10, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    final kwy cgew = new kwz(new kbp("Arial", 9, 800, false), sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    final kwy cgex = new kwz(new kbp("Arial", 11, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
    final kwy cgey = new kxa(new kbp("Arial", 9, 800, false), sjj.cwch, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    final kwy cgez = new kxa(new kbp("Arial", 9, 800, false), sjj.cwcj, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    public final kwy cgfa = new kxa(new kbp("Arial", 9, 800, false), sjj.cwch, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
    public final kwy cgfb = new kxa(new kbp("Arial", 9, 800, false), sjj.cwcj, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private final ndq cgfc = new qne(this);
    private final ndk cgfd = new qnp(this);
    private final ndk cgfe = new qns(this);
    private final ndk cgfg = new qnt(this);
    private final ndk cgfh = new qnu(this);
    private final ndk cgfi = new qnv(this);
    private final ndk cgfj = new qnw(this);
    private final ndk cgfk = new qnx(this);
    private final ndk cgfl = new qny(this);
    private static final int cgfm = 16;
    private static final int cgfn = 8;
    private static final int cgfo = 100;
    private static final SimpleDateFormat cgfp = new SimpleDateFormat("MMM d, h:mm a");
    private ldc cgfq;
    private int cgfr = 0;

    private static boolean aaa(SFComponentClanRoster$SortMode sFComponentClanRoster$SortMode) {
        return sFComponentClanRoster$SortMode != SFComponentClanRoster$SortMode.NAME;
    }

    public SFComponentClanRoster(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.cgdq = sFGuiDarkfall;
        this.cgdr = sFGuiDarkfall.mfz().aofz;
        this.fyj = this.cgdr.obg();
        this.auog = SFClanAccessLevelType.getValueByOrdinal(this.cgdr.obd());
        this.aay(sFSize);
        this.abd(sFSize);
        this.aba(sFSize);
        this.abb(sFSize);
        this.axwt = kfa.aaj(sFGuiDarkfall);
        this.aal(this.axwt);
        this.aaa(nfb.cgor, true);
    }

    public void aaa(kny kny2) {
        this.cgds = kny2;
    }

    private void aay(SFSize sFSize) {
        this.ayuy = new kgb(this.cgdq, "roster search", new SFPoint(0, 5), new SFSize(180, 30));
        this.ayuy.aaj(nfb.cgob);
        this.aal(this.ayuy);
        this.cgdt = new lez((kbr)this.cgdq, "roster online only", new SFPoint(192, 12), new SFSize(16, 16), this.cgdq.awyt, "online_only");
        this.aal(this.cgdt);
        this.cgdu = new SFComponentText(this.cgdq, "text", new SFPoint(212, 5), new SFSize(95, 30), this.cgeu, nfb.cgoc.fjh());
        this.aal(this.cgdu);
        this.cgdy = new lfp((kbr)this.cgdq, "roster prev", new SFPoint(sFSize.W - 245, 5), new SFSize(30, 30), SFControlButton$Mode.Click, this.cgdq.awyx, "<");
        this.aal(this.cgdy);
        this.cgea = new SFComponentText(this.cgdq, "text", new SFPoint(sFSize.W - 210, 0), new SFSize(30, 40), this.cgdq.awwd, String.valueOf(this.axwy));
        this.aal(this.cgea);
        this.cgdz = new lfp((kbr)this.cgdq, "roster next", new SFPoint(sFSize.W - 175, 5), new SFSize(30, 30), SFControlButton$Mode.Click, this.cgdq.awyx, ">");
        this.aal(this.cgdz);
        this.cgdx = new SFComponentText(this.cgdq, "text", new SFPoint(sFSize.W - 140, 0), new SFSize(130, 40), this.cgeu, "");
        this.aal(this.cgdx);
        this.cgdw = new SFComponentText(this.cgdq, "text", new SFPoint(sFSize.W - 385, 0), new SFSize(130, 40), this.cgeu, "");
        this.aal(this.cgdw);
    }

    private void abd(SFSize sFSize) {
        this.cged = new qnz(this, this.cgdq, "roster header", new SFPoint(0, 41), new SFSize(sFSize.W, 28));
        this.aal(this.cged);
        this.cged.ach(this.cgep.ordinal(), this.clhp);
        this.cgeb = new lev(this.cgdq, "roster viewport", new SFPoint(0, 69), new SFSize(sFSize.W, sFSize.H - 41 - 28), this.cgdq.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.aal(this.cgeb);
        this.cgec = new laz(this.cgdq, "roster workspace", new SFPoint(1, 1), new SFSize(0, 0), this.cgdq.axac);
        this.cgeb.pvk().ouf().aaa(this.cgec);
        this.atgl = new SFComponentText(this.cgdq, "text", new SFPoint(0, 81), new SFSize(sFSize.W, 30), this.cgdq.awwd, "");
        this.aal(this.atgl);
        this.atgl.bew(true);
    }

    private void aba(SFSize sFSize) {
        this.cfxv = new kay(this.cgdq, "roster detail panel", new SFPoint(0, 0), new SFSize(1, 1));
        this.aal(this.cfxv);
        kvo kvo2 = new kvo((kbr)this.cgdq, "background sprite", SFPoint.ZERO, new SFSize(1, 1), this.cgdq.annr.awhl);
        this.cfxv.aal(kvo2);
        kvo2.abw(new SFColorRGBA(new Color(0, 0, 0, 90)));
        this.cfxw = new SFComponentText(this.cgdq, "text", new SFPoint(10, 20), new SFSize(1, 60), this.cgdq.awvu, nfb.cgoq.fjh());
        this.cfxv.aal(this.cfxw);
        this.cgih = new lev(this.cgdq, "roster detail viewport", new SFPoint(0, 0), new SFSize(1, 1), this.cgdq.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.cfxv.aal(this.cgih);
        this.clhm = new laz(this.cgdq, "roster detail workspace", new SFPoint(1, 1), new SFSize(0, 0), this.cgdq.axac);
        this.cgih.pvk().ouf().aaa(this.clhm);
        this.cfxx = new kay(this.cgdq, "roster detail content", new SFPoint(0, 0), new SFSize(1, 1));
        this.clhm.aal(this.cfxx);
        this.cfxx.bew(true);
    }

    private void abb(SFSize sFSize) {
        int n = (int)((float)sFSize.W * 0.72f);
        int n2 = Math.max(240, sFSize.W - n - 8);
        this.cgef = n = sFSize.W - n2 - 8;
        this.cgeg = sFSize.H;
        if (this.cged != null) {
            this.cged.ejs(n);
        }
        if (this.cgeb != null) {
            this.cgeb.aak(new SFSize(n, sFSize.H - 41 - 28));
        }
        if (this.atgl != null) {
            this.atgl.ddw(n);
        }
        if (this.cfxv != null) {
            this.cfxv.ahl(n + 8, 41);
            this.cfxv.aak(new SFSize(n2, sFSize.H - 41));
            for (SFComponent sFComponent : this.cfxv.oxp()) {
                if (!(sFComponent instanceof kvo)) continue;
                ((kvo)sFComponent).aak(this.cfxv.ovl());
            }
            if (this.cfxw != null) {
                this.cfxw.ddw(n2 - 20);
            }
            if (this.cgih != null) {
                this.cgih.aak(new SFSize(n2, this.cfxv.ovu()));
            }
            if (this.cfxx != null) {
                int n3 = Math.max(1, n2 - 10 - 16);
                this.cfxx.aak(new SFSize(n3, this.cfxv.ovu()));
                if (this.clhm != null) {
                    this.clhm.ddw(n3);
                }
            }
        }
        this.cfzc = true;
    }

    @Override
    public void lzw() {
        super.lzw();
        SFSize sFSize = this.cgdq.anrq.mfl().ovl();
        sFSize = sFSize.aav(this.cgdq.anoz.aorp.axdw.axud.piq());
        SFSize sFSize2 = new SFSize(sFSize.W, sFSize.H - 34 - 48);
        this.abb(sFSize2);
        if (this.cgdy != null) {
            this.cgdy.ddu(sFSize2.W - 245);
        }
        if (this.cgea != null) {
            this.cgea.ddu(sFSize2.W - 210);
        }
        if (this.cgdz != null) {
            this.cgdz.ddu(sFSize2.W - 175);
        }
        if (this.cgdx != null) {
            this.cgdx.ddu(sFSize2.W - 140);
        }
        if (this.cgdw != null) {
            this.cgdw.ddu(sFSize2.W - 385);
        }
        if (this.axwt != null) {
            this.axwt.abk(new SFPoint(sFSize2.W / 2 - 16, sFSize2.H / 2 - 16));
        }
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bfw(true);
        this.pjf();
    }

    @Override
    public void cne() {
        this.bfw(false);
        super.cne();
    }

    public void esp(int n) {
        SFComponentClanRoster$SortMode[] sFComponentClanRoster$SortModeArray = SFComponentClanRoster$SortMode.values();
        if (n < 0 || n >= sFComponentClanRoster$SortModeArray.length) {
            return;
        }
        SFComponentClanRoster$SortMode sFComponentClanRoster$SortMode = sFComponentClanRoster$SortModeArray[n];
        if (sFComponentClanRoster$SortMode == this.cgep) {
            this.clhp = !this.clhp;
        } else {
            this.cgep = sFComponentClanRoster$SortMode;
            this.clhp = SFComponentClanRoster.aaa(sFComponentClanRoster$SortMode);
        }
        if (this.cged != null) {
            this.cged.ach(this.cgep.ordinal(), this.clhp);
        }
        this.mxp();
    }

    public boolean vdc() {
        return this.cgdr.oam() != null && this.axwy * 100 < this.cgdr.oam().oew();
    }

    public void vdd() {
        this.cgea.bdx(String.valueOf(this.axwy));
        if (this.cgdy != null) {
            this.cgdy.bga(this.axwy <= 1);
        }
        if (this.cgdz != null) {
            this.cgdz.bga(!this.vdc());
        }
    }

    public void vde() {
        this.fyj = this.cgdr.obg();
        this.auog = this.cgdr.obf();
        if (this.cfze != null) {
            this.vcl();
        }
    }

    private void bfw(boolean bl) {
        this.cgdq.axkj.rym().aaa(bl, this.cgfi);
        this.cgdr.oed().aaa(bl, this.cgfc);
        this.cgdr.vbn().aaa(bl, this.cgfj);
        this.cgdr.oef().aaa(bl, this.cgfl);
        this.ayuy.pen().aaa(bl, this.cgfd);
        this.cgdt.pti().aaa(bl, this.cgfe);
        this.cgdy.pti().aaa(bl, this.cgfg);
        this.cgdz.pti().aaa(bl, this.cgfh);
    }

    public void vcn() {
        if (this.cgbq == null) {
            this.cgbq = new nkj(this.cgdq.axkj.ryj(), 0.5);
        } else {
            this.cgbq.aiq(this.cgdq.axkj.ryj());
        }
    }

    public void bgf() {
        if (this.cfzc) {
            this.cfzc = false;
            if (this.cged != null) {
                this.cged.ejs(this.cgef);
            }
            if (this.cgeb != null) {
                this.cgeb.aak(new SFSize(this.cgef, this.cgeg - 41 - 28));
            }
            this.mxp();
            if (this.cfze != null) {
                this.vcl();
            }
        }
        if (this.cgbq != null && this.cgbq.aip(this.cgdq.axkj.ryj())) {
            this.cgbq = null;
            this.axwy = 1;
            this.vdd();
            this.pjf();
        }
    }

    public void vck() {
        this.pjf();
    }

    public void pjf() {
        this.cgeo = true;
        this.aaa(nfb.cgor, true);
        this.cgdr.aaa(100, this.axwy, this.ayuy.getText(), SFClanRole.MEMBER);
    }

    private void aaa(nlg nlg2, boolean bl) {
        if (this.atgl == null) {
            return;
        }
        this.atgl.bdx(nlg2 == null ? "" : nlg2.fjh());
        this.atgl.bew(nlg2 == null);
        this.cgeb.bew(nlg2 != null);
        this.cged.bew(nlg2 != null);
        if (this.axwt != null) {
            if (bl) {
                this.axwt.bmb();
            } else {
                this.axwt.stop();
            }
        }
    }

    public void mxp() {
        Object object3;
        Object object22;
        ArrayList<jjm> arrayList = new ArrayList<jjm>();
        for (Object object22 : this.cgeh) {
            if (this.cgeq && !((jjm)object22).bla()) continue;
            arrayList.add((jjm)object22);
        }
        Collections.sort(arrayList, new qnf(this));
        int n = 0;
        for (Object object3 : this.cgeh) {
            if (!((jjm)object3).bla()) continue;
            ++n;
        }
        object22 = nfb.cgoh.fjh() + " " + this.cgeh.size();
        object3 = nfb.cgoi.fjh() + " " + n;
        this.cgdw.bdx((String)object22);
        this.cgdx.bdx((String)object3);
        this.vdd();
        if (this.cgeh.isEmpty()) {
            this.aaa(nfb.cgos, false);
        } else if (arrayList.isEmpty()) {
            this.aaa(nfb.cgot, false);
        } else {
            this.aaa((nlg)null, false);
        }
        for (qoa qoa2 : this.cgee) {
            qoa2.bew(true);
        }
        boolean bl = false;
        int n2 = 0;
        for (int i = 0; i < arrayList.size(); ++i) {
            qoa qoa3;
            jjm jjm2 = (jjm)arrayList.get(i);
            if (this.cgee.size() > i) {
                qoa3 = (qoa)this.cgee.get(i);
            } else {
                qoa3 = new qoa(this, this.cgdq, "roster row " + i, new SFPoint(0, 0), new SFSize(this.vdg(), 34));
                this.cgec.aal(qoa3);
                this.cgee.add(qoa3);
            }
            qoa3.ejs(this.vdg());
            qoa3.ddv(n2);
            qoa3.aaa(jjm2);
            qoa3.bew(false);
            n2 += 34;
            if (this.cfze == null || !this.cfze.equals(jjm2.kul())) continue;
            bl = true;
        }
        this.cgec.ddx(n2 + 20);
        this.cgec.ddw(this.vdg());
        this.cgei = arrayList.size();
        if (this.cfze != null && !bl) {
            this.cfze = null;
        }
        this.vcv();
        this.vcl();
    }

    private int vdg() {
        return this.cgef;
    }

    private void vcv() {
        for (qoa qoa2 : this.cgee) {
            qoa2.aap(qoa2.cgav != null && qoa2.cgav.equals(this.cfze));
        }
    }

    public void bqd(SFGUID sFGUID) {
        this.cfze = sFGUID;
        this.vcv();
        this.vcl();
        if (sFGUID != null && this.fyj.contains((Object)SFClanRole.PERSONNEL_NOTES) && !this.cgej.containsKey(sFGUID) && !this.cgek.contains(sFGUID)) {
            this.cgek.add(sFGUID);
            this.cgdr.bqa(sFGUID);
        }
    }

    public void vdh() {
        SFGUID sFGUID = this.cgdr.vbo();
        if (sFGUID == null) {
            return;
        }
        this.cgek.remove(sFGUID);
        String string = this.cgdr.vbp();
        this.cgej.put(sFGUID, string != null ? string : "");
        if (sFGUID.equals(this.cfze)) {
            this.vcl();
        }
    }

    public void vdi() {
        if (this.cfze == null || this.cgel == null) {
            return;
        }
        String string = this.cgel.pvj().mvl();
        if (string == null) {
            string = "";
        }
        this.cgdr.abl(this.cfze, string);
    }

    private jjm bqg(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        for (jjm jjm2 : this.cgeh) {
            if (!sFGUID.equals(jjm2.kul())) continue;
            return jjm2;
        }
        return null;
    }

    private void vcl() {
        Object object;
        Object object2;
        jjm jjm2 = this.bqg(this.cfze);
        for (SFComponent sFComponent : new ArrayList(this.cfxx.oxp())) {
            sFComponent.ous();
        }
        this.cgfq = null;
        this.cgel = null;
        this.cgem = null;
        if (jjm2 == null) {
            this.cfxw.bdx(this.cgei == 0 ? "" : nfb.cgoq.fjh());
            this.cfxw.bew(this.cgei == 0);
            this.cfxx.bew(true);
            return;
        }
        this.cfxw.bew(true);
        this.cfxx.bew(false);
        int n = this.cfxx.ovt();
        int n2 = 10;
        if (jjm2.getRace() >= 1 && jjm2.getGender() >= 1) {
            object2 = new kvo((kbr)this.cgdq, "race icon", new SFPoint(10, n2), null, new nkh((jjm2.getRace() - 1) * 32, (jjm2.getGender() - 1) * 32, 32, 32, "gui/clan_window/race_icons.dds"));
            this.cfxx.aal((SFComponent)object2);
            object = new SFComponentText(this.cgdq, "text", new SFPoint(48, n2 + 2), new SFSize(n - 58, 26), this.cgex, jjm2.euy());
            this.cfxx.aal((SFComponent)object);
            n2 += 38;
        } else {
            object2 = new SFComponentText(this.cgdq, "text", new SFPoint(10, n2), new SFSize(n - 20, 26), this.cgex, jjm2.euy());
            this.cfxx.aal((SFComponent)object2);
            n2 += 32;
        }
        n2 = this.aac(n2, n, nfb.cgou);
        n2 = this.aaa(n2, n, nfb.cgox.fjh(), SFDarkfallConstants.aal(jjm2.getRace()));
        object2 = SFDarkfallConstants.aav(jjm2.getGender()) != null ? SFDarkfallConstants.aav(jjm2.getGender()).fjh() : "";
        n2 = this.aaa(n2, n, nfb.cgoy.fjh(), (String)object2);
        n2 = this.aaa(n2, n, nfb.cgoz.fjh(), String.valueOf(jjm2.aqf()));
        n2 += 8;
        n2 = this.aac(n2, n, nfb.cgov);
        object = SFClanAccessLevelType.getValueByOrdinal(jjm2.nyi());
        this.cgfr = n2;
        n2 = this.aaa(n2, n, nfb.cgpa.fjh(), ((SFClanAccessLevelType)((Object)object)).getAccessLevelNameUtterance().fjh());
        n2 = this.aaa(n2, n, nfb.cgpb.fjh(), jjm2.bla() ? nfb.bsaj.fjh() : nfb.bsak.fjh(), jjm2.bla() ? this.cgey : this.cgez);
        if (!jjm2.bla() && jjm2.nyj() > 0L) {
            n2 = this.aaa(n2, n, nfb.cgpc.fjh(), this.acy(jjm2.nyj()));
        }
        n2 += 8;
        n2 = this.aaa(n2, n, jjm2.ayk());
        n2 += 10;
        n2 = this.aaa(n2, n, jjm2, (SFClanAccessLevelType)((Object)object));
        n2 = this.alc(n2, n);
        int n3 = n2 + 10;
        this.cfxx.ddx(n3);
        if (this.clhm != null) {
            this.clhm.ddx(n3);
        }
    }

    private int aaa(int n, int n2, EnumSet enumSet) {
        Object object;
        int n3;
        ArrayList<SFClanRole> arrayList = new ArrayList<SFClanRole>();
        if (enumSet != null) {
            for (SFClanRole sFClanRole : enumSet) {
                if (sFClanRole == SFClanRole.NONE) continue;
                arrayList.add(sFClanRole);
            }
        }
        n = this.aak(n, n2, nfb.cgow.fjh() + " - " + arrayList.size());
        if (arrayList.isEmpty()) {
            SFComponentText sFComponentText = new SFComponentText(this.cgdq, "text", new SFPoint(10, n), new SFSize(n2 - 20, 16), this.cgdq.awvu, nfb.cgoo.fjh());
            this.cfxx.aal(sFComponentText);
            return n + 16 + 4;
        }
        int n4 = Math.min(arrayList.size(), 8);
        for (n3 = 0; n3 < n4; ++n3) {
            object = new SFComponentText(this.cgdq, "text", new SFPoint(10, n), new SFSize(n2 - 20, 16), this.cgdq.awvu, ((SFClanRole)((Object)arrayList.get(n3))).displayName());
            this.cfxx.aal((SFComponent)object);
            n += 16;
        }
        n3 = arrayList.size() - n4;
        if (n3 > 0) {
            object = new StringBuilder();
            for (int i = n4; i < arrayList.size(); ++i) {
                if (((StringBuilder)object).length() > 0) {
                    ((StringBuilder)object).append("\n");
                }
                ((StringBuilder)object).append(((SFClanRole)((Object)arrayList.get(i))).displayName());
            }
            kyv kyv2 = new kyv(this.cgdq, "text", new SFPoint(10, n), new SFSize(n2 - 20, 16), this.cgew, "+" + n3 + " " + nfb.cgow.fjh(), ((StringBuilder)object).toString(), this.cgdq.axba);
            this.cfxx.aal(kyv2);
            n += 16;
        }
        return n + 4;
    }

    private int aac(int n, int n2, nlg nlg2) {
        return this.aak(n, n2, nlg2.fjh());
    }

    private int aak(int n, int n2, String string) {
        SFComponentText sFComponentText = new SFComponentText(this.cgdq, "text", new SFPoint(10, n), new SFSize(n2 - 20, 20), this.cgev, string);
        this.cfxx.aal(sFComponentText);
        kvo kvo2 = new kvo((kbr)this.cgdq, "background sprite", new SFPoint(10, n + 20), new SFSize(n2 - 20, 1), this.cgdq.annr.awhl);
        this.cfxx.aal(kvo2);
        kvo2.abw(sjj.cwbu);
        return n + 26;
    }

    private int aaa(int n, int n2, String string, String string2) {
        return this.aaa(n, n2, string, string2, this.cgdq.awvu);
    }

    private int aaa(int n, int n2, String string, String string2, kwy kwy2) {
        if (string2 == null || string2.isEmpty()) {
            return n;
        }
        SFComponentText sFComponentText = new SFComponentText(this.cgdq, "text", new SFPoint(10, n), new SFSize(100, 20), this.cgew, string);
        this.cfxx.aal(sFComponentText);
        SFComponentText sFComponentText2 = new SFComponentText(this.cgdq, "text", new SFPoint(110, n), new SFSize(Math.max(20, n2 - 20 - 100), 20), kwy2, string2);
        this.cfxx.aal(sFComponentText2);
        return n + 22;
    }

    public String acy(long l) {
        return cgfp.format(new Date(l));
    }

    public String aaa(EnumSet enumSet, boolean bl) {
        if (enumSet == null || enumSet.isEmpty()) {
            return nfb.cgoo.fjh();
        }
        ArrayList<SFClanRole> arrayList = new ArrayList<SFClanRole>();
        for (SFClanRole sFClanRole : enumSet) {
            if (sFClanRole == SFClanRole.NONE) continue;
            arrayList.add(sFClanRole);
        }
        if (arrayList.isEmpty()) {
            return nfb.cgoo.fjh();
        }
        if (!bl && arrayList.size() > 2) {
            return arrayList.size() + " " + nfb.cgow.fjh();
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < arrayList.size(); ++i) {
            if (i > 0) {
                stringBuilder.append(bl ? " | " : "/");
            }
            stringBuilder.append(((SFClanRole)((Object)arrayList.get(i))).displayName());
        }
        return stringBuilder.toString();
    }

    private int aaa(int n, int n2, jjm jjm2, SFClanAccessLevelType sFClanAccessLevelType) {
        Object object;
        Object object2;
        boolean bl;
        boolean bl2 = jjm2.kul() != null && this.cgdr.aumn != null && jjm2.kul().getObjectSpaceGUID() == this.cgdr.aumn.getObjectSpaceGUID();
        boolean bl3 = this.fyj.contains((Object)SFClanRole.DIRECTOR);
        boolean bl4 = bl3 && (sFClanAccessLevelType.ordinal() < this.auog.ordinal() || this.auog == SFClanAccessLevelType.SupremeGeneral);
        boolean bl5 = bl = this.auog.canChangeRank() && sFClanAccessLevelType.ordinal() < this.auog.ordinal();
        if (!bl2) {
            object2 = new lfp((kbr)this.cgdq, "roster send message", new SFPoint(14, n), new SFSize(n2 - 28, 28), SFControlButton$Mode.Click, this.cgdq.awyx, nfb.cgph.fjh());
            this.cfxx.aal((SFComponent)object2);
            object = jjm2.euy();
            ((SFControlButton)object2).pti().aaa(true, new qng(this, (String)object));
            n += 34;
        }
        if (bl2) {
            boolean bl6 = this.cgdr.wfi();
            if (bl6) {
                long l = (this.cgdr.wfj() + 999L) / 1000L;
                String string = String.format("%d:%02d", l / 60L, l % 60L);
                object = nfb.cliq.aad(new nly(string)).fjh();
            } else {
                object = nfb.cgpg.fjh();
            }
            lfp lfp2 = new lfp((kbr)this.cgdq, "roster leave", new SFPoint(14, n), new SFSize(n2 - 28, 28), SFControlButton$Mode.Click, this.cgdq.awyx, (String)object);
            lfp2.bga(bl6);
            this.cfxx.aal(lfp2);
            lfp2.pti().aaa(true, new qnh(this));
            return n + 34;
        }
        if (bl) {
            n = this.aab(n, n2, jjm2, sFClanAccessLevelType);
        }
        if (bl3) {
            object2 = jjm2.kul();
            object = new lfp((kbr)this.cgdq, "roster manage roles", new SFPoint(14, n), new SFSize(n2 - 28, 28), SFControlButton$Mode.Click, this.cgdq.awyx, nfb.cgpe.fjh());
            this.cfxx.aal((SFComponent)object);
            ((SFControlButton)object).pti().aaa(true, new qni(this, (SFGUID)object2));
            n += 34;
        }
        if (bl4) {
            object2 = new kvo((kbr)this.cgdq, "background sprite", new SFPoint(10, n += 6), new SFSize(n2 - 20, 1), this.cgdq.annr.awhl);
            this.cfxx.aal((SFComponent)object2);
            ((kuo)object2).abw(sjj.cwbu);
            object = jjm2.kul();
            String string = jjm2.euy();
            lfp lfp3 = new lfp((kbr)this.cgdq, "roster kick", new SFPoint(14, n += 10), new SFSize(n2 - 28, 28), SFControlButton$Mode.Click, this.cgdq.awyx, nfb.bsae.fjh());
            this.cfxx.aal(lfp3);
            lfp3.pti().aaa(true, new qnj(this, (SFGUID)object, string));
            lfp lfp4 = new lfp((kbr)this.cgdq, "roster ban", new SFPoint(14, n += 32), new SFSize(n2 - 28, 28), SFControlButton$Mode.Click, this.cgdq.awyx, nfb.bsaf.fjh());
            this.cfxx.aal(lfp4);
            lfp4.pti().aaa(true, new qnk(this, (SFGUID)object, string));
            n += 32;
        }
        return n;
    }

    private int alc(int n, int n2) {
        if (!this.fyj.contains((Object)SFClanRole.PERSONNEL_NOTES)) {
            return n;
        }
        kvo kvo2 = new kvo((kbr)this.cgdq, "background sprite", new SFPoint(10, n += 6), new SFSize(n2 - 20, 1), this.cgdq.annr.awhl);
        this.cfxx.aal(kvo2);
        kvo2.abw(sjj.cwbu);
        n += 10;
        n = this.aac(n, n2, nfb.cgpk);
        if (!this.cgej.containsKey(this.cfze)) {
            SFComponentText sFComponentText = new SFComponentText(this.cgdq, "text", new SFPoint(10, n), new SFSize(n2 - 20, 20), this.cgew, nfb.cgpi.fjh());
            this.cfxx.aal(sFComponentText);
            return n + 24;
        }
        String string = (String)this.cgej.get(this.cfze);
        int n3 = 140;
        this.cgel = new let(this.cgdq, "roster note edit", new SFPoint(10, n), new SFSize(n2 - 20, n3), this.cgdq.axah, 1000);
        this.cgel.pvj().bao(string != null ? string : "");
        this.cfxx.aal(this.cgel);
        this.cgem = new lfp((kbr)this.cgdq, "roster note save", new SFPoint(14, n += n3 + 10), new SFSize(n2 - 28, 28), SFControlButton$Mode.Click, this.cgdq.awyx, nfb.cgpj.fjh());
        this.cfxx.aal(this.cgem);
        this.cgem.pti().aaa(true, this.cgfk);
        return n += 34;
    }

    private int aab(int n, int n2, jjm jjm2, SFClanAccessLevelType sFClanAccessLevelType) {
        lfp lfp2 = new lfp((kbr)this.cgdq, "roster change rank", new SFPoint(14, n), new SFSize(n2 - 28, 28), SFControlButton$Mode.Click, this.cgdq.awyx, nfb.cgpd.fjh());
        this.cfxx.aal(lfp2);
        lfp2.pti().aaa(true, new qnl(this, jjm2));
        return n + 34;
    }

    public void aab(jjm jjm2) {
        if (this.cgfq != null) {
            this.cgfq.ous();
            this.cgfq = null;
            return;
        }
        int n = this.cfxx.ovt();
        int n2 = 110;
        int n3 = Math.max(20, n - 20 - 100);
        this.cgfq = new ldc(this.cgdq, "roster rank dropdown", new SFPoint(n2, this.cgfr), new SFSize(n3, 22), this.cgdq.axcm, this.cgdq.axci, n3, new qnm(this, jjm2));
        for (SFClanAccessLevelType sFClanAccessLevelType : SFClanAccessLevelType.values()) {
            if (sFClanAccessLevelType.equals((Object)SFClanAccessLevelType.NoMember) || sFClanAccessLevelType.ordinal() >= this.auog.ordinal() && !this.auog.equals((Object)SFClanAccessLevelType.SupremeGeneral)) continue;
            this.cgfq.bbll.bef(sFClanAccessLevelType.getAccessLevelNameUtterance().fjh());
        }
        this.cgfq.bbks.dem(this.cgfq.bbll.bee(SFClanAccessLevelType.getValueByOrdinal(jjm2.nyi()).getAccessLevelName()));
        this.cfxx.aal(this.cgfq);
    }

    public void aac(jjm jjm2) {
        if (this.cgfq == null) {
            return;
        }
        int n = this.cgfq.bbks.pca();
        if (n <= 0) {
            return;
        }
        String string = this.cgfq.bbll.diy(n);
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getAccessFromName(string);
        this.cgfq.ous();
        this.cgfq = null;
        if (sFClanAccessLevelType.ordinal() == jjm2.nyi()) {
            return;
        }
        if (sFClanAccessLevelType.equals((Object)SFClanAccessLevelType.SupremeGeneral)) {
            kdw[] kdwArray;
            if (!this.auog.equals((Object)SFClanAccessLevelType.SupremeGeneral)) {
                return;
            }
            SFGUID sFGUID = jjm2.kul();
            int n2 = jjm2.nyi();
            int n3 = sFClanAccessLevelType.ordinal();
            nly nly2 = new nly(jjm2.euy());
            kdwArray = new kdw[]{this.cgdq.aaa(nfb.bsal.fjh(), nfb.bsam.aad(nly2).fjh(), new kuw[]{cger, cges}, null, cger, cges, new qnn(this, kdwArray, sFGUID, n2, n3))};
            return;
        }
        this.cgdr.aaa(new SFGUID[]{jjm2.kul()}, new int[]{jjm2.nyi()}, new int[]{sFClanAccessLevelType.ordinal()});
    }

    public void vdj() {
        kdw[] kdwArray;
        String string = nfb.cgpg.fjh();
        String string2 = nfb.cgqu.fjh();
        kdwArray = new kdw[]{this.cgdq.aaa(string, string2, new kuw[]{cger, cges}, null, cger, cges, new qno(this, kdwArray))};
    }

    public void aae(SFGUID sFGUID, String string, boolean bl) {
        kdw[] kdwArray;
        if (!this.fyj.contains((Object)SFClanRole.DIRECTOR)) {
            return;
        }
        int n = (int)Math.round(15.0);
        nly nly2 = new nly(string);
        nly nly3 = new nly(Integer.toString(n));
        String string2 = (bl ? nfb.bsaf : nfb.bsae).fjh();
        String string3 = (bl ? nfb.bsar : nfb.bsap).aad(nly2, nly3).fjh();
        kdwArray = new kdw[]{this.cgdq.aaa(string2, string3, new kuw[]{cger, cges}, null, cger, cges, new qnq(this, kdwArray, sFGUID, bl))};
    }

    public void abv(SFGUID sFGUID, boolean bl) {
        if (!this.fyj.contains((Object)SFClanRole.DIRECTOR)) {
            return;
        }
        fax fax2 = (fax)this.cgdr.chs(13836);
        fax2.bfa(this.cgdr.oam().ehf());
        fax2.aal(this.cgdq.bcbv.bcan);
        fax2.cle((bl ? SFClanMemberOperations.MemberBan : SFClanMemberOperations.MemberKick).ordinal());
        fax2.aru(sFGUID);
        fax2.bgq(this.cgdr.eyp());
        fax2.cld(this.auog.ordinal());
        this.cgdr.abz(fax2);
    }
}

