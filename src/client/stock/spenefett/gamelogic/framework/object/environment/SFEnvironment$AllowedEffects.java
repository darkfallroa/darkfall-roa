// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.environment;

public final class SFEnvironment$AllowedEffects
extends Enum {
    public static final /* enum */ SFEnvironment$AllowedEffects NONE = new SFEnvironment$AllowedEffects("NONE", 0);
    public static final /* enum */ SFEnvironment$AllowedEffects RAIN = new SFEnvironment$AllowedEffects("RAIN", 1);
    public static final /* enum */ SFEnvironment$AllowedEffects SNOW = new SFEnvironment$AllowedEffects("SNOW", 2);
    public static final /* enum */ SFEnvironment$AllowedEffects ASH = new SFEnvironment$AllowedEffects("ASH", 3);
    public static final /* enum */ SFEnvironment$AllowedEffects SANDSTORM = new SFEnvironment$AllowedEffects("SANDSTORM", 4);
    public static final /* enum */ SFEnvironment$AllowedEffects SEASTORM = new SFEnvironment$AllowedEffects("SEASTORM", 5);
    private static final /* synthetic */ SFEnvironment$AllowedEffects[] mle;

    public static SFEnvironment$AllowedEffects[] values() {
        return (SFEnvironment$AllowedEffects[])mle.clone();
    }

    public static SFEnvironment$AllowedEffects valueOf(String string) {
        return Enum.valueOf(SFEnvironment$AllowedEffects.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFEnvironment$AllowedEffects() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFEnvironment$AllowedEffects[] ewk() {
        return new SFEnvironment$AllowedEffects[]{NONE, RAIN, SNOW, ASH, SANDSTORM, SEASTORM};
    }

    static {
        mle = SFEnvironment$AllowedEffects.ewk();
    }
}

