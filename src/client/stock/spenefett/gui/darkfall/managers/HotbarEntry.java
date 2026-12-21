// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.managers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.HotbarEntry$CyclingMethod;
import spenefett.gui.darkfall.managers.HotbarEntry$EntryMode;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.IPersistable;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPersistence;

public class HotbarEntry
implements jjn,
lmh,
ndu {
    private static final hhq auho = hhq.akxy;
    public static final int auhp = 30;
    private final jnv auhq;
    public final int auhr;
    public final int auhs;
    private ArrayList auht = new ArrayList();
    private ArrayList ksz = new ArrayList();
    private Map auhu = ner.rzk();
    private int auhv = -1;
    private HotbarEntry$EntryMode auhw = HotbarEntry$EntryMode.NORMAL;
    private HotbarEntry$CyclingMethod auhx = HotbarEntry$CyclingMethod.Cycle;
    private boolean auhy = false;
    private boolean auhz = false;
    private boolean auia = false;
    private boolean auib = false;
    private boolean auic = false;
    private boolean auid = false;
    private boolean auie = false;
    private boolean auif = false;
    private boolean auig = false;
    private int auih = 0;
    private int auii = 0;
    private boolean auij = false;
    private nfo auik = new nfo();
    private nfo auil = new nfo();
    private boolean auim;
    private boolean auin = false;

    public HotbarEntry(jnv jnv2, int n, int n2) {
        this.auhq = jnv2;
        this.auhr = n;
        this.auhs = n2;
    }

    public final void nyk() {
    }

    public final boolean nyl() {
        this.auht.clear();
        this.ksz.clear();
        this.auhu.clear();
        this.auhv = -1;
        this.auhw = HotbarEntry$EntryMode.NORMAL;
        this.auhx = HotbarEntry$CyclingMethod.Cycle;
        this.auhy = false;
        this.auhz = false;
        this.auia = false;
        this.auib = false;
        this.auid = false;
        this.auie = false;
        this.nzj();
        this.nzk();
        return true;
    }

    public final boolean aac(HotbarEntry hotbarEntry) {
        assert (this.auhq == hotbarEntry.auhq);
        ArrayList arrayList = this.auht;
        ArrayList arrayList2 = this.ksz;
        Map map2 = this.auhu;
        this.auht = hotbarEntry.auht;
        this.ksz = hotbarEntry.ksz;
        this.auhu = hotbarEntry.auhu;
        hotbarEntry.ksz = arrayList2;
        hotbarEntry.auht = arrayList;
        hotbarEntry.auhu = map2;
        int n = hotbarEntry.auhv;
        hotbarEntry.auhv = this.auhv;
        this.auhv = n;
        int n2 = this.auih;
        this.auih = hotbarEntry.auih;
        hotbarEntry.auih = n2;
        int n3 = this.auii;
        this.auii = hotbarEntry.auii;
        hotbarEntry.auii = n3;
        boolean bl = this.auid;
        boolean bl2 = this.auhy;
        boolean bl3 = this.auhz;
        boolean bl4 = this.auia;
        boolean bl5 = this.auib;
        boolean bl6 = this.auie;
        boolean bl7 = this.auif;
        boolean bl8 = this.auig;
        this.auid = hotbarEntry.auid;
        this.auhy = hotbarEntry.auhy;
        this.auie = hotbarEntry.auie;
        this.auif = hotbarEntry.auif;
        this.auig = hotbarEntry.auig;
        hotbarEntry.auid = bl;
        hotbarEntry.auhy = bl2;
        hotbarEntry.auhz = bl3;
        hotbarEntry.auia = bl4;
        hotbarEntry.auib = bl5;
        hotbarEntry.auie = bl6;
        hotbarEntry.auif = bl7;
        hotbarEntry.auig = bl8;
        HotbarEntry$EntryMode hotbarEntry$EntryMode = this.auhw;
        HotbarEntry$CyclingMethod hotbarEntry$CyclingMethod = this.auhx;
        this.auhw = hotbarEntry.auhw;
        this.auhx = hotbarEntry.auhx;
        hotbarEntry.auhw = hotbarEntry$EntryMode;
        hotbarEntry.auhx = hotbarEntry$CyclingMethod;
        this.nzj();
        this.nzk();
        return true;
    }

    @Override
    public final hrv nym() {
        if (this.auhv == -1 && this.ksz.size() > 0) {
            return (hrv)this.ksz.get(0);
        }
        if (this.auhv > -1 && this.auhv < this.ksz.size()) {
            return (hrv)this.ksz.get(this.auhv);
        }
        return null;
    }

    @Override
    public final ArrayList nyn() {
        return this.ksz;
    }

    private boolean aac(SFManagerForCharacter sFManagerForCharacter) {
        assert (this.auhw == HotbarEntry$EntryMode.CYCLING);
        int n = this.ksz.size();
        boolean bl = false;
        block0 : switch (this.auhx.ordinal()) {
            case 0: {
                bl = this.aad(sFManagerForCharacter);
                break;
            }
            case 1: {
                for (int i = 0; i < n; ++i) {
                    hrv hrv2 = (hrv)this.ksz.get(i);
                    if (hrv2 == null || !hrv2.mhv() || !hrv2.mic() || hrv2.mhx() || !hrv2.aaa(this.auhq) || hrv2.mhz()) continue;
                    this.auhv = i;
                    bl = true;
                    break block0;
                }
                break;
            }
        }
        if (this.auhx != HotbarEntry$CyclingMethod.Cycle && !bl) {
            bl = this.nyo();
        }
        return bl;
    }

    private boolean abi(hsc hsc2) {
        njq njq2;
        hsa hsa2;
        hsf hsf2;
        if (hsc2.mjz() <= 0) {
            return true;
        }
        return (SFGamelogicInfo.sby().adz(hsc2.aobs.Type, SFResourceConstants.ukq) || SFGamelogicInfo.sby().adz(hsc2.aobs.Type, SFResourceConstants.ukr)) && this.aab(hsf2 = (hsf)this.auhq.aae(hsa2 = hsa.cxo((njq2 = (njq)SFGamelogicInfo.sbz().brf("s_Eat")).getType())));
    }

    private boolean nyo() {
        boolean bl = true;
        int n = this.auhv;
        int n2 = this.ksz.size();
        double d = Double.POSITIVE_INFINITY;
        double d2 = SFGuiManagerDarkfall.aoff.bcal.ryj();
        for (int i = 0; i < n2; ++i) {
            hrv hrv2 = (hrv)this.ksz.get(i);
            if (hrv2 == null) continue;
            if (hrv2.mhw()) {
                if (!hrv2.mht() || !hrv2.mic()) continue;
                this.auhv = i;
                break;
            }
            hsf hsf2 = (hsf)hrv2;
            if (!hrv2.aaa(this.auhq)) continue;
            if (!hrv2.mhx()) {
                this.auhv = i;
                break;
            }
            double d3 = hsf2.mkt();
            if (!(d3 < d)) continue;
            d = d3;
            this.auhv = i;
        }
        if (this.auhv == n) {
            bl = false;
        }
        return bl;
    }

    private boolean aad(SFManagerForCharacter sFManagerForCharacter) {
        int n = this.ksz.size();
        int n2 = 0;
        do {
            hrv hrv2;
            ++this.auhv;
            if (this.auhv == n) {
                this.auhv = 0;
            }
            if ((hrv2 = (hrv)this.ksz.get(this.auhv)) == null || !hrv2.mic() || !hrv2.aaa(this.auhq)) continue;
            return true;
        } while (++n2 < n);
        return false;
    }

    private void aae(SFManagerForCharacter sFManagerForCharacter) {
        this.aaa(this.nym(), sFManagerForCharacter);
    }

    private boolean aab(hsc hsc2, int n, int n2) {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes;
        if (hsc2 == null || !hsc2.mkg()) {
            return false;
        }
        jqw jqw2 = SFGuiManagerDarkfall.aoff.mkz().mfz().aogh;
        if (jqw2 == null) {
            return false;
        }
        SFGuiItemClass sFGuiItemClass = jqw2.agj(n2, n);
        if (sFGuiItemClass == null || hsc2.aobs.aac(sFGuiItemClass)) {
            return false;
        }
        if (!jqw2.ahi(n, n2)) {
            return false;
        }
        hsc hsc3 = (hsc)jqw2.afw(n2, n).nym();
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes2 = SFInventoryConstants$WeaponTypes.getWeaponType(hsc2.mkj().getResourceType());
        if (sFInventoryConstants$WeaponTypes2.equals(sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(hsc3.mkj().getResourceType()))) {
            jqw2.aaa(n, n2, true, this.auhr, this.auhs, true);
            return true;
        }
        return false;
    }

    private void aaa(hrv hrv2, SFManagerForCharacter sFManagerForCharacter) {
        if (hrv2 != null && hrv2.mht()) {
            boolean bl = false;
            if (!sFManagerForCharacter.obv().equals("")) {
                bl = true;
            }
            hsc hsc2 = sFManagerForCharacter.oeo();
            if (hrv2.mic()) {
                if (hrv2 instanceof hsf ? this.nyp() && this.auig && (hsc2 == null || !hsc2.mkg() || !this.aad(hsc2, bl)) && this.aab(hsc2, this.auih, this.auii) : this.auij) {
                    return;
                }
                this.aab(true, hrv2);
                if (hrv2 instanceof hsc) {
                    hsc hsc3 = (hsc)hrv2;
                    hry hry2 = hsc3.mjw();
                    if (bl && (this.auib || this.auia) && !hry2.mjh() && !hry2.mjg()) {
                        return;
                    }
                }
                sFManagerForCharacter.aav(hrv2);
                this.aaa(sFManagerForCharacter, hrv2);
                this.aan(hrv2);
            } else if (hrv2 instanceof hsf && this.nyp()) {
                jqw jqw2 = SFGuiManagerDarkfall.aoff.mkz().mfz().aogh;
                if (jqw2 == null) {
                    return;
                }
                jrc jrc2 = (jrc)jqw2.afw(this.auii, this.auih);
                if (hsc2 != null && !hsc2.mkg()) {
                    return;
                }
                if (hsc2 != null && this.aad(hsc2, bl)) {
                    return;
                }
                SFGuiItemClass sFGuiItemClass = jrc2.oqe();
                if (sFGuiItemClass == null) {
                    return;
                }
                jqw2.aaa(this.auih, this.auii, true, this.auhr, this.auhs, false);
            }
        }
        this.aab(true, hrv2);
    }

    private boolean nyp() {
        return !this.auij && this.auif && this.auih > -1 && this.auii > -1;
    }

    private boolean aad(hsc hsc2, boolean bl) {
        return hsc2.mjw() != null && hsc2.mjw().mjh() && bl && (this.auib || this.auia);
    }

    private boolean aab(hrv hrv2, SFManagerForCharacter sFManagerForCharacter) {
        int n = hrv2.aobs.Type;
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugx) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.ulo)) {
            for (hrv hrv3 : sFManagerForCharacter.aums.mmo()) {
                if (hrv3.aobs.Type != n) continue;
                return true;
            }
        }
        return false;
    }

    public void aaa(SFManagerForCharacter sFManagerForCharacter, hrv hrv2) {
        if (hrv2 instanceof hsf && this.auhy) {
            if (!this.auid) {
                sFManagerForCharacter.ocm();
                sFManagerForCharacter.ocn();
            } else if (this.auie) {
                sFManagerForCharacter.ocm();
            }
        }
    }

    public void nyq() {
        if (this.auin && this.auhz && this.auhq.oeo() != null) {
            this.auhq.bef(true);
        }
    }

    private void aab(boolean bl, hrv hrv2) {
        if (this.auhz) {
            hry hry2;
            hsc hsc2;
            this.auin = bl;
            if (!bl) {
                this.auhq.bef(false);
            }
            if (hrv2 != null && hrv2 instanceof hsc) {
                hry hry3 = (hry)hrv2.aobs;
                if (!hry3.mjf() && !hry3.mjg()) {
                    this.auin = false;
                    this.auhq.bef(false);
                    return;
                }
                hsc hsc3 = (hsc)hrv2;
                if (hsc3.mke()) {
                    this.auhq.bef(true);
                } else {
                    this.auhq.bef(false);
                }
            } else if (hrv2 instanceof hsf && (hsc2 = this.auhq.oeo()) != null && hsc2.mkg() && (hry2 = (hry)hsc2.aobs).mjf()) {
                this.auhq.bef(true);
            }
        }
    }

    private void bdu(boolean bl) {
        if (this.auia) {
            this.auhq.aar(bl, this.auic);
        }
    }

    private void bdv(boolean bl) {
        if (this.auib) {
            this.auhq.aas(bl, this.auic);
        }
    }

    private void aan(hrv hrv2) {
        int n;
        if (hrv2 instanceof hsc && (n = this.nzc()) > -1 && n < jnv.avca.W) {
            this.auhq.avcm.eag(n);
        }
    }

    public void aaf(SFManagerForCharacter sFManagerForCharacter) {
        hrv hrv2 = this.nym();
        if (this.auhy && this.auid) {
            if (this.auie) {
                sFManagerForCharacter.ocn();
            } else if (hrv2 != null && hrv2 instanceof hsf && hrv2.mht() && hrv2.mic()) {
                sFManagerForCharacter.ocm();
                sFManagerForCharacter.ocn();
            }
        }
    }

    public final ndi nyr() {
        return this.auik;
    }

    public final ndi nys() {
        return this.auil;
    }

    public boolean aab(hsf hsf2) {
        double d = SFGuiManagerDarkfall.aoff.bcal.ryj();
        double d2 = hsf2.mks();
        double d3 = hsf2.mkt();
        return d >= d2 && d <= d3;
    }

    private boolean aac(hsf hsf2) {
        axn[] axnArray;
        if (hsf2 == null) {
            return false;
        }
        dhf dhf2 = hsf2.mkl();
        if (dhf2 == null || !(dhf2 instanceof SFActiveSkill)) {
            return false;
        }
        for (axn axn2 : axnArray = ((SFActiveSkill)dhf2).ilz()) {
            aym aym2;
            int n;
            if (!(axn2 instanceof aym) || (n = (aym2 = (aym)axn2).cgd()) == SFResourceConstants.ujp || n == SFResourceConstants.uge || this.auhq.cye(aym2.cgd()) >= aym2.cgh()) continue;
            return false;
        }
        return true;
    }

    public boolean nyt() {
        return this.auim;
    }

    public boolean aaa(SFManagerForCharacter sFManagerForCharacter, boolean bl, boolean bl2) {
        this.auij = bl2;
        this.auim = bl;
        boolean bl3 = false;
        this.bdu(bl);
        this.bdv(bl);
        if (!this.auim) {
            this.aaf(sFManagerForCharacter);
            this.aab(false, null);
            return false;
        }
        switch (this.auhw.ordinal()) {
            case 0: {
                break;
            }
            case 1: {
                bl3 = this.aac(sFManagerForCharacter);
                break;
            }
            case 2: {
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
        }
        this.aae(sFManagerForCharacter);
        if (bl3) {
            this.auik.say();
        }
        return bl3;
    }

    private boolean aad(hsf hsf2) {
        dhf dhf2 = hsf2.mkl();
        if (dhf2 != null && dhf2 instanceof SFActiveSkill) {
            SFActiveSkill$SkillStates sFActiveSkill$SkillStates = ((SFActiveSkill)dhf2).ilr();
            return sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.AWAITING_CHARGINGTIMER_TIMEOUT || sFActiveSkill$SkillStates == SFActiveSkill$SkillStates.POST_ATTACK;
        }
        return false;
    }

    public HotbarEntry$CyclingMethod nyu() {
        return this.auhx;
    }

    public void aaa(HotbarEntry$CyclingMethod hotbarEntry$CyclingMethod) {
        this.auhx = hotbarEntry$CyclingMethod;
        this.nzk();
    }

    public boolean nyv() {
        return this.auhy;
    }

    public void bdw(boolean bl) {
        this.auhy = bl;
        this.nzk();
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

    public void beb(boolean bl) {
        this.auid = bl;
        this.nzk();
    }

    public boolean nza() {
        return this.auid;
    }

    public void bec(boolean bl) {
        this.auie = bl;
        this.nzk();
    }

    public boolean nzb() {
        return this.auie;
    }

    public final boolean agz(int n, int n2) {
        if (n < 0 || n >= this.ksz.size()) {
            return false;
        }
        if (n2 == -1 && this.auhu.containsKey(n)) {
            this.auhu.remove(n);
            this.nzk();
            return true;
        }
        if (this.auhu.containsKey(n) && (Integer)this.auhu.get(n) == n2) {
            return true;
        }
        if (n2 < 0 || n2 >= jnv.avca.W) {
            return false;
        }
        this.auhu.put(n, n2);
        this.nzk();
        return true;
    }

    public int dbt(int n) {
        int n2 = n == -1 && this.ksz.size() > 0 ? 0 : n;
        Integer n3 = (Integer)this.auhu.get(n2);
        return n3 == null ? -1 : n3;
    }

    public int nzc() {
        return this.dbt(this.auhv);
    }

    public boolean nzd() {
        return this.auif;
    }

    public void bed(boolean bl) {
        this.auif = bl;
    }

    public boolean nze() {
        return this.auig;
    }

    public void bee(boolean bl) {
        this.auig = bl;
    }

    public int nzf() {
        return this.auih;
    }

    public void dbu(int n) {
        this.auih = n;
    }

    public int nzg() {
        return this.auii;
    }

    public void dbv(int n) {
        this.auii = n;
    }

    public void dbw(int n) {
        int n2;
        if (n > -1 && n < this.ksz.size()) {
            this.ksz.remove(n);
            this.auht.remove(n);
            if (this.auhu.containsKey(n)) {
                this.auhu.remove(n);
            }
            for (n2 = n; n2 < this.ksz.size(); ++n2) {
                Integer n3 = (Integer)this.auhu.get(n2 + 1);
                if (n3 == null) continue;
                this.auhu.put(n2, n3);
                this.auhu.remove(n2 + 1);
            }
        }
        n2 = this.ksz.size();
        this.auhv = -1;
        if (n2 == 0) {
            this.auhq.afu(this.auhr, this.auhs);
        } else if (n2 == 1) {
            this.auhw = HotbarEntry$EntryMode.NORMAL;
            this.auhq.mtu();
        } else if (n2 == 2 && this.nzm()) {
            this.nzh();
        }
        this.nzj();
        this.nzk();
        this.auhq.mtu();
    }

    private void nzh() {
        this.auhw = HotbarEntry$EntryMode.HANDER_SHIELD;
        hrv hrv2 = (hrv)this.ksz.get(0);
        if (((hry)hrv2.aobs).mjg()) {
            hrv hrv3 = (hrv)this.ksz.get(1);
            this.ksz.clear();
            this.ksz.add(hrv3);
            this.ksz.add(hrv2);
            this.auht.clear();
            this.auht.add(hrv3.aobs);
            this.auht.add(hrv2.aobs);
        }
        this.auhq.mtu();
    }

    public int nzi() {
        return this.auhv;
    }

    public void dbx(int n) {
        this.auhv = n;
    }

    public final boolean aao(hrv hrv2) {
        if (hrv2 == null) {
            return false;
        }
        if (this.auhv < 0) {
            this.aaq(hrv2);
        } else {
            this.ksz.set(this.auhv, hrv2);
            this.auht.set(this.auhv, hrv2.aobs);
            if (this.auhu.containsKey(this.auhv)) {
                this.auhu.remove(this.auhv);
            }
        }
        this.nzj();
        this.nzk();
        return true;
    }

    private void nzj() {
        this.auil.say();
    }

    private void nzk() {
        this.auhq.ojt();
    }

    private boolean aap(hrv hrv2) {
        return !this.aar(hrv2) && !this.nzl();
    }

    public final void aaa(int n, hrv hrv2) {
        if (this.aap(hrv2)) {
            if (n == this.ksz.size()) {
                this.aaq(hrv2);
            } else if (n > -1 && n < this.ksz.size() + 1) {
                this.ksz.set(n, hrv2);
                this.auht.set(n, hrv2.aobs);
                if (this.auhu.containsKey(n)) {
                    this.auhu.remove(n);
                }
                this.auhv = -1;
            }
        }
        this.nzj();
        this.nzk();
        this.auhq.mtu();
    }

    public void aha(int n, int n2) {
        int n3 = this.ksz.size();
        if (n > -1 && n < n3 && n2 > -1 && n2 < n3) {
            hrv hrv2 = (hrv)this.ksz.get(n2);
            hrv hrv3 = this.ksz.set(n, hrv2);
            this.ksz.set(n2, hrv3);
            SFGuiItemClass sFGuiItemClass = (SFGuiItemClass)this.auht.get(n2);
            SFGuiItemClass sFGuiItemClass2 = this.auht.set(n, sFGuiItemClass);
            this.auht.set(n2, sFGuiItemClass2);
            Integer n4 = (Integer)this.auhu.get(n);
            Integer n5 = (Integer)this.auhu.get(n2);
            if (n4 != null && n5 != null) {
                this.auhu.remove(n);
                this.auhu.remove(n2);
                this.auhu.put(n2, n4);
                this.auhu.put(n, n5);
            } else {
                if (n4 != null) {
                    this.auhu.remove(n);
                    this.auhu.put(n2, n4);
                }
                if (n5 != null) {
                    this.auhu.remove(n2);
                    this.auhu.put(n, n5);
                }
            }
        }
        this.nzk();
    }

    private boolean nzl() {
        boolean bl = this.auhw == HotbarEntry$EntryMode.HANDER_SHIELD;
        return bl || this.ksz.size() >= 30;
    }

    public boolean nzm() {
        if (this.ksz.size() < 2) {
            return false;
        }
        assert (this.ksz.size() == 2);
        hrv hrv2 = (hrv)this.ksz.get(0);
        hrv hrv3 = (hrv)this.ksz.get(1);
        if (!hrv2.mhw() || !hrv3.mhw()) {
            return false;
        }
        hry hry2 = (hry)hrv2.aobs;
        hry hry3 = (hry)hrv3.aobs;
        return hry2.mjh() && hry3.mjg() || hry2.mjg() && hry3.mjh();
    }

    public boolean aad(ArrayList arrayList) {
        int n;
        boolean bl = false;
        int n2 = this.auht.size();
        int n3 = this.ksz.size();
        assert (n2 == n3);
        for (n = 0; n < n3; ++n) {
            hrv hrv2 = (hrv)this.ksz.get(n);
            if (hrv2 == null || this.auhq.aaw(hrv2)) continue;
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
        if (bl) {
            this.nzj();
        }
        return bl;
    }

    private void aaq(hrv hrv2) {
        if (this.ksz.size() == 0) {
            this.ksz.add(hrv2);
            this.auht.add(hrv2.aobs);
            return;
        }
        if (this.aap(hrv2)) {
            this.ksz.add(hrv2);
            this.auht.add(hrv2.aobs);
            this.auhw = this.ksz.size() == 1 ? HotbarEntry$EntryMode.NORMAL : HotbarEntry$EntryMode.CYCLING;
        }
        int n = this.ksz.size();
        this.auhv = -1;
    }

    private boolean aar(hrv hrv2) {
        return this.aat(hrv2);
    }

    private boolean nzn() {
        return this.auhw == HotbarEntry$EntryMode.HANDER_SHIELD;
    }

    public final boolean aas(hrv hrv2) {
        hrv hrv3;
        if (hrv2 == null) {
            return false;
        }
        if (hrv2.aobs instanceof hry && this.ksz.size() == 1 && (hrv3 = this.nym()) != null && hrv3.aobs instanceof hry) {
            hry hry2 = (hry)hrv3.aobs;
            hry hry3 = (hry)hrv2.aobs;
            if (hry2.mjg() && hry3.mjh()) {
                return true;
            }
            if (hry2.mjh() && hry3.mjg()) {
                return true;
            }
        }
        return false;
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
                    this.auhw = HotbarEntry$EntryMode.HANDER_SHIELD;
                    return true;
                }
            } else if (hry3.mjg() && hry4.mjh()) {
                hrv hrv4 = (hrv)this.ksz.get(0);
                this.ksz.set(0, hrv2);
                this.ksz.add(hrv4);
                this.auht.set(0, hry4);
                this.auht.add(hry3);
                this.auhw = HotbarEntry$EntryMode.HANDER_SHIELD;
                return true;
            }
        }
        return false;
    }

    @Override
    public ArrayList nzo() {
        return this.auht;
    }

    public final SFGuiItemClass nzp() {
        if (this.auhv == -1 && this.auht.size() > 0) {
            return (SFGuiItemClass)this.auht.get(0);
        }
        if (this.auhv > -1 && this.auhv < this.auht.size()) {
            return (SFGuiItemClass)this.auht.get(this.auhv);
        }
        return null;
    }

    public final List nzq() {
        if (this.auhv > -1 && this.auhv < this.ksz.size()) {
            return ((hrv)this.ksz.get(this.auhv)).fof();
        }
        return null;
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
        this.auim = bl;
        assert (nfe.ahn(lml2));
        this.auhq.aaf(this.auhs, this.auhr, bl);
    }

    @Override
    public final boolean persistentPersist(SFPersistence sFPersistence) {
        Object object;
        int n;
        int n2;
        int n3;
        int n4;
        boolean bl;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        int n5;
        int n6;
        boolean bl5;
        boolean bl6;
        boolean bl7;
        boolean bl8;
        boolean bl9;
        HotbarEntry$CyclingMethod hotbarEntry$CyclingMethod;
        boolean bl10 = false;
        HotbarEntry$EntryMode hotbarEntry$EntryMode = (HotbarEntry$EntryMode)sFPersistence.persist("Mode", this.auhw);
        if (hotbarEntry$EntryMode != this.auhw) {
            assert (sFPersistence.isReading());
            this.auhw = hotbarEntry$EntryMode;
            bl10 = true;
        }
        if ((hotbarEntry$CyclingMethod = (HotbarEntry$CyclingMethod)sFPersistence.persist("CyclingMode", this.auhx)) != this.auhx) {
            assert (sFPersistence.isReading());
            this.auhx = hotbarEntry$CyclingMethod;
            bl10 = true;
        }
        if ((bl9 = sFPersistence.persist("AutoCast", this.auhy)) != this.auhy) {
            assert (sFPersistence.isReading());
            this.auhy = bl9;
            bl10 = true;
        }
        if ((bl8 = sFPersistence.persist("AutoParry", this.auhz)) != this.auhz) {
            assert (sFPersistence.isReading());
            this.auhz = bl8;
            bl10 = true;
        }
        if ((bl7 = sFPersistence.persist("MountLeanLeft", this.auia)) != this.auia) {
            assert (sFPersistence.isReading());
            this.auia = bl7;
            bl10 = true;
        }
        if ((bl6 = sFPersistence.persist("TriggerWeaponBarEntry", this.auif)) != this.auif) {
            assert (sFPersistence.isReading());
            this.auif = bl6;
            bl10 = true;
        }
        if ((bl5 = sFPersistence.persist("ForceTriggerWeaponBarEntry", this.auig)) != this.auig) {
            assert (sFPersistence.isReading());
            this.auig = bl5;
            bl10 = true;
        }
        if ((n6 = sFPersistence.persist("TriggerWeaponBarEntryColumn", this.auih)) != this.auih) {
            assert (sFPersistence.isReading());
            this.auih = n6;
            bl10 = true;
        }
        if ((n5 = sFPersistence.persist("TriggerWeaponBarEntryRow", this.auii)) != this.auii) {
            assert (sFPersistence.isReading());
            this.auii = n5;
            bl10 = true;
        }
        if ((bl4 = sFPersistence.persist("MountLeanRight", this.auib)) != this.auib) {
            assert (sFPersistence.isReading());
            this.auib = bl4;
            bl10 = true;
        }
        if ((bl3 = sFPersistence.persist("MountAutoSwing", this.auic)) != this.auic) {
            assert (sFPersistence.isReading());
            this.auic = bl3;
            bl10 = true;
        }
        if ((bl2 = sFPersistence.persist("TriggerOnRelease", this.auid)) != this.auid) {
            assert (sFPersistence.isReading());
            this.auid = bl2;
            bl10 = true;
        }
        if ((bl = sFPersistence.persist("ChargeOnPress", this.auie)) != this.auie) {
            assert (sFPersistence.isReading());
            this.auie = bl;
            bl10 = true;
        }
        if ((n4 = sFPersistence.persist("ItemCount", this.ksz.size())) != this.ksz.size()) {
            assert (sFPersistence.isReading());
            this.ksz.clear();
            bl10 = true;
        }
        if ((n3 = sFPersistence.persist("CurrentIndex", this.auhv)) != this.auhv) {
            assert (sFPersistence.isReading());
            assert (this.auhv < n4);
            this.auhv = n3;
            bl10 = true;
        }
        if (sFPersistence.isReading()) {
            this.auht.clear();
            this.ksz.clear();
        }
        if ((n2 = sFPersistence.persist("ColumnSwitchCount", this.auhu.size())) != this.auhu.size()) {
            assert (sFPersistence.isReading());
            bl10 = true;
            for (n = 0; n < n2; ++n) {
                object = this.aaa(sFPersistence.newScope("ColumnSwitch" + (n + 1)), (Map.Entry)null);
                this.auhu.put((Integer)((nhz)object).bszv, (Integer)((nhz)object).bszw);
            }
        } else {
            assert (sFPersistence.isWriting());
            n = 0;
            for (Map.Entry entry : this.auhu.entrySet()) {
                if ((Integer)entry.getKey() < 0) {
                    this.auhu.remove(entry.getKey());
                    continue;
                }
                this.aaa(sFPersistence.newScope("ColumnSwitch" + (n + 1)), entry);
                ++n;
            }
            assert (n == n2);
        }
        for (n = 0; n < n4; ++n) {
            object = null;
            if (n < this.auht.size()) {
                object = sFPersistence.isReading() ? null : (SFGuiItemClass)this.auht.get(n);
            }
            object = (SFGuiItemClass)sFPersistence.persist("ClassOfItem" + (n + 1), (IPersistable)object, SFGuiItemClass.aoce);
            if (!sFPersistence.isReading()) continue;
            this.auht.add(object);
            this.ksz.add(null);
        }
        return bl10;
    }

    private nhz aaa(SFPersistence sFPersistence, Map.Entry entry) {
        int n = entry == null ? -1 : (Integer)entry.getKey();
        int n2 = entry == null ? -1 : (Integer)entry.getValue();
        n = sFPersistence.persist("Index", n);
        n2 = sFPersistence.persist("Column", n2);
        assert (n != -1);
        assert (n2 != -1);
        return new nhz(n, n2);
    }

    private afm aaa(SFPersistence sFPersistence, afm afm2) {
        int n = afm2 == null ? 0 : afm2.getType();
        n = sFPersistence.persist("type", n);
        if (sFPersistence.isReading()) {
            int n2 = SFAttributeTypes.adw(n);
            switch (n2) {
                case 0: {
                    afm2 = new afs();
                    break;
                }
                case 2: {
                    afm2 = new afu();
                    break;
                }
                case 3: {
                    afm2 = new afx();
                    break;
                }
                default: {
                    afm2 = new afu();
                    assert (false);
                    break;
                }
            }
            afm2.setType(n);
        } else assert (afm2 != null);
        Object object = afm2.anl();
        object = sFPersistence.persistObject("value", object);
        afm2.aae(object);
        return afm2;
    }
}

