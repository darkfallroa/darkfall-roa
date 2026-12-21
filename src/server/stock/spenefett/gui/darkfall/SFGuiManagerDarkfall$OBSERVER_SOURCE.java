// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public enum SFGuiManagerDarkfall$OBSERVER_SOURCE {
    INVALID,
    PLAYER_SKILL_EXTENSIONS_UPDATE,
    PLAYER_SKILLS_UPDATE,
    PLAYER_MODIFIERS_UPDATE,
    CURRENT_ITEM_UPDATE,
    PLAYER_STATS_UPDATE,
    CHAT_LOG_UPDATED,
    INTERACTION_QUEST_DEFS_UPDATE,
    INVENTORY_UPDATE,
    INVENTORY_VW_UPDATE,
    TRADING_SESSION_STATE_UPDATE;

    public static final List ListOfValue;

    static {
        ListOfValue = Collections.unmodifiableList(Arrays.asList(SFGuiManagerDarkfall$OBSERVER_SOURCE.class.getEnumConstants()));
    }
}

