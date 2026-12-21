// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.gui.component.animation.create;

public final class SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes
extends Enum {
    public static final /* enum */ SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes SINGLE_HANDED = new SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes("SINGLE_HANDED", 0);
    public static final /* enum */ SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes TWO_HANDED = new SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes("TWO_HANDED", 1);
    public static final /* enum */ SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes DUAL_WIELD = new SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes("DUAL_WIELD", 2);
    public static final /* enum */ SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes POLEARM = new SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes("POLEARM", 3);
    private static final /* synthetic */ SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes[] bxeu;

    public static SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes[] values() {
        return (SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes[])bxeu.clone();
    }

    public static SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes valueOf(String string) {
        return Enum.valueOf(SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes[] tkp() {
        return new SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes[]{SINGLE_HANDED, TWO_HANDED, DUAL_WIELD, POLEARM};
    }

    static {
        bxeu = SFAttachableWeaponsManagerForAnimationCreateDialog$WeaponTypes.tkp();
    }
}

