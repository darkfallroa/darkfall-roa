// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.environment;

public final class SFEnvironmentObjectTypes
extends Enum {
    public static final /* enum */ SFEnvironmentObjectTypes INVALID = new SFEnvironmentObjectTypes("INVALID", 0);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_MOON_BLUE = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_MOON_BLUE", 1);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_MOON_RED = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_MOON_RED", 2);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_SUN = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_SUN", 3);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_WIND = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_WIND", 4);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_ATMOSPHERE = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_ATMOSPHERE", 5);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_HEMISPHERE = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_HEMISPHERE", 6);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_FOG = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_FOG", 7);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_MOON_GHOST = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_MOON_GHOST", 8);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_STARDOME = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_STARDOME", 9);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_METEOR_BELT = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_METEOR_BELT", 10);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_RAIN = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_RAIN", 11);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_SNOW = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_SNOW", 12);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_LIGHT_MANAGER = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_LIGHT_MANAGER", 13);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_AUDIO_AMBIENCE = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_AUDIO_AMBIENCE", 14);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_AUDIO_ENVIRONMENTAL = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_AUDIO_ENVIRONMENTAL", 15);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_SAND = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_SAND", 16);
    public static final /* enum */ SFEnvironmentObjectTypes ENVIRONMENT_TYPE_SEASTORM = new SFEnvironmentObjectTypes("ENVIRONMENT_TYPE_SEASTORM", 17);
    private static final /* synthetic */ SFEnvironmentObjectTypes[] mot;

    public static SFEnvironmentObjectTypes[] values() {
        return (SFEnvironmentObjectTypes[])mot.clone();
    }

    public static SFEnvironmentObjectTypes valueOf(String string) {
        return Enum.valueOf(SFEnvironmentObjectTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFEnvironmentObjectTypes() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFEnvironmentObjectTypes[] exe() {
        return new SFEnvironmentObjectTypes[]{INVALID, ENVIRONMENT_TYPE_MOON_BLUE, ENVIRONMENT_TYPE_MOON_RED, ENVIRONMENT_TYPE_SUN, ENVIRONMENT_TYPE_WIND, ENVIRONMENT_TYPE_ATMOSPHERE, ENVIRONMENT_TYPE_HEMISPHERE, ENVIRONMENT_TYPE_FOG, ENVIRONMENT_TYPE_MOON_GHOST, ENVIRONMENT_TYPE_STARDOME, ENVIRONMENT_TYPE_METEOR_BELT, ENVIRONMENT_TYPE_RAIN, ENVIRONMENT_TYPE_SNOW, ENVIRONMENT_TYPE_LIGHT_MANAGER, ENVIRONMENT_TYPE_AUDIO_AMBIENCE, ENVIRONMENT_TYPE_AUDIO_ENVIRONMENTAL, ENVIRONMENT_TYPE_SAND, ENVIRONMENT_TYPE_SEASTORM};
    }

    static {
        mot = SFEnvironmentObjectTypes.exe();
    }
}

