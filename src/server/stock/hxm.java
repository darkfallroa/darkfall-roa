// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;

public class hxm
extends fxn
implements bp {
    private Map iEV = new EnumMap(SFEnchantmentConstants$EnchantmentSlotTypes.class);
    private boolean iEW = true;
    private boolean iEX = false;

    public hxm() {
        this.y(this.iEV);
    }

    public final void lF(boolean bl2) {
        this.iEW = bl2;
    }

    public final void lG(boolean bl2) {
        this.iEX = bl2;
    }

    @Override
    public final buk ax() {
        return this.c(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
    }

    @Override
    public final dix a(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            dkh.c(5, "SFInventoryPlayerClient", "getEnchantmentSlot() SlotType is null.");
            return null;
        }
        dix dix2 = (dix)this.iEV.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
        if (dix2 == null) {
            dkh.c(5, "SFInventoryPlayerClient", "getEnchantmentSlot() SlotType '" + (Object)((Object)sFEnchantmentConstants$EnchantmentSlotTypes) + "' was not found.");
            return null;
        }
        return dix2;
    }

    public final buk c(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (this.Initialized);
        assert (sFPaperdollConstants$LayerTypes != null);
        List list = this.kBf.aph().xz();
        if (list != null) {
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                aji aji2 = (aji)list.get(i2);
                buk buk2 = (buk)aji2.xA();
                if (buk2.zr() != sFPaperdollConstants$LayerTypes) continue;
                return buk2;
            }
        }
        return null;
    }

    @Override
    protected final void a(buk buk2, gpo gpo2) {
        assert (buk2 != null);
        assert (gpo2 != null);
        if ((gpo2.aGI & 0x200) > 0) {
            assert (gpo2.cRt >= 0);
            this.e(buk2, gpo2.cRt);
        }
        if ((gpo2.aGI & 0x2000) > 0) {
            assert (gpo2.cRs >= 0);
            this.h(buk2, gpo2.cRs);
        }
        if ((gpo2.aGI & 0x1000) > 0) {
            this.F(buk2);
        }
    }

    @Override
    protected final void r(buk buk2) {
        assert (buk2 != null);
        if (buk2.Xc()) {
            this.e(buk2, false);
        }
        if (buk2.Xa()) {
            this.E(buk2);
        }
        if (buk2.Xb()) {
            this.G(buk2);
        }
    }

    @Override
    protected final void c(enm[] enmArray) {
        int n2;
        assert (enmArray != null);
        List list = null;
        List list2 = null;
        List list3 = null;
        gpo gpo2 = null;
        int n3 = enmArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            if (enmArray[n2] == null) {
                dkh.c(5, "SFInventoryPlayerClient", "checkPropertyUpdates() PropertyUpdate " + n2 + " is null.");
                assert (false);
                continue;
            }
            if (enmArray[n2].tj < 160) {
                super.b(enmArray[n2]);
                continue;
            }
            if (enmArray[n2] instanceof gpo) {
                gpo gpo3 = (gpo)enmArray[n2];
                if ((gpo3.aGI & 4) > 0) {
                    if (list2 == null) {
                        list2 = kvs.Il(5);
                    }
                    list2.add(gpo3);
                    continue;
                }
                if ((gpo3.aGI & 0x800) > 0) {
                    SFGUID sFGUID = this.eI(gpo3.GUID);
                    buk buk2 = this.e(sFGUID);
                    if (buk2 != null && buk2.Xc()) {
                        assert (gpo2 == null);
                        gpo2 = gpo3;
                        continue;
                    }
                } else if (this.Initialized && (gpo3.aGI & 0x4000) > 0) {
                    if (list3 == null) {
                        list3 = kvs.Il(5);
                    }
                    list3.add(gpo3);
                    continue;
                }
                if (list == null) {
                    list = kvs.Il(5);
                }
                list.add(gpo3);
                continue;
            }
            this.b(enmArray[n2]);
        }
        if (list2 != null) {
            Collections.reverse(list2);
            n3 = list2.size();
            for (n2 = 0; n2 < n3; ++n2) {
                this.b((enm)list2.get(n2));
            }
        }
        if (list3 != null) {
            n3 = list3.size();
            for (n2 = 0; n2 < n3; ++n2) {
                this.b((enm)list3.get(n2));
            }
        }
        if (gpo2 != null) {
            this.b(gpo2);
        }
        if (list != null) {
            n3 = list.size();
            for (n2 = 0; n2 < n3; ++n2) {
                this.b((enm)list.get(n2));
            }
        }
    }

    @Override
    protected final void hE() {
        assert (this.Initialized);
        super.hE();
        if (this.kBf.aph().xB()) {
            List list = this.kBf.aph().xz();
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                aji aji2 = (aji)list.get(i2);
                buk buk2 = (buk)aji2.xA();
                if (!buk2.Xc()) continue;
                buk2.dG(true);
                this.F(buk2);
            }
        }
    }

    @Override
    protected final boolean aYl() {
        return !this.iEW && this.iEX;
    }

    @Override
    protected final void b(buk buk2, gpo gpo2) {
        assert (buk2 != null);
        assert (gpo2 != null);
        super.b(buk2, gpo2);
        if ((gpo2.aGI & 0x800) > 0) {
            boolean bl2 = (gpo2.aGI & 0x200) > 0;
            this.e(buk2, bl2);
        }
        if ((gpo2.aGI & 0x400) > 0) {
            this.E(buk2);
        }
        if ((gpo2.aGI & 0x4000) > 0) {
            this.G(buk2);
        }
        if ((gpo2.aGI & 0x200) > 0) {
            this.e(buk2, gpo2.cRt);
        }
        if ((gpo2.aGI & 0x1000) > 0) {
            this.F(buk2);
        }
        if ((gpo2.aGI & 0x2000) > 0) {
            this.h(buk2, gpo2.cRs);
        }
        if ((gpo2.aGI & 0x8000) > 0) {
            this.a(buk2, gpo2.cRs, gpo2.cRt);
        }
    }

    private void e(buk buk2, int n2) {
        assert (buk2 != null);
        assert (n2 >= 0);
        if (buk2.Xa()) {
            dkh.c(5, "SFInventoryPlayerClient", "attachInventoryItem() Item " + buk2.getGUID() + " is already attached.");
            return;
        }
        buk2.jq(n2);
        if (this.Initialized && this.aYl()) {
            hbe[] hbeArray = new hbe[]{new lns(buk2.getDisplayName())};
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_ATTACHED, hbeArray);
        }
        if (lft.Jh(buk2.br())) {
            this.kBf.apk();
        }
    }

    private void f(buk buk2, int n2) {
        assert (buk2 != null);
        assert (n2 >= 0);
        if (!buk2.Xb()) {
            this.h(buk2, n2);
            return;
        }
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(buk2.WR());
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            dkh.c(5, "SFInventoryPlayerClient", "changeEnchantmentSlot() Item " + buk2.getGUID() + " has invalid slotnumber: " + buk2.WR());
            return;
        }
        dix dix2 = (dix)this.iEV.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
        if (dix2 == null) {
            dkh.c(5, "SFInventoryPlayerClient", "changeEnchantmentSlot() EnchantmentSlot " + (Object)((Object)sFEnchantmentConstants$EnchantmentSlotTypes) + " was not found.");
            dkh.c(5, "SFInventoryPlayerClient", "changeEnchantmentSlot() " + buk2);
            return;
        }
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes2 = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(n2);
        if (sFEnchantmentConstants$EnchantmentSlotTypes2 == null) {
            dkh.c(5, "SFInventoryPlayerClient", "changeEnchantmentSlot() Invalid slotnumber provided: " + n2);
            return;
        }
        dix dix3 = (dix)this.iEV.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes2);
        if (dix3 == null) {
            dkh.c(5, "SFInventoryPlayerClient", "changeEnchantmentSlot() EnchantmentSlot " + (Object)((Object)sFEnchantmentConstants$EnchantmentSlotTypes2) + " was not found.");
            dkh.c(5, "SFInventoryPlayerClient", "changeEnchantmentSlot() " + buk2);
            return;
        }
        if (dix3.esB != null) {
            this.G(dix3.esB);
        }
        dix2.esB = null;
        dix3.esB = buk2;
        buk2.jp(n2);
    }

    private void g(buk buk2, int n2) {
        assert (buk2 != null);
        assert (n2 >= 0);
        if (!buk2.Xa()) {
            dkh.c(5, "SFInventoryPlayerClient", "changeLayerSlot() Item " + buk2.getGUID() + " is not attached.");
            return;
        }
        buk2.jq(n2);
    }

    private void a(buk buk2, int n2, int n3) {
        assert (buk2 != null);
        assert (n2 >= 0 || n3 >= 0);
        if (n2 >= 0) {
            assert (n3 < 0);
            this.f(buk2, n2);
        }
        if (n3 >= 0) {
            assert (n2 < 0);
            this.g(buk2, n3);
        }
        this.b(1, buk2);
    }

    private void h(buk buk2, int n2) {
        assert (buk2 != null);
        assert (n2 >= 0);
        if (buk2.Xb()) {
            dkh.c(5, "SFInventoryPlayerClient", "depositInventoryItem() Item " + buk2.getGUID() + " is already deposited.");
            return;
        }
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(n2);
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            dkh.c(5, "SFInventoryPlayerClient", "depositInventoryItem() Invalid slotnumber provided: " + n2);
            return;
        }
        dix dix2 = (dix)this.iEV.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
        if (dix2 == null) {
            dkh.c(5, "SFInventoryPlayerClient", "depositInventoryItem() EnchantmentSlot " + (Object)((Object)sFEnchantmentConstants$EnchantmentSlotTypes) + " was not found.");
            dkh.c(5, "SFInventoryPlayerClient", "depositInventoryItem() " + buk2);
            return;
        }
        if (dix2.esB != null) {
            dkh.c(5, "SFInventoryPlayerClient", "depositInventoryItem() An item is already deposited in slot " + (Object)((Object)sFEnchantmentConstants$EnchantmentSlotTypes));
            dkh.c(5, "SFInventoryPlayerClient", "depositInventoryItem() " + dix2.esB);
            return;
        }
        dix2.esB = buk2;
        buk2.jp(n2);
    }

    private void E(buk buk2) {
        assert (buk2 != null);
        if (!buk2.Xa()) {
            dkh.c(5, "SFInventoryPlayerClient", "detachInventoryItem() Item " + buk2.getGUID() + " is not attached.");
            return;
        }
        buk2.Xe();
        if (this.Initialized && this.aYl()) {
            hbe[] hbeArray = new hbe[]{new lns(buk2.getDisplayName())};
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_DETACHED, hbeArray);
        }
        if (lft.Jh(buk2.br())) {
            this.kBf.apk();
        }
    }

    private void e(buk buk2, boolean bl2) {
        assert (buk2 != null);
        if (!this.Initialized || this.fGQ == null) {
            buk2.dG(true);
            return;
        }
        if (buk2.Xc()) {
            boolean bl3 = ResourceTree.isDescendant(buk2.br(), lft.lcr);
            drx drx2 = (drx)this.fGQ;
            if (bl3) {
                drx2.h(buk2);
            } else {
                drx2.j(buk2);
            }
        }
        buk2.dG(true);
        this.b(1, buk2);
        if (this.Initialized && this.aYl() && !bl2) {
            hbe[] hbeArray = new hbe[]{new lns(buk2.getDisplayName())};
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_SHEATHED, hbeArray);
        }
    }

    private void F(buk buk2) {
        assert (buk2 != null);
        if (this.fGQ == null) {
            buk2.dG(false);
            return;
        }
        buk2.dG(false);
        drx drx2 = (drx)this.fGQ;
        if (ResourceTree.isDescendant(buk2.br(), lft.lcr)) {
            drx2.i(buk2);
        } else {
            drx2.k(buk2);
        }
        this.b(1, buk2);
        if (this.Initialized && this.aYl()) {
            hbe[] hbeArray = new hbe[]{new lns(buk2.getDisplayName())};
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_UNSHEATHED, hbeArray);
        }
    }

    private void G(buk buk2) {
        assert (buk2 != null);
        if (!buk2.Xb()) {
            dkh.c(5, "SFInventoryPlayerClient", "withdrawInventoryItem() Item " + buk2.getGUID() + " is not deposited.");
            return;
        }
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(buk2.WR());
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            dkh.c(5, "SFInventoryPlayerClient", "withdrawInventoryItem() Invalid slotnumber provided: " + buk2.WR());
            return;
        }
        dix dix2 = (dix)this.iEV.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
        if (dix2 == null) {
            dkh.c(5, "SFInventoryPlayerClient", "withdrawInventoryItem() EnchantmentSlot " + (Object)((Object)sFEnchantmentConstants$EnchantmentSlotTypes) + " was not found.");
            dkh.c(5, "SFInventoryPlayerClient", "withdrawInventoryItem() " + buk2);
            return;
        }
        if (dix2.esB == null) {
            dkh.c(5, "SFInventoryPlayerClient", "withdrawInventoryItem() No item is deposited in slot " + (Object)((Object)sFEnchantmentConstants$EnchantmentSlotTypes));
            return;
        }
        if (!dix2.esB.getGUID().equals(buk2.getGUID())) {
            dkh.c(5, "SFInventoryPlayerClient", "withdrawInventoryItem() Slot.Item=" + dix2.esB.getGUID());
            dkh.c(5, "SFInventoryPlayerClient", "withdrawInventoryItem() InventoryItem=" + buk2.getGUID());
            return;
        }
        dix2.esB = null;
        buk2.Xd();
    }
}

