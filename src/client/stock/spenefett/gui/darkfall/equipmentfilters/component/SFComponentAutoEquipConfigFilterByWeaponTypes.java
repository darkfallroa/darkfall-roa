// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.equipmentfilters.component;

import java.util.Arrays;
import java.util.List;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.equipmentfilters.component.SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentSortableList;
import spenefett.gui.framework.components.SFComponentSortableList$CROSS_AXIS_RESIZE_MODE;
import spenefett.gui.framework.components.SFComponentSortableList$MAIN_AXIS_RESIZE_MODE;
import spenefett.gui.framework.components.SFComponentSortableList$ORIENTATION;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentAutoEquipConfigFilterByWeaponTypes
extends jdb {
    public SFComponentSortableList atkr;
    protected SFSize atks = new SFSize(32, 32);
    protected ndq atki = new jdc(this);
    protected ndq atkj = new jdd(this);

    public SFComponentAutoEquipConfigFilterByWeaponTypes(SFGuiDarkfall sFGuiDarkfall, SFPoint sFPoint, jcw jcw2, String string, boolean bl, String string2, String[] stringArray) {
        super(sFGuiDarkfall, sFPoint, jcw2);
        SFPoint sFPoint2 = new SFPoint(this.atkp, this.atkp);
        SFComponentText sFComponentText = this.aaa(sFPoint2, string);
        this.aal(jdj.aaa(sFGuiDarkfall, sFPoint2.newAdded(sFComponentText.ovt(), this.atkp), string2, stringArray));
        sFPoint2 = sFPoint2.newAdded(0, sFComponentText.ovu());
        this.atkr = this.aaa(jcw2, sFPoint2);
        this.atkr.bgg(!bl);
        this.aal(this.atkr);
        sFPoint2 = sFPoint2.newAdded(0, this.atkr.ovu());
        int n = 420;
        int n2 = sFPoint2.Y + this.atkp;
        if (jcw2.ntg().size() == 0) {
            n2 += this.atks.H;
        }
        this.ahm(n, n2);
    }

    private SFComponentSortableList aaa(jcw jcw2, SFPoint sFPoint) {
        SFComponentSortableList sFComponentSortableList = new SFComponentSortableList(this.axfv, "AutoEquipConfigFiltersComponent", sFPoint, SFSize.btwg, SFComponentSortableList$CROSS_AXIS_RESIZE_MODE.RESIZE_CROSS_AXIS_TO_LARGEST_CHILD, SFComponentSortableList$MAIN_AXIS_RESIZE_MODE.RESIZE_TO_FIT_ALL_CHILDREN, SFComponentSortableList$ORIENTATION.HORIZONTAL);
        for (SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes : jcw2.ntg()) {
            sFComponentSortableList.abe(this.aad(sFInventoryConstants$WeaponTypes));
        }
        return sFComponentSortableList;
    }

    private kvo aac(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig sFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig = SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig.fromWeaponType(sFInventoryConstants$WeaponTypes);
        return new kvp(this.pxr, null, SFPoint.ZERO, this.atks, sFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig == null ? new nkh(32, 32, "gui/map/tile_overlay_lawless.dds", true, true) : sFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig.Texture, sFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig == null ? "ERROR" : sFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig.Tooltip.fjh(), this.pxr.axba);
    }

    public SFComponent aad(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        kvo kvo2 = this.aac(sFInventoryConstants$WeaponTypes);
        if (!SFInventoryConstants$WeaponTypes.isOneHandedWeapon(sFInventoryConstants$WeaponTypes)) {
            return kvo2;
        }
        kay kay2 = new kay(this.pxr, null, SFPoint.ZERO, this.atks);
        kvo kvo3 = this.ntn();
        kay2.aal(kvo3);
        kay2.aal(kvo2);
        return kay2;
    }

    private kvo ntn() {
        return new kvo((kbr)this.pxr, null, SFPoint.ZERO, this.atks, new nkh(64, 64, "gui/resources/waw_shield003.dds", true, true));
    }

    @Override
    public void lzj() {
        jcw jcw2 = (jcw)this.atkq;
        List<SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig> list = Arrays.asList(SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig.values());
        ljb ljb2 = new ljb(this.axfv);
        for (SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig sFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig : list) {
            if (jcw2.ntg().contains(sFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig.WeaponType)) continue;
            ljb2.aaa(nfb.brvk.aad(sFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig.Tooltip).fjh(), new jde(this, jcw2, sFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig));
        }
        ljb2.pzv();
        super.lzj();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        super.cne();
        this.bal(false);
    }

    private void bal(boolean bl) {
        this.atkr.pee().aaa(bl, this.atki);
        this.atkr.ppb().aaa(bl, this.atkj);
    }
}

