// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.SFDocumentOptionsGui$HideBackgroundWindow;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hwu
extends hus {
    private String[] aoxp;
    private ndk[] aoxq;
    private String aoxr = "";
    static final SFSize chau = new SFSize(90, 40);
    static final SFSize chav = new SFSize(420, 220);
    private static boolean chaw;
    private static boolean clfq;
    private boolean Initialized;
    private qqc chax;

    public static void aab(Runnable runnable) {
        boolean bl = chaw;
        chaw = true;
        try {
            runnable.run();
        }
        finally {
            chaw = bl;
        }
    }

    public static void aad(SFGuiDarkfall sFGuiDarkfall, boolean bl) {
        if (sFGuiDarkfall.anvb == null) {
            return;
        }
        npu npu2 = sFGuiDarkfall.anvb.xtb();
        if (npu2.sse() == bl) {
            return;
        }
        int n = bl ? 24 : -24;
        boolean bl2 = false;
        for (jxf jxf2 : sFGuiDarkfall.mga()) {
            hus hus2 = jxf2.mfl();
            if (hus2 == null) continue;
            hwu.aab(new hwv(hus2, n));
            bl2 = true;
        }
        if (bl2) {
            npu2.bqe(bl);
        }
    }

    public hwu(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hvf hvf2, nlg nlg2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, hvf2, new hvd(true), new ked(chau, chav), new hva(true));
        this.aaf(SFDocumentOptionsGui$HideBackgroundWindow.PartyFrames);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lyr() {
        String string;
        SFComponent sFComponent = this.pcu();
        if (!(sFComponent instanceof qqf)) {
            return;
        }
        this.aoxr = string = ((qqf)sFComponent).nmt().fjh();
        this.azn(string);
        this.lyt().aaa(this.aoxp, this.aoxq);
    }

    @Override
    public void lzw() {
        super.lzw();
        SFComponent sFComponent = this.pcu();
        if (sFComponent instanceof qqf) {
            ((qqf)sFComponent).vgn();
        }
        this.vfz();
    }

    @Override
    protected void mpl() {
        super.mpl();
        this.wez();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void wez() {
        if (clfq) {
            return;
        }
        clfq = true;
        try {
            float f = this.mpf();
            for (jxf jxf2 : this.lyt().mga()) {
                hus hus2 = jxf2.mfl();
                if (hus2 == null || hus2 == this) continue;
                hus2.asw(f);
            }
        }
        finally {
            clfq = false;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void vfz() {
        if (chaw) {
            return;
        }
        chaw = true;
        try {
            SFSize sFSize = this.ovl();
            for (jxf jxf2 : this.lyt().mga()) {
                hus hus2 = jxf2.mfl();
                if (hus2 == null || hus2 == this) continue;
                hus2.aak(sFSize);
            }
        }
        finally {
            chaw = false;
        }
    }

    public final void vga() {
        if (this.chax == null) {
            this.chax = new qqc(this, this.lyt());
        }
        this.chax.mfn();
    }

    private void aaa(String string, List list, List list2) {
        SFComponent sFComponent = this.pcu();
        if (!(sFComponent instanceof qqf)) {
            return;
        }
        hue hue2 = ((qqf)sFComponent).yjo();
        if (hue2 == null || hue2.moa() == null) {
            return;
        }
        jpo jpo2 = this.lyu().aogl;
        if (SFClientStateInfo.kaj().awb().toString().equals(string)) {
            if (!jpo2.ymo()) {
                return;
            }
            boolean bl = jpo2.aaf(hue2);
            list.add((bl ? nfb.cydd : nfb.cyde).fjh());
            list2.add(new hww(this, jpo2, bl));
            return;
        }
        aku aku2 = aku.bgw();
        SFGUID sFGUID = aku2.eup(hue2.moa().getObjectSpaceGUID());
        String string2 = string;
        int n = aku2.bty(sFGUID);
        list.add(nfb.cydb.aad(new nls(n)).fjh());
        list2.add(new qpz(this, aku2, sFGUID));
        list.add(nfb.cydc.aad(new nls(n)).fjh());
        list2.add(new qqa(this, aku2, sFGUID));
        boolean bl = aku2.bsx(sFGUID);
        list.add((bl ? nfb.bskn : nfb.bskm).fjh());
        list2.add(new qqb(this, aku2, sFGUID, bl, string2));
    }

    private void azn(String string) {
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        if (SFClientStateInfo.kaj().awb().toString().equals(string)) {
            arrayList.add("Leave Party");
            arrayList2.add(new rwk(this));
        }
        arrayList.add("Kick Player");
        arrayList2.add(new rwl(this));
        this.aaa(string, arrayList, arrayList2);
        arrayList.add("Vitals Options");
        arrayList2.add(new rwm(this));
        arrayList.add("Stack Vertically");
        arrayList2.add(new rwn(this));
        arrayList.add("Stack Horizontally");
        arrayList2.add(new rwj(this));
        if (this.xyg() != null) {
            this.xyg().aan(arrayList, arrayList2);
        }
        this.aoxp = arrayList.toArray(new String[arrayList.size()]);
        this.aoxq = arrayList2.toArray(new ndk[arrayList2.size()]);
    }

    void mqk() {
        this.lyu().aad("partyleave", null, "");
    }

    void mql() {
        this.lyu().aad("partykick " + this.aoxr, null, "");
    }

    void vgb() {
        this.lyt().vfh().aaa(this, false);
    }

    void vgc() {
        this.lyt().vfh().aaa(this, true);
    }

    protected SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected SFGuiManagerDarkfall lyu() {
        return this.lyt().mfz();
    }
}

