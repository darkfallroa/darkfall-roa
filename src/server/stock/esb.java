// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.gui.SFMessageGuiPersist$DIRECTION;
import spenefett.gui.darkfall.SFGuiManagerDarkfall$OBSERVER_SOURCE;

class esb {
    static final /* synthetic */ int[] fzJ;
    static final /* synthetic */ int[] fzK;

    static {
        fzK = new int[SFGuiManagerDarkfall$OBSERVER_SOURCE.values().length];
        try {
            esb.fzK[SFGuiManagerDarkfall$OBSERVER_SOURCE.INVALID.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            esb.fzK[SFGuiManagerDarkfall$OBSERVER_SOURCE.PLAYER_SKILL_EXTENSIONS_UPDATE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            esb.fzK[SFGuiManagerDarkfall$OBSERVER_SOURCE.PLAYER_SKILLS_UPDATE.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            esb.fzK[SFGuiManagerDarkfall$OBSERVER_SOURCE.PLAYER_MODIFIERS_UPDATE.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            esb.fzK[SFGuiManagerDarkfall$OBSERVER_SOURCE.CURRENT_ITEM_UPDATE.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            esb.fzK[SFGuiManagerDarkfall$OBSERVER_SOURCE.PLAYER_STATS_UPDATE.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            esb.fzK[SFGuiManagerDarkfall$OBSERVER_SOURCE.CHAT_LOG_UPDATED.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            esb.fzK[SFGuiManagerDarkfall$OBSERVER_SOURCE.INTERACTION_QUEST_DEFS_UPDATE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            esb.fzK[SFGuiManagerDarkfall$OBSERVER_SOURCE.INVENTORY_UPDATE.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            esb.fzK[SFGuiManagerDarkfall$OBSERVER_SOURCE.INVENTORY_VW_UPDATE.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            esb.fzK[SFGuiManagerDarkfall$OBSERVER_SOURCE.TRADING_SESSION_STATE_UPDATE.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        fzJ = new int[SFMessageGuiPersist$DIRECTION.values().length];
        try {
            esb.fzJ[SFMessageGuiPersist$DIRECTION.LOAD.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            esb.fzJ[SFMessageGuiPersist$DIRECTION.SAVE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

