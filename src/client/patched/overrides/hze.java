// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import spenefett.gui.darkfall.SFDocumentOptionsGui;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hze {
    public ndk pxu = new hzf(this);
    public ndk apfi = new hzg(this);
    public ndk apfj = new hzh(this);
    public ndk apfk = new hzi(this);
    public ndk apfl = new hzj(this);
    public final String apfm;
    public final hyl apfn;
    ArrayList apfo = ner.rzj();
    private final jsm apfp;
    public final hjy apfq;
    private String Title;
    private hus apfr;
    icp apfs;
    private boolean apft = false;
    boolean cswv = false;
    String apfu;
    private jsp apfv = null;
    private final List csww = new ArrayList();

    hze(hyl hyl2, SFPersistence sFPersistence) {
        this.apfn = hyl2;
        this.apfp = new jsm(this);
        this.apfq = new hjy(100);
        this.apfm = sFPersistence.persist("Identifier", "").toLowerCase();
        this.Title = sFPersistence.persist("Title", this.Title);
        this.apfu = sFPersistence.persist("ActiveViewID", "").toLowerCase().replaceAll(" ", "_");
        this.apft = sFPersistence.persist("Visible", false);
        this.cswv = sFPersistence.persist("PmTearOff", false);
        for (String string : sFPersistence.persist("ViewOrder", "").split("\\|")) {
            if (string.length() <= 0) continue;
            this.csww.add(string.toLowerCase());
        }
        if (this.apfu.equals("")) {
            this.apfu = null;
        }
        this.apfq.persistentPersist(sFPersistence.newScope("Editor"));
        this.apfp.persistentPersist(sFPersistence.newScope("Factory"));
        if (this.apfm.isEmpty()) {
            throw new acf("Invalid chat window persistence: No identifier");
        }
        if (this.Title.isEmpty()) {
            throw new acf("Invalid chat window persistence: No title");
        }
    }

    hze(hyl hyl2, String string) {
        this.apfn = hyl2;
        this.apfp = new jsm(this);
        this.apfq = new hjy(100);
        this.apfm = string.toLowerCase();
        this.Title = string;
    }

    void mtb() {
        this.setVisible(this.apft);
        this.csww.clear();
    }

    void aab(SFPersistence sFPersistence) {
        sFPersistence.persist("Identifier", this.apfm);
        sFPersistence.persist("Title", this.Title);
        sFPersistence.persist("ActiveViewID", this.apfu == null ? "" : this.apfu);
        sFPersistence.persist("Visible", !hyl.cpl(this.apfm) && this.mfc());
        sFPersistence.persist("PmTearOff", this.cswv);
        StringBuilder stringBuilder = new StringBuilder();
        for (hzc hzc2 : this.apfo) {
            stringBuilder.append(stringBuilder.length() == 0 ? "" : "|").append(hzc2.aper);
        }
        sFPersistence.persist("ViewOrder", stringBuilder.toString());
        this.apfq.persistentPersist(sFPersistence.newScope("Editor"));
        this.apfp.persistentPersist(sFPersistence.newScope("Factory"));
    }

    void aad(hzc hzc2) {
        assert (this.baj(hzc2.aper) == hzc2);
        if (this.mfc()) {
            this.apfs.aad(hzc2);
        }
    }

    void aaj(hzc hzc2) {
        assert (this.baj(hzc2.aper) == hzc2);
        if (this.mfc()) {
            this.apfs.aaj(hzc2);
        }
    }

    hzc baj(String string) {
        for (hzc hzc2 : this.apfo) {
            if (!hzc2.aper.equalsIgnoreCase(string)) continue;
            return hzc2;
        }
        return null;
    }

    void aaa(hzc hzc2, boolean bl, int n) {
        assert (this.baj(hzc2.aper) == null);
        this.apfo.add(n, hzc2);
        this.apfn.wfa();
        if (bl || this.apfu == null) {
            this.apfu = hzc2.aper;
        }
        if (this.mfc()) {
            this.apfs.mwp();
        } else if (this.apfn.apdf.azr(this.apfm)) {
            this.setVisible(true);
        }
    }

    void aae(hzc hzc2) {
        if (!this.apfo.contains(hzc2)) {
            return;
        }
        this.apfu = hzc2.aper;
        if (this.mfc()) {
            this.apfs.mwp();
        }
    }

    void aat(hzc hzc2) {
        if (!this.apfo.contains(hzc2)) {
            return;
        }
        this.apfu = hzc2.aper;
        this.apfn.wfa();
        if (this.mfc()) {
            this.apfs.mwp();
        } else if (this.apfn.apdf.azr(this.apfm)) {
            this.setVisible(true);
        }
    }

    private int aau(hzc hzc2) {
        int n = this.csww.indexOf(hzc2.aper.toLowerCase());
        return n < 0 ? Integer.MAX_VALUE : n;
    }

    void aaa(hzc hzc2, boolean bl) {
        int n;
        assert (this.baj(hzc2.aper) == null);
        int n2 = this.aau(hzc2);
        for (n = 0; n < this.apfo.size() && this.aau((hzc)this.apfo.get(n)) <= n2; ++n) {
        }
        this.apfo.add(n, hzc2);
        this.apfn.wfa();
        if (bl || this.apfu == null) {
            this.apfu = hzc2.aper;
        }
        if (this.mfc()) {
            this.apfs.mwp();
        } else if (this.apfn.apdf.azr(this.apfm)) {
            this.setVisible(true);
        }
    }

    void aaf(hzc hzc2) {
        int n = this.apfo.indexOf(hzc2);
        if (n == -1) {
            assert (false);
            return;
        }
        this.apfo.remove(n);
        this.apfn.wfa();
        if (this.apfu != null && this.apfu.equals(hzc2.aper)) {
            if (n >= this.apfo.size()) {
                --n;
            }
            this.apfu = n >= 0 ? ((hzc)this.apfo.get((int)n)).aper : null;
        }
        if (this.apfo.isEmpty()) {
            this.apfu = null;
        }
        if (this.apfu == null && this.mfc()) {
            this.mff();
            this.apfn.bac(this.apfm);
        } else if (this.mfc()) {
            this.apfs.mwp();
        }
    }

    public String mtk() {
        return this.apfu;
    }

    public int mtl() {
        if (this.apfu == null) {
            return -1;
        }
        for (int i = 0; i < this.apfo.size(); ++i) {
            if (!((hzc)this.apfo.get((int)i)).aper.equals(this.apfu)) continue;
            return i;
        }
        return -1;
    }

    public int mtm() {
        return this.apfo.size();
    }

    public hzc cyc(int n) {
        return (hzc)this.apfo.get(n);
    }

    public void aag(hzc hzc2) {
        this.apfu = hzc2 == null ? null : hzc2.aper;
        if (this.mfc()) {
            this.apfs.uzq();
        }
    }

    public void aak(hzc hzc2) {
        if (this.mfc() && this.apfu != null && this.apfu.equals(hzc2.aper)) {
            this.apfs.uzq();
        }
    }

    public void aaa(hzc hzc2, int n) {
        int n2 = this.apfo.indexOf(hzc2);
        assert (n2 >= 0);
        this.apfo.remove(n2);
        if (n > n2) {
            --n;
        }
        this.apfo.add(n, hzc2);
        this.apfu = hzc2.aper;
        this.apfn.wfa();
        if (this.mfc()) {
            this.apfs.mwp();
        }
    }

    public void aab(hzc hzc2, int n) {
        this.apfn.aab(hzc2, this, n);
    }

    public void mtn() {
        this.apfn.bae(this.apfm);
    }

    public void acl(int n, int n2, int n3) {
        if (!this.mfc()) {
            return;
        }
        int n4 = this.apfr.ovt();
        int n5 = n - n4 >= 0 ? n - n4 : n2;
        this.apfr.abk(new SFPoint(n5, n3));
        this.apfn.apde.anux.aaa((lay)((Object)this.apfr), 3000.0f);
    }

    public void aak(SFPoint sFPoint) {
        if (!this.mfc()) {
            return;
        }
        SFPoint sFPoint2 = new SFPoint(sFPoint.X - 20, sFPoint.Y - 10);
        this.apfr.abk(sFPoint2);
        this.apfn.apde.anux.aaa((lay)((Object)this.apfr), 3000.0f);
    }

    private void mff() {
        if (!this.mfc()) {
            return;
        }
        this.apfp.mfp();
    }

    public boolean mfc() {
        return this.apfp.mfm();
    }

    public void cyd(int n) {
        if (this.apfu == null) {
            return;
        }
        hzc hzc2 = this.baj(this.apfu);
        if (hzc2 == null) {
            assert (false);
            return;
        }
        hzc2.cyb(n);
    }

    public String getTitle() {
        return this.Title;
    }

    void setVisible(boolean bl) {
        this.apfp.bay(bl);
    }

    void bbo(boolean bl) {
        if (!this.mfc()) {
            this.setVisible(true);
        }
        this.apfs.bbo(bl);
        if (this.apfr != null) {
            this.apfr.ovx();
        }
    }

    public void bak(String object) {
        if (!((String)(object = ((String)object).trim())).isEmpty()) {
            if (((String)object).charAt(0) == '/') {
                object = ((String)object).substring(1);
            } else {
                String string = "say";
                if (this.apfu != null) {
                    hzc hzc2 = this.baj(this.apfu);
                    if (hzc2 == null) {
                        assert (false);
                        this.apfu = null;
                    } else {
                        string = hzc2.mtg();
                    }
                }
                object = string + " '" + njy.aab((String)object, (char)'\'') + "'";
            }
            this.apfn.apde.mfz().aad((String)object, null, this.apfu == null ? "" : this.apfu);
        }
    }

    public hus mfr() {
        assert (this.apfr == null);
        assert (this.apfs == null);
        hvf hvf2 = this.apfn.apde.anph;
        SFSize sFSize = hpj.amqe;
        SFPoint sFPoint = this.apfn.apde.aae(this.apfm.equalsIgnoreCase("System") ? hpj.amqh : hpj.amqi, sFSize);
        this.apfr = new hus(this.apfn.apde, this.apfm, sFPoint, sFSize, hvf2, new kea[]{new ked(hpj.amqg, hpj.amqf), new hvc(nfb.bqtc), new kec(this.pxu), new hvd(true), new hva(this.apfp.org()), new huz(this.apfi)});
        if (this.Title.equals("system")) {
            this.Title = "System";
        }
        this.apfr.aah((nlg)new nmc(this.Title));
        if (hyl.cpl(this.apfm) && !this.apfo.isEmpty()) {
            this.apfr.aah((nlg)new nly(((hzc)this.apfo.get(0)).getDisplayName()));
        }
        SFSize sFSize2 = this.apfr.ovl().aav(this.apfr.mpd().aorp.axdw.axud.piq());
        this.apfs = new icp(this, SFPoint.ZERO, sFSize2);
        this.apfr.aaz((SFComponent)this.apfs);
        this.apfr.aaa(SFDocumentOptionsGui.HideBackgroundWindow.Chat, false);
        for (SFComponent sFComponent : this.apfs.ybj()) {
            this.apfr.xyg().abz(sFComponent);
        }
        this.apfr.aan((ndk)new rxe(this));
        this.apfr.xyg().aaa((seu)new rxf(this));
        this.bbp(true);
        return this.apfr;
    }

    public void ybd() {
        if (this.apfr != null && this.apfr.xyg() != null) {
            this.apfr.xyg().xvr();
        }
    }

    private void bbp(boolean bl) {
        this.apfr.ouz().aaa(bl, (ndm)this.apfk);
        this.apfr.oux().aaa(bl, (ndm)this.apfj);
        this.apfr.ovg().aaa(bl, (ndm)this.apfl);
    }

    public boolean aac(SFPersistence sFPersistence) {
        return false;
    }

    void mto() {
        if (!hyl.cpl(this.apfm)) {
            boolean bl = false;
            for (hzc hzc2 : new ArrayList(this.apfo)) {
                if (!hyl.cpk(hzc2.mtg())) continue;
                hzc2.mte();
                this.apfn.aar(hzc2);
                bl = true;
            }
            if (bl && this.cswv && !this.apfo.isEmpty()) {
                for (hzc hzc2 : new ArrayList(this.apfo)) {
                    hze hze2;
                    String string = hzc2.cswu;
                    hze hze3 = hze2 = string == null ? null : this.apfn.cpo(string);
                    if (hze2 == null || string.equalsIgnoreCase(this.apfm) || hyl.cpl(string) || !hze2.mfc()) {
                        string = this.apfn.cpp(this.apfm);
                    }
                    if (string != null) {
                        hzc2.aas(string, this.apfn.bad(string).mtm());
                        continue;
                    }
                    string = this.apfn.mst().toLowerCase();
                    hzc2.aas(string, 0);
                    this.apfn.bad(string).setVisible(true);
                }
                return;
            }
        }
        this.mff();
    }

    void mtp() {
        this.mti();
    }

    void mtq() {
        this.bbp(false);
        this.apfs = null;
        this.apfr = null;
    }

    void mtr() {
        this.apfr.age(0, 100);
    }

    void mts() {
    }

    void mgs() {
        if (this.apfr != null) {
            String string;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.Title);
            if (SFDarkfallConfig.bpjn) {
                stringBuilder.append(" [Vulkan]");
            }
            if (this.apfn.apde.anvb.mdb().sse()) {
                string = "" + SFDarkfallConfig.bixd;
                while (string.length() < 3) {
                    string = " " + string;
                }
                stringBuilder.append(nfb.bsrl.aad(new nlg[]{new nly(string)}).fjh());
            }
            if (this.apfn.apde.anvb.mdc().sse()) {
                string = "" + SFDarkfallConfig.bpjk;
                while (string.length() < 3) {
                    string = " " + string;
                }
                stringBuilder.append(nfb.bsrm.aad(new nlg[]{new nly(string)}).fjh());
            }
            if (this.apfn.apde.mfz().aofn.mcr().sse()) {
                stringBuilder.append(" - Bandwidth: ");
                string = "" + (SFDarkfallConfig.bpjl + SFDarkfallConfig.bpjm);
                while (string.length() < 4) {
                    string = " " + string;
                }
                stringBuilder.append(string);
                stringBuilder.append(" (In: ");
                string = "" + SFDarkfallConfig.bpjl;
                while (string.length() < 4) {
                    string = " " + string;
                }
                stringBuilder.append(string);
                stringBuilder.append("/ Out: ");
                string = "" + SFDarkfallConfig.bpjm;
                while (string.length() < 4) {
                    string = " " + string;
                }
                stringBuilder.append(string);
                stringBuilder.append(")");
            }
            this.apfr.aah((nlg)new nmc(stringBuilder.toString()));
        }
    }

    public void bal(String string) {
        if (this.Title.equals(string = string.trim())) {
            return;
        }
        this.Title = string;
        if (this.mfc()) {
            this.apfr.aah((nlg)new nmc(this.Title));
        }
    }

    void mti() {
        if (this.apfv == null) {
            this.apfv = new jsp(this);
        }
        this.apfv.bay(true);
    }

    public hus mtt() {
        hvf hvf2 = this.apfn.apde.anpi;
        SFSize sFSize = this.apfn.apde.annr.anhk;
        SFPoint sFPoint = this.apfn.apde.aae(this.apfn.apde.annr.anhj, sFSize);
        hus hus2 = new hus(this.apfn.apde, null, sFPoint, sFSize, hvf2, new kea[]{new ked(this.apfn.apde.annr.anhl, this.apfn.apde.annr.anhm), new hvc(nfb.bqnl.aad(new nlg[]{new nmc(this.getTitle())})), new kec(this.apfv.avul), new hvd(true), new hva(true)});
        koz koz2 = new koz((kbr)((Object)this.apfn.apde), null, SFPoint.ZERO, hus2.pcy(), this.apfn.apde.axaw, true, true, true, true, this.apfv.avul, nfb.bqyj.fjh());
        Objects.requireNonNull(this.apfn.apde.annr);
        hlv hlv2 = new hlv(this, (kpf)koz2, SFPoint.ZERO, 540);
        hus2.aaz((SFComponent)koz2);
        koz2.aaa((kpg)hlv2);
        koz2.aaa((kpb)hlv2);
        return hus2;
    }
}

