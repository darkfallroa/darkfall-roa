// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

public final class SFClanCalendarType
extends Enum {
    public static final /* enum */ SFClanCalendarType PublicCalendar = new SFClanCalendarType("PublicCalendar", 0);
    public static final /* enum */ SFClanCalendarType PrivateCalendar = new SFClanCalendarType("PrivateCalendar", 1);
    public static final /* enum */ SFClanCalendarType ManagementCalendar = new SFClanCalendarType("ManagementCalendar", 2);
    private static final /* synthetic */ SFClanCalendarType[] lgz;

    public static SFClanCalendarType[] values() {
        return (SFClanCalendarType[])lgz.clone();
    }

    public static SFClanCalendarType valueOf(String string) {
        return Enum.valueOf(SFClanCalendarType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFClanCalendarType() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFClanCalendarType[] egf() {
        return new SFClanCalendarType[]{PublicCalendar, PrivateCalendar, ManagementCalendar};
    }

    static {
        lgz = SFClanCalendarType.egf();
    }
}

