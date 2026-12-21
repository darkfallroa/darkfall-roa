// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.SFComponent$ClipToParentEnum;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class ire
extends irc {
    private final ndk arow = new irf(this);
    private final kvo arox;
    private static final int ckqc = 4;
    private static final SFColorRGBA ckqd = sjj.cwcy;
    private static final int ctqn = 9;
    private final kvo[] ckqe = new kvo[4];
    private final kyo aroy;
    private final kyo aroz;
    private final kyo arpa;
    private final kyo clvh;
    private final lft arpb;
    private final sbq ctqo;
    private final ndk clvi = new irg(this);
    private boolean Initialized;
    private ngk arpc;
    private SFGamelogicInfo$TileRating anx;
    private static final int ctqp = 18;
    private static final int ctqq = 4;
    public static final int ctqr = 3;
    private static final int ctqs = 12;
    private static final int ctqt = 4;
    private static final nkh ctqu = new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true);
    private static final nkh[] ctqv = new nkh[]{new nkh(12, 12, "gui/border/map_inset/nw.dds", true, true), new nkh(12, 12, "gui/border/map_inset/ne.dds", true, true), new nkh(12, 12, "gui/border/map_inset/sw.dds", true, true), new nkh(12, 12, "gui/border/map_inset/se.dds", true, true)};
    private static final nkh[] ctqw = new nkh[]{new nkh(12, 12, "gui/border/map_inset/nw_line.dds", true, true), new nkh(12, 12, "gui/border/map_inset/ne_line.dds", true, true), new nkh(12, 12, "gui/border/map_inset/sw_line.dds", true, true), new nkh(12, 12, "gui/border/map_inset/se_line.dds", true, true)};
    private final List ctqx = new ArrayList();
    private boolean ctqy;
    private static final nkh ctqz = new nkh(64, 64, "gui/compass/smoke.dds", true, true);
    private static final SFColorRGBA ctra = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.6f);
    private static final String ctrb = "88o 88' 88\" E   88o 88' 88\" S";
    private kvo ctrc;

    public ire(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, float f, ncs ncs2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, new isb(sFGuiDarkfall, null, f, ncs2));
        for (int i = 0; i < this.ckqe.length; ++i) {
            this.ckqe[i] = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(1, 1), sFGuiDarkfall.annr.awhl);
            this.ckqe[i].abw(ckqd);
            this.aal(this.ckqe[i]);
            this.ckqe[i].bew(true);
        }
        this.arox = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, null, sFGuiDarkfall.annr.amud);
        this.aal(this.arox);
        Object object = sFGuiDarkfall.cweu;
        this.aroy = new kyo(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFGuiDarkfall.annr.amug.W, ((kyp)object).batz.axkb * 2), (kyp)object, "");
        this.aal(this.aroy);
        object = sFGuiDarkfall.cwev;
        this.aroz = new kyo(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFGuiDarkfall.annr.amug.W, ((kyp)object).batz.axkb * 2), (kyp)object, "");
        this.aal(this.aroz);
        object = sFGuiDarkfall.cwew;
        this.arpa = new kyo(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFGuiDarkfall.annr.amug.W, ((kyp)object).batz.axkb * 2), (kyp)object, "");
        this.aal(this.arpa);
        object = sFGuiDarkfall.awva;
        this.clvh = new kyo(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFGuiDarkfall.annr.amug.W, ((kyp)object).batz.axkb * 2), (kyp)object, "");
        this.aal(this.clvh);
        this.arpb = new lft((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(24, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyr, new nki(24, 24, "gui/resources/question_mark_button_circle.dds", "gui/resources/question_mark_button_circle.dds", true, true));
        this.arpb.pti().aaa(true, new rdy(this));
        this.ctqo = new sbq(sFGuiDarkfall);
        this.aal(this.ctqo);
        object = this.nhs().aofz.obb();
        this.arpc = SFDarkfallConfig.ajg((SFVector3)object);
        this.mrg();
        this.nid();
        this.nic();
        this.nib();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.nie();
        this.aroq.yft();
        this.mrg();
        this.wbi();
    }

    private void wbi() {
        if (this.ckqe[0] == null) {
            return;
        }
        int n = this.ovt();
        int n2 = this.ovu();
        int n3 = 9;
        int n4 = 13;
        this.ckqe[0].aaj(-9, -9, n + 18, 13);
        this.ckqe[1].aaj(-9, n2 - 4, n + 18, 13);
        this.ckqe[2].aaj(-9, -9, 13, n2 + 18);
        this.ckqe[3].aaj(n - 4, -9, 13, n2 + 18);
        for (int i = 0; i < this.ckqe.length; ++i) {
            this.ckqe[i].ovx();
        }
        this.arox.ovx();
        this.ctqo.ovx();
    }

    @Override
    public boolean cww(int n) {
        this.nhr().ansl.abg(n, true);
        return true;
    }

    void nhx() {
        if (this.nhr().antz.mfm()) {
            this.nhr().antz.mfp();
        } else {
            this.nhr().antz.mfo();
        }
    }

    @Override
    protected void nho() {
        assert (this.Initialized);
        super.nho();
        this.nid();
        SFVector3 sFVector3 = this.nhs().aofz.obb();
        ngk ngk2 = SFDarkfallConfig.ajg(sFVector3);
        this.aaa(ngk2, sFVector3);
    }

    @Override
    protected void nhp() {
        assert (this.Initialized);
        super.nhp();
        this.nib();
    }

    @Override
    protected void nhq() {
        assert (this.Initialized);
        super.nhq();
        this.nia();
    }

    protected void nhy() {
        assert (this.Initialized);
        this.nic();
    }

    final void nhz() {
        this.anx = this.nhs().aofz.oen();
        this.arpa.bdy(this.anx.getName());
    }

    private void nia() {
        this.nie();
    }

    public final List yer() {
        ArrayList<SFRectangle> arrayList = new ArrayList<SFRectangle>();
        int n = this.ovt() / 2;
        int n2 = this.ovu() / 2;
        arrayList.add(new SFRectangle(n - 18, n2 - 18, 36, 36));
        this.aaa(arrayList, this.aroy);
        this.aaa(arrayList, this.aroz);
        this.aaa(arrayList, this.clvh);
        this.aaa(arrayList, this.arpa);
        if (this.ctqo != null) {
            arrayList.add(this.ctqo.ovv());
        }
        return arrayList;
    }

    private void aaa(List list, kyo kyo2) {
        if (kyo2 == null || kyo2.ovr() || kyo2.prb().length() == 0) {
            return;
        }
        SFSize sFSize = this.axfv.aaa(kyo2.prc().bapz, kyo2.prb());
        int n = sFSize.W + 8;
        list.add(new SFRectangle(this.ovt() / 2 - n / 2, kyo2.ovo(), n, Math.min(kyo2.ovu(), sFSize.H + 4)));
    }

    private void mrg() {
        this.arox.ahl(this.ovt() / 2, this.ovu() / 2);
        int n = (this.ovt() - this.nhr().annr.amug.W) / 2;
        int n2 = 4;
        this.aroy.ahl(n, n2);
        this.aroz.ahl(n, n2 += this.aroy.ovu());
        this.clvh.ahl(n, n2 += this.aroz.ovu());
        this.arpa.ahl(n, this.ovu() - 18 - 3 - 5);
        this.arpb.ahl(2, this.ovu() - 24);
        this.yet();
        this.yes();
        this.ctqo.arh(this.ovt() - 3 - 4 - 20, 7);
    }

    public final void bzf(boolean bl) {
        if (bl == this.ctqy) {
            return;
        }
        this.ctqy = bl;
        this.yes();
    }

    private void yes() {
        nkh[] nkhArray;
        for (kvo kvo2 : this.ctqx) {
            kvo2.ous();
        }
        this.ctqx.clear();
        boolean bl = this.ctqy;
        int n = this.ovt();
        int n2 = this.ovu();
        int n3 = bl ? 0 : 3;
        int n4 = 12;
        nkh[] nkhArray2 = nkhArray = bl ? ctqw : ctqv;
        if (n < 2 * (n3 + n4) || n2 < 2 * (n3 + n4)) {
            return;
        }
        SFColorRGBA sFColorRGBA = sjj.cwco;
        SFColorRGBA sFColorRGBA2 = sjj.cwcp;
        int n5 = 9;
        if (!bl) {
            this.aaa(ctqu, -n5, 0, n + 2 * n5, n3, sFColorRGBA);
            this.aaa(ctqu, -n5, n2 - n3, n + 2 * n5, n3 + 4, sFColorRGBA);
            this.aaa(ctqu, -n5, n3, n5 + n3, n2 - 2 * n3, sFColorRGBA);
            this.aaa(ctqu, n - n3, n3, n3 + n5, n2 - 2 * n3, sFColorRGBA);
        }
        this.aaa(ctqu, n3 + n4, n3, n - 2 * (n3 + n4), 1, sFColorRGBA2);
        this.aaa(ctqu, n3 + n4, n2 - n3 - 1, n - 2 * (n3 + n4), 1, sFColorRGBA2);
        this.aaa(ctqu, n3, n3 + n4, 1, n2 - 2 * (n3 + n4), sFColorRGBA2);
        this.aaa(ctqu, n - n3 - 1, n3 + n4, 1, n2 - 2 * (n3 + n4), sFColorRGBA2);
        this.aaa(nkhArray[0], n3, n3, n4, n4, null);
        this.aaa(nkhArray[1], n - n3 - n4, n3, n4, n4, null);
        this.aaa(nkhArray[2], n3, n2 - n3 - n4, n4, n4, null);
        this.aaa(nkhArray[3], n - n3 - n4, n2 - n3 - n4, n4, n4, null);
        if (this.ctqo != null) {
            this.ctqo.ovx();
        }
    }

    private void aaa(nkh nkh2, int n, int n2, int n3, int n4, SFColorRGBA sFColorRGBA) {
        kvo kvo2 = new kvo(this.axfv, null, new SFPoint(n, n2), new SFSize(n3, n4), nkh2);
        kvo2.abi((float)n3 / (float)nkh2.btxx.W, (float)n4 / (float)nkh2.btxx.H);
        if (sFColorRGBA != null) {
            kvo2.abw(sFColorRGBA);
        }
        kvo2.aaa(SFComponent$ClipToParentEnum.OFF);
        this.aal(kvo2);
        this.ctqx.add(kvo2);
    }

    private void yet() {
        if (this.ctrc != null) {
            this.ctrc.ous();
        }
        this.ctrc = null;
        String string = this.aroy.prb();
        if (string == null || string.length() == 0) {
            return;
        }
        int n = this.axfv.aaa((kbp)this.aroy.prc().bapz, (String)string).W;
        int n2 = this.axfv.aaa((kbp)this.aroz.prc().bapz, (String)ctrb).W;
        int n3 = Math.max(n, n2) + 80;
        int n4 = this.aroy.ovo();
        int n5 = this.aroz.ovo() + this.aroz.ovu();
        int n6 = n5 - n4 + 20;
        int n7 = (n4 + n5) / 2 - n6 / 2;
        this.ctrc = new kvo(this.axfv, null, new SFPoint(this.ovt() / 2 - n3 / 2, n7), new SFSize(n3, n6), ctqz);
        this.ctrc.abi((float)n3 / 64.0f, (float)n6 / 64.0f);
        this.ctrc.abw(ctra);
        this.aal(this.ctrc);
        this.aab((SFComponent)this.ctrc, 1);
    }

    private void aaa(ngk ngk2, SFVector3 sFVector3) {
        if (ngk2.equals(this.arpc)) {
            return;
        }
        this.arpc = ngk2;
        if (this.Initialized) {
            this.nhy();
        }
    }

    private void nib() {
        float f = this.nhs().aofz.obc().getY();
        this.arox.ats(f + (float)Math.PI);
    }

    private void nic() {
        nkl nkl2 = SFGamelogicInfo.aai(this.arpc);
        String string = nkl2.getDisplayName();
        if (string == null) {
            string = "Unknown";
        }
        this.aroy.bdy(string);
        this.yet();
        this.wig();
    }

    private void nid() {
        this.nie();
        SFVector3 sFVector3 = this.nhs().aofz.obb();
        this.aroz.bdy(new nlj(sFVector3).fjh());
    }

    protected final void nie() {
        SFVector3 sFVector3 = this.nhs().aofz.obb();
        this.aai(new SFVector2(sFVector3.x, sFVector3.z));
    }

    private void bal(boolean bl) {
        this.nhs().aofz.oeb().aaa(bl, this.arow);
        this.nhs().cdri.usw().aaa(bl, this.clvi);
    }

    void wig() {
        qcv qcv2 = this.nhs().cdri;
        if (qcv2 == null || !qcv2.usx() || this.arpc == null) {
            this.clvh.bdy("");
            return;
        }
        int n = qci.akr(this.arpc.qdc(), this.arpc.qdd());
        if (n < 0) {
            this.clvh.bdy("");
            return;
        }
        String string = qcx.aab(qcv2.ehb(n));
        if (string == null) {
            this.clvh.bdy("");
            return;
        }
        int n2 = qcv2.ehc(n) - qcv2.usy();
        if (n2 < 0) {
            n2 = 0;
        }
        this.clvh.bdy(string.toUpperCase() + " (" + qcx.ehd(n2) + ")");
    }
}

