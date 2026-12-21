// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.NewWindowComponents.journal.shell.SFJournalLayout$ViewType;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kgi
extends lay {
    public static final String cwhv = "activities";
    public static final String cwhw = "quests";
    public static final String cwhx = "slayer";
    public static final String cwhy = "guides";
    public static final String cwhz = "bestiary";
    private ixk aybc;
    SFGuiDarkfall anzq;
    private final skx[] cwia;

    public kgi(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.anzq = sFGuiDarkfall;
        this.aybc = new ixk(sFGuiDarkfall, "Journal tab panel", SFPoint.ZERO, sFSize.aav(new SFSize(24, 48)), sFGuiDarkfall.axco, false, false);
        sFGuiDarkfall.mfz().aofz.oct();
        for (skx skx2 : this.cwia = this.ypb()) {
            this.aybc.aaa(new kgj(this, skx2, sFGuiDarkfall));
        }
        this.aal(this.aybc);
        this.aybc.czy(0);
    }

    private skx[] ypb() {
        return new skx[]{new skx(cwhv, nfb.cydw, new skz(cwhw, nfb.bqlt, SFJournalLayout$ViewType.MASTER_DETAIL, new kgk(this)), new skz(cwhx, nfb.cydy, SFJournalLayout$ViewType.CUSTOM, new kgl(this)), new skz(cwhy, nfb.cygi, SFJournalLayout$ViewType.LIST, new kgm(this)), new skz(cwhz, nfb.cydz, SFJournalLayout$ViewType.MASTER_DETAIL, new qer(this)), new skz("factionwar", nfb.cygl, SFJournalLayout$ViewType.TABLE, new qes(this))), new skx("character", nfb.cydx, new skz("training", nfb.cyge, SFJournalLayout$ViewType.CUSTOM, new qet(this)), new skz("achievements", nfb.cesi, SFJournalLayout$ViewType.LIST, new qeu(this))), new skx("social", nfb.bssb, this.aaa("friends", nfb.bstg, 0), this.aaa("pending", nfb.bsth, 1), this.aaa("blocked", nfb.bsti, 2)), new skx("records", nfb.cesz, this.aaa("combat", nfb.cygf, new int[]{1, 9, 2, 13, 14, 3, 4}), this.aaa("crafting", nfb.cygg, new int[]{11, 6, 7, 5}), this.aaa("trade", nfb.cygh, new int[]{12})), new skx("notes", nfb.cetp, new skz("notes", nfb.cetp, SFJournalLayout$ViewType.CUSTOM, new sjr(this))), new skx("housing", nfb.cesy, new skz("housing", nfb.cesy, SFJournalLayout$ViewType.CUSTOM, new sjo(this)))};
    }

    public void agc(String string, String string2) {
        for (int i = 0; i < this.cwia.length; ++i) {
            SFComponent sFComponent;
            if (!this.cwia[i].cwpl.equals(string)) continue;
            int n = this.cwia[i].cqq(string2);
            if (n < 0) {
                return;
            }
            skv.adm(string, n);
            this.aybc.czy(i);
            if (this.aybc.ouu() && (sFComponent = this.aybc.pqa()) instanceof skv) {
                ((skv)sFComponent).frh(n);
            }
            return;
        }
    }

    public static void aab(SFGuiDarkfall sFGuiDarkfall, String string, String string2) {
        if (sFGuiDarkfall == null || sFGuiDarkfall.anrr == null) {
            return;
        }
        sFGuiDarkfall.anrr.mfn();
        if (!sFGuiDarkfall.anrr.mfm()) {
            return;
        }
        SFComponent sFComponent = sFGuiDarkfall.anrr.mfl().pcu();
        if (sFComponent instanceof kgi) {
            ((kgi)sFComponent).agc(string, string2);
        }
    }

    public static void aad(SFGuiDarkfall sFGuiDarkfall, String string) {
        skp.crk(string);
        kgi.aab(sFGuiDarkfall, cwhv, cwhy);
    }

    public static void aag(SFGuiDarkfall sFGuiDarkfall, int n) {
        if (n > 0) {
            sjs.frd(n);
        }
        kgi.aab(sFGuiDarkfall, cwhv, cwhz);
    }

    public static void abi(SFGuiDarkfall sFGuiDarkfall) {
        kgi.aab(sFGuiDarkfall, cwhv, cwhx);
    }

    public static void aah(SFGuiDarkfall sFGuiDarkfall, int n) {
        kgi.aab(sFGuiDarkfall, cwhv, cwhw);
        if (sFGuiDarkfall != null && sFGuiDarkfall.anrr != null && sFGuiDarkfall.anrr.mfm()) {
            sFGuiDarkfall.mfz().aogb.ddj(n);
        }
    }

    private skz aaa(String string, nlg nlg2, int n) {
        return new skz(string, nlg2, SFJournalLayout$ViewType.LIST, new sjp(this, n));
    }

    private skz aaa(String string, nlg nlg2, int[] nArray) {
        return new skz(string, nlg2, SFJournalLayout$ViewType.TABLE, new sjq(this, string, nArray));
    }

    @Override
    public boolean cww(int n) {
        if (this.aybc.oxr() != null) {
            return this.aybc.oxr().ddz(n);
        }
        return super.cww(n);
    }

    @Override
    public SFSize aad(SFSize sFSize) {
        return super.aad(sFSize);
    }

    @Override
    public void lzw() {
        super.lzw();
        this.aybc.aak(this.ovl());
    }

    @Override
    public void mps() {
        super.mps();
    }
}

