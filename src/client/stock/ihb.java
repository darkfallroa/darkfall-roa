// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentEmotePanel$Tab;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ihb
extends kpb {
    private static final Set aqfm = new HashSet();
    private static final int aqfn = 8;
    private static final int aqfo = 30;
    private static final int aqfp = 2;
    private static final int aqfq = 160;
    private static final int aqfr = 160;
    private static final int aqfs = 80;
    private static final int aqft = 80;
    private static final int aqfu = 8;
    final SFGuiDarkfall aqfv;
    final lmr aqfw;
    private final ixk aqfx;
    private kdw alqk;
    private nfm aqfy;
    private final kag cthp = new ihc(this);
    private boolean cthq;
    private final ndk cthr = new ihd(this);
    private final ndk aqfz = new rdd(this);
    private kag cths;
    private kag ctht;
    private kag cthu;
    private kag cthv;
    private kag cthw;
    private kag cthx;

    private kag aaa(SFComponentEmotePanel$Tab sFComponentEmotePanel$Tab) {
        switch (sFComponentEmotePanel$Tab.ordinal()) {
            case 1: {
                return this.ctht;
            }
            case 2: {
                return this.cthu;
            }
            case 3: {
                return this.cthv;
            }
            case 4: {
                return this.cthw;
            }
            case 5: {
                return this.cthx;
            }
        }
        return this.cths;
    }

    public void aab(SFComponentEmotePanel$Tab sFComponentEmotePanel$Tab) {
        kag kag2 = this.aaa(sFComponentEmotePanel$Tab);
        for (int i = 0; i < this.aqfx.yqs(); ++i) {
            if (this.aqfx.frr(i) == null || this.aqfx.frr((int)i).bbtp != kag2) continue;
            this.aqfx.czy(i);
            return;
        }
    }

    public SFComponentEmotePanel$Tab ycl() {
        kag kag2 = this.aqfx.ppz();
        for (SFComponentEmotePanel$Tab sFComponentEmotePanel$Tab : SFComponentEmotePanel$Tab.values()) {
            if (this.aaa(sFComponentEmotePanel$Tab) != kag2) continue;
            return sFComponentEmotePanel$Tab;
        }
        return null;
    }

    public ihb(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axat);
        this.aqfv = sFGuiDarkfall;
        this.aqfw = SFGuiDarkfall.anuk;
        this.aqfx = new ixk(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.axco, false, false);
        this.aal(this.aqfx);
        this.cths = new ihk(this, nfb.bqwz.fjh(), null);
        this.aqfx.aaa(this.cths);
        this.ctht = new ihe(this, nfb.bqxe.fjh());
        this.aqfx.aaa(this.ctht);
        this.cthu = new ryr(this);
        this.aqfx.aaa(this.cthu);
        if (rcq.wmz()) {
            this.aqfx.aaa(this.cthp);
            this.cthq = true;
        }
        this.cthv = new rys(this);
        this.aqfx.aaa(this.cthv);
        this.cthw = new ryt(this);
        this.aqfx.aaa(this.cthw);
        this.cthx = new ryu(this);
        this.aqfx.aaa(this.cthx);
        this.aqfx.czy(0);
        this.aqfv.mfz().clkq.amf(0, 0);
        this.mzt();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mzt();
    }

    @Override
    public void cnd() {
        super.cnd();
        rcq.cljf.aaa(true, this.cthr);
        this.ycm();
    }

    @Override
    public void cne() {
        rcq.cljf.aaa(false, this.cthr);
        if (this.alqk != null) {
            this.mad();
        }
        super.cne();
    }

    void ycm() {
        boolean bl = rcq.wmz();
        if (bl == this.cthq) {
            return;
        }
        this.cthq = bl;
        if (bl) {
            kag kag2 = this.aqfx.ppz();
            this.aqfx.aaa(this.cthp, 3);
            int n = 0;
            while (kag2 != null && this.aqfx.frr(n) != null) {
                if (this.aqfx.frr((int)n).bbtp == kag2) {
                    this.aqfx.czy(n);
                    break;
                }
                ++n;
            }
            return;
        }
        kag kag3 = this.aqfx.ppz();
        this.aqfx.aab(this.cthp);
        int n = 0;
        while (kag3 != null && kag3 != this.cthp && this.aqfx.frr(n) != null) {
            if (this.aqfx.frr((int)n).bbtp == kag3) {
                this.aqfx.czy(n);
                break;
            }
            ++n;
        }
    }

    private void mzt() {
        int n = 8;
        int n2 = 8;
        int n3 = this.ovt() - 16;
        int n4 = this.ovu() - 16;
        if (n3 < 1 || n4 < 1) {
            return;
        }
        this.aqfx.aai(new SFRectangle(n, n2, n3, n4));
    }

    void aaa(nfm nfm2) {
        if (nfm2 == null || nfm2.bsyu <= 0) {
            return;
        }
        SFGUID sFGUID = this.aqfv.mfz().aofz.aumn;
        if (sFGUID == null) {
            return;
        }
        fdz fdz2 = (fdz)this.aqfv.bcby.chs(16643);
        fdz2.aal(net.bpct);
        fdz2.bfa(sFGUID);
        fdz2.glg = nfm2.bsyu;
        fdz2.agvm = false;
        fdz2.agvn = true;
        this.aqfv.mfz().aofz.abz(fdz2);
    }

    void aab(nfm nfm2) {
        if (this.alqk != null || nfm2 == null || nfm2.clld.length() > 0 && !rcq.cgr(nfm2.clld)) {
            return;
        }
        this.aqfy = nfm2;
        kee kee2 = this.aqfv.axcu;
        SFSize sFSize = this.aqfv.annr.amub.aau(kee2.axud.piq());
        this.alqk = new kdw((kbr)this.aqfv, null, this.aqfv.axln.ovw().getPointToCenter(sFSize), sFSize, kee2, new kea[0]);
        nlg nlg2 = nfb.bqxd.aad(new nly(nfm2.bsyt));
        ivn ivn2 = new ivn(this.aqfv, null, SFPoint.ZERO, this.aqfv.annr.amub, this.aqfv.anop, nlg2, null);
        this.alqk.aaz(ivn2);
        ivn2.oux().aaa(true, this.aqfz);
        this.aqfv.aaa("Emote Binding Prompt", (SFComponent)this.alqk);
        this.alqk.owt();
    }

    void mzu() {
        if (this.alqk == null) {
            return;
        }
        ivn ivn2 = (ivn)this.alqk.pcu();
        lmn lmn2 = ivn2.nnp() ? ivn2.nno() : null;
        nfm nfm2 = this.aqfy;
        this.alqk = null;
        this.aqfy = null;
        if (lmn2 == null || nfm2 == null) {
            return;
        }
        this.aqfv.mfz().aad("bind " + lmn2.qgy() + " " + nfm2.bsyt, null, "");
    }

    private void mad() {
        if (this.alqk == null) {
            return;
        }
        this.aqfv.aav(this.alqk);
        this.alqk = null;
    }

    static String bav(String string) {
        if (string == null || string.length() == 0) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder(string.length());
        boolean bl = true;
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            if (c == '_' || c == '-') {
                stringBuilder.append(' ');
                bl = true;
                continue;
            }
            if (bl) {
                stringBuilder.append(Character.toUpperCase(c));
                bl = false;
                continue;
            }
            stringBuilder.append(c);
        }
        return stringBuilder.toString();
    }

    static List baw(String string) {
        assert (string == null);
        ArrayList<nfm> arrayList = new ArrayList<nfm>();
        for (nfm nfm2 : SFGamelogicInfo.sdf().values()) {
            if (nfm2 == null || nfm2.bsys <= 0 || nfm2.bsyt == null || nfm2.bsyt.length() == 0 || nfm2.bsyt.indexOf("NOT-IN-YET") >= 0 || aqfm.contains(nfm2.bsyt)) continue;
            arrayList.add(nfm2);
        }
        Collections.sort(arrayList, new ryv());
        return arrayList;
    }

    static {
        aqfm.add("warcry");
    }
}

