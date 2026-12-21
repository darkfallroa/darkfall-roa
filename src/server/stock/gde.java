// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.util.SFGameTime;

public class gde
extends esw
implements lct {
    public final String aeY;
    private double hfs = 0.0;
    private double hft = 0.0;

    public gde(String string) {
        if (string.startsWith("Delay:")) {
            try {
                this.hft = Double.parseDouble(string.substring(6, string.indexOf(" ")));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            this.aeY = string.substring(string.indexOf(" ") + 1);
        } else {
            this.aeY = string;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.hfs >= this.hft) {
            jaz jaz2 = (jaz)this.MessageDelegator.a(2315, this.getGUID(), bvd.cXO);
            jaz2.dNi = SFChatConstants$ChatMessageTarget.CHATTARGET_USER.ordinal();
            jaz2.dNk = this.aeY;
            jaz2.dNj = "dflauncher df";
            jaz2.gcy = "Chat Spammer";
            this.MessageDelegator.d(jaz2);
            this.hfs = sFGameTime.TotalTime;
        }
    }
}

