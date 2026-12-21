// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.managers;

final class SFObjectPreprocessor$ProcessingStates
extends Enum {
    public static final /* enum */ SFObjectPreprocessor$ProcessingStates START = new SFObjectPreprocessor$ProcessingStates("START", 0);
    public static final /* enum */ SFObjectPreprocessor$ProcessingStates STEP1_CREATE_XML = new SFObjectPreprocessor$ProcessingStates("STEP1_CREATE_XML", 1);
    public static final /* enum */ SFObjectPreprocessor$ProcessingStates STEP3_CONVERT_TO_SFM = new SFObjectPreprocessor$ProcessingStates("STEP3_CONVERT_TO_SFM", 2);
    public static final /* enum */ SFObjectPreprocessor$ProcessingStates STEP4_UPDATE_XML_FILES = new SFObjectPreprocessor$ProcessingStates("STEP4_UPDATE_XML_FILES", 3);
    public static final /* enum */ SFObjectPreprocessor$ProcessingStates STEP4_ENGINE_FIX_XML = new SFObjectPreprocessor$ProcessingStates("STEP4_ENGINE_FIX_XML", 4);
    public static final /* enum */ SFObjectPreprocessor$ProcessingStates STEP5_DOING_COLLISION_PREPROCESS = new SFObjectPreprocessor$ProcessingStates("STEP5_DOING_COLLISION_PREPROCESS", 5);
    public static final /* enum */ SFObjectPreprocessor$ProcessingStates STEP5_COLLISION_PREPROCESS = new SFObjectPreprocessor$ProcessingStates("STEP5_COLLISION_PREPROCESS", 6);
    public static final /* enum */ SFObjectPreprocessor$ProcessingStates STEP_FILE_DONE = new SFObjectPreprocessor$ProcessingStates("STEP_FILE_DONE", 7);
    public static final /* enum */ SFObjectPreprocessor$ProcessingStates STEP_DONE_ALL = new SFObjectPreprocessor$ProcessingStates("STEP_DONE_ALL", 8);
    public static final /* enum */ SFObjectPreprocessor$ProcessingStates STEP_DUMP_FILES = new SFObjectPreprocessor$ProcessingStates("STEP_DUMP_FILES", 9);
    public static final /* enum */ SFObjectPreprocessor$ProcessingStates STEP_DUMPING_FILES = new SFObjectPreprocessor$ProcessingStates("STEP_DUMPING_FILES", 10);
    public static final /* enum */ SFObjectPreprocessor$ProcessingStates STEP_REMOVE_ME = new SFObjectPreprocessor$ProcessingStates("STEP_REMOVE_ME", 11);
    private static final /* synthetic */ SFObjectPreprocessor$ProcessingStates[] cbyb;

    public static SFObjectPreprocessor$ProcessingStates[] values() {
        return (SFObjectPreprocessor$ProcessingStates[])cbyb.clone();
    }

    public static SFObjectPreprocessor$ProcessingStates valueOf(String string) {
        return Enum.valueOf(SFObjectPreprocessor$ProcessingStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFObjectPreprocessor$ProcessingStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFObjectPreprocessor$ProcessingStates[] uhu() {
        return new SFObjectPreprocessor$ProcessingStates[]{START, STEP1_CREATE_XML, STEP3_CONVERT_TO_SFM, STEP4_UPDATE_XML_FILES, STEP4_ENGINE_FIX_XML, STEP5_DOING_COLLISION_PREPROCESS, STEP5_COLLISION_PREPROCESS, STEP_FILE_DONE, STEP_DONE_ALL, STEP_DUMP_FILES, STEP_DUMPING_FILES, STEP_REMOVE_ME};
    }

    static {
        cbyb = SFObjectPreprocessor$ProcessingStates.uhu();
    }
}

