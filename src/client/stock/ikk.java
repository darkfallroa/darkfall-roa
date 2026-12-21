// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ikk
extends kub {
    private static final SFSize aqqm = new SFSize(0, 4);
    private static final int aqqn = 450;
    private final ndk aqqo = new ikl(this);
    static final kuw aqqp = new kuw(nfb.bqla);
    private static final kuw aqqq = new kuw(nfb.bqlb, true);
    private static final kuw aqqr = new kuw(nfb.bqlc);
    private final SFGUID aqqs;
    private final kuh aqqt;
    List aqqu;
    private final List aqqv;
    iku aqqw;
    private final ndk aqqx = new ikm(this);
    private final ndk aqqy = new ikn(this);
    private final ndk aqqz = new iko(this);
    private final ndk aqra = new ikp(this);
    boolean Initialized;
    boolean aoqe;
    kdw apbi;
    private final lev aqrb;
    private final jaf aqrc;
    private final iks aqrd;
    private final nky aqre = new nky();

    @Override
    public boolean cww(int n) {
        this.aqrb.ddz(n);
        return true;
    }

    void bay(String string) {
        this.nbr().aaa(string, null, new kuw[]{aqqr}, null, aqqr, aqqr, this.aqqo);
    }

    public ikk(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, SFGUID sFGUID) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, new SFSize(1, 2), SFPoint.ZERO);
        assert (sFGUID != null);
        this.aqqs = sFGUID;
        this.aac(SFDimension.HORIZONTAL, 0, 360);
        this.aac(SFDimension.VERTICAL, 0, 300);
        this.aac(SFDimension.VERTICAL, 1, sFGuiDarkfall.annr.amtx);
        int n = ikk.aqqm.W;
        int n2 = ikk.aqqm.H;
        jal jal2 = new jal(sFGuiDarkfall.axch, 16, sFGuiDarkfall.awub, sFGuiDarkfall.awub, sFGuiDarkfall.awts, sFGuiDarkfall.awuc, jze.awqk);
        this.aqrd = new iks(sFGuiDarkfall.axav, sFGuiDarkfall.axad, jal2, sFGuiDarkfall.awyx);
        this.aqrb = new lev(this.axfv, null, new SFPoint(n, n2), SFSize.btwg, this.aqrd.aqrq);
        n2 += this.aqrb.ovu();
        n2 += ikk.aqqm.H;
        this.aqrc = new jaf(this.nbr(), null, SFPoint.ZERO, SFSize.btwg, this.aqrd.aqrr, this.aqre);
        this.aqrb.pvk().ouf().aaa(this.aqrc);
        this.aac(0, 0, this.aqrb);
        this.aar(this.aqrb);
        this.aqqt = new kuh(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.axar);
        this.aac(1, 0, this.aqqt);
        this.aqqv = ner.rzj();
        this.nbp();
        int n3 = 4;
        int n4 = 64;
        int n5 = 64;
        int n6 = 464;
        int n7 = 40;
        int n8 = 4;
        int n9 = (n6 - (n8 * n4 + (n8 - 1) * n7)) / 2;
        lfe lfe2 = new lfe(sFGuiDarkfall.awyw, sFGuiDarkfall.awtk.awjo);
        for (int i = 0; i < 4; ++i) {
            int n10 = n9 + (n4 + n7) * i;
            int n11 = -1;
            String string2 = nfb.bqmn.fjh();
            nkh nkh2 = nkh.btxu;
            if (i < this.aqqu.size()) {
                nkh2 = ((hsc)this.aqqu.get((int)i)).aobs.fja();
                n11 = ((hsc)this.aqqu.get((int)i)).aobs.Type;
                string2 = nfb.bqmm.fjh();
            }
            iku iku2 = new iku(this);
            ikt ikt2 = new ikt(this, iku2);
            ikr ikr2 = new ikr(this, sFGuiDarkfall, null, new SFPoint(n10, n3), new SFSize(n4, n5), SFControlButton$Mode.Click, lfe2, nkh2);
            ikr2.pti().aaa(true, ikt2);
            ikr2.bga(false);
            ikr2.ResourceType = n11;
            this.aqqt.aal(ikr2);
            SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, "jalla", new SFPoint(n10, n3 + n5 + 2), new SFSize(64, 16), this.nbr().awwd, string2);
            this.aqqt.aal(sFComponentText);
            iku2.aqrw = ikr2;
            iku2.ResourceType = n11;
            iku2.aqrx = sFComponentText;
            this.aqqv.add(iku2);
        }
    }

    void nbo() {
        Object object;
        assert (this.aqqv != null);
        ArrayList arrayList = new ArrayList(this.aqqv);
        ArrayList arrayList2 = new ArrayList(this.aqqu);
        Iterator iterator = arrayList.iterator();
        block0: while (iterator.hasNext()) {
            iku iku2 = (iku)iterator.next();
            object = arrayList2.iterator();
            while (object.hasNext()) {
                hsc hsc2 = (hsc)object.next();
                if (iku2.ResourceType != hsc2.aobs.Type) continue;
                iterator.remove();
                object.remove();
                continue block0;
            }
        }
        int n = arrayList.size();
        for (int i = 0; i < n; ++i) {
            object = (iku)arrayList.get(i);
            int n2 = -1;
            nkh nkh2 = nkh.btxu;
            String string = nfb.bqmn.fjh();
            if (i < arrayList2.size()) {
                nkh2 = ((hsc)arrayList2.get((int)i)).aobs.fja();
                n2 = ((hsc)arrayList2.get((int)i)).aobs.Type;
                string = nfb.bqmm.fjh();
            }
            ((iku)object).aqrw.aak(nkh2);
            ((iku)object).ResourceType = n2;
            ((iku)object).aqrw.ResourceType = n2;
            ((iku)object).aqrx.bdx(string);
        }
    }

    void nbp() {
        this.aqqu = ner.rzj();
        Collection collection = this.nbq().aofz.aumq.mmo();
        for (hrv hrv2 : collection) {
            if (!(hrv2 instanceof hsc)) continue;
            hsc hsc2 = (hsc)hrv2;
            if (!SFResourceConstants.buf(hsc2.mjw().Type)) continue;
            this.aqqu.add(hsc2);
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
        this.mrg();
        this.mtv();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        if (this.apbi != null) {
            this.nbm();
        }
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        super.lzw();
    }

    @Override
    public void lzu() {
        assert (this.Initialized);
        hry hry2 = (hry)this.aqrc.prl();
        if (hry2 != null) {
            hsc hsc2 = this.aal(hry2);
            this.aal(hsc2);
        }
        super.lzu();
    }

    void aal(hrv hrv2) {
        if (hrv2 != null) {
            LinkedList linkedList = new LinkedList();
            this.nbj().aaa(hrv2, hrv2.aobs, linkedList);
            this.axfv.aaa(hrv2.aobs.fja(), linkedList);
            return;
        }
    }

    hsc mtw() {
        hry hry2 = (hry)this.aqrc.prk();
        if (hry2 == null) {
            return null;
        }
        if (!this.aqre.aca(hry2)) {
            return null;
        }
        hsc hsc2 = this.aal(hry2);
        if (hsc2 == null) {
            return null;
        }
        return hsc2;
    }

    private final hsc aal(hry hry2) {
        ngx ngx2 = SFGamelogicInfo.sby().dxj(hry2.Type);
        if (ngx2 == null) {
            return null;
        }
        hsc hsc2 = (hsc)hry2.aaa(null, SFGUID.DUMMY_GUID);
        cen cen2 = (cen)SFResourceConstants.vib.get(hry2.Type);
        if (cen2 != null) {
            hsc2.aaa(cen2);
        }
        return hsc2;
    }

    void mrg() {
        int n = this.ovu() - this.nbr().annr.amtx;
        this.aqrb.ahm(this.ovt(), n);
        int n2 = this.aqrb.pvk().ouf().otl().W;
        if (n2 < 450) {
            n2 = 450;
        }
        this.aqrc.dau(n2);
    }

    private SFGuiDarkfall nbj() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall nbq() {
        return this.nbj().mfz();
    }

    void aak(hsc hsc2) {
        int n;
        if (this.aqqw == null) {
            return;
        }
        if (this.aoqe) {
            return;
        }
        if (!this.nbq().mla() && hsc2.aobs.Type == SFResourceConstants.uiy) {
            this.bay(nfb.brbk.fjh());
            return;
        }
        if (this.aqqu != null) {
            for (Comparable comparable : this.aqqu) {
                if (((hsc)comparable).aobs.Type != hsc2.aobs.Type) continue;
                this.bay(nfb.brbj.fjh());
                return;
            }
        }
        if ((n = this.aqqw.ResourceType) == -1) {
            comparable = hsc2.mia();
            float f = 0.0f;
            switch (this.aqqu.size()) {
                case 1: {
                    f = 100.0f;
                    break;
                }
                case 2: {
                    f = 1000.0f;
                    break;
                }
                default: {
                    return;
                }
            }
            nlv nlv2 = new nlv(f);
            if (!this.nbq().aofz.bca(Float.toString(f))) {
                this.bay(nfb.brbi.aad(nlv2).fjh());
                return;
            }
            this.apbi = this.nbr().aaa(nfb.brbf.aad(new nlg[]{comparable, nlv2}).fjh(), null, new kuw[]{aqqp, aqqq}, new ikq(hsc2), aqqp, aqqq, this.aqqx);
        } else {
            comparable = hsc2.mia();
            nlg nlg2 = SFResourceConstants.bru(n);
            if (hsc2.aobs.Type == n) {
                return;
            }
            assert (comparable != null);
            float f = 20.0f;
            nlv nlv3 = new nlv(f);
            if (!this.nbq().aofz.bca(Float.toString(f))) {
                this.bay(nfb.brbi.aad(nlv3).fjh());
                return;
            }
            for (hsc hsc3 : this.aqqu) {
                if (hsc3.aobs.Type != n) continue;
                if (!hsc3.mke()) break;
                this.bay(nfb.brbh.fjh());
                return;
            }
            this.apbi = this.nbr().aaa(nfb.brbe.aad(new nlg[]{comparable, nlg2, nlv3}).fjh(), null, new kuw[]{aqqp, aqqq}, new ikq(hsc2), aqqp, aqqq, this.aqqx);
        }
    }

    void aak(hrv hrv2) {
        if (this.aqqw == null) {
            return;
        }
        int n = 0;
        int n2 = this.aqqw.ResourceType;
        int n3 = hrv2.aobs.Type;
        this.aqqw = null;
        if (n3 == n2) {
            return;
        }
        for (iku iku2 : this.aqqv) {
            if (iku2.ResourceType != n3) continue;
            return;
        }
        this.aoqe = true;
        if (n2 == -1) {
            n = this.aqqu.size() + 1;
            this.nbq().aofz.aai(this.aqqs, n, n3);
        } else {
            this.nbq().aofz.aac(this.aqqs, n, n2, n3);
        }
    }

    protected final SFGuiDarkfall nbr() {
        return (SFGuiDarkfall)this.axfv;
    }

    private void nbm() {
        assert (this.Initialized);
        assert (this.apbi != null);
        this.axfv.aav(this.apbi);
        assert (this.apbi == null);
    }

    private void mtv() {
        this.aqre.slr();
        Collection collection = SFResourceConstants.vib.values();
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        hry hry2 = hry.aocn;
        this.aqre.aaa((Object)hry2, (Object)null, (Object)null);
        Object object = collection.iterator();
        while (object.hasNext()) {
            cen cen2 = (cen)object.next();
            ngx ngx2 = sFListItemTree.dxj(cen2.getResourceType());
            hry hry3 = hry.cxk(ngx2.getType());
            this.aqre.aaa((Object)hry3, (Object)hry2, null);
        }
        this.aqre.aaa((Object)null, hry.aoci, true);
        for (object = (SFGuiItemClass)this.aqrc.bavf.abl(null); object != null; object = ((SFGuiItemClass)object).miw()) {
            if (!this.aqrc.bavf.abk((hry)object)) continue;
            this.aqrc.aaa((hry)object, true, false);
        }
        this.aqrc.psm();
    }

    private void bal(boolean bl) {
        this.aqrc.ouz().aaa(bl, this.aqqy);
        this.aqrb.pvk().ouf().otk().aaa(bl, this.aqqz);
        this.nbq().aofz.aumq.mma().aaa(bl, this.aqra);
    }
}

