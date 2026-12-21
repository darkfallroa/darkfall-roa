// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFGuiManagerDarkfall$OBSERVER_SOURCE
extends Enum {
    public static final /* enum */ SFGuiManagerDarkfall$OBSERVER_SOURCE INVALID = new SFGuiManagerDarkfall$OBSERVER_SOURCE("INVALID", 0);
    public static final /* enum */ SFGuiManagerDarkfall$OBSERVER_SOURCE PLAYER_SKILL_EXTENSIONS_UPDATE = new SFGuiManagerDarkfall$OBSERVER_SOURCE("PLAYER_SKILL_EXTENSIONS_UPDATE", 1);
    public static final /* enum */ SFGuiManagerDarkfall$OBSERVER_SOURCE PLAYER_SKILLS_UPDATE = new SFGuiManagerDarkfall$OBSERVER_SOURCE("PLAYER_SKILLS_UPDATE", 2);
    public static final /* enum */ SFGuiManagerDarkfall$OBSERVER_SOURCE PLAYER_MODIFIERS_UPDATE = new SFGuiManagerDarkfall$OBSERVER_SOURCE("PLAYER_MODIFIERS_UPDATE", 3);
    public static final /* enum */ SFGuiManagerDarkfall$OBSERVER_SOURCE CURRENT_ITEM_UPDATE = new SFGuiManagerDarkfall$OBSERVER_SOURCE("CURRENT_ITEM_UPDATE", 4);
    public static final /* enum */ SFGuiManagerDarkfall$OBSERVER_SOURCE PLAYER_STATS_UPDATE = new SFGuiManagerDarkfall$OBSERVER_SOURCE("PLAYER_STATS_UPDATE", 5);
    public static final /* enum */ SFGuiManagerDarkfall$OBSERVER_SOURCE CHAT_LOG_UPDATED = new SFGuiManagerDarkfall$OBSERVER_SOURCE("CHAT_LOG_UPDATED", 6);
    public static final /* enum */ SFGuiManagerDarkfall$OBSERVER_SOURCE INTERACTION_QUEST_DEFS_UPDATE = new SFGuiManagerDarkfall$OBSERVER_SOURCE("INTERACTION_QUEST_DEFS_UPDATE", 7);
    public static final /* enum */ SFGuiManagerDarkfall$OBSERVER_SOURCE INVENTORY_UPDATE = new SFGuiManagerDarkfall$OBSERVER_SOURCE("INVENTORY_UPDATE", 8);
    public static final /* enum */ SFGuiManagerDarkfall$OBSERVER_SOURCE INVENTORY_VW_UPDATE = new SFGuiManagerDarkfall$OBSERVER_SOURCE("INVENTORY_VW_UPDATE", 9);
    public static final /* enum */ SFGuiManagerDarkfall$OBSERVER_SOURCE TRADING_SESSION_STATE_UPDATE = new SFGuiManagerDarkfall$OBSERVER_SOURCE("TRADING_SESSION_STATE_UPDATE", 10);
    public static final /* enum */ SFGuiManagerDarkfall$OBSERVER_SOURCE TARGET_MODIFIERS_UPDATE = new SFGuiManagerDarkfall$OBSERVER_SOURCE("TARGET_MODIFIERS_UPDATE", 11);
    public static final List ListOfValue;
    private static final /* synthetic */ SFGuiManagerDarkfall$OBSERVER_SOURCE[] aolf;

    public static SFGuiManagerDarkfall$OBSERVER_SOURCE[] values() {
        return (SFGuiManagerDarkfall$OBSERVER_SOURCE[])aolf.clone();
    }

    public static SFGuiManagerDarkfall$OBSERVER_SOURCE valueOf(String string) {
        return Enum.valueOf(SFGuiManagerDarkfall$OBSERVER_SOURCE.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFGuiManagerDarkfall$OBSERVER_SOURCE() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFGuiManagerDarkfall$OBSERVER_SOURCE[] mlm() {
        return new SFGuiManagerDarkfall$OBSERVER_SOURCE[]{INVALID, PLAYER_SKILL_EXTENSIONS_UPDATE, PLAYER_SKILLS_UPDATE, PLAYER_MODIFIERS_UPDATE, CURRENT_ITEM_UPDATE, PLAYER_STATS_UPDATE, CHAT_LOG_UPDATED, INTERACTION_QUEST_DEFS_UPDATE, INVENTORY_UPDATE, INVENTORY_VW_UPDATE, TRADING_SESSION_STATE_UPDATE, TARGET_MODIFIERS_UPDATE};
    }

    static {
        aolf = SFGuiManagerDarkfall$OBSERVER_SOURCE.mlm();
        ListOfValue = Collections.unmodifiableList(Arrays.asList((SFGuiManagerDarkfall$OBSERVER_SOURCE[])SFGuiManagerDarkfall$OBSERVER_SOURCE.class.getEnumConstants()));
    }
}

