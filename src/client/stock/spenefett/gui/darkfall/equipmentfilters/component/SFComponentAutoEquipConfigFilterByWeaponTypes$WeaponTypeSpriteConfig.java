// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.equipmentfilters.component;

import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;

public final class SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig
extends Enum {
    public static final /* enum */ SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig GREATSWORD = new SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig("GREATSWORD", 0, SFInventoryConstants$WeaponTypes.GREATSWORD, "gui/resources/waw_sword_2handed_element_holy_01.dds", nfb.brvl);
    public static final /* enum */ SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig GREATAXE = new SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig("GREATAXE", 1, SFInventoryConstants$WeaponTypes.GREATAXE, "gui/resources/waw_axe_special_01.dds", nfb.brvm);
    public static final /* enum */ SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig GREATCLUB = new SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig("GREATCLUB", 2, SFInventoryConstants$WeaponTypes.GREATCLUB, "gui/resources/waw_greatclub_headcrusher_01.dds", nfb.brvn);
    public static final /* enum */ SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig POLEARM = new SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig("POLEARM", 3, SFInventoryConstants$WeaponTypes.POLEARM, "gui/resources/waw_halberd_special_10.dds", nfb.brvo);
    public static final /* enum */ SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig KNIVES = new SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig("KNIVES", 4, SFInventoryConstants$WeaponTypes.KNIVES, "gui/resources/waw_dagger_advanced_alfar_01.dds", nfb.brvp);
    public static final /* enum */ SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig SWORD = new SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig("SWORD", 5, SFInventoryConstants$WeaponTypes.SWORD, "gui/resources/waw_sword_special_06.dds", nfb.brvq);
    public static final /* enum */ SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig AXE = new SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig("AXE", 6, SFInventoryConstants$WeaponTypes.AXE, "gui/resources/waw_axe_1h_12.dds", nfb.brvr);
    public static final /* enum */ SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig CLUB = new SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig("CLUB", 7, SFInventoryConstants$WeaponTypes.CLUB, "gui/resources/waw_mace_simple_01.dds", nfb.brvs);
    public static final /* enum */ SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig SITHRA = new SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig("SITHRA", 8, SFInventoryConstants$WeaponTypes.SITHRA, "gui/resources/waw_sithras_poison_01.dds", nfb.brvt);
    public static final /* enum */ SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig BOW = new SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig("BOW", 9, SFInventoryConstants$WeaponTypes.BOW, "gui/resources/waw_bow_silverbranch_01.dds", nfb.brvu);
    public static final /* enum */ SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig STAFF = new SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig("STAFF", 10, SFInventoryConstants$WeaponTypes.MAGIC_STAFF, "gui/resources/waw_staff_egyptianskeleton_01.dds", nfb.brvv);
    public final nkh Texture;
    public final SFInventoryConstants$WeaponTypes WeaponType;
    public final nlg Tooltip;
    private static final /* synthetic */ SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig[] atky;

    public static SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig[] values() {
        return (SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig[])atky.clone();
    }

    public static SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig valueOf(String string) {
        return Enum.valueOf(SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig(nlg nlg2) {
        void var5_3;
        void var4_2;
        void var2_-1;
        void var1_-1;
        this.WeaponType = nlg2;
        this.Texture = new nkh(64, 64, (String)var4_2, true, true);
        this.Tooltip = var5_3;
    }

    public static SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig fromWeaponType(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        for (SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig sFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig : SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig.values()) {
            if (sFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig.WeaponType != sFInventoryConstants$WeaponTypes) continue;
            return sFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig;
        }
        return null;
    }

    private static /* synthetic */ SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig[] nto() {
        return new SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig[]{GREATSWORD, GREATAXE, GREATCLUB, POLEARM, KNIVES, SWORD, AXE, CLUB, SITHRA, BOW, STAFF};
    }

    static {
        atky = SFComponentAutoEquipConfigFilterByWeaponTypes$WeaponTypeSpriteConfig.nto();
    }
}

