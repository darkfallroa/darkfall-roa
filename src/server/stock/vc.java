// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFScatterToolWorker$ScatterStates;

class vc {
    static final /* synthetic */ int[] TE;

    static {
        TE = new int[SFScatterToolWorker$ScatterStates.values().length];
        try {
            vc.TE[SFScatterToolWorker$ScatterStates.IDLE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            vc.TE[SFScatterToolWorker$ScatterStates.START.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            vc.TE[SFScatterToolWorker$ScatterStates.SENDING_RAYS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            vc.TE[SFScatterToolWorker$ScatterStates.RECEIVED_RAY_RESPONSES.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            vc.TE[SFScatterToolWorker$ScatterStates.CREATING_SCATTEROBJECTS.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            vc.TE[SFScatterToolWorker$ScatterStates.ADDING_TO_WORLD.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            vc.TE[SFScatterToolWorker$ScatterStates.DONE.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

