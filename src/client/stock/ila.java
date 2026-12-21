// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.components.SFComponentQuestView;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ila
extends kub {
    private static final SFSize aqsy = new SFSize(0, 4);
    private static final int aqsz = 446;
    private final lev aqta;
    final izn aqtb;
    private final ilj aqtc;
    private final nky aqtd = new nky();
    private final kuh aqte;
    private final SFControlButton aqtf;
    private final kvo aqtg;
    private final ndk aqth = new ilb(this);
    private final ndk aqti = new ilc(this);
    private final ndk aqtj = new ild(this);
    private final ndk aqtk = new ile(this);
    private final ndk aqtl = new ilf(this);
    private final ndk aqtm = new ilg(this);
    private final ndk aqtn = new ilh(this);
    private final ndk aqto = new ili(this);
    boolean Initialized;
    private Map aqtp;
    kdw aqtq;

    public ila(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, new SFSize(1, 3), SFPoint.ZERO);
        this.aac(SFDimension.HORIZONTAL, 0, 462);
        this.aac(SFDimension.VERTICAL, 0, 300);
        this.aac(SFDimension.VERTICAL, 1, sFGuiDarkfall.annr.amrg.btxx.H);
        Objects.requireNonNull(sFGuiDarkfall.annr);
        this.aac(SFDimension.VERTICAL, 2, 40);
        int n = ila.aqsy.W;
        int n2 = ila.aqsy.H;
        izs izs2 = new izs(sFGuiDarkfall.axch, 16, sFGuiDarkfall.awub, sFGuiDarkfall.awub, sFGuiDarkfall.awts, sFGuiDarkfall.awub, jze.awqp, sFGuiDarkfall.awtk.awkl, sFGuiDarkfall.awud);
        this.aqtc = new ilj(sFGuiDarkfall.axav, sFGuiDarkfall.axad, izs2, sFGuiDarkfall.awyx);
        this.aqta = new lev(this.axfv, null, new SFPoint(n, n2), SFSize.btwg, this.aqtc.aquh);
        n2 += this.aqta.ovu();
        n2 += ila.aqsy.H;
        this.aqtb = new izn(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, this.aqtc.aqui, this.aqtd);
        this.aqta.pvk().ouf().aaa(this.aqtb);
        this.aac(0, 0, this.aqta);
        this.aar(this.aqta);
        this.aqtg = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.annr.amrg);
        this.aac(1, 0, this.aqtg);
        this.aqte = new kpb((kbr)sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.axat);
        this.aac(2, 0, this.aqte);
        this.aqtf = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(338, 4), new SFSize(120, 32), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bqmk.fjh());
        this.aqtf.pti().aaa(true, this.aqtj);
        this.aqte.aal(this.aqtf);
        if (sFGuiDarkfall.anwh != null) {
            ActionObservers$EVENT.QUEST_TAB.triggerEvent();
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
        this.lzz();
        this.nco();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        if (this.aqtq != null) {
            this.ncm();
        }
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzu() {
        assert (this.Initialized);
        cbi cbi2 = (cbi)this.aqtb.prl();
        if (cbi2 == null) {
            super.lzu();
            return;
        }
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        linkedList.add(new kdu(this.nch().axbq, cbi2.fix().fjh()));
        this.axfv.aaa(null, linkedList);
    }

    protected final SFGuiDarkfall nch() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall nci() {
        return this.nch().mfz();
    }

    void ncj() {
        cbi cbi2 = (cbi)this.aqtb.prk();
        if (cbi2 == null) {
            return;
        }
        this.aaa(cbi2);
    }

    private void aaa(cbi cbi2) {
        assert (this.aqtq == null);
        if (cbi2.fiz() == null) {
            return;
        }
        if (cbi2.fcm() == null) {
            return;
        }
        SFComponentQuestView sFComponentQuestView = new SFComponentQuestView(this.nch(), null, SFPoint.ZERO, cbi2);
        kee kee2 = this.nch().axcu;
        SFSize sFSize = sFComponentQuestView.ovl().aau(kee2.axud.piq());
        SFPoint sFPoint = this.axfv.axln.ovw().getPointToCenter(sFSize);
        this.aqtq = new kdw(this.axfv, null, sFPoint, sFSize, kee2, new kea[0]);
        this.aqtq.aaz(sFComponentQuestView);
        this.bca(true);
        this.axfv.aaa("Prompt", (SFComponent)this.aqtq);
        this.aqtq.owt();
    }

    void bca(boolean bl) {
        this.aqtq.oux().aaa(bl, this.aqti);
        this.nck().nnv().aaa(bl, this.aqth);
    }

    private SFComponentQuestView nck() {
        return (SFComponentQuestView)this.aqtq.pcu();
    }

    void ncl() {
        cbi cbi2 = (cbi)this.aqtb.prk();
        this.aqtf.bga(cbi2 == null);
    }

    boolean lzz() {
        int n = this.ovu() - ila.aqsy.H * 2 - this.aqtf.ovu();
        this.aqta.ahm(this.ovt(), n);
        int n2 = this.aqta.pvk().ouf().otl().W;
        if (n2 < 446) {
            n2 = 446;
        }
        this.aqtb.dar(n2);
        return true;
    }

    void ncm() {
        assert (this.Initialized);
        assert (this.aqtq != null);
        this.axfv.aav(this.aqtq);
        assert (this.aqtq == null);
    }

    private void ncn() {
        this.aqtp = ner.rzt();
        List list = this.nci().aofx.okh().omy();
        for (cbi cbi2 : list) {
            List list2 = (List)this.aqtp.get(cbi2.fjb());
            if (list2 == null) {
                list2 = ner.rzj();
                this.aqtp.put(cbi2.fjb(), list2);
            }
            list2.add(cbi2);
        }
    }

    void nco() {
        this.ncn();
        this.aqtd.slr();
        for (Map.Entry entry : this.aqtp.entrySet()) {
            List list = (List)entry.getValue();
            int n = (Integer)entry.getKey();
            njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
            if (njb2 == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "refreshSkillTree() : Resource is null for AvatarResourceType = " + n);
                continue;
            }
            String string = "gui/quest_tab/questtab_heading_" + lqq.bfj(njb2.fja().btxv) + ".dds";
            cbi cbi2 = new cbi();
            cbi2.aab(new cbk(njb2.getNameUtterance()));
            cbi2.aac(new cbk(njb2.getNameUtterance().fjh()));
            cbi2.aaa(new nkh(128, 32, string));
            this.aqtd.aaa((Object)cbi2, (Object)null, (Object)null);
            for (cbi cbi3 : list) {
                this.aqtd.aaa((Object)cbi3, (Object)cbi2, null);
            }
        }
        this.aqtd.aaa((Object)null, cbi.obr, true);
        this.aqtb.aswi.pwj();
        Object object = (cbi)this.aqtb.bavf.abl(null);
        while (object != null) {
            if (this.aqtb.bavf.abk(object)) {
                this.aqtb.aaa(object, true, false);
            }
            object = (cbi)this.aqtb.bavf.abm(object);
        }
        this.aqtb.psm();
    }

    private void bal(boolean bl) {
        this.nci().aofx.okh().omw().aaa(bl, this.aqtk);
        this.aqtb.ouz().aaa(bl, this.aqtm);
        this.aqtb.prj().aaa(bl, this.aqtn);
        this.aqtb.bavg.pbq().aaa(bl, this.aqtl);
        this.aqta.pvk().ouf().otk().aaa(bl, this.aqto);
    }
}

