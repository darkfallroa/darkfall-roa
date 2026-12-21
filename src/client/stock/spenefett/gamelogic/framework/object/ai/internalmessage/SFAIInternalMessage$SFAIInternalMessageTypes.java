// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.internalmessage;

public final class SFAIInternalMessage$SFAIInternalMessageTypes
extends Enum {
    public static final /* enum */ SFAIInternalMessage$SFAIInternalMessageTypes CREATE_GRAPHPATH = new SFAIInternalMessage$SFAIInternalMessageTypes("CREATE_GRAPHPATH", 0);
    public static final /* enum */ SFAIInternalMessage$SFAIInternalMessageTypes EVENT_OCCURED = new SFAIInternalMessage$SFAIInternalMessageTypes("EVENT_OCCURED", 1);
    public static final /* enum */ SFAIInternalMessage$SFAIInternalMessageTypes HELP = new SFAIInternalMessage$SFAIInternalMessageTypes("HELP", 2);
    public static final /* enum */ SFAIInternalMessage$SFAIInternalMessageTypes PATH_NO_CONNECTION = new SFAIInternalMessage$SFAIInternalMessageTypes("PATH_NO_CONNECTION", 3);
    public static final /* enum */ SFAIInternalMessage$SFAIInternalMessageTypes PATH_NO_DESTINATION = new SFAIInternalMessage$SFAIInternalMessageTypes("PATH_NO_DESTINATION", 4);
    public static final /* enum */ SFAIInternalMessage$SFAIInternalMessageTypes PATH_NO_NAVMESH = new SFAIInternalMessage$SFAIInternalMessageTypes("PATH_NO_NAVMESH", 5);
    public static final /* enum */ SFAIInternalMessage$SFAIInternalMessageTypes PATH_NO_SOURCE = new SFAIInternalMessage$SFAIInternalMessageTypes("PATH_NO_SOURCE", 6);
    public static final /* enum */ SFAIInternalMessage$SFAIInternalMessageTypes PATH_PENDING = new SFAIInternalMessage$SFAIInternalMessageTypes("PATH_PENDING", 7);
    public static final /* enum */ SFAIInternalMessage$SFAIInternalMessageTypes PATH_READY = new SFAIInternalMessage$SFAIInternalMessageTypes("PATH_READY", 8);
    public static final /* enum */ SFAIInternalMessage$SFAIInternalMessageTypes POINT_INSIDE_NAVMESH = new SFAIInternalMessage$SFAIInternalMessageTypes("POINT_INSIDE_NAVMESH", 9);
    public static final /* enum */ SFAIInternalMessage$SFAIInternalMessageTypes POINT_OUTSIDE_NAVMESH = new SFAIInternalMessage$SFAIInternalMessageTypes("POINT_OUTSIDE_NAVMESH", 10);
    private static final /* synthetic */ SFAIInternalMessage$SFAIInternalMessageTypes[] iem;

    public static SFAIInternalMessage$SFAIInternalMessageTypes[] values() {
        return (SFAIInternalMessage$SFAIInternalMessageTypes[])iem.clone();
    }

    public static SFAIInternalMessage$SFAIInternalMessageTypes valueOf(String string) {
        return Enum.valueOf(SFAIInternalMessage$SFAIInternalMessageTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFAIInternalMessage$SFAIInternalMessageTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFAIInternalMessage$SFAIInternalMessageTypes[] crm() {
        return new SFAIInternalMessage$SFAIInternalMessageTypes[]{CREATE_GRAPHPATH, EVENT_OCCURED, HELP, PATH_NO_CONNECTION, PATH_NO_DESTINATION, PATH_NO_NAVMESH, PATH_NO_SOURCE, PATH_PENDING, PATH_READY, POINT_INSIDE_NAVMESH, POINT_OUTSIDE_NAVMESH};
    }

    static {
        iem = SFAIInternalMessage$SFAIInternalMessageTypes.crm();
    }
}

