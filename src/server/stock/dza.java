// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatCommand$SFChatCommandParameterType;

public class dza {
    private final int Type;
    private final String eKW;

    public dza(String string) {
        this.eKW = string;
        this.Type = SFChatCommand$SFChatCommandParameterType.STRING.ordinal();
    }

    public dza(int n2) {
        this.eKW = Integer.toString(n2);
        this.Type = SFChatCommand$SFChatCommandParameterType.INTEGER.ordinal();
    }

    public dza(float f2) {
        this.eKW = Float.toString(f2);
        this.Type = SFChatCommand$SFChatCommandParameterType.FLOAT.ordinal();
    }

    public dza(double d2) {
        this.eKW = Double.toString(d2);
        this.Type = SFChatCommand$SFChatCommandParameterType.DOUBLE.ordinal();
    }

    public dza(boolean bl2) {
        this.eKW = Boolean.toString(bl2);
        this.Type = SFChatCommand$SFChatCommandParameterType.BOOLEAN.ordinal();
    }

    public SFChatCommand$SFChatCommandParameterType axN() {
        return SFChatCommand$SFChatCommandParameterType.VALUES[this.Type];
    }

    public String getStringValue() {
        return this.eKW;
    }

    public Integer axO() {
        if (this.axN() == SFChatCommand$SFChatCommandParameterType.INTEGER) {
            try {
                return Integer.parseInt(this.eKW);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return null;
    }

    public Float axP() {
        if (this.axN() == SFChatCommand$SFChatCommandParameterType.FLOAT) {
            try {
                return Float.valueOf(Float.parseFloat(this.eKW));
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return null;
    }

    public Double axQ() {
        if (this.axN() == SFChatCommand$SFChatCommandParameterType.DOUBLE) {
            try {
                return Double.parseDouble(this.eKW);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return null;
    }

    public Boolean axR() {
        if (this.axN() == SFChatCommand$SFChatCommandParameterType.BOOLEAN) {
            try {
                return Boolean.parseBoolean(this.eKW);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return null;
    }

    public String toString() {
        return this.axN().toString() + ":" + this.eKW;
    }
}

