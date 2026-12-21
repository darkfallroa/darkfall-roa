// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatCommand$SFChatCommandParameterType;

public class bik {
    private final int jqz;
    private final String jra;

    public bik(String string) {
        this.jra = string;
        this.jqz = SFChatCommand$SFChatCommandParameterType.STRING.ordinal();
    }

    public bik(int n) {
        this.jra = Integer.toString(n);
        this.jqz = SFChatCommand$SFChatCommandParameterType.INTEGER.ordinal();
    }

    public bik(float f) {
        this.jra = Float.toString(f);
        this.jqz = SFChatCommand$SFChatCommandParameterType.FLOAT.ordinal();
    }

    public bik(double d) {
        this.jra = Double.toString(d);
        this.jqz = SFChatCommand$SFChatCommandParameterType.DOUBLE.ordinal();
    }

    public bik(boolean bl) {
        this.jra = Boolean.toString(bl);
        this.jqz = SFChatCommand$SFChatCommandParameterType.BOOLEAN.ordinal();
    }

    public SFChatCommand$SFChatCommandParameterType dsq() {
        return SFChatCommand$SFChatCommandParameterType.VALUES[this.jqz];
    }

    public String aqc() {
        return this.jra;
    }

    public Integer dsr() {
        if (this.dsq() == SFChatCommand$SFChatCommandParameterType.INTEGER) {
            try {
                return Integer.parseInt(this.jra);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return null;
    }

    public Float dss() {
        if (this.dsq() == SFChatCommand$SFChatCommandParameterType.FLOAT) {
            try {
                return Float.valueOf(Float.parseFloat(this.jra));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return null;
    }

    public Double dst() {
        if (this.dsq() == SFChatCommand$SFChatCommandParameterType.DOUBLE) {
            try {
                return Double.parseDouble(this.jra);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return null;
    }

    public Boolean dsu() {
        if (this.dsq() == SFChatCommand$SFChatCommandParameterType.BOOLEAN) {
            try {
                return Boolean.parseBoolean(this.jra);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return null;
    }

    public String toString() {
        return this.dsq().toString() + ":" + this.jra;
    }
}

