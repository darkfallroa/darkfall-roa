// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public final class icp
extends kay {
    public final hze appv;
    public final icz appw;
    public final lcq appx;
    public final kuh cfkc;
    private final lfp csys;
    private static final int csyt = 2;
    private final ndk csyu = new icq(this);
    private static final int cfke = 90;
    private static final int csyv = 3;
    private static final int csyw = 30;
    private static final int csyx = 0;
    private static final int csyy = 6;
    private static final int ckab = 28;
    private static final int ckac = 16;
    public final kuh ckad;
    private static final int ckae = 34;
    private static final int ckaf = 4;
    private final lft ckag;
    private kvo csyz;
    private static final SFColorRGBA csza = new SFColorRGBA(0.09411765f, 0.09411765f, 0.0627451f, 1.0f);
    private static final int cszb = 6;
    private static final int cszc = 3;
    private sdi cszd;
    private sdi csze;
    private boolean cszf;
    private final Map cszg = new HashMap();
    private kay ckah;
    private final ndk ckai = new icr(this);
    private final int appy;
    private SFRectangle appz;
    private SFRectangle cfkf;
    private SFRectangle apqa;
    private int apqb = -1;
    private String apqc = null;
    private String[] agbc = null;
    private final ndn apqd = new ics(this);
    private final ndn apqe = new ict(this);
    private final ndn apqf = new icu(this);
    private final ndn apqg = new icv(this);
    private final ndn apqh = new icw(this);
    private final ndn apqi = new icx(this);
    private final ndn apqj = new icy(this);
    private final ndn apqk = new qjw(this);
    private final ndn apql = new qgz(this);
    private final ndk cszh = new qyc(this);

    public icp(hze hze2, SFPoint sFPoint, SFSize sFSize) {
        super((kbr)((Object)hze2.apfn.apde), null, sFPoint, sFSize);
        this.agbc = hze2.apfn.apde.mfz().mle();
        this.appv = hze2;
        int n = hkc.allq.H;
        this.appy = n + this.appv.apfn.apde.axai.bbjq.bbrq.bbrx.pin() + this.appv.apfn.apde.axai.bbjq.bbrq.bbrx.pip();
        SFRectangle sFRectangle = this.mwo();
        this.appw = new icz(this.appv, sFRectangle.getLocation(), sFRectangle.getSize());
        sFRectangle = this.uzp();
        this.cfkc = new kuh((kbr)((Object)this.appv.apfn.apde), null, sFRectangle.getLocation(), sFRectangle.getSize(), this.appv.apfn.apde.axat.azng);
        this.csys = new lfp((kbr)((Object)this.appv.apfn.apde), null, new SFPoint(2, 2), new SFSize(sFRectangle.getSize().W - 4, sFRectangle.getSize().H - 4), SFControlButton.Mode.Click, this.appv.apfn.apde.awyx, "");
        this.cfkc.aal((SFComponent)this.csys);
        sFRectangle = this.mwn();
        this.appx = new lcq(this.appv, sFRectangle.getLocation(), sFRectangle.getSize());
        sFRectangle = this.vxb();
        this.ckad = new kuh((kbr)((Object)this.appv.apfn.apde), null, sFRectangle.getLocation(), sFRectangle.getSize(), this.appv.apfn.apde.axat.azng);
        nki nki2 = new nki(16, 16, "gui/chat_emotes/emote_button.dds", "gui/chat_emotes/emote_button.dds");
        this.ckag = new lft((kbr)((Object)this.appv.apfn.apde), null, new SFPoint((sFRectangle.getSize().W - 16) / 2, (sFRectangle.getSize().H - 16) / 2), new SFSize(16, 16), SFControlButton.Mode.Click, this.appv.apfn.apde.awyr, nki2);
        this.ckad.aal((SFComponent)this.ckag);
        if (this.ckad.psi() != null) {
            this.ckad.psi().bew(true);
        }
        this.csyz = new kvo((kbr)((Object)this.appv.apfn.apde), null, SFPoint.ZERO, sFSize, this.appv.apfn.apde.awtk.awmg);
        this.aal(this.csyz);
        this.cszd = new sdi(this.appv.apfn.apde, null, csza, 6);
        this.csze = new sdi(this.appv.apfn.apde, null, csza, 6);
        this.cszd.bew(true);
        this.csze.bew(true);
        this.aal((SFComponent)this.cszd);
        this.aal((SFComponent)this.csze);
        this.aal((SFComponent)this.appw);
        this.aal((SFComponent)this.cfkc);
        this.aal((SFComponent)this.appx);
        this.aal((SFComponent)this.ckad);
        this.bbp(true);
        this.uzq();
    }

    public List ybj() {
        ArrayList<SFComponent> arrayList = new ArrayList<SFComponent>();
        arrayList.add(this.csyz);
        if (this.cfkc.psi() != null) {
            arrayList.add(this.cfkc.psi());
        }
        for (int i = 0; i < this.appw.pnc(); ++i) {
            for (int j = 0; j < this.appw.pnd(); ++j) {
                SFComponent sFComponent = this.appw.aij(i, j);
                if (sFComponent instanceof kvo) {
                    arrayList.add(sFComponent);
                    continue;
                }
                if (!(sFComponent instanceof kay)) continue;
                for (SFComponent sFComponent2 : ((kay)sFComponent).oxp()) {
                    if (!(sFComponent2 instanceof kvo)) continue;
                    arrayList.add(sFComponent2);
                }
            }
        }
        return arrayList;
    }

    public void ybk() {
        int n = this.appv.mtl();
        if (n >= 0 && this.appv.cyc(n) != null) {
            this.appw.aav(this.appv.cyc(n));
        }
    }

    public void byu(boolean bl) {
        this.cszf = bl;
        this.appw.cas(!bl);
        for (kvo kvo2 : this.appw.yqo()) {
            this.aaa(kvo2, bl);
        }
        boolean bl2 = bl;
        this.cszd.bew(!bl2);
        this.csze.bew(!bl2);
        this.ybl();
        this.ybm();
    }

    private void ybl() {
        int n = this.appv.mtl();
        if (n < 0) {
            return;
        }
        hzc hzc2 = this.appv.cyc(n);
        if (hzc2 == null || hzc2.ybc() == null) {
            return;
        }
        kvo kvo2 = hzc2.ybc().psi();
        if (kvo2 != null) {
            this.aaa(kvo2, this.cszf);
        }
        hzc2.ybc().byt(this.cszf);
    }

    private void aaa(kvo kvo2, boolean bl) {
        if (bl) {
            if (!this.cszg.containsKey((Object)kvo2)) {
                this.cszg.put(kvo2, kvo2.pof());
            }
            kvo2.abw(new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.0f));
        } else if (this.cszg.containsKey((Object)kvo2)) {
            kvo2.abw((SFColorRGBA)this.cszg.remove((Object)kvo2));
        }
    }

    void ybm() {
        if (!this.cszf) {
            return;
        }
        SFRectangle sFRectangle = this.mwo();
        int n = this.appw.yqr();
        int n2 = Math.min(sFRectangle.W, Math.max(n, this.appw.yqm()));
        this.cszd.abn(sFRectangle.X, sFRectangle.Y, n2, n);
        this.csze.abn(sFRectangle.X, sFRectangle.Y + n + 3, sFRectangle.W, Math.max(1, sFRectangle.H - n - 3));
    }

    private void bbp(boolean bl) {
        this.appw.yqn().aaa(bl, (ndm)this.cszh);
        this.appx.aaa(bl, this.apqe, 27, SFKeyModifier.SetOfNone);
        this.appx.aaa(bl, this.apqd, 13, SFKeyModifier.SetOfNone);
        this.appx.aaa(bl, this.apqj, 40, SFKeyModifier.SetOfNone);
        this.appx.aaa(bl, this.apqk, 38, SFKeyModifier.SetOfNone);
        this.appx.aaa(bl, this.apqf, 9, SFKeyModifier.SetOfNone);
        this.appx.aaa(bl, this.apqg, 9, SFKeyModifier.SetOfShift);
        this.appx.aaa(bl, this.apqi, 9, SFKeyModifier.SetOfCtrl);
        this.appx.aaa(bl, this.apqh, 9, SFKeyModifier.SetOfShiftCtrl);
        this.appx.aaa(bl, this.apql, 87, SFKeyModifier.SetOfCtrl);
        this.appx.aaa(bl, this.apql, 115, SFKeyModifier.SetOfCtrl);
        this.ckag.pti().aaa(bl, (ndm)this.ckai);
        this.csys.pti().aaa(bl, (ndm)this.csyu);
    }

    private SFRectangle mwn() {
        if (this.appz == null) {
            this.appz = new SFRectangle();
            this.appz.H = this.appy;
        }
        this.appz.X = 96;
        this.appz.W = this.ovt() - 0 - 90 - 28 - 12;
        this.appz.Y = this.ovu() - this.appy - 0;
        return this.appz;
    }

    private SFRectangle vxb() {
        return new SFRectangle(this.ovt() - 0 - 28, this.ovu() - this.appy - 0, 28, this.appy);
    }

    private SFPoint vxc() {
        List list = hkc.vvz();
        int n = (list.size() + 4 - 1) / 4;
        if (n < 1) {
            n = 1;
        }
        int n2 = n * 34 + 8;
        int n3 = 144;
        return new SFPoint(this.ovt() - 3 - n3, this.ovu() - this.appy - 3 - n2);
    }

    private void vxd() {
        if (this.ckah == null || this.ckah.ovr()) {
            return;
        }
        if (this.ckah.own() || this.ckad.own()) {
            return;
        }
        this.ckah.bew(true);
    }

    void vxe() {
        if (this.ckah == null) {
            this.ckah = this.vxf();
        }
        boolean bl = !this.ckah.ovr();
        this.ckah.bew(bl);
        if (!bl) {
            this.ckah.abk(this.vxc());
            this.ckah.ovx();
        }
    }

    private kay vxf() {
        Object object;
        int n;
        List list = hkc.vvz();
        int n2 = (list.size() + 4 - 1) / 4;
        if (n2 < 1) {
            n2 = 1;
        }
        int n3 = 144;
        int n4 = n2 * 34 + 8;
        kay kay2 = new kay((kbr)((Object)this.appv.apfn.apde), null, this.vxc(), new SFSize(n3, n4));
        kvo kvo2 = new kvo((kbr)((Object)this.appv.apfn.apde), null, SFPoint.ZERO, new SFSize(n3, n4), this.appv.apfn.apde.awtk.awhl);
        kay2.aal((SFComponent)kvo2);
        kvo2.abw(new SFColorRGBA(new Color(20, 20, 20, 235)));
        SFColorRGBA sFColorRGBA = new SFColorRGBA(new Color(79, 68, 59, 255));
        int[][] nArrayArray = new int[][]{{0, 0, 144, 1}, {0, n4 - 1, n3, 1}, {0, 0, 1, n4}, {n3 - 1, 0, 1, n4}};
        for (n = 0; n < nArrayArray.length; ++n) {
            object = new kvo((kbr)((Object)this.appv.apfn.apde), null, new SFPoint(nArrayArray[n][0], nArrayArray[n][1]), new SFSize(nArrayArray[n][2], nArrayArray[n][3]), this.appv.apfn.apde.awtk.awhl);
            ((kuo)((Object)object)).abw(sFColorRGBA);
            kay2.aal((SFComponent)object);
        }
        for (n = 0; n < list.size(); ++n) {
            object = (String)list.get(n);
            nkh nkh2 = hkc.cfq((String)object);
            if (nkh2 == null) continue;
            int n5 = 4 + n % 4 * 34;
            int n6 = 4 + n / 4 * 34;
            lft lft2 = new lft((kbr)((Object)this.appv.apfn.apde), null, new SFPoint(n5, n6), new SFSize(28, 28), SFControlButton.Mode.Click, this.appv.apfn.apde.awyr, new nki(nkh2.btxx.W, nkh2.btxx.H, nkh2.btxv, nkh2.btxv));
            lft2.pti().aaa(true, (ndm)new qyd(this, (String)object));
            kay2.aal((SFComponent)lft2);
        }
        kay2.bew(true);
        this.aal((SFComponent)kay2);
        return kay2;
    }

    void cft(String string) {
        Object object = this.appx.mvl();
        if (((String)object).length() > 0 && !((String)object).endsWith(" ")) {
            object = (String)object + " ";
        }
        this.appx.bec((String)object + ":" + string + ": ");
        if (this.ckah != null) {
            this.ckah.bew(true);
        }
        this.bbo(true);
    }

    private SFRectangle uzp() {
        if (this.cfkf == null) {
            this.cfkf = new SFRectangle();
            this.cfkf.X = 0;
            this.cfkf.W = 90;
            this.cfkf.H = this.appy;
        }
        this.cfkf.Y = this.ovu() - this.appy - 0;
        return this.cfkf;
    }

    public void uzq() {
        int n = this.appv.mtl();
        Object object = "";
        if (n >= 0) {
            hzc hzc2 = this.appv.cyc(n);
            String string = hzc2.mtg();
            if (!string.startsWith("msg ") && !qjt.aac(string, this.agbc)) {
                string = "say";
                hzc2.cda(string);
            }
            if (string.startsWith("msg ")) {
                String string2 = string.substring("msg ".length());
                String string3 = string2.toLowerCase().replaceAll(" ", "_");
                if (!hzc2.aper.equals(string3)) {
                    object = "To " + string2;
                }
            } else {
                String string4 = qjt.ccu(string);
                if (string4 != null) {
                    if (string4.endsWith(" Chat")) {
                        string4 = string4.substring(0, string4.length() - " Chat".length());
                    }
                    object = string4;
                }
            }
        }
        this.ybl();
        this.csys.setText((String)object);
        this.csys.bew(((String)object).isEmpty());
    }

    private SFRectangle mwo() {
        if (this.apqa == null) {
            this.apqa = new SFRectangle();
            this.apqa.X = 0;
            this.apqa.Y = 0;
        }
        this.apqa.W = this.ovt();
        this.apqa.H = this.ovu() - this.appy - 3;
        if (hyl.cpl(this.appv.apfm)) {
            int n = this.appw != null && this.appw.yqr() > 0 ? this.appw.yqr() : 30;
            this.apqa.Y = -n;
            this.apqa.H += n;
        } else {
            this.apqa.Y = 0;
        }
        return this.apqa;
    }

    public void mwp() {
        this.appw.mwp();
        this.uzq();
    }

    public void aad(hzc hzc2) {
        this.appw.aad(hzc2);
    }

    public void aaj(hzc hzc2) {
        this.appw.aaj(hzc2);
    }

    public void lzw() {
        super.lzw();
        if (this.csyz != null) {
            this.csyz.aak(this.ovl());
        }
        this.appw.aak(this.mwo().getSize());
        this.cfkc.aai(this.uzp());
        this.appx.aai(this.mwn());
        this.ckad.aai(this.vxb());
        if (this.ckah != null) {
            this.ckah.abk(this.vxc());
        }
        this.ybm();
    }

    public void lyq() {
        super.lyq();
        this.vxd();
        if (this.cfkc.own()) {
            return;
        }
        if (this.appv.apfn.uzg()) {
            return;
        }
        if (!this.axfv.paf() && !this.appx.owp()) {
            this.bbo(true);
        }
    }

    void uzr() {
        int n = this.appv.mtl();
        if (n < 0) {
            return;
        }
        hzc hzc2 = this.appv.cyc(n);
        if (this.aal(hzc2)) {
            return;
        }
        List list = this.aam(hzc2);
        if (list.isEmpty()) {
            return;
        }
        String[] stringArray = new String[list.size()];
        ndk[] ndkArray = new ndk[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            stringArray[i] = qjt.ccr((String)list.get(i));
            String string = qjt.cct((String)list.get(i));
            ndkArray[i] = new rxs(this, string);
        }
        this.axfv.aaa(stringArray, ndkArray);
    }

    private boolean aal(hzc hzc2) {
        return hzc2.mtg().startsWith("msg ");
    }

    private List aam(hzc hzc2) {
        ArrayList<String> arrayList = qjt.acm(this.agbc);
        qju qju2 = hzc2.uzo();
        if (qju2 == null) {
            return arrayList;
        }
        Set set = qju2.uzf();
        if (set.isEmpty()) {
            return arrayList;
        }
        ArrayList<String> arrayList2 = new ArrayList<String>();
        for (String string : arrayList) {
            if (!set.contains(string)) continue;
            arrayList2.add(string);
        }
        return arrayList2.isEmpty() ? arrayList : arrayList2;
    }

    void cdb(String string) {
        int n = this.appv.mtl();
        if (n < 0) {
            return;
        }
        this.appv.cyc(n).cda(string);
        this.uzq();
    }

    public void bbo(boolean bl) {
        if (bl) {
            this.appx.owt();
        } else {
            this.appw.owt();
        }
    }

    public void lzy() {
        super.lzy();
        if (!this.owp() && this.ckah != null) {
            this.ckah.bew(true);
        }
        if (this.owp()) {
            this.appv.mtn();
        }
    }

    public void cnd() {
        super.cnd();
        this.mwp();
        this.appv.ybd();
    }

    public void cne() {
        this.bbp(false);
        super.cne();
    }

    void mwq() {
        int n = this.appv.mtl();
        if (n < 0) {
            return;
        }
        this.appv.cyc(n).mte();
    }

    boolean mwr() {
        String string = this.appx.mvl();
        if (!string.isEmpty()) {
            this.appv.apfq.ayo(string);
            this.appv.apfq.lzn();
        }
        this.appx.bec("");
        this.appv.bak(string);
        if (hyl.cpl(this.appv.apfm)) {
            this.ybn();
            return true;
        }
        if (this.appv.apfn.apde.mgd()) {
            this.bbo(!this.appv.apfn.apdf.mrr());
        } else if (this.appv.apfn.apdf.mrq()) {
            this.ybo();
        } else {
            this.bbo(true);
        }
        return true;
    }

    boolean mws() {
        if (hyl.cpl(this.appv.apfm)) {
            this.ybn();
            return true;
        }
        if (this.appv.apfn.apde.mgd()) {
            this.bbo(false);
        } else {
            this.ybo();
        }
        return true;
    }

    private void ybn() {
        int n;
        if (this.appv.apfn.yay() != null) {
            this.appv.apfn.yay().yhu();
        }
        if ((n = this.appv.mtl()) >= 0) {
            this.appv.apfn.aao(this.appv.cyc(n));
        }
        if (!this.appv.apfn.apde.mgd()) {
            this.ybo();
        }
    }

    private void ybo() {
        this.appv.apfn.apde.anux.aar(null);
    }

    private void cyp(int n) {
        int n2;
        String string = this.appx.mvl();
        if (string.isEmpty()) {
            string = "/";
        } else if (!string.startsWith("/")) {
            return;
        }
        string = string.substring(1);
        if (string.length() > 1 && string.charAt(string.length() - 1) == ' ') {
            string = string.substring(0, string.length() - 1);
        }
        if (this.apqb >= 0 && !string.equals(this.agbc[this.apqb])) {
            this.apqb = -1;
            this.apqc = null;
        }
        if (this.apqc == null) {
            this.apqc = string;
            n2 = n < 0 ? this.agbc.length - 1 : 0;
            this.apqb = n2;
        } else {
            n2 = this.apqb;
            this.apqb += n < 0 ? -1 : 1;
        }
        if (this.apqb >= this.agbc.length) {
            this.apqb = 0;
        } else if (this.apqb < 0) {
            this.apqb = this.agbc.length - 1;
        }
        while (!this.agbc[this.apqb].startsWith(this.apqc)) {
            this.apqb += n < 0 ? -1 : 1;
            if (this.apqb >= this.agbc.length) {
                this.apqb = 0;
            } else if (this.apqb < 0) {
                this.apqb = this.agbc.length - 1;
            }
            if (this.apqb != n2) continue;
            return;
        }
        this.appx.bec("/" + this.agbc[this.apqb] + " ");
        this.appx.cyj(this.appx.mvl().length());
    }

    boolean mwt() {
        return this.ejz(1);
    }

    boolean mwu() {
        return this.ejz(-1);
    }

    private boolean ejz(int n) {
        String string = this.appx.mvl();
        if (string != null && string.length() > 1 && string.startsWith("/")) {
            this.cyp(n);
            return true;
        }
        this.ejg(n);
        return true;
    }

    private void ejg(int n) {
        int n2 = this.appv.mtl();
        if (n2 < 0) {
            return;
        }
        hzc hzc2 = this.appv.cyc(n2);
        if (this.aal(hzc2)) {
            return;
        }
        List list = this.aam(hzc2);
        if (list.isEmpty()) {
            return;
        }
        String string = qjt.ccv(hzc2.mtg());
        int n3 = list.indexOf(string);
        int n4 = n3 < 0 ? 0 : Math.floorMod(n3 + n, list.size());
        hzc2.cda(qjt.cct((String)list.get(n4)));
        this.uzq();
    }

    boolean mwv() {
        this.appw.mxa();
        return true;
    }

    boolean mww() {
        this.appw.mwz();
        return true;
    }

    boolean mwx() {
        String string = this.appx.mvl();
        this.appv.apfq.ayo(string);
        this.appx.bec(this.appv.apfq.cwt(1));
        this.appx.cyj(this.appx.mvl().length());
        return true;
    }

    boolean mwy() {
        String string = this.appx.mvl();
        this.appv.apfq.ayo(string);
        this.appx.bec(this.appv.apfq.cwt(-1));
        this.appx.cyj(this.appx.mvl().length());
        return true;
    }
}

