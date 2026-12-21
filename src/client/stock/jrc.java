// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.equipmentfilters.SFItemListSortAndFilterFactory;
import spenefett.gui.darkfall.managers.HotbarEntry$EntryMode;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;

public class jrc
implements jjn,
lmh,
ndu {
    private static final hhq avpt = hhq.akxy;
    private final jqw avpu;
    public final int avpv;
    public final int avpw;
    private ArrayList auht = new ArrayList();
    private ArrayList ksz = new ArrayList();
    private HotbarEntry$EntryMode auhw = HotbarEntry$EntryMode.NORMAL;
    private boolean auhy = false;
    private boolean auhz = false;
    private boolean auia = false;
    private boolean auib = false;
    private boolean auic = false;
    private boolean avpx = false;
    private boolean auim = false;
    private jcr atkf = new jcr();
    private int avpy = -1;
    private int avpz = -1;
    private boolean avqa = false;
    private boolean avqb = false;
    private boolean avqc = false;
    private int avqd = -1;
    private nfo auil = new nfo();
    private hsc auqo = null;
    private boolean auin = false;

    public jcr opn() {
        return this.atkf;
    }

    public void aaa(jcr jcr2) {
        this.atkf = jcr2;
    }

    public jrc(jqw jqw2, int n, int n2) {
        this.avpu = jqw2;
        this.avpv = n;
        this.avpw = n2;
    }

    public final void opo() {
    }

    public final boolean opp() {
        this.auht.clear();
        this.ksz.clear();
        this.auhy = false;
        this.auhz = false;
        this.auia = false;
        this.auib = false;
        this.oqc();
        this.nzj();
        this.nzk();
        return true;
    }

    public final boolean aae(jrc jrc2) {
        assert (this.avpu == jrc2.avpu);
        ArrayList arrayList = this.auht;
        ArrayList arrayList2 = this.ksz;
        this.auht = jrc2.auht;
        this.ksz = jrc2.ksz;
        jrc2.ksz = arrayList2;
        jrc2.auht = arrayList;
        int n = this.avpy;
        this.avpy = jrc2.avpy;
        jrc2.avpy = n;
        int n2 = this.avpz;
        this.avpz = jrc2.avpz;
        jrc2.avpz = n2;
        int n3 = this.avqd;
        this.avqd = jrc2.avqd;
        jrc2.avqd = n3;
        jcr jcr2 = this.atkf;
        this.atkf = jrc2.atkf;
        jrc2.atkf = jcr2;
        boolean bl = this.auhy;
        boolean bl2 = this.auhz;
        boolean bl3 = this.auia;
        boolean bl4 = this.auib;
        boolean bl5 = this.avpx;
        boolean bl6 = this.avqb;
        this.auhy = jrc2.auhy;
        jrc2.auhy = bl;
        this.auhz = jrc2.auhz;
        jrc2.auhz = bl2;
        this.auia = jrc2.auia;
        jrc2.auia = bl3;
        this.auib = jrc2.auib;
        jrc2.auib = bl4;
        this.avpx = jrc2.avpx;
        jrc2.avpx = bl5;
        this.avqb = jrc2.avqb;
        jrc2.avqb = bl6;
        this.oqc();
        jrc2.oqc();
        this.nzj();
        this.nzk();
        return true;
    }

    @Override
    public final hrv nym() {
        return this.ksz.size() > 0 ? (hrv)this.ksz.get(0) : null;
    }

    @Override
    public final ArrayList nyn() {
        return this.ksz;
    }

    private void aae(SFManagerForCharacter sFManagerForCharacter) {
        this.aaa(this.nym(), sFManagerForCharacter);
    }

    private void aaa(hrv hrv2, SFManagerForCharacter sFManagerForCharacter) {
        if (hrv2 != null && hrv2.mht() && hrv2.mic()) {
            this.aab(true, hrv2);
            boolean bl = false;
            if (!sFManagerForCharacter.obv().equals("")) {
                bl = true;
            }
            if (hrv2 instanceof hsc) {
                hsc hsc2 = (hsc)hrv2;
                hry hry2 = hsc2.mjw();
                if (bl && (this.auib || this.auia) && !hry2.mjh() && !hry2.mjg()) {
                    return;
                }
            }
            if (!this.opr()) {
                this.opv().ojp();
            }
            sFManagerForCharacter.aav(hrv2);
        }
        this.aab(true, hrv2);
        if (!this.avqa && this.opq()) {
            if (this.opr()) {
                this.opt();
            } else {
                this.avpu.abe(new SFPoint(this.avpv, this.avpw));
            }
        } else if (this.avqa) {
            this.avpu.abe(new SFPoint(this.avpv, this.avpw));
        }
    }

    private boolean opq() {
        return this.avpx && this.avpy > -1 && this.avpz > -1;
    }

    private boolean opr() {
        hsc hsc2 = this.avpu.oeo();
        return hsc2 != null && hsc2.mkg() && this.aaq((hry)hsc2.aobs);
    }

    public void nyq() {
        SFPoint sFPoint;
        hsc hsc2 = this.auqo;
        this.auqo = this.avpu.oeo();
        if (this.auin && this.auhz && this.auqo != null) {
            this.avpu.bef(true);
        }
        if ((this.opq() || this.avqa) && (sFPoint = this.avpu.opk()) != null && sFPoint.X == this.avpv && sFPoint.Y == this.avpw) {
            this.avpu.abe(null);
            if (this.auqo == null) {
                return;
            }
            if (!this.auqo.mkg()) {
                return;
            }
            if (!this.aaq((hry)this.auqo.aobs)) {
                return;
            }
            if (this.avqa && this.avqc) {
                this.opu();
            } else if (this.opq() && this.aad(hsc2, this.auqo) && this.avqb) {
                this.opt();
            } else {
                this.avpu.abf(new SFPoint(this.avpv, this.avpw));
            }
        }
    }

    private boolean aad(hsc hsc2, hsc hsc3) {
        if (hsc2 == null || hsc3 == null) {
            return false;
        }
        if (hsc2.aobs == null || hsc2.aobs.aac(hsc3.aobs)) {
            return false;
        }
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(hsc2.mkj().getResourceType());
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes2 = SFInventoryConstants$WeaponTypes.getWeaponType(hsc3.mkj().getResourceType());
        if (sFInventoryConstants$WeaponTypes == null || sFInventoryConstants$WeaponTypes2 == null) {
            return false;
        }
        return sFInventoryConstants$WeaponTypes.equals(sFInventoryConstants$WeaponTypes2);
    }

    private boolean aaq(hry hry2) {
        return hry2 != null && this.nym() != null && this.nym().aobs == hry2;
    }

    public void ops() {
        if (this.avqa && !this.avqc) {
            this.opu();
        } else if (this.opq() && this.avqb) {
            this.opt();
        }
    }

    public void opt() {
        jnv jnv2 = SFGuiManagerDarkfall.aoff.mkz().mfz().aogg;
        boolean bl = jnv2.ahf(this.avpy, this.avpz) ? this.auim : true;
        jnv2.aaa(this.avpy, this.avpz, bl, true);
    }

    public void opu() {
        jnv jnv2 = SFGuiManagerDarkfall.aoff.mkz().mfz().aogg;
        SFPoint sFPoint = this.avpu.opg();
        this.avpu.abd(null);
        this.avqc = false;
        if (sFPoint == null) {
            return;
        }
        jnv2.aag(sFPoint.Y, sFPoint.X, true);
    }

    private void aab(boolean bl, hrv hrv2) {
        if (this.auhz) {
            hry hry2;
            hsc hsc2;
            this.auin = bl;
            if (!bl) {
                this.avpu.bef(false);
            }
            if (hrv2 != null && hrv2 instanceof hsc) {
                hry hry3 = (hry)hrv2.aobs;
                if (!hry3.mjf() && !hry3.mjg()) {
                    this.auin = false;
                    this.avpu.bef(false);
                    return;
                }
                hsc hsc3 = (hsc)hrv2;
                if (hsc3.mke()) {
                    this.avpu.bef(true);
                } else {
                    this.avpu.bef(false);
                }
            } else if (hrv2 instanceof hsf && (hsc2 = this.avpu.oeo()) != null && hsc2.mkg() && (hry2 = (hry)hsc2.aobs).mjf()) {
                this.avpu.bef(true);
            }
        }
    }

    private void bdu(boolean bl) {
        if (this.auia) {
            this.avpu.aar(bl, this.auic);
        }
    }

    private void bdv(boolean bl) {
        if (this.auib) {
            this.avpu.aas(bl, this.auic);
        }
    }

    private jnv opv() {
        return SFGuiManagerDarkfall.aoff.mkz().mfz().aogg;
    }

    public boolean aaa(SFManagerForCharacter sFManagerForCharacter, boolean bl, boolean bl2, boolean bl3) {
        this.auim = bl;
        this.avqa = bl2;
        this.avqc = bl3;
        this.bdu(bl);
        this.bdv(bl);
        if (!bl) {
            this.aab(false, null);
            this.auim = false;
            if (this.opq() && this.opv().ahf(this.avpy, this.avpz)) {
                this.opt();
            }
            return false;
        }
        if (this.avqd != -1) {
            this.opv().avcm.eag(this.avqd);
        }
        if (this.auhw == HotbarEntry$EntryMode.HANDER_SHIELD) {
            assert (this.ksz.size() == 2);
            hrv hrv2 = (hrv)this.ksz.get(0);
            hrv hrv3 = (hrv)this.ksz.get(1);
            if (hrv2 != null) {
                this.aaa(hrv2, sFManagerForCharacter);
            }
            if (hrv3 != null) {
                this.aaa(hrv3, sFManagerForCharacter);
            }
            return false;
        }
        this.aae(sFManagerForCharacter);
        return false;
    }

    public boolean nyw() {
        return this.auhz;
    }

    public void bdx(boolean bl) {
        this.auhz = bl;
        this.nzk();
    }

    public boolean nyx() {
        return this.auia;
    }

    public void bdy(boolean bl) {
        this.auia = bl;
        this.nzk();
    }

    public boolean nyy() {
        return this.auib;
    }

    public void bdz(boolean bl) {
        this.auib = bl;
        this.nzk();
    }

    public boolean nyz() {
        return this.auic;
    }

    public void bea(boolean bl) {
        this.auic = bl;
        this.nzk();
    }

    public boolean opw() {
        return this.avpx;
    }

    public void beq(boolean bl) {
        this.avpx = bl;
        this.nzk();
    }

    public boolean opx() {
        return this.avqb;
    }

    public void ber(boolean bl) {
        this.avqb = bl;
    }

    public int opy() {
        return this.avpy;
    }

    public void dde(int n) {
        this.avpy = n;
        this.nzk();
    }

    public int opz() {
        return this.avpz;
    }

    public void ddf(int n) {
        this.avpz = n;
        this.nzk();
    }

    public int oqa() {
        return this.avqd;
    }

    public void ddg(int n) {
        this.avqd = n;
    }

    private void aaa(HotbarEntry$EntryMode hotbarEntry$EntryMode) {
        this.auhw = hotbarEntry$EntryMode == HotbarEntry$EntryMode.HANDER_SHIELD ? HotbarEntry$EntryMode.HANDER_SHIELD : HotbarEntry$EntryMode.NORMAL;
    }

    public boolean oqb() {
        return this.auhw == HotbarEntry$EntryMode.HANDER_SHIELD;
    }

    private void oqc() {
        HotbarEntry$EntryMode hotbarEntry$EntryMode = this.oqd() ? HotbarEntry$EntryMode.HANDER_SHIELD : HotbarEntry$EntryMode.NORMAL;
        this.aaa(hotbarEntry$EntryMode);
    }

    public final boolean aax(hrv hrv2) {
        if (hrv2 == null) {
            return false;
        }
        this.aaq(hrv2);
        this.nzj();
        this.nzk();
        return true;
    }

    private void nzj() {
        this.auil.say();
    }

    private void nzk() {
        this.avpu.opm();
    }

    private boolean aap(hrv hrv2) {
        return !this.aar(hrv2);
    }

    public boolean aad(ArrayList arrayList) {
        int n;
        boolean bl = false;
        int n2 = this.auht.size();
        int n3 = this.ksz.size();
        assert (n2 == n3);
        for (n = 0; n < n3; ++n) {
            hrv hrv2 = (hrv)this.ksz.get(n);
            if (hrv2 == null || this.avpu.aaw(hrv2)) continue;
            this.ksz.set(n, null);
            bl = true;
        }
        n = arrayList.size();
        block1: for (int i = 0; i < n; ++i) {
            hrv hrv3 = (hrv)arrayList.get(i);
            for (int j = 0; j < n2; ++j) {
                hrv hrv4;
                SFGuiItemClass sFGuiItemClass = (SFGuiItemClass)this.auht.get(j);
                if (!hrv3.aobs.aac(sFGuiItemClass) || (hrv4 = (hrv)this.ksz.get(j)) != null) continue;
                this.ksz.set(j, hrv3);
                bl = true;
                continue block1;
            }
        }
        if (this.oqd()) {
            this.aaa(HotbarEntry$EntryMode.HANDER_SHIELD);
        }
        if (bl) {
            this.nzj();
        }
        return bl;
    }

    private void aaq(hrv hrv2) {
        if (this.ksz.size() == 0) {
            this.aaa(HotbarEntry$EntryMode.NORMAL);
            this.ksz.add(hrv2);
            this.auht.add(hrv2.aobs);
            return;
        }
        if (this.aap(hrv2)) {
            this.aaa(HotbarEntry$EntryMode.NORMAL);
            this.auht.clear();
            this.ksz.clear();
            if (this.ksz.size() == 1) {
                this.ksz.set(0, hrv2);
                this.auht.set(0, hrv2.aobs);
            } else {
                this.ksz.add(hrv2);
                this.auht.add(hrv2.aobs);
            }
        }
    }

    private boolean aar(hrv hrv2) {
        return this.aat(hrv2);
    }

    public final boolean oqd() {
        if (this.auht.size() != 2) {
            return false;
        }
        SFGuiItemClass sFGuiItemClass = (SFGuiItemClass)this.auht.get(0);
        SFGuiItemClass sFGuiItemClass2 = (SFGuiItemClass)this.auht.get(1);
        if (sFGuiItemClass == null || sFGuiItemClass2 == null) {
            return false;
        }
        hry hry2 = (hry)sFGuiItemClass;
        hry hry3 = (hry)sFGuiItemClass2;
        return hry2.mjh() && hry3.mjg();
    }

    private boolean aat(hrv hrv2) {
        hrv hrv3;
        if (this.auhw == HotbarEntry$EntryMode.HANDER_SHIELD) {
            assert (this.ksz.size() == 2);
            assert (this.ksz.get(0) == null || ((hry)((hrv)this.ksz.get((int)0)).aobs).mjh());
            assert (this.ksz.get(1) == null || ((hry)((hrv)this.ksz.get((int)1)).aobs).mjg());
            if (hrv2.mhw()) {
                hry hry2 = (hry)hrv2.aobs;
                if (hry2.mjh()) {
                    this.ksz.set(0, hrv2);
                    this.auht.set(0, hry2);
                    return true;
                }
                if (hry2.mjg()) {
                    this.ksz.set(1, hrv2);
                    this.auht.set(1, hry2);
                    return true;
                }
            }
            return false;
        }
        if (this.ksz.size() == 1 && (hrv3 = (hrv)this.ksz.get(0)) != null && hrv3.mhw() && hrv2.mhw()) {
            hry hry3 = (hry)((hrv)this.ksz.get((int)0)).aobs;
            hry hry4 = (hry)hrv2.aobs;
            if (hry3.mjh()) {
                if (hry4.mjg()) {
                    this.ksz.add(hrv2);
                    this.auht.add(hry4);
                    this.aaa(HotbarEntry$EntryMode.HANDER_SHIELD);
                    return true;
                }
            } else if (hry3.mjg() && hry4.mjh()) {
                hrv hrv4 = (hrv)this.ksz.get(0);
                this.ksz.set(0, hrv2);
                this.ksz.add(hrv4);
                this.auht.set(0, hry4);
                this.auht.add(hry3);
                this.aaa(HotbarEntry$EntryMode.HANDER_SHIELD);
                return true;
            }
        }
        return false;
    }

    @Override
    public ArrayList nzo() {
        return this.auht;
    }

    public final SFGuiItemClass oqe() {
        return this.auht.size() > 0 ? (SFGuiItemClass)this.auht.get(0) : null;
    }

    @Override
    public final HotbarEntry$EntryMode nzr() {
        return this.auhw;
    }

    public String toString() {
        return null;
    }

    @Override
    public final void aaa(lml lml2, boolean bl) {
        assert (nfe.ahn(lml2));
        if (bl) {
            this.avpu.fql(this.avpw);
        }
        this.avpu.aah(this.avpw, this.avpv, bl);
        if (this.avqd != -1 && !this.opr()) {
            this.opv().avcm.eag(this.avqd);
        }
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        jcr jcr2;
        int n;
        int n2;
        int n3;
        int n4;
        boolean bl;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        boolean bl5;
        boolean bl6;
        boolean bl7 = false;
        boolean bl8 = sFPersistence.persist("AutoCast", this.auhy);
        if (bl8 != this.auhy) {
            assert (sFPersistence.isReading());
            this.auhy = bl8;
            bl7 = true;
        }
        if ((bl6 = sFPersistence.persist("AutoParry", this.auhz)) != this.auhz) {
            assert (sFPersistence.isReading());
            this.auhz = bl6;
            bl7 = true;
        }
        if ((bl5 = sFPersistence.persist("MountLeanLeft", this.auia)) != this.auia) {
            assert (sFPersistence.isReading());
            this.auia = bl5;
            bl7 = true;
        }
        if ((bl4 = sFPersistence.persist("MountLeanRight", this.auib)) != this.auib) {
            assert (sFPersistence.isReading());
            this.auib = bl4;
            bl7 = true;
        }
        if ((bl3 = sFPersistence.persist("MountAutoSwing", this.auic)) != this.auic) {
            assert (sFPersistence.isReading());
            this.auic = bl3;
            bl7 = true;
        }
        if ((bl2 = sFPersistence.persist("TriggerHotbarEntry", this.avpx)) != this.avpx) {
            assert (sFPersistence.isReading());
            this.avpx = bl2;
            bl7 = true;
        }
        if ((bl = sFPersistence.persist("TriggerHotbarItemOnWeaponChange", this.avqb)) != this.avqb) {
            assert (sFPersistence.isReading());
            this.avqb = bl;
            bl7 = true;
        }
        if ((n4 = sFPersistence.persist("TriggerHotbarEntryColumn", this.avpy)) != this.avpy) {
            assert (sFPersistence.isReading());
            this.avpy = n4;
            bl7 = true;
        }
        if ((n3 = sFPersistence.persist("TriggerHotbarEntryRow", this.avpz)) != this.avpz) {
            assert (sFPersistence.isReading());
            this.avpz = n3;
            bl7 = true;
        }
        if ((n2 = sFPersistence.persist("SwitchHotbarColumn", this.avqd)) != this.avqd) {
            assert (sFPersistence.isReading());
            this.avqd = n2;
            bl7 = true;
        }
        if ((n = sFPersistence.persist("ItemCount", this.ksz.size())) != this.ksz.size()) {
            assert (sFPersistence.isReading());
            this.ksz.clear();
            bl7 = true;
        }
        if (sFPersistence.isReading()) {
            this.auht.clear();
            this.ksz.clear();
        }
        if (!(jcr2 = (jcr)sFPersistence.persist("AutoEquipConfig", this.atkf, jcr.atjn)).equals(this.atkf)) {
            assert (sFPersistence.isReading());
            this.atkf = jcr2;
            bl7 = true;
        }
        for (int i = 0; i < n; ++i) {
            SFGuiItemClass sFGuiItemClass = null;
            if (i < this.auht.size()) {
                sFGuiItemClass = sFPersistence.isReading() ? null : (SFGuiItemClass)this.auht.get(i);
            }
            sFGuiItemClass = (SFGuiItemClass)sFPersistence.persist("ClassOfItem" + (i + 1), sFGuiItemClass, SFGuiItemClass.aoce);
            if (!sFPersistence.isReading()) continue;
            this.auht.add(sFGuiItemClass);
            this.ksz.add(null);
        }
        if (sFPersistence.isReading()) {
            this.oqc();
        }
        return bl7;
    }

    public boolean oqf() {
        return this.atkf != null && this.atkf.nsx();
    }

    public boolean aaa(jct jct2) {
        boolean bl = false;
        hrv hrv2 = this.nym();
        hsc hsc2 = this.atkf.adu(jct2.nsz());
        if (!(hsc2 == null || hrv2 != null && hrv2.mif().getGUID().equals(hsc2.mkj().getGUID()))) {
            bl = this.aax(hsc2);
        }
        return this.aab(jct2) || bl;
    }

    private boolean aay(hrv hrv2) {
        if (hrv2 == null || !hrv2.mhw()) {
            return false;
        }
        hry hry2 = (hry)hrv2.aobs;
        return hry2.mjg() || hry2.mjh();
    }

    private boolean aab(jct jct2) {
        if (!this.oqb() && !this.aay(this.nym())) {
            return false;
        }
        List list = jct2.ntb();
        if (list.size() == 0) {
            return false;
        }
        list = SFItemListSortAndFilterFactory.ntj().adv(list);
        hsc hsc2 = (hsc)list.get(0);
        hrv hrv2 = this.aac(jct2);
        if (hsc2 == null) {
            return false;
        }
        if (hrv2 == null || !hrv2.mif().getGUID().equals(hsc2.mkj().getGUID())) {
            return this.aax(hsc2);
        }
        return false;
    }

    private hrv aac(jct jct2) {
        if (this.ksz.size() == 0) {
            return null;
        }
        hrv hrv2 = (hrv)this.ksz.get(0);
        if (hrv2 != null && ((hry)hrv2.aobs).mjg()) {
            return this.aaa(jct2, hrv2) ? hrv2 : null;
        }
        if (this.oqb() && this.ksz.size() > 1) {
            hrv hrv3 = (hrv)this.ksz.get(1);
            return hrv3 != null && this.aaa(jct2, hrv3) ? hrv3 : null;
        }
        return null;
    }

    private boolean aaa(jct jct2, hrv hrv2) {
        return jct2.ntb().contains(hrv2);
    }

    private int aaz(hrv hrv2) {
        for (int i = 0; i < this.ksz.size(); ++i) {
            if (this.ksz.get(i) == null || !((hrv)this.ksz.get(i)).aab(hrv2)) continue;
            return i;
        }
        return -1;
    }
}

