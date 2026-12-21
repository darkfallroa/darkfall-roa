// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.util.SFGameTime;

public class bkn
extends cgf
implements cgj {
    public final String ksk;
    private double ksl = 0.0;
    private double ksm = 0.0;

    public bkn(String string) {
        if (string.startsWith("Delay:")) {
            try {
                this.ksm = Double.parseDouble(string.substring(6, string.indexOf(" ")));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            this.ksk = string.substring(string.indexOf(" ") + 1);
        } else {
            this.ksk = string;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.ksl >= this.ksm) {
            euk euk2 = (euk)this.MessageDelegator.aap(2315, this.getGUID(), net.bpdb);
            euk2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_USER.ordinal();
            euk2.agbr = this.ksk;
            euk2.agbq = "dflauncher df";
            euk2.agbp = "Chat Spammer";
            this.MessageDelegator.abc(euk2);
            this.ksl = sFGameTime.TotalTime;
        }
    }
}

