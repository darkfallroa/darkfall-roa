// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hzc
implements kag {
    public final hyl apeq;
    public final String aper;
    public final boolean apes;
    public final boolean apet;
    private jso apeu = null;
    private qma cfju = null;
    private qhq clfs = null;
    private boolean apev = false;
    public boolean apew = true;
    kdw cfjv;
    kuw cfjw;
    private kuw cfjx;
    private String apex;
    private SFPoint apey = null;
    private SFChatHighlightLevel apez = SFChatHighlightLevel.LEVEL_NONE;
    private String DisplayName;
    private String apfa;
    private ich apfb;
    private qju cfjy = null;
    private List apdt = ner.rzo();
    private List apfc = ner.rzo();
    private List apfd = ner.rzo();
    private boolean apfe = false;
    private boolean chbf = false;
    String cswu;

    hzc(hyl hyl2, SFPersistence sFPersistence) {
        this.apeq = hyl2;
        this.aper = sFPersistence.persist("Identifier", "").toLowerCase().replaceAll(" ", "_");
        this.apex = sFPersistence.persist("WindowID", "").toLowerCase();
        this.DisplayName = sFPersistence.persist("DisplayName", "");
        this.apfa = sFPersistence.persist("DefaultCommand", "");
        this.apfe = sFPersistence.persist("Attached", false);
        this.chbf = sFPersistence.persist("FilterConfigured", false);
        String string = sFPersistence.persist("FilterCategories", "");
        String string2 = sFPersistence.persist("FilterMainCategory", "");
        if (this.chbf && !string.isEmpty()) {
            this.cfjy = new qju().ack(string.split(","));
            if (!string2.isEmpty()) {
                this.cfjy.ccx(string2);
            }
        }
        if (this.aper.isEmpty()) {
            throw new acf("Invalid chat view persistence: No identifier");
        }
        if (this.DisplayName.isEmpty()) {
            this.DisplayName = this.aper;
        }
        if (this.DisplayName.equals("New Player Chat") || this.DisplayName.equals("New Players")) {
            this.DisplayName = "Help";
        }
        if (this.apfa.isEmpty()) {
            this.apfa = "say";
        }
        if (this.aper.equals("System")) {
            this.apes = false;
            this.apet = false;
        } else {
            this.apes = true;
            this.apet = true;
        }
    }

    hzc(hyl hyl2, String string, String string2, String string3, String string4, boolean bl, boolean bl2) {
        this.apeq = hyl2;
        this.aper = string.toLowerCase().replaceAll(" ", "_");
        this.apfa = string3;
        this.DisplayName = string4;
        this.apes = bl;
        this.apet = bl2;
        this.apex = string2.toLowerCase();
        assert (this.aper != null);
        assert (this.apfa != null);
        assert (this.DisplayName != null);
        assert (this.apex != null);
        assert (this.apeq != null);
    }

    void mtb() {
        if (this.apfe && !this.mtf()) {
            this.bbn(false);
        }
    }

    public String toString() {
        return "[View '" + this.aper + "' WindowID '" + this.apex + "' DefaultCommand '" + this.apfa + "' HighlightLevel " + String.valueOf(this.apez) + " Visible " + this.isVisible() + " Attached " + this.mtf();
    }

    void bai(String string) {
        biz biz2 = new biz(System.currentTimeMillis(), string, "System", "", SFChatConstants.ChatMessageTarget.CHATTARGET_USER, null, 0, null);
        biz2.jtf = string;
        hyj hyj2 = new hyj();
        hyj2.apct = SFChatHighlightLevel.LEVEL_NONE;
        this.aaa(false, biz2, hyj2);
    }

    public void aaa(boolean bl, biz biz2, hyj hyj2) {
        assert (hyj2 != null);
        assert (biz2 != null);
        if (bl && !this.apeq.apdf.azz(this.aper)) {
            return;
        }
        this.apfc.add(new hzd(this, biz2, hyj2));
        this.apeq.aaa(this);
    }

    public boolean isVisible() {
        return this.apfb != null;
    }

    public SFChatHighlightLevel mtc() {
        return this.apez;
    }

    public String mtd() {
        return this.apex;
    }

    public void cyb(int n) {
        if (!this.isVisible()) {
            return;
        }
        this.apfb.cyb(n);
    }

    void aab(SFPersistence sFPersistence) {
        sFPersistence.persist("Identifier", this.aper);
        sFPersistence.persist("WindowID", this.apex);
        sFPersistence.persist("DisplayName", this.DisplayName);
        sFPersistence.persist("DefaultCommand", this.apfa);
        boolean bl = this.mtf();
        sFPersistence.persist("Attached", bl);
        sFPersistence.persist("FilterConfigured", this.chbf);
        sFPersistence.persist("FilterCategories", this.vgg());
        sFPersistence.persist("FilterMainCategory", this.cfjy != null && this.cfjy.uze() != null ? this.cfjy.uze() : "");
    }

    private String vgg() {
        if (this.cfjy == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList(this.cfjy.uzf());
        Collections.sort(arrayList);
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : arrayList) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append(string);
        }
        return stringBuilder.toString();
    }

    private void aaa(SFChatHighlightLevel sFChatHighlightLevel) {
        assert (sFChatHighlightLevel != null);
        SFChatHighlightLevel sFChatHighlightLevel2 = this.apeq.apdf.azw(this.aper);
        if (sFChatHighlightLevel.ordinal() > sFChatHighlightLevel2.ordinal()) {
            sFChatHighlightLevel = sFChatHighlightLevel2;
        }
        if (this.mtf()) {
            sFChatHighlightLevel2 = this.apeq.apdf.azs(this.apex);
            if (sFChatHighlightLevel.ordinal() > sFChatHighlightLevel2.ordinal()) {
                sFChatHighlightLevel = sFChatHighlightLevel2;
            }
        }
        if (this.isVisible()) {
            sFChatHighlightLevel = SFChatHighlightLevel.LEVEL_NONE;
        }
        if (sFChatHighlightLevel.ordinal() > this.apez.ordinal() && !this.mtf() && this.apeq.apdf.azv(this.aper)) {
            this.bbn(false);
        }
        if (this.isVisible()) {
            sFChatHighlightLevel = SFChatHighlightLevel.LEVEL_NONE;
        }
        this.apez = sFChatHighlightLevel;
        if (this.mtf()) {
            this.apeq.bad(this.apex).aad(this);
        }
        this.apeq.aas(this);
    }

    void cpq(String string) {
        this.apex = string;
    }

    public void aaj(SFPoint sFPoint) {
        this.apey = sFPoint;
        this.apeq.aaa(this);
    }

    public void hum() {
        this.aaa(SFChatHighlightLevel.LEVEL_NONE);
        this.apeq.bad(this.apex).aag(this);
    }

    void tick() {
        if (this.apey != null) {
            this.apev = true;
            this.mte();
            this.apex = this.apeq.mst();
            this.bbn(false);
            this.apex = this.apex.toLowerCase();
            this.apeq.bad(this.apex).aak(this.apey);
            if (hyl.cpk(this.apfa)) {
                this.apeq.bad((String)this.apex).cswv = true;
            }
            this.apey = null;
            this.apev = false;
        }
        if (!this.apfc.isEmpty()) {
            if (!this.mtf() && this.apeq.apdf.azu(this.aper) && this.apew) {
                this.bbn(false);
            }
            int n = this.apdt.size();
            int n2 = this.apeq.apdf.azx(this.aper);
            SFChatHighlightLevel sFChatHighlightLevel = null;
            for (hzd hzd2 : this.apfc) {
                ++n;
                this.apdt.add(hzd2);
                if (this.apfb != null) {
                    this.apfd.add(hzd2);
                }
                if (hzd2.apfh.apct.ordinal() <= this.apez.ordinal()) continue;
                sFChatHighlightLevel = hzd2.apfh.apct;
            }
            if (n > n2) {
                for (int i = n - n2; i > 0; --i) {
                    this.apdt.remove(0);
                }
            }
            this.apfc.clear();
            if (sFChatHighlightLevel != null) {
                this.aaa(sFChatHighlightLevel);
            }
            if (this.apfb != null) {
                this.apfb.cyk(500);
            }
        }
        if (!this.apfd.isEmpty()) {
            for (hzd hzd3 : this.apfd) {
                this.aaa(hzd3);
            }
            this.apfd.clear();
        }
    }

    void aaa(hzd hzd2) {
        if (this.apfb == null) {
            return;
        }
        if (hzd2.apfg.gnq != null && !hzd2.apfg.gnq.equals("")) {
            String string = hzd2.apfh.cfjd != null ? hzd2.apfh.cfjd : hzd2.apfg.jtf;
            this.apfb.aaa(string, hyl.aaa(hzd2.apfh.apcq, SFColorRGBA.BRIGHT_WHITE), hzd2.apfg.jte);
        }
    }

    public void bbn(boolean bl) {
        if (!this.apeq.apdf.azz(this.aper) && !this.apev) {
            this.apdt.clear();
        }
        this.apeq.bad(this.apex).aaa(this, bl);
        this.apeq.bad(this.apex).aad(this);
        this.apeq.aac(this);
    }

    public void aas(String string, int n) {
        this.aad(string, n, true);
    }

    public void aad(String string, int n, boolean bl) {
        if (this.mtf()) {
            this.mte();
        }
        if (this.apex != null && !this.apex.equalsIgnoreCase(string)) {
            this.cswu = this.apex;
        }
        this.apex = string;
        this.apeq.bad(this.apex).aaa(this, bl, n);
        this.apeq.bad(this.apex).aad(this);
        this.apeq.aac(this);
    }

    public void mte() {
        this.apeq.bad(this.apex).aaf(this);
        this.apeq.aab(this);
    }

    public boolean mtf() {
        return this.apeq.bad(this.apex).baj(this.aper) != null;
    }

    public String mtg() {
        return this.apfa;
    }

    public void cda(String string) {
        this.apfa = string;
    }

    public void lyl() {
        if (hyl.cpk(this.apfa) && !hyl.cpl(this.apex)) {
            if (this.mtf()) {
                this.mte();
            }
            this.apeq.aar(this);
            return;
        }
        if (this.mtf()) {
            this.mte();
        }
    }

    public ich ybc() {
        return this.apfb;
    }

    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        this.apfb = new ich(this, sFPoint, sFSize);
        this.apfd.clear();
        this.apfd.addAll(this.apdt);
        this.apeq.aaa(this);
        return this.apfb;
    }

    public String mth() {
        return this.DisplayName;
    }

    public void aad(SFComponent sFComponent) {
        if (sFComponent == this.apfb) {
            this.apfb = null;
        }
    }

    public void mti() {
        this.bvg(false);
    }

    public void uzl() {
        if (this.cfju != null) {
            this.cfju.bay(false);
        }
    }

    public void uzi() {
        this.bvg(true);
    }

    private void bvg(boolean bl) {
        if (this.cfju == null) {
            this.cfju = new qma(this);
        }
        this.cfju.bay(true);
        if (this.clfs != null) {
            if (bl) {
                this.clfs.wet();
            } else {
                this.clfs.wes();
            }
        }
    }

    public void abg(SFComponent sFComponent) {
        qhy.aaa((SFGuiDarkfall)this.apeq.apde, (hzc)this, (SFComponent)sFComponent);
    }

    public void uzm() {
        if (this.cfjv != null) {
            return;
        }
        this.cfjw = new kuw(nfb.bqla);
        this.cfjx = new kuw(nfb.bqlb);
        this.cfjv = this.apeq.apde.aaa(nfb.cgno.fjh(), null, new kuw[]{this.cfjw, this.cfjx}, null, this.cfjw, this.cfjx, (ndk)new qjv(this));
    }

    public hus mtj() {
        hvf hvf2 = this.apeq.apde.anpi;
        SFSize sFSize = this.apeq.apde.annr.anhk;
        SFPoint sFPoint = this.apeq.apde.aae(this.apeq.apde.annr.anhj, sFSize);
        hus hus2 = new hus(this.apeq.apde, null, sFPoint, sFSize, hvf2, new kea[]{new ked(this.apeq.apde.annr.anhl, this.apeq.apde.annr.anhm), new hvc(nfb.bqnm.aad(new nlg[]{new nmc(this.getDisplayName())})), new kec(this.apeu.avuj), new hvd(true), new hva(true)});
        koz koz2 = new koz((kbr)((Object)this.apeq.apde), null, SFPoint.ZERO, hus2.pcy(), this.apeq.apde.axaw, true, true, true, true, this.apeu.avuj, nfb.bqyj.fjh());
        Objects.requireNonNull(this.apeq.apde.annr);
        hlr hlr2 = new hlr(this, (kpf)koz2, SFPoint.ZERO, 540);
        hus2.aaz((SFComponent)koz2);
        koz2.aaa((kpg)hlr2);
        koz2.aaa((kpb)hlr2);
        return hus2;
    }

    public hus uzn() {
        qhq qhq2;
        hvf hvf2 = this.apeq.apde.anpi;
        kkv kkv2 = hvf2.aorp.axdw.axud;
        int n = kkv2.pin() + kkv2.pip();
        SFSize sFSize = new SFSize(this.apeq.apde.annr.anhk.W, qhq.uxl() + n);
        SFPoint sFPoint = this.apeq.apde.aae(this.apeq.apde.annr.anhj, sFSize);
        hus hus2 = new hus(this.apeq.apde, null, sFPoint, sFSize, hvf2, new kea[]{new ked(this.apeq.apde.annr.anhl, this.apeq.apde.annr.anhm), new hvc(nfb.cgnv.aad(new nlg[]{new nmc(this.getDisplayName())})), new kec(this.cfju.cfsi), new hvd(true), new hva(true)});
        koz koz2 = new koz((kbr)((Object)this.apeq.apde), null, SFPoint.ZERO, hus2.pcy(), this.apeq.apde.axaw, true, true, true, true, this.cfju.cfsi, nfb.bqyj.fjh());
        Objects.requireNonNull(this.apeq.apde.annr);
        this.clfs = qhq2 = new qhq(this, (kpf)koz2, SFPoint.ZERO, 540);
        hus2.aaz((SFComponent)koz2);
        koz2.aaa((kpg)qhq2);
        koz2.aaa((kpb)qhq2);
        return hus2;
    }

    public String getDisplayName() {
        String string = qjt.cpf(this.DisplayName);
        if (string != null && hyl.cpk(this.apfa) && string.equals(string.toLowerCase())) {
            StringBuilder stringBuilder = new StringBuilder();
            boolean bl = true;
            for (char c : string.toCharArray()) {
                stringBuilder.append(bl ? Character.toUpperCase(c) : c);
                bl = c == ' ' || c == '-' || c == '\'';
            }
            string = stringBuilder.toString();
        }
        return string;
    }

    public void setDisplayName(String string) {
        this.DisplayName = string;
        this.apeq.wfa();
        if (this.mtf()) {
            this.apeq.bad(this.apex).aaj(this);
        }
    }

    public void aaa(qju qju2) {
        this.cfjy = qju2;
    }

    public void aab(qju qju2) {
        this.cfjy = qju2;
        this.chbf = true;
        this.wgx();
    }

    private void wgx() {
        if (this.cfjy == null) {
            return;
        }
        String string = this.cfjy.uze();
        if (string == null) {
            return;
        }
        String string2 = qjt.cct(string);
        if (string2 == null || string2.isEmpty()) {
            return;
        }
        if (!qjt.chf(string)) {
            return;
        }
        this.apfa = string2;
        if (this.mtf()) {
            this.apeq.bad(this.apex).aak(this);
        }
    }

    public boolean vgh() {
        return this.chbf;
    }

    public qju uzo() {
        return this.cfjy;
    }
}

