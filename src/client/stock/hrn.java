// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPersistence;

public class hrn {
    private static int aoam = 1000;
    public static final hhq aoan = hhq.akxy;
    private final Collection aoao = new neo(aoam);
    private final SFGuiDarkfall aoap;
    private final jvq aoaq;
    private final ndk aoar = new hro(this);
    private final ndk aoas = new hrp(this);
    boolean amkw;
    public final ndu aoat = new hrq(this);

    public hrn(SFGuiDarkfall sFGuiDarkfall) {
        this.aoap = sFGuiDarkfall;
        this.aoaq = new jvq(sFGuiDarkfall);
        this.amkw = true;
        this.bal(true);
        this.mhn();
    }

    public final void mhm() {
        assert (this.amkw);
        this.bal(false);
        this.amkw = false;
    }

    public final void mhn() {
        assert (this.amkw);
        for (htr htr2 : this.aoap.mfz().aofy.okm()) {
            jux jux2;
            if (htr2.aomb || this.aaa(htr2) != null) continue;
            if (htr2.aoma == SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_RUNE_BOOK) {
                jux2 = this.aab(htr2);
                if (jux2 != null) {
                    if (((jxh)jux2).awcq != htr2.aoma) {
                        this.aoao.remove(jux2);
                        jux2.mfk();
                        jux2 = null;
                    } else if (jux2.ndc() != null && jux2.ndc() != htr2) {
                        this.aoao.remove(jux2);
                        jux2.mfk();
                        jux2 = null;
                    }
                }
                if (jux2 == null) {
                    jux2 = new jxh(this.aoap);
                    this.aoao.add(jux2);
                }
                jux2.aah(htr2);
                return;
            }
            jux2 = this.aac(htr2);
            if (jux2 != null) {
                if (((jvn)jux2).avzl != htr2.aoma) {
                    this.aoao.remove(jux2);
                    jux2.mfk();
                    jux2 = null;
                } else if (jux2.ndc() != null && jux2.ndc() != htr2) {
                    this.aoao.remove(jux2);
                    jux2.mfk();
                    jux2 = null;
                }
            }
            if (jux2 == null) {
                jux2 = new jvn(this.aoap, htr2.aoma);
                this.aoao.add(jux2);
            }
            jux2.aah(htr2);
        }
    }

    private void aah(SFPersistence sFPersistence) {
        huf huf2 = (huf)sFPersistence.persist("Id", null, huf.aoon);
        String string = sFPersistence.persist("NameOfRoot", "");
        jvn jvn2 = (jvn)sFPersistence.persist("Factory", null, this.aoaq);
        if (jvn2 == null) {
            return;
        }
        jvn2.aaa(huf2, string);
        this.aoao.add(jvn2);
    }

    private void aaa(SFPersistence sFPersistence, jvn jvn2) {
        Object object = sFPersistence.persist("Id", jvn2.orz(), huf.aoon);
        assert (object == jvn2.orz());
        object = sFPersistence.persist("NameOfRoot", jvn2.osa());
        assert (object == jvn2.osa());
        sFPersistence.persist("Factory", jvn2, this.aoaq);
    }

    private boolean aaa(jvn jvn2) {
        switch (jvn2.avzl) {
            case INVENTORY_LOOT_MONSTER: 
            case INVENTORY_LOOT_PLAYER: 
            case INVENTORY_LOOT_DROPPED_ITEM: 
            case INVENTORY_WOODENCRATE: 
            case INVENTORY_PLAYER_LOOTABLE_CLAN_STRONG_BOX: 
            case INVENTORY_PLAYER_LOOTABLE_PARTY_STRONG_BOX: 
            case INVENTORY_PLAYER_LOOTABLE_PERSONAL_STRONG_BOX: 
            case INVENTORY_PLAYER_LOOTABLE_SHIP_STRONG_BOX: 
            case INVENTORY_PLAYER_LOOTABLE_SHIP_CLAN_STRONG_BOX: 
            case INVENTORY_SHIP_FLOATING_STRONG_BOX: 
            case INVENTORY_TRADING_OTHER: 
            case INVENTORY_TRADING_OWN: 
            case INVENTORY_VENDOR: {
                return false;
            }
        }
        return true;
    }

    boolean aai(SFPersistence sFPersistence) {
        assert (this.amkw);
        if (sFPersistence.isReading()) {
            int n = sFPersistence.persist("Count", 0);
            for (int i = 0; i < n; ++i) {
                String string = this.cxf(i);
                this.aah(sFPersistence.newScope(string));
            }
        } else {
            assert (sFPersistence.isWriting());
            ArrayList arrayList = new ArrayList(nle.aaa(this.aoao, jvn.class));
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                jvn jvn2 = (jvn)iterator.next();
                if (!this.aaa(jvn2)) {
                    iterator.remove();
                    continue;
                }
                String string = jvn2.osa();
                if (string != null && !string.startsWith("Unknown") && string.length() != 0) continue;
                iterator.remove();
            }
            int n = arrayList.size();
            sFPersistence.persist("Count", n);
            int n2 = 0;
            for (jvn jvn3 : arrayList) {
                String string = this.cxf(n2++);
                this.aaa(sFPersistence.newScope(string), jvn3);
            }
            assert (n2 == n);
        }
        return sFPersistence.isReading();
    }

    private String cxf(int n) {
        return "Entry" + n;
    }

    private jux aaa(htr htr2) {
        assert (htr2 != null);
        for (jux jux2 : this.aoao) {
            if (!nle.aaj(jux2.ndc(), htr2)) continue;
            return jux2;
        }
        return null;
    }

    private jxh aab(htr htr2) {
        return this.aaa(htr2.aolx, htr2.mlr());
    }

    private jxh aaa(hua hua2, huf huf2) {
        if (huf2.moj()) {
            return null;
        }
        String string = hua2.aonf;
        for (jxh jxh2 : nle.aaa(this.aoao, jxh.class)) {
            if (!huf2.aaa(jxh2.osh()) || !string.equals(jxh2.osa())) continue;
            return jxh2;
        }
        return null;
    }

    private jvn aac(htr htr2) {
        return this.aab(htr2.aolx, htr2.mlr());
    }

    private jvn aab(hua hua2, huf huf2) {
        if (huf2.moj()) {
            return null;
        }
        String string = hua2.aonf;
        for (jvn jvn2 : nle.aaa(this.aoao, jvn.class)) {
            if (!huf2.aaa(jvn2.orz()) || !string.equals(jvn2.osa())) continue;
            return jvn2;
        }
        return null;
    }

    void mho() {
        hrv hrv2 = this.aoap.mfz().aofy.oko();
        hua hua2 = this.aoap.mfz().aofy.okp();
        jvn jvn2 = this.aab(hua2, hrv2.mib());
        if (jvn2 != null) {
            this.aoao.remove(jvn2);
            jvn2.mfk();
        }
    }

    private void bal(boolean bl) {
        this.aoap.mfz().aofy.okl().aaa(bl, this.aoar);
        this.aoap.mfz().aofy.okn().aaa(bl, this.aoas);
    }
}

