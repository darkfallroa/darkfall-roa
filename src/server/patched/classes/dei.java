// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.inventory.SFItemBaseManager;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dei {
    public static final boolean epA = false;
    private final kna epB;
    private final Map epC = kvs.cgz();
    private aji[] epD = null;
    private final Map epE = kvs.cgz();

    public dei(kna kna2, boolean bl, boolean bl2) {
        this.epB = kna2;
        this.f(bl, bl2);
    }

    public final Map aoX() {
        return this.epC;
    }

    public final float aoY() {
        if (this.aph() == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)"computeEncumbranceOfAttachedItems() PaperdollContainerNode is null.");
            return 0.0f;
        }
        if (!this.aph().xB()) {
            return 0.0f;
        }
        float f = 0.0f;
        List list = this.aph().xz();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            aji aji2 = (aji)list.get(i);
            buk buk2 = (buk)aji2.xA();
            f += buk2.q(768);
        }
        return f;
    }

    public final float a(buk buk2, int n, float f, boolean bl) {
        assert (buk2 != null);
        assert (n > 0);
        assert (n <= buk2.eo());
        assert (f > 0.0f);
        if (!lft.Jc(buk2.br())) {
            if (bl) {
                ((jua)this.epB).B(buk2);
            }
            return 0.0f;
        }
        cex cex2 = (cex)hsj.bvJ().pi(buk2.br());
        if (cex2.acZ() <= 0.0f) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("computeItemPrice() Resource '" + buk2.getResourceName() + "' has invalid basecostvalue."));
            if (bl) {
                ((jua)this.epB).B(buk2);
            }
            return 0.0f;
        }
        float f2 = 0.0f;
        if (lft.Jg(buk2.br())) {
            f2 = cex2.acZ() * f * buk2.Xh();
            f2 = (int)(f2 * (float)n);
            if (!buk2.zu() && f2 < 1.0f) {
                f2 = 1.0f;
            }
            if (f2 < 1.0f) {
                if (bl) {
                    ((jua)this.epB).B(buk2);
                }
                return 0.0f;
            }
        } else {
            f2 = cex2.acZ() * f;
            f2 = (int)(f2 * (float)n);
            if (!buk2.zu() && f2 < 1.0f) {
                f2 = 1.0f;
            }
            if (f2 < 1.0f) {
                if (bl) {
                    ((jua)this.epB).B(buk2);
                }
                return 0.0f;
            }
        }
        if (f2 < 0.0f) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("computeItemPrice() ItemPrice=" + f2 + " for " + buk2));
            if (bl) {
                ((jua)this.epB).B(buk2);
            }
            return 0.0f;
        }
        if (buk2.zv() && buk2.bVU().xB()) {
            List list = buk2.bVU().xC();
            int n2 = list.size();
            for (int i = 0; i < n2; ++i) {
                aji aji2 = (aji)list.get(i);
                buk buk3 = (buk)aji2.xA();
                f2 += this.a(buk3, buk3.eo(), f, bl);
            }
        }
        return f2;
    }

    public final void a(dei dei2) {
        assert (dei2 != null);
        assert (this.api() != null);
        aji aji2 = dei2.api();
        this.a(this.api(), aji2, dei2);
    }

    public final akp fl(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)"createTreePath() ItemGUID is null.");
            return null;
        }
        aji aji2 = this.fp(sFGUID);
        if (aji2 == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("createTreePath() Item " + sFGUID + " was not found."));
            return null;
        }
        return aji2.xE();
    }

    public final Map fm(SFGUID sFGUID) {
        Object object;
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)"getContainerItems() ItemGUID is null.");
            return null;
        }
        aji aji2 = this.fp(sFGUID);
        if (aji2 == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("getContainerItems() Item " + sFGUID + " was not found."));
            return null;
        }
        assert (aji2.xA() != null);
        if (aji2.xA() instanceof cip) {
            object = (cip)aji2.xA();
            if (!(object instanceof lbi || object instanceof lnh || object instanceof ewq || object instanceof agl)) {
                dkh.c((int)5, (String)"SFItemBaseManager", (String)("getContainerItems() ContainerItem has invalid type: " + aji2.xA().getClass().getName()));
                return null;
            }
        } else if (aji2.xA() instanceof buk) {
            object = (buk)aji2.xA();
            if (!object.zv()) {
                dkh.c((int)5, (String)"SFItemBaseManager", (String)("getContainerItems() Item " + sFGUID + " is not a container but: '" + object.getResourceName() + "'"));
                return null;
            }
        } else {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("getContainerItems() Item has invalid type: " + aji2.xA().getClass().getName()));
            return null;
        }
        object = kvs.cgz();
        if (aji2.xB()) {
            for (aji aji3 : aji2.xz()) {
                if (aji3.xA() instanceof buk) {
                    buk buk2 = (buk)aji3.xA();
                    object.put(aji3.xA().getGUID(), buk2.WW());
                    continue;
                }
                if (aji3.xA() instanceof jzy) {
                    object.put(aji3.xA().getGUID(), (fbg)aji3.xA());
                    continue;
                }
                if (aji3.xA() instanceof cip) continue;
                if (aji3.xA() instanceof hha) {
                    object.put(aji3.xA().getGUID(), (fbg)aji3.xA());
                    continue;
                }
                dkh.c((int)5, (String)"SFItemBaseManager", (String)("getContainerItems() Item " + aji3.xA().getGUID() + " has invalid type: " + aji3.xA().getClass().getName()));
            }
        }
        return object;
    }

    public final Map b(SFGUID sFGUID, float f) {
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)"getDynamicContainerItems() DynamicContainerGUID is null.");
            return null;
        }
        aji aji2 = this.apd();
        if (aji2 == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("getDynamicContainerItems() Could not find dynamic container " + sFGUID));
            return null;
        }
        assert (aji2.xA() != null);
        assert (aji2.xA() instanceof lbi);
        if (!aji2.xA().getGUID().equals((Object)sFGUID)) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("getDynamicContainerItems() DynamicContainer.GUID=" + aji2.xA().getGUID()));
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("getDynamicContainerItems() DynamicContainerGUID=" + sFGUID));
            return null;
        }
        Map map2 = kvs.cgz();
        SFGUID sFGUID2 = this.api().xA().getGUID();
        if (aji2.xB()) {
            List list = aji2.xz();
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                aji aji3 = (aji)list.get(i);
                if (aji3.xA() instanceof buk) {
                    buk buk2 = (buk)aji3.xA();
                    jnl jnl2 = buk2.WW();
                    float f2 = this.a(buk2, buk2.eo(), f, false);
                    jnl2.l(1552, f2);
                    map2.put(aji3.xA().getGUID(), jnl2);
                    continue;
                }
                dkh.c((int)5, (String)"SFItemBaseManager", (String)("getDynamicContainerItems() Item " + aji3.xA().getGUID() + " has invalid type: " + aji3.xA().getClass().getName()));
            }
        }
        return map2;
    }

    public final Map aoZ() {
        float f = 0.0f;
        if (this.epB instanceof fxn) {
            f = ((fxn)this.epB).aYk();
        }
        Map map2 = kvs.cgz();
        for (aji aji2 : this.epC.values()) {
            if (aji2.xA() instanceof cip) continue;
            if (aji2.xA() instanceof buk) {
                buk buk2 = (buk)aji2.xA();
                jnl jnl2 = buk2.WW();
                map2.put(aji2.xA().getGUID(), jnl2);
                if (!(f > 0.0f) || !aji2.xH()) continue;
                float f2 = this.a(buk2, buk2.eo(), f, false);
                jnl2.l(1552, f2);
                continue;
            }
            if (aji2.xA() instanceof jzy) {
                map2.put(aji2.xA().getGUID(), (fbg)aji2.xA());
                continue;
            }
            if (aji2.xA() instanceof hha) {
                map2.put(aji2.xA().getGUID(), (fbg)aji2.xA());
                continue;
            }
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("getInventoryItems() " + aji2.xA().getGUID() + " has invalid type: " + aji2.xA().getClass().getName()));
        }
        return map2;
    }

    public final void reset() {
        this.epC.clear();
        this.apa();
    }

    private void a(aji aji2, aji aji3, dei dei2) {
        assert (aji2 != null);
        assert (aji3 != null);
        assert (dei2 != null);
        if (!aji2.xB()) {
            return;
        }
        List list = aji2.xz();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            aji aji4 = (aji)list.get(i);
            if (aji4.xA() instanceof cip) continue;
            aji aji5 = aji4.xD();
            dei2.b(aji5, aji3);
            if (!aji4.xB()) continue;
            this.a(aji4, aji5, dei2);
        }
    }

    private void f(boolean bl, boolean bl2) {
        assert (this.epD == null);
        agl agl2 = new agl();
        agl2.setGUID(null);
        aji aji2 = new aji();
        aji2.a((jyq)agl2);
        agl2.l(aji2);
        this.epD = bl ? new aji[SFItemBaseManager.SpecialNodes.values().length] : new aji[1];
        this.epD[SFItemBaseManager.SpecialNodes.ROOT_CONTAINER.ordinal()] = aji2;
        if (bl2) {
            lnh lnh2 = new lnh();
            lnh2.setGUID(null);
            int n = SFItemBaseManager.SpecialNodes.ENCHANTMENT_CONTAINER.ordinal();
            this.epD[n] = new aji();
            this.epD[n].a((jyq)lnh2);
            lnh2.l(this.epD[n]);
            aji2.b(this.epD[n]);
            ewq ewq2 = new ewq();
            ewq2.setGUID(null);
            n = SFItemBaseManager.SpecialNodes.PAPERDOLL_CONTAINER.ordinal();
            this.epD[n] = new aji();
            this.epD[n].a((jyq)ewq2);
            ewq2.l(this.epD[n]);
            aji2.b(this.epD[n]);
        }
    }

    private void apa() {
        int n;
        assert (this.epD != null);
        assert (this.epD[0] != null);
        assert (this.epD[0].xA().getGUID() != null);
        SFGUID[] sFGUIDArray = new SFGUID[this.epD.length];
        int n2 = sFGUIDArray.length;
        for (n = 0; n < n2; ++n) {
            if (this.epD[n] == null) continue;
            sFGUIDArray[n] = this.epD[n].xA().getGUID();
        }
        n = this.epD.length > 1 ? 1 : 0;
        this.epD = null;
        this.f(n != 0, n != 0);
        int n3 = sFGUIDArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            if (this.epD[n2] == null) continue;
            this.epD[n2].xA().setGUID(sFGUIDArray[n2]);
        }
    }

    public final boolean b(aji aji2, aji aji3) {
        if (aji2 == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)"addItemNode() ItemNode is null.");
            return false;
        }
        if (aji3 == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)"addItemNode() ContainerNode is null.");
            return false;
        }
        assert (aji2.xA() != null);
        assert (aji2.xA().getGUID() != null);
        SFGUID sFGUID = aji2.xA().getGUID();
        if (this.fn(sFGUID)) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("addItemNode() ItemNode " + sFGUID + " has already been added."));
            return false;
        }
        boolean bl = aji3.b(aji2);
        if (bl) {
            this.epC.put(sFGUID, aji2);
        }
        return bl;
    }

    public final boolean w(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        buk buk2 = (buk)this.fo(sFGUID2);
        if (buk2 == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("canItemChangeSlot() Could not find item " + sFGUID2));
            return false;
        }
        return this.fr(sFGUID) ? lft.Kx(buk2.br()) : this.fs(sFGUID) && buk2.zr() == SFPaperdollConstants$LayerTypes.LAYER_RINGS;
    }

    public final boolean fn(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)"containsItemNode() ItemGUID is null.");
            return false;
        }
        int n = this.epD.length;
        for (int i = 0; i < n; ++i) {
            if (this.epD[i] == null || this.epD[i].xA().getGUID() == null || !this.epD[i].xA().getGUID().equals((Object)sFGUID)) continue;
            return true;
        }
        return this.epC.containsKey(sFGUID);
    }

    public final jyq fo(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)"getItemBase() ItemGUID is null.");
            return null;
        }
        aji aji2 = this.fp(sFGUID);
        if (aji2 == null) {
            return null;
        }
        return aji2.xA();
    }

    public final gkw[] apb() {
        if (this.epC.isEmpty()) {
            return new gkw[0];
        }
        ArrayList arrayList = kvs.Il((int)5);
        for (aji aji2 : this.epC.values()) {
            if (!(aji2.xA() instanceof buk)) continue;
            buk buk2 = (buk)aji2.xA();
            arrayList.add(buk2.WX());
        }
        gkw[] gkwArray = new gkw[arrayList.size()];
        arrayList.toArray(gkwArray);
        return gkwArray;
    }

    public final gkw[] g(SFGUID[] sFGUIDArray) {
        gkw[] gkwArray = new gkw[sFGUIDArray.length];
        if (this.epC.isEmpty()) {
            return gkwArray;
        }
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            aji aji2 = (aji)this.epC.get(sFGUIDArray[i]);
            if (aji2 == null) {
                dkh.c((int)5, (String)"SFItemBaseManager", (String)("getItemInfos() Could not find item " + sFGUIDArray[i]));
                continue;
            }
            if (aji2.xA() instanceof buk) {
                buk buk2 = (buk)aji2.xA();
                gkwArray[i] = buk2.WX();
                continue;
            }
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("getItemInfos() Item " + sFGUIDArray[i] + " is not an inventoryitem: " + aji2));
        }
        return gkwArray;
    }

    public final aji fp(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)"getItemNode() ItemGUID is null.");
            return null;
        }
        int n = this.epD.length;
        for (int i = 0; i < n; ++i) {
            if (this.epD[i] == null || this.epD[i].xA().getGUID() == null || !this.epD[i].xA().getGUID().equals((Object)sFGUID)) continue;
            return this.epD[i];
        }
        return (aji)this.epC.get(sFGUID);
    }

    public final boolean isEmpty() {
        return this.epC.isEmpty();
    }

    public final boolean fq(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)"removeItemNode() ItemGUID is null.");
            return false;
        }
        aji aji2 = this.fp(sFGUID);
        if (aji2 == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("removeItemNode() ItemNode " + sFGUID + " was not found."));
            return false;
        }
        assert (aji2.xy() != null);
        return this.c(aji2, aji2.xy());
    }

    public final boolean c(aji aji2, aji aji3) {
        if (aji2 == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)"removeItemNode() ItemNode is null.");
            return false;
        }
        if (aji3 == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)"removeItemNode() ContainerNode is null.");
            return false;
        }
        assert (aji2.xA() != null);
        assert (aji2.xA().getGUID() != null);
        SFGUID sFGUID = aji2.xA().getGUID();
        if (!this.fn(sFGUID)) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("removeItemNode() ItemNode " + sFGUID + " was not found."));
            return false;
        }
        boolean bl = aji3.e(aji2);
        if (bl) {
            this.epC.remove(sFGUID);
        }
        return bl;
    }

    private aji x(SFGUID sFGUID, SFGUID sFGUID2) {
        aji aji2 = this.fp(sFGUID);
        if (aji2 == null) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("getItemNodeFromContainer() Could not find itemnode for container " + sFGUID));
            return null;
        }
        return aji2.bo(sFGUID2);
    }

    public final lbi apc() {
        if (this.epD.length == 1) {
            return null;
        }
        return (lbi)this.epD[SFItemBaseManager.SpecialNodes.DYNAMIC_CONTAINER.ordinal()].xA();
    }

    public final aji apd() {
        if (this.epD.length == 1) {
            return null;
        }
        return this.epD[SFItemBaseManager.SpecialNodes.DYNAMIC_CONTAINER.ordinal()];
    }

    public final lnh ape() {
        if (this.epD.length == 1) {
            return null;
        }
        return (lnh)this.epD[SFItemBaseManager.SpecialNodes.ENCHANTMENT_CONTAINER.ordinal()].xA();
    }

    public final aji apf() {
        if (this.epD.length == 1) {
            return null;
        }
        return this.epD[SFItemBaseManager.SpecialNodes.ENCHANTMENT_CONTAINER.ordinal()];
    }

    public final ewq apg() {
        if (this.epD.length == 1) {
            return null;
        }
        return (ewq)this.epD[SFItemBaseManager.SpecialNodes.PAPERDOLL_CONTAINER.ordinal()].xA();
    }

    public final aji aph() {
        if (this.epD.length == 1) {
            return null;
        }
        return this.epD[SFItemBaseManager.SpecialNodes.PAPERDOLL_CONTAINER.ordinal()];
    }

    public final aji api() {
        return this.epD[SFItemBaseManager.SpecialNodes.ROOT_CONTAINER.ordinal()];
    }

    public final boolean fr(SFGUID sFGUID) {
        assert (sFGUID != null);
        lnh lnh2 = this.ape();
        return lnh2 != null && lnh2.getGUID().equals((Object)sFGUID);
    }

    public final boolean fs(SFGUID sFGUID) {
        assert (sFGUID != null);
        ewq ewq2 = this.apg();
        return ewq2 != null && ewq2.getGUID().equals((Object)sFGUID);
    }

    public final void apj() {
        this.a(this.apd(), SFItemBaseManager.SpecialNodes.DYNAMIC_CONTAINER);
        assert (this.apd() == null);
    }

    public final void g(aji aji2) {
        this.b(aji2, SFItemBaseManager.SpecialNodes.DYNAMIC_CONTAINER);
        assert (this.apc() != null);
    }

    public final void h(aji aji2) {
        this.b(aji2, SFItemBaseManager.SpecialNodes.ENCHANTMENT_CONTAINER);
        assert (this.ape() != null);
    }

    public final void i(aji aji2) {
        this.b(aji2, SFItemBaseManager.SpecialNodes.PAPERDOLL_CONTAINER);
        assert (this.apg() != null);
    }

    private void a(aji aji2, SFItemBaseManager.SpecialNodes specialNodes) {
        assert (aji2 != null);
        assert (aji2.xA() != null);
        assert (aji2.xA().getGUID() != null);
        assert (aji2.xA() instanceof cip);
        assert (this.epD != null);
        assert (specialNodes != null);
        assert (specialNodes.ordinal() < this.epD.length);
        assert (this.epD[specialNodes.ordinal()] != null);
        this.epD[SFItemBaseManager.SpecialNodes.ROOT_CONTAINER.ordinal()].e(aji2);
        this.epD[specialNodes.ordinal()] = null;
    }

    private void b(aji aji2, SFItemBaseManager.SpecialNodes specialNodes) {
        assert (aji2 != null);
        assert (aji2.xA() != null);
        assert (aji2.xA().getGUID() != null);
        assert (aji2.xA() instanceof cip);
        assert (this.epD != null);
        assert (specialNodes != null);
        assert (specialNodes.ordinal() < this.epD.length);
        assert (this.epD[specialNodes.ordinal()] == null);
        this.epD[SFItemBaseManager.SpecialNodes.ROOT_CONTAINER.ordinal()].b(aji2);
        this.epD[specialNodes.ordinal()] = aji2;
    }

    public final void apk() {
        buk buk2;
        this.apl();
        List list = this.aph().xz();
        if (list == null) {
            ((drx)this.epB.aKg()).atS();
            return;
        }
        Iterator<Object> iterator = list.iterator();
        while (iterator.hasNext()) {
            DfArmorProtection.normalize((buk)((aji)iterator.next()).xA());
            if (buk2.getAttributes() == null || !buk2.Xa()) continue;
            dsy[] dsyArray = buk2.Xg();
            int n = dsyArray.length;
            for (int i = 0; i < n; ++i) {
                if (dsyArray[i].getDataType() != 2 || !nc.bq(dsyArray[i].getType())) continue;
                Integer n2 = new Integer(dsyArray[i].getType());
                lnu lnu2 = (lnu)this.epE.get(n2);
                if (lnu2 == null) {
                    lnu2 = new lnu(dsyArray[i].getType());
                    this.epE.put(n2, lnu2);
                }
                float f = ((efr)dsyArray[i]).OX();
                lnu2.kb(f);
            }
        }
        iterator = this.epE.values().iterator();
        while (iterator.hasNext()) {
            float f;
            buk2 = (lnu)iterator.next();
            if (!nc.bq(buk2.AttributeType) || (f = buk2.getValue()) != 0.0f) continue;
            iterator.remove();
        }
        if (this.epB.aKg() != null) {
            ((drx)this.epB.aKg()).atS();
        }
    }

    public final float nD(int n) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)"getAttributeSum() AttributeType is invalid.");
            return 0.0f;
        }
        lnu lnu2 = (lnu)this.epE.get(n);
        if (lnu2 == null) {
            return 0.0f;
        }
        return lnu2.getValue();
    }

    public final void i(int n, float f) {
        assert (n > 0);
        lnu lnu2 = (lnu)this.epE.get(n);
        if (lnu2 == null) {
            lnu2 = new lnu(n);
            this.epE.put(n, lnu2);
        }
        lnu2.setValue(f);
    }

    private void apl() {
        if (this.epE.isEmpty()) {
            return;
        }
        for (lnu lnu2 : this.epE.values()) {
            if (!nc.bq(lnu2.AttributeType)) continue;
            lnu2.reset();
        }
    }

    public final void apm() {
        assert (!this.epB.isServerObject());
        float f = this.j(this.api());
        cip cip2 = (cip)this.api().xA();
        if (cip2.oN == f) {
            return;
        }
        cip2.oN = f;
        this.i(1536, f);
        if (this.epB.aKg() instanceof dll) {
            ((dll)this.epB.aKg()).fc(f);
        }
    }

    public void BL() {
        this.a(this.epB, 2, "SFItemBaseManager", "dumpContent() Content of inventory:");
        this.a(this.epB, new StringBuilder(), this.api(), 0);
        this.a(this.epB, 2, "SFItemBaseManager", "dumpContent() Inventory contains " + this.epC.size() + " itemnodes.");
    }

    public final float apn() {
        cip cip2 = (cip)this.api().xA();
        return cip2.oN;
    }

    public final void apo() {
        assert (!this.epB.isServerObject());
        this.a(this.epB, 2, "SFItemBaseManager", "validateClientItems() Validation of inventory " + this.epB.getGUID() + ":");
        this.a(this.epB, new StringBuilder(), this.api());
    }

    private float j(aji aji2) {
        assert (this.epB != null);
        assert (!this.epB.isServerObject());
        assert (aji2 != null);
        if (!aji2.xB()) {
            return 0.0f;
        }
        float f = 0.0f;
        float f2 = 0.0f;
        for (aji aji3 : aji2.xz()) {
            cip cip2;
            if (aji3.xA() instanceof cip) {
                cip2 = (cip)aji3.xA();
                f2 = this.j(aji3);
                if (cip2.oN != f2) {
                    cip2.oN = f2;
                    ((fxn)this.epB).b(1, (jyq)cip2);
                }
            } else if (aji3.xA() instanceof buk) {
                cip2 = (buk)aji3.xA();
                if (cip2.zv()) {
                    f2 = this.j(aji3);
                    if (cip2.getWeight() != f2) {
                        cip2.setWeight(f2);
                        ((fxn)this.epB).b(1, (jyq)cip2);
                    }
                } else {
                    f2 = cip2.getWeight();
                }
            } else {
                dkh.c((int)5, (String)"SFItemBaseManager", (String)("computeContainerWeight() Invalid itembase found: " + aji3.xA()));
                f2 = 0.0f;
                continue;
            }
            f += f2;
        }
        return f;
    }

    private void a(kna kna2, StringBuilder stringBuilder, aji aji2, int n) {
        cip cip2;
        boolean bl = true;
        for (int i = 0; i < n; ++i) {
            stringBuilder.append("    ");
        }
        jyq jyq2 = aji2.xA();
        if (jyq2 instanceof cip) {
            cip2 = (cip)jyq2;
            stringBuilder.append(cip2.getClass().getSimpleName());
            stringBuilder.append(": GUID=");
            stringBuilder.append(cip2.getGUID());
            if (bl) {
                stringBuilder.append(" Weight=");
                stringBuilder.append(cip2.oN);
            }
        } else if (jyq2 instanceof buk) {
            cip2 = (buk)jyq2;
            stringBuilder.append(cip2.getClass().getSimpleName());
            stringBuilder.append(": GUID=");
            stringBuilder.append(cip2.getGUID());
            stringBuilder.append(" ResourceType='");
            stringBuilder.append(cip2.getResourceName());
            stringBuilder.append("' Quantity=");
            stringBuilder.append(cip2.eo());
            if (cip2.Xa()) {
                stringBuilder.append(" LayerSlot=");
                stringBuilder.append(cip2.WS());
            }
            if (cip2.Xb()) {
                stringBuilder.append(" EnchantmentSlot=");
                stringBuilder.append(cip2.WR());
            }
            if (bl) {
                stringBuilder.append(" Weight=");
                stringBuilder.append(cip2.getWeight());
            }
        } else {
            dkh.c((int)5, (String)"SFItemBaseManager", (String)("dumpItemContent() Unhandled itembase found: " + jyq2.getClass()));
        }
        this.a(kna2, 0, "", stringBuilder.toString());
        stringBuilder.delete(0, stringBuilder.length());
        if (!aji2.xB()) {
            return;
        }
        int n2 = n + 1;
        for (aji aji3 : aji2.xz()) {
            this.a(kna2, stringBuilder, aji3, n2);
        }
    }

    private void a(kna kna2, int n, String string, String string2) {
        assert (kna2 != null);
        dkh.c((int)n, (String)string, (String)string2);
        SFGUID sFGUID = bvd.cXO;
        if (kna2 instanceof jua) {
            sFGUID = bvd.i((SFGUID)bvd.cXO, (int)((beo)kna2.aKg()).Kw().kP().getNodeID());
        }
        lns lns2 = new lns(string + string2);
        heu heu2 = (heu)kna2.getMessageDelegator().a(2305, kna2.getGUID(), sFGUID);
        heu2.a(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC);
        heu2.aKO = new hbe[]{lns2};
        kna2.getMessageDelegator().w((SFMessageBase)heu2);
    }

    private void a(kna kna2, StringBuilder stringBuilder, aji aji2) {
        jyq jyq2 = aji2.xA();
        if (!(jyq2 instanceof cip)) {
            if (jyq2 instanceof buk) {
                buk buk2 = (buk)jyq2;
                if (kna2.getMessageDelegator().aKm().bkz().br(buk2.getGUID()) == null) {
                    stringBuilder.append(buk2.getClass().getSimpleName());
                    stringBuilder.append(": GUID=");
                    stringBuilder.append(buk2.getGUID());
                    stringBuilder.append(" ResourceType='");
                    stringBuilder.append(buk2.getResourceName());
                    stringBuilder.append("' Quantity=");
                    stringBuilder.append(buk2.eo());
                    stringBuilder.append(" Not found");
                    this.a(kna2, 0, "", stringBuilder.toString());
                    stringBuilder.delete(0, stringBuilder.length());
                }
            } else {
                dkh.c((int)5, (String)"SFItemBaseManager", (String)("validateClientItems() Unhandled itembase found: " + jyq2.getClass()));
            }
        }
        if (!aji2.xB()) {
            return;
        }
        for (aji aji3 : aji2.xz()) {
            this.a(kna2, stringBuilder, aji3);
        }
    }
}

