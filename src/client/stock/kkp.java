// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.darkfall.components.SFComponentInventory$PercentBarType;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGUID;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class kkp
extends SFComponentInventory
implements qzh {
    private static final int ayww = 180;
    private static final int aywx = 24;
    private static final int aywy = 4;
    private static final int aywz = 22;
    private static final int ayxa = 4;
    public static final int cwwv = 240;
    private static final Map ayxb = new HashMap();
    private final kvt ayxc;
    final kgb ayxd;
    private final lfp ayxe;
    private final lfp cezq;
    String ayxf = "";
    private boolean ayxg = false;

    public kkp(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lbb lbb2, htr htr2, SFComponentInventory$PercentBarType sFComponentInventory$PercentBarType, kvt kvt2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, lbb2, htr2, sFComponentInventory$PercentBarType);
        this.ayxc = kvt2;
        this.ayxd = new kgb(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(180, 24));
        this.ayxd.aaj(nfb.brpo);
        this.ayxe = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(22, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "X");
        if (htr2 != null && (htr2.aoma == SFInventoryConstants$InventoryType.INVENTORY_BANK || htr2.aoma == SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION)) {
            this.cezq = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(22, 24), SFControlButton$Mode.Click, sFGuiDarkfall.awyx, "?");
            this.cezq.pti().aaa(true, new kkq(this));
        } else {
            this.cezq = null;
        }
        this.ayxd.pen().aaa(true, new kkr(this));
        this.ayxe.pti().aaa(true, new qih(this));
        this.pij();
    }

    @Override
    public void cnd() {
        super.cnd();
        if (this.ovj() != null) {
            if (this.ayxd != null) {
                this.ovj().aal(this.ayxd);
            }
            if (this.ayxe != null) {
                this.ovj().aal(this.ayxe);
            }
            if (this.cezq != null) {
                this.ovj().aal(this.cezq);
            }
            this.pie();
        }
    }

    private void pie() {
        int n;
        hus hus2;
        if (this.ayxd == null) {
            return;
        }
        int n2 = 206;
        int n3 = this.ovn() + this.ovt() - 206 - 4;
        int n4 = this.ovo() - 24 - 4;
        if (n3 < this.ovn()) {
            n3 = this.ovn() + 4;
        }
        if (n4 < 0) {
            n4 = this.ovo() + 4;
        }
        if (this.ovj() instanceof hus && n4 < (hus2 = (hus)this.ovj()).vww() && n3 + 206 > (n = hus2.vwv() - 4) && (n3 = n - 206) < this.ovn()) {
            n3 = this.ovn() + this.ovt() - 206 - 4;
            n4 = this.ovo() + 4;
        }
        this.ayxd.ahl(n3, n4);
        if (this.ayxe != null) {
            this.ayxe.ahl(n3 + 180 + 4, n4);
        }
        if (this.cezq != null) {
            this.cezq.ahl(n3 - this.cezq.ovt() - 4, n4);
            this.cezq.ovx();
        }
    }

    void pif() {
        if (this.ayxg) {
            return;
        }
        this.ayxg = true;
        this.aqzq.acc(new int[]{SFResourceConstants.uky});
        this.aqzq.mmj();
    }

    @Override
    public boolean aab(hsc hsc2, SFPoint sFPoint) {
        return super.aab(hsc2, sFPoint);
    }

    @Override
    public void vzf() {
        this.pie();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.pij();
        this.pie();
        this.ndg();
    }

    @Override
    public void cne() {
        if (this.aqzr != null) {
            this.aqzr.ous();
        }
        if (this.aqzs != null) {
            this.aqzs.ous();
        }
        if (this.ayxd != null) {
            this.ayxd.ous();
        }
        if (this.ayxe != null) {
            this.ayxe.ous();
        }
        this.ayxf = "";
        this.pig();
        if (this.ayxc != null) {
            this.ayxc.aaa(SFPersistentStore$Direction.OUTPUT, (SFComponent)this, "BankTab");
        }
        super.cne();
    }

    @Override
    public boolean aac(SFPersistence sFPersistence) {
        return this.aap(sFPersistence);
    }

    @Override
    public void bcd(boolean bl) {
        Comparable comparable;
        ArrayList arrayList = new ArrayList(nle.aaa(this.oxp(), ipi.class));
        for (Comparable comparable2 : nle.aaa(this.mmz(), hsc.class)) {
            if (!((hrv)((Object)comparable2)).mht()) continue;
            comparable = null;
            for (int i = 0; i < arrayList.size(); ++i) {
                ipi ipi2 = (ipi)arrayList.get(i);
                if (ipi2 == null || !((hrv)((Object)comparable2)).aab(ipi2.ngb())) continue;
                comparable = ipi2;
                ipi2 = null;
                arrayList.set(i, null);
                break;
            }
            if (comparable != null) continue;
            ipi ipi3 = this.aam((hsc)comparable2);
            if (!bl) continue;
            this.axfv.aac(ipi3, this.nde().annr.amua);
        }
        for (int i = 0; i < arrayList.size(); ++i) {
            Comparable comparable2;
            comparable2 = (ipi)arrayList.get(i);
            if (comparable2 == null) continue;
            this.aaa((ipi)comparable2);
            arrayList.set(i, null);
        }
        kkp.aaa(this);
        if (this.aqzr != null) {
            float f = this.aqzq.mmr();
            float f2 = this.aqzq.mms();
            if (this.aqzv.equals((Object)SFComponentInventory$PercentBarType.QUANTITY)) {
                f = this.aqzq.mmu();
                f2 = SFInventoryConstants.omm;
                if (this.aqzq.aoma.equals(SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION)) {
                    f2 = this.ndf().aofz.ocd() * 100;
                }
                if (this.aqzq.aoma.equals(SFInventoryConstants$InventoryType.INVENTORY_BANK)) {
                    f2 = this.ndf().aofz.bas() ? 750.0f : (float)SFInventoryConstants.omn;
                }
            }
            this.aqzr.abh(0.0f, f2);
            this.aqzr.ahn(f);
            this.aqzr.bcz(f > f2);
            if (this.aqzs != null) {
                comparable = nfb.brbz.aad(new nme((float)this.aqzr.pnu()), new nme((float)this.aqzr.pnt()), new nly(this.mij().fjh()));
                this.aqzs.bdx(((nlg)comparable).fjh());
            }
        }
    }

    void pig() {
        hua hua2 = this.aqzq.aolx;
        if (this.ayxf.isEmpty()) {
            ayxb.remove(hua2);
        } else {
            Set set2 = this.pih();
            ayxb.put(hua2, new kks(this.ayxf, set2));
        }
        this.bcd(false);
        for (SFComponentInventory sFComponentInventory : SFComponentInventory.nda()) {
            if (sFComponentInventory == this || !kkp.aaa(sFComponentInventory, hua2)) continue;
            sFComponentInventory.ndb();
        }
    }

    private static boolean aaa(SFComponentInventory sFComponentInventory, hua hua2) {
        htr htr2 = sFComponentInventory.aqzq;
        if (htr2 == null) {
            return false;
        }
        return htr2.aolx == hua2 || htr2 == hua2;
    }

    public static void aaa(SFComponentInventory sFComponentInventory) {
        if (sFComponentInventory == null || sFComponentInventory.aqzq == null) {
            return;
        }
        kks kks2 = (kks)ayxb.get(sFComponentInventory.aqzq.aolx);
        for (ipi ipi2 : nle.aaa(sFComponentInventory.oxp(), ipi.class)) {
            hsc hsc2 = ipi2.ngb();
            boolean bl = kks2 == null || kkp.aaa(hsc2, kks2);
            ipi2.bew(!bl);
        }
    }

    private static boolean aaa(hsc hsc2, kks kks2) {
        if (hsc2 == null || !hsc2.mht()) {
            return false;
        }
        if (kkp.aab(hsc2, kks2.ayxj)) {
            return true;
        }
        return hsc2.mjw().mjd() && kks2.ayxk.contains(hsc2.aobr);
    }

    private Set pih() {
        HashSet<SFGUID> hashSet = new HashSet<SFGUID>();
        List list = this.pii();
        for (Object object : list) {
            if (!this.abm((hsc)object)) continue;
            hashSet.add(((hsc)object).mjx());
        }
        boolean bl = true;
        while (bl) {
            bl = false;
            for (hsc hsc2 : list) {
                if (!hsc2.mjw().mjd() || !hashSet.contains(hsc2.aobr) || !hashSet.add(hsc2.mjx())) continue;
                bl = true;
            }
        }
        return hashSet;
    }

    private List pii() {
        Object object2;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        for (Object object2 : nle.aaa(this.aqzq.mmq(), hsc.class)) {
            if (!((hrv)object2).mht()) continue;
            arrayList.add(object2);
        }
        Collection collection = this.ndf().aofy.okm();
        object2 = collection.iterator();
        while (object2.hasNext()) {
            htr htr2 = (htr)object2.next();
            if (htr2 == this.aqzq || htr2.aolx != this.aqzq.aolx && htr2.aolx != this.aqzq) continue;
            for (hsc hsc2 : nle.aaa(htr2.mmq(), hsc.class)) {
                if (!hsc2.mht()) continue;
                arrayList.add(hsc2);
            }
        }
        return arrayList;
    }

    private boolean abm(hsc hsc2) {
        return kkp.aab(hsc2, this.ayxf);
    }

    private static boolean aab(hsc hsc2, String string) {
        String string2;
        String string3;
        if (string == null || string.isEmpty()) {
            return true;
        }
        nlg nlg2 = hsc2.mia();
        if (nlg2 != null && (string3 = nlg2.fjh()) != null && string3.toLowerCase().contains(string)) {
            return true;
        }
        string3 = SFResourceConstants.bsl(hsc2.aobs.Type);
        if (string3 != null && string3.toLowerCase().contains(string)) {
            return true;
        }
        if (hsc2.mii() != null && (string2 = hsc2.mii().fjh()) != null && string2.toLowerCase().contains(string)) {
            return true;
        }
        return hsc2.mij() != null && (string2 = hsc2.mij().fjh()) != null && string2.toLowerCase().contains(string);
    }

    private void pij() {
        if (this.aqzr != null && this.aqzs != null) {
            SFRectangle sFRectangle = this.getClientRect();
            this.aqzr.agu(sFRectangle.W, 15);
            this.aqzr.ahl(sFRectangle.X, sFRectangle.Y + sFRectangle.H + 17);
            this.aqzs.ahm(sFRectangle.W, 15);
            this.aqzs.ahl(sFRectangle.X, this.aqzr.ovm().Y);
        }
    }
}

