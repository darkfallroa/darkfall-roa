// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

final class SFChatProxyForAlignment$CommandTypes
extends Enum {
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_PRINT = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_PRINT", 0);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_SET = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_SET", 1);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_SUSPICIOUS_PRINT = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_SUSPICIOUS_PRINT", 2);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_SUSPICIOUS_SET = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_SUSPICIOUS_SET", 3);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_SUSPICIOUS_PERMANENT_PRINT = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_SUSPICIOUS_PERMANENT_PRINT", 4);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_SUSPICIOUS_PERMANENT_SET = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_SUSPICIOUS_PERMANENT_SET", 5);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_SUSPICIOUS_INITIAL_TIMER_LENGTH_PRINT = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_SUSPICIOUS_INITIAL_TIMER_LENGTH_PRINT", 6);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_SUSPICIOUS_INITIAL_TIMER_LENGTH_SET = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_SUSPICIOUS_INITIAL_TIMER_LENGTH_SET", 7);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_SUSPICIOUS_TIMER_LENGTH_PRINT = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_SUSPICIOUS_TIMER_LENGTH_PRINT", 8);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_SUSPICIOUS_TIMER_LENGTH_SET = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_SUSPICIOUS_TIMER_LENGTH_SET", 9);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_SUSPICIOUS_OUT_OF_AREA_TIMER_LENGTH_PRINT = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_SUSPICIOUS_OUT_OF_AREA_TIMER_LENGTH_PRINT", 10);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_SUSPICIOUS_OUT_OF_AREA_TIMER_LENGTH_SET = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_SUSPICIOUS_OUT_OF_AREA_TIMER_LENGTH_SET", 11);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_DAMAGE_INFO_EXPIRATION_TIMER_LENGTH_PRINT = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_DAMAGE_INFO_EXPIRATION_TIMER_LENGTH_PRINT", 12);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_DAMAGE_INFO_EXPIRATION_TIMER_LENGTH_SET = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_DAMAGE_INFO_EXPIRATION_TIMER_LENGTH_SET", 13);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_IN_LAWLESS_AREA_GRACE_PERIOD_LENGTH_PRINT = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_IN_LAWLESS_AREA_GRACE_PERIOD_LENGTH_PRINT", 14);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_IN_LAWLESS_AREA_GRACE_PERIOD_LENGTH_SET = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_IN_LAWLESS_AREA_GRACE_PERIOD_LENGTH_SET", 15);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_ACTION_TO_RESPONSE_DELAY_TIMER_LENGTH_PRINT = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_ACTION_TO_RESPONSE_DELAY_TIMER_LENGTH_PRINT", 16);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_ACTION_TO_RESPONSE_DELAY_TIMER_LENGTH_SET = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_ACTION_TO_RESPONSE_DELAY_TIMER_LENGTH_SET", 17);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_MAXIMUM_DAMAGE_BEFORE_ROGUE_THRESHOLD_PRINT = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_MAXIMUM_DAMAGE_BEFORE_ROGUE_THRESHOLD_PRINT", 18);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_MAXIMUM_DAMAGE_BEFORE_ROGUE_THRESHOLD_SET = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_MAXIMUM_DAMAGE_BEFORE_ROGUE_THRESHOLD_SET", 19);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_GAME_MASTER_ROGUE_EXEMPTION_PRINT = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_GAME_MASTER_ROGUE_EXEMPTION_PRINT", 20);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_GAME_MASTER_ROGUE_EXEMPTION_SET = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_GAME_MASTER_ROGUE_EXEMPTION_SET", 21);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_LAWLESS_TILE_STATE_PRINT = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_LAWLESS_TILE_STATE_PRINT", 22);
    public static final /* enum */ SFChatProxyForAlignment$CommandTypes ALIGNMENT_LAWLESS_TILE_STATE_SET = new SFChatProxyForAlignment$CommandTypes("ALIGNMENT_LAWLESS_TILE_STATE_SET", 23);
    private static final /* synthetic */ SFChatProxyForAlignment$CommandTypes[] jve;

    public static SFChatProxyForAlignment$CommandTypes[] values() {
        return (SFChatProxyForAlignment$CommandTypes[])jve.clone();
    }

    public static SFChatProxyForAlignment$CommandTypes valueOf(String string) {
        return Enum.valueOf(SFChatProxyForAlignment$CommandTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFChatProxyForAlignment$CommandTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFChatProxyForAlignment$CommandTypes[] dtd() {
        return new SFChatProxyForAlignment$CommandTypes[]{ALIGNMENT_PRINT, ALIGNMENT_SET, ALIGNMENT_SUSPICIOUS_PRINT, ALIGNMENT_SUSPICIOUS_SET, ALIGNMENT_SUSPICIOUS_PERMANENT_PRINT, ALIGNMENT_SUSPICIOUS_PERMANENT_SET, ALIGNMENT_SUSPICIOUS_INITIAL_TIMER_LENGTH_PRINT, ALIGNMENT_SUSPICIOUS_INITIAL_TIMER_LENGTH_SET, ALIGNMENT_SUSPICIOUS_TIMER_LENGTH_PRINT, ALIGNMENT_SUSPICIOUS_TIMER_LENGTH_SET, ALIGNMENT_SUSPICIOUS_OUT_OF_AREA_TIMER_LENGTH_PRINT, ALIGNMENT_SUSPICIOUS_OUT_OF_AREA_TIMER_LENGTH_SET, ALIGNMENT_DAMAGE_INFO_EXPIRATION_TIMER_LENGTH_PRINT, ALIGNMENT_DAMAGE_INFO_EXPIRATION_TIMER_LENGTH_SET, ALIGNMENT_IN_LAWLESS_AREA_GRACE_PERIOD_LENGTH_PRINT, ALIGNMENT_IN_LAWLESS_AREA_GRACE_PERIOD_LENGTH_SET, ALIGNMENT_ACTION_TO_RESPONSE_DELAY_TIMER_LENGTH_PRINT, ALIGNMENT_ACTION_TO_RESPONSE_DELAY_TIMER_LENGTH_SET, ALIGNMENT_MAXIMUM_DAMAGE_BEFORE_ROGUE_THRESHOLD_PRINT, ALIGNMENT_MAXIMUM_DAMAGE_BEFORE_ROGUE_THRESHOLD_SET, ALIGNMENT_GAME_MASTER_ROGUE_EXEMPTION_PRINT, ALIGNMENT_GAME_MASTER_ROGUE_EXEMPTION_SET, ALIGNMENT_LAWLESS_TILE_STATE_PRINT, ALIGNMENT_LAWLESS_TILE_STATE_SET};
    }

    static {
        jve = SFChatProxyForAlignment$CommandTypes.dtd();
    }
}

