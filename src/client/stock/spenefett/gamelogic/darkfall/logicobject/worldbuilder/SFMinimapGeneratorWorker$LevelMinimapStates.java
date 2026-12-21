// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.logicobject.worldbuilder;

final class SFMinimapGeneratorWorker$LevelMinimapStates
extends Enum {
    public static final /* enum */ SFMinimapGeneratorWorker$LevelMinimapStates READY = new SFMinimapGeneratorWorker$LevelMinimapStates("READY", 0);
    public static final /* enum */ SFMinimapGeneratorWorker$LevelMinimapStates START = new SFMinimapGeneratorWorker$LevelMinimapStates("START", 1);
    public static final /* enum */ SFMinimapGeneratorWorker$LevelMinimapStates LOAD_LEVEL = new SFMinimapGeneratorWorker$LevelMinimapStates("LOAD_LEVEL", 2);
    public static final /* enum */ SFMinimapGeneratorWorker$LevelMinimapStates LOADING_LEVEL = new SFMinimapGeneratorWorker$LevelMinimapStates("LOADING_LEVEL", 3);
    public static final /* enum */ SFMinimapGeneratorWorker$LevelMinimapStates LEVEL_LOADED = new SFMinimapGeneratorWorker$LevelMinimapStates("LEVEL_LOADED", 4);
    public static final /* enum */ SFMinimapGeneratorWorker$LevelMinimapStates SAFETY_WAIT = new SFMinimapGeneratorWorker$LevelMinimapStates("SAFETY_WAIT", 5);
    public static final /* enum */ SFMinimapGeneratorWorker$LevelMinimapStates REPLACING_SHADERS = new SFMinimapGeneratorWorker$LevelMinimapStates("REPLACING_SHADERS", 6);
    public static final /* enum */ SFMinimapGeneratorWorker$LevelMinimapStates SHADERS_REPLACED = new SFMinimapGeneratorWorker$LevelMinimapStates("SHADERS_REPLACED", 7);
    public static final /* enum */ SFMinimapGeneratorWorker$LevelMinimapStates TAKE_SCREEN_FROM_TOP = new SFMinimapGeneratorWorker$LevelMinimapStates("TAKE_SCREEN_FROM_TOP", 8);
    public static final /* enum */ SFMinimapGeneratorWorker$LevelMinimapStates TAKE_SCREEN_FROM_ISOMETRIC = new SFMinimapGeneratorWorker$LevelMinimapStates("TAKE_SCREEN_FROM_ISOMETRIC", 9);
    private static final /* synthetic */ SFMinimapGeneratorWorker$LevelMinimapStates[] ayj;

    public static SFMinimapGeneratorWorker$LevelMinimapStates[] values() {
        return (SFMinimapGeneratorWorker$LevelMinimapStates[])ayj.clone();
    }

    public static SFMinimapGeneratorWorker$LevelMinimapStates valueOf(String string) {
        return Enum.valueOf(SFMinimapGeneratorWorker$LevelMinimapStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMinimapGeneratorWorker$LevelMinimapStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFMinimapGeneratorWorker$LevelMinimapStates[] ain() {
        return new SFMinimapGeneratorWorker$LevelMinimapStates[]{READY, START, LOAD_LEVEL, LOADING_LEVEL, LEVEL_LOADED, SAFETY_WAIT, REPLACING_SHADERS, SHADERS_REPLACED, TAKE_SCREEN_FROM_TOP, TAKE_SCREEN_FROM_ISOMETRIC};
    }

    static {
        ayj = SFMinimapGeneratorWorker$LevelMinimapStates.ain();
    }
}

