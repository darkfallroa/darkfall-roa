// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.logicobject.worldbuilder;

final class SFThumbnailGenerator$ThumbStates
extends Enum {
    public static final /* enum */ SFThumbnailGenerator$ThumbStates Unitialized = new SFThumbnailGenerator$ThumbStates("Unitialized", 0);
    public static final /* enum */ SFThumbnailGenerator$ThumbStates LoadFile = new SFThumbnailGenerator$ThumbStates("LoadFile", 1);
    public static final /* enum */ SFThumbnailGenerator$ThumbStates SendBoundInfoRequest = new SFThumbnailGenerator$ThumbStates("SendBoundInfoRequest", 2);
    public static final /* enum */ SFThumbnailGenerator$ThumbStates WaitingBoundInfoResponse = new SFThumbnailGenerator$ThumbStates("WaitingBoundInfoResponse", 3);
    public static final /* enum */ SFThumbnailGenerator$ThumbStates ReceivedBoundInfoResponse = new SFThumbnailGenerator$ThumbStates("ReceivedBoundInfoResponse", 4);
    public static final /* enum */ SFThumbnailGenerator$ThumbStates WaitingObjectMovementResponse = new SFThumbnailGenerator$ThumbStates("WaitingObjectMovementResponse", 5);
    public static final /* enum */ SFThumbnailGenerator$ThumbStates TakeScreenshot = new SFThumbnailGenerator$ThumbStates("TakeScreenshot", 6);
    public static final /* enum */ SFThumbnailGenerator$ThumbStates RemoveObject = new SFThumbnailGenerator$ThumbStates("RemoveObject", 7);
    public static final /* enum */ SFThumbnailGenerator$ThumbStates Finished = new SFThumbnailGenerator$ThumbStates("Finished", 8);
    private static final /* synthetic */ SFThumbnailGenerator$ThumbStates[] baf;

    public static SFThumbnailGenerator$ThumbStates[] values() {
        return (SFThumbnailGenerator$ThumbStates[])baf.clone();
    }

    public static SFThumbnailGenerator$ThumbStates valueOf(String string) {
        return Enum.valueOf(SFThumbnailGenerator$ThumbStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFThumbnailGenerator$ThumbStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFThumbnailGenerator$ThumbStates[] ajp() {
        return new SFThumbnailGenerator$ThumbStates[]{Unitialized, LoadFile, SendBoundInfoRequest, WaitingBoundInfoResponse, ReceivedBoundInfoResponse, WaitingObjectMovementResponse, TakeScreenshot, RemoveObject, Finished};
    }

    static {
        baf = SFThumbnailGenerator$ThumbStates.ajp();
    }
}

