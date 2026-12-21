// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.inventory;

final class SFItemBaseManager$SpecialNodes
extends Enum {
    public static final /* enum */ SFItemBaseManager$SpecialNodes ROOT_CONTAINER = new SFItemBaseManager$SpecialNodes("ROOT_CONTAINER", 0);
    public static final /* enum */ SFItemBaseManager$SpecialNodes DYNAMIC_CONTAINER = new SFItemBaseManager$SpecialNodes("DYNAMIC_CONTAINER", 1);
    public static final /* enum */ SFItemBaseManager$SpecialNodes ENCHANTMENT_CONTAINER = new SFItemBaseManager$SpecialNodes("ENCHANTMENT_CONTAINER", 2);
    public static final /* enum */ SFItemBaseManager$SpecialNodes PAPERDOLL_CONTAINER = new SFItemBaseManager$SpecialNodes("PAPERDOLL_CONTAINER", 3);
    public static final /* enum */ SFItemBaseManager$SpecialNodes RUNE_BOOK_CONTAINER = new SFItemBaseManager$SpecialNodes("RUNE_BOOK_CONTAINER", 4);
    public static final /* enum */ SFItemBaseManager$SpecialNodes RESEARCH_CONTAINER = new SFItemBaseManager$SpecialNodes("RESEARCH_CONTAINER", 5);
    private static final /* synthetic */ SFItemBaseManager$SpecialNodes[] oqw;

    public static SFItemBaseManager$SpecialNodes[] values() {
        return (SFItemBaseManager$SpecialNodes[])oqw.clone();
    }

    public static SFItemBaseManager$SpecialNodes valueOf(String string) {
        return Enum.valueOf(SFItemBaseManager$SpecialNodes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFItemBaseManager$SpecialNodes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFItemBaseManager$SpecialNodes[] frq() {
        return new SFItemBaseManager$SpecialNodes[]{ROOT_CONTAINER, DYNAMIC_CONTAINER, ENCHANTMENT_CONTAINER, PAPERDOLL_CONTAINER, RUNE_BOOK_CONTAINER, RESEARCH_CONTAINER};
    }

    static {
        oqw = SFItemBaseManager$SpecialNodes.frq();
    }
}

