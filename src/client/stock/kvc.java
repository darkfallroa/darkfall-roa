// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kvc
extends kgd {
    private static final int cgje = 41;
    private static final int cgjf = 30;
    private static final int cgjg = 180;
    private static final int cgjh = 20;
    private static final int cgji = 250;
    private static final int cgjj = 16;
    private static final int cgjk = 22;
    private static final int cgjl = 50;
    private static final int cgjm = 28;
    private final ndq baiv = new kvd(this);
    private final ndk axwi = new kve(this);
    final Map cgjn = new EnumMap(SFClanAccessLevelType.class);
    private final ndq cgjo = new kvf(this);
    final SFGuiDarkfall anzq;
    private boolean aznu;
    private boolean aznv;
    private List cgeh = new ArrayList();
    private final Map cgjp = new HashMap();
    private final Map cgjq = new HashMap();
    private final Map baix = new HashMap();
    private SFGUID cfze;
    private SFGUID cgjr;
    private kkc azas;
    private lfp azev;
    private SFComponentText cgjs;
    private lev atif;
    laz atig;
    private final List cgjt = new ArrayList();
    final kwy cgju = new kxa(new kbp("Arial", 9, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private SFComponentText cgjv;
    private SFComponentText cgig;
    private lev cgih;
    private laz cgii;
    private lfp cgim;
    private final kwy cgjw;
    private final kwy cgjx;
    private final kwy cgjy;
    private final kwy cgjz;
    private final kwy cgka;

    public kvc(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.anzq = sFGuiDarkfall;
        this.cgjw = new kwz(new kbp("Arial", 9, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.cgjx = new kxa(new kbp("Arial", 9, 800, false), sjj.cwcf, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.cgjy = new kxa(new kbp("Arial", 9, 800, false), sjj.cwch, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.cgjz = new kxa(new kbp("Arial", 9, 800, false), new SFColorRGBA(new Color(130, 170, 230)), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.cgka = new kxa(new kbp("Arial", 9, 800, false), sjj.cwcj, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        EnumSet enumSet = sFGuiDarkfall.mfz().aofz.obg();
        this.aznu = enumSet.contains((Object)SFClanRole.AUDITOR) || enumSet.contains((Object)SFClanRole.DIRECTOR);
        this.aznv = enumSet.contains((Object)SFClanRole.DIRECTOR);
        if (!this.aznu) {
            return;
        }
        this.abf(sFSize);
        this.abg(sFSize);
        this.abh(sFSize);
        this.abe(sFSize);
        sFGuiDarkfall.mfz().aofz.aaa(20, 0, "", SFClanRole.MEMBER);
        sFGuiDarkfall.mfz().aofz.vca();
    }

    private void abf(SFSize sFSize) {
        this.azas = new kkc(this.anzq, "", SFPoint.ZERO, new SFSize(sFSize.W, 41), nfb.cgqs);
        this.aal(this.azas);
        if (this.aznv) {
            this.azev = new lfp((kbr)this.anzq, "roles button", new SFPoint(sFSize.W - 110, 5), new SFSize(100, 30), SFControlButton$Mode.Click, this.anzq.awyx, nfb.brys.fjh());
            this.azas.aal(this.azev);
            this.azev.pti().aaa(true, new kvg(this));
            this.azev.bga(true);
        }
    }

    private void abg(SFSize sFSize) {
        this.cgjs = new SFComponentText(this.anzq, "text", new SFPoint(10, 45), new SFSize(sFSize.W - 20, 22), this.anzq.awvu, nfb.cgtq.fjh());
        this.aal(this.cgjs);
    }

    private void abh(SFSize sFSize) {
        int n = 71;
        this.atif = new lev(this.anzq, "member list viewport", new SFPoint(0, n), new SFSize(180, sFSize.H - n), this.anzq.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.aal(this.atif);
        this.atig = new laz(this.anzq, "member list workspace", new SFPoint(1, 1), new SFSize(0, 0), this.anzq.axac);
        this.atif.pvk().ouf().aaa(this.atig);
    }

    private void abe(SFSize sFSize) {
        int n = 200;
        int n2 = 71;
        this.cgjv = new SFComponentText(this.anzq, "text", new SFPoint(n, n2), new SFSize(sFSize.W - n - 10, 26), this.anzq.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true), "");
        this.aal(this.cgjv);
        this.cgig = new SFComponentText(this.anzq, "text", new SFPoint(n, n2 + 28), new SFSize(sFSize.W - n - 10, 20), this.anzq.awvu, "");
        this.aal(this.cgig);
        int n3 = n;
        n3 = this.aaa(n3, n2 + 50, nfb.cgtr.fjh(), this.cgjy, 150);
        n3 = this.aaa(n3, n2 + 50, nfb.cgts.fjh(), this.cgjz, 170);
        this.aaa(n3, n2 + 50, nfb.cgtt.fjh(), this.cgka, 120);
        this.cgih = new lev(this.anzq, "role detail viewport", new SFPoint(n, n2 + 78), new SFSize(sFSize.W - n - 10, sFSize.H - (n2 + 78) - 50), this.anzq.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.aal(this.cgih);
        this.cgii = new laz(this.anzq, "role detail workspace", new SFPoint(1, 1), new SFSize(0, 0), this.anzq.axac);
        this.cgih.pvk().ouf().aaa(this.cgii);
        int n4 = sFSize.H - 50 + 10;
        this.cgim = new lfp((kbr)this.anzq, "role management reset", new SFPoint(sFSize.W - 90, n4 - 3), new SFSize(80, 30), SFControlButton$Mode.Click, this.anzq.awyx, nfb.cgtm.fjh());
        this.aal(this.cgim);
        this.cgim.pti().aaa(true, new kvh(this));
        if (!this.aznv) {
            this.cgim.bga(true);
        }
    }

    private int aaa(int n, int n2, String string, kwy kwy2, int n3) {
        SFComponentText sFComponentText = new SFComponentText(this.anzq, "text", new SFPoint(n, n2), new SFSize(n3, 24), kwy2, string);
        this.aal(sFComponentText);
        return n + n3 + 20;
    }

    void ahy(List list) {
        this.cgeh = list;
        for (jjm jjm2 : list) {
            EnumSet enumSet = jjm2.ayk() == null ? EnumSet.noneOf(SFClanRole.class) : jjm2.ayk();
            this.cgjp.put(jjm2.kul(), enumSet);
            this.cgjq.put(jjm2.kul(), EnumSet.copyOf(enumSet));
        }
        this.baix.clear();
        if (this.azev != null) {
            this.azev.bga(true);
        }
        this.vdu();
        if (this.cgjr != null) {
            SFGUID sFGUID = this.cgjr;
            this.cgjr = null;
            this.bql(this.bqk(sFGUID) != null ? sFGUID : (list.isEmpty() ? null : ((jjm)list.get(0)).kul()));
        } else if (this.cfze == null && !list.isEmpty()) {
            this.bql(((jjm)list.get(0)).kul());
        } else if (this.cfze != null && this.bqk(this.cfze) == null) {
            this.bql(list.isEmpty() ? null : ((jjm)list.get(0)).kul());
        } else {
            this.vdp();
        }
    }

    public void bqj(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        if (this.bqk(sFGUID) != null) {
            this.bql(sFGUID);
            return;
        }
        this.cgjr = sFGUID;
        if (this.azas != null) {
            this.azas.setText("");
        }
        this.anzq.mfz().aofz.aaa(20, 0, "", SFClanRole.MEMBER);
    }

    private void vdu() {
        for (qom qom2 : this.cgjt) {
            qom2.bew(true);
        }
        int n = 0;
        for (int i = 0; i < this.cgeh.size(); ++i) {
            qom qom3;
            jjm jjm2 = (jjm)this.cgeh.get(i);
            if (this.cgjt.size() > i) {
                qom3 = (qom)this.cgjt.get(i);
            } else {
                qom3 = new qom(this, i);
                this.cgjt.add(qom3);
            }
            qom3.cgav = jjm2.kul();
            qom3.ddv(n);
            qom3.cgkf.bdx(jjm2.euy());
            qom3.aap(jjm2.kul().equals(this.cfze));
            qom3.bew(false);
            n += 28;
        }
        this.atig.ddx(n + 10);
        this.atig.ddw(176);
    }

    private jjm bqk(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        for (jjm jjm2 : this.cgeh) {
            if (!sFGUID.equals(jjm2.kul())) continue;
            return jjm2;
        }
        return null;
    }

    void bql(SFGUID sFGUID) {
        this.cfze = sFGUID;
        this.vdu();
        this.vdp();
    }

    void vdp() {
        Object object2;
        for (Object object2 : new ArrayList(this.cgii.oxp())) {
            object2.ous();
        }
        jjm jjm2 = this.bqk(this.cfze);
        if (jjm2 == null) {
            this.cgjv.bdx("");
            this.cgig.bdx(this.cgeh.isEmpty() ? "" : nfb.cgqt.fjh());
            return;
        }
        object2 = this.anzq.mfz().aofz.obf();
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(jjm2.nyi());
        this.cgjv.bdx(jjm2.euy() + " - " + sFClanAccessLevelType.getAccessLevelName());
        EnumSet<SFClanRole> enumSet = (EnumSet<SFClanRole>)this.cgjq.get(this.cfze);
        if (enumSet == null) {
            enumSet = EnumSet.noneOf(SFClanRole.class);
        }
        EnumSet enumSet2 = this.cgjn.containsKey((Object)sFClanAccessLevelType) ? (EnumSet)this.cgjn.get((Object)sFClanAccessLevelType) : SFClanRole.getDefaultAccess(sFClanAccessLevelType);
        boolean bl = enumSet.contains((Object)SFClanRole.DIRECTOR);
        boolean bl2 = SFClanAccessLevelType.SupremeGeneral.equals(object2);
        boolean bl3 = SFClanAccessLevelType.SupremeGeneral.equals((Object)sFClanAccessLevelType);
        boolean bl4 = this.aznv && (!bl || bl2 && !bl3);
        this.cgig.bdx(bl4 ? nfb.cgsz.fjh() : nfb.cgto.fjh());
        int n = this.cgih.ovt();
        int n2 = Math.max(1, (n + 16) / 266);
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        for (qmo qmo2 : qmn.cfxc) {
            int n6 = 30 + qmo2.cfxe.length * 22 + 10;
            int n7 = n3 * 266;
            this.aaa(qmo2, n7, n4, n6, enumSet, enumSet2, bl, bl4);
            n5 = Math.max(n5, n6);
            if (++n3 < n2) continue;
            n3 = 0;
            n4 += n5 + 16;
            n5 = 0;
        }
        this.cgii.ddw(Math.max(n, n2 * 266 - 16));
        this.cgii.ddx(n4 + n5 + 10);
        if (this.cgim != null) {
            this.cgim.bga(!this.aznv || !this.baix.containsKey(this.cfze));
        }
    }

    private void aaa(qmo qmo2, int n, int n2, int n3, EnumSet enumSet, EnumSet enumSet2, boolean bl, boolean bl2) {
        kvo kvo2 = new kvo((kbr)this.anzq, "background sprite", new SFPoint(n, n2), new SFSize(250, n3), this.anzq.annr.awhl);
        this.cgii.aal(kvo2);
        kvo2.abw(sjj.cwbv);
        SFComponentText sFComponentText = new SFComponentText(this.anzq, "text", new SFPoint(n + 8, n2 + 4), new SFSize(234, 22), this.cgjw, qmo2.cfxd.fjh());
        this.cgii.aal(sFComponentText);
        int n4 = n2 + 28;
        for (SFClanRole sFClanRole : qmo2.cfxe) {
            nlg nlg2;
            kwy kwy2;
            boolean bl3 = SFClanRole.isLockedRole(sFClanRole);
            boolean bl4 = bl3 || bl || enumSet.contains((Object)sFClanRole);
            lez lez2 = new lez((kbr)this.anzq, "ck", new SFPoint(n + 10, n4 + 2), new SFSize(16, 16), this.anzq.awyt, sFClanRole.name());
            this.cgii.aal(lez2);
            lez2.bgn(bl4);
            lez2.bga(!bl2 || bl3);
            if (!bl3) {
                lez2.pti().aaa(true, new qol(this, sFClanRole));
            }
            if (!bl2 || bl3) {
                kwy2 = this.cgjx;
                nlg2 = bl4 ? nfb.cgtr : nfb.cgtt;
            } else if (!bl4) {
                kwy2 = this.cgka;
                nlg2 = nfb.cgtt;
            } else if (enumSet2 != null && enumSet2.contains((Object)sFClanRole)) {
                kwy2 = this.cgjy;
                nlg2 = nfb.cgtr;
            } else {
                kwy2 = this.cgjz;
                nlg2 = nfb.cgts;
            }
            String string = "[" + nlg2.fjh() + "] " + sFClanRole.getDescription();
            if (bl3) {
                string = string + " " + nfb.cxwu.fjh();
            }
            kyv kyv2 = new kyv(this.anzq, "text", new SFPoint(n + 32, n4), new SFSize(208, 22), kwy2, sFClanRole.displayName(), string, this.anzq.axba);
            this.cgii.aal(kyv2);
            n4 += 22;
        }
    }

    void aac(SFClanRole sFClanRole) {
        if (this.cfze == null || SFClanRole.isLockedRole(sFClanRole)) {
            return;
        }
        EnumSet enumSet = (EnumSet)this.cgjq.get(this.cfze);
        boolean bl = !enumSet.contains((Object)sFClanRole);
        enumSet = SFClanRole.applyRoleDependencies(enumSet, sFClanRole, bl);
        this.cgjq.put(this.cfze, enumSet);
        this.baix.put(this.cfze, EnumSet.copyOf(enumSet));
        if (this.azev != null) {
            this.azev.bga(false);
        }
        this.vdp();
    }

    void vdv() {
        if (this.cfze == null || !this.aznv) {
            return;
        }
        EnumSet enumSet = (EnumSet)this.cgjp.get(this.cfze);
        this.cgjq.put(this.cfze, enumSet == null ? EnumSet.noneOf(SFClanRole.class) : EnumSet.copyOf(enumSet));
        this.baix.remove(this.cfze);
        if (this.azev != null) {
            this.azev.bga(this.baix.isEmpty());
        }
        this.vdp();
    }

    void vdw() {
        if (this.baix.isEmpty()) {
            return;
        }
        this.anzq.mfz().aofz.aaw(this.baix);
        this.baix.clear();
        if (this.azev != null) {
            this.azev.bga(true);
        }
    }

    void nuh() {
        String string = this.azas.getText();
        this.anzq.mfz().aofz.aaa(20, 0, string, SFClanRole.MEMBER);
    }

    @Override
    public void lzw() {
        super.lzw();
        if (!this.aznu) {
            return;
        }
        SFSize sFSize = this.anzq.anrq.mfl().ovl();
        sFSize = sFSize.aav(this.anzq.anoz.aorp.axdw.axud.piq());
        SFSize sFSize2 = new SFSize(sFSize.W, sFSize.H - 34 - 48);
        if (this.azas != null) {
            this.azas.ddw(sFSize2.W);
        }
        if (this.azev != null) {
            this.azev.ddu(sFSize2.W - 110);
        }
        if (this.cgjs != null) {
            this.cgjs.ddw(sFSize2.W - 20);
        }
        int n = 71;
        if (this.atif != null) {
            this.atif.aak(new SFSize(180, sFSize2.H - n));
        }
        int n2 = 200;
        int n3 = sFSize2.W - n2 - 10;
        if (this.cgjv != null) {
            this.cgjv.ddw(n3);
        }
        if (this.cgig != null) {
            this.cgig.ddw(n3);
        }
        if (this.cgih != null) {
            this.cgih.aak(new SFSize(n3, sFSize2.H - (n + 78) - 50));
        }
        int n4 = sFSize2.H - 50 + 10;
        if (this.cgim != null) {
            this.cgim.ahl(sFSize2.W - 90, n4 - 3);
        }
        this.vdp();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        this.bal(false);
        super.cne();
    }

    private void bal(boolean bl) {
        this.anzq.mfz().aofz.oed().aaa(bl, this.baiv);
        this.anzq.mfz().aofz.vbz().aaa(bl, this.cgjo);
        if (this.azas != null) {
            this.azas.pen().aaa(bl, this.axwi);
        }
    }
}

