// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

import java.awt.Color;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentType;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoProcEffect;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.resource.SFRecipeTransmutation;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceGroup;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.structure.SFObeliskAltarStructure$AltarStatus;
import spenefett.gamelogic.framework.object.structure.SFStructureStatus;
import spenefett.gamelogic.framework.object.territory.SFTerritoryGlyphDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryMapConfig;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.components.SFEnchantRecipeCatalog;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class SFComponentTargeting
extends kay {
    private static final int asow = 3;
    private boolean asox = false;
    private static final nkh cutd = new nkh(20, 20, "gui/targeticons/dont_take.dds", true, true);
    private static final kbp chnq = new kbp("Arial", 12, 800, false);
    private static final SFSize chnt = new SFSize(1, 1);
    private static final kbp clle = new kbp("Arial", 10, 400, false);
    private static final SFSize cllf = new SFSize(1, 1);
    private static final SFColorRGBA cllg = new SFColorRGBA(0.0f, 0.0f, 0.0f, 1.0f);
    private static final SFColorRGBA cllh = new SFColorRGBA(new Color(255, 90, 90));
    private static final int clft = 240;
    private static final int clfu = 2;
    private final kvo asoy;
    private final kyo clfv;
    private final kyo cute;
    private final kvo asoz;
    private final kvo aspa;
    private final kvo cjps;
    public String cjpt;
    public String cjpu;
    private final ndk cjpv = new ixq(this);
    private final SFPoint aspb;
    private nkh aspc;
    private final ixw aspd;
    private final kyo aspe;
    private final kyo aspf;
    private final kyo aspg;
    private final kyo asph;
    private final SFPoint aspi;
    private final kyo aspj;
    private final kyo aspk;
    private final kyo aspl;
    private kun aspm;
    private kvo cutf;
    private kvo cutg;
    private kvo cuth;
    private kvo cuti;
    private kvo cutj;
    private kvo cutk;
    private kvo cutl;
    private nkh cutm;
    private boolean cutn;
    private int cuto;
    private int cutp;
    private int cutq;
    private int cutr;
    private String cuts = "";
    private float cutt;
    private float cutu;
    private double cutv;
    private kyo cutw;
    private kyo cutx;
    private int cuty;
    private kyo clfw;
    private final kvo[] clfx = new kvo[4];
    public final nkm aspn;
    private final nkm cfqb;
    public int cfqc = -1;
    public final kbn aspo;
    private nkm cedx;
    private hry cedy;
    private hry cedz;
    private hry ceea;
    public final kau aspp = new kau(null);
    private final List aspq = ner.rzj();
    private int cjpw;
    private static final int cjpx = 2;
    private static final int cutz = 22;
    private static final int cuua = 3;
    private static final int cuub = 4;
    private static final int cuuc = 7;
    private static final int cuud = 30;
    private static final kbp cuue = new kbp("Arial", 12, 700, false);
    private static final kbp cuuf = new kbp("Arial", 11, 600, false);
    private static final SFColorRGBA cuug = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.55f);
    private static final SFColorRGBA cuuh = new SFColorRGBA(0.055f, 0.055f, 0.07f, 0.95f);
    private static final SFColorRGBA cuui = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.14f);
    private static final SFColorRGBA cuuj = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.92f);
    private static final SFColorRGBA cuuk = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private static final int ceeb = 50;
    private static final int ceec = 4;
    private static final double ceed = 0.5;
    public final List ceee = new ArrayList();
    public double ceef = -1.7976931348623157E308;
    private nkm ceeg;
    private SFGUID ceeh;
    private final ndk aspr = new ixr(this);
    private final ndk cfqd = new ixs(this);
    private final ndk asps = new ixt(this);
    private final ndk aspt = new ixu(this);
    private final ndk aspu = new qej(this);
    private final ndk ceei = new qek(this);
    public boolean Initialized;
    private SFColorRGBA aspv;
    private float aspw;
    private final nlg aspx;
    SFPoint aspy;
    private static final String[] cuul = new String[]{"a", "an", "and", "at", "for", "in", "of", "on", "or", "the", "to", "with"};
    private static final int clvo = 0;
    private static final int clvp = 1;
    private static final int clvq = 2;
    private int cjvs;
    private int cjvt;
    private final Map cuum;
    private final Map cuun;
    private final Map cuuo;
    private SFColorRGBA cuup;
    private SFColorRGBA cuuq;
    private static final float cuur = 0.65f;

    private List aaa(ixv ixv2) {
        ArrayList<nkh> arrayList = new ArrayList<nkh>();
        Iterator iterator = bsb.mru.keySet().iterator();
        while (iterator.hasNext()) {
            int n = (Integer)iterator.next();
            if (!this.aaa(ixv2, n)) continue;
            arrayList.add((nkh)bsb.mru.get(n));
        }
        return arrayList;
    }

    private boolean aaa(ixv ixv2, int n) {
        Float f = ixv2.dac(n);
        if (f == null) {
            return false;
        }
        return f.floatValue() > 0.0f;
    }

    public SFComponentTargeting(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.aspv = this.npa().amss;
        this.aspw = 1.0f;
        this.cjvs = 0;
        this.cjvt = 0;
        this.cuum = new HashMap();
        this.cuun = new HashMap();
        this.cuuo = new HashMap();
        this.cuup = SFColorRGBA.COLORSHIFT_NEUTRAL;
        this.cuuq = SFColorRGBA.COLORSHIFT_NEUTRAL;
        nde nde2 = sFGuiDarkfall.axkj;
        Objects.requireNonNull(sFGuiDarkfall.annr);
        this.aspo = new kbn(nde2, this.aspp, 5.0f, sFGuiDarkfall.annr.amso);
        this.aspn = new nkm(sFGuiDarkfall.axkj);
        this.cedx = new qel(this, sFGuiDarkfall.axkj);
        this.ceeg = new qln(this, sFGuiDarkfall.axkj);
        this.cfqb = new nkm(sFGuiDarkfall.axkj);
        this.cfqb.skj();
        Objects.requireNonNull(this.npa());
        int n = 20;
        int n2 = 16;
        SFRectangle sFRectangle = new SFRectangle(n, n2, 350, 200);
        kyp kyp2 = new kyp(sFGuiDarkfall.awtk.awja, sjj.cwcb, cllg, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true, sFGuiDarkfall.awtk.awnk);
        this.aspe = new kyo(sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(350, kyp2.batz.axkb * 2), sFGuiDarkfall.awvf, "");
        this.aal(this.aspe);
        kyp2 = new kyp(new kbp("Arial", 14, 800, false), sjj.cwcb, cllg, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true, sFGuiDarkfall.awtk.awnk);
        this.aspf = new kyo(sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(100, kyp2.batz.axkb * 2), kyp2, "");
        this.asoy = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, n2 += this.aspe.ovu()).newAdded(this.npa().amsl), SFDarkfallConfig.bpyw, nkh.btxu);
        this.aal(this.asoy);
        kyp2 = new kyp(clle, sjj.cwcb, cllg, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false, chnt);
        this.clfv = new kyo(sFGuiDarkfall, null, new SFPoint(this.asoy.ovn() - 240 - 2, this.asoy.ovo()), new SFSize(240, SFDarkfallConfig.bpyw.H), kyp2, "");
        this.clfv.bew(true);
        this.aal(this.clfv);
        this.cute = new kyo(sFGuiDarkfall, null, new SFPoint(this.asoy.ovn() - 240 - 2, this.asoy.ovo()), new SFSize(240, SFDarkfallConfig.bpyw.H), kyp2, "");
        this.cute.bew(true);
        this.aal(this.cute);
        this.aspm = new iuk(sFGuiDarkfall, null, new SFPoint(n, 91), new SFSize(200, 18), this.noy().anod, 0.0f, 0.0f, 0.0f, nfb.bqss);
        this.aspm.bew(true);
        this.aal(this.aspm);
        this.cutm = sFGuiDarkfall.annr.awhl;
        this.cutf = this.aaa(sFGuiDarkfall, "Target Cast Frame", cuug);
        this.cutg = this.aaa(sFGuiDarkfall, "Target Cast Icon Frame", cuug);
        this.cuth = this.aaa(sFGuiDarkfall, "Target Cast Icon", cuuk);
        this.cuti = this.aaa(sFGuiDarkfall, "Target Cast Back", cuuh);
        this.cutj = this.aaa(sFGuiDarkfall, "Target Cast Fill", cuuk);
        this.cutk = this.aaa(sFGuiDarkfall, "Target Cast Shine", cuui);
        this.cutl = this.aaa(sFGuiDarkfall, "Target Cast Edge", cuuj);
        this.cutw = new kyo(sFGuiDarkfall, null, new SFPoint(n, 109), new SFSize(160, 22), new kyp(cuue, jze.awkw, cllg, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false, chnt), "");
        this.cutw.bew(true);
        this.aal(this.cutw);
        this.cutx = new kyo(sFGuiDarkfall, null, new SFPoint(n, 109), new SFSize(160, 22), new kyp(cuuf, jze.awkw, cllg, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE, false, chnt), "");
        this.cutx.bew(true);
        this.aal(this.cutx);
        for (int i = 0; i < this.clfx.length; ++i) {
            this.clfx[i] = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.annr.awhl);
            this.clfx[i].abw(new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.55f));
            this.clfx[i].bew(true);
            this.aal(this.clfx[i]);
        }
        kyp kyp3 = new kyp(chnq, sjj.cwcb, cllg, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, false, chnt);
        this.clfw = new kyo(sFGuiDarkfall, null, new SFPoint(this.aspm.ovn(), this.aspm.ovo()), this.aspm.ovl(), kyp3, "");
        this.clfw.bew(true);
        this.aal(this.clfw);
        kyp3 = new kyp(sFGuiDarkfall.awtk.awja, sjj.cwcb, cllg, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true, cllf);
        this.asph = new kyo(sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(350, kyp3.batz.axkb * 2), kyp3, "");
        this.asph.ddv(this.aspm.ovo() - this.asph.ovu() - 6);
        this.aal(this.asph);
        this.cuum.put(this.asph, kyp3);
        this.cjpw = this.asph.ovn();
        this.aspi = this.asph.ovm();
        n2 += this.asph.ovu();
        this.aspd = new ixw(this, this.noy(), null, this.asph.ovm().newAdded(new SFSize(0, 50)), sFSize);
        this.aal(this.aspd);
        this.asoz = new kvo((kbr)sFGuiDarkfall, null, this.asph.ovm().newSubtracted(new SFPoint(0, 2)), new SFSize(36, 36), nkh.btxu);
        this.aal(this.asoz);
        this.aspa = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(10 + this.aspm.ovn() + this.aspm.ovt(), this.aspm.ovo() + this.aspm.ovu() / 2 - 16), new SFSize(32, 32), nkh.btxu);
        this.aal(this.aspa);
        this.aspb = this.aspa.ovm();
        this.cjps = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(64, 64), nkh.btxu);
        this.aal(this.cjps);
        this.vtx();
        kyp3 = new kyp(new kbp("Arial", 10, 800, false), sjj.cwcb, cllg, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true, sFGuiDarkfall.awtk.awni);
        this.aspj = new kyo(sFGuiDarkfall, null, new SFPoint(n, this.aspm.ovo() + this.aspm.ovu() + 8), new SFSize(55, kyp3.batz.axkb * 2), kyp3, "");
        this.aal(this.aspj);
        this.cuum.put(this.aspj, kyp3);
        this.aspk = new kyo(sFGuiDarkfall, null, new SFPoint(n, this.asph.ovo() + this.asph.ovu() - 20), new SFSize(275, kyp3.batz.axkb * 2), kyp3, "");
        this.aal(this.aspk);
        this.cuum.put(this.aspk, kyp3);
        kyp3 = new kyp(sFGuiDarkfall.awtk.awiz, sjj.cwcb, cllg, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true, sFGuiDarkfall.awtk.awni);
        this.aspg = new kyo(sFGuiDarkfall, null, new SFPoint(n, this.aspm.ovo() + this.aspm.ovu() + 20), new SFSize(350, kyp3.batz.axkb * 2), kyp3, "");
        this.aal(this.aspg);
        this.cuum.put(this.aspg, kyp3);
        kyp3 = sFGuiDarkfall.awvf;
        this.aspl = new kyo(sFGuiDarkfall, null, new SFPoint(n, n2 += this.aspm.ovu() + 3), new SFSize(800, kyp3.batz.axkb * 2), kyp3, "");
        this.aal(this.aspl);
        this.aspy = this.aspl.ovm();
        n2 += this.aspl.ovu();
        this.aspx = SFResourceConstants.bru(SFResourceConstants.val);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
        this.imx();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    protected void nor() {
        SFColorRGBA sFColorRGBA = new SFColorRGBA(this.aspv.r, this.aspv.g, this.aspv.b, this.aspv.a * this.aspw, true);
        this.asoy.abw(sFColorRGBA);
    }

    public void imx() {
        this.nos();
        this.not();
        this.nou();
    }

    public void nny() {
        boolean bl;
        boolean bl2 = this.noy().anvb.mec().sse();
        if (bl2 == (bl = this.aspm instanceof iun)) {
            return;
        }
        int n = this.aspm.ovn();
        int n2 = this.aspm.ovo();
        boolean bl3 = this.aspm.ovr();
        if (this.aspm.ouu()) {
            this.aspm.ous();
        }
        this.aspm = null;
        this.aab(false, this.aspp);
        this.aspm = bl2 ? new iun(this.noy(), null, new SFPoint(n, n2 -= 3), this.npa().amvb, this.noy().annz, 0.0f, 0.0f, 0.0f, nfb.bqss) : new iuk(this.noy(), null, new SFPoint(n, n2 += 3), new SFSize(200, 18), this.noy().anod, 0.0f, 0.0f, 0.0f, nfb.bqss);
        this.aspm.bew(bl3);
        this.aal(this.aspm);
        this.wff();
        this.aspl.ahl(this.aspl.ovn(), n2 + this.aspm.ovu());
        this.aab(true, this.aspp);
    }

    private boolean aat(hry hry2) {
        return hry2 != null && SFResourceConstants.esx(hry2.Type);
    }

    private String fpi(int n) {
        String string;
        if (n <= 0) {
            return "";
        }
        ngx ngx2 = SFGamelogicInfo.sby().dxj(n);
        if (ngx2 != null && (string = ngx2.getDisplayName()) != null && !string.isEmpty()) {
            return string;
        }
        string = SFGamelogicInfo.sby().dww(n);
        if (string == null) {
            return "";
        }
        if (string.startsWith("r_")) {
            string = string.substring(2);
        }
        if ((string = string.trim()).isEmpty()) {
            return "";
        }
        return SFComponentTargeting.cqj(string);
    }

    private static String cqj(String string) {
        String[] stringArray = string.split(" ");
        StringBuilder stringBuilder = new StringBuilder(string.length());
        for (int i = 0; i < stringArray.length; ++i) {
            String string2 = stringArray[i];
            if (string2.isEmpty()) continue;
            if (stringBuilder.length() > 0) {
                stringBuilder.append(' ');
            }
            if (i > 0 && SFComponentTargeting.cqk(string2)) {
                stringBuilder.append(string2.toLowerCase());
                continue;
            }
            stringBuilder.append(Character.toUpperCase(string2.charAt(0))).append(string2.substring(1));
        }
        return stringBuilder.length() == 0 ? string : stringBuilder.toString();
    }

    private static boolean cqk(String string) {
        for (int i = 0; i < cuul.length; ++i) {
            if (!cuul[i].equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    private boolean aar(hry hry2) {
        if (hry2 == null) {
            return false;
        }
        if (this.cedy == null) {
            this.cedy = hry.cxk(SFResourceConstants.ucs);
        }
        if (this.cedz == null) {
            this.cedz = hry.cxk(SFResourceConstants.uci);
        }
        return hry2.aab(this.cedy) || hry2.aab(this.cedz);
    }

    public boolean uvh() {
        afm[] afmArray = this.noz().aogf.onm();
        if (afmArray == null) {
            return false;
        }
        for (afm afm2 : afmArray) {
            if (afm2 == null || afm2.getType() != 352) continue;
            return true;
        }
        return false;
    }

    public boolean aas(hry hry2) {
        int n;
        if (hry2 == null) {
            return false;
        }
        if (this.ceea == null) {
            this.ceea = hry.cxk(SFResourceConstants.vbv);
        }
        return (n = hry2.Type) == SFResourceConstants.vby || n == SFResourceConstants.vbz || n == SFResourceConstants.vbu || hry2.aab(this.ceea);
    }

    private void nos() {
        boolean bl = this.noz().aogf.onr();
        if (bl) {
            hry hry2 = this.noz().aogf.onn();
            boolean bl2 = this.aas(hry2);
            boolean bl3 = this.uvh();
            if (!bl2 || bl3) {
                if (this.cedx.ski()) {
                    this.cedx.skk();
                }
                this.aspo.bfc(true);
                this.now();
                if (this.noz().aogf.uvo()) {
                    SFGUID sFGUID = this.noz().aogf.uvp();
                    if (this.ceeh == null || !sFGUID.equals(this.ceeh)) {
                        this.uvi();
                        this.yja();
                        this.ceeh = sFGUID;
                        this.noz().aogf.uvq();
                    }
                } else {
                    this.uvi();
                    this.ceeh = null;
                    this.yja();
                }
            }
        } else {
            this.ceeh = null;
            this.yja();
            hry hry3 = this.noz().aogf.onn();
            if (this.aar(hry3)) {
                if (this.cedx.ski()) {
                    this.cedx.skk();
                }
                this.aspo.bfc(false);
            } else if (this.cedx.ski()) {
                this.cedx.skl();
            } else {
                this.cedx.skj();
            }
        }
    }

    private boolean aaa(hry hry2, ixv ixv2) {
        if (hry2 == null || !SFGamelogicInfo.sby().aak(hry2.Type, SFResourceConstants.ucm, true)) {
            return false;
        }
        SFGUID sFGUID = ixv2.czz(2512);
        if (sFGUID == null || sFGUID.equals(SFGUID.DUMMY_GUID)) {
            return false;
        }
        if (sFGUID.getObjectSpaceGUID() == this.noz().aofz.aumo) {
            return false;
        }
        SFGUID sFGUID2 = cqg.wxx();
        if (sFGUID2 != null && sFGUID2.getObjectSpaceGUID() == sFGUID.getObjectSpaceGUID()) {
            return false;
        }
        ngt ngt2 = this.noz().aogf.onp();
        return ngt2 == null || ngt2.Position == null || !SFDarkfallAlignmentRules.aab(this.noz().aofz.obe(), SFGamelogicInfo.ajq(ngt2.Position));
    }

    private void not() {
        nkh nkh2;
        hry hry2 = this.noz().aogf.onn();
        nkh nkh3 = nkh2 = hry2 == null ? null : hry2.mjj();
        if (nkh2 == null) {
            this.asoy.aag(nkh.btxu);
            if (this.aspn.ski()) {
                this.aspn.skk();
            }
            this.abg(this.npa().amss);
        } else if (this.asox) {
            this.asoy.aag(cutd);
            this.asoy.ahm(20, 20);
        } else {
            this.asoy.aag(nkh2);
            this.asoy.ahm(16, 16);
        }
        this.nov();
    }

    private void nou() {
        boolean bl = this.noz().aogf.ono();
        this.abg(bl ? this.npa().amsr : this.npa().amss);
        this.bvh(bl);
        if (this.aspn.ski() != bl) {
            this.aspn.bpn(bl);
        }
        this.nov();
    }

    private void bvh(boolean bl) {
        boolean bl2;
        if (this.clfv == null) {
            return;
        }
        if (!this.yiz()) {
            this.clfv.bew(true);
            this.cute.bew(true);
            this.vtv();
            return;
        }
        hry hry2 = this.noz().aogf.onn();
        int n = hry2 == null ? 0 : hry2.Type;
        String string = "";
        String string2 = "";
        SFVector3 sFVector3 = SFManagerForCharacter.cbw();
        String string3 = sFVector3 == null ? null : SFDarkfallConfig.ajj(sFVector3);
        ngt ngt2 = this.noz().aogf.onp();
        boolean bl3 = ngt2 != null && ngt2.saj != null && !ngt2.saj.equals(net.boys);
        boolean bl4 = bl2 = string3 != null && SFDarkfallConstants.ayl(string3) && !SFResourceConstants.act(n, bl3);
        if (bl && n > 0 && !bl2) {
            this.noy();
            lmr lmr2 = SFGuiDarkfall.anuk;
            if (lmr2 != null) {
                String string4 = this.aaa(lmr2, lll.bdfa);
                String string5 = this.aaa(lmr2, lll.bdfb);
                if (this.aat(hry2) && !SFResourceConstants.fdp(n) && !string4.isEmpty()) {
                    string = nfb.clio.fjh().replace("%1", string4);
                }
                if (SFResourceConstants.fdo(n)) {
                    boolean bl5;
                    boolean bl6 = bl5 = SFResourceConstants.btm(n) > 0.0 && (!SFResourceConstants.btn(n) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.ury) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.urz));
                    if (bl5 && !string4.isEmpty() && !string5.isEmpty()) {
                        string2 = nfb.cxpx.fjh().replace("%1", string4).replace("%2", string5);
                    } else if (bl5 && !string4.isEmpty()) {
                        string2 = nfb.cxpy.fjh().replace("%1", string4);
                    } else if (!string5.isEmpty()) {
                        string2 = nfb.cxpz.fjh().replace("%1", string5);
                    }
                }
            }
        }
        this.clfv.bdy(string);
        this.clfv.bew(string.isEmpty());
        this.cute.bdy(string2);
        this.cute.bew(string2.isEmpty());
        if (!string.isEmpty() || !string2.isEmpty()) {
            this.wfe();
        }
    }

    private int wfc() {
        int n;
        int n2 = this.vtw();
        if (SFComponentTargeting.aaa(this.aspl) && (n = this.aspl.ovo() + this.aab(this.aspl)) > n2) {
            n2 = n;
        }
        return n2;
    }

    private int aad(kyo kyo2) {
        if (kyo2 == null || kyo2.ovr()) {
            return 0;
        }
        return this.noy().aaa((kbp)kyo2.prc().bapz, (String)kyo2.prb()).H + 2;
    }

    private boolean yiz() {
        hoi hoi2 = this.noy().anvb;
        if (hoi2 == null) {
            return true;
        }
        npu npu2 = hoi2.xst();
        return npu2 == null || npu2.sse();
    }

    private int wfd() {
        return this.aad(this.clfv) + this.aad(this.cute);
    }

    private String aaa(lmr lmr2, lmi lmi2) {
        lmn lmn2 = lmr2.aaj(lmi2);
        if (lmn2 == null) {
            return "";
        }
        String string = jjo.aaa(lmn2);
        return string == null ? "" : string;
    }

    private void wfe() {
        if (this.clfv == null) {
            return;
        }
        int n = this.wfc();
        int n2 = this.aad(this.clfv);
        this.clfv.aaj(this.aspm.ovn(), n, 240, n2);
        this.cute.aaj(this.aspm.ovn(), n + n2, 240, this.aad(this.cute));
    }

    private void abg(SFColorRGBA sFColorRGBA) {
        if (sFColorRGBA.equals(this.aspv)) {
            return;
        }
        this.aspv = sFColorRGBA;
        this.nor();
    }

    private void nov() {
        float f = 0.0f;
        if (this.noz().aogf.ono()) {
            f = 1.0f;
        } else if (this.noy().anvb.mdr().sse()) {
            f = 1.0f;
        }
        this.ate(f);
    }

    public void ate(float f) {
        if (nfu.abs(f, this.aspw)) {
            return;
        }
        this.aspw = f;
        this.nor();
    }

    private void now() {
        Object object;
        Object object2;
        Object object32;
        assert (this.noz().aogf.onr());
        this.aspa.aag(nkh.btxu);
        this.aspa.abk(this.aspb);
        this.cjpt = null;
        this.cjpu = null;
        this.buh(false);
        this.asoz.aag(nkh.btxu);
        this.asph.abk(this.aspi);
        this.asph.abo(null);
        this.aspd.reset();
        for (Object object32 : this.aspq) {
            ((SFComponent)object32).ous();
        }
        this.aspq.clear();
        afm[] afmArray = this.noz().aogf.onm();
        object32 = new ixv(afmArray);
        this.aspf.bdy("");
        this.aspg.bdy("");
        hry hry2 = this.noz().aogf.onn();
        boolean bl = this.aaa(hry2, (ixv)object32);
        if (bl != this.asox) {
            this.asox = bl;
            this.not();
        }
        if (hry2.aab(hry.aocl) || hry2.aab(hry.aocm)) {
            Object object4;
            this.aspe.bdy("");
            object2 = nly.bube;
            object = nly.bube;
            Object object5 = ((ixv)object32).dab(9744);
            if (object5 != null) {
                object4 = ((ixv)object32).dab(9776);
                object = new nmc(((nlg)object5).fjh());
                object2 = this.aaa((nlg)object4, (nlg)object5);
            }
            if (object5 != null) {
                object4 = ((nlg)object5).fjh();
                if (((String)object4).length() > 3) {
                    object4 = ((String)object4).substring(0, 3);
                }
                object = new nmc(((String)object4).toLowerCase());
            }
            this.aspf.bdy(((nlg)object).fjh());
            this.aspg.bdy(((nlg)object2).fjh());
            object2 = ((ixv)object32).dab(9712);
            if (object2 == null) {
                object2 = nly.bube;
            }
            if ((object = ((ixv)object32).dab(9728)) == null) {
                object = nly.bube;
            }
            object5 = nfb.brdm.aad(new nlg[]{object2, object});
            this.asph.bdy(((nlg)object5).fjh());
            object4 = ((ixv)object32).dab(11008);
            if (object4 == null) {
                object4 = nly.bube;
            }
            this.aspj.bdy(((nlg)object4).fjh());
            Object object6 = ((ixv)object32).dab(11024);
            if (object6 == null) {
                object6 = nly.bube;
            }
            this.aspk.bdy(((nlg)object6).fjh());
            this.vtv();
            object2 = this.aaa((ixv)object32);
            if (object2.size() > 0) {
                this.aab(false, this.aspp);
                object = this.aspg.ovm().newAdded(0, this.aspg.ovl().H);
                object5 = object2.iterator();
                while (object5.hasNext()) {
                    object4 = (nkh)object5.next();
                    object6 = new kvo((kbr)this.noy(), null, SFPoint.ZERO, new SFSize(40, 40), (nkh)object4);
                    this.aal((SFComponent)object6);
                    this.aspq.add(object6);
                    ((SFComponent)object6).abk((SFPoint)object);
                    object = ((SFPoint)object).newAdded(40, 0);
                }
                this.aab(true, this.aspp);
            }
            this.aac((ixv)object32);
            object = ((ixv)object32).dab(9808);
            object = object == null ? nly.bube : nfb.brdn.aad(new nlg[]{object});
            this.aspl.bdy(((nlg)object).fjh());
        } else {
            int n;
            float f;
            Serializable serializable;
            Object object7;
            Object object8;
            int n2;
            Object object9;
            this.aspl.abk(this.aspy);
            object2 = this.aspl.ovm();
            object = ((ixv)object32).daa(1328);
            boolean bl2 = SFDarkfallConfig.cbl((String)object);
            boolean bl3 = hry2.aab(hry.cxk(SFResourceConstants.urz));
            if (bl3) {
                object = nfb.bsjd.fjh();
            }
            if ((bl3 || hry2.aab(hry.cxk(SFResourceConstants.ury))) && (object9 = ((ixv)object32).daa(9744)) != null && !((String)object9).equals("")) {
                object = (String)object + "::st::" + nfb.bsjc.aad(new nly((String)object9)).fjh();
                n2 = this.asph.ovo() + this.aab(this.asph);
                this.aspl.ahl(((SFPoint)object2).X, Math.min(((SFPoint)object2).Y, n2));
            }
            if (hry2.aab(hry.cxk(SFResourceConstants.usa)) && (object9 = ((ixv)object32).daa(9744)) != null) {
                object = (String)object + "::st::" + nfb.bsje.aad(new nly((String)object9)).fjh();
            }
            if (hry2.aab(hry.cxk(SFResourceConstants.uuo)) || hry2.aab(hry.cxk(SFResourceConstants.vaf))) {
                object9 = ((ixv)object32).dad(4066);
                int n3 = n2 = object9 != null && (Integer)object9 > 0 ? 1 : 0;
                if (n2 != 0) {
                    object = (String)object + "::st::" + SFGamelogicInfo.sby().dxj((Integer)object9).getDisplayName();
                }
                if ((object8 = ((ixv)object32).dad(4069)) != null) {
                    object7 = SFObeliskAltarStructure$AltarStatus.getValueByOrdinal((Integer)object8);
                    if (object7 == SFObeliskAltarStructure$AltarStatus.VULNERABLE) {
                        if (n2 != 0) {
                            serializable = ((ixv)object32).dac(4068);
                            object = serializable != null && ((Float)serializable).floatValue() > 0.0f ? String.format("%s::hdr::%s", object, nfb.bsjf.aad(new nly(SFGameTime.getFormattedTimeRemainingFromSeconds(((Float)serializable).floatValue()))).fjh()) : String.format("%s::hdr::%s", object, nfb.bsjg.fjh());
                        } else {
                            serializable = ((ixv)object32).dac(4068);
                            object = this.aaa((Float)serializable, (String)object);
                        }
                    } else if (object7 == SFObeliskAltarStructure$AltarStatus.CHALLENGE_COUNTING_DOWN) {
                        serializable = ((ixv)object32).dac(4067);
                        if (serializable != null && ((Float)serializable).floatValue() > 0.0f) {
                            object = String.format("%s::hdr::%s", object, nfb.bsjh.aad(new nly(SFGameTime.getFormattedTimeRemainingFromSeconds(((Float)serializable).floatValue()))).fjh());
                        }
                    } else {
                        serializable = ((ixv)object32).dac(4068);
                        object = this.aaa((Float)serializable, (String)object);
                    }
                }
            }
            if (SFGamelogicInfo.sby().adz(hry2.Type, SFResourceConstants.uyz) || SFGamelogicInfo.sby().adz(hry2.Type, SFResourceConstants.usd)) {
                object = this.aaa((ixv)object32, (String)object);
            }
            if (SFGamelogicInfo.sby().adz(hry2.Type, SFResourceConstants.ujv) && !SFGamelogicInfo.sby().adz(hry2.Type, SFResourceConstants.ujw) && !SFGamelogicInfo.sby().adz(hry2.Type, SFResourceConstants.ujx) && (f = this.noz().aogf.vce()) > 0.0f) {
                object = (String)object + "  " + (int)Math.ceil(f) + "s";
            }
            if (!bl2) {
                boolean bl4;
                Object object10;
                String string;
                Pattern pattern;
                Object object11;
                boolean bl5;
                boolean bl6;
                boolean bl7;
                boolean bl8 = this.noz().aogf.ono();
                ArrayList<Object> arrayList = new ArrayList<Object>();
                boolean bl9 = bl7 = hry2.aab(hry.cxk(SFResourceConstants.ury)) || hry2.aab(hry.cxk(SFResourceConstants.urz));
                if (bl7 && (object7 = this.wii()) != null) {
                    arrayList.add(object7);
                }
                if ((object7 = ((ixv)object32).dac(9872)) == null || ((Float)object7).floatValue() == 0.0f) {
                    object7 = Float.valueOf(0.0f);
                }
                serializable = this.wij();
                n = ((Float)object7).floatValue() > 0.0f ? 1 : 0;
                boolean bl10 = serializable != null && (Integer)serializable == 0;
                boolean bl11 = bl6 = serializable != null && (Integer)serializable == 2;
                boolean bl12 = bl6 ? false : (bl5 = serializable != null && (Integer)serializable == 1 || n != 0 && (serializable == null || bl10));
                if (n != 0) {
                    arrayList.add(new kdu(this.noy().axba, (bl6 ? nfb.clwg : nfb.bsjj).aad(new nly(SFGameTime.getFormattedTimeRemainingFromSecondsPretty(((Float)object7).floatValue()))).fjh()));
                }
                String string2 = ((ixv)object32).daa(9873);
                boolean bl13 = false;
                if (string2 != null && ((Matcher)(object11 = (pattern = Pattern.compile((string = "ID:" + net.dgh.getObjectSpaceGUID()) + "=(\\d+)")).matcher(string2))).find()) {
                    object10 = ((Matcher)object11).group(1);
                    try {
                        double d = Double.parseDouble((String)object10);
                        bl13 = true;
                        arrayList.add(new kdu(this.noy().axba, (rpc.abk(bl5, this.yjd()) ? nfb.bsjk : nfb.cxxz).aad(new nly(SFGameTime.getFormattedTimeRemainingFromSecondsPretty(d))).fjh()));
                    }
                    catch (Exception exception) {
                        axfu.bro("Could not parse double from time entry");
                    }
                }
                if (bl7) {
                    this.aaa(arrayList, (ixv)object32);
                }
                boolean bl14 = bl4 = bl7 && bl5 && this.yjd();
                if (bl4) {
                    arrayList.add(new kdu(this.noy().axbd, rql.cpxj.fjh()));
                }
                Serializable serializable2 = pattern = bl4 ? null : ((ixv)object32).dae(1344);
                if (pattern != null) {
                    if (((Boolean)((Object)pattern)).booleanValue()) {
                        if (bl6) {
                            arrayList.add(new kdu(this.noy().axbc, nfb.cdvq.fjh()));
                        } else if (bl5) {
                            arrayList.add(new kdu(this.noy().axbd, nfb.bsjm.fjh()));
                            arrayList.add(new kdu(this.noy().axbd, nfb.cllx.fjh()));
                        } else {
                            arrayList.add(new kdu(this.noy().axba, nfb.bsjn.aad(this.aspx).fjh()));
                            arrayList.add(new kdu(this.noy().axba, nfb.bsjo.fjh()));
                            arrayList.add(new kdu(bl8 ? this.noy().axbd : this.noy().axba, (bl8 ? nfb.clit : nfb.clis).fjh()));
                        }
                    } else {
                        arrayList.add(new kdu(this.noy().axbq, nfb.bsjp.fjh()));
                        if (bl13) {
                            arrayList.add(new kdu(this.noy().axbc, nfb.bsjq.fjh()));
                        } else if (bl8) {
                            arrayList.add(new kdu(this.noy().axbd, nfb.bsjr.fjh()));
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    object11 = kba.aaa(this.noy(), this.noy().axbw, null, arrayList.toArray(new kdu[0]), null);
                    object10 = new kbb(new lbb(this.noy().awtk.awre, new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.8f)), this.noy().awtk.awrh, null, this.noy().awtk.awrf);
                    kba kba2 = new kba(this.noy(), null, SFPoint.ZERO, (SFSize)object11, (kbb)object10, null, arrayList.toArray(new kdu[0]), null);
                    this.aspd.aaa(kba2);
                    this.aspd.aak((SFSize)object11);
                }
            }
            String string = "";
            if (object != null && ((String)object).contains("::rt::")) {
                String[] stringArray = ((String)object).split("::rt::");
                string = stringArray[1].trim();
                object = stringArray[0].trim();
            }
            String string3 = null;
            if (object != null && ((String)object).contains("::hdr::")) {
                object8 = ((String)object).split("::hdr::");
                string3 = object8[1].trim();
                object = object8[0].trim();
            }
            object8 = null;
            if (object != null && ((String)object).contains("::st::")) {
                object7 = ((String)object).split("::st::");
                object8 = object7[1].trim();
                object = ((String)object7[0]).trim();
            }
            if ((object == null || ((String)object).isEmpty()) && (SFResourceConstants.esx(hry2.Type) || SFResourceConstants.fdo(hry2.Type))) {
                object = this.fpi(hry2.Type);
            }
            this.asph.bdy((String)(object == null ? "" : object));
            this.aad(SFColorRGBA.COLORSHIFT_NEUTRAL, SFColorRGBA.COLORSHIFT_NEUTRAL);
            this.aspj.bdy("");
            this.aspk.bdy("");
            this.vtv();
            if (SFGamelogicInfo.sby().adz(hry2.Type, SFResourceConstants.uub)) {
                object7 = ((ixv)object32).dac(9600);
                serializable = ((ixv)object32).dac(9584);
                if (object7 != null && ((Float)object7).floatValue() > 0.0f) {
                    n = serializable == null ? 0 : ((Float)serializable).intValue();
                    String string4 = "Repairing: " + n + "/" + ((Float)object7).intValue();
                    object8 = object8 == null || ((String)object8).isEmpty() ? string4 : (String)object8 + " - " + string4;
                }
            }
            this.aspe.bdy(string3 == null ? "" : string3);
            this.aspl.bdy((String)(object8 == null ? "" : object8));
            if (!string.equals("") && (object7 = (njb)SFGamelogicInfo.sby().brf(string)) != null) {
                this.aspc = ((njb)object7).fja();
                this.asoz.aag(this.noy().annr.amup);
                this.aspa.aag(this.aspc);
                this.aspa.abk(this.asoz.ovv().getPointToCenter(this.aspa.ovl()));
                this.vtx();
                this.asph.ddu(this.aspa.ovn() + this.aspa.ovt() + 5);
                if (this.noz().aogf.ono()) {
                    serializable = new ArrayList();
                    this.aaa((ixv)object32, (njb)object7, (List)((Object)serializable));
                    if (!serializable.isEmpty()) {
                        SFSize sFSize = kba.aaa(this.noy(), this.noy().axbw, null, serializable.toArray(new kdu[0]), null);
                        kbb kbb2 = new kbb(new lbb(this.noy().awtk.awre, new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.8f)), this.noy().awtk.awrh, null, this.noy().awtk.awrf);
                        jzr jzr2 = this.noy().axcv;
                        kba kba3 = new kba(this.noy(), null, SFPoint.ZERO, sFSize, kbb2, null, serializable.toArray(new kdu[0]), null);
                        this.aspd.aaa(kba3);
                        this.aspd.aak(sFSize);
                    }
                }
            }
        }
        object2 = ((ixv)object32).dac(352);
        if (object2 == null) {
            this.nox();
        } else {
            object = ((ixv)object32).dac(354);
            if (object == null) {
                this.nox();
            } else {
                this.abe(((Float)object2).floatValue(), ((Float)object).floatValue());
            }
        }
        this.aae((ixv)object32);
    }

    private void aae(ixv ixv2) {
        Object object;
        int n;
        if (this.cutj == null) {
            return;
        }
        this.yjb();
        float f = 0.0f;
        Float f2 = ixv2.dac(12880);
        if (f2 != null) {
            f = f2.floatValue();
        }
        if (f <= 0.0f) {
            this.cutt = 0.0f;
            this.cuty = 0;
            this.bzu(false);
            return;
        }
        Integer n2 = ixv2.dad(12912);
        int n3 = n = n2 == null ? 0 : n2;
        if (n != this.cuty) {
            this.cuty = n;
            this.cutw.bdy(rol.fgx(n));
            this.cutj.abw(rol.fgy(n));
            object = SFEnchantRecipeCatalog.dbc(n);
            if (object != null) {
                this.cuth.aag((nkh)object);
                this.cuth.abw(cuuk);
            } else {
                this.cuth.aag(this.cutm);
                this.cuth.abw(rol.fgy(n));
            }
            this.yjb();
        }
        if (this.cutt != f) {
            this.cutt = f;
            this.cutv = this.noy().axkj.ryj();
        }
        this.cutu = (object = ixv2.dac(12896)) == null ? 0.0f : ((Float)object).floatValue();
        this.bzu(true);
        this.yjc();
    }

    private void yja() {
        this.cutt = 0.0f;
        this.cutv = 0.0;
        this.cutu = 0.0f;
        this.cuty = 0;
        this.bzu(false);
    }

    private kvo aaa(kbr kbr2, String string, SFColorRGBA sFColorRGBA) {
        kvo kvo2 = new kvo(kbr2, null, SFPoint.ZERO, new SFSize(1, 1), this.cutm);
        kvo2.abw(sFColorRGBA);
        kvo2.bew(true);
        this.aal(kvo2);
        return kvo2;
    }

    private void bzu(boolean bl) {
        SFComponent[] sFComponentArray;
        this.cutn = bl;
        for (SFComponent sFComponent : sFComponentArray = new SFComponent[]{this.cutf, this.cutg, this.cuth, this.cuti, this.cutj, this.cutk, this.cutl, this.cutw, this.cutx}) {
            if (sFComponent == null) continue;
            sFComponent.bew(!bl);
        }
        if (!bl) {
            this.cuts = "";
        }
    }

    private void yjb() {
        if (this.cutj == null || this.aspm == null) {
            return;
        }
        int n = 22;
        int n2 = this.aspm.ovo();
        this.cuto = this.aspm.ovn();
        this.cutp = n2 + this.aspm.ovu() + 3;
        int n3 = Math.max(3, this.aspm.ovt());
        this.cutq = this.cuto + 1;
        this.cutr = n3 - 2;
        int n4 = this.cutp + n + 1 - n2;
        int n5 = this.cuto + n3 + 4;
        this.cutf.aaj(this.cuto, this.cutp - 1, n3, n + 2);
        this.cutg.aaj(n5, n2, n4, n4);
        this.cuth.aaj(n5 + 1, n2 + 1, n4 - 2, n4 - 2);
        this.cuti.aaj(this.cutq, this.cutp, this.cutr, n);
        this.cutw.ahl(this.cutq + 7, this.cutp);
        this.cutw.aak(new SFSize(Math.max(1, this.cutr - 14 - 30), n));
        this.cutx.ahl(this.cutq + 7, this.cutp);
        this.cutx.aak(new SFSize(Math.max(1, this.cutr - 14), n));
    }

    public void yjc() {
        String string;
        if (this.cutj == null || this.cutt <= 0.0f || !this.cutn) {
            return;
        }
        double d = this.noy().axkj.ryj();
        float f = this.cutu > 0.0f ? (float)(((double)this.cutt - ((double)this.cutu - d)) / (double)this.cutt) : (float)((d - this.cutv) / (double)this.cutt);
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        int n = 22;
        int n2 = Math.round((float)this.cutr * f);
        this.cutj.bew(n2 <= 0);
        this.cutk.bew(n2 <= 0);
        if (n2 > 0) {
            this.cutj.aaj(this.cutq, this.cutp, n2, n);
            this.cutk.aaj(this.cutq, this.cutp, n2, n / 2);
        }
        boolean bl = f > 0.0f && f < 1.0f && n2 >= 2;
        this.cutl.bew(!bl);
        if (bl) {
            this.cutl.aaj(this.cutq + n2 - 2, this.cutp, 2, n);
        }
        float f2 = this.cutt * (1.0f - f);
        String string2 = string = f < 1.0f && f2 >= 0.05f ? String.format(Locale.ROOT, "%.1f", Float.valueOf(f2)) : "";
        if (!string.equals(this.cuts)) {
            this.cuts = string;
            this.cutx.bdy(string);
        }
    }

    private String aaa(ixv ixv2, String object) {
        Integer n;
        Integer n2 = ixv2.dad(12816);
        if (n2 == null) {
            return object;
        }
        SFStructureStatus sFStructureStatus = SFStructureStatus.fromOrdinal(n2);
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.UNKNOWN;
        Integer n3 = ixv2.dad(11136);
        if (n3 != null) {
            sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(n3);
        }
        if (sFRaceAlliance != null) {
            object = String.format("%s::st::%s", object, nfb.bsje.aad(sFRaceAlliance.getDisplayUtterance()).fjh());
        }
        if ((n = ixv2.dad(12864)) != null && sFStructureStatus.hasFactionVulnerabilityCountdown()) {
            int n4 = SFComponentTargeting.etk(n);
            int n5 = SFComponentTargeting.etl(n);
            if (n4 > 0) {
                String string = nfb.clwo.aad(new nly(Integer.toString(n5)), new nly(Integer.toString(n4))).fjh();
                object = ((String)object).contains("::st::") ? (String)object + " - " + string : String.format("%s::st::%s", object, string);
            }
        }
        switch (sFStructureStatus) {
            case DISABLED: {
                return String.format("%s::hdr::%s", object, nfb.bsxc.fjh());
            }
            case RESTORING: {
                Float f = ixv2.dac(12800);
                if (f == null) {
                    f = Float.valueOf(0.0f);
                }
                return String.format("%s::hdr::%s", object, nfb.bsxd.aad(new nly(SFGameTime.getFormattedTimeRemainingFromSeconds(f.floatValue()))).fjh());
            }
            case FACTION_BIND_STONE_INVULNERABLE: {
                Float f = ixv2.dac(12832);
                if (f == null || f.floatValue() <= 0.0f) {
                    return String.format("%s::hdr::%s", object, nfb.cxtp.fjh());
                }
                return String.format("%s::hdr::%s", object, nfb.bsxe.aad(new nly(SFGameTime.getFormattedTimeRemainingFromSeconds(f.floatValue()))).fjh());
            }
            case FACTION_BIND_STONE_COUNTING_DOWN: {
                Float f = ixv2.dac(12832);
                if (f == null || f.floatValue() <= 0.0f) {
                    return String.format("%s::hdr::%s", object, nfb.cxtr.fjh());
                }
                return String.format("%s::hdr::%s", object, nfb.bsxf.aad(new nly(SFGameTime.getFormattedTimeRemainingFromSeconds(f.floatValue()))).fjh());
            }
            case FACTION_BIND_STONE_SHIELDED: {
                Float f = ixv2.dac(12832);
                if (f == null || f.floatValue() <= 0.0f) {
                    return String.format("%s::hdr::%s", object, nfb.bsxg.fjh());
                }
                return String.format("%s::hdr::%s", object, nfb.clwm.aad(new nly(SFGameTime.getFormattedTimeRemainingFromSeconds(f.floatValue()))).fjh());
            }
            case FACTION_BIND_STONE_VULNERABLE: {
                Float f = ixv2.dac(12832);
                if (f == null || f.floatValue() <= 0.0f) {
                    return String.format("%s::hdr::%s", object, nfb.bsxh.fjh());
                }
                return String.format("%s::hdr::%s", object, nfb.clwn.aad(new nly(SFGameTime.getFormattedTimeRemainingFromSeconds(f.floatValue()))).fjh());
            }
            case FACTION_SIEGE_DECLARED: 
            case FACTION_SIEGE_PREPARATION: 
            case FACTION_SIEGE_ACTIVE: {
                Float f = ixv2.dac(12832);
                if (f == null || f.floatValue() <= 0.0f) {
                    return String.format("%s::hdr::%s", object, new nmc(rhd.aae(sFStructureStatus)).fjh());
                }
                return String.format("%s::hdr::%s", object, new nhl(rhd.aag(sFStructureStatus), 1).aad(new nly(rhc.emn(f.intValue()))).fjh());
            }
        }
        return object;
    }

    private kdu wii() {
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null) {
            return null;
        }
        ngt ngt2 = this.noz().aogf.onp();
        if (ngt2 == null || ngt2.Position == null) {
            return null;
        }
        String string = SFDarkfallConfig.ajj(ngt2.Position);
        SFTerritoryGlyphDef sFTerritoryGlyphDef = sFTerritoryMapConfig.getGlyphByTileCode(sFTerritoryMapConfig.getOwningGlyphForTileID(string));
        if (sFTerritoryGlyphDef == null) {
            return null;
        }
        return new kdu(this.noy().axbq, (sFTerritoryGlyphDef.isLawful() ? nfb.clwh : nfb.clwi).fjh());
    }

    private void aaa(List list, ixv ixv2) {
        afm afm2;
        Integer n = ixv2.dad(9891);
        ngt ngt2 = this.noz().aogf.onp();
        cre cre2 = ngt2 == null ? null : cre.bvy(ngt2.nla);
        Integer n2 = n;
        if (n2 == null && cre2 != null && cre2.gvy() != null && (afm2 = cre2.gvy().acx(9891)) instanceof afx) {
            n2 = ((afx)afm2).aop();
        }
        if (n2 == null) {
            return;
        }
        int n3 = n2;
        int n4 = rpc.fhm(n3);
        if (n4 == 6) {
            list.add(new kdu(this.noy().axbd, nfb.cxxy.fjh()));
        } else {
            int n5 = rpc.fhl(n3);
            if (n5 > 0) {
                list.add(new kdu(this.noy().axba, nfb.cxxx.aad(new nly(SFGameTime.getFormattedTimeRemainingFromSecondsPretty(n5))).fjh()));
            }
            if (n5 > 0 && n4 != 5 && this.aaa(ixv2, cre2)) {
                list.add(new kdu(this.noy().axba, nfb.cxxw.aad(new nly(Integer.toString(rpc.fho(n3)))).fjh()));
            }
        }
    }

    private boolean aaa(ixv ixv2, cre cre2) {
        SFGUID sFGUID = this.noz().aofz.oam() == null ? null : this.noz().aofz.oam().ehf();
        String string = sFGUID == null ? null : rrr.bxq(sFGUID);
        int n = ijx.aaa(this.noz(), SFManagerForCharacter.cvit);
        Integer n2 = ixv2.dad(9883);
        if (n2 != null) {
            String string2 = ixv2.daa(9889);
            rrq rrq2 = rqy.aaa(n2, 0, 0, 0, 0, 0, string2 == null ? "" : string2).xnn();
            return roz.aad(rrq2 == null ? null : rrq2.xqg(), string, n);
        }
        if (cre2 != null && cre2.gvy() != null) {
            return this.aad(cre2);
        }
        String string3 = ixv2.daa(9744);
        String string4 = this.noz().aofz.oam() == null ? null : this.noz().aofz.oam().getName();
        return string3 != null && string4 != null && !string4.isEmpty() && string3.equals(string4);
    }

    private boolean aad(cre cre2) {
        Object object;
        afm afm2;
        afp afp2 = cre2.gvy();
        Object object2 = null;
        afm afm3 = afp2.acx(9883);
        if (afm3 instanceof afx) {
            afm2 = afp2.acx(9889);
            object = rqy.aaa(((afx)afm3).aop(), 0, 0, 0, 0, 0, afm2 instanceof agi ? ((agi)afm2).aqc() : "").xnn();
            object2 = object == null ? null : ((rrq)object).xqg();
        } else {
            afm2 = afp2.acx(9840);
            if (afm2 instanceof afw && ((afw)afm2).aoo() != null) {
                object2 = "C:" + rrr.bxq(((afw)afm2).aoo());
            }
        }
        afm2 = this.noz().aofz.oam() == null ? null : this.noz().aofz.oam().ehf();
        object = afm2 == null ? null : rrr.bxq((SFGUID)((Object)afm2));
        int n = ijx.aaa(this.noz(), SFManagerForCharacter.cvit);
        return roz.aad((String)object2, (String)object, n);
    }

    private boolean yjd() {
        ngt ngt2 = this.noz().aogf.onp();
        return ngt2 != null && ngt2.Position != null && rqz.anl(ngt2.Position);
    }

    private Integer wij() {
        qcv qcv2 = this.noz().cdri;
        if (qcv2 == null || !qcv2.usx()) {
            return null;
        }
        ngt ngt2 = this.noz().aogf.onp();
        if (ngt2 == null || ngt2.Position == null) {
            return null;
        }
        ngk ngk2 = SFDarkfallConfig.ajg(ngt2.Position);
        if (ngk2 == null) {
            return null;
        }
        int n = qci.akr(ngk2.qdc(), ngk2.qdd());
        if (n < 0) {
            return null;
        }
        return qcv2.ehb(n);
    }

    private static int etk(int n) {
        return n >> 8 & 0xFF;
    }

    private static int etl(int n) {
        return n & 0xFF;
    }

    private String aaa(Float f, String string) {
        if (f == null) {
            return string;
        }
        if (f.floatValue() <= 0.0f) {
            return string;
        }
        return String.format("%s::hdr::%s", string, nfb.bsji.aad(new nly(SFGameTime.getFormattedTimeRemainingFromSeconds(f.floatValue()))).fjh());
    }

    public void aaa(ixv ixv2, njb njb2, List list) {
        String[] stringArray;
        String string;
        Object object;
        Object object2;
        Object object32;
        Object object42;
        Object object5;
        Object object6;
        Object object7;
        boolean bl;
        boolean bl2 = bl = SFGamelogicInfo.sby().adz(njb2.getType(), SFResourceConstants.uge) || SFGamelogicInfo.sby().adz(njb2.getType(), SFResourceConstants.ugn);
        if (njb2.sjk() || bl) {
            list.add(new kdu(this.noy().axbn, new nly(" ").fjh()));
            object7 = njb2.sjk() && !njb2.mji() ? nfb.bqfh.fjh() : nfb.bqfi.fjh();
            object6 = SFGuiDarkfall.eiw(njb2.getType());
            object5 = object6 != null ? ((nlg)object6).fjh() + " - " + (String)object7 : object7;
            object42 = (dex)SFGamelogicInfo.scr().get(SFGamelogicInfo.sby().dww(njb2.getType()));
            if (object42 != null) {
                object5 = (String)object5 + " - Rank " + Math.round(((dex)object42).vkr);
            }
            list.add(new kdu(this.noy().axbr, (String)object5));
        }
        if (SFGamelogicInfo.sby().adz(njb2.getType(), SFResourceConstants.uht)) {
            list.add(new kdu(this.noy().axbn, new nly(" ").fjh()));
            object7 = this.noy().axba;
            object6 = ixv2.daa(1632);
            if (object6 != null) {
                object5 = nfb.bqzf.aad(new nly("Player"), new nly((String)object6));
                list.add(new kdu((kdv)object7, ((nlg)object5).fjh()));
            }
            if ((object5 = ixv2.daa(2480)) != null) {
                object42 = nfb.bqzf.aad(new nly("Ganked by"), new nly((String)object5));
                list.add(new kdu((kdv)object7, ((nlg)object42).fjh()));
            }
            if ((object42 = ixv2.dad(1296)) != null) {
                object32 = nfb.bqzf.aad(new nly("Alignment"), new nls((Integer)object42));
                list.add(new kdu((kdv)object7, ((nlg)object32).fjh()));
            }
            if ((object32 = ixv2.daa(2464)) != null) {
                object2 = nfb.bqzf.aad(new nly("Time of Death"), new nly((String)object32));
                list.add(new kdu((kdv)object7, ((nlg)object2).fjh()));
            }
        }
        if ((object7 = ixv2.daa(10368)) != null) {
            list.add(new kdu(this.noy().axbn, " "));
            list.add(new kdu(this.noy().axbq, (String)object7));
        }
        if (this.aab(ixv2)) {
            float f = 0.0f;
            int n = list.size() + 1;
            list.add(new kdu(this.noy().axbn, new nly(" ").fjh()));
            list.add(new kdu(this.noy().axbo, new nly("---------------").fjh()));
            object42 = this.noy().axba;
            object32 = ixv2.dac(1680);
            if (object32 != null && ((Float)object32).floatValue() != 0.0f) {
                float f2 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqer, new nme(f2));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f2;
            }
            if ((object32 = ixv2.dac(1744)) != null && ((Float)object32).floatValue() != 0.0f) {
                float f3 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqfb, new nme(f3));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f3;
            }
            if ((object32 = ixv2.dac(6416)) != null && ((Float)object32).floatValue() != 0.0f) {
                float f4 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqfd, new nme(f4));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f4;
            }
            if ((object32 = ixv2.dac(1936)) != null && ((Float)object32).floatValue() != 0.0f) {
                float f5 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqes, new nme(f5));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f5;
            }
            if ((object32 = ixv2.dac(2096)) != null && ((Float)object32).floatValue() != 0.0f) {
                float f6 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqet, new nme(f6));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f6;
            }
            if ((object32 = ixv2.dac(2704)) != null && ((Float)object32).floatValue() != 0.0f) {
                float f7 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqeu, new nme(f7));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f7;
            }
            if ((object32 = ixv2.dac(3248)) != null && ((Float)object32).floatValue() != 0.0f) {
                float f8 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqev, new nme(f8));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f8;
            }
            if ((object32 = ixv2.dac(3280)) != null && ((Float)object32).floatValue() != 0.0f) {
                float f9 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqew, new nme(f9));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f9;
            }
            if ((object32 = ixv2.dac(4464)) != null && ((Float)object32).floatValue() != 0.0f) {
                float f10 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqfe, new nme(f10));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f10;
            }
            if ((object32 = ixv2.dac(3536)) != null && ((Float)object32).floatValue() != 0.0f) {
                float f11 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqex, new nme(f11));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f11;
            }
            if ((object32 = ixv2.dac(3568)) != null && ((Float)object32).floatValue() != 0.0f) {
                float f12 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqff, new nme(f12));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f12;
            }
            if ((object32 = ixv2.dac(4016)) != null && ((Float)object32).floatValue() != 0.0f) {
                float f13 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqfc, new nme(f13));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f13;
            }
            if ((object32 = ixv2.dac(4496)) != null && ((Float)object32).floatValue() != 0.0f) {
                float f14 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqey, new nme(f14));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f14;
            }
            if ((object32 = ixv2.dac(4912)) != null && ((Float)object32).floatValue() != 0.0f) {
                float f15 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqez, new nme(f15));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f15;
            }
            if ((object32 = ixv2.dac(5536)) != null && ((Float)object32).floatValue() != 0.0f) {
                float f16 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqfa, new nme(f16));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f16;
            }
            if ((object32 = ixv2.dac(4208)) != null && ((Float)object32).floatValue() != 0.0f) {
                float f17 = ((Float)object32).floatValue();
                object = nfb.bqzf.aad(nfb.bqfg, new nme(f17));
                list.add(new kdu((kdv)object42, ((nlg)object).fjh()));
                f += f17;
            }
            object2 = new nhl("Protections: %1", 1).aad(new nme(f));
            list.add(n, new kdu(this.noy().axbp, ((nlg)object2).fjh()));
        }
        if (SFGamelogicInfo.sby().adz(njb2.getType(), SFResourceConstants.uja) && (string = ixv2.daa(12544)) != null && (stringArray = dhc.aqq(string)) != null && stringArray.length == 2) {
            list.add(new kdu(this.noy().axbn, new nly(" ").fjh()));
            object42 = nfb.bsjs;
            list.add(new kdu(this.noy().axbp, ((nlg)object42).fjh()));
            if (stringArray[0] != null && !stringArray[0].equals("") && (object32 = (Integer)SFGamelogicInfo.sdg().get(stringArray[0])) != null && (object2 = SFResourceConstants.brt((Integer)object32)) != null && !((String)object2).equals("")) {
                list.add(new kdu(this.noy().axba, nfb.bsjt.aad(new nly((String)object2)).fjh()));
            }
            if (stringArray[1] != null && !stringArray[1].equals("") && (object32 = (Integer)SFGamelogicInfo.sdg().get(stringArray[1])) != null && (object2 = SFResourceConstants.brt((Integer)object32)) != null && !((String)object2).equals("")) {
                list.add(new kdu(this.noy().axba, nfb.bsju.aad(new nly((String)object2)).fjh()));
            }
            list.add(new kdu(this.noy().axbn, new nly(" ").fjh()));
        }
        if (SFGamelogicInfo.sby().adz(njb2.getType(), SFResourceConstants.umi)) {
            Float f = ixv2.dac(11040);
            if (f != null) {
                nlg nlg2 = nfb.bqzf.aad(nfb.bqel, new nme(f.floatValue()));
                list.add(new kdu(this.noy().axba, nlg2.fjh()));
            }
            for (Object object42 : SFEnchantmentConstants$EnchantmentType.ListOfValue) {
                SFRecipeTransmutation sFRecipeTransmutation;
                object32 = this.noy().axba;
                object2 = ixv2.daf(((SFEnchantmentConstants$EnchantmentType)((Object)object42)).AttributeType);
                if (object2 == null) continue;
                list.add(new kdu(this.noy().axbn, new nly(" ").fjh()));
                list.add(new kdu(this.noy().axbo, nfb.bsjv.fjh()));
                list.add(new kdu(this.noy().axbo, new nly("---------------------").fjh()));
                SFRecipeTransmutation sFRecipeTransmutation2 = sFRecipeTransmutation = object42 == SFEnchantmentConstants$EnchantmentType.TRANSMUTATION ? SFRecipeTransmutation.getGemRecipe(ixv2.daa(11072)) : null;
                if (sFRecipeTransmutation != null) {
                    object = new nlq(sFRecipeTransmutation.ResourceGroupName, sFRecipeTransmutation.getGemWeaponTypeNames());
                } else if (object42 == SFEnchantmentConstants$EnchantmentType.TRANSMUTATION) {
                    var13_39 = ixv2.dad(11056);
                    if (var13_39 == null || !SFGamelogicInfo.sby().dxh((Integer)var13_39)) break;
                    ngx ngx2 = SFGamelogicInfo.sby().dxj(SFGamelogicInfo.sby().dxi((Integer)var13_39));
                    ngx ngx3 = SFGamelogicInfo.sby().dxj((Integer)var13_39);
                    object = new nlq(ngx3.getNameUtterance().fjh(), ngx2.getNameUtterance().fjh());
                } else {
                    var13_39 = ixv2.daa(11072);
                    if (var13_39 == null) continue;
                    SFResourceGroup sFResourceGroup = dho.arc((String)var13_39);
                    if (sFResourceGroup == null) break;
                    object = new nlq(((aft)object2).getEnchantmentName(), (String)var13_39, ((aft)object2).aog());
                }
                list.add(new kdu((kdv)object32, ((nlg)object).fjh()));
                break;
            }
        } else {
            int n = 0;
            int n2 = 0;
            for (Object object32 : SFEnchantmentConstants$EnchantmentType.ListOfValue) {
                Object object8;
                Object object9;
                Object object10;
                object2 = this.noy().axba;
                object = ixv2.daf(((SFEnchantmentConstants$EnchantmentType)((Object)object32)).AttributeType);
                if (object == null || ((aft)object).getEnchantmentInfo() == null) continue;
                if (((aft)object).getEnchantmentInfo() instanceof SFEnchantmentInfoProcEffect) {
                    if (n2 == 0) {
                        list.add(new kdu(this.noy().axbn, new nly(" ").fjh()));
                        list.add(new kdu(this.noy().axbo, nfb.bsjw.fjh()));
                        list.add(new kdu(this.noy().axbo, new nly(" ").fjh()));
                    }
                    ++n2;
                    object10 = "";
                    object9 = new DecimalFormatSymbols();
                    object8 = new DecimalFormat("#0.00", (DecimalFormatSymbols)object9);
                    object10 = ((NumberFormat)object8).format(((aft)object).aof());
                    String string2 = SFSkillConstants.bwo(((aft)object).aod());
                    list.add(new kdu((kdv)object2, string2 + " " + (String)object10));
                    continue;
                }
                if (n == 0) {
                    list.add(new kdu(this.noy().axbn, new nly(" ").fjh()));
                    list.add(new kdu(this.noy().axbo, nfb.bsjx.fjh()));
                    list.add(new kdu(this.noy().axbo, new nly("----------------").fjh()));
                }
                ++n;
                object10 = new nln(((aft)object).getEnchantmentName(), ((aft)object).aog());
                if (((afm)object).getType() == 1467 || ((afm)object).getType() == 1450 || ((afm)object).getType() == 1451 || ((afm)object).getType() == 1468) {
                    object9 = new nhl("%1 +%2%", 2);
                    object8 = new nhl("%1 -%2%", 2);
                    int n3 = (int)(((aft)object).aog() * 100.0f) - 100;
                    nls nls2 = new nls(Math.abs(n3));
                    object10 = ((nhi)object9).aad(new nly(((aft)object).getEnchantmentName()), nls2);
                    if (n3 < 0) {
                        object10 = ((nhi)object8).aad(new nly(((aft)object).getEnchantmentName()), nls2);
                    }
                }
                list.add(new kdu((kdv)object2, ((nlg)object10).fjh()));
            }
        }
    }

    private boolean aab(ixv ixv2) {
        if (ixv2.dac(1680) != null) {
            return true;
        }
        if (ixv2.dac(1744) != null) {
            return true;
        }
        if (ixv2.dac(6416) != null) {
            return true;
        }
        if (ixv2.dac(1936) != null) {
            return true;
        }
        if (ixv2.dac(2096) != null) {
            return true;
        }
        if (ixv2.dac(2704) != null) {
            return true;
        }
        if (ixv2.dac(3248) != null) {
            return true;
        }
        if (ixv2.dac(3280) != null) {
            return true;
        }
        if (ixv2.dac(4464) != null) {
            return true;
        }
        if (ixv2.dac(3536) != null) {
            return true;
        }
        if (ixv2.dac(3568) != null) {
            return true;
        }
        if (ixv2.dac(4016) != null) {
            return true;
        }
        if (ixv2.dac(4496) != null) {
            return true;
        }
        if (ixv2.dac(4912) != null) {
            return true;
        }
        if (ixv2.dac(5536) != null) {
            return true;
        }
        return ixv2.dac(4208) != null;
    }

    private void abe(float f, float f2) {
        this.aspm.abh(0.0f, f2);
        this.aspm.ahn(f);
        this.aspm.bew(false);
        this.aci(f, f2);
    }

    private void aci(float f, float f2) {
        if (this.clfw == null) {
            return;
        }
        boolean bl = this.noy().anvb.wex().sse() && f2 > 0.0f;
        this.clfw.bew(!bl);
        this.bvi(true);
        if (!bl) {
            return;
        }
        int n = Math.round(f / f2 * 100.0f);
        if (n < 0) {
            n = 0;
        }
        if (n > 100) {
            n = 100;
        }
        this.clfw.bdy(n + "%");
        this.wff();
    }

    private void bvi(boolean bl) {
        for (int i = 0; i < this.clfx.length; ++i) {
            if (this.clfx[i] == null) continue;
            this.clfx[i].bew(!bl);
        }
    }

    private void wff() {
        if (this.clfw == null || this.aspm == null) {
            return;
        }
        int n = this.aspm.ovn();
        int n2 = this.aspm.ovo();
        int n3 = this.aspm.ovt();
        int n4 = this.aspm.ovu();
        this.clfw.aaj(n, n2, n3, n4);
        if (this.clfx[0] != null) {
            this.clfx[0].aaj(n, n2, n3, 1);
            this.clfx[1].aaj(n, n2 + n4 - 1, n3, 1);
            this.clfx[2].aaj(n, n2, 1, n4);
            this.clfx[3].aaj(n + n3 - 1, n2, 1, n4);
            for (int i = 0; i < this.clfx.length; ++i) {
                this.clfx[i].ovx();
            }
        }
        this.clfw.ovx();
    }

    private void nox() {
        this.aspm.bew(true);
        if (this.clfw != null) {
            this.clfw.bew(true);
        }
        this.bvi(false);
    }

    public final SFGuiDarkfall noy() {
        return (SFGuiDarkfall)this.axfv;
    }

    public final SFGuiManagerDarkfall noz() {
        return this.noy().mfz();
    }

    public final hpj npa() {
        return this.noy().annr;
    }

    protected final jze npb() {
        return this.noy().awtk;
    }

    private void uvi() {
        for (qem qem2 : this.ceee) {
            qem2.asjh.ous();
            qem2.aruc.ous();
            if (qem2.cjvu == null) continue;
            qem2.cjvu.ous();
        }
        this.ceee.clear();
        this.ceef = -1.7976931348623157E308;
    }

    public void uvj() {
        bab[] babArray = this.noz().aogf.uvn();
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (bab bab2 : babArray) {
            hashSet.add(bab2.cff());
        }
        ArrayList arrayList = new ArrayList();
        for (qem qem2 : this.ceee) {
            if (hashSet.contains(qem2.EffectType)) continue;
            arrayList.add(qem2);
        }
        bab[] babArray2 = arrayList.iterator();
        while (babArray2.hasNext()) {
            qem qem3 = (qem)babArray2.next();
            qem3.asjh.ous();
            qem3.aruc.ous();
            if (qem3.cjvu != null) {
                qem3.cjvu.ous();
            }
            this.ceee.remove(qem3);
        }
        for (bab bab3 : babArray) {
            Object object2;
            boolean bl = false;
            for (Object object2 : this.ceee) {
                if (((qem)object2).EffectType != bab3.cff()) continue;
                ((qem)object2).hjg = bab3.cjl();
                ((qem)object2).ceen = bab3.cjj() < 0.0;
                bl = true;
                break;
            }
            if (bl) continue;
            qem qem4 = new qem();
            qem4.EffectType = bab3.cff();
            qem4.hjg = bab3.cjl();
            qem4.ceen = bab3.cjj() < 0.0;
            object2 = bab3.cjm();
            this.aab(false, this.aspp);
            qem4.asjh = new kvo((kbr)this.noy(), null, new SFPoint(0, 0), new SFSize(50, 50), (nkh)(object2 != null ? object2 : nkh.btxu));
            this.aal(qem4.asjh);
            kyp kyp2 = new kyp(new kbp("Arial", 9, 700, false), sjj.cwcb, sjj.cwcb.newShiftedBy(this.noy().awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, false, this.noy().awtk.awni);
            qem4.aruc = new kyo(this.noy(), null, new SFPoint(0, 0), new SFSize(50, 14), kyp2, "");
            this.aal(qem4.aruc);
            kyp kyp3 = new kyp(new kbp("Arial", 14, 900, false), sjj.cwcb, sjj.cwcb.newShiftedBy(this.noy().awtk.awnm), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.BOTTOM, false, this.noy().awtk.awni);
            qem4.cjvu = new kyo(this.noy(), null, new SFPoint(0, 0), new SFSize(50, 48), kyp3, "");
            this.aal(qem4.cjvu);
            this.aab(true, this.aspp);
            this.ceee.add(qem4);
        }
        this.uvk();
        this.uvl();
    }

    public void uvk() {
        double d = this.noy().axkj.ryj();
        int n = this.vvi();
        int n2 = this.vvh();
        int n3 = (int)this.noz().aofz.vvj();
        int n4 = (int)this.noz().aofz.vvk();
        for (qem qem2 : this.ceee) {
            int n5;
            double d2;
            Object object = qem2.ceen ? "--" : ((d2 = qem2.hjg - d) <= 0.0 ? "0" : ((n5 = (int)d2) >= 60 ? n5 / 60 + "m" : n5 + "s"));
            String string = "";
            if (n3 > 0 && n > 0 && qem2.EffectType == n) {
                string = String.valueOf(n3);
                int n6 = (int)this.noz().aofz.vvl();
                if (n6 > 0) {
                    object = n6 + "s";
                }
            } else if (n4 > 0 && n2 > 0 && qem2.EffectType == n2) {
                string = String.valueOf(n4);
            }
            if (qem2.cjvu != null) {
                qem2.cjvu.bdy(string);
            }
            qem2.aruc.bdy((String)object);
        }
    }

    private int vvh() {
        if (this.cjvs == 0) {
            SFListItemTree sFListItemTree = SFGamelogicInfo.sbv();
            this.cjvs = sFListItemTree == null ? -1 : sFListItemTree.arm("Rupture");
        }
        return this.cjvs;
    }

    private int vvi() {
        if (this.cjvt == 0) {
            SFListItemTree sFListItemTree = SFGamelogicInfo.sbv();
            this.cjvt = sFListItemTree == null ? -1 : sFListItemTree.arm("Bleeding Damage");
        }
        return this.cjvt;
    }

    private void uvl() {
        int n = this.aspm.ovn();
        int n2 = this.wfd() > 0 ? this.wfc() + this.wfd() : this.vtw();
        for (qem qem2 : this.ceee) {
            qem2.asjh.abk(new SFPoint(n, n2));
            qem2.aruc.abk(new SFPoint(n, n2 + 50 + 1));
            if (qem2.cjvu != null) {
                qem2.cjvu.abk(new SFPoint(n, n2));
            }
            n += 54;
        }
    }

    private void bal(boolean bl) {
        this.aspn.skh().aaa(bl, this.aspr);
        this.cfqb.skh().aaa(bl, this.cfqd);
        this.aab(bl, this.aspp);
        this.noz().aogf.onk().aaa(bl, this.asps);
        this.noz().aogf.onl().aaa(bl, this.aspu);
        this.noy().anvb.sqw().aaa(bl, this.aspt);
        this.noy().oyy().aaa(bl, this.aspu);
        this.noy().mgb().aaa(bl, this.aspu);
        this.noz().aogf.uvm().aaa(bl, this.ceei);
        this.noz().aofz.odh().aaa(bl, this.cjpv);
        if (bl) {
            this.ceeg.skj();
        } else {
            this.ceeg.skk();
        }
    }

    private SFGamelogicInfo$TileRating npc() {
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo$TileRating.LAWLESS;
        if (this.noz() == null) {
            return sFGamelogicInfo$TileRating;
        }
        if (this.noz().aofz == null) {
            return sFGamelogicInfo$TileRating;
        }
        if (this.noz().aofz.oen() == null) {
            return sFGamelogicInfo$TileRating;
        }
        return this.noz().aofz.oen();
    }

    private void aac(ixv ixv2) {
        int n = ixv2.npe();
        Boolean bl = ixv2.dae(9792);
        SFColorRGBA sFColorRGBA = this.aaa(ixv2, n, bl);
        nkh nkh2 = this.aad(ixv2);
        SFColorRGBA sFColorRGBA2 = sFColorRGBA.newShiftedBy(this.npb().awnm);
        this.aad(sFColorRGBA, sFColorRGBA2);
        if (nkh2 != null) {
            this.aspc = nkh2;
            this.aspa.aag(this.aspc);
        }
        nlg nlg2 = ixv2.dab(9712);
        nlg nlg3 = ixv2.dab(9728);
        this.cjpt = nlg2 == null ? null : nlg2.fjh();
        this.cjpu = nlg3 == null ? null : nlg3.fjh();
        this.buh(this.cjpt != null && this.cjpu != null && SFClientStateInfo.kaj().aeh(this.cjpt, this.cjpu));
    }

    private nlg aaa(nlg nlg2, nlg nlg3) {
        if (nlg2 == null || nlg2.fjh().length() == 0) {
            return nfb.brdl.aad(nlg3);
        }
        String string = nlg2.fjh();
        try {
            string = SFClanAccessLevelType.valueOf(string).getAccessLevelName();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
        return nfb.brdk.aad(new nmc(string), nlg3);
    }

    private static boolean aaa(kyo kyo2) {
        return kyo2.prb() != null && kyo2.prb().length() > 0;
    }

    private int aab(kyo kyo2) {
        if (SFComponentTargeting.aaa(kyo2)) {
            Integer n = (Integer)this.cuuo.get(kyo2);
            if (n != null) {
                return n + 2;
            }
            return this.noy().aaa((kbp)kyo2.prc().bapz, (String)kyo2.prb()).H + 2;
        }
        return kyo2.prc().bapz.axkb + 2;
    }

    private void vtv() {
        this.aae(this.aspj);
        this.aae(this.asph);
        this.aae(this.aspk);
        this.aae(this.aspg);
        int n = this.aspm.ovo() - 2;
        kyo[] kyoArray = new kyo[]{this.aspk, this.asph, this.aspj};
        for (int i = 0; i < kyoArray.length; ++i) {
            kyo kyo2 = kyoArray[i];
            if (!SFComponentTargeting.aaa(kyo2)) continue;
            kyo2.ddu(this.cjpw);
            kyo2.ddv(n -= this.aab(kyo2));
        }
        this.aspg.ddu(this.cjpw);
        this.aspg.ddv(this.aspm.ovo() + this.aspm.ovu() + 2);
        this.aspf.ahl(this.asph.ovn() + this.aac(this.asph) + 15, this.asph.ovo() + 4);
        this.wfe();
        this.uvl();
    }

    private int vtw() {
        int n = this.aspm.ovo() + this.aspm.ovu();
        if (this.cutn) {
            n = this.cutp + 22;
        }
        if (!SFComponentTargeting.aaa(this.aspg)) {
            return n + 2;
        }
        return this.aspg.ovo() + this.aab(this.aspg) + 2;
    }

    private void aad(SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2) {
        this.cuup = sFColorRGBA;
        this.cuuq = sFColorRGBA2;
        this.asph.aaa(sFColorRGBA, sFColorRGBA2);
    }

    private kyp aab(kyp kyp2, int n) {
        if (n == kyp2.batz.axkb) {
            return kyp2;
        }
        String string = System.identityHashCode(kyp2) + ":" + n;
        kyp kyp3 = (kyp)this.cuun.get(string);
        if (kyp3 == null) {
            kyp3 = new kyp(new kbp(kyp2.batz.axka, n, kyp2.batz.axkc, kyp2.batz.axkd), kyp2.baua, kyp2.baub, kyp2.bauc, kyp2.baud, kyp2.baue, kyp2.bauf);
            this.cuun.put(string, kyp3);
        }
        return kyp3;
    }

    private void aae(kyo kyo2) {
        int n;
        this.cuuo.remove(kyo2);
        kyp kyp2 = (kyp)this.cuum.get(kyo2);
        if (kyp2 == null || !SFComponentTargeting.aaa(kyo2)) {
            return;
        }
        String string = kyo2.prb();
        int n2 = Math.max(1, this.aspm.ovt());
        int n3 = Math.max(8, Math.round((float)kyp2.batz.axkb * 0.65f));
        kyp kyp3 = null;
        int n4 = 0;
        for (n = kyp2.batz.axkb; n >= n3 && kyp3 == null; --n) {
            kyp kyp4 = this.aab(kyp2, n);
            n4 = this.noy().aaa((kbp)kyp4.batz, (String)string).W;
            if (n4 > n2) continue;
            kyp3 = kyp4;
        }
        n = kyp2.batz.axkb * 2;
        if (kyp3 == null) {
            kyp3 = this.aab(kyp2, n3);
            n4 = n2;
            int n5 = this.noy().aaa(kyp3.batz, string, true, n2, true);
            this.cuuo.put(kyo2, n5);
            n = n5 + 4;
        }
        if (kyo2.prc().bapz != kyp3.batz) {
            kyo2.aac(kyp3);
            if (kyo2 == this.asph) {
                this.asph.aaa(this.cuup, this.cuuq);
            }
        }
        kyo2.ahm(Math.min(n2, n4) + 4, n);
    }

    private int aac(kyo kyo2) {
        if (!SFComponentTargeting.aaa(kyo2)) {
            return 0;
        }
        return Math.min(kyo2.ovt(), this.noy().aaa((kbp)kyo2.prc().bapz, (String)kyo2.prb()).W);
    }

    private void vtx() {
        SFPoint sFPoint = this.aspa.ovm();
        int n = (this.cjps.ovt() - this.aspa.ovt()) / 2;
        this.cjps.abk(sFPoint.newSubtracted(new SFPoint(n, n)));
    }

    public void buh(boolean bl) {
        this.vtx();
        this.cjps.aag(bl ? this.noy().annr.cjpq : nkh.btxu);
    }

    private nkh aad(ixv ixv2) {
        Integer n = ixv2.dad(11104);
        if (n == null) {
            return null;
        }
        if (n.intValue() == SFDarkfallConstants$PvpFlag.blue.ordinal()) {
            return this.npa().amtd;
        }
        if (n.intValue() == SFDarkfallConstants$PvpFlag.red.ordinal()) {
            return this.npa().amte;
        }
        return null;
    }

    private SFColorRGBA aaa(ixv ixv2, int n, Boolean bl) {
        if (n != 0) {
            switch (n) {
                case 3: {
                    return this.npa().amwf;
                }
                case 2: {
                    return this.npa().amwd;
                }
                case 1: {
                    return this.npa().amwe;
                }
            }
        }
        if (Boolean.TRUE.equals(bl)) {
            return this.npa().amwg;
        }
        SFDarkfallConstants$PvpFlag sFDarkfallConstants$PvpFlag = ixv2.npf();
        int n2 = ixv2.nph();
        if (n2 < 0 || sFDarkfallConstants$PvpFlag.isLawless()) {
            return cllh;
        }
        if (ixv2.npg()) {
            return this.npa().amwc;
        }
        if (sFDarkfallConstants$PvpFlag.isLawful()) {
            return this.npa().amwa;
        }
        return SFColorRGBA.COLORSHIFT_NEUTRAL;
    }
}

