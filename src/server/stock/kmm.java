// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import spenefett.util.SFPersistence;

public class kmm {
    private static int kAF = 1000;
    public static final xr bK = xr.Xf;
    private final Collection kAG = new jfl(kAF);
    private final bcs Ud;
    private final lwl kAH;
    private final hcz kAI = new dwc(this);
    private final hcz hWW = new dwd(this);
    private boolean bO;
    public final djv kAJ = new dwe(this);

    public kmm(bcs bcs2) {
        this.Ud = bcs2;
        this.kAH = new lwl(bcs2);
        this.bO = true;
        this.d(true);
        this.ccN();
    }

    public final void dispose() {
        assert (this.bO);
        this.d(false);
        this.bO = false;
    }

    public final void ccN() {
        assert (this.bO);
        for (eis eis2 : this.Ud.cN().nk.blj()) {
            if (eis2.fnT || this.i(eis2) != null) continue;
            iyc iyc2 = this.j(eis2);
            if (iyc2 != null) {
                if (iyc2.jlT != eis2.fnS) {
                    this.kAG.remove(iyc2);
                    iyc2.dispose();
                    iyc2 = null;
                } else if (iyc2.aBg() != null && iyc2.aBg() != eis2) {
                    this.kAG.remove(iyc2);
                    iyc2.dispose();
                    iyc2 = null;
                }
            }
            if (iyc2 == null) {
                iyc2 = new iyc(this.Ud, eis2.fnS);
                this.kAG.add(iyc2);
            }
            iyc2.b(eis2);
        }
    }

    private void m(SFPersistence sFPersistence) {
        glt glt2 = (glt)sFPersistence.persist("Id", null, glt.Persistor);
        String string = sFPersistence.persist("NameOfRoot", "");
        iyc iyc2 = (iyc)sFPersistence.persist("Factory", null, this.kAH);
        if (iyc2 == null) {
            return;
        }
        iyc2.a(glt2, string);
        this.kAG.add(iyc2);
    }

    private void a(SFPersistence sFPersistence, iyc iyc2) {
        Object object = sFPersistence.persist("Id", iyc2.aDk(), glt.Persistor);
        assert (object == iyc2.aDk());
        object = sFPersistence.persist("NameOfRoot", iyc2.bLM());
        assert (object == iyc2.bLM());
        sFPersistence.persist("Factory", iyc2, this.kAH);
    }

    private boolean a(iyc iyc2) {
        switch (iyc2.jlT) {
            case INVENTORY_LOOT_MONSTER: 
            case INVENTORY_LOOT_PLAYER: 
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

    private boolean n(SFPersistence sFPersistence) {
        assert (this.bO);
        if (sFPersistence.isReading()) {
            int n2 = sFPersistence.persist("Count", 0);
            for (int i2 = 0; i2 < n2; ++i2) {
                String string = this.Hz(i2);
                this.m(sFPersistence.newScope(string));
            }
        } else {
            assert (sFPersistence.isWriting());
            ArrayList arrayList = new ArrayList(eoq.a(this.kAG, iyc.class));
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                iyc iyc2 = (iyc)iterator.next();
                if (!this.a(iyc2)) {
                    iterator.remove();
                    continue;
                }
                String string = iyc2.bLM();
                if (string != null && !string.startsWith("Unknown") && string.length() != 0) continue;
                iterator.remove();
            }
            int n3 = arrayList.size();
            sFPersistence.persist("Count", n3);
            int n4 = 0;
            for (iyc iyc3 : arrayList) {
                String string = this.Hz(n4++);
                this.a(sFPersistence.newScope(string), iyc3);
            }
            assert (n4 == n3);
        }
        return sFPersistence.isReading();
    }

    private String Hz(int n2) {
        return "Entry" + n2;
    }

    private eex i(eis eis2) {
        assert (eis2 != null);
        for (eex eex2 : this.kAG) {
            if (!eoq.f(eex2.aBg(), eis2)) continue;
            return eex2;
        }
        return null;
    }

    private iyc j(eis eis2) {
        return this.a(eis2.fnQ, eis2.aDk());
    }

    private iyc a(dbe dbe2, glt glt2) {
        if (glt2.aqX()) {
            return null;
        }
        String string = dbe2.Name;
        for (iyc iyc2 : eoq.a(this.kAG, iyc.class)) {
            if (!glt2.a(iyc2.aDk()) || !string.equals(iyc2.bLM())) continue;
            return iyc2;
        }
        return null;
    }

    private void aDD() {
        lqj lqj2 = this.Ud.cN().nk.bll();
        dbe dbe2 = this.Ud.cN().nk.blm();
        iyc iyc2 = this.a(dbe2, lqj2.aDk());
        if (iyc2 != null) {
            this.kAG.remove(iyc2);
            iyc2.dispose();
        }
    }

    private void d(boolean bl2) {
        this.Ud.cN().nk.bli().a(bl2, this.kAI);
        this.Ud.cN().nk.blk().a(bl2, this.hWW);
    }

    static /* synthetic */ boolean a(kmm kmm2) {
        return kmm2.bO;
    }

    static /* synthetic */ void b(kmm kmm2) {
        kmm2.aDD();
    }

    static /* synthetic */ boolean a(kmm kmm2, SFPersistence sFPersistence) {
        return kmm2.n(sFPersistence);
    }
}

