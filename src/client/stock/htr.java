// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFRuneBookPositions;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.IObserverForItems$Type;
import spenefett.gui.darkfall.SFGuiManagerDarkfall$OBSERVER_SOURCE;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class htr {
    protected static hhq akvo = hhq.akxy;
    protected final njj aolj;
    protected final jon aolk;
    private final nfo aoll = new nfo();
    private final nfo aolm = new nfo();
    private final nfo aoln = new nfo();
    private final nfo aolo = new nfo();
    private final nfo aolp = new nfo();
    private final hos aolq = new hos();
    private final nfo aolr = new nfo();
    private final nfo aols = new nfo();
    private final nfo aolt = new nfo();
    protected final Set aolu = new HashSet();
    protected final Set aolv = new HashSet();
    public final String aolw;
    public final hua aolx;
    public final hsc aoly;
    public final hsc aolz;
    public final SFInventoryConstants$InventoryType aoma;
    public final boolean aomb;
    private final nlg aomc;
    public final boolean aomd;
    public final ndk aome = new hts(this);
    public final ndk aomf = new htt(this);
    public final ndk aomg = new htu(this);
    public final ndk aomh = new htv(this);
    boolean amkw;
    private boolean aomi;
    private float aomj;
    private float aomk;
    private int aiho;
    hrv aoml;
    private boolean aomm;
    public htx aomn;
    private hty aomo;
    private nlg aoen;
    private Set aomp = new HashSet();

    public htr(String string, njj njj2, jon jon2, hua hua2, hsc hsc2, hsc hsc3, SFInventoryConstants$InventoryType sFInventoryConstants$InventoryType, nlg nlg2, boolean bl) {
        this.aolw = string;
        this.aolj = njj2;
        this.aolk = jon2;
        this.aolx = hua2 == null ? (hua)this : hua2;
        this.aoly = hsc2;
        this.aolz = hsc3;
        this.aoma = sFInventoryConstants$InventoryType;
        this.aomc = nlg2;
        this.aomb = bl;
        this.aomd = this.aoma != SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_ENCHANTMENT && this.aoma != SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_RESEARCH;
        this.amkw = true;
        this.bbf(true);
        this.mnf();
    }

    public final boolean mlp() {
        return this.amkw;
    }

    public final void mlq() {
        assert (this.amkw);
        this.lxh();
        assert (!this.amkw);
    }

    public final huf mlr() {
        assert (this.amkw);
        switch (this.aoma) {
            case INVENTORY_CLAN_VAULT: {
                return huh.aooq;
            }
            case INVENTORY_CLAN_VAULT2: {
                return huh.aoor;
            }
            case INVENTORY_CLAN_VAULT3: {
                return huh.aoos;
            }
            case INVENTORY_CLAN_VAULT4: {
                return huh.aoot;
            }
            case INVENTORY_CLAN_VAULT5: {
                return huh.aoou;
            }
            case INVENTORY_LOOT_MONSTER: {
                return huh.aoov;
            }
            case INVENTORY_LOOT_PLAYER: {
                return huh.aoow;
            }
            case INVENTORY_LOOT_DROPPED_ITEM: {
                return huh.aoox;
            }
        }
        return this.aoly.mib();
    }

    public final nlg mls() {
        return this.aoen;
    }

    public final void mlt() {
        this.aomn = new htx(this);
    }

    public final boolean mlu() {
        switch (this.aolx.aoma) {
            case INVENTORY_BACKPACK: {
                switch (this.aoma) {
                    case INVENTORY_BACKPACK: {
                        return true;
                    }
                    case INVENTORY_CONTAINER_GENERIC: {
                        return false;
                    }
                }
                break;
            }
        }
        return false;
    }

    public final boolean mlv() {
        switch (this.aolx.aoma) {
            case INVENTORY_BANK: 
            case INVENTORY_BANK_EXTENSION: {
                return true;
            }
        }
        return false;
    }

    public final boolean mlw() {
        switch (this.aolx.aoma) {
            case INVENTORY_BANK: {
                return true;
            }
            case INVENTORY_BANK_EXTENSION: {
                return true;
            }
            case INVENTORY_CLAN_VAULT: {
                return true;
            }
            case INVENTORY_CLAN_VAULT2: {
                return true;
            }
            case INVENTORY_CLAN_VAULT3: {
                return true;
            }
            case INVENTORY_CLAN_VAULT4: {
                return true;
            }
            case INVENTORY_CLAN_VAULT5: {
                return true;
            }
            case INVENTORY_PLAYER_HOUSE_BANK: {
                return true;
            }
            case INVENTORY_TRADING_OWN: {
                return true;
            }
            case INVENTORY_PLAYER_PERSONAL_STRONG_BOX: {
                return false;
            }
            case INVENTORY_PLAYER_PARTY_STRONG_BOX: {
                return false;
            }
            case INVENTORY_PLAYER_CLAN_STRONG_BOX: {
                return false;
            }
            case INVENTORY_PLAYER_SHIP_STRONG_BOX: {
                return false;
            }
            case INVENTORY_PLAYER_SHIP_CLAN_STRONG_BOX: {
                return false;
            }
            case INVENTORY_SHIP_FLOATING_STRONG_BOX: {
                return false;
            }
            case INVENTORY_BACKPACK: {
                switch (this.aoma) {
                    case INVENTORY_BACKPACK: {
                        return true;
                    }
                    case INVENTORY_CONTAINER_GENERIC: {
                        return true;
                    }
                }
                break;
            }
        }
        return false;
    }

    public final ndi mlx() {
        assert (this.amkw);
        return this.aoll;
    }

    public final ndi mly() {
        assert (this.amkw);
        return this.aolm;
    }

    public final ndi mlz() {
        assert (this.amkw);
        return this.aoln;
    }

    public final ndi mma() {
        assert (this.amkw);
        return this.aolo;
    }

    public nfo mmb() {
        return this.aolp;
    }

    public final ndi mmc() {
        assert (this.amkw);
        return this.aolq;
    }

    public final ndi mmd() {
        assert (this.amkw);
        return this.aolr;
    }

    public final ndi mme() {
        assert (this.amkw);
        return this.aols;
    }

    public final ndi mmf() {
        return this.aolt;
    }

    public final boolean mmg() {
        assert (this.amkw);
        return this.aoml != null;
    }

    public final void mmh() {
        this.aomi = true;
        this.mmi();
    }

    public final void mmi() {
        assert (this.amkw);
        assert (this.aoml == null);
        this.aolj.btqb.aah(fvo.aad(this.aolj.btqa, this.aolx.aoly.aobr, this.aoly.aobr));
    }

    public final void acc(int[] nArray) {
        for (int n : nArray) {
            this.aomp.add(n);
        }
    }

    public final void mmj() {
        if (this.aomp.isEmpty()) {
            return;
        }
        int[] nArray = new int[this.aomp.size()];
        int n = 0;
        for (Integer n2 : this.aomp) {
            nArray[n++] = n2;
        }
        fvp fvp2 = (fvp)this.aolj.btqa.atl(8015);
        fvp2.bfa(this.aolx.aoly.aobr);
        fvp2.aihq = nArray;
        fvp2.ewp = this.aoly.aobr;
        this.aolj.btqb.aah(fvp2);
    }

    public final void mmk() {
        if (!this.amkw) {
            return;
        }
        if (this.aoml == null) {
            return;
        }
        this.aolj.btqb.aah(guf.aar(this.aolj.btqa, this.aoml.aobr));
        if (this.aomo == null) {
            this.aomo = new hty(this);
            double d = 2.0;
            this.aomo.dbh = this.aolk.avfo.ryj() + d;
            this.aomo.aona = this.aolk.avfo.ryl() + (int)(d * 10.0);
            this.aolk.avfo.rym().aaa(true, this.aomh);
        }
    }

    public final void mml() {
        assert (this.amkw);
        if (this.aoml == null) {
            return;
        }
        this.aolj.btqb.aah(fvm.aao(this.aolj.btqa, this.aoml.aobr));
    }

    public final void aad(hsc hsc2) {
        assert (this.amkw);
        assert (hsc2 != null);
        boolean bl = this.aoml != null;
        this.aoml = hsc2;
        if (bl) {
            if (this.aomo != null) {
                this.mnd();
            }
            this.aolm.say();
        } else {
            nle.aaa(true, this.aolj, this.aoml.aobr, 1, SFGuiManagerDarkfall$OBSERVER_SOURCE.INVENTORY_UPDATE.ordinal());
            this.aolj.btqb.aah(fvm.aao(this.aolj.btqa, this.aoml.aobr));
            this.aomm = false;
        }
    }

    public final SFGUID mmm() {
        return this.aoml != null ? this.aoml.aobr : null;
    }

    public final void mmn() {
        if (!this.amkw) {
            return;
        }
        assert (this.aoml != null);
        this.aolj.btqb.aah(geu.aag(this.aolj.btqa, this.aoml.aobr, 1));
        this.aoml = null;
        this.aomm = false;
        if (this.aomo != null) {
            this.mnd();
        }
        this.aoln.say();
    }

    public final void aat(Collection collection) {
        Iterator iterator = this.aolv.iterator();
        while (iterator.hasNext()) {
            hsc hsc2 = (hsc)iterator.next();
            if (!collection.contains(hsc2)) {
                iterator.remove();
                continue;
            }
            collection.remove(hsc2);
        }
        for (hsc hsc2 : collection) {
            this.aolv.add(hsc2);
        }
        this.mmy();
    }

    public final void aau(Collection collection) {
        this.aaa(collection, this.aomj, this.aomk, this.aiho);
    }

    public final void aaa(Collection collection, float f, float f2, int n) {
        if (this.aomm) {
            // empty if block
        }
        assert (this.amkw);
        if (f != this.aomj) {
            this.aomj = f;
        }
        if (f2 != this.aomk) {
            this.aomk = f2;
        }
        this.aiho = n;
        boolean bl = !this.aomm;
        boolean bl2 = false;
        Iterator iterator = this.aolu.iterator();
        while (iterator.hasNext()) {
            hrv hrv2 = (hrv)iterator.next();
            if (!collection.contains(hrv2)) {
                iterator.remove();
                assert (!this.aolu.contains(hrv2));
                this.aah(hrv2);
                bl2 = true;
                continue;
            }
            boolean bl3 = collection.remove(hrv2);
            assert (bl3);
        }
        for (hrv hrv2 : collection) {
            assert (!this.aolu.contains(hrv2));
            this.aolu.add(hrv2);
            this.aag(hrv2);
            bl2 = true;
        }
        this.mmx();
        if (!this.aomm && this.aoml != null) {
            this.aomm = true;
            if (this.aomi) {
                this.aomi = false;
            } else {
                this.aoll.say();
            }
        }
        if (bl2 || bl) {
            this.mmj();
        }
        if (bl2 && this.aolx != this) {
            this.aolx.mmj();
        }
    }

    public final boolean aad(hrv hrv2) {
        assert (this.amkw);
        return this.aolu.contains(hrv2);
    }

    public final Collection mmo() {
        assert (this.amkw);
        return this.mmz();
    }

    public final Collection mmp() {
        return this.mna();
    }

    public final Collection mmq() {
        return this.mnb();
    }

    public final float mmr() {
        assert (this.amkw);
        return this.aomj;
    }

    public final float mms() {
        assert (this.amkw);
        return this.aomk;
    }

    public final void mmt() {
        this.aomk = SFInventoryConstants.omf;
        this.aolt.say();
    }

    public int mmu() {
        return this.aiho;
    }

    public final boolean aad(htr htr2) {
        return this.aoly.aab(htr2.aoly);
    }

    public final void aaa(hsc hsc2, String string) {
        SFGUID sFGUID = hsc2.mjy();
        this.aolj.btqb.aah(fux.aaa(this.aolj.btqa, sFGUID, hsc2.aobr, string));
    }

    public final void aaa(hsc hsc2, int n) {
        fuz fuz2 = (fuz)this.aolj.btqa.atl(8010);
        fuz2.ili = hsc2.aobr;
        fuz2.aigx = n;
        fuz2.bfa(hsc2.mjy());
        this.aolj.btqb.aah(fuz2);
    }

    public void aaa(hsc hsc2, SFVector3 sFVector3) {
        Object object;
        SFRuneBookPositions sFRuneBookPositions = this.aoly.cxp(1472);
        if (sFRuneBookPositions != null) {
            object = sFRuneBookPositions.aqa();
            for (agh agh2 : object) {
                if (!sFVector3.equals(agh2.czd)) continue;
                agh2.amo = "";
                agh2.czd = null;
            }
        }
        object = (fxb)this.aolj.btqa.atl(8011);
        ((fxb)object).aikx = 2;
        ((fxb)object).ili = hsc2.aobr;
        ((fxb)object).czd = sFVector3;
        ((SFMessageBase)object).bfa(hsc2.mjy());
        this.aolj.btqb.aah(object);
    }

    public void aab(hsc hsc2, int n) {
        fxb fxb2 = (fxb)this.aolj.btqa.atl(8011);
        fxb2.aikx = 1;
        fxb2.ili = hsc2.aobr;
        fxb2.aiky = n;
        fxb2.bfa(hsc2.mjy());
        nhv.aav(5, "SFInventory", "addChargesToRuneBook() message: " + String.valueOf(fxb2.czd) + " label: " + fxb2.czc + " to: " + String.valueOf(hsc2.mjy()));
        this.aolj.btqb.aah(fxb2);
    }

    public void aaa(hsc hsc2, String string, SFVector3 sFVector3) {
        nhv.aav(5, "SFInventory", "editRuneBookSlotLabel()");
        fxb fxb2 = (fxb)this.aolj.btqa.atl(8011);
        fxb2.aikx = 4;
        fxb2.ili = hsc2.aobr;
        fxb2.czc = string;
        fxb2.czd = sFVector3;
        fxb2.bfa(hsc2.mjy());
        nhv.aav(5, "SFInventory", "editRuneBookSlotLabel() message: " + String.valueOf(fxb2.czd) + " label: " + fxb2.czc + " to: " + String.valueOf(hsc2.mjy()));
        this.aolj.btqb.aah(fxb2);
    }

    public hrv mmv() {
        for (hsc hsc2 : nle.aaa(this.mmo(), hsc.class)) {
            if (!hsc2.mke() || !hsc2.mjw().aab(hry.aoco)) continue;
            return hsc2;
        }
        return null;
    }

    public hrv mmw() {
        for (hrv hrv2 : this.mmo()) {
            if (!SFGamelogicInfo.sby().adz(hrv2.aobs.Type, SFResourceConstants.urt)) continue;
            return hrv2;
        }
        return null;
    }

    public hrv xwb() {
        for (hrv hrv2 : this.mmo()) {
            if (!rnv.fes(hrv2.aobs.Type)) continue;
            return hrv2;
        }
        return null;
    }

    public List fli(int n) {
        hsc[] hscArray = new hsc[3];
        for (hsc[] hscArray2 : this.mmo()) {
            int n2;
            if (!(hscArray2 instanceof hsc) || !rnv.fes(hscArray2.aobs.Type) || (n2 = ((hsc)hscArray2).mkc()) < 0 || n2 >= n || n2 >= hscArray.length) continue;
            hscArray[n2] = (hsc)hscArray2;
        }
        ArrayList arrayList = new ArrayList(hscArray.length);
        for (hsc hsc2 : hscArray) {
            if (hsc2 == null) continue;
            arrayList.add(hsc2);
        }
        return arrayList;
    }

    public String toString() {
        return null;
    }

    public boolean equals(Object object) {
        if (object instanceof htr) {
            return this.aad((htr)object);
        }
        assert (false);
        return false;
    }

    public int hashCode() {
        return this.aoly.hashCode();
    }

    protected void lxh() {
        assert (this.amkw);
        if (this.aomo != null) {
            this.mnd();
        }
        for (hsc hsc2 : this.aolv) {
            if (hsc2.aobx != 0 || !hsc2.mht()) continue;
            hsc2.mhs();
        }
        this.aolv.clear();
        this.aolr.say();
        this.bbf(false);
        assert (this.aolq.saz());
        assert (this.aolo.saz());
        assert (this.aoll.saz());
        assert (this.aolm.saz());
        assert (this.aoln.saz());
        assert (this.aolr.saz());
        this.amkw = false;
    }

    protected void aae(hrv hrv2) {
        assert (this.amkw);
    }

    protected void aaf(hrv hrv2) {
        assert (this.amkw);
    }

    protected void mmx() {
        this.aolo.say();
    }

    protected void mmy() {
        this.aolp.say();
    }

    protected Collection mmz() {
        return Collections.unmodifiableCollection(this.aolu);
    }

    protected Collection mna() {
        return Collections.unmodifiableCollection(this.aolv);
    }

    protected Collection mnb() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.aolu);
        arrayList.addAll(this.aolv);
        return Collections.unmodifiableList(arrayList);
    }

    private void aag(hrv hrv2) {
        if (hrv2.aobx++ == 0) {
            this.aae(hrv2);
        }
        this.aolq.aab(IObserverForItems$Type.Created, hrv2);
    }

    private void aah(hrv hrv2) {
        if (--hrv2.aobx == 0) {
            this.aaf(hrv2);
        }
        this.aolq.aab(IObserverForItems$Type.Deleted, hrv2);
    }

    void mnc() {
        assert (this.aomo != null);
        if (this.aolk.avfo.ryl() > this.aomo.aona && this.aolk.avfo.ryj() > this.aomo.dbh) {
            this.mnd();
            if (this.mmg()) {
                this.mmn();
            }
        }
    }

    private void mnd() {
        assert (this.aomo != null);
        this.aolk.avfo.rym().aaa(false, this.aomh);
        this.aomo = null;
    }

    void mho() {
        assert (this.amkw);
        if (this.aoml != null) {
            this.mmk();
            this.mmn();
        }
        this.mlq();
    }

    void mne() {
        assert (this.amkw);
        if (this.mnf()) {
            this.aols.say();
        }
    }

    private boolean mnf() {
        nlg nlg2;
        nlg nlg3 = this.aomc;
        if (this.aoly.mjw().mje() && (nlg2 = this.aoly.mii()) != null && !nlg2.fjh().isEmpty()) {
            nlg3 = nlg2;
        }
        if (!nle.aaj(nlg3, this.aoen)) {
            this.aoen = nlg3;
            return true;
        }
        return false;
    }

    private final void bbf(boolean bl) {
        this.aolk.aaa(bl, this);
        this.aoly.mig().aaa(bl, this.aomf);
        this.aoly.mih().aaa(bl, this.aomg);
    }
}

