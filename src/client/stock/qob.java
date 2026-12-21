// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qob
extends kgd {
    private static final int cghn = 150;
    private static final int cgho = 20;
    private static final int cghp = 250;
    private static final int cghq = 16;
    private static final int cghr = 22;
    private static final int cghs = 50;
    private static final qmo[] cght = qmn.cfxc;
    private final ndq cghu = new qoc(this);
    private final SFGuiDarkfall cghv;
    private boolean cghw;
    private SFClanAccessLevelType cghx;
    private final ndk cghy = new qod(this);
    final List cghz = new ArrayList();
    final Map cgia = new EnumMap(SFClanAccessLevelType.class);
    final Map cgib = new EnumMap(SFClanAccessLevelType.class);
    final Map cgic = new EnumMap(SFClanAccessLevelType.class);
    SFClanAccessLevelType cgid;
    private final Map cgie = new EnumMap(SFClanAccessLevelType.class);
    private SFComponentText cgif;
    private SFComponentText cgig;
    private lev cgih;
    private laz cgii;
    private SFComponentText cgij;
    private lfp cgik;
    private lfp cgil;
    private lfp cgim;
    private lfp cgin;
    private ldc cgio;
    private final kwy cgip;
    private final kwy cgiq;
    private final kwy cgir;

    void vdl() {
        SFClanAccessLevelType sFClanAccessLevelType = this.cghv.mfz().aofz.obf();
        if (sFClanAccessLevelType == this.cghx) {
            return;
        }
        this.cghx = sFClanAccessLevelType;
        if (this.cgid != null) {
            this.vdp();
        }
    }

    public qob(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.cghv = sFGuiDarkfall;
        this.cgip = new kwz(new kbp("Arial", 9, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true);
        this.cgiq = new kxa(new kbp("Arial", 9, 800, false), sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        this.cgir = new kxa(new kbp("Arial", 9, 800, false), sjj.cwcf, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
        EnumSet enumSet = sFGuiDarkfall.mfz().aofz.obg();
        this.cghw = enumSet.contains((Object)SFClanRole.DIRECTOR);
        this.cghx = sFGuiDarkfall.mfz().aofz.obf();
        if (!this.cghw) {
            return;
        }
        for (SFClanAccessLevelType sFClanAccessLevelType : SFClanAccessLevelType.Values) {
            if (sFClanAccessLevelType == SFClanAccessLevelType.NoMember || sFClanAccessLevelType == SFClanAccessLevelType.Recruit) continue;
            this.cghz.add(sFClanAccessLevelType);
        }
        Collections.reverse(this.cghz);
        this.vdm();
        this.abe(sFSize);
        sFGuiDarkfall.mfz().aofz.vca();
    }

    private void vdm() {
        int n = 5;
        for (SFClanAccessLevelType sFClanAccessLevelType : this.cghz) {
            lfp lfp2 = new lfp((kbr)this.cghv, "rank " + sFClanAccessLevelType.name(), new SFPoint(0, n), new SFSize(150, 28), SFControlButton$Mode.Click, this.cghv.awyx, sFClanAccessLevelType.getAccessLevelNameUtterance().fjh());
            this.aal(lfp2);
            lfp2.pti().aaa(true, new qoe(this, sFClanAccessLevelType));
            this.cgie.put(sFClanAccessLevelType, lfp2);
            n += 32;
        }
    }

    private void abe(SFSize sFSize) {
        int n = 170;
        this.cgif = new SFComponentText(this.cghv, "text", new SFPoint(n, 5), new SFSize(sFSize.W - n - 10, 26), this.cghv.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, true), "");
        this.aal(this.cgif);
        this.cgig = new SFComponentText(this.cghv, "text", new SFPoint(n, 33), new SFSize(sFSize.W - n - 10, 20), this.cghv.awvu, "");
        this.aal(this.cgig);
        this.cgih = new lev(this.cghv, "rank detail viewport", new SFPoint(n, 62), new SFSize(sFSize.W - n - 10, sFSize.H - 62 - 50), this.cghv.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.aal(this.cgih);
        this.cgii = new laz(this.cghv, "rank detail workspace", new SFPoint(1, 1), new SFSize(0, 0), this.cghv.axac);
        this.cgih.pvk().ouf().aaa(this.cgii);
        int n2 = sFSize.H - 50 + 10;
        this.cgij = new SFComponentText(this.cghv, "text", new SFPoint(n, n2), new SFSize(220, 24), this.cghv.awvu, "");
        this.aal(this.cgij);
        this.cgik = new lfp((kbr)this.cghv, "rank defaults copy from", new SFPoint(sFSize.W - 470, n2 - 3), new SFSize(110, 30), SFControlButton$Mode.Click, this.cghv.awyx, nfb.cgtk.fjh());
        this.aal(this.cgik);
        this.cgik.pti().aaa(true, new qof(this));
        this.cgil = new lfp((kbr)this.cghv, "rank defaults clear all", new SFPoint(sFSize.W - 350, n2 - 3), new SFSize(90, 30), SFControlButton$Mode.Click, this.cghv.awyx, nfb.cgtl.fjh());
        this.aal(this.cgil);
        this.cgil.pti().aaa(true, new qog(this));
        this.cgim = new lfp((kbr)this.cghv, "rank defaults reset", new SFPoint(sFSize.W - 250, n2 - 3), new SFSize(80, 30), SFControlButton$Mode.Click, this.cghv.awyx, nfb.cgtm.fjh());
        this.aal(this.cgim);
        this.cgim.pti().aaa(true, new qoh(this));
        this.cgin = new lfp((kbr)this.cghv, "rank defaults save", new SFPoint(sFSize.W - 160, n2 - 3), new SFSize(150, 30), SFControlButton$Mode.Click, this.cghv.awyx, nfb.cgtn.fjh());
        this.aal(this.cgin);
        this.cgin.pti().aaa(true, new qoi(this));
        this.cgin.bga(true);
        if (!this.vdo()) {
            this.cgik.bga(true);
            this.cgil.bga(true);
            this.cgim.bga(true);
        }
    }

    void aad(SFClanAccessLevelType sFClanAccessLevelType) {
        this.cgid = sFClanAccessLevelType;
        for (Map.Entry entry : this.cgie.entrySet()) {
            ((lfp)entry.getValue()).bga(entry.getKey() == sFClanAccessLevelType);
        }
        this.vds();
        this.vdp();
    }

    private boolean vdn() {
        if (this.cgid == null || this.cghx == null) {
            return false;
        }
        if (this.cgid == SFClanAccessLevelType.General || this.cgid == SFClanAccessLevelType.SupremeGeneral) {
            return false;
        }
        return this.cghx.ordinal() > this.cgid.ordinal();
    }

    private boolean vdo() {
        for (SFClanAccessLevelType sFClanAccessLevelType : this.cghz) {
            if (sFClanAccessLevelType == SFClanAccessLevelType.General || sFClanAccessLevelType == SFClanAccessLevelType.SupremeGeneral || this.cghx == null || this.cghx.ordinal() <= sFClanAccessLevelType.ordinal()) continue;
            return true;
        }
        return false;
    }

    void vdp() {
        EnumSet<SFClanRole> enumSet;
        boolean bl;
        if (this.cgid == null || this.cgii == null) {
            return;
        }
        for (SFComponent sFComponent : new ArrayList(this.cgii.oxp())) {
            sFComponent.ous();
        }
        this.cgif.bdx(this.cgid.getAccessLevelNameUtterance().fjh());
        boolean bl2 = this.vdn();
        boolean bl3 = bl = this.cgid == SFClanAccessLevelType.General || this.cgid == SFClanAccessLevelType.SupremeGeneral;
        this.cgig.bdx(bl2 ? nfb.cgsz.fjh() : (bl ? nfb.cgto.fjh() : nfb.cgtp.fjh()));
        if (this.cgik != null) {
            this.cgik.bga(!bl2);
        }
        if (this.cgil != null) {
            this.cgil.bga(!bl2);
        }
        if (this.cgim != null) {
            this.cgim.bga(!bl2);
        }
        if ((enumSet = (EnumSet<SFClanRole>)this.cgib.get((Object)this.cgid)) == null) {
            enumSet = EnumSet.noneOf(SFClanRole.class);
        }
        int n = this.cgih.ovt();
        int n2 = Math.max(1, (n + 16) / 266);
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        for (qmo qmo2 : cght) {
            int n6 = 30 + qmo2.cfxe.length * 22 + 10;
            int n7 = n3 * 266;
            this.aaa(qmo2, n7, n4, n6, enumSet, bl2);
            n5 = Math.max(n5, n6);
            if (++n3 < n2) continue;
            n3 = 0;
            n4 += n5 + 16;
            n5 = 0;
        }
        this.cgii.ddw(Math.max(n, n2 * 266 - 16));
        this.cgii.ddx(n4 + n5 + 10);
        this.cgij.bdx(enumSet.size() + " " + nfb.cgtj.fjh());
        this.cgin.bga(this.cgic.isEmpty() || !bl2);
    }

    private void aaa(qmo qmo2, int n, int n2, int n3, EnumSet enumSet, boolean bl) {
        kvo kvo2 = new kvo((kbr)this.cghv, "background sprite", new SFPoint(n, n2), new SFSize(250, n3), this.cghv.annr.awhl);
        this.cgii.aal(kvo2);
        kvo2.abw(sjj.cwbv);
        SFComponentText sFComponentText = new SFComponentText(this.cghv, "text", new SFPoint(n + 8, n2 + 4), new SFSize(234, 22), this.cgip, qmo2.cfxd.fjh());
        this.cgii.aal(sFComponentText);
        int n4 = n2 + 28;
        for (SFClanRole sFClanRole : qmo2.cfxe) {
            boolean bl2 = SFClanRole.isLockedRole(sFClanRole);
            boolean bl3 = bl2 || enumSet.contains((Object)sFClanRole);
            lez lez2 = new lez((kbr)this.cghv, "ck", new SFPoint(n + 10, n4 + 2), new SFSize(16, 16), this.cghv.awyt, sFClanRole.name());
            this.cgii.aal(lez2);
            lez2.bgn(bl3);
            lez2.bga(!bl || bl2);
            if (!bl2) {
                lez2.pti().aaa(true, new qoj(this, sFClanRole));
            }
            Object object = sFClanRole.getDescription();
            if (bl2) {
                object = (String)object + " " + nfb.cxwu.fjh();
            }
            kyv kyv2 = new kyv(this.cghv, "text", new SFPoint(n + 32, n4), new SFSize(208, 22), bl && !bl2 ? this.cgiq : this.cgir, sFClanRole.displayName(), (String)object, this.cghv.axba);
            this.cgii.aal(kyv2);
            n4 += 22;
        }
    }

    void aac(SFClanRole sFClanRole) {
        if (!this.vdn() || SFClanRole.isLockedRole(sFClanRole)) {
            return;
        }
        EnumSet enumSet = (EnumSet)this.cgib.get((Object)this.cgid);
        boolean bl = !enumSet.contains((Object)sFClanRole);
        enumSet = SFClanRole.applyRoleDependencies(enumSet, sFClanRole, bl);
        this.cgib.put(this.cgid, enumSet);
        this.aae(this.cgid);
        this.vdp();
    }

    private void aae(SFClanAccessLevelType sFClanAccessLevelType) {
        this.cgic.put(sFClanAccessLevelType, EnumSet.copyOf((EnumSet)this.cgib.get((Object)sFClanAccessLevelType)));
        this.cgin.bga(false);
    }

    void tpf() {
        if (!this.vdn()) {
            return;
        }
        this.cgib.put(this.cgid, EnumSet.of(SFClanRole.MEMBER));
        this.aae(this.cgid);
        this.vdp();
    }

    void vdq() {
        if (!this.vdn()) {
            return;
        }
        EnumSet enumSet = (EnumSet)this.cgia.get((Object)this.cgid);
        this.cgib.put(this.cgid, enumSet == null ? EnumSet.noneOf(SFClanRole.class) : EnumSet.copyOf(enumSet));
        this.cgic.remove((Object)this.cgid);
        this.cgin.bga(this.cgic.isEmpty());
        this.vdp();
    }

    void vdr() {
        if (this.cgio != null) {
            this.vds();
            return;
        }
        if (!this.vdn()) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<SFClanAccessLevelType> arrayList2 = new ArrayList<SFClanAccessLevelType>();
        for (SFClanAccessLevelType object : this.cghz) {
            if (object == this.cgid) continue;
            arrayList.add(object.getAccessLevelName());
            arrayList2.add(object);
        }
        this.cgio = new ldc(this.cghv, "rank defaults copy from dropdown", new SFPoint(this.cgik.ovn(), this.cgik.ovo() - 5), new SFSize(110, 22), this.cghv.axcm, this.cghv.axci, 110, new qok(this, arrayList2));
        for (String string : arrayList) {
            this.cgio.bbll.bef(string);
        }
        this.aal(this.cgio);
    }

    private void vds() {
        if (this.cgio != null) {
            this.cgio.ous();
            this.cgio = null;
        }
    }

    void ahx(List list) {
        if (this.cgio == null) {
            return;
        }
        int n = this.cgio.bbks.pca();
        this.vds();
        if (n < 0 || n >= list.size()) {
            return;
        }
        SFClanAccessLevelType sFClanAccessLevelType = (SFClanAccessLevelType)((Object)list.get(n));
        EnumSet enumSet = (EnumSet)this.cgib.get((Object)sFClanAccessLevelType);
        this.cgib.put(this.cgid, enumSet == null ? EnumSet.noneOf(SFClanRole.class) : EnumSet.copyOf(enumSet));
        this.aae(this.cgid);
        this.vdp();
    }

    void vdt() {
        if (this.cgic.isEmpty()) {
            return;
        }
        this.cghv.mfz().aofz.abt(this.cgic);
        this.cgic.clear();
        this.cgin.bga(true);
    }

    @Override
    public void lzw() {
        super.lzw();
        SFSize sFSize = this.cghv.anrq.mfl().ovl();
        sFSize = sFSize.aav(this.cghv.anoz.aorp.axdw.axud.piq());
        SFSize sFSize2 = new SFSize(sFSize.W, sFSize.H - 34 - 48);
        if (!this.cghw) {
            return;
        }
        int n = 170;
        int n2 = sFSize2.W - n - 10;
        if (this.cgif != null) {
            this.cgif.ddw(n2);
        }
        if (this.cgig != null) {
            this.cgig.ddw(n2);
        }
        if (this.cgih != null) {
            this.cgih.aak(new SFSize(n2, sFSize2.H - 62 - 50));
        }
        int n3 = sFSize2.H - 50 + 10;
        if (this.cgij != null) {
            this.cgij.ahl(n, n3);
        }
        if (this.cgik != null) {
            this.cgik.ahl(sFSize2.W - 470, n3 - 3);
        }
        if (this.cgil != null) {
            this.cgil.ahl(sFSize2.W - 350, n3 - 3);
        }
        if (this.cgim != null) {
            this.cgim.ahl(sFSize2.W - 250, n3 - 3);
        }
        if (this.cgin != null) {
            this.cgin.ahl(sFSize2.W - 160, n3 - 3);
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
        if (this.cghw) {
            this.cghv.mfz().aofz.vbz().aaa(bl, this.cghu);
        }
        this.cghv.mfz().aofz.oef().aaa(bl, this.cghy);
    }
}

