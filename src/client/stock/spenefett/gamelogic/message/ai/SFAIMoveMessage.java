// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.ai;

import spenefett.gamelogic.message.ai.SFAIMoveMessage$SFAIMoveDirectionTypes;
import spenefett.gamelogic.message.ai.SFAIMoveMessage$SFAIMoveModeTypes;

public class SFAIMoveMessage
extends eli {
    public int afnb;
    public int afnc;
    public float avy;

    public SFAIMoveMessage() {
        super(13323);
    }

    public static int auh(String string) {
        if (string == null) {
            return -1;
        }
        for (SFAIMoveMessage$SFAIMoveModeTypes sFAIMoveMessage$SFAIMoveModeTypes : SFAIMoveMessage$SFAIMoveModeTypes.Values) {
            if (!string.equalsIgnoreCase(sFAIMoveMessage$SFAIMoveModeTypes.name())) continue;
            return SFAIMoveMessage$SFAIMoveModeTypes.Values.indexOf((Object)sFAIMoveMessage$SFAIMoveModeTypes);
        }
        return -1;
    }

    public static String chw(int n) {
        if (n < 0) {
            return null;
        }
        return ((SFAIMoveMessage$SFAIMoveModeTypes)((Object)SFAIMoveMessage$SFAIMoveModeTypes.Values.get(n))).name();
    }

    public static int aui(String string) {
        if (string == null) {
            return -1;
        }
        for (SFAIMoveMessage$SFAIMoveDirectionTypes sFAIMoveMessage$SFAIMoveDirectionTypes : SFAIMoveMessage$SFAIMoveDirectionTypes.Values) {
            if (!string.equalsIgnoreCase(sFAIMoveMessage$SFAIMoveDirectionTypes.name())) continue;
            return SFAIMoveMessage$SFAIMoveDirectionTypes.Values.indexOf((Object)sFAIMoveMessage$SFAIMoveDirectionTypes);
        }
        return -1;
    }

    public static String chx(int n) {
        if (n < 0) {
            return null;
        }
        return ((SFAIMoveMessage$SFAIMoveDirectionTypes)((Object)SFAIMoveMessage$SFAIMoveDirectionTypes.Values.get(n))).name();
    }
}

