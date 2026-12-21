// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.worldbuilder.managers.SFObjectPreprocessor$ProcessingStates;

class ktf {
    static final /* synthetic */ int[] kKk;

    static {
        kKk = new int[SFObjectPreprocessor$ProcessingStates.values().length];
        try {
            ktf.kKk[SFObjectPreprocessor$ProcessingStates.START.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ktf.kKk[SFObjectPreprocessor$ProcessingStates.STEP1_CREATE_XML.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ktf.kKk[SFObjectPreprocessor$ProcessingStates.STEP3_CONVERT_TO_SFM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ktf.kKk[SFObjectPreprocessor$ProcessingStates.STEP4_UPDATE_XML_FILES.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ktf.kKk[SFObjectPreprocessor$ProcessingStates.STEP4_ENGINE_FIX_XML.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ktf.kKk[SFObjectPreprocessor$ProcessingStates.STEP5_DOING_COLLISION_PREPROCESS.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ktf.kKk[SFObjectPreprocessor$ProcessingStates.STEP5_COLLISION_PREPROCESS.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ktf.kKk[SFObjectPreprocessor$ProcessingStates.STEP_FILE_DONE.ordinal()] = 8;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ktf.kKk[SFObjectPreprocessor$ProcessingStates.STEP_DONE_ALL.ordinal()] = 9;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ktf.kKk[SFObjectPreprocessor$ProcessingStates.STEP_DUMP_FILES.ordinal()] = 10;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ktf.kKk[SFObjectPreprocessor$ProcessingStates.STEP_DUMPING_FILES.ordinal()] = 11;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ktf.kKk[SFObjectPreprocessor$ProcessingStates.STEP_REMOVE_ME.ordinal()] = 12;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

