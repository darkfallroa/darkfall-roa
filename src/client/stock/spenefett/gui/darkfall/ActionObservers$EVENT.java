// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall;

public final class ActionObservers$EVENT
extends Enum {
    public static final /* enum */ ActionObservers$EVENT BACKPACK = new ActionObservers$EVENT("BACKPACK", 0, (lmi)lll.bdck);
    public static final /* enum */ ActionObservers$EVENT PAPERDOLL = new ActionObservers$EVENT("PAPERDOLL", 1, (lmi)lll.bddc);
    public static final /* enum */ ActionObservers$EVENT VITALSTATS = new ActionObservers$EVENT("VITALSTATS", 2, (lmi)lll.bddg);
    public static final /* enum */ ActionObservers$EVENT SKILLS = new ActionObservers$EVENT("SKILLS", 3, (lmi)lll.bdde);
    public static final /* enum */ ActionObservers$EVENT SPELLS = new ActionObservers$EVENT("SPELLS", 4, (lmi)lll.bddf);
    public static final /* enum */ ActionObservers$EVENT JOURNAL = new ActionObservers$EVENT("JOURNAL", 5, (lmi)lll.bdct);
    public static final /* enum */ ActionObservers$EVENT TASKS = new ActionObservers$EVENT("TASKS", 6, (lmi)lll.bdcu);
    public static final /* enum */ ActionObservers$EVENT DELIVERIES = new ActionObservers$EVENT("DELIVERIES", 7, (lmi)lll.bdcv);
    public static final /* enum */ ActionObservers$EVENT ANNOUNCEMENTS = new ActionObservers$EVENT("ANNOUNCEMENTS", 8, (lmi)lll.bdcw);
    public static final /* enum */ ActionObservers$EVENT ADMIN = new ActionObservers$EVENT("ADMIN", 9, (lmi)lll.bddq);
    public static final /* enum */ ActionObservers$EVENT CLANS = new ActionObservers$EVENT("CLANS", 10, (lmi)lll.bdcn);
    public static final /* enum */ ActionObservers$EVENT CONQUEST = new ActionObservers$EVENT("CONQUEST", 11, (lmi)lll.bdco);
    public static final /* enum */ ActionObservers$EVENT WORLDMAP = new ActionObservers$EVENT("WORLDMAP", 12, (lmi)lll.bddi);
    public static final /* enum */ ActionObservers$EVENT MINIMAP = new ActionObservers$EVENT("MINIMAP", 13, (lmi)lll.bdcy);
    public static final /* enum */ ActionObservers$EVENT HOTBAR = new ActionObservers$EVENT("HOTBAR", 14, (lmi)lll.bdcs);
    public static final /* enum */ ActionObservers$EVENT OPTIONS = new ActionObservers$EVENT("OPTIONS", 15, (lmi)lll.bdcz);
    public static final /* enum */ ActionObservers$EVENT PARTY = new ActionObservers$EVENT("PARTY", 16, (lmi)lll.chiu);
    public static final /* enum */ ActionObservers$EVENT HELP = new ActionObservers$EVENT("HELP", 17, (lmi)lll.bdcq);
    public static final /* enum */ ActionObservers$EVENT CRAFTING = new ActionObservers$EVENT("CRAFTING", 18, (lmi)lll.bdcr);
    public static final /* enum */ ActionObservers$EVENT CHAT = new ActionObservers$EVENT("CHAT", 19, (lmi)lll.bdcm);
    public static final /* enum */ ActionObservers$EVENT RUN_FORWARD = new ActionObservers$EVENT("RUN_FORWARD", 20, (lmi)lll.bdel);
    public static final /* enum */ ActionObservers$EVENT RUN_BACKWARD = new ActionObservers$EVENT("RUN_BACKWARD", 21, (lmi)lll.bdem);
    public static final /* enum */ ActionObservers$EVENT RUN_LEFT = new ActionObservers$EVENT("RUN_LEFT", 22, (lmi)lll.bden);
    public static final /* enum */ ActionObservers$EVENT RUN_RIGHT = new ActionObservers$EVENT("RUN_RIGHT", 23, (lmi)lll.bdeo);
    public static final /* enum */ ActionObservers$EVENT CROUCH = new ActionObservers$EVENT("CROUCH", 24, (lmi)lll.bdeq);
    public static final /* enum */ ActionObservers$EVENT CROUCH_STOP = new ActionObservers$EVENT("CROUCH_STOP", 25, (lmi)lll.bdhk);
    public static final /* enum */ ActionObservers$EVENT REST = new ActionObservers$EVENT("REST", 26, (lmi)lll.bdgg);
    public static final /* enum */ ActionObservers$EVENT UNREST = new ActionObservers$EVENT("UNREST", 27, (lmi)lll.bdhf);
    public static final /* enum */ ActionObservers$EVENT JUMP = new ActionObservers$EVENT("JUMP", 28, (lmi)lll.bdep);
    public static final /* enum */ ActionObservers$EVENT GUI = new ActionObservers$EVENT("GUI", 29, (lmi)lll.bdbt);
    public static final /* enum */ ActionObservers$EVENT EQUIP_LEAFBLADE = new ActionObservers$EVENT("EQUIP_LEAFBLADE", 30, (lmi)lll.bdgz);
    public static final /* enum */ ActionObservers$EVENT EQUIP_DAWNSTAFF = new ActionObservers$EVENT("EQUIP_DAWNSTAFF", 31, (lmi)lll.bdhb);
    public static final /* enum */ ActionObservers$EVENT UNSHEATHE_LEAFBLADE = new ActionObservers$EVENT("UNSHEATHE_LEAFBLADE", 32, (lmi)lll.bdha);
    public static final /* enum */ ActionObservers$EVENT UNSHEATHE_DAWNSTAFF = new ActionObservers$EVENT("UNSHEATHE_DAWNSTAFF", 33, (lmi)lll.bdhc);
    public static final /* enum */ ActionObservers$EVENT TOGGLESHEATHE = new ActionObservers$EVENT("TOGGLESHEATHE", 34, (lmi)lll.bdft);
    public static final /* enum */ ActionObservers$EVENT SWORDS = new ActionObservers$EVENT("SWORDS", 35, (lmi)lll.bdhe);
    public static final /* enum */ ActionObservers$EVENT UNSHEATHE = new ActionObservers$EVENT("UNSHEATHE", 36, (lmi)lll.bdgf);
    public static final /* enum */ ActionObservers$EVENT TRANSFERS = new ActionObservers$EVENT("TRANSFERS", 37, (lmi)lll.bdhd);
    public static final /* enum */ ActionObservers$EVENT SPRINT = new ActionObservers$EVENT("SPRINT", 38, (lmi)lll.bder);
    public static final /* enum */ ActionObservers$EVENT COUNCILLOR = new ActionObservers$EVENT("COUNCILLOR", 39, (lmi)lll.bdhg);
    public static final /* enum */ ActionObservers$EVENT QUEST_TAB = new ActionObservers$EVENT("QUEST_TAB", 40, (lmi)lll.bdhh);
    public static final /* enum */ ActionObservers$EVENT MAP_TAB = new ActionObservers$EVENT("MAP_TAB", 41, (lmi)lll.bdhi);
    public static final /* enum */ ActionObservers$EVENT PARRYING = new ActionObservers$EVENT("PARRYING", 42, (lmi)lll.bdfc);
    public static final /* enum */ ActionObservers$EVENT EAT_FOOD = new ActionObservers$EVENT("EAT_FOOD", 43, (lmi)lll.bdhj);
    nfo alhd;
    lmi aida;
    private static final /* synthetic */ ActionObservers$EVENT[] alhe;

    public static ActionObservers$EVENT[] values() {
        return (ActionObservers$EVENT[])alhe.clone();
    }

    public static ActionObservers$EVENT valueOf(String string) {
        return Enum.valueOf(ActionObservers$EVENT.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ActionObservers$EVENT() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.aida = var3_1;
        this.alhd = new nfo();
    }

    public static void handleMovementActions(boolean[] blArray, boolean bl) {
        if (blArray[0]) {
            if (bl) {
                SPRINT.triggerEvent();
            } else {
                RUN_FORWARD.triggerEvent();
            }
        }
        if (blArray[1]) {
            RUN_BACKWARD.triggerEvent();
        }
        if (blArray[2]) {
            RUN_LEFT.triggerEvent();
        }
        if (blArray[3]) {
            RUN_RIGHT.triggerEvent();
        }
    }

    public void registerObserver(boolean bl, ndk ndk2) {
        this.alhd.aaa(bl, ndk2);
    }

    public void triggerEvent() {
        this.alhd.aam(this.aida);
    }

    private static /* synthetic */ ActionObservers$EVENT[] lye() {
        return new ActionObservers$EVENT[]{BACKPACK, PAPERDOLL, VITALSTATS, SKILLS, SPELLS, JOURNAL, TASKS, DELIVERIES, ANNOUNCEMENTS, ADMIN, CLANS, CONQUEST, WORLDMAP, MINIMAP, HOTBAR, OPTIONS, PARTY, HELP, CRAFTING, CHAT, RUN_FORWARD, RUN_BACKWARD, RUN_LEFT, RUN_RIGHT, CROUCH, CROUCH_STOP, REST, UNREST, JUMP, GUI, EQUIP_LEAFBLADE, EQUIP_DAWNSTAFF, UNSHEATHE_LEAFBLADE, UNSHEATHE_DAWNSTAFF, TOGGLESHEATHE, SWORDS, UNSHEATHE, TRANSFERS, SPRINT, COUNCILLOR, QUEST_TAB, MAP_TAB, PARRYING, EAT_FOOD};
    }

    static {
        alhe = ActionObservers$EVENT.lye();
    }
}

