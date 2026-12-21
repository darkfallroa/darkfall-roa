// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.objectstate;

public final class SFObjectStateConstants$ActiveDirectionTypes
extends Enum {
    public static final /* enum */ SFObjectStateConstants$ActiveDirectionTypes ADT_NONE = new SFObjectStateConstants$ActiveDirectionTypes("ADT_NONE", 0);
    public static final /* enum */ SFObjectStateConstants$ActiveDirectionTypes ADT_FORWARD = new SFObjectStateConstants$ActiveDirectionTypes("ADT_FORWARD", 1);
    public static final /* enum */ SFObjectStateConstants$ActiveDirectionTypes ADT_FORWARD_AND_LEFT = new SFObjectStateConstants$ActiveDirectionTypes("ADT_FORWARD_AND_LEFT", 2);
    public static final /* enum */ SFObjectStateConstants$ActiveDirectionTypes ADT_LEFT = new SFObjectStateConstants$ActiveDirectionTypes("ADT_LEFT", 3);
    public static final /* enum */ SFObjectStateConstants$ActiveDirectionTypes ADT_BACKWARD_AND_LEFT = new SFObjectStateConstants$ActiveDirectionTypes("ADT_BACKWARD_AND_LEFT", 4);
    public static final /* enum */ SFObjectStateConstants$ActiveDirectionTypes ADT_BACKWARD = new SFObjectStateConstants$ActiveDirectionTypes("ADT_BACKWARD", 5);
    public static final /* enum */ SFObjectStateConstants$ActiveDirectionTypes ADT_BACKWARD_AND_RIGHT = new SFObjectStateConstants$ActiveDirectionTypes("ADT_BACKWARD_AND_RIGHT", 6);
    public static final /* enum */ SFObjectStateConstants$ActiveDirectionTypes ADT_RIGHT = new SFObjectStateConstants$ActiveDirectionTypes("ADT_RIGHT", 7);
    public static final /* enum */ SFObjectStateConstants$ActiveDirectionTypes ADT_FORWARD_AND_RIGHT = new SFObjectStateConstants$ActiveDirectionTypes("ADT_FORWARD_AND_RIGHT", 8);
    public static final /* enum */ SFObjectStateConstants$ActiveDirectionTypes ADT_UP = new SFObjectStateConstants$ActiveDirectionTypes("ADT_UP", 9);
    public static final /* enum */ SFObjectStateConstants$ActiveDirectionTypes ADT_DOWN = new SFObjectStateConstants$ActiveDirectionTypes("ADT_DOWN", 10);
    private static final /* synthetic */ SFObjectStateConstants$ActiveDirectionTypes[] qjf;

    public static SFObjectStateConstants$ActiveDirectionTypes[] values() {
        return (SFObjectStateConstants$ActiveDirectionTypes[])qjf.clone();
    }

    public static SFObjectStateConstants$ActiveDirectionTypes valueOf(String string) {
        return Enum.valueOf(SFObjectStateConstants$ActiveDirectionTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFObjectStateConstants$ActiveDirectionTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFObjectStateConstants$ActiveDirectionTypes[] goo() {
        return new SFObjectStateConstants$ActiveDirectionTypes[]{ADT_NONE, ADT_FORWARD, ADT_FORWARD_AND_LEFT, ADT_LEFT, ADT_BACKWARD_AND_LEFT, ADT_BACKWARD, ADT_BACKWARD_AND_RIGHT, ADT_RIGHT, ADT_FORWARD_AND_RIGHT, ADT_UP, ADT_DOWN};
    }

    static {
        qjf = SFObjectStateConstants$ActiveDirectionTypes.goo();
    }
}

