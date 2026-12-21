// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.logicobject.worldbuilder;

final class SFScatterToolWorker$ScatterStates
extends Enum {
    public static final /* enum */ SFScatterToolWorker$ScatterStates IDLE = new SFScatterToolWorker$ScatterStates("IDLE", 0);
    public static final /* enum */ SFScatterToolWorker$ScatterStates START = new SFScatterToolWorker$ScatterStates("START", 1);
    public static final /* enum */ SFScatterToolWorker$ScatterStates SENDING_RAYS = new SFScatterToolWorker$ScatterStates("SENDING_RAYS", 2);
    public static final /* enum */ SFScatterToolWorker$ScatterStates RECEIVED_RAY_RESPONSES = new SFScatterToolWorker$ScatterStates("RECEIVED_RAY_RESPONSES", 3);
    public static final /* enum */ SFScatterToolWorker$ScatterStates CREATING_SCATTEROBJECTS = new SFScatterToolWorker$ScatterStates("CREATING_SCATTEROBJECTS", 4);
    public static final /* enum */ SFScatterToolWorker$ScatterStates ADDING_TO_WORLD = new SFScatterToolWorker$ScatterStates("ADDING_TO_WORLD", 5);
    public static final /* enum */ SFScatterToolWorker$ScatterStates DONE = new SFScatterToolWorker$ScatterStates("DONE", 6);
    private static final /* synthetic */ SFScatterToolWorker$ScatterStates[] azc;

    public static SFScatterToolWorker$ScatterStates[] values() {
        return (SFScatterToolWorker$ScatterStates[])azc.clone();
    }

    public static SFScatterToolWorker$ScatterStates valueOf(String string) {
        return Enum.valueOf(SFScatterToolWorker$ScatterStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFScatterToolWorker$ScatterStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFScatterToolWorker$ScatterStates[] ajb() {
        return new SFScatterToolWorker$ScatterStates[]{IDLE, START, SENDING_RAYS, RECEIVED_RAY_RESPONSES, CREATING_SCATTEROBJECTS, ADDING_TO_WORLD, DONE};
    }

    static {
        azc = SFScatterToolWorker$ScatterStates.ajb();
    }
}

