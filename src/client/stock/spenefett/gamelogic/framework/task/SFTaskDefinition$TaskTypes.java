// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.task;

public final class SFTaskDefinition$TaskTypes
extends Enum {
    public static final /* enum */ SFTaskDefinition$TaskTypes KILL_TASK = new SFTaskDefinition$TaskTypes("KILL_TASK", 0);
    public static final /* enum */ SFTaskDefinition$TaskTypes DISCOVERY_TASK = new SFTaskDefinition$TaskTypes("DISCOVERY_TASK", 1);
    public static final /* enum */ SFTaskDefinition$TaskTypes CREATE_OBJECT_TASK = new SFTaskDefinition$TaskTypes("CREATE_OBJECT_TASK", 2);
    public static final /* enum */ SFTaskDefinition$TaskTypes GATHER_TASK = new SFTaskDefinition$TaskTypes("GATHER_TASK", 3);
    public static final /* enum */ SFTaskDefinition$TaskTypes USE_SKILL_ON_OBJECT_TASK = new SFTaskDefinition$TaskTypes("USE_SKILL_ON_OBJECT_TASK", 4);
    public static final /* enum */ SFTaskDefinition$TaskTypes COMPLEX_TASK = new SFTaskDefinition$TaskTypes("COMPLEX_TASK", 5);
    public static SFTaskDefinition$TaskTypes[] Values;
    private static final /* synthetic */ SFTaskDefinition$TaskTypes[] aavt;

    public static SFTaskDefinition$TaskTypes[] values() {
        return (SFTaskDefinition$TaskTypes[])aavt.clone();
    }

    public static SFTaskDefinition$TaskTypes valueOf(String string) {
        return Enum.valueOf(SFTaskDefinition$TaskTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTaskDefinition$TaskTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static final int getValueCount() {
        return Values.length;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < SFTaskDefinition$TaskTypes.getValueCount();
    }

    public static final SFTaskDefinition$TaskTypes getValueByOrdinal(int n) {
        return Values[n];
    }

    private static /* synthetic */ SFTaskDefinition$TaskTypes[] kic() {
        return new SFTaskDefinition$TaskTypes[]{KILL_TASK, DISCOVERY_TASK, CREATE_OBJECT_TASK, GATHER_TASK, USE_SKILL_ON_OBJECT_TASK, COMPLEX_TASK};
    }

    static {
        aavt = SFTaskDefinition$TaskTypes.kic();
        Values = (SFTaskDefinition$TaskTypes[])SFTaskDefinition$TaskTypes.class.getEnumConstants();
    }
}

