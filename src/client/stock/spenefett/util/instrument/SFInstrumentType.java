// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util.instrument;

public final class SFInstrumentType
extends Enum {
    public static final /* enum */ SFInstrumentType LUTE = new SFInstrumentType("LUTE", 0, 1, "audio/instruments/lute", 48, 84, 60, null);
    public static final /* enum */ SFInstrumentType FLUTE = new SFInstrumentType("FLUTE", 1, 2, "audio/instruments/flute", 60, 96, 72, null);
    public static final /* enum */ SFInstrumentType HARP = new SFInstrumentType("HARP", 2, 3, "audio/instruments/harp", 48, 84, 60, null);
    public static final /* enum */ SFInstrumentType DRUM = new SFInstrumentType("DRUM", 3, 4, "audio/instruments/drum", -1, -1, -1, new int[]{36, 41, 45, 48, 38, 37});
    private final int cymt;
    private final String cymu;
    private final int cymv;
    private final int cymw;
    private final int cymx;
    private final int[] cymy;
    private int cymz = 0;
    private int cyna = 0;
    private static final /* synthetic */ SFInstrumentType[] cynb;

    public static SFInstrumentType[] values() {
        return (SFInstrumentType[])cynb.clone();
    }

    public static SFInstrumentType valueOf(String string) {
        return Enum.valueOf(SFInstrumentType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFInstrumentType(int n3, int n4, int n5, int[] nArray) {
        void var8_6;
        void var7_5;
        void var2_-1;
        void var1_-1;
        this.cymt = n3;
        this.cymu = (String)n4;
        this.cymv = n5;
        this.cymw = (int)nArray;
        this.cymx = var7_5;
        this.cymy = (int[])(var8_6 == null ? new int[]{} : var8_6);
    }

    public int smp() {
        return this.cymt;
    }

    public String getSampleFolder() {
        return this.cymu;
    }

    public int getMinNote() {
        return this.cymv;
    }

    public int getMaxNote() {
        return this.cymw;
    }

    public int getKeyboardBase() {
        return this.cymx;
    }

    public int[] getDrumHits() {
        return (int[])this.cymy.clone();
    }

    public boolean isPercussion() {
        return this.cymy.length > 0;
    }

    public int getHoldAnimState() {
        return this.cymz;
    }

    public int getPlayAnimState() {
        return this.cyna;
    }

    public void setAnimStates(int n, int n2) {
        this.cymz = n;
        this.cyna = n2;
    }

    public static SFInstrumentType fromPlayAnimState(int n) {
        if (n <= 0) {
            return null;
        }
        for (SFInstrumentType sFInstrumentType : SFInstrumentType.values()) {
            if (sFInstrumentType.cyna != n) continue;
            return sFInstrumentType;
        }
        return null;
    }

    public static SFInstrumentType fromHoldAnimState(int n) {
        if (n <= 0) {
            return null;
        }
        for (SFInstrumentType sFInstrumentType : SFInstrumentType.values()) {
            if (sFInstrumentType.cymz != n) continue;
            return sFInstrumentType;
        }
        return null;
    }

    public static SFInstrumentType fromId(int n) {
        for (SFInstrumentType sFInstrumentType : SFInstrumentType.values()) {
            if (sFInstrumentType.cymt != n) continue;
            return sFInstrumentType;
        }
        return null;
    }

    private static /* synthetic */ SFInstrumentType[] ysm() {
        return new SFInstrumentType[]{LUTE, FLUTE, HARP, DRUM};
    }

    static {
        cynb = SFInstrumentType.ysm();
        LUTE.setAnimStates(83886584, 83886580);
        FLUTE.setAnimStates(83886585, 83886581);
        HARP.setAnimStates(83886586, 83886582);
        DRUM.setAnimStates(83886587, 83886583);
    }
}

