// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.util.SFDimension;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jbe
extends kay
implements jzv {
    private static final SFSize atdq = new SFSize(64, 64);
    private static final nkh atdr = new nkh(32, 32, "gui/hotbar_tile.dds", true, true);
    private static final int[] atds = new int[]{SFResourceConstants.ugx, SFResourceConstants.ulo};
    protected kcc aqhu;
    protected SFSize aqhw;
    private SFSize aqid;
    private final boolean cuyq;
    private final ndk atdt = new jbf(this);
    private final ndk atdu = new jbg(this);
    private final ndk atdv = new jbh(this);
    private boolean Initialized;
    private int aqia;
    private int aqib;
    private lmr alpx;
    private List aqif = new ArrayList();
    private final SFPoint atdw = new SFPoint(2, 2);
    private static final SFSize atdx = new SFSize(16, 16);
    private List atdy = new ArrayList();
    private List atdz = new ArrayList();

    public jbe(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, int n2) {
        this(sFGuiDarkfall, string, sFPoint, n, n2, atdq, atdr);
        LocalCombatHud.slots(this, sFGuiDarkfall);
    }

    public jbe(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, int n2, SFSize sFSize, nkh nkh2) {
        this(sFGuiDarkfall, string, sFPoint, n, n2, sFSize, nkh2, false);
        LocalCombatHud.slots(this, sFGuiDarkfall);
    }

    public jbe(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, int n, int n2, SFSize sFSize, nkh nkh2, boolean bl) {
        super((kbr)((Object)sFGuiDarkfall), string, sFPoint, new SFSize(sFSize.W * (bl ? n2 : n), sFSize.H * (bl ? n : n2)));
        int n3;
        this.cuyq = bl;
        this.aqid = sFSize;
        this.aqia = n;
        this.aqib = n2;
        int n4 = bl ? n2 : n;
        int n5 = bl ? n : n2;
        this.aqhu = new kcc(new SFSize(1 + n4, 1 + n5), null);
        this.aqhw = new SFSize(n4, n5);
        this.aqhu.aaa(SFDimension.VERTICAL, 0, 0);
        this.aqhu.aaa(SFDimension.HORIZONTAL, 0, 0);
        for (n3 = 0; n3 < n5; ++n3) {
            this.aqhu.aaa(SFDimension.VERTICAL, 1 + n3, sFSize.H);
        }
        for (n3 = 0; n3 < n4; ++n3) {
            this.aqhu.aaa(SFDimension.HORIZONTAL, 1 + n3, sFSize.W);
        }
        for (n3 = 0; n3 < n4; ++n3) {
            for (int i = 0; i < n5; ++i) {
                kvo kvo2 = new kvo(this.axfv, null, new SFPoint(n3 * sFSize.W, i * sFSize.H), new SFSize(sFSize.W, sFSize.H), nkh2);
                this.aal(kvo2);
            }
        }
        this.nsg();
        LocalCombatHud.slots(this, sFGuiDarkfall);
    }

    private jqw nse() {
        return this.nsi().aogh;
    }

    public final int aad(SFDimension sFDimension, int n) {
        if (n < 0 || n >= this.aqhw.aaf(sFDimension) * this.aqid.aaf(sFDimension)) {
            return -1;
        }
        return n /= this.aqid.aaf(sFDimension);
    }

    public final SFPoint aav(SFPoint sFPoint) {
        int n = this.aad(SFDimension.HORIZONTAL, sFPoint.X);
        int n2 = this.aad(SFDimension.VERTICAL, sFPoint.Y);
        if (n == -1 || n2 == -1) {
            return null;
        }
        return this.cuyq ? new SFPoint(n2, n) : new SFPoint(n, n2);
    }

    private SFPoint arm(int n, int n2) {
        return this.cuyq ? new SFPoint(n2 * this.aqid.W, n * this.aqid.H) : new SFPoint(n * this.aqid.W, n2 * this.aqid.H);
    }

    hjr arn(int n, int n2) {
        return (hjr)(this.cuyq ? this.aqhu.ahp(n2 + 1, n + 1) : this.aqhu.ahp(n + 1, n2 + 1));
    }

    public final hjr aro(int n, int n2) {
        return this.arn(n, n2);
    }

    protected boolean yju() {
        return true;
    }

    protected void aae(int n, int n2, int n3, int n4) {
        this.nse().aai(n, n2, n3, n4);
        this.mzy();
    }

    public boolean aaa(hjr hjr2, boolean bl) {
        kay kay2 = this.nsh().anuw.otp();
        SFPoint sFPoint = this.ovk();
        SFPoint sFPoint2 = this.aav(sFPoint);
        if (sFPoint2 != null) {
            if (!bl) {
                hjr2.aad(kay2);
                hjr2.abk(this.nsh().anuw.otq());
                this.aae(sFPoint2.Y, sFPoint2.X, hjr2.alhk, hjr2.alhl);
            }
            return true;
        }
        return false;
    }

    public boolean aab(iot iot2, boolean bl) {
        SFPoint sFPoint = this.ovk();
        SFPoint sFPoint2 = this.aav(sFPoint);
        if (sFPoint2 != null) {
            if (!jbe.aaa(this.nsh(), iot2)) {
                return false;
            }
            if (!bl) {
                this.aaa(sFPoint2.Y, sFPoint2.X, iot2.aric);
                return false;
            }
            kay kay2 = (kay)this.aaa(this.ovk(), kay.class);
            if (kay2 != null && kay2 instanceof hjr) {
                hjr hjr2 = (hjr)kay2;
                hjr2.aaa(iot2, bl);
                iot2.ovx();
            }
            return true;
        }
        if (!bl) {
            // empty if block
        }
        return false;
    }

    public static String fpo(int n) {
        if (SFGuiDarkfall.anuk == null || n >= lll.bdcj.length) {
            return "";
        }
        lmn lmn2 = SFGuiDarkfall.anuk.aaj((lmi)lll.bdcj[n][0]);
        String string = lmn2 == null ? null : jjo.aaa((lmn)lmn2);
        return string == null ? "" : string;
    }

    public static boolean aaa(SFGuiDarkfall sFGuiDarkfall, iot iot2) {
        if (iot2.aric == null) {
            return false;
        }
        if (!iot2.arip.ftt()) {
            return false;
        }
        if (!sFGuiDarkfall.mfz().aofz.aumq.aad(iot2.aric)) {
            return false;
        }
        for (int n : atds) {
            if (!SFGamelogicInfo.sby().adz(iot2.arip.Type, n)) continue;
            return true;
        }
        return false;
    }

    protected void aaa(int n, int n2, hrv hrv2) {
        this.nse().aac(n, n2, hrv2);
    }

    public boolean aab(SFComponent sFComponent) {
        assert (this.Initialized);
        if (sFComponent instanceof hjr) {
            return true;
        }
        return sFComponent instanceof iot;
    }

    public void mot() {
    }

    public void mou() {
    }

    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.nac();
        this.nad();
        this.mzy();
        LocalCombatHud.slots(this, (SFGuiDarkfall)((Object)this.axfv));
    }

    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    protected hrv afv(int n, int n2) {
        return this.nse().afv(n, n2);
    }

    public void lyq() {
        super.lyq();
    }

    public void lyr() {
        super.lyr();
    }

    public void lzu() {
        assert (this.Initialized);
        SFPoint sFPoint = this.ovk();
        SFPoint sFPoint2 = this.aav(sFPoint);
        if (sFPoint2 != null) {
            boolean bl;
            LinkedList<kdu> linkedList = new LinkedList<kdu>();
            nkh nkh2 = null;
            SFGuiItemClass sFGuiItemClass = this.afx(sFPoint2.Y, sFPoint2.X);
            boolean bl2 = bl = sFGuiItemClass == null;
            if (bl) {
                linkedList.add(new kdu(this.nsh().axbn, nfb.bqva.fjh()));
                linkedList.add(new kdu(this.nsh().axbq, nfb.bqvb.fjh()));
            } else if (((SFControlButton)this.atdy.get(sFPoint2.X)).ovz()) {
                linkedList.add(new kdu(this.nsh().axbn, nfb.bqvh.fjh()));
                linkedList.add(new kdu(this.nsh().axbq, nfb.bqvi.fjh()));
                this.axfv.aaa(null, linkedList);
                nkh2 = new nkh(new SFSize(16, 16), "gui/border/hotbar/cycle_bar/cycle_bar_options.dds");
            } else {
                hrv hrv2 = this.afv(sFPoint2.Y, sFPoint2.X);
                if (hrv2 instanceof hsf && sFGuiItemClass instanceof hsa) {
                    this.nsh();
                    lmn lmn2 = SFGuiDarkfall.anuk.aaj((lmi)lll.bdcj[sFPoint2.X][sFPoint2.Y]);
                    String string = lmn2 == null ? null : nfb.brcd.aad(new nlg[]{lmn2.qgx()}).fjh();
                    this.axfv.aaa((nkh)null, sdt.aaa((SFGuiDarkfall)this.nsh(), (hsa)((hsa)sFGuiItemClass), (String)string));
                    return;
                }
                this.nsh().aaa(hrv2, sFGuiItemClass, linkedList);
                nkh2 = sFGuiItemClass.fja();
                lml lml2 = lll.bdcj[sFPoint2.X][sFPoint2.Y];
                this.nsh();
                lmn lmn3 = SFGuiDarkfall.anuk.aaj((lmi)lml2);
                if (lmn3 != null) {
                    nlg nlg2 = lmn3.qgx();
                    nlg nlg3 = nfb.brcd.aad(new nlg[]{nlg2});
                    linkedList.add(new kdu(this.nsh().axba, nlg3.fjh()));
                }
            }
            this.axfv.aaa(nkh2, linkedList);
            return;
        }
        LinkedList<kdu> linkedList = new LinkedList<kdu>();
        linkedList.add(new kdu(this.nsh().axba, nfb.bquq.fjh()));
        this.axfv.aaa(null, linkedList);
    }

    private void nsf() {
        SFPoint sFPoint = this.ovk();
        SFPoint sFPoint2 = this.aav(sFPoint);
        int n = -1;
        if (sFPoint2 != null && this.nse().agj(sFPoint2.Y, sFPoint2.X) != null) {
            n = sFPoint2.X;
        }
        for (int i = 0; i < this.atdy.size(); ++i) {
            boolean bl = i != n;
            SFControlButton sFControlButton = (SFControlButton)this.atdy.get(i);
            sFControlButton.bew(bl);
            if (bl) continue;
            sFControlButton.ovx();
        }
    }

    public void mug() {
        assert (this.Initialized);
        this.nsf();
        super.mug();
    }

    public void muh() {
        assert (this.Initialized);
        this.nsf();
        super.muh();
    }

    public void lxy() {
        assert (this.Initialized);
        this.nsf();
        super.lxy();
    }

    public void mzy() {
        for (kyq kyq2 : this.aqif) {
            kyq2.ous();
        }
        this.aqif = new ArrayList();
        this.alpx = SFGuiDarkfall.anuk;
        for (int i = 0; i < this.aqia; ++i) {
            for (int j = 0; j < this.aqib; ++j) {
                SFPoint sFPoint = this.arm(i, j);
                this.aqif.add(this.aaa(i, j, new SFPoint(sFPoint.X + this.atdw.X, sFPoint.Y + this.atdw.Y), new SFSize(this.aqid.W * 9 / 10, this.aqid.H / 2)));
            }
        }
    }

    private kyq aaa(int n, int n2, SFPoint sFPoint, SFSize sFSize) {
        lml lml2;
        String string = "";
        if (n < lll.bdcj.length && n2 < lll.bdcj.length) {
            lml2 = lll.bdcj[n][n2];
            lmn lmn2 = this.alpx.aaj((lmi)lml2);
            string = jjo.aaa((lmn)lmn2);
        }
        lml2 = new kyq(this.axfv, null, sFPoint, sFSize, this.nsh().awzh, String.valueOf(string));
        this.aal((SFComponent)lml2);
        return lml2;
    }

    public void nsg() {
        for (int i = 0; i < this.aqia; ++i) {
            for (int j = 0; j < this.aqib; ++j) {
                SFControlButton sFControlButton = this.aaf(atdx);
                SFPoint sFPoint = this.cuyq ? this.arm(i, j) : new SFPoint(this.aqid.W * i, 0);
                sFControlButton.ahl(sFPoint.X + this.aqid.W - jbe.atdx.W, sFPoint.Y + this.aqid.H - jbe.atdx.H);
                this.aal((SFComponent)sFControlButton);
                sFControlButton.bew(true);
                this.atdy.add(sFControlButton);
            }
        }
    }

    SFControlButton aaf(SFSize sFSize) {
        return new lft(this.axfv, null, SFPoint.ZERO, new SFSize(sFSize.W, sFSize.H), SFControlButton.Mode.Click, this.nsh().awyr, this.nsh().annr.anil);
    }

    public void mpr() {
        super.mpr();
    }

    protected final SFGuiDarkfall nsh() {
        return (SFGuiDarkfall)((Object)this.axfv);
    }

    protected final SFGuiManagerDarkfall nsi() {
        return this.nsh().mfz();
    }

    protected SFGuiItemClass afx(int n, int n2) {
        return this.nse().agj(n, n2);
    }

    protected void nac() {
        for (int i = 0; i < this.aqib; ++i) {
            for (int j = 0; j < this.aqia; ++j) {
                hjr hjr2 = this.arn(i, j);
                SFGuiItemClass sFGuiItemClass = this.afx(i, j);
                if (sFGuiItemClass == null != (hjr2 == null)) {
                    hjr2 = this.aac(sFGuiItemClass, i, j);
                    if (hjr2 != null) {
                        this.aal((SFComponent)hjr2);
                    }
                    if (this.cuyq) {
                        this.aqhu.aab(j + 1, i + 1, (SFComponent)hjr2);
                    } else {
                        this.aqhu.aab(i + 1, j + 1, (SFComponent)hjr2);
                    }
                }
                if (hjr2 == null) continue;
                hjr2.imx();
            }
        }
    }

    protected hjr aac(SFGuiItemClass sFGuiItemClass, int n, int n2) {
        return sFGuiItemClass == null ? null : new hjr(this.nsh(), null, SFPoint.ZERO, this.aqid, this.nsh().awyr, n, n2);
    }

    protected void nad() {
        int n = this.nse().avoz.sti();
    }

    protected void bal(boolean bl) {
        this.nse().oph().aaa(bl, (ndm)this.atdt);
        this.nse().avoz.sqw().aaa(bl, (ndm)this.atdu);
        this.nse().opj().aaa(bl, (ndm)this.atdv);
        this.bdi(bl);
    }

    protected void bdi(boolean bl) {
        if (bl) {
            int n = 0;
            while (n < this.atdy.size()) {
                int n2 = n++;
                jbi jbi2 = new jbi(this, n2);
                ((SFControlButton)this.atdy.get(n2)).pti().aaa(true, (ndm)jbi2);
                this.atdz.add(jbi2);
            }
        } else {
            for (int i = 0; i < this.atdy.size(); ++i) {
                ndk ndk2 = (ndk)this.atdz.get(i);
                ((SFControlButton)this.atdy.get(i)).pti().aaa(false, (ndm)ndk2);
            }
            this.atdz.clear();
        }
    }
}

