// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.darkfall.components.SFComponentInventory$PercentBarType;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kqi
extends SFComponentInventory {
    private static final nen azqn = new nen(2000);
    private final ndk azqo = new kqj(this);
    private ndo armc = new kqm(this);
    private ndo armd = new kqn(this);
    private ndo arme = new kqo(this);
    private final SFGuiDarkfall azqp;
    private final int[] azqq;
    private final boolean azqr;
    private int[] azqs = null;
    private final SFSize azqt;
    public htr aomz;
    private kac azqu;
    private kkl azqv;
    private Map azqw = new HashMap();
    private Map azqx = new HashMap();
    SFListItemTree sin = SFGamelogicInfo.sby();

    void aag(ipi ipi2) {
        SFGUID sFGUID = ipi2.ngb().mjx();
        String string = this.bla(sFGUID);
        this.azqv.bdi("Bank / " + string);
    }

    private String bla(SFGUID sFGUID) {
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl = false;
        for (hrv hrv2 : this.ndf().aofz.aumv.mmq()) {
            String string;
            Object object;
            SFGUID sFGUID2;
            if (!(hrv2 instanceof hsc) || !((hsc)hrv2).mjw().mjd() || !(sFGUID2 = ((hsc)hrv2).aobr).equals(sFGUID)) continue;
            if (((hsc)hrv2).mii() == null || ((hsc)hrv2).mii().fjh().equals("")) {
                object = SFResourceConstants.bsl(hrv2.aobs.Type);
                if (object != null) {
                    stringBuilder = new StringBuilder((String)object);
                    stringBuilder.append(" / ");
                }
            } else {
                stringBuilder = new StringBuilder(((hsc)hrv2).mii().fjh());
                stringBuilder.append(" / ");
            }
            if ((string = this.bla((SFGUID)(object = ((hsc)hrv2).mjx()))).equals("")) continue;
            stringBuilder.insert(0, string);
        }
        return stringBuilder.toString();
    }

    void abn(hsc hsc2) {
        if (this.plk()) {
            return;
        }
        SFGUID sFGUID = hsc2.mjx();
        ljb ljb2 = new ljb(this.axfv);
        for (hrv hrv2 : this.ndf().aofz.aumv.mmq()) {
            SFGUID sFGUID2 = ((hsc)hrv2).aobr;
            if (!sFGUID2.equals(sFGUID)) continue;
            ljb2.aaa("Open Container", new kqp(this, hrv2));
            break;
        }
        if (hsc2.fnz()) {
            ljb2.aaa("Merge Here", new kqq(this, hsc2));
        }
        if (hsc2.mjz() > 10) {
            ljb2.aaa("10", new kqr(this, hsc2));
        }
        if (hsc2.mjz() > 50) {
            ljb2.aaa("50", new kqs(this, hsc2));
        }
        if (hsc2.mjz() > 100) {
            ljb2.aaa("100", new kqt(this, hsc2));
        }
        if (hsc2.mjz() > 200) {
            ljb2.aaa("200", new kqk(this, hsc2));
        }
        ljb2.aaa(hsc2.fnz() ? "Take All" : "Take Item", new kql(this, hsc2));
        ljb2.pzv();
    }

    void aaf(hsc hsc2, int n) {
        if (this.plk()) {
            return;
        }
        if (hsc2 == null) {
            return;
        }
        int n2 = hsc2.mjz() - n;
        if (n2 > 0) {
            this.azqp.mfz().aaa(hsc2, n2, this.azqp.anru.ory(), n, SFPoint.ZERO, -1);
        } else {
            this.azqp.mfz().aaa(hsc2, this.azqp.anru.ory());
        }
    }

    void abo(hsc hsc2) {
        if (this.plk()) {
            return;
        }
        if (hsc2.fnz() && hsc2.mjz() > 1) {
            this.aaf(hsc2, (int)this.azqu.oub());
        } else {
            this.azqp.mfz().aaa(hsc2, this.azqp.anru.ory());
        }
    }

    void abp(hsc hsc2) {
        if (this.plk()) {
            return;
        }
        Collection collection = this.aomz.mmp();
        ArrayList<hsc> arrayList = new ArrayList<hsc>();
        int n = hsc2.mkj().getResourceType();
        boolean bl = SFResourceConstants.acu(n, hsc2.acz(12592) != null);
        for (hsc hsc3 : collection) {
            afs afs2;
            boolean bl2;
            if (hsc3 == hsc2 || bl != (bl2 = SFResourceConstants.acu(n, (afs2 = hsc3.acz(12592)) != null)) || hsc3.mkj().getResourceType() != hsc2.mkj().getResourceType()) continue;
            arrayList.add(hsc3);
        }
        if (!arrayList.isEmpty()) {
            this.azqp.mfz().aaa(arrayList.toArray(new hsc[0]), hsc2);
        }
    }

    public kqi(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, htr htr2, int[] nArray, kac kac2, kkl kkl2, boolean bl) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.anrf, htr2, null);
        this.azqp = sFGuiDarkfall;
        this.azqu = kac2;
        this.azqv = kkl2;
        this.azqr = bl;
        this.aomz = htr2;
        this.azqq = nArray;
        this.azqt = sFSize;
    }

    private boolean plk() {
        return !this.azqr && this.azqp.mfz().aofz.bas();
    }

    public void acp(int[] nArray) {
        this.azqs = nArray != null && nArray.length > 0 ? nArray : null;
        this.bcd(false);
    }

    public void pll() {
        this.acp(null);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.ahp(true);
        this.aomz.mmj();
    }

    @Override
    public void cne() {
        this.ahp(false);
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.naw();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void bcd(boolean bl) {
        ArrayList arrayList = new ArrayList(nle.aaa(this.oxp(), ipi.class));
        Collection collection = this.aomz.mmp();
        for (Comparable comparable : collection) {
            void var7_16;
            int n;
            int n2;
            if (!((hrv)((Object)comparable)).mht()) continue;
            boolean bl2 = true;
            int[] object = this.azqq;
            int n3 = object.length;
            for (n2 = 0; n2 < n3; ++n2) {
                n = object[n2];
                if (!this.sin.adz(((hsc)comparable).mjw().Type, n)) continue;
                bl2 = false;
            }
            if (bl2) continue;
            if (this.azqs != null && !SFResourceConstants.bri(((hsc)comparable).mjw().Type)) {
                boolean bl3;
                boolean bl32 = false;
                int[] nArray = this.azqs;
                n2 = nArray.length;
                for (n = 0; n < n2; ++n) {
                    int n4 = nArray[n];
                    if (!this.sin.adz(((hsc)comparable).mjw().Type, n4)) continue;
                    bl3 = true;
                }
                if (!bl3) continue;
            }
            Object var7_14 = null;
            for (n3 = 0; n3 < arrayList.size(); ++n3) {
                ipi ipi2 = (ipi)arrayList.get(n3);
                if (ipi2 == null || !((hrv)((Object)comparable)).aab(ipi2.ngb())) continue;
                ipi ipi3 = ipi2;
                ipi2 = null;
                arrayList.set(n3, null);
                break;
            }
            if (var7_16 != null) continue;
            ipi ipi4 = this.aam((hsc)comparable);
            if (!bl) continue;
            this.axfv.aac(ipi4, this.nde().annr.amua);
        }
        for (int i = 0; i < arrayList.size(); ++i) {
            Comparable comparable;
            comparable = (ipi)arrayList.get(i);
            if (comparable == null) continue;
            this.aaa((ipi)comparable);
            arrayList.set(i, null);
        }
        if (this.aqzr != null) {
            float f = this.aomz.mmr();
            float f2 = this.aomz.mms();
            if (this.aqzv.equals((Object)SFComponentInventory$PercentBarType.QUANTITY)) {
                f = this.aomz.mmu();
                f2 = SFInventoryConstants.omm;
                if (this.aomz.aoma.equals(SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION)) {
                    f2 = this.ndf().aofz.ocd() * 100;
                }
                if (this.aomz.aoma.equals(SFInventoryConstants$InventoryType.INVENTORY_BANK)) {
                    f2 = this.ndf().aofz.bas() ? 750.0f : (float)SFInventoryConstants.omn;
                }
            }
            this.aqzr.abh(0.0f, f2);
            this.aqzr.ahn(f);
            this.aqzr.bcz(f > f2);
            if (this.aqzs != null) {
                nlg nlg2 = nfb.brbz.aad(new nme((float)this.aqzr.pnu()), new nme((float)this.aqzr.pnt()), new nly(this.mij().fjh()));
                this.aqzs.bdx(nlg2.fjh());
            }
        }
        this.naw();
    }

    @Override
    public boolean aaa(ipi ipi2, boolean bl, boolean bl2, int n) {
        if (this.plk()) {
            return false;
        }
        kay kay2 = this.nde().anuw.otp();
        if (kay2 == this) {
            return false;
        }
        return super.aaa(ipi2, bl, bl2, n);
    }

    @Override
    public ipi aam(hsc hsc2) {
        SFPoint sFPoint = this.aal(hsc2);
        iqf iqf2 = new iqf(this.nde(), null, sFPoint, new SFSize(64, 64), hsc2, hsc2.mjw(), false, !this.plk(), true, false, this.armc, this.armd, this.arme);
        this.aal(iqf2);
        return iqf2;
    }

    @Override
    public void aaa(ipi ipi2) {
        super.aaa(ipi2);
    }

    @Override
    public SFPoint aal(hsc hsc2) {
        return SFPoint.ZERO;
    }

    /*
     * WARNING - void declaration
     */
    private void naw() {
        ArrayList arrayList = new ArrayList(nle.aaa(this.oxp(), ipi.class));
        Collections.sort(arrayList);
        for (SFComponentText sFComponentText : this.azqw.values()) {
            sFComponentText.bew(true);
        }
        for (SFComponentText sFComponentText : this.azqx.values()) {
            sFComponentText.bew(true);
        }
        int n = 5;
        int n2 = 5;
        int n3 = n + 20;
        int n4 = -50;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ipi ipi2 : arrayList) {
            void list;
            int n5 = this.sin.dxi(ipi2.nga().Type);
            List list2 = (List)linkedHashMap.get(n5);
            if (list2 == null) {
                ArrayList arrayList2 = new ArrayList();
                linkedHashMap.put(n5, arrayList2);
            }
            list.add(ipi2);
        }
        kwy kwy2 = this.nde().awub;
        boolean bl = true;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int n5;
            int n6 = (Integer)entry.getKey();
            List list = (List)entry.getValue();
            if (list.isEmpty()) continue;
            SFSize sFSize = ((ipi)list.get(0)).ovl();
            n4 += bl ? sFSize.H + 20 : 25;
            bl = false;
            SFComponentText sFComponentText = (SFComponentText)this.azqw.get(n6);
            if (sFComponentText == null) {
                String string = SFResourceConstants.brt(n6);
                sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n3, n4), new SFSize(300, this.axfv.aaa((kbp)kwy2.bapz, (String)string).H), kwy2, string);
                this.aal(sFComponentText);
                this.azqw.put(n6, sFComponentText);
            } else {
                sFComponentText.ahl(n3, n4);
            }
            sFComponentText.bew(false);
            n4 += sFComponentText.ovu() + n;
            int n7 = ((ipi)list.get((int)0)).nga().Type;
            if (!this.dgc(n7)) {
                int n8 = n3;
                for (ipi ipi2 : list) {
                    if (n8 != n3 && n8 + sFSize.W > this.ovt()) {
                        n8 = n3;
                        n4 += sFSize.H + n2;
                    }
                    ipi2.ahl(n8, n4);
                    n8 += sFSize.W + n;
                }
                n4 += sFSize.H + n2;
                continue;
            }
            TreeMap<Integer, ArrayList<ipi>> treeMap = new TreeMap<Integer, ArrayList<ipi>>();
            for (ipi ipi3 : list) {
                n5 = this.dgd(ipi3.nga().Type);
                ArrayList<ipi> arrayList3 = (ArrayList<ipi>)treeMap.get(n5);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<ipi>();
                    treeMap.put(n5, arrayList3);
                }
                arrayList3.add(ipi3);
            }
            int n9 = n4;
            int n10 = this.axfv.aaa((kbp)kwy2.bapz, (String)this.aig((int)n7, (int)1)).H;
            n5 = n9 + n10 + n;
            int n11 = sFSize.W;
            for (Integer n12 : treeMap.keySet()) {
                n11 = Math.max(n11, this.axfv.aaa((kbp)kwy2.bapz, (String)this.aig((int)n7, (int)n12.intValue())).W);
            }
            n11 += n;
            int n13 = 0;
            int n14 = 0;
            for (Map.Entry entry2 : treeMap.entrySet()) {
                int n15 = (Integer)entry2.getKey();
                List list3 = (List)entry2.getValue();
                int n16 = n3 + n13 * n11;
                String string = n6 + "_" + n15;
                String string2 = this.aig(n7, n15);
                SFComponentText sFComponentText2 = (SFComponentText)this.azqx.get(string);
                if (sFComponentText2 == null) {
                    sFComponentText2 = new SFComponentText(this.axfv, null, new SFPoint(n16, n9), new SFSize(n11, n10), kwy2, string2);
                    this.aal(sFComponentText2);
                    this.azqx.put(string, sFComponentText2);
                } else {
                    sFComponentText2.bdx(string2);
                    sFComponentText2.ahl(n16, n9);
                }
                sFComponentText2.bew(false);
                int n17 = n5;
                for (ipi ipi4 : list3) {
                    ipi4.ahl(n16, n17);
                    n17 += sFSize.H + n2;
                }
                n14 = Math.max(n14, list3.size());
                ++n13;
            }
            n4 = n5 + n14 * (sFSize.H + n2);
        }
        if ((n4 += 64) < this.azqt.H) {
            n4 = this.azqt.H;
        }
        this.ddx(n4 + 20);
    }

    private int cze(int n) {
        afu afu2 = (afu)SFResourceConstants.adv(n, 1088);
        if (afu2 == null) {
            return 5;
        }
        int n2 = Math.round(afu2.aom());
        return Math.max(1, Math.min(5, n2));
    }

    private boolean dgc(int n) {
        if (SFResourceConstants.bri(n)) {
            return true;
        }
        return SFResourceConstants.adv(n, 1088) != null;
    }

    private int dgd(int n) {
        if (SFResourceConstants.bri(n)) {
            azl azl2 = SFEnchantmentConstants.aoh(n);
            return azl2 != null ? Math.max(1, Math.round(azl2.chh())) : 1;
        }
        return this.cze(n);
    }

    private String aig(int n, int n2) {
        return nfb.brii.aad(new nls(n2)).fjh();
    }

    @Override
    public boolean aap(SFPersistence sFPersistence) {
        return false;
    }

    private void ahp(boolean bl) {
        this.aomz.mmb().aaa(bl, this.azqo);
    }

    static /* synthetic */ SFGuiManagerDarkfall aaa(kqi kqi2) {
        return kqi2.ndf();
    }
}

