// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util.translations;

import spenefett.util.jni.SFJNStub;

public final class SFLocale
extends Enum {
    public static final /* enum */ SFLocale EN_GB = new SFLocale("EN_GB", 0);
    public static final /* enum */ SFLocale ZH_HANS = new SFLocale("ZH_HANS", 1);
    public static final /* enum */ SFLocale DE = new SFLocale("DE", 2);
    public static final /* enum */ SFLocale ES = new SFLocale("ES", 3);
    public static final /* enum */ SFLocale FR = new SFLocale("FR", 4);
    public static final /* enum */ SFLocale PT_BR = new SFLocale("PT_BR", 5);
    public static final /* enum */ SFLocale RU = new SFLocale("RU", 6);
    private static final /* synthetic */ SFLocale[] bvri;

    public static SFLocale[] values() {
        return (SFLocale[])bvri.clone();
    }

    public static SFLocale valueOf(String string) {
        return Enum.valueOf(SFLocale.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFLocale() {
        void var2_-1;
        void var1_-1;
    }

    public String getPropertiesPath() {
        return "translations/" + this.name() + ".properties";
    }

    public static SFLocale getCurrent() {
        String string = SFJNStub.getRegistryValue("Language");
        if (string == null) {
            nhv.acz("SFLocale", "'Language' registry missing, falling back to EN_GB");
            return EN_GB;
        }
        if (string.equals("EN")) {
            return EN_GB;
        }
        if (string.equals("CN")) {
            return ZH_HANS;
        }
        if (string.equals("DE")) {
            return DE;
        }
        if (string.equals("ES")) {
            return ES;
        }
        if (string.equals("FR")) {
            return FR;
        }
        if (string.equals("PT_BR")) {
            return PT_BR;
        }
        if (string.equals("RU")) {
            return RU;
        }
        nhv.acz("SFLocale", "Unknown language '" + string + "', falling back to EN_GB");
        return EN_GB;
    }

    private static /* synthetic */ SFLocale[] sxc() {
        return new SFLocale[]{EN_GB, ZH_HANS, DE, ES, FR, PT_BR, RU};
    }

    static {
        bvri = SFLocale.sxc();
    }
}

