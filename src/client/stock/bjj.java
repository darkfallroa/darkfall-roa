// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gui.darkfall.chat.SFChatUICommand;

class bjj {
    SFChatUICommand jwx;
    String Description;
    SFChatCommandParameter[] jwy;
    SFPlayerAccessLevelType jwz;

    bjj(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatUICommand sFChatUICommand, String string, SFChatCommandParameter ... sFChatCommandParameterArray) {
        this.jwx = sFChatUICommand;
        this.Description = string;
        this.jwy = sFChatCommandParameterArray;
        this.jwz = sFPlayerAccessLevelType;
    }
}

