// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants$EnchantmentSlotTypes;
import spenefett.gamelogic.framework.object.inventory.SFItemBaseManager;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cdw
extends cdc
implements cdv {
    private Map opf = new EnumMap(SFEnchantmentConstants$EnchantmentSlotTypes.class);
    private boolean opg = true;
    private boolean oph = false;

    public cdw() {
        this.aan(this.opf);
    }

    public final void alg(boolean bl) {
        this.opg = bl;
    }

    public final void alh(boolean bl) {
        this.oph = bl;
    }

    @Override
    public final cdi fpf() {
        return this.aad(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
    }

    @Override
    public cdi fpg() {
        return this.aad(SFPaperdollConstants$LayerTypes.LAYER_FIGURINE);
    }

    @Override
    public cdi fph() {
        return this.aad(SFPaperdollConstants$LayerTypes.LAYER_RUNE_BOOK);
    }

    @Override
    public final boolean fpi() {
        return false;
    }

    @Override
    public int fpj() {
        SFItemBaseManager sFItemBaseManager = this.fmi();
        if (sFItemBaseManager == null) {
            return 0;
        }
        cem cem2 = sFItemBaseManager.frh();
        if (cem2 == null) {
            return 0;
        }
        List list = cem2.frv();
        if (list == null) {
            return 0;
        }
        int n = 0;
        for (cem cem3 : list) {
            cdi cdi2;
            if (cem3 == null || !(cem3.frw() instanceof cdi) || !SFPaperdollConstants$LayerTypes.isArmorLayer((cdi2 = (cdi)cem3.frw()).fnn())) continue;
            njb njb2 = (njb)SFGamelogicInfo.sby().dxj(cdi2.getResourceType());
            float f = cdi2.foh();
            n = (int)((float)n + njb2.sjg());
            n = SFResourceConstants.aba(n, f);
        }
        return n;
    }

    @Override
    public int fpk() {
        cdi cdi2 = this.fpf();
        if (cdi2 == null) {
            return 0;
        }
        dex dex2 = (dex)SFGamelogicInfo.scr().get(cdi2.getResourceName());
        if (dex2 == null) {
            return 0;
        }
        float f = cdi2.foh();
        float f2 = dex2.vkr;
        int n = SFResourceConstants.akd(f2);
        n = SFResourceConstants.aba(n, f);
        return n;
    }

    @Override
    public int ace(List list) {
        int n = 0;
        return n;
    }

    @Override
    public int axk() {
        int n = 0;
        return SFResourceConstants.buy(n);
    }

    @Override
    public int fpl() {
        int n = 0;
        return n;
    }

    @Override
    public final ccw aac(SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes) {
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            nhv.aav(5, "SFInventoryPlayerClient", "getEnchantmentSlot() SlotType is null.");
            return null;
        }
        ccw ccw2 = (ccw)this.opf.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
        if (ccw2 == null) {
            nhv.aav(5, "SFInventoryPlayerClient", "getEnchantmentSlot() SlotType '" + String.valueOf((Object)sFEnchantmentConstants$EnchantmentSlotTypes) + "' was not found.");
            return null;
        }
        return ccw2;
    }

    public final cdi aad(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (this.Initialized);
        assert (sFPaperdollConstants$LayerTypes != null);
        List list = this.oie.frh().frv();
        if (list != null) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                cem cem2 = (cem)list.get(i);
                cdi cdi2 = (cdi)cem2.frw();
                if (cdi2.fnn() != sFPaperdollConstants$LayerTypes) continue;
                return cdi2;
            }
        }
        return null;
    }

    @Override
    protected final void aaa(cdi cdi2, ato ato2) {
        assert (cdi2 != null);
        assert (ato2 != null);
        if ((ato2.goz & 0x200) > 0) {
            assert (ato2.gpe >= 0);
            this.aac(cdi2, ato2.gpe);
        }
        if ((ato2.goz & 0x2000) > 0) {
            assert (ato2.gpg >= 0);
            this.aaf(cdi2, ato2.gpg);
        }
        if ((ato2.goz & 0x1000) > 0) {
            this.aay(cdi2);
        }
    }

    @Override
    protected final void aak(cdi cdi2) {
        assert (cdi2 != null);
        if (cdi2.foa()) {
            this.aaa(cdi2, false);
        }
        if (cdi2.dpb()) {
            this.aax(cdi2);
        }
        if (cdi2.fny()) {
            this.aaz(cdi2);
        }
    }

    @Override
    protected final void aab(asq[] asqArray) {
        int n;
        assert (asqArray != null);
        List list = null;
        List list2 = null;
        List list3 = null;
        ato ato2 = null;
        int n2 = asqArray.length;
        for (n = 0; n < n2; ++n) {
            if (asqArray[n] == null) {
                nhv.aav(5, "SFInventoryPlayerClient", "checkPropertyUpdates() PropertyUpdate " + n + " is null.");
                assert (false);
                continue;
            }
            if (asqArray[n].dhv < 160) {
                super.aaa(asqArray[n]);
                continue;
            }
            if (asqArray[n] instanceof ato) {
                ato ato3 = (ato)asqArray[n];
                if ((ato3.goz & 4) > 0) {
                    if (list2 == null) {
                        list2 = ner.dwb(5);
                    }
                    list2.add(ato3);
                    continue;
                }
                if ((ato3.goz & 0x800) > 0) {
                    SFGUID sFGUID = this.asb(ato3.GUID);
                    cdi cdi2 = this.ase(sFGUID);
                    if (cdi2 != null && cdi2.foa()) {
                        assert (ato2 == null);
                        ato2 = ato3;
                        continue;
                    }
                } else if (this.Initialized && (ato3.goz & 0x4000) > 0) {
                    if (list3 == null) {
                        list3 = ner.dwb(5);
                    }
                    list3.add(ato3);
                    continue;
                }
                if (list == null) {
                    list = ner.dwb(5);
                }
                list.add(ato3);
                continue;
            }
            this.aaa(asqArray[n]);
        }
        if (list2 != null) {
            Collections.reverse(list2);
            n2 = list2.size();
            for (n = 0; n < n2; ++n) {
                this.aaa((asq)list2.get(n));
            }
        }
        if (list3 != null) {
            n2 = list3.size();
            for (n = 0; n < n2; ++n) {
                this.aaa((asq)list3.get(n));
            }
        }
        if (ato2 != null) {
            this.aaa(ato2);
        }
        if (list != null) {
            n2 = list.size();
            for (n = 0; n < n2; ++n) {
                this.aaa((asq)list.get(n));
            }
        }
    }

    @Override
    protected final void fmp() {
        assert (this.Initialized);
        super.fmp();
        if (this.oie.frh().frx()) {
            List list = this.oie.frh().frv();
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                cem cem2 = (cem)list.get(i);
                cdi cdi2 = (cdi)cem2.frw();
                if (!cdi2.foa()) continue;
                cdi2.afc(true);
                this.aay(cdi2);
            }
        }
    }

    @Override
    protected final boolean fmt() {
        return !this.opg && this.oph;
    }

    @Override
    protected final void aab(cdi cdi2, ato ato2) {
        assert (cdi2 != null);
        assert (ato2 != null);
        super.aab(cdi2, ato2);
        if ((ato2.goz & 0x800) > 0) {
            boolean bl = (ato2.goz & 0x200) > 0;
            this.aaa(cdi2, bl);
        }
        if ((ato2.goz & 0x400) > 0) {
            this.aax(cdi2);
        }
        if ((ato2.goz & 0x4000) > 0) {
            this.aaz(cdi2);
        }
        if ((ato2.goz & 0x200) > 0) {
            this.aac(cdi2, ato2.gpe);
        }
        if ((ato2.goz & 0x1000) > 0) {
            this.aay(cdi2);
        }
        if ((ato2.goz & 0x2000) > 0) {
            this.aaf(cdi2, ato2.gpg);
        }
        if ((ato2.goz & 0x8000) > 0) {
            this.aab(cdi2, ato2.gpg, ato2.gpe);
        }
    }

    private void aac(cdi cdi2, int n) {
        css css2;
        assert (cdi2 != null);
        assert (n >= 0);
        if (cdi2.dpb()) {
            nhv.aav(5, "SFInventoryPlayerClient", "attachInventoryItem() Item " + String.valueOf(cdi2.getGUID()) + " is already attached.");
            return;
        }
        cdi2.amj(n);
        if (SFResourceConstants.brk(cdi2.getResourceType())) {
            this.oie.frl();
        }
        if (SFResourceConstants.bqy(cdi2.getResourceType())) {
            this.fmi().frn();
        }
        if ((css2 = (css)this.oid) == null) {
            return;
        }
        if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.uja)) {
            css2.acb(cdi2);
        }
    }

    private void aad(cdi cdi2, int n) {
        assert (cdi2 != null);
        assert (n >= 0);
        if (!cdi2.fny()) {
            this.aaf(cdi2, n);
            return;
        }
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(cdi2.cbk());
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            nhv.aav(5, "SFInventoryPlayerClient", "changeEnchantmentSlot() Item " + String.valueOf(cdi2.getGUID()) + " has invalid slotnumber: " + cdi2.cbk());
            return;
        }
        ccw ccw2 = (ccw)this.opf.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
        if (ccw2 == null) {
            nhv.aav(5, "SFInventoryPlayerClient", "changeEnchantmentSlot() EnchantmentSlot " + String.valueOf((Object)sFEnchantmentConstants$EnchantmentSlotTypes) + " was not found.");
            nhv.aav(5, "SFInventoryPlayerClient", "changeEnchantmentSlot() " + String.valueOf(cdi2));
            return;
        }
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes2 = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(n);
        if (sFEnchantmentConstants$EnchantmentSlotTypes2 == null) {
            nhv.aav(5, "SFInventoryPlayerClient", "changeEnchantmentSlot() Invalid slotnumber provided: " + n);
            return;
        }
        ccw ccw3 = (ccw)this.opf.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes2);
        if (ccw3 == null) {
            nhv.aav(5, "SFInventoryPlayerClient", "changeEnchantmentSlot() EnchantmentSlot " + String.valueOf((Object)sFEnchantmentConstants$EnchantmentSlotTypes2) + " was not found.");
            nhv.aav(5, "SFInventoryPlayerClient", "changeEnchantmentSlot() " + String.valueOf(cdi2));
            return;
        }
        if (ccw3.ohr != null) {
            this.aaz(ccw3.ohr);
        }
        ccw2.ohr = null;
        ccw3.ohr = cdi2;
        cdi2.amk(n);
    }

    private void aae(cdi cdi2, int n) {
        assert (cdi2 != null);
        assert (n >= 0);
        if (!cdi2.dpb()) {
            nhv.aav(5, "SFInventoryPlayerClient", "changeLayerSlot() Item " + String.valueOf(cdi2.getGUID()) + " is not attached.");
            return;
        }
        cdi2.amj(n);
    }

    private void aab(cdi cdi2, int n, int n2) {
        assert (cdi2 != null);
        assert (n >= 0 || n2 >= 0);
        if (n >= 0) {
            assert (n2 < 0);
            this.aad(cdi2, n);
        }
        if (n2 >= 0) {
            assert (n < 0);
            this.aae(cdi2, n2);
        }
        this.aab(1, cdi2);
    }

    private void aaf(cdi cdi2, int n) {
        assert (cdi2 != null);
        assert (n >= 0);
        if (cdi2.fny()) {
            nhv.aav(5, "SFInventoryPlayerClient", "depositInventoryItem() Item " + String.valueOf(cdi2.getGUID()) + " is already deposited.");
            return;
        }
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(n);
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            nhv.aav(5, "SFInventoryPlayerClient", "depositInventoryItem() Invalid slotnumber provided: " + n);
            return;
        }
        ccw ccw2 = (ccw)this.opf.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
        if (ccw2 == null) {
            nhv.aav(5, "SFInventoryPlayerClient", "depositInventoryItem() EnchantmentSlot " + String.valueOf((Object)sFEnchantmentConstants$EnchantmentSlotTypes) + " was not found.");
            nhv.aav(5, "SFInventoryPlayerClient", "depositInventoryItem() " + String.valueOf(cdi2));
            return;
        }
        if (ccw2.ohr != null) {
            nhv.aav(5, "SFInventoryPlayerClient", "depositInventoryItem() An item is already deposited in slot " + String.valueOf((Object)sFEnchantmentConstants$EnchantmentSlotTypes));
            nhv.aav(5, "SFInventoryPlayerClient", "depositInventoryItem() " + String.valueOf(ccw2.ohr));
            return;
        }
        ccw2.ohr = cdi2;
        cdi2.amk(n);
    }

    private void aax(cdi cdi2) {
        assert (cdi2 != null);
        if (!cdi2.dpb()) {
            nhv.aav(5, "SFInventoryPlayerClient", "detachInventoryItem() Item " + String.valueOf(cdi2.getGUID()) + " is not attached.");
            return;
        }
        cdi2.foc();
        if (SFResourceConstants.brk(cdi2.getResourceType())) {
            this.oie.frl();
        }
        if (SFResourceConstants.bqy(cdi2.getResourceType())) {
            this.fmi().frn();
        }
    }

    private void aaa(cdi cdi2, boolean bl) {
        assert (cdi2 != null);
        if (!this.Initialized || this.oid == null) {
            cdi2.afc(true);
            return;
        }
        if (cdi2.foa()) {
            boolean bl2 = ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.urk);
            css css2 = (css)this.oid;
            if (bl2) {
                css2.acd(cdi2);
            } else {
                css2.acf(cdi2);
            }
        }
        cdi2.afc(true);
        this.aab(1, cdi2);
    }

    private void aay(cdi cdi2) {
        assert (cdi2 != null);
        if (this.oid == null) {
            cdi2.afc(false);
            return;
        }
        cdi2.afc(false);
        css css2 = (css)this.oid;
        if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.urk)) {
            css2.ace(cdi2);
        } else {
            css2.acg(cdi2);
        }
        this.aab(1, cdi2);
    }

    private void aaz(cdi cdi2) {
        assert (cdi2 != null);
        if (!cdi2.fny()) {
            nhv.aav(5, "SFInventoryPlayerClient", "withdrawInventoryItem() Item " + String.valueOf(cdi2.getGUID()) + " is not deposited.");
            return;
        }
        SFEnchantmentConstants$EnchantmentSlotTypes sFEnchantmentConstants$EnchantmentSlotTypes = SFEnchantmentConstants$EnchantmentSlotTypes.getEnchantmentSlotType(cdi2.cbk());
        if (sFEnchantmentConstants$EnchantmentSlotTypes == null) {
            nhv.aav(5, "SFInventoryPlayerClient", "withdrawInventoryItem() Invalid slotnumber provided: " + cdi2.cbk());
            return;
        }
        ccw ccw2 = (ccw)this.opf.get((Object)sFEnchantmentConstants$EnchantmentSlotTypes);
        if (ccw2 == null) {
            nhv.aav(5, "SFInventoryPlayerClient", "withdrawInventoryItem() EnchantmentSlot " + String.valueOf((Object)sFEnchantmentConstants$EnchantmentSlotTypes) + " was not found.");
            nhv.aav(5, "SFInventoryPlayerClient", "withdrawInventoryItem() " + String.valueOf(cdi2));
            return;
        }
        if (ccw2.ohr == null) {
            nhv.aav(5, "SFInventoryPlayerClient", "withdrawInventoryItem() No item is deposited in slot " + String.valueOf((Object)sFEnchantmentConstants$EnchantmentSlotTypes));
            return;
        }
        if (!ccw2.ohr.getGUID().equals(cdi2.getGUID())) {
            nhv.aav(5, "SFInventoryPlayerClient", "withdrawInventoryItem() Slot.Item=" + String.valueOf(ccw2.ohr.getGUID()));
            nhv.aav(5, "SFInventoryPlayerClient", "withdrawInventoryItem() InventoryItem=" + String.valueOf(cdi2.getGUID()));
            return;
        }
        ccw2.ohr = null;
        cdi2.fob();
    }
}

