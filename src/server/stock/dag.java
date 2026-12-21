// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.ai.SFAIMoveMessage$SFAIMoveDirectionTypes;
import spenefett.gamelogic.message.ai.SFAIMoveMessage$SFAIMoveModeTypes;

public class dag
extends yd {
    public int ND;
    public int ekE;
    public float lB;

    dag() {
        super(13323);
    }

    public static int gj(String string) {
        if (string == null) {
            return -1;
        }
        for (SFAIMoveMessage$SFAIMoveModeTypes sFAIMoveMessage$SFAIMoveModeTypes : SFAIMoveMessage$SFAIMoveModeTypes.Values) {
            if (!string.equalsIgnoreCase(sFAIMoveMessage$SFAIMoveModeTypes.name())) continue;
            return SFAIMoveMessage$SFAIMoveModeTypes.Values.indexOf((Object)sFAIMoveMessage$SFAIMoveModeTypes);
        }
        return -1;
    }

    public static String nc(int n2) {
        if (n2 < 0) {
            return null;
        }
        return ((SFAIMoveMessage$SFAIMoveModeTypes)((Object)SFAIMoveMessage$SFAIMoveModeTypes.Values.get(n2))).name();
    }

    public static int gk(String string) {
        if (string == null) {
            return -1;
        }
        for (SFAIMoveMessage$SFAIMoveDirectionTypes sFAIMoveMessage$SFAIMoveDirectionTypes : SFAIMoveMessage$SFAIMoveDirectionTypes.Values) {
            if (!string.equalsIgnoreCase(sFAIMoveMessage$SFAIMoveDirectionTypes.name())) continue;
            return SFAIMoveMessage$SFAIMoveDirectionTypes.Values.indexOf((Object)sFAIMoveMessage$SFAIMoveDirectionTypes);
        }
        return -1;
    }

    public static String nd(int n2) {
        if (n2 < 0) {
            return null;
        }
        return ((SFAIMoveMessage$SFAIMoveDirectionTypes)((Object)SFAIMoveMessage$SFAIMoveDirectionTypes.Values.get(n2))).name();
    }
}

