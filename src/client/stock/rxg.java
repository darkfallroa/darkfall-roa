// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;
import spenefett.gamelogic.framework.object.chat.SFChatTextModifier$Motion;

public final class rxg {
    public static final rxg cswz = new rxg("", 5.5, 1.0f, SFChatTextModifier$Motion.NONE);
    public final String csxa;
    public final SFChatTextModifier$Motion csxb;
    public final double csxc;
    public final float csxd;
    private static final double csxe = 5.5;

    rxg(String string, double d, float f, SFChatTextModifier$Motion sFChatTextModifier$Motion) {
        this.csxa = string;
        this.csxc = d > 0.0 ? d : 5.5;
        this.csxd = f > 0.0f ? f : 1.0f;
        this.csxb = sFChatTextModifier$Motion == null ? SFChatTextModifier$Motion.NONE : sFChatTextModifier$Motion;
    }

    static SFChatTextModifier$Motion cpr(String string) {
        if (string == null) {
            return SFChatTextModifier$Motion.NONE;
        }
        String string2 = string.trim().toUpperCase(Locale.ROOT);
        if (string2.equals("FLASH")) {
            return SFChatTextModifier$Motion.FLASH;
        }
        if (string2.equals("WAVE")) {
            return SFChatTextModifier$Motion.WAVE;
        }
        if (string2.equals("SHAKE")) {
            return SFChatTextModifier$Motion.SHAKE;
        }
        return SFChatTextModifier$Motion.NONE;
    }
}

