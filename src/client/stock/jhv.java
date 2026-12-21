// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants$OrderBy;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.globalmarket.loadout.SFComponentLoadoutPurchasePopup;
import spenefett.gui.darkfall.globalmarket.loadout.SFComponentLoadoutPurchasePopup$Mode;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jhv
extends jgg
implements jpa {
    private static final int atzd = 5;
    private static final int atze = 300;
    private static final int atzf = 315;
    private static final int atzg = 870;
    private static final int atzh = 10;
    private static final int atzi = 32;
    private static final int atzj = 4;
    private static final int atzk = 36;
    private static final int atzl = 32;
    private static final int atzm = 54;
    private static final int atzn = 80;
    private static final int atzo = 40;
    private static final int atzp = 260;
    private static final int atzq = 60;
    private static final int atzr = 110;
    private static final int atzs = 130;
    private static final int atzt = 260;
    private static final int atzu = 22;
    private static final int cvgn = 20;
    private kvo cvgo;
    private static final int atzv = 320;
    private static final int atzw = 4;
    private static final int atzx = 36;
    private static final int atzy = 110;
    private static final int atzz = 4;
    private static final int auaa = 24;
    private static final int auab = 24;
    private static final String[] auac = new String[]{"Armor", "Weapons", "Reagents", "Potions", "Food", "Materials", "Other"};
    private static final int auad = 50;
    private static final int auae = 50000;
    private static final nkh auaf = new nkh(64, 64, "gui/global_market/market_noitem.dds", true, true);
    private static final DecimalFormat auag = new DecimalFormat("#,##0");
    private static final SFColorRGBA auah = new SFColorRGBA(0.35f, 0.85f, 0.35f, 1.0f);
    private static final SFColorRGBA auai = new SFColorRGBA(0.95f, 0.8f, 0.25f, 1.0f);
    private static final SFColorRGBA auaj = new SFColorRGBA(0.95f, 0.35f, 0.35f, 1.0f);
    private static final kwy auak = new kxa(new jze().awin, auah, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private static final kwy aual = new kxa(new jze().awin, auai, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private static final kwy auam = new kxa(new jze().awin, auaj, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private final SFGuiDarkfall auao;
    private final SFComponentText auap;
    private final SFComponentText auaq;
    private final lfr auar;
    private final List auas = new ArrayList();
    private final List auat = new ArrayList();
    private final List auau = new ArrayList();
    private final List auav = new ArrayList();
    int auaw = 0;
    ldl appc;
    private static final int auax = 14;
    private fzw auay;
    private final int auaz;
    private int auba = -1;
    private boolean aubb = false;
    private boolean aubc = false;
    private boolean aubd = false;
    private List aube = null;
    private nkh aubf = null;
    private final Map aubg = new HashMap();
    private final Map aubh = new HashMap();
    private int aubi = 0;
    private int aubj = 0;
    private float aubk = 0.0f;
    private float aubl = 0.0f;
    private final IdentityHashMap aubm = new IdentityHashMap();
    private cet[] aubn = null;
    private final now aubo;
    private final ndk aubp = new jhw(this);
    static final kuw aubq = new kuw(nfb.bqla);
    private static final kuw aubr = new kuw(nfb.bqlb, false);
    kdw aubs;
    private final ndk aubt = new jic(this);
    private final ndk aubu = new jid(this);
    private final ndk aubv = new jie(this);
    private final ndk aubw = new jif(this);
    private final ndk aubx = new jig(this);
    private final ndk auby = new jih(this);
    private static final int cvgp = 55;
    private static final azu[] aubz = new azu[0];
    private static final int auca = 0;
    private static final int aucb = 1;
    private static final int aucc = 2;
    private static final DecimalFormat aucd = new DecimalFormat("0.##");

    private static String aaa(int n, int n2, float f, float f2) {
        return n + "|" + n2 + "|" + f + "|" + f2;
    }

    public jhv(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.auao = sFGuiDarkfall;
        this.auaz = sFSize.H - 110 - 4;
        this.aubo = sFGuiDarkfall.mfz().aofz.auoo.btz("Currency");
        this.auap = new SFComponentText(sFGuiDarkfall, null, new SFPoint(315, 10), new SFSize(870, 28), sFGuiDarkfall.awtt, nfb.bsqe.fjh());
        this.aal(this.auap);
        this.aal(new slr(sFGuiDarkfall, null, new SFPoint(315, this.auaz - 4), sFSize.W - 315 - 10, false));
        kuh kuh2 = new kuh(sFGuiDarkfall, null, new SFPoint(315, this.auaz + 4), new SFSize(sFSize.W - 315 - 6, 110), sFGuiDarkfall.axar);
        this.aal(kuh2);
        this.appc = new ldl(sFGuiDarkfall, null, new SFPoint(sFSize.W - 14 - 2, 80), new SFSize(14, this.auaz - 80), sFGuiDarkfall.awzw, SFDimension.VERTICAL, this.aubu, this.aubv, this.auby, this.aubx, this.aubw);
        this.aal(this.appc);
        this.appc.bew(true);
        this.auaq = new SFComponentText(sFGuiDarkfall, null, new SFPoint(315, sFSize.H - 95), new SFSize(sFSize.W - 315 - 410, 28), SFMarketConstants.exk, "");
        this.aal(this.auaq);
        this.auar = new lfr((kbr)sFGuiDarkfall, null, new SFPoint(sFSize.W - 190, sFSize.H - 100), new SFSize(160, 36), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.bslm.fjh());
        this.aal(this.auar);
        this.auar.bga(true);
        this.auar.pti().aaa(true, new jii(this));
        int n = sFSize.H - 55;
        jeo jeo2 = new jeo(sFGuiDarkfall, null, new SFPoint(0, 0), new SFSize(310, n), "");
        jeo jeo3 = new jeo(sFGuiDarkfall, null, new SFPoint(309, 0), new SFSize(sFSize.W - 315 + 6, n), "");
        this.aal(jeo2);
        this.aal(jeo3);
        jeo3.ovy();
        jeo2.ovy();
        sFGuiDarkfall.mfz().aohg.aaa(this);
        this.aubo.sqw().aaa(true, this.aubp);
    }

    private void nxb() {
        if (!this.auau.isEmpty()) {
            return;
        }
        int n = 850;
        this.cvgo = new kvo((kbr)this.auao, null, new SFPoint(315, 57), new SFSize(n, 20), new nkh(64, 32, "gui/button/matrix/middle_normal.dds", true, true));
        this.cvgo.abi((float)n / 64.0f, 0.625f);
        this.aal(this.cvgo);
        int n2 = 355;
        int n3 = 57;
        this.aaa(n2, n3, 260, nfb.bsph.fjh());
        this.aaa(n2 += 260, n3, 60, nfb.bspi.fjh());
        this.aaa(n2 += 60, n3, 110, nfb.bspj.fjh());
        this.aaa(n2 += 110, n3, 130, nfb.bspk.fjh());
        this.aaa(n2 += 130, n3, 260, nfb.bspl.fjh());
    }

    private void aaa(int n, int n2, int n3, String string) {
        SFComponentText sFComponentText = new SFComponentText(this.auao, null, new SFPoint(n, n2), new SFSize(n3, 20), SFMarketConstants.exk, string);
        this.aal(sFComponentText);
        this.auau.add(sFComponentText);
    }

    private void nxc() {
        for (SFComponentText sFComponentText : this.auau) {
            sFComponentText.ous();
        }
        this.auau.clear();
        if (this.cvgo != null) {
            this.cvgo.ous();
        }
        this.cvgo = null;
    }

    @Override
    public void cne() {
        this.auao.mfz().aohg.aab(this);
        this.aubo.sqw().aaa(false, this.aubp);
        this.aubg.clear();
        this.aubh.clear();
        super.cne();
    }

    @Override
    public void aac(cer cer2) {
        if (!this.aubb) {
            this.nxd();
        }
    }

    @Override
    public void ngz() {
        if (!this.aubb) {
            this.nxd();
        }
    }

    @Override
    public void bcn(boolean bl) {
    }

    @Override
    public void aaa(fzq fzq2) {
    }

    @Override
    public void aaa(fzf fzf2) {
    }

    @Override
    public void aaa(fzv fzv2) {
    }

    @Override
    public void aaa(fzl fzl2) {
    }

    @Override
    public void nha() {
    }

    @Override
    protected void nur() {
        super.nur();
        this.nxd();
        this.aubg.clear();
        this.aubh.clear();
        this.auao.mfz().aohg.oli();
    }

    private void nxd() {
        for (lfr lfr2 : this.auas) {
            lfr2.ous();
        }
        this.auas.clear();
        List list = this.auao.mfz().aohg.oku();
        if (list == null || list.isEmpty()) {
            boolean bl = this.auao.mfz().aohg.oku() != null;
            this.auap.bdx(bl ? nfb.bsqg.fjh() : nfb.bsqf.fjh());
            this.fsv();
            return;
        }
        this.auap.bdx(nfb.bsqe.fjh());
        int n = 10;
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            fzw fzw2 = (fzw)iterator.next();
            lfr lfr3 = new lfr((kbr)this.auao, null, new SFPoint(5, n), new SFSize(300, 32), SFControlButton$Mode.Click, this.auao.awyx, fzw2.Name == null ? "(unnamed)" : fzw2.Name);
            this.aal(lfr3);
            lfr3.pti().aaa(true, new jij(this, fzw2));
            this.auas.add(lfr3);
            n += 36;
        }
    }

    void aab(fzw fzw2) {
        this.auay = fzw2;
        this.aubc = false;
        this.fsv();
        this.auaq.bdx("");
        this.auba = -1;
        this.aubg.clear();
        this.aubh.clear();
        this.aubm.clear();
        if (fzw2 == null || fzw2.aipi == null) {
            this.auap.bdx(nfb.bsqh.fjh());
            return;
        }
        cet[] cetArray = fzw2.aipi.fsu();
        if (cetArray == null || cetArray.length == 0) {
            this.auap.bdx(nfb.bsqi.aad(new nly(fzw2.Name == null ? "" : fzw2.Name)).fjh());
            return;
        }
        this.auap.bdx(nfb.bsqj.aad(new nly(fzw2.Name == null ? "" : fzw2.Name), new nls(cetArray.length)).fjh());
        this.nxb();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String string : auac) {
            linkedHashMap.put(string, new ArrayList());
        }
        for (cet cet2 : cetArray) {
            if (cet2 == null || cet2.ResourceType <= 0) continue;
            String string = jhv.dbr(cet2.ResourceType);
            ArrayList<Object> arrayList = (ArrayList<Object>)linkedHashMap.get(string);
            if (arrayList == null) {
                arrayList = new ArrayList<Object>();
                linkedHashMap.put(string, arrayList);
            }
            arrayList.add(cet2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((List)entry.getValue()).isEmpty()) continue;
            this.aac((String)entry.getKey(), (List)entry.getValue());
        }
        this.auaw = 0;
        this.nxh();
        this.auar.bga(false);
    }

    private void nxe() {
        for (jik jik2 : this.auat) {
            jik2.aucy.clear();
            jik2.aucz = 0;
            jik2.auda = 0;
            jik2.audv = 0;
            jik2.audb = BigDecimal.ZERO;
            this.aai(jik2);
            jik2.audl.bdx(jhv.aab(jik2));
            if (jik2.audq != null) {
                jik2.audq.bdx(jhv.aac(jik2));
            }
            if (jik2.aueb != null) {
                jik2.aueb.bdx(jhv.aad(jik2));
            }
            if (jhv.aaa(jik2)) {
                jik2.audi = true;
                jik2.audj = true;
                jik2.audy = true;
                jik2.audm.bdx("-");
                jik2.audn.bdx("-");
                jik2.aqaq.aab(auak);
                jik2.aqaq.bdx(nfb.bspm.fjh());
                if (jik2.audt != null) {
                    jik2.audt.aab(auak);
                    jik2.audt.bdx(nfb.bspm.fjh());
                }
                if (jik2.auee == null) continue;
                jik2.auee.aab(auak);
                jik2.auee.bdx(nfb.bspm.fjh());
                continue;
            }
            jik2.audi = jik2.audf == 0;
            jik2.audj = !jik2.audh || jik2.audg == 0;
            jik2.audy = !jik2.audu || jik2.audw == 0;
            jik2.audm.bdx("-");
            jik2.audn.bdx("-");
            jik2.aqaq.bdx(nfb.bspn.fjh());
            if (jik2.audr != null) {
                jik2.audr.bdx("-");
            }
            if (jik2.auds != null) {
                jik2.auds.bdx("-");
            }
            if (jik2.audt != null) {
                jik2.audt.bdx(nfb.bspn.fjh());
            }
            if (jik2.auec != null) {
                jik2.auec.bdx("-");
            }
            if (jik2.aued != null) {
                jik2.aued.bdx("-");
            }
            if (jik2.auee == null) continue;
            jik2.auee.bdx(nfb.bspn.fjh());
        }
        this.auba = -1;
        this.aubd = false;
        this.aubb = true;
        this.auar.bga(true);
        this.auaq.bdx(this.aubc ? nfb.bsqc.fjh() : "");
        this.nxf();
    }

    private void nxf() {
        if (this.auba < 0) {
            this.auba = 0;
        }
        while (this.auba < this.auat.size()) {
            azu[] azuArray;
            int n;
            float f;
            float f2;
            int n2;
            List list;
            jik jik2 = (jik)this.auat.get(this.auba);
            if (!jik2.audi) {
                if (!this.aaa(jik2, false, jik2.aucx.ResourceType, 0, 0.0f, 0.0f)) continue;
                return;
            }
            if (!jik2.audj) {
                list = this.nxt();
                n = this.aaa(list, n2 = jik2.aucx.ftc(), f2 = jik2.aucx.ftd(), f = jik2.aucx.fte());
                if (n > 0) {
                    jik2.aqaq.bdx(nfb.bspp.fjh());
                    if (!this.aaa(jik2, true, n, n2, f2, f)) continue;
                    return;
                }
                azuArray = this.aab(list, n2, f2, f);
                this.aaa(jik2, azuArray, 1);
                jik2.audj = true;
                this.aag(jik2);
                this.nxr();
                continue;
            }
            if (jik2.audu && !jik2.audy) {
                list = this.nxt();
                n = this.aaa(list, n2 = jik2.aucx.ftf(), f2 = jik2.aucx.ftg(), f = jik2.aucx.fth());
                if (n > 0) {
                    jik2.aqaq.bdx(nfb.bspq.fjh());
                    if (!this.aaa(jik2, true, n, n2, f2, f)) continue;
                    return;
                }
                azuArray = this.aab(list, n2, f2, f);
                this.aaa(jik2, azuArray, 2);
                jik2.audy = true;
                this.aag(jik2);
                this.nxr();
                continue;
            }
            ++this.auba;
        }
        this.nxm();
    }

    private boolean aaa(jik jik2, boolean bl, int n, int n2, float f, float f2) {
        Object object;
        if (n <= 0) {
            if (bl) {
                jik2.audj = true;
            } else {
                jik2.audi = true;
                jik2.audj = true;
            }
            jik2.aqaq.aab(auam);
            jik2.aqaq.bdx(bl ? nfb.bspr.fjh() : nfb.bsps.fjh());
            return false;
        }
        if (!bl) {
            object = (azu[])this.aubg.get(n);
            if (object != null) {
                this.aaa(jik2, (azu[])object, 0);
                jik2.audi = true;
                this.aag(jik2);
                this.nxr();
                return false;
            }
        } else {
            object = jhv.aaa(n, n2, f, f2);
            if (this.aubh.containsKey(object)) {
                return false;
            }
        }
        if ((object = SFGamelogicInfo.sby().dww(n)) == null || ((String)object).length() == 0) {
            if (bl) {
                this.aubh.put(jhv.aaa(n, n2, f, f2), aubz);
            } else {
                this.aubg.put(n, aubz);
            }
            return false;
        }
        if (!bl) {
            jik2.aqaq.bdx(nfb.bspo.fjh());
        }
        float f3 = jik2.aucx.osb > 0.0f ? jik2.aucx.osb : 0.0f;
        this.aubd = bl;
        this.aubi = bl ? n : 0;
        this.aubj = bl ? n2 : 0;
        this.aubk = bl ? f : 0.0f;
        this.aubl = bl ? f2 : 0.0f;
        int n3 = bl ? 50000 : 50;
        float f4 = bl && f > 0.0f ? SFEnchantmentConstants.acg(f) : 0.0f;
        float f5 = bl && f2 > 0.0f ? SFEnchantmentConstants.acg(f2) : 0.0f;
        this.auao.mfz().aoft.aaa(4, (String)object, null, n3, SFMarketConstants$OrderBy.PRICE, false, null, null, null, 1, Float.valueOf(f3), null, false, bl ? n2 : 0, f4, f5);
        return true;
    }

    private int aaa(List list, int n, float f, float f2) {
        for (Integer n2 : list) {
            String string;
            if (n2 == null || this.aubh.containsKey(string = jhv.aaa(n2, n, f, f2))) continue;
            return n2;
        }
        return 0;
    }

    private azu[] aab(List list, int n, float f, float f2) {
        int n2 = 0;
        for (Integer n3 : list) {
            azu[] azuArray = (azu[])this.aubh.get(jhv.aaa(n3, n, f, f2));
            if (azuArray == null) continue;
            n2 += azuArray.length;
        }
        azu[] azuArray = new azu[n2];
        int n4 = 0;
        for (Integer n5 : list) {
            azu[] azuArray2 = (azu[])this.aubh.get(jhv.aaa(n5, n, f, f2));
            if (azuArray2 == null) continue;
            System.arraycopy(azuArray2, 0, azuArray, n4, azuArray2.length);
            n4 += azuArray2.length;
        }
        return azuArray;
    }

    private jik aab(cet cet2, int n) {
        jik jik2 = new jik();
        jik2.aucx = cet2;
        if (cet2.ftc() > 0 && !this.nxt().isEmpty()) {
            jik2.audh = true;
        }
        if (jik2.audh && cet2.ftf() > 0) {
            jik2.audu = true;
        }
        this.aai(jik2);
        String string = SFGamelogicInfo.sby().dww(cet2.ResourceType);
        if (string == null) {
            string = "<unknown>";
        }
        String string2 = string.startsWith("r_") ? string.substring(2) : string;
        int n2 = 315;
        hry hry2 = hry.cxk(cet2.ResourceType);
        nkh nkh2 = this.dbo(cet2.ResourceType);
        SFGuiDarkfall sFGuiDarkfall = this.auao;
        int n3 = n + 2;
        jik2.asjh = new jhx(this, this.auao, null, new SFPoint(n2 + 4, n3), new SFSize(32, 32), nkh2, hry2, sFGuiDarkfall, nkh2);
        this.aal(jik2.asjh);
        int n4 = n + 7;
        jik2.audk = this.aab(n2 += 40, n4, 260, string2);
        jik2.audl = this.aab(n2 += 260, n4, 60, jhv.aab(jik2));
        jik2.audm = this.aab(n2 += 60, n4, 110, "-");
        jik2.audn = this.aab(n2 += 110, n4, 130, "-");
        jik2.aqaq = this.aab(n2 += 130, n4, 260, "-");
        if (jik2.audh) {
            int n5 = n + 36;
            int n6 = 315;
            int n7 = n5 + 6;
            nkh nkh3 = this.nxg();
            jik2.audo = new kvo((kbr)this.auao, null, new SFPoint(n6 + 4 + 24, n7), new SFSize(24, 24), nkh3);
            this.aal(jik2.audo);
            int n8 = n5 + 7;
            String string3 = jhv.aac(cet2.ftc(), cet2.ftd(), cet2.fte());
            jik2.audp = this.aab((n6 += 40) + 24, n8, 236, string3);
            jik2.audq = this.aab(n6 += 260, n8, 60, jhv.aac(jik2));
            jik2.audr = this.aab(n6 += 60, n8, 110, "-");
            jik2.auds = this.aab(n6 += 110, n8, 130, "-");
            jik2.audt = this.aab(n6 += 130, n8, 260, "-");
            if (jik2.audu) {
                int n9 = n + 72;
                int n10 = 315;
                int n11 = n9 + 6;
                jik2.audz = new kvo((kbr)this.auao, null, new SFPoint(n10 + 4 + 24, n11), new SFSize(24, 24), nkh3);
                this.aal(jik2.audz);
                int n12 = n9 + 7;
                String string4 = jhv.aac(cet2.ftf(), cet2.ftg(), cet2.fth());
                jik2.auea = this.aab((n10 += 40) + 24, n12, 236, string4);
                jik2.aueb = this.aab(n10 += 260, n12, 60, jhv.aad(jik2));
                jik2.auec = this.aab(n10 += 60, n12, 110, "-");
                jik2.aued = this.aab(n10 += 110, n12, 130, "-");
                jik2.auee = this.aab(n10 += 130, n12, 260, "-");
            }
        }
        return jik2;
    }

    private static boolean aaa(jik jik2) {
        return jik2.audf == 0 && jik2.audg == 0 && (!jik2.audu || jik2.audw == 0);
    }

    private static String aab(jik jik2) {
        int n = jik2.aucx.gjm;
        if (jik2.audf == 0) {
            return auag.format(n) + "/" + auag.format(n);
        }
        return "x" + auag.format(jik2.audf) + " of " + auag.format(n);
    }

    private static String aac(jik jik2) {
        int n = jik2.aucx.gjm;
        if (jik2.audg == 0) {
            return auag.format(n) + "/" + auag.format(n);
        }
        return "x" + auag.format(jik2.audg) + " of " + auag.format(n);
    }

    private static String aad(jik jik2) {
        int n = jik2.aucx.gjm;
        if (jik2.audw == 0) {
            return auag.format(n) + "/" + auag.format(n);
        }
        return "x" + auag.format(jik2.audw) + " of " + auag.format(n);
    }

    private static String aae(jik jik2) {
        int n = jik2.aucx.gjm;
        if (jhv.aaa(jik2)) {
            return auag.format(n) + "/" + auag.format(n);
        }
        StringBuilder stringBuilder = new StringBuilder("x");
        if (jik2.audf > 0) {
            stringBuilder.append(auag.format(jik2.audf));
        }
        if (jik2.audg > 0) {
            if (jik2.audf > 0) {
                stringBuilder.append("+");
            }
            stringBuilder.append(auag.format(jik2.audg)).append("g");
        }
        stringBuilder.append(" of ").append(auag.format(n));
        return stringBuilder.toString();
    }

    private nkh dbo(int n) {
        try {
            nkh nkh2;
            hry hry2 = hry.cxk(n);
            if (hry2 != null && (nkh2 = hry2.fja()) != null) {
                return nkh2;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return auaf;
    }

    private nkh nxg() {
        if (this.aubf != null) {
            return this.aubf;
        }
        try {
            hry hry2;
            int n = SFGamelogicInfo.sby().arm("r_Magical Gem Emerald");
            if (n > 0 && (hry2 = hry.cxk(n)) != null) {
                this.aubf = hry2.fja();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (this.aubf == null) {
            this.aubf = auaf;
        }
        return this.aubf;
    }

    private static String dbq(int n) {
        if (n <= 0) {
            return nfb.bsqk.fjh();
        }
        azm azm2 = (azm)SFGamelogicInfo.scf().get(n);
        if (azm2 == null || azm2.Name == null) {
            return nfb.bsqk.fjh();
        }
        String string = azm2.Name;
        if (string.startsWith("r_")) {
            string = string.substring(2);
        }
        return string + " enchant";
    }

    private static String aac(int n, float f, float f2) {
        String string = jhv.dbq(n);
        if (n <= 0) {
            return string;
        }
        String string2 = jhv.abf(f, f2);
        return string2.length() == 0 ? string : string2 + " " + string;
    }

    private static String abf(float f, float f2) {
        boolean bl;
        boolean bl2 = f > 0.0f;
        boolean bl3 = bl = f2 > 0.0f;
        if (!bl2 && !bl) {
            return "";
        }
        if (bl2 && bl) {
            if (Math.abs(f - f2) < 0.001f) {
                return "Q" + jhv.ati(f);
            }
            return "Q" + jhv.ati(f) + "-" + jhv.ati(f2);
        }
        if (bl2) {
            return "Q>=" + jhv.ati(f);
        }
        return "Q<=" + jhv.ati(f2);
    }

    private static String ati(float f) {
        if (Math.abs(f - (float)Math.round(f)) < 0.05f) {
            return Integer.toString(Math.round(f));
        }
        return String.format("%.1f", Float.valueOf(f));
    }

    private SFComponentText aab(int n, int n2, int n3, String string) {
        SFComponentText sFComponentText = new SFComponentText(this.auao, null, new SFPoint(n, n2), new SFSize(n3, 22), SFMarketConstants.exk, string);
        this.aal(sFComponentText);
        return sFComponentText;
    }

    private void fsv() {
        for (Object object : this.auat) {
            if (((jik)object).asjh != null) {
                ((jik)object).asjh.ous();
            }
            ((jik)object).audk.ous();
            ((jik)object).audl.ous();
            ((jik)object).audm.ous();
            ((jik)object).audn.ous();
            ((jik)object).aqaq.ous();
            if (((jik)object).audo != null) {
                ((jik)object).audo.ous();
            }
            if (((jik)object).audp != null) {
                ((jik)object).audp.ous();
            }
            if (((jik)object).audq != null) {
                ((jik)object).audq.ous();
            }
            if (((jik)object).audr != null) {
                ((jik)object).audr.ous();
            }
            if (((jik)object).auds != null) {
                ((jik)object).auds.ous();
            }
            if (((jik)object).audt != null) {
                ((jik)object).audt.ous();
            }
            if (((jik)object).audz != null) {
                ((jik)object).audz.ous();
            }
            if (((jik)object).auea != null) {
                ((jik)object).auea.ous();
            }
            if (((jik)object).aueb != null) {
                ((jik)object).aueb.ous();
            }
            if (((jik)object).auec != null) {
                ((jik)object).auec.ous();
            }
            if (((jik)object).aued != null) {
                ((jik)object).aued.ous();
            }
            if (((jik)object).auee == null) continue;
            ((jik)object).auee.ous();
        }
        this.auat.clear();
        for (Object object : this.auav) {
            if (((jio)object).auep == null) continue;
            ((jio)object).auep.ous();
        }
        this.auav.clear();
        this.auaw = 0;
        this.nxc();
        this.auba = -1;
        this.aubb = false;
        this.aubc = false;
    }

    private static String dbr(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree.adz(n, SFResourceConstants.ujb) || sFListItemTree.adz(n, SFResourceConstants.uka) || sFListItemTree.adz(n, SFResourceConstants.ulo)) {
            return "Armor";
        }
        if (sFListItemTree.adz(n, SFResourceConstants.ugx)) {
            return "Weapons";
        }
        if (sFListItemTree.adz(n, SFResourceConstants.ulb)) {
            return "Reagents";
        }
        if (sFListItemTree.adz(n, SFResourceConstants.uli) || sFListItemTree.adz(n, SFResourceConstants.ukf)) {
            return "Potions";
        }
        if (sFListItemTree.adz(n, SFResourceConstants.ukq)) {
            return "Food";
        }
        if (sFListItemTree.adz(n, SFResourceConstants.ula)) {
            return "Materials";
        }
        return "Other";
    }

    private void aac(String string, List list) {
        jio jio2 = new jio();
        jio2.Name = string;
        jio2.auep = new lfr((kbr)this.auao, null, new SFPoint(315, 0), new SFSize(320, 22), SFControlButton$Mode.Click, this.auao.awyx, jhv.aaa(jio2, list.size()));
        this.aal(jio2.auep);
        jio2.auep.pti().aaa(true, new jhy(this, jio2));
        for (cet cet2 : list) {
            jik jik2 = this.aad(cet2);
            jio2.aqgg.add(jik2);
            this.auat.add(jik2);
        }
        this.auav.add(jio2);
    }

    static String aaa(jio jio2, int n) {
        return (jio2.aueo ? "[+] " : "[-] ") + jhv.bbt(jio2.Name) + "   (" + n + ")";
    }

    private static String bbt(String string) {
        if ("Armor".equals(string)) {
            return nfb.bsoz.fjh();
        }
        if ("Weapons".equals(string)) {
            return nfb.bspa.fjh();
        }
        if ("Reagents".equals(string)) {
            return nfb.bspb.fjh();
        }
        if ("Potions".equals(string)) {
            return nfb.bspc.fjh();
        }
        if ("Food".equals(string)) {
            return nfb.bspd.fjh();
        }
        if ("Materials".equals(string)) {
            return nfb.bspe.fjh();
        }
        if ("Other".equals(string)) {
            return nfb.bspf.fjh();
        }
        return string;
    }

    private jik aad(cet cet2) {
        return this.aab(cet2, -10000);
    }

    void nxh() {
        int n = 80 - this.auaw;
        for (jio jio2 : this.auav) {
            boolean bl;
            boolean bl2 = bl = n >= 80 && n + 22 <= this.auaz;
            if (bl) {
                jio2.auep.abk(new SFPoint(315, n));
                jio2.auep.bew(false);
            } else {
                jio2.auep.bew(true);
            }
            n += 22;
            for (jik jik2 : jio2.aqgg) {
                boolean bl3;
                if (jio2.aueo) {
                    jhv.aaa(jik2, false);
                    continue;
                }
                int n2 = jhv.aaf(jik2);
                boolean bl4 = bl3 = n >= 80 && n + n2 <= this.auaz;
                if (bl3) {
                    this.aaa(jik2, n);
                    jhv.aaa(jik2, true);
                } else {
                    jhv.aaa(jik2, false);
                }
                n += n2;
            }
            n += 4;
        }
        this.nxl();
    }

    private static int aaf(jik jik2) {
        int n = 0;
        if (jik2.audh) {
            n = 1;
        }
        if (jik2.audu) {
            n = 2;
        }
        return 36 * (1 + n);
    }

    private void aaa(jik jik2, int n) {
        int n2 = 315;
        int n3 = n + 2;
        int n4 = n + 7;
        if (jik2.asjh != null) {
            jik2.asjh.abk(new SFPoint(n2 + 4, n3));
        }
        jik2.audk.abk(new SFPoint(n2 += 40, n4));
        jik2.audl.abk(new SFPoint(n2 += 260, n4));
        jik2.audm.abk(new SFPoint(n2 += 60, n4));
        jik2.audn.abk(new SFPoint(n2 += 110, n4));
        jik2.aqaq.abk(new SFPoint(n2 += 130, n4));
        if (jik2.audo != null) {
            jhv.aaa(n + 36, jik2.audo, jik2.audp, jik2.audq, jik2.audr, jik2.auds, jik2.audt);
        }
        if (jik2.audz != null) {
            jhv.aaa(n + 72, jik2.audz, jik2.auea, jik2.aueb, jik2.auec, jik2.aued, jik2.auee);
        }
    }

    private static void aaa(int n, kvo kvo2, SFComponentText sFComponentText, SFComponentText sFComponentText2, SFComponentText sFComponentText3, SFComponentText sFComponentText4, SFComponentText sFComponentText5) {
        int n2 = 315;
        int n3 = n + 6;
        int n4 = n + 7;
        kvo2.abk(new SFPoint(n2 + 4 + 24, n3));
        sFComponentText.abk(new SFPoint((n2 += 40) + 24, n4));
        sFComponentText2.abk(new SFPoint(n2 += 260, n4));
        sFComponentText3.abk(new SFPoint(n2 += 60, n4));
        sFComponentText4.abk(new SFPoint(n2 += 110, n4));
        sFComponentText5.abk(new SFPoint(n2 += 130, n4));
    }

    private static void aaa(jik jik2, boolean bl) {
        boolean bl2;
        boolean bl3 = bl2 = !bl;
        if (jik2.asjh != null) {
            jik2.asjh.bew(bl2);
        }
        jik2.audk.bew(bl2);
        jik2.audl.bew(bl2);
        jik2.audm.bew(bl2);
        jik2.audn.bew(bl2);
        jik2.aqaq.bew(bl2);
        if (jik2.audo != null) {
            jik2.audo.bew(bl2);
        }
        if (jik2.audp != null) {
            jik2.audp.bew(bl2);
        }
        if (jik2.audq != null) {
            jik2.audq.bew(bl2);
        }
        if (jik2.audr != null) {
            jik2.audr.bew(bl2);
        }
        if (jik2.auds != null) {
            jik2.auds.bew(bl2);
        }
        if (jik2.audt != null) {
            jik2.audt.bew(bl2);
        }
        if (jik2.audz != null) {
            jik2.audz.bew(bl2);
        }
        if (jik2.auea != null) {
            jik2.auea.bew(bl2);
        }
        if (jik2.aueb != null) {
            jik2.aueb.bew(bl2);
        }
        if (jik2.auec != null) {
            jik2.auec.bew(bl2);
        }
        if (jik2.aued != null) {
            jik2.aued.bew(bl2);
        }
        if (jik2.auee != null) {
            jik2.auee.bew(bl2);
        }
    }

    private int nxi() {
        int n = 0;
        for (jio jio2 : this.auav) {
            n += 22;
            if (!jio2.aueo) {
                for (jik jik2 : jio2.aqgg) {
                    n += jhv.aaf(jik2);
                }
            }
            n += 4;
        }
        return n;
    }

    private int nxj() {
        int n = this.auaz - 80;
        int n2 = this.nxi();
        return Math.max(0, n2 - n);
    }

    void nxk() {
        int n = this.nxj();
        if (this.auaw > n) {
            this.auaw = n;
        }
        if (this.auaw < 0) {
            this.auaw = 0;
        }
    }

    void dbs(int n) {
        int n2 = this.nxj();
        if (n2 <= 0) {
            return;
        }
        int n3 = this.auaw + n;
        if (n3 < 0) {
            n3 = 0;
        }
        if (n3 > n2) {
            n3 = n2;
        }
        if (n3 == this.auaw) {
            return;
        }
        this.auaw = n3;
        this.nxh();
    }

    private void nxl() {
        if (this.appc == null) {
            return;
        }
        int n = this.nxj();
        if (n <= 0) {
            this.appc.bew(true);
            return;
        }
        this.appc.bew(false);
        this.appc.aip(this.nxi(), this.auaw);
    }

    @Override
    public boolean cww(int n) {
        if (this.auav.isEmpty()) {
            return false;
        }
        int n2 = this.nxj();
        if (n2 <= 0) {
            return false;
        }
        int n3 = this.auaw - n * 36;
        if (n3 < 0) {
            n3 = 0;
        }
        if (n3 > n2) {
            n3 = n2;
        }
        if (n3 == this.auaw) {
            return true;
        }
        this.auaw = n3;
        this.nxh();
        return true;
    }

    public void aaa(azu[] azuArray, boolean bl) {
        if (!bl) {
            return;
        }
        if (this.auba < 0 || this.auba >= this.auat.size()) {
            return;
        }
        jik jik2 = (jik)this.auat.get(this.auba);
        boolean bl2 = this.aubd;
        if (bl2) {
            if (this.aubi > 0) {
                String string = jhv.aaa(this.aubi, this.aubj, this.aubk, this.aubl);
                this.aubh.put(string, azuArray != null ? azuArray : aubz);
            }
            this.nxf();
            return;
        }
        this.aubg.put(jik2.aucx.ResourceType, azuArray != null ? azuArray : aubz);
        this.aaa(jik2, azuArray, 0);
        jik2.audi = true;
        this.aag(jik2);
        this.nxr();
        this.nxf();
    }

    /*
     * WARNING - void declaration
     */
    private void aaa(jik jik2, azu[] azuArray, int n) {
        void var14_26;
        Integer n2;
        Set<Integer> set2 = n == 0 ? Collections.singleton(jik2.aucx.ResourceType) : new HashSet<Integer>(this.nxt());
        BigDecimal bigDecimal = BigDecimal.ZERO;
        Iterator iterator = jik2.aucy.iterator();
        while (iterator.hasNext()) {
            jim jim2 = (jim)iterator.next();
            if (jim2.auek == n) {
                iterator.remove();
                continue;
            }
            try {
                bigDecimal = bigDecimal.add(new BigDecimal(jim2.auej.hil).multiply(BigDecimal.valueOf(jim2.gjm)));
            }
            catch (NumberFormatException numberFormatException) {}
        }
        if (n == 0) {
            jik2.aucz = 0;
        } else if (n == 1) {
            jik2.auda = 0;
        } else {
            jik2.audv = 0;
        }
        if (azuArray == null || azuArray.length == 0) {
            jik2.audb = bigDecimal;
            return;
        }
        int n3 = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        if (n == 1) {
            n3 = jik2.aucx.ftc();
            f = jik2.aucx.ftd();
            f2 = jik2.aucx.fte();
        } else if (n == 2) {
            n3 = jik2.aucx.ftf();
            f = jik2.aucx.ftg();
            f2 = jik2.aucx.fth();
        }
        ArrayList<azu> arrayList = new ArrayList<azu>(azuArray.length);
        for (azu object2 : azuArray) {
            if (object2 == null || !set2.contains(object2.ResourceType) || (n == 0 ? !jik2.audh && !jhv.aaa(object2, jik2.aucx) : !jhv.aab(object2, n3, f, f2))) continue;
            arrayList.add(object2);
        }
        if (n != 0 && n3 > 0 && (f > 0.0f || f2 > 0.0f)) {
            int n4 = n3;
            float f3 = (f + f2) * 0.5f;
            Collections.sort(arrayList, new jhz(this, n4, f3));
        } else {
            Collections.sort(arrayList, reu.aab(true, this.auao.mfz().aofz.obb()));
        }
        int n5 = n == 0 ? jik2.audf : (n == 1 ? jik2.audg : jik2.audw);
        HashMap<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
        for (jik jik3 : this.auat) {
            for (jim jim2 : jik3.aucy) {
                if (jim2 == null || jim2.auej == null || jik3 == jik2 && jim2.auek == n) continue;
                n2 = (Integer)hashMap.get(jim2.auej.ID);
                hashMap.put(jim2.auej.ID, (n2 == null ? 0 : n2) + jim2.gjm);
            }
        }
        int n6 = n5;
        BigDecimal bigDecimal2 = bigDecimal;
        for (azu azu2 : arrayList) {
            BigDecimal bigDecimal3;
            if (n6 <= 0) break;
            n2 = (Integer)hashMap.get(azu2.ID);
            int n4 = azu2.gjm - (n2 == null ? 0 : n2);
            if (n4 <= 0) continue;
            int n7 = Math.min(n6, n4);
            try {
                bigDecimal3 = new BigDecimal(azu2.hil).multiply(BigDecimal.valueOf(n7));
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            jim jim3 = new jim();
            jim3.auej = azu2;
            jim3.gjm = n7;
            jim3.auek = n;
            jim3.auel = n != 0;
            jik2.aucy.add(jim3);
            BigDecimal bigDecimal4 = var14_26.add(bigDecimal3);
            if (n == 0) {
                jik2.aucz += n7;
            } else if (n == 1) {
                jik2.auda += n7;
            } else {
                jik2.audv += n7;
            }
            n6 -= n7;
            Integer n8 = (Integer)hashMap.get(azu2.ID);
            hashMap.put(azu2.ID, (n8 == null ? 0 : n8) + n7);
        }
        jik2.audb = var14_26;
    }

    private void aag(jik jik2) {
        int n = jik2.audf;
        int n2 = jik2.audg;
        boolean bl = jik2.audh;
        boolean bl2 = jik2.audi && jik2.audj;
        jim jim2 = null;
        jim jim3 = null;
        jim jim4 = null;
        BigDecimal bigDecimal = BigDecimal.ZERO;
        BigDecimal bigDecimal2 = BigDecimal.ZERO;
        BigDecimal bigDecimal3 = BigDecimal.ZERO;
        for (jim jim5 : jik2.aucy) {
            BigDecimal bigDecimal4;
            try {
                bigDecimal4 = new BigDecimal(jim5.auej.hil).multiply(BigDecimal.valueOf(jim5.gjm));
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            if (jim5.auek == 1) {
                if (jim3 == null) {
                    jim3 = jim5;
                }
                bigDecimal2 = bigDecimal2.add(bigDecimal4);
                continue;
            }
            if (jim5.auek == 2) {
                if (jim4 == null) {
                    jim4 = jim5;
                }
                bigDecimal3 = bigDecimal3.add(bigDecimal4);
                continue;
            }
            if (jim2 == null) {
                jim2 = jim5;
            }
            bigDecimal = bigDecimal.add(bigDecimal4);
        }
        jik2.audm.bdx(jim2 != null ? jhv.bbv(jim2.auej.hil) : "-");
        jik2.audn.bdx(bigDecimal.signum() > 0 ? auag.format(bigDecimal) : "-");
        jik2.audl.bdx(jhv.aab(jik2));
        jhv.aaa(jik2.aqaq, jik2.audi, n, jik2.aucz, nfb.bsqa.fjh(), false);
        if (bl && jik2.audt != null) {
            jik2.audr.bdx(jim3 != null ? jhv.bbv(jim3.auej.hil) : "-");
            jik2.auds.bdx(bigDecimal2.signum() > 0 ? auag.format(bigDecimal2) : "-");
            jik2.audq.bdx(jhv.aac(jik2));
            jhv.aaa(jik2.audt, jik2.audj, n2, jik2.auda, nfb.bsqb.fjh(), jim3 != null && jik2.audj && jik2.auda >= n2);
        }
        if (jik2.audu && jik2.auee != null) {
            int n3 = jik2.audw;
            jik2.auec.bdx(jim4 != null ? jhv.bbv(jim4.auej.hil) : "-");
            jik2.aued.bdx(bigDecimal3.signum() > 0 ? auag.format(bigDecimal3) : "-");
            jik2.aueb.bdx(jhv.aad(jik2));
            jhv.aaa(jik2.auee, jik2.audy, n3, jik2.audv, nfb.bsqb.fjh(), jim4 != null && jik2.audy && jik2.audv >= n3);
        }
        if (!bl2) {
            // empty if block
        }
    }

    private static void aaa(SFComponentText sFComponentText, boolean bl, int n, int n2, String string, boolean bl2) {
        if (sFComponentText == null) {
            return;
        }
        if (n == 0) {
            sFComponentText.aab(auak);
            sFComponentText.bdx(nfb.bspm.fjh());
            return;
        }
        if (!bl) {
            sFComponentText.aab(aual);
            sFComponentText.bdx(nfb.bspo.fjh());
            return;
        }
        if (n2 >= n) {
            sFComponentText.aab(auak);
            sFComponentText.bdx(nfb.bspt.fjh());
            return;
        }
        if (n2 == 0) {
            sFComponentText.aab(auam);
            sFComponentText.bdx(nfb.bspu.fjh());
            return;
        }
        sFComponentText.aab(aual);
        sFComponentText.bdx(nfb.bspv.aad(new nly(auag.format(n2)), new nly(auag.format(n)), new nly(string)).fjh());
    }

    private void nxm() {
        this.auba = -1;
        this.aubb = false;
        this.nxr();
        if (this.aubc) {
            this.aubc = false;
            this.nxn();
        }
    }

    private void nxn() {
        Object object2;
        BigDecimal bigDecimal = BigDecimal.ZERO;
        for (Object object2 : this.auat) {
            if (((jik)object2).aucy.isEmpty()) continue;
            bigDecimal = bigDecimal.add(((jik)object2).audb);
        }
        BigDecimal bigDecimal2 = this.nxs();
        object2 = this.nxo();
        SFComponentLoadoutPurchasePopup.aaa(this.auao, SFComponentLoadoutPurchasePopup$Mode.CONFIRM, (List)object2, bigDecimal.longValue(), bigDecimal2.longValue(), new jia(this, (List)object2));
    }

    private List nxo() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Iterator iterator : this.auat) {
            long l;
            long l2;
            jhu jhu2;
            boolean bl;
            int n;
            int n2 = ((jik)((Object)iterator)).audf;
            int n3 = ((jik)((Object)iterator)).audh ? ((jik)((Object)iterator)).audg : 0;
            int n4 = n = ((jik)((Object)iterator)).audu ? ((jik)((Object)iterator)).audw : 0;
            if (n2 == 0 && n3 == 0 && n == 0) continue;
            ArrayList<jhu> arrayList3 = new ArrayList<jhu>(3);
            String string = ((jik)((Object)iterator)).audk != null && ((jik)((Object)iterator)).audk.pqo() != null ? ((jik)((Object)iterator)).audk.pqo() : nfb.bsrk.fjh();
            boolean bl2 = bl = n2 > 0;
            if (n2 > 0) {
                jhu2 = new jhu();
                jhu2.ResourceType = ((jik)((Object)iterator)).aucx.ResourceType;
                jhu2.Name = string;
                jhu2.gjm = n2;
                long l3 = jhv.aab(iterator, 0);
                long l4 = jhv.aac(iterator, 0);
                boolean bl3 = ((jik)((Object)iterator)).aucz < n2;
                jhu2.atyv = l3 >= 0L ? l3 : -1L;
                jhu2.atyw = l4 >= 0L ? l4 : -1L;
                jhu2.atyx = false;
                jhu2.atyy = bl3;
                jhu2.atyz = new jin((jik)((Object)iterator), 0);
                arrayList3.add(jhu2);
            }
            if (n3 > 0) {
                jhu2 = new jhu();
                int n5 = jhv.aad(iterator, 1);
                jhu2.ResourceType = n5 > 0 ? n5 : ((jik)((Object)iterator)).aucx.ResourceType;
                jhu2.Name = jhv.aac(((jik)((Object)iterator)).aucx.ftc(), ((jik)((Object)iterator)).aucx.ftd(), ((jik)((Object)iterator)).aucx.fte());
                jhu2.gjm = n3;
                l2 = jhv.aab(iterator, 1);
                l = jhv.aac(iterator, 1);
                jhu2.atyv = l2 >= 0L ? l2 : -1L;
                jhu2.atyw = l >= 0L ? l : -1L;
                jhu2.atyx = true;
                jhu2.atyy = ((jik)((Object)iterator)).auda < n3;
                jhu2.atyz = new jin((jik)((Object)iterator), 1);
                jhu2.atzb = bl;
                arrayList3.add(jhu2);
            }
            if (n > 0) {
                jhu2 = new jhu();
                int n6 = jhv.aad(iterator, 2);
                jhu2.ResourceType = n6 > 0 ? n6 : ((jik)((Object)iterator)).aucx.ResourceType;
                jhu2.Name = jhv.aac(((jik)((Object)iterator)).aucx.ftf(), ((jik)((Object)iterator)).aucx.ftg(), ((jik)((Object)iterator)).aucx.fth());
                jhu2.gjm = n;
                l2 = jhv.aab(iterator, 2);
                l = jhv.aac(iterator, 2);
                jhu2.atyv = l2 >= 0L ? l2 : -1L;
                jhu2.atyw = l >= 0L ? l : -1L;
                jhu2.atyx = true;
                jhu2.atyy = ((jik)((Object)iterator)).audv < n;
                jhu2.atyz = new jin((jik)((Object)iterator), 2);
                jhu2.atzb = bl;
                arrayList3.add(jhu2);
            }
            boolean bl4 = false;
            for (jhu jhu3 : arrayList3) {
                if (jhu3.atyy) continue;
                bl4 = true;
                break;
            }
            (bl4 ? arrayList : arrayList2).add(arrayList3);
        }
        ArrayList arrayList4 = new ArrayList();
        for (List list : arrayList) {
            arrayList4.addAll(list);
        }
        for (List list : arrayList2) {
            arrayList4.addAll(list);
        }
        return arrayList4;
    }

    private static long aab(jik jik2, int n) {
        for (jim jim2 : jik2.aucy) {
            if (jim2.auek != n) continue;
            return jhv.bbu(jim2.auej.hil);
        }
        return -1L;
    }

    private static long bbu(String string) {
        try {
            return new BigDecimal(string).setScale(0, RoundingMode.HALF_UP).longValue();
        }
        catch (NumberFormatException numberFormatException) {
            return 0L;
        }
    }

    private static long aac(jik jik2, int n) {
        BigDecimal bigDecimal = BigDecimal.ZERO;
        boolean bl = false;
        for (jim jim2 : jik2.aucy) {
            if (jim2.auek != n) continue;
            bl = true;
            try {
                BigDecimal bigDecimal2 = new BigDecimal(jim2.auej.hil).multiply(BigDecimal.valueOf(jim2.gjm));
                bigDecimal = bigDecimal.add(bigDecimal2);
            }
            catch (NumberFormatException numberFormatException) {}
        }
        if (!bl) {
            return -1L;
        }
        return bigDecimal.setScale(0, RoundingMode.HALF_UP).longValue();
    }

    private static int aad(jik jik2, int n) {
        for (jim jim2 : jik2.aucy) {
            if (jim2.auek != n || jim2.auej == null) continue;
            return jim2.auej.ResourceType;
        }
        return 0;
    }

    void nxp() {
        if (this.auay == null || this.auat.isEmpty()) {
            return;
        }
        if (this.aubb || this.aubn != null) {
            return;
        }
        this.aubg.clear();
        this.aubh.clear();
        this.aubm.clear();
        this.aubc = true;
        this.nxq();
    }

    void adz(List list) {
        this.aea(list);
    }

    private void nxq() {
        if (this.auay == null || this.auay.aipi == null) {
            this.nxe();
            return;
        }
        cet[] cetArray = this.auay.aipi.fsu();
        if (cetArray == null || cetArray.length == 0) {
            this.nxe();
            return;
        }
        this.aubn = cetArray;
        this.auaq.bdx(nfb.bsqd.fjh());
        this.auar.bga(true);
        this.auao.mfz().aoft.aab(cetArray);
    }

    public void aab(gaj gaj2) {
        if (this.aubn == null) {
            return;
        }
        cet[] cetArray = this.aubn;
        this.aubn = null;
        int n = cetArray.length;
        int[] nArray = gaj2.aiqo;
        int[] nArray2 = gaj2.aiqp;
        int[] nArray3 = gaj2.aiqq;
        int[] nArray4 = gaj2.aiqr;
        if (nArray == null || nArray2 == null || nArray3 == null || nArray.length != n || nArray2.length != n || nArray3.length != n) {
            this.nxe();
            return;
        }
        boolean bl = nArray4 != null && nArray4.length == n;
        for (int i = 0; i < n; ++i) {
            if (cetArray[i] == null) continue;
            this.aubm.put(cetArray[i], new int[]{nArray[i], nArray2[i], nArray3[i], bl ? nArray4[i] : 0});
        }
        this.nxe();
    }

    private void aea(List list) {
        Serializable serializable;
        Object object;
        IdentityHashMap<jik, Integer> identityHashMap = new IdentityHashMap<jik, Integer>();
        if (list != null) {
            for (jhu jhu2 : list) {
                if (!jhu2.atza || !(jhu2.atyz instanceof jin)) continue;
                object = (jin)jhu2.atyz;
                serializable = (Integer)identityHashMap.get(((jin)object).auem);
                int n = (serializable != null ? (Integer)serializable : 0) | 1 << ((jin)object).auen;
                identityHashMap.put(((jin)object).auem, n);
            }
        }
        int n = 0;
        int n2 = 0;
        object = new ArrayList();
        serializable = new ArrayList();
        for (jik jik2 : this.auat) {
            boolean bl;
            if (jik2.aucy.isEmpty()) {
                serializable.add(jik2);
                continue;
            }
            Integer n3 = (Integer)identityHashMap.get(jik2);
            int n4 = n3 != null ? n3 : 0;
            boolean bl2 = (n4 & 1) != 0;
            boolean bl3 = (n4 & 2) != 0;
            boolean bl4 = (n4 & 4) != 0;
            for (jim jim2 : jik2.aucy) {
                BigDecimal bigDecimal;
                if ((n4 & 1 << jim2.auek) != 0) continue;
                try {
                    bigDecimal = new BigDecimal(jim2.auej.hil);
                }
                catch (NumberFormatException numberFormatException) {
                    continue;
                }
                this.auao.mfz().aoft.aaa(jim2.auej.ID, jim2.gjm, bigDecimal);
                ++n;
            }
            int n5 = bl2 ? 0 : jik2.aucz;
            int n6 = bl3 ? 0 : jik2.auda;
            int n7 = bl4 ? 0 : jik2.audv;
            boolean bl5 = n5 >= jik2.audf;
            boolean bl6 = !jik2.audh || n6 >= jik2.audg;
            boolean bl7 = bl = !jik2.audu || n7 >= jik2.audw;
            if (bl5 && bl6 && bl) {
                ++n2;
                jik2.aqaq.bdx(jik2.audf > 0 ? nfb.bspw.aad(new nly(auag.format(n5))).fjh() : nfb.bspt.fjh());
            } else {
                object.add(jik2);
                jik2.aqaq.bdx(jik2.audf > 0 ? nfb.bspx.aad(new nly(auag.format(n5)), new nly(auag.format(jik2.audf))).fjh() : nfb.bspu.fjh());
            }
            if (jik2.audt != null) {
                if (jik2.audg == 0) {
                    jik2.audt.aab(auak);
                    jik2.audt.bdx(nfb.bspm.fjh());
                } else if (n6 >= jik2.audg) {
                    jik2.audt.aab(auak);
                    jik2.audt.bdx(nfb.bspy.aad(new nly(auag.format(n6))).fjh());
                } else {
                    jik2.audt.aab(aual);
                    jik2.audt.bdx(nfb.bspz.aad(new nly(auag.format(n6)), new nly(auag.format(jik2.audg))).fjh());
                }
            }
            if (jik2.auee == null) continue;
            if (jik2.audw == 0) {
                jik2.auee.aab(auak);
                jik2.auee.bdx(nfb.bspm.fjh());
                continue;
            }
            if (n7 >= jik2.audw) {
                jik2.auee.aab(auak);
                jik2.auee.bdx(nfb.bspy.aad(new nly(auag.format(n7))).fjh());
                continue;
            }
            jik2.auee.aab(aual);
            jik2.auee.bdx(nfb.bspz.aad(new nly(auag.format(n7)), new nly(auag.format(jik2.audw))).fjh());
        }
        this.auar.bga(true);
        this.auaq.bdx(nfb.bsqz.aad(new nls(n), new nls(n2), object.isEmpty() ? new nly("") : nfb.bsrb.aad(new nls(object.size())), serializable.isEmpty() ? new nly("") : nfb.bsrc.aad(new nls(serializable.size()))).fjh());
        if (!object.isEmpty() || !serializable.isEmpty()) {
            this.aaa(n, n2, (List)object, (List)((Object)serializable));
        }
    }

    private void aaa(int n, int n2, List list, List list2) {
        List list3 = this.aac(list, list2);
        if (list3.isEmpty()) {
            return;
        }
        long l = 0L;
        for (jhu jhu2 : list3) {
            if (jhu2.atyw <= 0L) continue;
            l += jhu2.atyw;
        }
        long l2 = this.nxs().longValue();
        SFComponentLoadoutPurchasePopup.aaa(this.auao, SFComponentLoadoutPurchasePopup$Mode.RESULT, list3, l, l2, null);
    }

    private List aac(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        for (jik jik2 : list) {
            this.aaa(arrayList, jik2, false);
        }
        for (jik jik2 : list2) {
            this.aaa(arrayList, jik2, true);
        }
        return arrayList;
    }

    private void aaa(List list, jik jik2, boolean bl) {
        long l;
        long l2;
        jhu jhu2;
        String string;
        String string2 = string = jik2.audk != null && jik2.audk.pqo() != null ? jik2.audk.pqo() : nfb.bsrk.fjh();
        if (jik2.audf > 0) {
            jhu2 = new jhu();
            jhu2.ResourceType = jik2.aucx.ResourceType;
            jhu2.Name = string;
            jhu2.gjm = jik2.audf;
            long l3 = jhv.aab(jik2, 0);
            jhu2.atyv = l3 >= 0L ? l3 : -1L;
            long l4 = jhv.aac(jik2, 0);
            jhu2.atyw = l4 >= 0L ? l4 : -1L;
            jhu2.atyx = false;
            jhu2.atyy = bl || jik2.aucz < jik2.audf;
            list.add(jhu2);
        }
        if (jik2.audh && jik2.audg > 0) {
            jhu2 = new jhu();
            int n = jhv.aad(jik2, 1);
            jhu2.ResourceType = n > 0 ? n : jik2.aucx.ResourceType;
            jhu2.Name = jhv.aac(jik2.aucx.ftc(), jik2.aucx.ftd(), jik2.aucx.fte());
            jhu2.gjm = jik2.audg;
            l2 = jhv.aab(jik2, 1);
            jhu2.atyv = l2 >= 0L ? l2 : -1L;
            l = jhv.aac(jik2, 1);
            jhu2.atyw = l >= 0L ? l : -1L;
            jhu2.atyx = true;
            jhu2.atyy = bl || jik2.auda < jik2.audg;
            list.add(jhu2);
        }
        if (jik2.audu && jik2.audw > 0) {
            jhu2 = new jhu();
            int n = jhv.aad(jik2, 2);
            jhu2.ResourceType = n > 0 ? n : jik2.aucx.ResourceType;
            jhu2.Name = jhv.aac(jik2.aucx.ftf(), jik2.aucx.ftg(), jik2.aucx.fth());
            jhu2.gjm = jik2.audw;
            l2 = jhv.aab(jik2, 2);
            jhu2.atyv = l2 >= 0L ? l2 : -1L;
            l = jhv.aac(jik2, 2);
            jhu2.atyw = l >= 0L ? l : -1L;
            jhu2.atyx = true;
            jhu2.atyy = bl || jik2.audv < jik2.audw;
            list.add(jhu2);
        }
    }

    void nxr() {
        BigDecimal bigDecimal = BigDecimal.ZERO;
        int n = 0;
        int n2 = 0;
        for (jik jik2 : this.auat) {
            boolean bl;
            if (jik2.aucy.isEmpty()) continue;
            ++n;
            boolean bl2 = jik2.aucz >= jik2.audf;
            boolean bl3 = !jik2.audh || jik2.auda >= jik2.audg;
            boolean bl4 = bl = !jik2.audu || jik2.audv >= jik2.audw;
            if (!(bl2 && bl3 && bl)) {
                ++n2;
            }
            bigDecimal = bigDecimal.add(jik2.audb);
        }
        BigDecimal bigDecimal2 = this.nxs();
        boolean bl = bigDecimal2.compareTo(bigDecimal) >= 0;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Total (").append(n).append("/").append(this.auat.size()).append(" in stock");
        if (n2 > 0) {
            stringBuilder.append(", ").append(n2).append(" partial");
        }
        stringBuilder.append("): ").append(auag.format(bigDecimal)).append(" gold");
        stringBuilder.append("   |   You have: ").append(auag.format(bigDecimal2));
        if (n > 0 && !bl) {
            stringBuilder.append("  (insufficient gold)");
        }
        this.auaq.bdx(stringBuilder.toString());
        if (!this.aubb) {
            this.auar.bga(n == 0 || !bl);
        }
    }

    private BigDecimal nxs() {
        return this.auao.mfz().aofz.yli();
    }

    private List nxt() {
        if (this.aube != null) {
            return this.aube;
        }
        this.aube = new ArrayList();
        Map map2 = SFEnchantmentConstants.chi();
        if (map2 == null) {
            return this.aube;
        }
        for (azl azl2 : map2.values()) {
            int n;
            if (azl2 == null || (n = azl2.chg()) <= 0) continue;
            this.aube.add(n);
        }
        return this.aube;
    }

    static int abj(String string, String string2) {
        try {
            return new BigDecimal(string).compareTo(new BigDecimal(string2));
        }
        catch (NumberFormatException numberFormatException) {
            return 0;
        }
    }

    private String aah(jik jik2) {
        jim jim2 = null;
        for (jim jim3 : jik2.aucy) {
            if (!jim3.auel) continue;
            if (jim2 == null) {
                jim2 = jim3;
                continue;
            }
            if (jhv.abj(jim3.auej.hil, jim2.auej.hil) >= 0) continue;
            jim2 = jim3;
        }
        if (jim2 == null) {
            return "no gem";
        }
        Object object = SFGamelogicInfo.sby().dww(jim2.auej.ResourceType);
        if (object == null) {
            object = "?";
        }
        if (((String)object).startsWith("r_")) {
            object = ((String)object).substring(2);
        }
        if (((String)object).startsWith("Magical Gem ")) {
            object = ((String)object).substring(12);
        } else if (((String)object).startsWith("Magical ")) {
            object = ((String)object).substring(8);
        }
        float f = jhv.aak(jim2.auej.caq);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        if (f > 0.0f) {
            stringBuilder.append(" Q").append(jhv.atj(f));
        }
        stringBuilder.append(" @ ").append(jhv.bbv(jim2.auej.hil)).append("g");
        return stringBuilder.toString();
    }

    private static float aak(afm[] afmArray) {
        if (afmArray == null) {
            return 0.0f;
        }
        for (afm afm2 : afmArray) {
            if (afm2 == null || afm2.getType() != 11040 || !(afm2 instanceof afu)) continue;
            return ((afu)afm2).aom();
        }
        return 0.0f;
    }

    private static String atj(float f) {
        return aucd.format(f);
    }

    private static boolean aaa(azu azu2, cet cet2) {
        int n = cet2.ftc();
        if (n == -1) {
            return true;
        }
        aft aft2 = jhv.aaa(azu2.caq, 1600);
        aft aft3 = jhv.aaa(azu2.caq, 1584);
        if (n == 0) {
            return aft2 == null && aft3 == null;
        }
        aft aft4 = null;
        aft aft5 = null;
        if (aft2 != null && aft2.aoc() == n) {
            aft4 = aft2;
            aft5 = aft3;
        } else if (aft3 != null && aft3.aoc() == n) {
            aft4 = aft3;
            aft5 = aft2;
        }
        if (aft4 == null) {
            return false;
        }
        if (!jhv.aaa(aft4, n, cet2.ftd(), cet2.fte())) {
            return false;
        }
        int n2 = cet2.ftf();
        if (n2 <= 0) {
            return true;
        }
        if (aft5 == null || aft5.aoc() != n2) {
            return false;
        }
        return jhv.aaa(aft5, n2, cet2.ftg(), cet2.fth());
    }

    private static boolean aab(azu azu2, int n, float f, float f2) {
        if (n <= 0 || azu2 == null) {
            return false;
        }
        aft aft2 = jhv.aaa(azu2.caq, 1600);
        aft aft3 = jhv.aaa(azu2.caq, 1584);
        aft aft4 = null;
        if (aft2 != null && aft2.aoc() == n) {
            aft4 = aft2;
        } else if (aft3 != null && aft3.aoc() == n) {
            aft4 = aft3;
        }
        if (aft4 == null) {
            return false;
        }
        return jhv.aaa(aft4, n, f, f2);
    }

    private static boolean aaa(hsc hsc2, int n, float f, float f2) {
        if (n <= 0 || hsc2 == null) {
            return false;
        }
        aft aft2 = jhv.aae(hsc2, 1600);
        aft aft3 = jhv.aae(hsc2, 1584);
        aft aft4 = null;
        if (aft2 != null && aft2.aoc() == n) {
            aft4 = aft2;
        } else if (aft3 != null && aft3.aoc() == n) {
            aft4 = aft3;
        }
        if (aft4 == null) {
            return false;
        }
        return jhv.aaa(aft4, n, f, f2);
    }

    static float aaa(azu azu2, int n) {
        if (azu2 == null || n <= 0) {
            return -1000000.0f;
        }
        aft aft2 = jhv.aaa(azu2.caq, 1600);
        aft aft3 = jhv.aaa(azu2.caq, 1584);
        aft aft4 = null;
        if (aft2 != null && aft2.aoc() == n) {
            aft4 = aft2;
        } else if (aft3 != null && aft3.aoc() == n) {
            aft4 = aft3;
        }
        if (aft4 == null) {
            return -1000000.0f;
        }
        azm azm2 = (azm)SFGamelogicInfo.scf().get(n);
        if (azm2 == null) {
            return 0.0f;
        }
        float f = azm2.getEnchantmentMagnitude();
        if (f <= 0.0f) {
            return 0.0f;
        }
        float f2 = aft4.aog() * 10.0f / f;
        return SFEnchantmentConstants.ach(f2);
    }

    private static aft aaa(afm[] afmArray, int n) {
        if (afmArray == null) {
            return null;
        }
        for (afm afm2 : afmArray) {
            if (afm2 == null || afm2.getType() != n || !(afm2 instanceof aft)) continue;
            return (aft)afm2;
        }
        return null;
    }

    private static boolean aaa(aft aft2, int n, float f, float f2) {
        if (f <= 0.0f && f2 <= 0.0f) {
            return true;
        }
        azm azm2 = (azm)SFGamelogicInfo.scf().get(n);
        if (azm2 == null) {
            return true;
        }
        float f3 = azm2.getEnchantmentMagnitude();
        if (f3 <= 0.0f) {
            return true;
        }
        float f4 = aft2.aog();
        float f5 = f4 * 10.0f / f3;
        float f6 = f > 0.0f ? SFEnchantmentConstants.acg(f) : 0.0f;
        float f7 = f2 > 0.0f ? SFEnchantmentConstants.acg(f2) : 0.0f;
        float f8 = 0.3f;
        if (f6 > 0.0f && f5 < f6 - 0.3f) {
            return false;
        }
        return !(f7 > 0.0f) || !(f5 > f7 + 0.3f);
    }

    private void aai(jik jik2) {
        jil jil2;
        int[] nArray = (int[])this.aubm.get(jik2.aucx);
        if (nArray != null) {
            jil2 = new jil();
            jil2.aueg = nArray[0];
            jil2.auef = nArray[1];
            jil2.aueh = nArray.length > 2 ? nArray[2] : 0;
            jil2.auei = nArray.length > 3 ? nArray[3] : 0;
        } else {
            jil2 = this.aae(jik2.aucx);
        }
        int n = jik2.aucx.gjm;
        if (jik2.audh) {
            jik2.audc = jil2.aueg;
            jik2.aude = jil2.auef;
            jik2.audd = jil2.aueh;
            jik2.audx = jil2.auei;
            jik2.audf = Math.max(0, n - jil2.aueg);
            int n2 = Math.max(0, n - jil2.auef);
            jik2.audg = Math.max(0, n2 - jil2.aueh);
            jik2.audw = jik2.audu ? Math.max(0, n2 - jil2.auei) : 0;
        } else {
            jik2.audc = jil2.auef;
            jik2.aude = 0;
            jik2.audd = 0;
            jik2.audx = 0;
            jik2.audf = Math.max(0, n - jil2.auef);
            jik2.audg = 0;
            jik2.audw = 0;
        }
    }

    private jil aae(cet cet2) {
        jil jil2 = new jil();
        if (cet2 == null) {
            return jil2;
        }
        Set set2 = this.nxu();
        SFManagerForCharacter sFManagerForCharacter = this.auao.mfz().aofz;
        htr htr2 = sFManagerForCharacter.aumr;
        htr htr3 = sFManagerForCharacter.aums;
        jhv.aaa(htr2, cet2, set2, jil2);
        jhv.aaa(htr3, cet2, set2, jil2);
        if (htr2 != null) {
            jon jon2 = this.auao.mfz().aofy;
            for (htr htr4 : jon2.okm()) {
                if (htr4 == htr2 || htr4 == htr3 || !jhv.aaa(htr4, htr2, jon2)) continue;
                jhv.aaa(htr4, cet2, set2, jil2);
            }
        }
        return jil2;
    }

    private static void aaa(htr htr2, cet cet2, Set set2, jil jil2) {
        if (htr2 == null) {
            return;
        }
        for (hrv hrv2 : htr2.mmo()) {
            if (!(hrv2 instanceof hsc)) continue;
            jhv.aaa((hsc)hrv2, cet2, set2, jil2);
        }
    }

    private static boolean aaa(htr htr2, htr htr3, jon jon2) {
        SFGUID sFGUID;
        if (htr2 == null || htr2.aoly == null || htr3 == null) {
            return false;
        }
        SFGUID sFGUID2 = sFGUID = htr3.aolz != null ? htr3.aolz.aobr : null;
        if (sFGUID == null) {
            return false;
        }
        hsc hsc2 = htr2.aoly;
        HashSet<SFGUID> hashSet = new HashSet<SFGUID>();
        for (int i = 0; i < 8; ++i) {
            if (hsc2 == null) {
                return false;
            }
            SFGUID sFGUID3 = hsc2.mjy();
            if (sFGUID3 == null) {
                return false;
            }
            if (sFGUID3.equals(sFGUID)) {
                return true;
            }
            if (!hashSet.add(sFGUID3)) {
                return false;
            }
            htr htr4 = jon2.bko(sFGUID3);
            if (htr4 == null || htr4.aoly == null) {
                return false;
            }
            hsc2 = htr4.aoly;
        }
        return false;
    }

    private static void aaa(hsc hsc2, cet cet2, Set set2, jil jil2) {
        if (hsc2.mkj() == null) {
            return;
        }
        int n = cet2.getResourceType();
        int n2 = cet2.ftb();
        int n3 = cet2.ftc();
        int n4 = cet2.ftf();
        int n5 = hsc2.mkj().getResourceType();
        if ((n3 > 0 || n4 > 0) && set2.contains(n5)) {
            if (n3 > 0 && jhv.aaa(hsc2, n3, cet2.ftd(), cet2.fte())) {
                jil2.aueh += hsc2.mjz();
            }
            if (n4 > 0 && jhv.aaa(hsc2, n4, cet2.ftg(), cet2.fth())) {
                jil2.auei += hsc2.mjz();
            }
            return;
        }
        if (n5 != n) {
            return;
        }
        if (n2 != 0 && jhv.abh(hsc2) != n2) {
            return;
        }
        if (!jhv.aab(hsc2, cet2)) {
            return;
        }
        int n6 = hsc2.mjz();
        jil2.aueg += n6;
        if (jhv.aaa(hsc2, cet2)) {
            jil2.auef += n6;
        }
    }

    private Set nxu() {
        HashSet<Integer> hashSet = new HashSet<Integer>();
        Map map2 = SFEnchantmentConstants.chi();
        if (map2 == null) {
            return hashSet;
        }
        for (azl azl2 : map2.values()) {
            int n;
            if (azl2 == null || (n = azl2.chg()) <= 0) continue;
            hashSet.add(n);
        }
        return hashSet;
    }

    private static int abh(hsc hsc2) {
        afx afx2 = hsc2.adi(12608);
        return afx2 != null ? afx2.aop() : 0;
    }

    private static boolean aaa(hsc hsc2, cet cet2) {
        int n = cet2.ftc();
        if (n == -1) {
            return true;
        }
        aft aft2 = jhv.aae(hsc2, 1600);
        aft aft3 = jhv.aae(hsc2, 1584);
        if (n == 0) {
            return aft2 == null && aft3 == null;
        }
        aft aft4 = null;
        aft aft5 = null;
        if (aft2 != null && aft2.aoc() == n) {
            aft4 = aft2;
            aft5 = aft3;
        } else if (aft3 != null && aft3.aoc() == n) {
            aft4 = aft3;
            aft5 = aft2;
        }
        if (aft4 == null) {
            return false;
        }
        if (!jhv.aaa(aft4, n, cet2.ftd(), cet2.fte())) {
            return false;
        }
        int n2 = cet2.ftf();
        if (n2 <= 0) {
            return true;
        }
        if (aft5 == null || aft5.aoc() != n2) {
            return false;
        }
        return jhv.aaa(aft5, n2, cet2.ftg(), cet2.fth());
    }

    private static aft aae(hsc hsc2, int n) {
        List list = hsc2.fof();
        if (list == null) {
            return null;
        }
        for (afm afm2 : list) {
            if (afm2 == null || afm2.getType() != n || !(afm2 instanceof aft)) continue;
            return (aft)afm2;
        }
        return null;
    }

    private static boolean aab(hsc hsc2, cet cet2) {
        float f = cet2.fti();
        float f2 = cet2.ftj();
        if (f <= 0.0f && f2 <= 0.0f) {
            return true;
        }
        afu afu2 = hsc2.adb(1232);
        afu afu3 = hsc2.adb(1234);
        if (afu2 == null || afu3 == null) {
            return true;
        }
        float f3 = afu3.aom();
        if (f3 <= 0.0f) {
            return true;
        }
        float f4 = afu2.aom() / f3 * 100.0f;
        if (f > 0.0f && f4 < f) {
            return false;
        }
        return !(f2 > 0.0f) || !(f4 > f2);
    }

    private static String bbv(String string) {
        try {
            return auag.format(new BigDecimal(string));
        }
        catch (NumberFormatException numberFormatException) {
            return string;
        }
    }
}

