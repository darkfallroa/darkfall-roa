// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import spenefett.gui.darkfall.SFDocumentWeaponBarEntryOptions;
import spenefett.gui.darkfall.SFDocumentWeaponBarEntryOptions$PositionChoice;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.equipmentfilters.SFAutoEquipConfigFactory;
import spenefett.gui.darkfall.equipmentfilters.SFAutoEquipConfigFactory$Presets;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory$ItemListOperationType;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hnl
extends kpb {
    public static final int amae = 248;
    private static final SFSize amaf = new SFSize(64, 64);
    private static final int amag = 24;
    private static final int amah = 65;
    final SFGuiDarkfall amai;
    private final kpe amaj;
    jrc amak;
    private SFDocumentWeaponBarEntryOptions amal = null;
    private lfb alwu;
    private lfb alwv;
    private lfb alww;
    private lfb amam;
    private kvp aman;
    private SFComponent amao;
    private ldh amap;
    private SFComponent amaq;
    private ldh amar;
    private SFComponent amas;
    private ldh amat;
    private kvo amau = null;
    private kvo amav = null;
    private lez amaw;
    private jcy amax;
    ldc amay;
    private lfp amaz;
    ldc amba;
    private lfp ambb;
    kdw ambc;
    private final ndk ambd = new hnm(this);
    private final ndk ambe = new hns(this);
    private final ndk ambf = new hnt(this);
    private final ndk ambg = new hnu(this);
    private final ndk ambh = new hnv(this);
    private final ndk ambi = new hnw(this);
    private final ndk ambj = new hnx(this);
    private final ndk ambk = new hny(this);
    private final ndk ambl = new hnz(this);
    private final ndk ambm = new hnn(this);
    private ndk ambn = new hno(this);
    private ndk ambo = new hnp(this);
    private lev ambp;
    private laz ambq;
    private final List ambr = Arrays.asList(SFItemListSortAndFilterFactory$ItemListOperationType.FILTER_BY_WEAPON_TYPES, SFItemListSortAndFilterFactory$ItemListOperationType.SORT_AND_FILTER_BY_WEAPON_DAMAGE, SFItemListSortAndFilterFactory$ItemListOperationType.SORT_AND_FILTER_BY_WEAPON_SPEED, SFItemListSortAndFilterFactory$ItemListOperationType.SORT_AND_FILTER_BY_WEAPON_TYPES);
    static final kuw ambs = new kuw(nfb.bqla);
    static final kuw ambt = new kuw(nfb.bqlb);
    final ndk ambu = new hnr(this);

    public hnl(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFDocumentWeaponBarEntryOptions sFDocumentWeaponBarEntryOptions) {
        this(sFGuiDarkfall, string, sFPoint, new SFSize(sFGuiDarkfall.annr.anig, sFGuiDarkfall.annr.anih), sFGuiDarkfall.axau, sFDocumentWeaponBarEntryOptions);
    }

    @Override
    public void cne() {
        super.cne();
        if (this.ambc != null) {
            this.mbn();
        }
        this.bal(false);
    }

    public hnl(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kpe kpe2, SFDocumentWeaponBarEntryOptions sFDocumentWeaponBarEntryOptions) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, kpe2);
        this.amal = sFDocumentWeaponBarEntryOptions;
        this.amai = sFGuiDarkfall;
        this.amaj = kpe2;
    }

    private lfb aaa(String string, SFPoint sFPoint, npu npu2, nlg nlg2, kdu kdu2) {
        lfb lfb2 = new lfb(this.amai, null, sFPoint, new SFSize(this.amai.awys.bbse.btyc.W + this.amai.awys.bbsf + 150, 24), this.amai.awys, npu2, nlg2.fjh(), kdu2);
        this.aal(lfb2);
        return lfb2;
    }

    private lez aaa(String string, SFPoint sFPoint, nlg nlg2, kdu kdu2) {
        lez lez2 = new lez((kbr)this.amai, null, sFPoint, new SFSize(this.amai.awys.bbse.btyc.W + this.amai.awys.bbsf + 150, 24), this.amai.awys, nlg2.fjh(), kdu2);
        this.aal(lez2);
        return lez2;
    }

    private lez aaa(String string, SFPoint sFPoint, nlg nlg2) {
        lez lez2 = new lez((kbr)this.amai, null, sFPoint, new SFSize(this.amai.awys.bbse.btyc.W + this.amai.awys.bbsf + 150, 24), this.amai.awys, nlg2.fjh());
        this.aal(lez2);
        return lez2;
    }

    private lfb aaa(String string, SFPoint sFPoint, npu npu2, nlg nlg2) {
        return this.aaa(string, sFPoint, npu2, nlg2, null);
    }

    private ldh aab(String string, int n, int n2, int n3, nqk nqk2) {
        ldh ldh2 = new ldh(this.amai, null, new SFPoint(n, n2), new SFSize(n3, 24), this.amai.axcm, this.amai.axci, n3, nqk2);
        this.aal(ldh2);
        return ldh2;
    }

    private SFComponentText aaa(String string, int n, int n2, nlg nlg2) {
        SFComponentText sFComponentText = new SFComponentText(this.amai, null, new SFPoint(n, n2), new SFSize(65, 24), this.amai.awvu, nlg2.fjh());
        this.aal(sFComponentText);
        return sFComponentText;
    }

    public void aaa(jrc jrc2) {
        this.amak = jrc2;
        int n = hnl.amaf.H + 6;
        SFPoint sFPoint = new SFPoint(this.amaj.aznh.X, n);
        this.aab(jrc2);
        this.aaa("MEMBER_AUTO_PARRY", sFPoint, this.amal.mca(), nfb.brtt);
        this.alww = this.aaa("MEMBER_MOUNT_LEAN_AUTO_ATTACK", sFPoint.newAdded(0, 20), this.amal.mcd(), nfb.brtu);
        this.alwu = this.aaa("MEMBER_MOUNT_LEAN_LEFT", sFPoint.newAdded(150, 20), this.amal.mcb(), nfb.brtv);
        this.alwv = this.aaa("MEMBER_MOUNT_LEAN_RIGHT", sFPoint.newAdded(150, 40), this.amal.mcc(), nfb.brtw);
        this.alww.bga(!this.alwu.ptk() && !this.alwv.ptk());
        this.aaa("MEMBER_TRIGGER_HOTBAR_ENTRY", sFPoint.newAdded(0, 60), this.amal.meu(), nfb.brua);
        int n2 = 75;
        this.amao = this.aaa("MEMBER_HOTBAR_COLUMN_SELECTOR", sFPoint.X + 150, sFPoint.Y + 60, nfb.brub);
        this.amap = this.aab("MEMBER_HOTBAR_COLUMN_SELECTOR", sFPoint.X + 150 + 65, sFPoint.Y + 60, n2, this.amal.mew());
        this.amaq = this.aaa("MEMBER_HOTBAR_ROW_SELECTOR", sFPoint.X + 150, sFPoint.Y + 80, nfb.bruc);
        this.amar = this.aab("MEMBER_HOTBAR_ROW_SELECTOR", sFPoint.X + 150 + 65, sFPoint.Y + 80, n2, this.amal.mex());
        SFPoint sFPoint2 = sFPoint.newAdded(150, 100);
        this.amam = this.aaa("MEMBER_TRIGGER_HOTBAR_ITEM_ON_WEAPON_CHANGE", sFPoint2, this.amal.mev(), nfb.brud);
        this.aman = jdj.aaa(this.amai, sFPoint2.newAdded(this.amam.pqk() + 30, 4), new SFSize(14, 14), nfb.brud.fjh(), new String[]{nfb.bqvj.fjh()});
        this.aal(this.aman);
        this.amas = this.aaa("MEMBER_SWITCH_HOTBAR_COLUMN", sFPoint.X, sFPoint.Y + 120, nfb.brue);
        this.amas.ahm(((SFComponentText)this.amas).pqk(), this.amas.ovu());
        this.amat = this.aab("MEMBER_SWITCH_HOTBAR_COLUMN", sFPoint.X + 150, sFPoint.Y + 120, n2, this.amal.mey());
        this.amal.mca().bqe(jrc2.nyw());
        this.amal.mcb().bqe(jrc2.nyx());
        this.amal.mcc().bqe(jrc2.nyy());
        this.amal.mcd().bqe(jrc2.nyz());
        this.amal.meu().bqe(jrc2.opw());
        this.amal.mev().bqe(jrc2.opx());
        this.amal.mew().aaa(SFDocumentWeaponBarEntryOptions$PositionChoice.values()[jrc2.opy() + 1]);
        this.amal.mex().aaa(SFDocumentWeaponBarEntryOptions$PositionChoice.values()[jrc2.opz() + 1]);
        this.amal.mey().aaa(SFDocumentWeaponBarEntryOptions$PositionChoice.values()[jrc2.oqa() + 1]);
        this.amao.bew(!jrc2.opw());
        this.amap.bew(!jrc2.opw());
        this.amaq.bew(!jrc2.opw());
        this.amar.bew(!jrc2.opw());
        this.amam.bew(!jrc2.opw());
        this.aman.bew(!jrc2.opw());
        this.aac(jrc2);
        this.bal(true);
    }

    private void aab(jrc jrc2) {
        int n = 325;
        SFPoint sFPoint = new SFPoint(380, hnl.amaf.H + 6);
        this.amaw = this.aaa("AutoEquipConfig", sFPoint, nfb.bruf);
        this.amaw.bgn(jrc2 != null && jrc2.opn() != null && jrc2.opn().isEnabled());
        String[] stringArray = new String[]{nfb.brwf.fjh(), nfb.brug.fjh(), nfb.brwf.fjh(), nfb.bruh.fjh(), nfb.brwf.fjh(), nfb.brui.fjh(), nfb.brwf.fjh(), nfb.bruj.fjh(), nfb.brwf.fjh(), nfb.bruk.fjh()};
        this.aal(jdj.aaa(this.amai, sFPoint.newAdded(140, 5), nfb.bruf.fjh(), stringArray));
        sFPoint = sFPoint.newAdded(0, 24);
        this.amay = this.aad(sFPoint, n);
        this.aal(this.amay);
        this.amaz = new lfp((kbr)this.amai, null, sFPoint.newAdded(this.amay.ovt(), 0), new SFSize(125, 24), SFControlButton$Mode.Click, this.amai.axal, nfb.brul.fjh());
        this.aal(this.amaz);
        sFPoint = sFPoint.newAdded(0, this.amaz.ovu());
        this.ambp = new lev(this.amai, null, sFPoint, new SFSize(445, 180), this.amai.axad, IViewport$ScrollbarUsage.IfNeeded, IViewport$ScrollbarUsage.Always);
        this.ambq = new laz(this.amai, null, new SFPoint(1, 1), SFSize.btwg, this.amai.axac);
        this.ambp.pvk().ouf().aaa(this.ambq);
        this.amax = new jcy((SFGuiDarkfall)this.axfv, "ComponentAutoEquipConfig", SFPoint.ZERO, new SFSize(420, 1));
        if (jrc2.opn() != null) {
            this.amax.aaa(jrc2);
        }
        this.ambq.aak(this.amax.ovl());
        this.ambq.aal(this.amax);
        this.aal(this.ambp);
        sFPoint = sFPoint.newAdded(0, this.ambp.ovu());
        this.amba = this.aac(sFPoint, n);
        this.aal(this.amba);
        this.ambb = new lfp((kbr)this.amai, null, sFPoint.newAdded(this.amba.ovt(), 0), new SFSize(125, 24), SFControlButton$Mode.Click, this.amai.axal, nfb.brum.fjh());
        this.aal(this.ambb);
        sFPoint = sFPoint.newAdded(0, this.amba.ovu());
        this.bau(!this.amaw.ptk());
    }

    private void bau(boolean bl) {
        this.ambp.bew(bl);
        this.amay.bew(bl);
        this.amaz.bew(bl);
        this.amba.bew(bl);
        this.ambb.bew(bl);
    }

    private ldc aac(SFPoint sFPoint, int n) {
        ldc ldc2 = this.aae(sFPoint, n);
        for (SFAutoEquipConfigFactory$Presets sFAutoEquipConfigFactory$Presets : SFAutoEquipConfigFactory$Presets.values()) {
            ldc2.bbll.bef(sFAutoEquipConfigFactory$Presets.getLabel());
        }
        return ldc2;
    }

    private ldc aad(SFPoint sFPoint, int n) {
        ldc ldc2 = this.aae(sFPoint, n);
        for (SFItemListSortAndFilterFactory$ItemListOperationType sFItemListSortAndFilterFactory$ItemListOperationType : this.ambr) {
            ldc2.bbll.bef(sFItemListSortAndFilterFactory$ItemListOperationType.utterDisplayName());
        }
        return ldc2;
    }

    private ldc aae(SFPoint sFPoint, int n) {
        return new ldc(this.amai, null, sFPoint, new SFSize(n, 24), this.amai.axcm, this.amai.axci, n, new hnq(this));
    }

    void mbg() {
        jym jym2 = this.amai.ansh;
        if (jym2 != null) {
            jym2.imx();
        }
    }

    private void aac(jrc jrc2) {
        ArrayList arrayList;
        if (this.amau != null) {
            this.amau.ous();
            this.amau = null;
        }
        if (this.amav != null) {
            this.amav.ous();
            this.amav = null;
        }
        if ((arrayList = jrc2.nzo()).size() == 0) {
            return;
        }
        SFGuiItemClass sFGuiItemClass = (SFGuiItemClass)arrayList.get(0);
        this.amau = new kvo(this.axfv, null, SFPoint.ZERO, amaf, sFGuiItemClass.fja());
        this.amau.ahl(this.ovt() / 2 - hnl.amaf.W / 2, 2);
        if (jrc2.oqb() && arrayList.size() > 1) {
            SFGuiItemClass sFGuiItemClass2 = (SFGuiItemClass)arrayList.get(1);
            this.amav = new kvo(this.axfv, null, SFPoint.ZERO, amaf, sFGuiItemClass2.fja());
            this.amav.ahl(this.ovt() / 2 - hnl.amaf.W / 2, 2);
            this.aal(this.amav);
        }
        this.aal(this.amau);
    }

    public void bal(boolean bl) {
        assert (this.amal != null);
        this.amal.mca().sqw().aaa(bl, this.ambd);
        this.amal.mcb().sqw().aaa(bl, this.ambe);
        this.amal.mcc().sqw().aaa(bl, this.ambf);
        this.amal.mcd().sqw().aaa(bl, this.ambg);
        this.amal.meu().sqw().aaa(bl, this.ambh);
        this.amal.mew().sqw().aaa(bl, this.ambi);
        this.amal.mex().sqw().aaa(bl, this.ambj);
        this.amal.mey().sqw().aaa(bl, this.ambk);
        this.amal.mev().sqw().aaa(bl, this.ambl);
        this.amaw.pti().aaa(bl, this.ambm);
        this.amaz.pti().aaa(bl, this.ambn);
        this.ambb.pti().aaa(bl, this.ambo);
    }

    void mat() {
        boolean bl = this.amal.mca().sse();
        if (this.amak != null) {
            this.amak.bdx(bl);
            if (bl) {
                this.amak.bdz(false);
                this.amal.mcc().bqe(false);
                this.amak.bdy(false);
                this.amal.mcb().bqe(false);
                this.amak.bea(false);
                this.amal.mcd().bqe(false);
                this.amak.beq(false);
                this.amal.meu().bqe(false);
            }
        }
    }

    void mau() {
        boolean bl = this.amal.mcb().sse();
        boolean bl2 = this.amal.mcc().sse();
        this.alww.bga(!bl && !bl2);
        if (this.amak != null) {
            this.amak.bdy(bl);
            if (bl) {
                this.amak.bdx(false);
                this.amal.mca().bqe(false);
                this.amak.bdz(false);
                this.amal.mcc().bqe(false);
            }
        }
    }

    void mav() {
        boolean bl = this.amal.mcb().sse();
        boolean bl2 = this.amal.mcc().sse();
        this.alww.bga(!bl && !bl2);
        if (this.amak != null) {
            this.amak.bdz(bl2);
            if (bl2) {
                this.amak.bdx(false);
                this.amal.mca().bqe(false);
                this.amak.bdy(false);
                this.amal.mcb().bqe(false);
            }
        }
    }

    void maw() {
        boolean bl = this.amal.mcd().sse();
        if (this.amak != null) {
            this.amak.bea(bl);
            if (bl) {
                this.amak.bdx(false);
                this.amal.mca().bqe(false);
            }
        }
    }

    void mbh() {
        boolean bl = this.amal.meu().sse();
        if (this.amak != null) {
            this.amak.beq(bl);
            if (bl) {
                this.amak.bdx(false);
                this.amal.mca().bqe(false);
            }
            this.amao.bew(!bl);
            this.amap.bew(!bl);
            this.amaq.bew(!bl);
            this.amar.bew(!bl);
            this.amam.bew(!bl);
            this.aman.bew(!bl);
        }
    }

    void mbi() {
        int n = ((SFDocumentWeaponBarEntryOptions$PositionChoice)this.amal.mew().sss()).ordinal() - 1;
        if (this.amak != null) {
            this.amak.dde(n);
        }
    }

    void mbj() {
        int n = ((SFDocumentWeaponBarEntryOptions$PositionChoice)this.amal.mex().sss()).ordinal() - 1;
        if (this.amak != null) {
            this.amak.ddf(n);
        }
    }

    void mbk() {
        int n = ((SFDocumentWeaponBarEntryOptions$PositionChoice)this.amal.mey().sss()).ordinal() - 1;
        if (this.amak != null) {
            this.amak.ddg(n);
        }
    }

    void mbl() {
        boolean bl = this.amal.mev().sse();
        if (this.amak != null) {
            this.amak.ber(bl);
        }
    }

    void mbm() {
        this.amaw.bgn(!this.amaw.ptk());
        boolean bl = this.amaw.ptk();
        if (this.amak != null) {
            if ((this.amak.opn() == null || this.amak.opn().nsw().size() == 0) && bl) {
                this.amak.aaa(SFAutoEquipConfigFactory.aad(this.amak));
            } else {
                this.amak.opn().setEnabled(bl);
            }
            this.bau(!bl);
            this.amax.aaa(this.amak);
            if (bl) {
                this.ambq.aak(this.amax.ovl());
            }
        }
    }

    private void mbn() {
        this.axfv.aav(this.ambc);
    }
}

