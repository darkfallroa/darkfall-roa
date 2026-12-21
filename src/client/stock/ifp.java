// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.colors.SFColorFactory;
import spenefett.gui.framework.colors.SFColorFactory$Color;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColor;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ifp
extends kay
implements bbb {
    private static final int apzu = 8;
    private static final int apzv = 10;
    private static final int apzw = 24;
    private static final int apzx = 26;
    private static final int apzy = 18;
    private static final int apzz = 24;
    private static final int aqaa = 2;
    private static final int cthl = 0;
    private static final int cthm = 1;
    private static final int cthn = 2;
    private static final int ctho = 3;
    private final SFGuiDarkfall aqab;
    private final bbc aqac;
    boolean aqad = false;
    boolean aqae = false;
    hsc aqaf = null;
    private final Map aqag = new HashMap();
    private iof aqah;
    private lfi aqai;
    private lfi aqaj;
    private kay aqak;
    private kay aqal;
    private SFComponentText aqam;
    private SFComponentText aqan;
    private lev aqao;
    private laz aqap;
    private SFComponentText aqaq;
    lez aqar;
    boolean aqas = false;
    private int aqat = 1;
    private final ndp aqau = new ifq(this);
    private final lfk aqav = new ifr(this);
    private final lfk aqaw = new ifs(this);
    private final ndk aqax = new ift(this);
    private final ndk aqay = new ifu(this);
    private final ndk aqaz = new ifv(this);

    public ifp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.aqab = sFGuiDarkfall;
        this.aqac = new bbc(this);
        this.aaa(SFColorFactory$Color.OFF_BLACK.getColor(), sFGuiDarkfall.awtk.awhl);
        this.mys();
    }

    private void mys() {
        int n = 42;
        int n2 = (this.ovt() - 16 - 10) / 2;
        int n3 = 8;
        int n4 = 8 + n2 + 10;
        int n5 = Math.max(1, this.ovu() - n - 8);
        int n6 = this.ovu() - 8;
        this.aqai = new lfi(this.aqab, null, new SFPoint(8, 8), new SFSize((this.ovt() - 16) / 2, 24), 3);
        this.aal(this.aqai);
        this.aqai.cdr(nfb.bqxf.fjh());
        this.aqai.cdr(nfb.bqxg.fjh());
        this.aqah = new iof(this.aqab, null, new SFSize(n2, n5), this.aqab.mfz().aofz.aums, true, new int[]{SFResourceConstants.ujb}, this.aqau, this.aqau, null, new int[]{n2 - 60});
        this.aqah.abk(new SFPoint(n3, n));
        this.aal(this.aqah);
        int n7 = n;
        this.aqaj = new lfi(this.aqab, null, new SFPoint(n4, n7), new SFSize(n2 / 2, 24), 3);
        this.aal(this.aqaj);
        this.aqaj.cdr(nfb.bqxh.fjh());
        this.aqaj.cdr(nfb.bqxi.fjh());
        this.aqak = this.agm(n4, n7 += 30);
        this.aal(this.aqak);
        this.aqam = new SFComponentText(this.aqab, null, new SFPoint(n4 + 18 + 6, n7), new SFSize(n2 - 18 - 8, 24), this.aqab.awvu, nfb.bqxp.aad(nfb.bqxh, nfb.bqxj).fjh());
        this.aal(this.aqam);
        this.aqal = this.agm(n4, n7 += 26);
        this.aal(this.aqal);
        this.aqan = new SFComponentText(this.aqab, null, new SFPoint(n4 + 18 + 6, n7), new SFSize(n2 - 18 - 8, 24), this.aqab.awvu, nfb.bqxp.aad(nfb.bqxi, nfb.bqxj).fjh());
        this.aal(this.aqan);
        this.aqar = new lez((kbr)this.aqab, null, new SFPoint(n4, n7 += 28), new SFSize(n2, 24), this.aqab.awys, nfb.bqxk.fjh());
        this.aal(this.aqar);
        this.aqar.pti().aaa(true, this.aqaz);
        this.aqat = n2 - 24;
        int n8 = Math.max(1, n6 - (n7 += 30) - 36 - 28);
        this.aqao = new lev((kbr)this.aqab, null, new SFPoint(n4, n7), new SFSize(n2, n8), this.aqab.axad);
        this.aal(this.aqao);
        this.aqap = new laz(this.aqab, null, new SFPoint(1, 1), new SFSize(this.aqat, 1), this.aqab.axac);
        this.aqao.pvk().ouf().aaa(this.aqap);
        this.mzb();
        int n9 = n6 - 26;
        this.aqaq = new SFComponentText(this.aqab, null, new SFPoint(n4, n9 - 24 - 4), new SFSize(n2, 24), this.aqab.awvu, "");
        this.aal(this.aqaq);
        int n10 = (n2 - 10) / 2;
        lfp lfp2 = new lfp((kbr)this.aqab, null, new SFPoint(n4, n9), new SFSize(n10, 26), SFControlButton$Mode.Click, this.aqab.awyx, nfb.bqxl.fjh());
        this.aal(lfp2);
        lfp2.pti().aaa(true, this.aqay);
        lfp lfp3 = new lfp((kbr)this.aqab, null, new SFPoint(n4 + n10 + 10, n9), new SFSize(n10, 26), SFControlButton$Mode.Click, this.aqab.awyx, nfb.bqxm.fjh());
        this.aal(lfp3);
        lfp3.pti().aaa(true, this.aqax);
    }

    private kay agm(int n, int n2) {
        kay kay2 = new kay(this.aqab, null, new SFPoint(n, n2 + 3), new SFSize(18, 18));
        kay2.aaa(SFColorFactory$Color.OFF_BLACK.getColor(), this.aqab.awtk.awhl);
        return kay2;
    }

    private kay aaa(ify ify2, int n) {
        SFComponent sFComponent;
        kay kay2 = new kay(this.aqab, null, SFPoint.ZERO, new SFSize(n, 24));
        SFPoint sFPoint = new SFPoint(2, 3);
        SFSize sFSize = new SFSize(18, 18);
        if (ify2.aqbl != null) {
            sFComponent = new kvo((kbr)this.aqab, null, sFPoint, sFSize, nkh.btxu);
            if (ify2.aqbl.btxx.W > 18 || ify2.aqbl.btxx.H > 18) {
                ((kvo)sFComponent).abi(18.0f / (float)ify2.aqbl.btxx.W, 18.0f / (float)ify2.aqbl.btxx.H);
            }
            ((kvo)sFComponent).aag(ify2.aqbl);
            kay2.aal(sFComponent);
        } else {
            sFComponent = new kay(this.aqab, null, sFPoint, sFSize);
            ((kay)sFComponent).aaa(ify2.aqbj, this.aqab.awtk.awhl);
            kay2.aal(sFComponent);
        }
        sFComponent = new lfp((kbr)this.aqab, null, new SFPoint(26, 0), new SFSize(Math.max(1, n - 18 - 10), 24), SFControlButton$Mode.Click, this.aqab.awyx, ify2.aqbi);
        ((SFControlButton)sFComponent).pti().aaa(true, new ifw(this, ify2));
        kay2.aal(sFComponent);
        return kay2;
    }

    @Override
    public void cnd() {
        super.cnd();
        this.aqac.ckr();
        this.aqai.pvq().aaa(true, this.aqav);
        this.aqai.dga(0);
        this.aqaj.pvq().aaa(true, this.aqaw);
        this.aqaj.dga(0);
    }

    @Override
    public void cne() {
        this.myv();
        this.aqai.pvq().aaa(false, this.aqav);
        this.aqaj.pvq().aaa(false, this.aqaw);
        this.aqac.cks();
        super.cne();
    }

    @Override
    public boolean cww(int n) {
        if (this.aqao != null && this.aqap != null && this.aqao.own()) {
            int n2 = Math.abs(n) * this.aqab.pac() * 10 * n;
            this.aqap.ddv(this.aqap.ovo() + n2);
        }
        return super.cww(n);
    }

    void aaa(ify ify2) {
        if (this.aqad) {
            cpt cpt2 = this.mzd();
            if (cpt2 == null) {
                return;
            }
            List list = cpt2.gts();
            for (int i = 0; i < list.size(); ++i) {
                this.aaa(((cpv)list.get((int)i)).qrn, ify2);
            }
        } else {
            if (this.aqaf == null) {
                return;
            }
            this.aaa(this.aqaf.aobs.Type, ify2);
        }
        this.myt();
        this.myu();
        this.myy();
    }

    private void aaa(int n, ify ify2) {
        igb igb2 = (igb)this.aqag.get(n);
        if (igb2 == null) {
            igb2 = new igb();
            this.aqag.put(n, igb2);
        }
        if (this.aqae) {
            igb2.aqbu = ify2.aqbj;
            igb2.orh = ify2.aqbk;
            igb2.aqbv = ify2.aqbi;
        } else {
            igb2.aqbr = ify2.aqbj;
            igb2.aqbs = ify2.aqbk;
            igb2.aqbt = ify2.aqbi;
        }
    }

    void myt() {
        igb igb2 = this.aqaf != null ? (igb)this.aqag.get(this.aqaf.aobs.Type) : null;
        SFColorRGBA sFColorRGBA = SFColorFactory$Color.OFF_BLACK.getColor();
        SFColorRGBA sFColorRGBA2 = igb2 != null ? igb2.aqbr : null;
        SFColorRGBA sFColorRGBA3 = igb2 != null ? igb2.aqbu : null;
        this.aqam.bdx(nfb.bqxp.aad(nfb.bqxh, igb2 != null && igb2.aqbs >= 0 ? new nly(igb2.aqbt) : nfb.bqxj).fjh());
        this.aqan.bdx(nfb.bqxp.aad(nfb.bqxi, igb2 != null && igb2.orh >= 0 ? new nly(igb2.aqbv) : nfb.bqxj).fjh());
        this.aqak.aaa(sFColorRGBA2 != null ? sFColorRGBA2 : sFColorRGBA, this.aqab.awtk.awhl);
        this.aqal.aaa(sFColorRGBA3 != null ? sFColorRGBA3 : sFColorRGBA, this.aqab.awtk.awhl);
    }

    private void myu() {
        cpt cpt2 = this.mzd();
        if (cpt2 == null) {
            return;
        }
        cpt2.gtt();
        List list = cpt2.gts();
        for (int i = 0; i < list.size(); ++i) {
            cpv cpv2 = (cpv)list.get(i);
            igb igb2 = (igb)this.aqag.get(cpv2.qrn);
            if (igb2 == null) continue;
            if (igb2.aqbr != null) {
                cpt2.aaa(cpv2.qrm, igb2.aqbr, false);
            }
            if (igb2.aqbu == null) continue;
            cpt2.aaa(cpv2.qrm, igb2.aqbu, true);
        }
    }

    private void myv() {
        cpt cpt2 = this.mzd();
        if (cpt2 != null) {
            cpt2.gtt();
        }
    }

    void myw() {
        this.aqag.clear();
        this.myt();
        this.myv();
        this.myy();
    }

    void myx() {
        if (this.aqag.isEmpty()) {
            this.bat(nfb.bqxn.fjh());
            return;
        }
        int[] nArray = new int[1];
        int[] nArray2 = new int[1];
        List list = this.aaj(nArray, nArray2);
        if (nArray[0] > 0) {
            this.bat(nfb.bqxq.aad(new nly(Integer.toString(nArray[0]))).fjh());
            return;
        }
        if (list.isEmpty()) {
            this.bat(nArray2[0] > 0 ? nfb.cxps.fjh() : nfb.bqxo.fjh());
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[list.size()];
        SFGUID[] sFGUIDArray2 = new SFGUID[list.size()];
        boolean[] blArray = new boolean[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            ifz ifz2 = (ifz)list.get(i);
            sFGUIDArray[i] = ifz2.aqbm;
            sFGUIDArray2[i] = ifz2.aqbn;
            blArray[i] = ifz2.aqbo;
        }
        this.aqab.mfz().aofs.aaa(sFGUIDArray, sFGUIDArray2, blArray);
        this.aqag.clear();
        this.myt();
        this.bat(nfb.bqxr.aad(new nly(Integer.toString(list.size()))).fjh());
    }

    private void myy() {
        if (this.aqag.isEmpty()) {
            this.bat("");
            return;
        }
        int[] nArray = new int[1];
        int[] nArray2 = new int[1];
        List list = this.aaj(nArray, nArray2);
        int n = list.size() + nArray[0];
        if (n == 0) {
            this.bat(nArray2[0] > 0 ? nfb.cxps.fjh() : "");
            return;
        }
        if (nArray[0] > 0) {
            this.bat(nfb.bqxs.aad(new nly(Integer.toString(n)), new nly(Integer.toString(list.size())), new nly(Integer.toString(nArray[0]))).fjh());
        } else {
            this.bat(nfb.bqxt.aad(new nly(Integer.toString(n))).fjh());
        }
    }

    private List aaj(int[] nArray, int[] nArray2) {
        ArrayList arrayList = new ArrayList();
        Map map2 = this.myz();
        Map map3 = this.mza();
        HashMap hashMap = new HashMap();
        cpt cpt2 = this.mzd();
        int n = 0;
        int n2 = 0;
        for (Map.Entry entry : this.aqag.entrySet()) {
            int n3 = (Integer)entry.getKey();
            SFGUID sFGUID = (SFGUID)map2.get(entry.getKey());
            if (sFGUID == null) continue;
            igb igb2 = (igb)entry.getValue();
            for (int i = 0; i < 2; ++i) {
                boolean bl = i == 1;
                int n4 = this.aaa(arrayList, hashMap, map3, cpt2, sFGUID, n3, bl ? igb2.aqbu : igb2.aqbr, bl ? igb2.orh : igb2.aqbs, bl);
                if (n4 == 2) {
                    ++n;
                    continue;
                }
                if (n4 != 3) continue;
                ++n2;
            }
        }
        nArray[0] = n;
        nArray2[0] = n2;
        return arrayList;
    }

    private int aaa(List list, Map map2, Map map3, cpt cpt2, SFGUID sFGUID, int n, SFColorRGBA sFColorRGBA, int n2, boolean bl) {
        int n3;
        if (sFColorRGBA == null || n2 < 0) {
            return 0;
        }
        float f = SFResourceConstants.bqt(n) ? 1.0f : 0.0f;
        SFColorRGBA sFColorRGBA2 = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f);
        if (cpt2 != null && rnf.aab(cpt2.bvl(sFGUID), sFColorRGBA2, bl)) {
            return 3;
        }
        iga iga2 = (iga)map3.get(n2);
        int n4 = n3 = map2.containsKey(n2) ? (Integer)map2.get(n2) : 0;
        if (iga2 == null || n3 >= iga2.aqbq) {
            return 2;
        }
        list.add(new ifz(sFGUID, iga2.aqbp, bl));
        map2.put(n2, n3 + 1);
        return 1;
    }

    private Map myz() {
        HashMap<Integer, SFGUID> hashMap = new HashMap<Integer, SFGUID>();
        htr htr2 = this.aqab.mfz().aofz.aums;
        if (htr2 == null) {
            return hashMap;
        }
        Collection collection = htr2.mmo();
        if (collection == null) {
            return hashMap;
        }
        for (hrv hrv2 : collection) {
            cfj cfj2;
            if (!(hrv2 instanceof hsc)) continue;
            hsc hsc2 = (hsc)hrv2;
            if (hsc2.aobs == null || hashMap.containsKey(hsc2.aobs.Type) || (cfj2 = hsc2.mkj()) == null) continue;
            hashMap.put(hsc2.aobs.Type, cfj2.getGUID());
        }
        return hashMap;
    }

    private Map mza() {
        HashMap<Integer, iga> hashMap = new HashMap<Integer, iga>();
        htz htz2 = this.aqab.mfz().aofz.aumq;
        if (htz2 == null) {
            return hashMap;
        }
        Collection collection = htz2.mmo();
        if (collection == null) {
            return hashMap;
        }
        for (hrv hrv2 : collection) {
            cfj cfj2;
            int n;
            if (!(hrv2 instanceof hsc)) continue;
            hsc hsc2 = (hsc)hrv2;
            if (hsc2.aobs == null || hashMap.containsKey(n = hsc2.aobs.Type) || !SFGamelogicInfo.sby().adz(n, SFResourceConstants.ulc) || (cfj2 = hsc2.mkj()) == null) continue;
            hashMap.put(n, new iga(cfj2.getGUID(), hsc2.mjz()));
        }
        return hashMap;
    }

    void mzb() {
        if (this.aqap == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.aqap.oxp());
        for (int i = 0; i < arrayList.size(); ++i) {
            ((SFComponent)arrayList.get(i)).ous();
        }
        Map map2 = this.aqas ? this.mza() : null;
        List list = ifp.mzc();
        int n = 0;
        for (int i = 0; i < list.size(); ++i) {
            ify ify2 = (ify)list.get(i);
            if (map2 != null && !map2.containsKey(ify2.aqbk)) continue;
            kay kay2 = this.aaa(ify2, this.aqat);
            kay2.abk(new SFPoint(0, n * 26));
            this.aqap.aal(kay2);
            ++n;
        }
        this.aqap.ddx(Math.max(1, n * 26));
        this.aqap.ddv(1);
    }

    private void bat(String string) {
        if (this.aqaq != null) {
            this.aqaq.bdx(string != null ? string : "");
        }
    }

    private static List mzc() {
        ArrayList<ify> arrayList = new ArrayList<ify>();
        Map map2 = SFGamelogicInfo.sdg();
        if (map2 == null) {
            return arrayList;
        }
        for (Map.Entry entry : map2.entrySet()) {
            int n;
            String string;
            SFColor sFColor;
            if (entry.getValue() == null || (sFColor = SFColorFactory.bcw((String)entry.getKey())) == null || (string = SFResourceConstants.brt(n = ((Integer)entry.getValue()).intValue())) == null || string.length() == 0) continue;
            nkh nkh2 = null;
            ngx ngx2 = SFGamelogicInfo.sby().dxj(n);
            if (ngx2 instanceof njb) {
                nkh2 = ((njb)ngx2).fja();
            }
            arrayList.add(new ify(string, new SFColorRGBA(sFColor.R, sFColor.G, sFColor.B, 1.0f), n, nkh2));
        }
        Collections.sort(arrayList, new ifx());
        return arrayList;
    }

    private cpt mzd() {
        if (this.aqac == null) {
            return null;
        }
        ekm ekm2 = this.aqac.getMessageDelegator();
        if (ekm2 == null) {
            return null;
        }
        SFGUID sFGUID = this.aqab.mfz().aofz.aumn;
        if (sFGUID == null) {
            return null;
        }
        dxg dxg2 = ekm2.kbw();
        if (dxg2 == null) {
            return null;
        }
        SFObjectSpaceManager sFObjectSpaceManager = dxg2.kbs();
        if (sFObjectSpaceManager == null) {
            return null;
        }
        SFObject sFObject = sFObjectSpaceManager.aad(sFGUID);
        if (!(sFObject instanceof cuv)) {
            return null;
        }
        cps cps2 = ((cuv)sFObject).hcb();
        if (cps2 instanceof cpt) {
            return (cpt)cps2;
        }
        return null;
    }

    @Override
    public boolean aai(SFMessageBase sFMessageBase) {
        return false;
    }

    @Override
    public boolean aaa(SFMiddlewareMessage sFMiddlewareMessage) {
        return false;
    }

    @Override
    public boolean aaa(SFResponseBase sFResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFRenderResponseBase sFRenderResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFAIResponseBase sFAIResponseBase) {
        return false;
    }

    @Override
    public boolean aaa(SFResourceResponseBase sFResourceResponseBase) {
        return false;
    }
}

