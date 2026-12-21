// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.inventory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFItemBaseManager$SpecialNodes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class SFItemBaseManager {
    public static final boolean oqq = false;
    private final cdb oqr;
    private final Map oqs = ner.rzk();
    private cem[] oqt = null;
    private final Map oqu = ner.rzk();

    public SFItemBaseManager(cdb cdb2, boolean bl, boolean bl2) {
        this.oqr = cdb2;
        this.aaj(bl, bl2);
    }

    public final Map fqr() {
        return this.oqs;
    }

    public final float fqs() {
        if (this.frh() == null) {
            nhv.aav(5, "SFItemBaseManager", "computeEncumbranceOfAttachedItems() PaperdollContainerNode is null.");
            return 0.0f;
        }
        if (!this.frh().frx()) {
            return 0.0f;
        }
        float f = 0.0f;
        List list = this.frh().frv();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            cem cem2 = (cem)list.get(i);
            cdi cdi2 = (cdi)cem2.frw();
            f += cdi2.adf(768);
        }
        return f;
    }

    public final BigDecimal aaa(cdi cdi2, int n, float f, boolean bl) {
        List list;
        BigDecimal bigDecimal;
        assert (cdi2 != null);
        assert (n > 0);
        assert (n <= cdi2.byd());
        assert (f > 0.0f);
        if (!SFResourceConstants.brb(cdi2.getResourceType())) {
            if (bl) {
                ((cdx)this.oqr).abl(cdi2);
            }
            return new BigDecimal("0");
        }
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(cdi2.getResourceType());
        if (njb2.sjg() <= 0.0f) {
            nhv.aav(5, "SFItemBaseManager", "computeItemPrice() Resource '" + cdi2.getResourceName() + "' has invalid basecostvalue.");
            if (bl) {
                ((cdx)this.oqr).abl(cdi2);
            }
            return new BigDecimal("0");
        }
        f = 0.2f;
        if (cdi2.wvw()) {
            bigDecimal = new BigDecimal(Float.toString(njb2.sjg() * f * cdi2.foh()));
            if ((bigDecimal = bigDecimal.multiply(new BigDecimal(n))).compareTo(new BigDecimal("0")) < 0) {
                if (bl) {
                    ((cdx)this.oqr).abl(cdi2);
                }
                return new BigDecimal("0");
            }
        } else {
            bigDecimal = new BigDecimal(Float.toString(njb2.sjg() * f));
            if ((bigDecimal = bigDecimal.multiply(new BigDecimal(n))).compareTo(new BigDecimal("0")) < 0) {
                if (bl) {
                    ((cdx)this.oqr).abl(cdi2);
                }
                return new BigDecimal("0");
            }
        }
        if (bigDecimal.compareTo(new BigDecimal("0")) < 0) {
            nhv.aav(5, "SFItemBaseManager", "computeItemPrice() ItemPrice=" + String.valueOf(bigDecimal) + " for " + String.valueOf(cdi2));
            if (bl) {
                ((cdx)this.oqr).abl(cdi2);
            }
            return new BigDecimal("0");
        }
        if (cdi2.fnx() && cdi2.fqo().frx() && (list = cdi2.fqo().fry()) != null) {
            for (cem cem2 : list) {
                cdi cdi3 = (cdi)cem2.frw();
                if (cdi3.abj(false, false)) {
                    if (!bl) continue;
                    ((cdx)this.oqr).abl(cdi3);
                    continue;
                }
                bigDecimal = bigDecimal.add(this.aaa(cdi3, cdi3.byd(), f, bl));
            }
        }
        return bigDecimal;
    }

    public final void aaa(SFItemBaseManager sFItemBaseManager) {
        assert (sFItemBaseManager != null);
        assert (this.fri() != null);
        cem cem2 = sFItemBaseManager.fri();
        this.aaa(this.fri(), cem2, sFItemBaseManager);
    }

    public final cfc atj(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFItemBaseManager", "createTreePath() ItemGUID is null.");
            return null;
        }
        cem cem2 = this.atn(sFGUID);
        if (cem2 == null) {
            nhv.aav(5, "SFItemBaseManager", "createTreePath() Item " + String.valueOf(sFGUID) + " was not found.");
            return null;
        }
        return cem2.fsa();
    }

    public final Map atk(SFGUID sFGUID) {
        Object object;
        if (sFGUID == null) {
            nhv.aav(5, "SFItemBaseManager", "getContainerItems() ItemGUID is null.");
            return null;
        }
        cem cem2 = this.atn(sFGUID);
        if (cem2 == null) {
            nhv.aav(5, "SFItemBaseManager", "getContainerItems() Item " + String.valueOf(sFGUID) + " was not found.");
            return null;
        }
        assert (cem2.frw() != null);
        if (cem2.frw() instanceof cco) {
            object = (cco)cem2.frw();
            if (!(object instanceof cct || object instanceof ccu || object instanceof cex || object instanceof cew || object instanceof cez)) {
                nhv.aav(5, "SFItemBaseManager", "getContainerItems() ContainerItem has invalid type: " + cem2.frw().getClass().getName());
                return null;
            }
        } else if (cem2.frw() instanceof cdi) {
            object = (cdi)cem2.frw();
            if (!((cdi)object).fnx()) {
                nhv.aav(5, "SFItemBaseManager", "getContainerItems() Item " + String.valueOf(sFGUID) + " is not a container but: '" + ((cdi)object).getResourceName() + "'");
                return null;
            }
        } else {
            nhv.aav(5, "SFItemBaseManager", "getContainerItems() Item has invalid type: " + cem2.frw().getClass().getName());
            return null;
        }
        object = ner.rzk();
        if (cem2.frx()) {
            for (cem cem3 : cem2.frv()) {
                if (cem3.frw() instanceof cdi) {
                    cdi cdi2 = (cdi)cem3.frw();
                    object.put(cem3.frw().getGUID(), cdi2.fnq());
                    continue;
                }
                if (cem3.frw() instanceof cen) {
                    object.put(cem3.frw().getGUID(), (cfh)((Object)cem3.frw()));
                    continue;
                }
                if (cem3.frw() instanceof cco) continue;
                if (cem3.frw() instanceof cfb) {
                    object.put(cem3.frw().getGUID(), (cfh)((Object)cem3.frw()));
                    continue;
                }
                nhv.aav(5, "SFItemBaseManager", "getContainerItems() Item " + String.valueOf(cem3.frw().getGUID()) + " has invalid type: " + cem3.frw().getClass().getName());
            }
        }
        return object;
    }

    public final Map aaj(SFGUID sFGUID, float f) {
        if (sFGUID == null) {
            nhv.aav(5, "SFItemBaseManager", "getDynamicContainerItems() DynamicContainerGUID is null.");
            return null;
        }
        cem cem2 = this.frb();
        if (cem2 == null) {
            nhv.aav(5, "SFItemBaseManager", "getDynamicContainerItems() Could not find dynamic container " + String.valueOf(sFGUID));
            return null;
        }
        assert (cem2.frw() != null);
        assert (cem2.frw() instanceof cct);
        if (!cem2.frw().getGUID().equals(sFGUID)) {
            nhv.aav(5, "SFItemBaseManager", "getDynamicContainerItems() DynamicContainer.GUID=" + String.valueOf(cem2.frw().getGUID()));
            nhv.aav(5, "SFItemBaseManager", "getDynamicContainerItems() DynamicContainerGUID=" + String.valueOf(sFGUID));
            return null;
        }
        Map map2 = ner.rzk();
        SFGUID sFGUID2 = this.fri().frw().getGUID();
        if (cem2.frx()) {
            List list = cem2.frv();
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                cem cem3 = (cem)list.get(i);
                if (cem3.frw() instanceof cdi) {
                    cdi cdi2 = (cdi)cem3.frw();
                    cfl cfl2 = cdi2.fnq();
                    float f2 = this.aaa(cdi2, cdi2.byd(), f, false).floatValue();
                    cfl2.aac(1552, f2);
                    map2.put(cem3.frw().getGUID(), cfl2);
                    continue;
                }
                nhv.aav(5, "SFItemBaseManager", "getDynamicContainerItems() Item " + String.valueOf(cem3.frw().getGUID()) + " has invalid type: " + cem3.frw().getClass().getName());
            }
        }
        return map2;
    }

    public final Map fqt() {
        float f = 0.0f;
        if (this.oqr instanceof cdc) {
            f = ((cdc)this.oqr).fms();
        }
        Map map2 = ner.rzk();
        for (cem cem2 : this.oqs.values()) {
            if (cem2.frw() instanceof cco) continue;
            if (cem2.frw() instanceof cdi) {
                cdi cdi2 = (cdi)cem2.frw();
                cfl cfl2 = cdi2.fnq();
                map2.put(cem2.frw().getGUID(), cfl2);
                if (!(f > 0.0f) || !cem2.fse()) continue;
                float f2 = this.aaa(cdi2, cdi2.byd(), f, false).floatValue();
                cfl2.aac(1552, f2);
                continue;
            }
            if (cem2.frw() instanceof cen) {
                map2.put(cem2.frw().getGUID(), (cfh)((Object)cem2.frw()));
                continue;
            }
            if (cem2.frw() instanceof cfb) {
                map2.put(cem2.frw().getGUID(), (cfh)((Object)cem2.frw()));
                continue;
            }
            nhv.aav(5, "SFItemBaseManager", "getInventoryItems() " + String.valueOf(cem2.frw().getGUID()) + " has invalid type: " + cem2.frw().getClass().getName());
        }
        return map2;
    }

    public final void fqu() {
        this.oqs.clear();
        this.fqv();
    }

    private void aaa(cem cem2, cem cem3, SFItemBaseManager sFItemBaseManager) {
        assert (cem2 != null);
        assert (cem3 != null);
        assert (sFItemBaseManager != null);
        if (!cem2.frx()) {
            return;
        }
        List list = cem2.frv();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            cem cem4 = (cem)list.get(i);
            if (cem4.frw() instanceof cco) continue;
            cem cem5 = cem4.frz();
            sFItemBaseManager.aab(cem5, cem3);
            if (!cem4.frx()) continue;
            this.aaa(cem4, cem5, sFItemBaseManager);
        }
    }

    private void aaj(boolean bl, boolean bl2) {
        assert (this.oqt == null);
        cez cez2 = new cez();
        cez2.ath(null);
        cem cem2 = new cem();
        cem2.aab(cez2);
        cez2.aab(cem2);
        this.oqt = bl ? new cem[SFItemBaseManager$SpecialNodes.values().length] : new cem[1];
        this.oqt[SFItemBaseManager$SpecialNodes.ROOT_CONTAINER.ordinal()] = cem2;
        if (bl2) {
            ccu ccu2 = new ccu();
            ccu2.ath(null);
            cex cex2 = new cex();
            cex2.ath(null);
            int n = SFItemBaseManager$SpecialNodes.ENCHANTMENT_CONTAINER.ordinal();
            this.oqt[n] = new cem();
            this.oqt[n].aab(ccu2);
            ccu2.aab(this.oqt[n]);
            cem2.aaj(this.oqt[n]);
            n = SFItemBaseManager$SpecialNodes.RESEARCH_CONTAINER.ordinal();
            this.oqt[n] = new cem();
            this.oqt[n].aab(cex2);
            cex2.aab(this.oqt[n]);
            cem2.aaj(this.oqt[n]);
            cew cew2 = new cew();
            cew2.ath(null);
            n = SFItemBaseManager$SpecialNodes.PAPERDOLL_CONTAINER.ordinal();
            this.oqt[n] = new cem();
            this.oqt[n].aab(cew2);
            cew2.aab(this.oqt[n]);
            cem2.aaj(this.oqt[n]);
        }
    }

    private void fqv() {
        int n;
        assert (this.oqt != null);
        assert (this.oqt[0] != null);
        assert (this.oqt[0].frw().getGUID() != null);
        SFGUID[] sFGUIDArray = new SFGUID[this.oqt.length];
        int n2 = sFGUIDArray.length;
        for (n = 0; n < n2; ++n) {
            if (this.oqt[n] == null) continue;
            sFGUIDArray[n] = this.oqt[n].frw().getGUID();
        }
        n = this.oqt.length > 1 ? 1 : 0;
        this.oqt = null;
        this.aaj(n != 0, n != 0);
        int n3 = sFGUIDArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            if (this.oqt[n2] == null) continue;
            this.oqt[n2].frw().ath(sFGUIDArray[n2]);
        }
    }

    public final boolean aab(cem cem2, cem cem3) {
        if (cem2 == null) {
            nhv.aav(5, "SFItemBaseManager", "addItemNode() ItemNode is null.");
            return false;
        }
        if (cem3 == null) {
            nhv.aav(5, "SFItemBaseManager", "addItemNode() ContainerNode is null.");
            return false;
        }
        assert (cem2.frw() != null);
        assert (cem2.frw().getGUID() != null);
        SFGUID sFGUID = cem2.frw().getGUID();
        if (this.atl(sFGUID)) {
            nhv.aav(5, "SFItemBaseManager", "addItemNode() ItemNode " + String.valueOf(sFGUID) + " has already been added.");
            return false;
        }
        boolean bl = cem3.aaj(cem2);
        if (bl) {
            this.oqs.put(sFGUID, cem2);
        }
        return bl;
    }

    public final boolean abt(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        cdi cdi2 = (cdi)this.atm(sFGUID2);
        if (cdi2 == null) {
            nhv.aav(5, "SFItemBaseManager", "canItemChangeSlot() Could not find item " + String.valueOf(sFGUID2));
            return false;
        }
        if (this.atp(sFGUID)) {
            if (SFResourceConstants.bve(cdi2.getResourceType())) {
                return true;
            }
        } else if (this.atq(sFGUID)) {
            if (cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_RINGS) {
                return true;
            }
            if (cdi2.fnn() == SFPaperdollConstants$LayerTypes.LAYER_RUNE_BOOK) {
                return true;
            }
        }
        return false;
    }

    public final boolean atl(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFItemBaseManager", "containsItemNode() ItemGUID is null.");
            return false;
        }
        int n = this.oqt.length;
        for (int i = 0; i < n; ++i) {
            if (this.oqt[i] == null || this.oqt[i].frw().getGUID() == null || !this.oqt[i].frw().getGUID().equals(sFGUID)) continue;
            return true;
        }
        return this.oqs.containsKey(sFGUID);
    }

    public final ceh atm(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFItemBaseManager", "getItemBase() ItemGUID is null.");
            return null;
        }
        cem cem2 = this.atn(sFGUID);
        if (cem2 == null) {
            return null;
        }
        return cem2.frw();
    }

    public final cej[] fqw() {
        if (this.oqs.isEmpty()) {
            return new cej[0];
        }
        ArrayList arrayList = ner.dwb(5);
        for (cem cem2 : this.oqs.values()) {
            if (!(cem2.frw() instanceof cdi)) continue;
            cdi cdi2 = (cdi)cem2.frw();
            arrayList.add(cdi2.fnr());
        }
        cej[] cejArray = new cej[arrayList.size()];
        arrayList.toArray(cejArray);
        return cejArray;
    }

    public final cej[] aai(SFGUID[] sFGUIDArray) {
        cej[] cejArray = new cej[sFGUIDArray.length];
        if (this.oqs.isEmpty()) {
            return cejArray;
        }
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            cem cem2 = (cem)this.oqs.get(sFGUIDArray[i]);
            if (cem2 == null) {
                nhv.aav(5, "SFItemBaseManager", "getItemInfos() Could not find item " + String.valueOf(sFGUIDArray[i]));
                continue;
            }
            if (cem2.frw() instanceof cdi) {
                cdi cdi2 = (cdi)cem2.frw();
                cejArray[i] = cdi2.fnr();
                continue;
            }
            nhv.aav(5, "SFItemBaseManager", "getItemInfos() Item " + String.valueOf(sFGUIDArray[i]) + " is not an inventoryitem: " + String.valueOf(cem2));
        }
        return cejArray;
    }

    public final cem atn(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFItemBaseManager", "getItemNode() ItemGUID is null.");
            return null;
        }
        int n = this.oqt.length;
        for (int i = 0; i < n; ++i) {
            if (this.oqt[i] == null || this.oqt[i].frw().getGUID() == null || !this.oqt[i].frw().getGUID().equals(sFGUID)) continue;
            return this.oqt[i];
        }
        return (cem)this.oqs.get(sFGUID);
    }

    public final boolean fqx() {
        return this.oqs.isEmpty();
    }

    public final boolean ato(SFGUID sFGUID) {
        if (sFGUID == null) {
            nhv.aav(5, "SFItemBaseManager", "removeItemNode() ItemGUID is null.");
            return false;
        }
        cem cem2 = this.atn(sFGUID);
        if (cem2 == null) {
            nhv.aav(5, "SFItemBaseManager", "removeItemNode() ItemNode " + String.valueOf(sFGUID) + " was not found.");
            return false;
        }
        assert (cem2.fru() != null);
        return this.aac(cem2, cem2.fru());
    }

    public final boolean aac(cem cem2, cem cem3) {
        if (cem2 == null) {
            nhv.aav(5, "SFItemBaseManager", "removeItemNode() ItemNode is null.");
            return false;
        }
        if (cem3 == null) {
            nhv.aav(5, "SFItemBaseManager", "removeItemNode() ContainerNode is null.");
            return false;
        }
        assert (cem2.frw() != null);
        assert (cem2.frw().getGUID() != null);
        SFGUID sFGUID = cem2.frw().getGUID();
        if (!this.atl(sFGUID)) {
            nhv.aav(5, "SFItemBaseManager", "removeItemNode() ItemNode " + String.valueOf(sFGUID) + " was not found.");
            return false;
        }
        boolean bl = cem3.aam(cem2);
        if (bl) {
            this.oqs.remove(sFGUID);
        }
        return bl;
    }

    private cem abu(SFGUID sFGUID, SFGUID sFGUID2) {
        cem cem2 = this.atn(sFGUID);
        if (cem2 == null) {
            nhv.aav(5, "SFItemBaseManager", "getItemNodeFromContainer() Could not find itemnode for container " + String.valueOf(sFGUID));
            return null;
        }
        return cem2.ats(sFGUID2);
    }

    public final cfa fqy() {
        if (this.oqt.length == 1) {
            return null;
        }
        return (cfa)this.oqt[SFItemBaseManager$SpecialNodes.RUNE_BOOK_CONTAINER.ordinal()].frw();
    }

    public final cem fqz() {
        if (this.oqt.length == 1) {
            return null;
        }
        return this.oqt[SFItemBaseManager$SpecialNodes.RUNE_BOOK_CONTAINER.ordinal()];
    }

    public final cct fra() {
        if (this.oqt.length == 1) {
            return null;
        }
        return (cct)this.oqt[SFItemBaseManager$SpecialNodes.DYNAMIC_CONTAINER.ordinal()].frw();
    }

    public final cem frb() {
        if (this.oqt.length == 1) {
            return null;
        }
        return this.oqt[SFItemBaseManager$SpecialNodes.DYNAMIC_CONTAINER.ordinal()];
    }

    public final ccu frc() {
        if (this.oqt.length == 1) {
            return null;
        }
        return (ccu)this.oqt[SFItemBaseManager$SpecialNodes.ENCHANTMENT_CONTAINER.ordinal()].frw();
    }

    public final cem frd() {
        if (this.oqt.length == 1) {
            return null;
        }
        return this.oqt[SFItemBaseManager$SpecialNodes.ENCHANTMENT_CONTAINER.ordinal()];
    }

    public final cex fre() {
        if (this.oqt.length == 1) {
            return null;
        }
        return (cex)this.oqt[SFItemBaseManager$SpecialNodes.RESEARCH_CONTAINER.ordinal()].frw();
    }

    public final cem frf() {
        if (this.oqt.length == 1) {
            return null;
        }
        return this.oqt[SFItemBaseManager$SpecialNodes.RESEARCH_CONTAINER.ordinal()];
    }

    public final cew frg() {
        if (this.oqt.length == 1) {
            return null;
        }
        return (cew)this.oqt[SFItemBaseManager$SpecialNodes.PAPERDOLL_CONTAINER.ordinal()].frw();
    }

    public final cem frh() {
        if (this.oqt.length == 1) {
            return null;
        }
        return this.oqt[SFItemBaseManager$SpecialNodes.PAPERDOLL_CONTAINER.ordinal()];
    }

    public final cem fri() {
        return this.oqt[SFItemBaseManager$SpecialNodes.ROOT_CONTAINER.ordinal()];
    }

    public final boolean atp(SFGUID sFGUID) {
        assert (sFGUID != null);
        ccu ccu2 = this.frc();
        return ccu2 != null && ccu2.getGUID().equals(sFGUID);
    }

    public final boolean atq(SFGUID sFGUID) {
        assert (sFGUID != null);
        cew cew2 = this.frg();
        return cew2 != null && cew2.getGUID().equals(sFGUID);
    }

    public final void frj() {
        this.aaa(this.fqz(), SFItemBaseManager$SpecialNodes.RUNE_BOOK_CONTAINER);
        assert (this.fqz() == null);
    }

    public final void aac(cem cem2) {
        this.aab(cem2, SFItemBaseManager$SpecialNodes.RUNE_BOOK_CONTAINER);
        assert (this.fqy() != null);
    }

    public final void frk() {
        this.aaa(this.frb(), SFItemBaseManager$SpecialNodes.DYNAMIC_CONTAINER);
        assert (this.frb() == null);
    }

    public final void aad(cem cem2) {
        this.aab(cem2, SFItemBaseManager$SpecialNodes.DYNAMIC_CONTAINER);
        assert (this.fra() != null);
    }

    public final void aae(cem cem2) {
        this.aab(cem2, SFItemBaseManager$SpecialNodes.ENCHANTMENT_CONTAINER);
        assert (this.frc() != null);
    }

    public final void aaf(cem cem2) {
        this.aab(cem2, SFItemBaseManager$SpecialNodes.RESEARCH_CONTAINER);
    }

    public final void aag(cem cem2) {
        this.aab(cem2, SFItemBaseManager$SpecialNodes.PAPERDOLL_CONTAINER);
        assert (this.frg() != null);
    }

    private void aaa(cem cem2, SFItemBaseManager$SpecialNodes sFItemBaseManager$SpecialNodes) {
        assert (cem2 != null);
        assert (cem2.frw() != null);
        assert (cem2.frw().getGUID() != null);
        assert (cem2.frw() instanceof cco);
        assert (this.oqt != null);
        assert (sFItemBaseManager$SpecialNodes != null);
        assert (sFItemBaseManager$SpecialNodes.ordinal() < this.oqt.length);
        assert (this.oqt[sFItemBaseManager$SpecialNodes.ordinal()] != null);
        this.oqt[SFItemBaseManager$SpecialNodes.ROOT_CONTAINER.ordinal()].aam(cem2);
        this.oqt[sFItemBaseManager$SpecialNodes.ordinal()] = null;
    }

    private void aab(cem cem2, SFItemBaseManager$SpecialNodes sFItemBaseManager$SpecialNodes) {
        assert (cem2 != null);
        assert (cem2.frw() != null);
        assert (cem2.frw().getGUID() != null);
        assert (cem2.frw() instanceof cco);
        assert (this.oqt != null);
        assert (sFItemBaseManager$SpecialNodes != null);
        assert (sFItemBaseManager$SpecialNodes.ordinal() < this.oqt.length);
        assert (this.oqt[sFItemBaseManager$SpecialNodes.ordinal()] == null);
        this.oqt[SFItemBaseManager$SpecialNodes.ROOT_CONTAINER.ordinal()].aaj(cem2);
        this.oqt[sFItemBaseManager$SpecialNodes.ordinal()] = cem2;
    }

    public final void frl() {
        float f;
        Object object;
        this.frm();
        List list = this.frh().frv();
        if (list == null) {
            ((css)this.oqr.fmd()).hbe();
            return;
        }
        Iterator<Object> iterator = list.iterator();
        while (iterator.hasNext()) {
            object = (cdi)((cem)iterator.next()).frw();
            if (((cdi)object).fof() == null || !((cdi)object).dpb()) continue;
            f = qww.acq((cdi)object);
            afm[] afmArray = ((cdi)object).foe();
            int n = afmArray.length;
            for (int i = 0; i < n; ++i) {
                if (afmArray[i].ane() != 2 || !SFAttributeTypes.aeh(afmArray[i].getType())) continue;
                Integer n2 = new Integer(afmArray[i].getType());
                ccn ccn2 = (ccn)this.oqu.get(n2);
                if (ccn2 == null) {
                    ccn2 = new ccn(afmArray[i].getType());
                    this.oqu.put(n2, ccn2);
                }
                float f2 = ((afu)afmArray[i]).aom() * f;
                ccn2.ahc(f2);
            }
        }
        iterator = this.oqu.values().iterator();
        while (iterator.hasNext()) {
            object = (ccn)iterator.next();
            if (!SFAttributeTypes.aeh(((ccn)object).ogp) || (f = ((ccn)object).cod()) != 0.0f) continue;
            iterator.remove();
        }
        if (this.oqr.fmd() != null) {
            ((css)this.oqr.fmd()).hbe();
        }
    }

    public final float bcr(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFItemBaseManager", "getAttributeSum() AttributeType is invalid.");
            return 0.0f;
        }
        ccn ccn2 = (ccn)this.oqu.get(n);
        if (ccn2 == null) {
            return 0.0f;
        }
        return ccn2.cod();
    }

    public final void aap(int n, float f) {
        assert (n > 0);
        ccn ccn2 = (ccn)this.oqu.get(n);
        if (ccn2 == null) {
            ccn2 = new ccn(n);
            this.oqu.put(n, ccn2);
        }
        ccn2.adq(f);
    }

    private void frm() {
        if (this.oqu.isEmpty()) {
            return;
        }
        for (ccn ccn2 : this.oqu.values()) {
            if (!SFAttributeTypes.aeh(ccn2.ogp)) continue;
            ccn2.reset();
        }
    }

    public final void frn() {
        assert (!this.oqr.fmo());
        float f = this.aah(this.fri());
        cco cco2 = (cco)this.fri().frw();
        if (cco2.god == f) {
            return;
        }
        cco2.god = f;
        this.aap(1536, f);
        if (this.oqr.fmd() instanceof cuv) {
            ((cuv)this.oqr.fmd()).ajk(f);
        }
    }

    public void apu() {
        this.aaa(this.oqr, 2, "SFItemBaseManager", "dumpContent() Content of inventory:");
        this.aaa(this.oqr, new StringBuilder(), this.fri(), 0);
        this.aaa(this.oqr, 2, "SFItemBaseManager", "dumpContent() Inventory contains " + this.oqs.size() + " itemnodes.");
    }

    public final float fro() {
        cco cco2 = (cco)this.fri().frw();
        return cco2.god;
    }

    public final void frp() {
        assert (!this.oqr.fmo());
        this.aaa(this.oqr, 2, "SFItemBaseManager", "validateClientItems() Validation of inventory " + String.valueOf(this.oqr.getGUID()) + ":");
        this.aaa(this.oqr, new StringBuilder(), this.fri());
    }

    private float aah(cem cem2) {
        assert (this.oqr != null);
        assert (!this.oqr.fmo());
        assert (cem2 != null);
        if (!cem2.frx()) {
            return 0.0f;
        }
        float f = 0.0f;
        float f2 = 0.0f;
        for (cem cem3 : cem2.frv()) {
            if (cem3.frw() instanceof cco) {
                var6_6 = (cco)cem3.frw();
                f2 = this.aah(cem3);
                if (((cco)var6_6).god != f2) {
                    ((cco)var6_6).god = f2;
                    ((cdc)this.oqr).aab(1, var6_6);
                }
            } else if (cem3.frw() instanceof cdi) {
                var6_6 = (cdi)cem3.frw();
                if (((cdi)var6_6).fnx()) {
                    f2 = this.aah(cem3);
                    if (((cdi)var6_6).cat() != f2) {
                        ((cdi)var6_6).abp(f2);
                        ((cdc)this.oqr).aab(1, var6_6);
                    }
                } else {
                    f2 = ((cdi)var6_6).cat();
                }
            } else {
                nhv.aav(5, "SFItemBaseManager", "computeContainerWeight() Invalid itembase found: " + String.valueOf(cem3.frw()));
                f2 = 0.0f;
                continue;
            }
            f += f2;
        }
        return f;
    }

    private void aaa(cdb cdb2, StringBuilder stringBuilder, cem cem2, int n) {
        boolean bl = true;
        for (int i = 0; i < n; ++i) {
            stringBuilder.append("    ");
        }
        ceh ceh2 = cem2.frw();
        if (ceh2 instanceof cco) {
            var7_8 = (cco)ceh2;
            stringBuilder.append(var7_8.getClass().getSimpleName());
            stringBuilder.append(": GUID=");
            stringBuilder.append(var7_8.getGUID());
            if (bl) {
                stringBuilder.append(" Weight=");
                stringBuilder.append(((cco)var7_8).god);
            }
        } else if (ceh2 instanceof cdi) {
            var7_8 = (cdi)ceh2;
            stringBuilder.append(var7_8.getClass().getSimpleName());
            stringBuilder.append(": GUID=");
            stringBuilder.append(var7_8.getGUID());
            stringBuilder.append(" ResourceType='");
            stringBuilder.append(((cdi)var7_8).getResourceName());
            stringBuilder.append("' Quantity=");
            stringBuilder.append(((cdi)var7_8).byd());
            if (((cdi)var7_8).dpb()) {
                stringBuilder.append(" LayerSlot=");
                stringBuilder.append(((cdi)var7_8).cbj());
            }
            if (((cdi)var7_8).fny()) {
                stringBuilder.append(" EnchantmentSlot=");
                stringBuilder.append(((cdi)var7_8).cbk());
            }
            if (bl) {
                stringBuilder.append(" Weight=");
                stringBuilder.append(((cdi)var7_8).cat());
            }
        } else {
            nhv.aav(5, "SFItemBaseManager", "dumpItemContent() Unhandled itembase found: " + String.valueOf(ceh2.getClass()));
        }
        this.aaa(cdb2, 0, "", stringBuilder.toString());
        stringBuilder.delete(0, stringBuilder.length());
        if (!cem2.frx()) {
            return;
        }
        int n2 = n + 1;
        for (cem cem3 : cem2.frv()) {
            this.aaa(cdb2, stringBuilder, cem3, n2);
        }
    }

    private void aaa(cdb cdb2, int n, String string, String string2) {
        assert (cdb2 != null);
        nhv.aav(n, string, string2);
        SFGUID sFGUID = net.bpdb;
        if (cdb2 instanceof cdx) {
            sFGUID = net.acu(net.bpdb, ((cux)cdb2.fmd()).bes().asi().getNodeID());
        }
        nly nly2 = new nly(string + string2);
        euj euj2 = (euj)cdb2.getMessageDelegator().aap(2305, cdb2.getGUID(), sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{nly2};
        cdb2.getMessageDelegator().abd(euj2);
    }

    private void aaa(cdb cdb2, StringBuilder stringBuilder, cem cem2) {
        ceh ceh2 = cem2.frw();
        if (!(ceh2 instanceof cco)) {
            if (ceh2 instanceof cdi) {
                cdi cdi2 = (cdi)ceh2;
                if (cdb2.getMessageDelegator().kbw().kbs().aad(cdi2.getGUID()) == null) {
                    stringBuilder.append(cdi2.getClass().getSimpleName());
                    stringBuilder.append(": GUID=");
                    stringBuilder.append(cdi2.getGUID());
                    stringBuilder.append(" ResourceType='");
                    stringBuilder.append(cdi2.getResourceName());
                    stringBuilder.append("' Quantity=");
                    stringBuilder.append(cdi2.byd());
                    stringBuilder.append(" Not found");
                    this.aaa(cdb2, 0, "", stringBuilder.toString());
                    stringBuilder.delete(0, stringBuilder.length());
                }
            } else {
                nhv.aav(5, "SFItemBaseManager", "validateClientItems() Unhandled itembase found: " + String.valueOf(ceh2.getClass()));
            }
        }
        if (!cem2.frx()) {
            return;
        }
        for (cem cem3 : cem2.frv()) {
            this.aaa(cdb2, stringBuilder, cem3);
        }
    }
}

