// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$DropTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory$ItemView;
import spenefett.gui.darkfall.components.SFComponentInventory$PercentBarType;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.IPersistable;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class SFComponentInventory
extends kuh
implements hjg,
jzv,
ndu {
    private static final int aqzo = 2000;
    private static final int cfki = 4;
    private static final double cfkj = 0.15;
    private boolean cfkk = false;
    private static final nen aqzp = new nen(2000);
    public final htr aqzq;
    public final ius aqzr;
    public final SFComponentText aqzs;
    private final nkq aqzt;
    private final double aqzu = 1.0;
    protected final SFComponentInventory$PercentBarType aqzv;
    private final ndk aqzw = new imu(this);
    public final ndk aqzx = new imv(this);
    private final ndn aqzy = new imw(this);
    private final ndk aqzz = new imx(this);
    public boolean Initialized;
    private boolean araa;
    private htr arab;
    private static final Set arac = Collections.newSetFromMap(new WeakHashMap());
    private ipi arad;
    private SFPoint arae;
    private SFComponentInventory$ItemView ctoa = SFComponentInventory$ItemView.ALL;
    private ndk ctob;

    public static Collection nda() {
        return new ArrayList(arac);
    }

    public void ndb() {
        kkp.aaa(this);
    }

    public SFComponentInventory(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lbb lbb2, htr htr2, SFComponentInventory$PercentBarType sFComponentInventory$PercentBarType) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, lbb2);
        assert (htr2 != null);
        this.aqzv = sFComponentInventory$PercentBarType;
        this.aqzq = htr2;
        this.aqzt = this.ndi();
        this.aqzr = this.ndk();
        this.aqzs = this.ndj();
        this.araa = false;
        this.axgw = true;
    }

    public final htr ndc() {
        return this.aqzq;
    }

    public final boolean aaa(hsc hsc2, SFPoint sFPoint) {
        assert (hsc2 != null);
        assert (sFPoint != null);
        return this.aab(hsc2, sFPoint);
    }

    public boolean aaa(ipi ipi2, boolean bl, boolean bl2, boolean bl3) {
        if (this.cfkk) {
            return false;
        }
        kay kay2 = this.nde().anuw.otp();
        if (kay2 instanceof SFComponentInventory && kay2 != this && ((SFComponentInventory)kay2).aqzq == this.aqzq) {
            boolean bl4 = this.aaa((SFComponentInventory)kay2, ipi2, bl, bl2);
            if (bl4 && bl3 && !bl) {
                this.aaa((SFComponentInventory)kay2, ipi2.ngb());
            }
            return bl4;
        }
        if (this.ctoa == SFComponentInventory$ItemView.ONLY_DRAWER && !SFComponentInventory.acc(ipi2.ngb())) {
            return false;
        }
        if (bl3) {
            return this.aad(ipi2, bl);
        }
        boolean bl5 = this.aaa(ipi2, bl, bl2, -1);
        if (bl5 && !bl && !bl2) {
            this.aaa((SFComponent)kay2, ipi2.ngb());
            this.aab((SFComponent)kay2, ipi2.ngb());
        }
        return bl5;
    }

    public final boolean aad(ipi ipi2, boolean bl) {
        if (this.cfkk) {
            return false;
        }
        kay kay2 = this.nde().anuw.otp();
        assert (kay2 instanceof SFComponentInventory);
        if (!bl) {
            SFComponentInventory sFComponentInventory = (SFComponentInventory)kay2;
            boolean bl2 = kay2 == this;
            boolean bl3 = this.axfv.ozc();
            if (!bl3) assert (this.axfv.ozf());
            if (!bl2) {
                double d = this.nde().axkj.ryj();
                if (!(SFInventoryConstants.fmx() + 0.75 <= d)) {
                    SFGuiManagerDarkfall.aoff.aaa(new nlg[]{nfb.bray}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
                    return false;
                }
                SFInventoryConstants.adv(d);
            }
            agi agi2 = ipi2.ngb().adl(4100);
            SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.FULL_DROP;
            if (agi2 != null) {
                sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.valueOf(agi2.aqc().toUpperCase());
            }
            if (!ipi2.ngb().mjw().aaa(sFComponentInventory.aqzq, this.aqzq, false, sFAttributeTypes$DropTypes)) {
                return false;
            }
            if (!SFInventoryConstants.aaa(sFComponentInventory, this)) {
                boolean bl4 = this.aaa(ipi2, bl, false, -1);
                if (bl4 && !bl2) {
                    this.aaa((SFComponent)sFComponentInventory, ipi2.ngb());
                    this.aab((SFComponent)sFComponentInventory, ipi2.ngb());
                }
                return bl4;
            }
            ArrayList<hsc> arrayList = new ArrayList<hsc>();
            Collection collection = nle.aaa(sFComponentInventory.mmz(), hsc.class);
            int n = 0;
            Object object = collection.iterator();
            while (object.hasNext() && ((double)n < 200.0 || bl2)) {
                hsc hsc2 = (hsc)object.next();
                if (hsc2.aobs.Type != ipi2.nga().Type) continue;
                arrayList.add(hsc2);
                ++n;
            }
            Collections.sort(arrayList, new imy(this, true));
            if (this.aac(arrayList)) {
                Collections.sort(arrayList, new imy(this, false));
            }
            if (!bl3) {
                Collections.reverse(arrayList);
            }
            object = this.nde().anuw.otr();
            int n2 = -5;
            int n3 = -5;
            n = 0;
            for (hsc hsc3 : arrayList) {
                SFPoint sFPoint = new SFPoint(((SFPoint)object).X + (n2 += 5), ((SFPoint)object).Y + (n3 += 5));
                if (bl2) {
                    if (!this.aab(hsc3, (SFPoint)(bl3 ? sFPoint : object))) {
                        ipi2.aad(this);
                        ipi2.abk((SFPoint)(bl3 ? sFPoint : object));
                        this.aaa((iot)ipi2);
                    }
                } else {
                    this.ndf().aaa(hsc3, this, (SFPoint)(bl3 ? sFPoint : object), -1, false);
                    if (this.aab(sFComponentInventory, hsc3)) {
                        this.aaa((SFComponent)sFComponentInventory, hsc3);
                        this.aab((SFComponent)sFComponentInventory, hsc3);
                    }
                }
                ++n;
            }
            this.axfv.axkj.aag(this.aqzx);
            return bl2;
        }
        return true;
    }

    private boolean aac(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return false;
        }
        afu afu2 = ((hsc)arrayList.get(arrayList.size() - 1)).adb(640);
        if (afu2 == null) {
            return false;
        }
        float f = afu2.aom();
        for (int i = arrayList.size() - 2; i >= 0; --i) {
            hsc hsc2 = (hsc)arrayList.get(i);
            afu afu3 = hsc2.adb(640);
            if (afu3.aom() == f) continue;
            return false;
        }
        return true;
    }

    public final boolean uzs() {
        return this.cfkk;
    }

    public final void uzt() {
        int n;
        Object object;
        Object object2;
        if (this.cfkk) {
            return;
        }
        ArrayList arrayList = new ArrayList(nle.aaa(this.aqzq.mmo(), hsc.class));
        Object object3 = arrayList.iterator();
        while (object3.hasNext()) {
            object2 = this.aan((hsc)object3.next());
            if (object2 != null && !((SFComponent)object2).ovr()) continue;
            object3.remove();
        }
        object3 = new ArrayList();
        object2 = arrayList.iterator();
        while (object2.hasNext()) {
            object = (hsc)object2.next();
            if (!qxu.cjyg.abv((hsc)object)) continue;
            ipi ipi2 = this.aan((hsc)object);
            if (ipi2 instanceof ipi) {
                ((ArrayList)object3).add(ipi2.ngd());
            }
            object2.remove();
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList, new qjx(this));
        object2 = new ArrayDeque<qjy>();
        object = new ArrayList();
        int n2 = 0;
        while (n2 < arrayList.size()) {
            ArrayList<hsc> arrayList2;
            hsc hsc2 = (hsc)arrayList.get(n2);
            if (!hsc2.mjw().mjd()) {
                for (n = n2 + 1; n < arrayList.size() && ((hsc)arrayList.get((int)n)).aobs.Type == hsc2.aobs.Type && SFComponentInventory.acb((hsc)arrayList.get(n)) == SFComponentInventory.acb(hsc2); ++n) {
                }
            }
            if ((arrayList2 = new ArrayList<hsc>(arrayList.subList(n2, n))).size() > 1 && hsc2.mjw().mjc()) {
                hsc[] hscArray = new hsc[arrayList2.size() - 1];
                for (int i = 1; i < arrayList2.size(); ++i) {
                    hscArray[i - 1] = (hsc)arrayList2.get(i);
                }
                ((ArrayDeque)object2).add(new qjy(this, hscArray, hsc2));
                arrayList2 = new ArrayList();
                arrayList2.add(hsc2);
            }
            ((ArrayList)object).add(arrayList2);
            n2 = n;
        }
        if (!((ArrayDeque)object2).isEmpty()) {
            this.cfkk = true;
            this.aaa((ArrayDeque)object2, -1.0);
        }
        int n3 = this.ovt();
        n = 4;
        int n4 = 4;
        int n5 = 0;
        Iterator iterator = ((ArrayList)object).iterator();
        while (iterator.hasNext()) {
            SFRectangle sFRectangle;
            int n6;
            ArrayList arrayList3 = (ArrayList)iterator.next();
            int n7 = 0;
            int n8 = 0;
            for (hsc hsc3 : arrayList3) {
                SFSize sFSize = hsc3.mjw().fja().btxx;
                n7 = Math.max(n7, sFSize.W);
                n8 = Math.max(n8, sFSize.H);
            }
            int n9 = (arrayList3.size() - 1) * 5;
            int n10 = (arrayList3.size() - 1) * 5;
            if (n > 4 && n + n7 + n9 + 4 > n3) {
                n = 4;
                n4 += n5 + 4;
                n5 = 0;
            }
            for (n6 = 0; n6 <= ((ArrayList)object3).size() && (sFRectangle = SFComponentInventory.aaa((ArrayList)object3, n, n4, n7 + n9, n8 + n10)) != null; ++n6) {
                n = sFRectangle.X + sFRectangle.W + 4;
                if (n + n7 + n9 + 4 <= n3) continue;
                n = 4;
                n4 += n5 + 4;
                n5 = 0;
            }
            n6 = 0;
            int n11 = 0;
            for (hsc hsc4 : arrayList3) {
                this.aaa(hsc4, new SFPoint(n + n6, n4 + n11));
                n6 += 5;
                n11 += 5;
            }
            n += n7 + n9 + 4;
            n5 = Math.max(n5, n8 + n10);
        }
        this.axfv.axkj.aag(this.aqzx);
    }

    private static SFRectangle aaa(ArrayList arrayList, int n, int n2, int n3, int n4) {
        for (SFRectangle sFRectangle : arrayList) {
            if (n >= sFRectangle.X + sFRectangle.W || n + n3 <= sFRectangle.X || n2 >= sFRectangle.Y + sFRectangle.H || n2 + n4 <= sFRectangle.Y) continue;
            return sFRectangle;
        }
        return null;
    }

    public static boolean acb(hsc hsc2) {
        return SFResourceConstants.acu(hsc2.aobs.Type, hsc2.acz(12592) != null);
    }

    public void aaa(ArrayDeque arrayDeque, double d) {
        double d2 = this.axfv.axkj.ryj();
        if (d < 0.0 || d2 - d >= 0.15) {
            ((Runnable)arrayDeque.poll()).run();
            if (arrayDeque.isEmpty()) {
                this.cfkk = false;
                return;
            }
            this.axfv.axkj.aag(new qjz(this, arrayDeque, d2));
        } else {
            this.axfv.axkj.aag(new qka(this, arrayDeque, d));
        }
    }

    @Override
    public final void aaa(hsc hsc2, int n, int n2, SFPoint sFPoint) {
        if (this.cfkk) {
            return;
        }
        this.aaa(hsc2, n, n2, sFPoint, -1);
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        assert (this.Initialized);
        return this.aac(sFPersistence);
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        assert (this.Initialized);
        if (this.cfkk) {
            return false;
        }
        if (this.axgh.sla()) {
            this.axgh.slc();
        }
        if (sFComponent instanceof ipi) {
            return true;
        }
        return sFComponent instanceof ite;
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        arac.add(this);
        this.Initialized = true;
        if (this.aqzr != null) {
            this.ovj().aal(this.aqzr);
            if (this.aqzs != null) {
                this.ovj().aal(this.aqzs);
            }
        }
        this.bcd(false);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        arac.remove(this);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void aaa(boolean bl, SFComponent sFComponent, int n) {
        super.aaa(bl, sFComponent, n);
    }

    @Override
    public String toString() {
        return null;
    }

    @Override
    public void lxy() {
        super.lxy();
        if (this.axgh.sla()) {
            this.axgh.slc();
        }
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        this.arad = null;
        SFPoint sFPoint = this.ovk();
        ipi ipi2 = (ipi)this.aaa(sFPoint, ipi.class);
        if (this.owp()) {
            if (ipi2 == this.oxr()) {
                this.arad = ipi2;
                this.arae = sFPoint;
            }
        } else {
            this.owt();
        }
        super.lyq();
        this.aar(ipi2);
        if (this.aqzq.mlw() && this.aqzt.sla()) {
            this.aqzt.slc();
        }
    }

    @Override
    public void lxz() {
        assert (this.Initialized);
        if (this.aqzq.mlw() && !this.axfv.paf() && this.arad != null && this.arae.equals(this.ovk()) && this.arad.nga().mje()) {
            this.aqzt.aiw(1.0);
        }
        super.lxz();
    }

    @Override
    public void lyr() {
        assert (this.Initialized);
        SFPoint sFPoint = this.ovk();
        ipi ipi2 = (ipi)this.aaa(sFPoint, ipi.class);
        if (!this.owp()) {
            this.owt();
        }
        this.aar(ipi2);
        super.lyr();
    }

    @Override
    public void lzj() {
        assert (this.Initialized);
        SFPoint sFPoint = this.ovk();
        ipi ipi2 = (ipi)this.aaa(sFPoint, ipi.class);
        this.aar(ipi2);
        if (this.owp()) {
            if (ipi2 == this.oxr() && ipi2 != null) {
                ipi2.aae(this.aqzq);
            }
        } else {
            this.owt();
        }
        super.lzj();
    }

    @Override
    public void lzy() {
        assert (this.Initialized);
        super.lzy();
        if (!this.owp()) {
            this.aar(null);
        }
        if (this.aqzq.mlw() && this.aqzt.sla()) {
            this.aqzt.slc();
        }
    }

    protected boolean aac(SFPersistence sFPersistence) {
        return this.aap(sFPersistence);
    }

    public boolean aap(SFPersistence sFPersistence) {
        Collection collection = nle.aaa(this.oxp(), ipi.class);
        HashMap<hsc, Object> hashMap = new HashMap<hsc, Object>();
        for (ipi ipi2 : collection) {
            Object object;
            huf huf2 = ipi2.aric.mib();
            if (huf2.moj()) {
                if (!sFPersistence.isReading() || !this.aaa((SFComponent)ipi2, (SFRectangle)(object = ipi2.ngd()), this.ovw(), 0.0f)) continue;
                nhv.aav(4, "SFComponentInventory", "onPersistItemPositions(): moveChildWithinRectangle returned true");
                continue;
            }
            if (ipi2.ovh()) {
                ipi2.ovi();
            }
            object = ipi2.ovm();
            aqzp.put(ipi2.ngb(), object);
            String string = "item_" + huf2.moi();
            object = (SFPoint)sFPersistence.persist(string, (IPersistable)object, SFPoint.Persistor);
            ipi2.abk((SFPoint)object);
            if (sFPersistence.isWriting() && this.ctoa == SFComponentInventory$ItemView.ONLY_DRAWER) {
                hashMap.put(ipi2.ngb(), object);
            }
            if (!sFPersistence.isReading()) continue;
            SFRectangle sFRectangle = ipi2.ngd();
            this.aaa((SFComponent)ipi2, sFRectangle, this.ovw(), 0.0f);
        }
        if (!hashMap.isEmpty()) {
            ruv.crur.acn(hashMap);
        }
        return sFPersistence.isReading();
    }

    public boolean aab(hsc hsc2, SFPoint sFPoint) {
        assert (hsc2 != null);
        assert (sFPoint != null);
        ipi ipi2 = this.aan(hsc2);
        if (ipi2 == null) {
            return false;
        }
        ipi2.abk(sFPoint);
        this.aaa((SFComponent)ipi2, 0.0f);
        return true;
    }

    public boolean aaa(ipi ipi2, boolean bl, boolean bl2, int n) {
        SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes;
        agi agi2;
        htr htr2;
        kay kay2 = this.nde().anuw.otp();
        if (bl2) {
            htr2 = ((SFComponentInventory)kay2).aqzq;
            agi2 = ipi2.ngb().adl(4100);
            sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.FULL_DROP;
            if (agi2 != null) {
                sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.valueOf(agi2.aqc().toUpperCase());
            }
            if (!ipi2.ngb().mjw().aaa(htr2, this.aqzq, true, sFAttributeTypes$DropTypes)) {
                return false;
            }
            if (!bl) {
                ipi2.aaa(this, this.nde().pah(), nfb.bqfw, true);
                return false;
            }
        }
        if (kay2 == this) {
            if (!bl) {
                ipi2.aad(this);
                this.aaa((iot)ipi2);
                if (n != ipi2.ngb().mkc()) {
                    this.ndf().aaa(ipi2.ngb(), this, ipi2.ovm(), n, true);
                }
            }
        } else if (kay2 instanceof SFComponentInventory) {
            htr2 = ((SFComponentInventory)kay2).aqzq;
            agi2 = ipi2.ngb().adl(4100);
            sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.FULL_DROP;
            if (agi2 != null) {
                sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.valueOf(agi2.aqc().toUpperCase());
            }
            if (!ipi2.ngb().mjw().aaa(htr2, this.aqzq, false, sFAttributeTypes$DropTypes)) {
                return false;
            }
            if (!bl) {
                ipi2.aad(this);
                this.ndf().aaa(ipi2.ngb(), this, ipi2.ovm(), n, true);
                this.axfv.axkj.aag(this.aqzx);
            }
        } else {
            if (kay2 instanceof hjp) {
                return false;
            }
            assert (false);
            return false;
        }
        return true;
    }

    private boolean aaa(iot iot2) {
        assert (this.Initialized);
        SFRectangle sFRectangle = iot2.arip.ftw();
        SFRectangle sFRectangle2 = iot2.arip.miu();
        sFRectangle2.X -= sFRectangle.X;
        sFRectangle2.Y -= sFRectangle.Y;
        sFRectangle2 = this.aaa((SFComponent)iot2, sFRectangle2);
        SFSize sFSize = this.ovw().calculateOffsetToFit(sFRectangle2);
        if (sFSize.W == 0 && sFSize.H == 0) {
            return false;
        }
        iot2.aaa(sFSize, (float)this.axfv.ozj());
        return true;
    }

    protected SFPoint aal(hsc hsc2) {
        IPersistable iPersistable;
        SFPoint sFPoint;
        SFPoint sFPoint2 = (SFPoint)aqzp.get(hsc2);
        if (this.ctoa == SFComponentInventory$ItemView.ONLY_DRAWER && (sFPoint = this.aaf(hsc2, (SFPoint)((iPersistable = ruv.crur.aca(hsc2)) != null ? iPersistable : sFPoint2))) != null) {
            return sFPoint;
        }
        if (sFPoint2 != null) {
            return sFPoint2;
        }
        iPersistable = hsc2.mjw().fja().btxx;
        return new SFPoint((int)(Math.random() * (double)(this.ovt() - ((SFSize)iPersistable).W)), (int)(Math.random() * (double)(this.ovu() - ((SFSize)iPersistable).H)));
    }

    public void ndd() {
        this.bcd(this.araa);
        this.araa = true;
        if (this.nde().anuw.otu() && this.nde().anuw.otp() == this) {
            assert (false);
            this.nde().anuw.otm();
        }
    }

    public Collection mmz() {
        Collection collection = this.aqzq.mmo();
        if (this.ctoa == SFComponentInventory$ItemView.ALL) {
            return collection;
        }
        ArrayList<hrv> arrayList = new ArrayList<hrv>();
        for (hrv hrv2 : collection) {
            boolean bl = hrv2 instanceof hsc && ruv.crur.aby((hsc)hrv2);
            if (bl != (this.ctoa == SFComponentInventory$ItemView.ONLY_DRAWER)) continue;
            arrayList.add(hrv2);
        }
        return arrayList;
    }

    public final void aaa(SFComponentInventory$ItemView sFComponentInventory$ItemView) {
        this.ctoa = sFComponentInventory$ItemView;
        if (this.Initialized) {
            this.bcd(false);
        }
    }

    public final void ydv() {
        if (this.Initialized) {
            this.bcd(false);
        }
    }

    public final void aao(ndk ndk2) {
        this.ctob = ndk2;
    }

    public final int ydw() {
        int n = 0;
        for (hsc hsc2 : nle.aaa(this.mmz(), hsc.class)) {
            if (!hsc2.mht()) continue;
            ++n;
        }
        return n;
    }

    private boolean aaa(SFComponentInventory sFComponentInventory, ipi ipi2, boolean bl, boolean bl2) {
        if (bl2 || this.ctoa == SFComponentInventory$ItemView.ALL || sFComponentInventory.ctoa == SFComponentInventory$ItemView.ALL || !ruv.abz(ipi2.ngb())) {
            return false;
        }
        if (this.ctoa == SFComponentInventory$ItemView.ONLY_DRAWER && !SFComponentInventory.acc(ipi2.ngb())) {
            return false;
        }
        if (bl) {
            return true;
        }
        ipi2.aad(this);
        this.aaa((iot)ipi2);
        ruv.crur.aaa(ipi2.ngb(), this.ctoa == SFComponentInventory$ItemView.ONLY_DRAWER, ipi2.ovq());
        this.axfv.axkj.aag(this.aqzx);
        this.axfv.axkj.aag(sFComponentInventory.aqzx);
        return true;
    }

    private void aaa(SFComponentInventory sFComponentInventory, hsc hsc2) {
        if (hsc2 == null || hsc2.aobs == null) {
            return;
        }
        boolean bl = this.ctoa == SFComponentInventory$ItemView.ONLY_DRAWER;
        for (hsc hsc3 : nle.aaa(sFComponentInventory.mmz(), hsc.class)) {
            if (hsc3 == hsc2 || hsc3.aobs == null || hsc3.aobs.Type != hsc2.aobs.Type || !ruv.abz(hsc3) || bl && !SFComponentInventory.acc(hsc3)) continue;
            ruv.crur.aaa(hsc3, bl, null);
        }
    }

    private boolean aab(SFComponentInventory sFComponentInventory, hsc hsc2) {
        if (hsc2 == null || hsc2.mjw() == null) {
            return false;
        }
        agi agi2 = hsc2.adl(4100);
        SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.FULL_DROP;
        if (agi2 != null && agi2.aqc() != null) {
            sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.valueOf(agi2.aqc().toUpperCase());
        }
        return hsc2.mjw().aaa(sFComponentInventory.aqzq, this.aqzq, false, sFAttributeTypes$DropTypes);
    }

    private void aaa(SFComponent sFComponent, hsc hsc2) {
        if (this.ctoa == SFComponentInventory$ItemView.ONLY_DRAWER) {
            ruv.crur.aaa(hsc2, true, null);
        } else if (this.ctoa == SFComponentInventory$ItemView.EXCLUDE_DRAWER && SFComponentInventory.abx(sFComponent) && SFComponentInventory.acc(hsc2)) {
            ruv.crur.aaa(hsc2, false, null);
        }
    }

    private static boolean abx(SFComponent sFComponent) {
        return sFComponent != null && (sFComponent.getClass() == SFComponentInventory.class || sFComponent instanceof kkp || sFComponent instanceof kqi || sFComponent instanceof qyk);
    }

    private void aab(SFComponent sFComponent, hsc hsc2) {
        if (!(sFComponent instanceof SFComponentInventory) || ((SFComponentInventory)sFComponent).ctoa != SFComponentInventory$ItemView.ONLY_DRAWER || ((SFComponentInventory)sFComponent).aqzq == this.aqzq) {
            return;
        }
        if (SFComponentInventory.abx(this)) {
            ruv.crur.aaa(hsc2, false, null);
        }
    }

    private SFPoint aaf(hsc hsc2, SFPoint sFPoint) {
        if (hsc2.mjw() == null) {
            return null;
        }
        SFRectangle sFRectangle = hsc2.mjw().ftw();
        SFRectangle sFRectangle2 = hsc2.mjw().miu();
        int n = sFRectangle2.X - sFRectangle.X;
        int n2 = sFRectangle2.Y - sFRectangle.Y;
        ArrayList<SFRectangle> arrayList = new ArrayList<SFRectangle>();
        for (ipi ipi2 : nle.aaa(this.oxp(), ipi.class)) {
            if (ipi2.ngb() == hsc2) continue;
            arrayList.add(ipi2.ngd());
        }
        if (sFPoint != null) {
            int n3 = sFPoint.X + n;
            int n4 = sFPoint.Y + n2;
            if (n3 >= 0 && n4 >= 0 && n3 + sFRectangle2.W <= this.ovt() && n4 + sFRectangle2.H <= this.ovu() && SFComponentInventory.aaa(arrayList, n3, n4, sFRectangle2.W, sFRectangle2.H) == null) {
                return sFPoint;
            }
        }
        int n5 = 4;
        while (n5 + sFRectangle2.H <= this.ovu()) {
            int n6 = 4;
            while (n6 + sFRectangle2.W <= this.ovt()) {
                if (SFComponentInventory.aaa(arrayList, n6, n5, sFRectangle2.W, sFRectangle2.H) == null) {
                    return new SFPoint(n6 - n, n5 - n2);
                }
                n6 += 4;
            }
            n5 += 4;
        }
        return null;
    }

    public final void ydx() {
        ArrayList<SFRectangle> arrayList = new ArrayList<SFRectangle>();
        for (ipi ipi2 : new ArrayList(nle.aaa(this.oxp(), ipi.class))) {
            SFPoint sFPoint;
            SFRectangle sFRectangle = ipi2.ngd();
            if (SFComponentInventory.aaa(arrayList, sFRectangle.X, sFRectangle.Y, sFRectangle.W, sFRectangle.H) != null && (sFPoint = this.aaf(ipi2.ngb(), null)) != null) {
                ipi2.abk(sFPoint);
                sFRectangle = ipi2.ngd();
            }
            arrayList.add(sFRectangle);
        }
    }

    public static boolean acc(hsc hsc2) {
        if (hsc2 == null) {
            return false;
        }
        agi agi2 = hsc2.adl(4100);
        if (agi2 != null && agi2.aqc() != null) {
            String string = agi2.aqc();
            if (SFAttributeTypes$DropTypes.NO_DROP_NO_TRADE.name().equalsIgnoreCase(string) || SFAttributeTypes$DropTypes.NO_DROP_ON_DEATH.name().equalsIgnoreCase(string)) {
                return true;
            }
        }
        return hsc2.aobs != null && (SFResourceConstants.bup(hsc2.aobs.Type) || SFResourceConstants.bug(hsc2.aobs.Type));
    }

    public void aaa(hsc hsc2, int n, int n2, SFPoint sFPoint, int n3) {
        this.ndf().aaa(hsc2, n, this, n2, sFPoint, n3);
    }

    protected ipi aam(hsc hsc2) {
        SFPoint sFPoint = this.aal(hsc2);
        ipi ipi2 = new ipi(this.nde(), null, sFPoint, null, hsc2, hsc2.mjw(), false, true, true, false);
        this.aal(ipi2);
        return ipi2;
    }

    public void aaa(ipi ipi2) {
        if (this.ctoa == SFComponentInventory$ItemView.ONLY_DRAWER) {
            ruv.crur.aad(ipi2.ngb(), ipi2.ovq());
        }
        ipi2.ous();
    }

    public final ipi acd(hsc hsc2) {
        return hsc2 == null ? null : this.aan(hsc2);
    }

    protected final ipi aan(hsc hsc2) {
        assert (hsc2 != null);
        for (ipi ipi2 : nle.aaa(this.oxp(), ipi.class)) {
            if (!ipi2.ngb().aab(hsc2)) continue;
            return ipi2;
        }
        return null;
    }

    public final SFGuiDarkfall nde() {
        return (SFGuiDarkfall)this.axfv;
    }

    public final SFGuiManagerDarkfall ndf() {
        return this.nde().mfz();
    }

    public void ndg() {
        ArrayList arrayList = new ArrayList(nle.aaa(this.oxp(), ipi.class));
        for (hsc hsc2 : nle.aaa(this.mmz(), hsc.class)) {
            if (!hsc2.mht()) continue;
            for (ipi ipi2 : arrayList) {
                this.aaa((SFComponent)ipi2, 0.0f);
            }
        }
    }

    public void bcd(boolean bl) {
        Comparable comparable;
        assert (this.Initialized);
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
            if (bl) {
                this.axfv.aac(ipi3, this.nde().annr.amua);
            }
            this.aaa((SFComponent)ipi3, bl ? (float)this.axfv.ozj() : 0.0f);
        }
        for (int i = 0; i < arrayList.size(); ++i) {
            Comparable comparable2;
            comparable2 = (ipi)arrayList.get(i);
            if (comparable2 == null) continue;
            this.aaa((ipi)comparable2);
            arrayList.set(i, null);
        }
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
        kkp.aaa(this);
        if (this.ctob != null) {
            this.ctob.observeEvent();
        }
    }

    public void ndh() {
        if (this.axfv.pad()) {
            return;
        }
        SFComponent sFComponent = this.oxr();
        if (sFComponent instanceof ipi) {
            ipi ipi2 = (ipi)sFComponent;
            ipi2.ngh();
        }
    }

    private nkq ndi() {
        if (!this.aqzq.mlw()) {
            return null;
        }
        return new nkq(this.ndf().bcam, false);
    }

    private SFComponentText ndj() {
        if (this.aqzv == null || this.aqzv.equals((Object)SFComponentInventory$PercentBarType.NONE)) {
            return null;
        }
        return new SFComponentText(this.axfv, null, new SFPoint(0, this.ovu() - 15), new SFSize(this.ovt(), 30), this.nde().awuf, "");
    }

    private ius ndk() {
        if (this.aqzv == null || this.aqzv.equals((Object)SFComponentInventory$PercentBarType.NONE)) {
            return null;
        }
        ius ius2 = new ius(this.nde(), null, new SFPoint(0, this.ovu() - 15), new SFSize(this.ovt(), 15), this.nde().anoh, 0.0f, 0.0f, 0.0f, this.mij());
        return ius2;
    }

    protected nlg mij() {
        if (this.aqzv == null) {
            return new nly("");
        }
        switch (this.aqzv.ordinal()) {
            case 1: {
                return nfb.bqky;
            }
            case 2: {
                return new nly("Items");
            }
        }
        return new nly("");
    }

    private void bal(boolean bl) {
        this.ndf().aofz.oej().aaa(bl, this.aqzw);
        this.aqzq.mma().aaa(bl, this.aqzx);
        if (this.aqzq.mlw()) {
            this.aaa(bl, this.aqzy, 8, SFKeyModifier.SetOfNone);
            this.aqzt.slb().aaa(bl, this.aqzz);
        }
    }
}

