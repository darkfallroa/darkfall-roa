// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFDocumentHotbarEntryOptions;
import spenefett.gui.darkfall.SFDocumentHotbarEntryOptions$PositionChoice;
import spenefett.gui.darkfall.SFDocumentHotbarEntryOptions$WeaponBarColumnChoice;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.managers.HotbarEntry;
import spenefett.gui.darkfall.managers.HotbarEntry$CyclingMethod;
import spenefett.gui.darkfall.managers.HotbarEntry$EntryMode;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hmh
extends kpb {
    public static final int alwj = 245;
    private static final int alwk = 22;
    private static final int alwl = 65;
    private static final int alwm = 8;
    private static final int alwn = 30;
    private static final int alwo = 115;
    private static final int alwp = 350;
    private final SFGuiDarkfall alwq;
    private final kpe alwr;
    private HotbarEntry alws;
    private SFDocumentHotbarEntryOptions alwt = null;
    private lfb alwu;
    private lfb alwv;
    private lfb alww;
    private lfb alwx;
    private lfb alwy;
    private lfb alwz;
    private lfb alxa;
    private kvp alxb;
    private iot alhn;
    private SFComponentText alxc;
    private SFComponentText alxd;
    private SFComponentText alxe;
    private ldh alxf;
    private ldh alxg;
    private final List crdy = new ArrayList();
    private final ndk alxh = new hmi(this);
    private final ndk alxi = new hmo(this);
    private final ndk alxj = new hmp(this);
    private final ndk alxk = new hmq(this);
    private final ndk alxl = new hmr(this);
    private final ndk alxm = new hms(this);
    private final ndk alxn = new hmt(this);
    private final ndk alxo = new hmu(this);
    private final ndk alxp = new hmv(this);
    private final ndk alxq = new hmj(this);
    private final ndk alxr = new hmk(this);
    private final ndk alxs = new hml(this);
    private final ndk alxt = new hmm(this);
    private final ndk alxu = new hmn(this);

    public hmh(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, SFDocumentHotbarEntryOptions sFDocumentHotbarEntryOptions) {
        this(sFGuiDarkfall, string, sFPoint, new SFSize(n, 350), sFGuiDarkfall.axau, sFDocumentHotbarEntryOptions);
    }

    @Override
    public void cne() {
        super.cne();
        this.bal(false);
    }

    public hmh(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, kpe kpe2, SFDocumentHotbarEntryOptions sFDocumentHotbarEntryOptions) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, kpe2);
        this.alwt = sFDocumentHotbarEntryOptions;
        this.alwq = sFGuiDarkfall;
        this.alwr = kpe2;
    }

    private ldh aaa(String string, int n, nqk nqk2, nlg nlg2) {
        ldh ldh2 = new ldh(this.alwq, null, new SFPoint(this.alwr.aznh.X, n), new SFSize(115, 22), this.alwq.axcm, this.alwq.axci, 115, nqk2);
        this.abk(ldh2);
        int n2 = this.alwr.aznh.X + 115 + this.alwr.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n2, n), new SFSize(150, 22), this.alwq.awvu, nlg2.fjh());
        this.abk(sFComponentText);
        return ldh2;
    }

    private ldh aaa(String string, int n, int n2, int n3, nqk nqk2) {
        ldh ldh2 = new ldh(this.alwq, null, new SFPoint(n, n2), new SFSize(n3, 22), this.alwq.axcm, this.alwq.axci, n3, nqk2);
        ldh2.dih(3);
        this.abk(ldh2);
        return ldh2;
    }

    private lfb aaa(String string, SFPoint sFPoint, npu npu2, nlg nlg2, kdu kdu2) {
        lfb lfb2 = new lfb(this.alwq, null, sFPoint, new SFSize(this.alwq.awys.bbse.btyc.W + this.alwq.awys.bbsf + 150, 22), this.alwq.awys, npu2, nlg2.fjh(), kdu2);
        this.abk(lfb2);
        return lfb2;
    }

    private lfb aaa(String string, SFPoint sFPoint, npu npu2, nlg nlg2) {
        return this.aaa(string, sFPoint, npu2, nlg2, null);
    }

    private ldh aaa(String string, int n, int n2, nqk nqk2, nlg nlg2) {
        ldh ldh2 = new ldh(this.alwq, null, new SFPoint(n, n2), new SFSize(75, 22), this.alwq.axcm, this.alwq.axci, 75, nqk2);
        this.abk(ldh2);
        return ldh2;
    }

    private SFComponentText aaa(String string, int n, int n2, int n3, nlg nlg2) {
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n, n2), new SFSize(n3, 22), this.alwq.awvu, nlg2.fjh());
        this.abk(sFComponentText);
        return sFComponentText;
    }

    private void abk(SFComponent sFComponent) {
        this.aal(sFComponent);
        this.crdy.add(sFComponent);
    }

    public void aaa(HotbarEntry hotbarEntry) {
        int n = Math.max(hotbarEntry.nyn().size() * ihr.aqhq.W + ihr.aqhp.W * 2, 370);
        n = 400;
        this.ahm(n, 350);
    }

    private void xsj() {
        if (this.alhn != null && this.alhn.ouu()) {
            this.alhn.ous();
        }
        this.alhn = null;
        for (SFComponent sFComponent : this.crdy) {
            if (!sFComponent.ouu()) continue;
            sFComponent.ous();
        }
        this.crdy.clear();
    }

    public void aab(HotbarEntry hotbarEntry) {
        this.xsj();
        this.aaa(hotbarEntry);
        this.alws = hotbarEntry;
        int n = 0;
        SFPoint sFPoint = new SFPoint(this.alwr.aznh.X, n);
        this.aaa("MEMBER_AUTO_PARRY", sFPoint, this.alwt.mca(), nfb.brtt);
        this.alwu = this.aaa("MEMBER_MOUNT_LEAN_LEFT", sFPoint.newAdded(100, 0), this.alwt.mcb(), nfb.brtv);
        this.alwv = this.aaa("MEMBER_MOUNT_LEAN_RIGHT", sFPoint.newAdded(240, 0), this.alwt.mcc(), nfb.brtw);
        this.alww = this.aaa("MEMBER_MOUNT_LEAN_AUTO_ATTACK", sFPoint.newAdded(240, 20), this.alwt.mcd(), nfb.brtu);
        this.alww.bga(!hotbarEntry.nyx() && !hotbarEntry.nyy());
        if (this.alws.nzr() != HotbarEntry$EntryMode.HANDER_SHIELD) {
            this.aaa("MEMBER_CYCLING_MODE", n += 50, this.alwt.mby(), nfb.bqnp);
            this.alxd = this.aaa("ColumnSelectorTitle", 250, n, 100, nfb.bqnt);
            this.alxc = this.aaa("ItemLabel", 210, n += 30, 50, (nlg)new nmc(""));
            this.alxf = this.aaa("MEMBER_COLUMN_SELECTOR", 290, n, this.alwt.mch(), nfb.bqnt);
            this.aaa("MEMBER_AUTO_CAST", new SFPoint(this.alwr.aznh.X, n), this.alwt.mbz(), nfb.bqnq);
            this.alwx = this.aaa("MEMBER_TRIGGER_RELEASE", new SFPoint(this.alwr.aznh.X, n += 30), this.alwt.mce(), nfb.bqnr);
            this.alwy = this.aaa("MEMBER_CHARGE_PRESS", new SFPoint(this.alwr.aznh.X, n += 30), this.alwt.mcf(), nfb.bqns);
            SFPoint sFPoint2 = this.alwx.ovm();
            this.alwx.abk(new SFPoint(sFPoint2.X + this.alwr.aznh.X, sFPoint2.Y));
            this.alwx.bga(!hotbarEntry.nyv());
            sFPoint2 = this.alwy.ovm();
            this.alwy.abk(new SFPoint(sFPoint2.X + this.alwr.aznh.X * 2, sFPoint2.Y));
            this.alwy.bga(!hotbarEntry.nza());
            this.aaa("HelpText", this.alwr.aznh.X, 320, 400, nfb.bqnv);
            this.alwt.mby().aaa(hotbarEntry.nyu());
            this.alwt.mbz().bqe(hotbarEntry.nyv());
            this.alwt.mce().bqe(hotbarEntry.nza());
            this.alwt.mcf().bqe(hotbarEntry.nzb());
            this.alwt.mcg().eag(-1);
            this.alwt.mch().aaa(SFDocumentHotbarEntryOptions$PositionChoice.None);
            this.alxd.bew(true);
            this.alxf.bew(true);
        }
        this.alwz = this.aaa("MEMBER_TRIGGER_WEAPON_BAR_ENTRY", sFPoint.newAdded(0, n += 30), this.alwt.mci(), nfb.brwg);
        int n2 = 75;
        int n3 = 200;
        this.alxe = this.aaa("MEMBER_WEAPON_BAR_COLUMN_SELECTOR", sFPoint.X + n3, n, n2, nfb.brwh);
        this.alxg = this.aaa("MEMBER_WEAPON_BAR_COLUMN_SELECTOR", sFPoint.X + n3 + this.alxe.pqk(), n, n2, this.alwt.mck());
        SFPoint sFPoint3 = sFPoint.newAdded(n3, n += 20);
        this.alxa = this.aaa("MEMBER_FORCE_TRIGGER_WEAPON_BAR_ENTRY", sFPoint3, this.alwt.mcj(), nfb.brwi);
        this.alxb = jdj.aaa(this.alwq, sFPoint3.newAdded(this.alxa.pqk() + 30, 4), new SFSize(14, 14), nfb.brwi.fjh(), new String[]{nfb.bquz.fjh()});
        this.abk(this.alxb);
        this.alxe.bew(!hotbarEntry.nzd());
        this.alxg.bew(!hotbarEntry.nzd());
        this.alxa.bew(!hotbarEntry.nzd());
        this.alxb.bew(!hotbarEntry.nzd());
        this.alwt.mca().bqe(hotbarEntry.nyw());
        this.alwt.mcb().bqe(hotbarEntry.nyx());
        this.alwt.mcc().bqe(hotbarEntry.nyy());
        this.alwt.mcd().bqe(hotbarEntry.nyz());
        this.alwt.mci().bqe(hotbarEntry.nzd());
        this.alwt.mcj().bqe(hotbarEntry.nze());
        this.alwt.mck().aaa(SFDocumentHotbarEntryOptions$WeaponBarColumnChoice.values()[hotbarEntry.nzf()]);
        this.alwt.mcl().aaa(SFDocumentHotbarEntryOptions$PositionChoice.values()[hotbarEntry.nzg() + 1]);
        this.bal(true);
    }

    public void aaa(hrv hrv2, int n) {
        if (this.alws == null) {
            return;
        }
        if (this.alhn != null && this.alhn.ouu()) {
            this.alhn.ous();
        }
        if (hrv2 != null) {
            SFGuiItemClass sFGuiItemClass = hrv2.aobs;
            SFPoint sFPoint = new SFPoint(250, this.alwr.aznh.Y + 30 + 30);
            if (sFGuiItemClass instanceof hry) {
                this.alhn = new ipi((SFGuiDarkfall)this.axfv, null, sFPoint, new SFSize(32, 32), (hsc)hrv2, (hry)sFGuiItemClass, true, false, false, true);
            } else if (sFGuiItemClass instanceof hsa) {
                this.alhn = new iqg((SFGuiDarkfall)this.axfv, null, sFPoint, (hsa)sFGuiItemClass, (hsf)hrv2, false, false);
            } else assert (false) : "wtf: " + String.valueOf(hrv2);
            this.aal(this.alhn);
        }
        this.alwt.mcg().eag(n);
        this.alwt.mch().aaa(SFDocumentHotbarEntryOptions$PositionChoice.values()[this.alws.dbt(n) + 1]);
    }

    public void bal(boolean bl) {
        assert (this.alwt != null);
        this.alwt.mby().sqw().aaa(bl, this.alxh);
        this.alwt.mbz().sqw().aaa(bl, this.alxi);
        this.alwt.mca().sqw().aaa(bl, this.alxj);
        this.alwt.mcb().sqw().aaa(bl, this.alxk);
        this.alwt.mcc().sqw().aaa(bl, this.alxl);
        this.alwt.mcd().sqw().aaa(bl, this.alxm);
        this.alwt.mce().sqw().aaa(bl, this.alxn);
        this.alwt.mcf().sqw().aaa(bl, this.alxo);
        this.alwt.mch().sqw().aaa(bl, this.alxp);
        this.alwt.mcg().sqw().aaa(bl, this.alxq);
        this.alwt.mci().sqw().aaa(bl, this.alxr);
        this.alwt.mcj().sqw().aaa(bl, this.alxs);
        this.alwt.mck().sqw().aaa(bl, this.alxt);
        this.alwt.mcl().sqw().aaa(bl, this.alxu);
    }

    void mar() {
        if (this.alws != null) {
            this.alws.aaa((HotbarEntry$CyclingMethod)this.alwt.mby().sss());
        }
    }

    void mas() {
        boolean bl = this.alwt.mbz().sse();
        this.alwx.bga(!bl);
        if (!bl) {
            this.alwt.mce().bqe(false);
        }
        if (this.alws != null) {
            this.alws.bdw(bl);
        }
    }

    void mat() {
        boolean bl = this.alwt.mca().sse();
        if (this.alws != null) {
            this.alws.bdx(bl);
            if (bl) {
                this.alws.bdz(false);
                this.alwt.mcc().bqe(false);
                this.alws.bdy(false);
                this.alwt.mcb().bqe(false);
                this.alws.bea(false);
                this.alwt.mcd().bqe(false);
                this.alws.bed(false);
                this.alwt.mci().bqe(false);
            }
        }
    }

    void mau() {
        boolean bl = this.alwt.mcb().sse();
        boolean bl2 = this.alwt.mcc().sse();
        this.alww.bga(!bl && !bl2);
        if (this.alws != null) {
            this.alws.bdy(bl);
            if (bl) {
                this.alws.bdx(false);
                this.alwt.mca().bqe(false);
                this.alws.bdz(false);
                this.alwt.mcc().bqe(false);
            }
        }
    }

    void mav() {
        boolean bl = this.alwt.mcb().sse();
        boolean bl2 = this.alwt.mcc().sse();
        this.alww.bga(!bl && !bl2);
        if (this.alws != null) {
            this.alws.bdz(bl2);
            if (bl2) {
                this.alws.bdx(false);
                this.alwt.mca().bqe(false);
                this.alws.bdy(false);
                this.alwt.mcb().bqe(false);
            }
        }
    }

    void maw() {
        boolean bl = this.alwt.mcd().sse();
        if (this.alws != null) {
            this.alws.bea(bl);
            if (bl) {
                this.alws.bdx(false);
                this.alwt.mca().bqe(false);
            }
        }
    }

    void max() {
        boolean bl = this.alwt.mce().sse();
        this.alwy.bga(!bl);
        if (!bl) {
            this.alwt.mcf().bqe(false);
        }
        if (this.alws != null) {
            this.alws.beb(this.alwt.mce().sse());
        }
    }

    void may() {
        if (this.alws != null) {
            this.alws.bec(this.alwt.mcf().sse());
        }
    }

    void maz() {
        if (this.alws != null) {
            int n = this.alwt.mcg().sti();
            int n2 = ((SFDocumentHotbarEntryOptions$PositionChoice)this.alwt.mch().sss()).ordinal() - 1;
            this.alws.agz(n, n2);
        }
    }

    void mba() {
        int n = this.alwt.mcg().sti();
        if (n == -1) {
            this.alxc.bdx("");
            this.alxd.bew(true);
            this.alxf.bew(true);
        } else if (this.alws != null && n > -1) {
            this.alxd.bew(false);
            this.alxf.bew(false);
            this.alxc.bdx(nfb.bqnu.fjh());
        }
    }

    void mbb() {
        boolean bl = this.alwt.mcj().sse();
        if (this.alws != null) {
            this.alws.bee(bl);
            if (bl) {
                this.alws.bdx(false);
                this.alwt.mca().bqe(false);
            }
        }
    }

    void mbc() {
        boolean bl = this.alwt.mci().sse();
        if (this.alws != null) {
            this.alws.bed(bl);
            this.alxg.bew(!bl);
            this.alxa.bew(!bl);
            this.alxb.bew(!bl);
            this.alxe.bew(!bl);
            if (bl) {
                this.alws.bdx(false);
                this.alwt.mca().bqe(false);
            }
        }
    }

    void mbd() {
        int n = ((SFDocumentHotbarEntryOptions$WeaponBarColumnChoice)this.alwt.mck().sss()).ordinal();
        if (this.alws != null) {
            this.alws.dbu(n);
        }
    }

    void mbe() {
        int n = ((SFDocumentHotbarEntryOptions$PositionChoice)this.alwt.mcl().sss()).ordinal() - 1;
        if (this.alws != null) {
            this.alws.dbv(n);
        }
    }
}

