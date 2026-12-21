// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class rka
extends cgf
implements dua {
    private static final long cnhf = 30000L;
    private static final int cnhg = 5;
    private static final int cnhh = 5000;
    private static final int cnhi = 300;
    private static rka cnhj = null;
    private final rjs cnhk = new rjs(30000L, 5, 5000);
    private duc cnhl = null;

    public static void aaa(ekm ekm2, String string, int n) {
        try {
            if (cnhj == null) {
                ekm ekm3 = ekm2;
                dxg dxg2 = ekm2.kbw().kbs().beo(net.bowd);
                if (dxg2 != null) {
                    ekm3 = dxg2;
                }
                rka rka2 = new rka();
                rka2.setGUID(ekm3.kbu());
                ekm3.aaa(rka2);
                if (rka2.getMessageDelegator() == null) {
                    nhv.aav(5, "SFFactionWarScoreRetryQueue", "could not be registered, the write is lost: " + rka.ckn(string));
                    return;
                }
                cnhj = rka2;
            }
            cnhj.acw(string, n);
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFFactionWarScoreRetryQueue", "offer() failed, the write is lost: " + String.valueOf(runtimeException) + " - " + rka.ckn(string));
            nhv.aad("SFFactionWarScoreRetryQueue", runtimeException);
        }
    }

    private void acw(String string, int n) {
        if (!this.cnhk.aaa(string, n, System.currentTimeMillis())) {
            nhv.aav(5, "SFFactionWarScoreRetryQueue", "giving up on a faction war score write after " + n + " failure(s) (" + this.cnhk.size() + " waiting): " + rka.ckn(string));
            return;
        }
        if (this.cnhl == null) {
            this.cnhl = new duc(30.0, this, 0);
            this.cnhl.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.cnhl);
        }
    }

    @Override
    public void aha(int n) {
        try {
            List list = this.cnhk.aef(System.currentTimeMillis());
            for (rjt rjt2 : list) {
                rjw.aaa(this.MessageDelegator, this.getGUID(), rjt2.cngg, rjt2.cngh);
            }
            if (!list.isEmpty()) {
                nhv.aav(3, "SFFactionWarScoreRetryQueue", "retried " + list.size() + " faction war score write(s), " + this.cnhk.size() + " still waiting");
            }
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFFactionWarScoreRetryQueue", "onInterval() failed: " + String.valueOf(runtimeException));
            nhv.aad("SFFactionWarScoreRetryQueue", runtimeException);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
    }

    @Override
    public void cleanUp() {
        if (this.cnhk.size() > 0) {
            nhv.aav(5, "SFFactionWarScoreRetryQueue", "removed with " + this.cnhk.size() + " faction war score write(s) still waiting; they are lost");
        }
        if (cnhj == this) {
            cnhj = null;
        }
        super.cleanUp();
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (rjw.aaa(this.MessageDelegator, sFMiddlewareMessage, "faction war retry queue")) {
            return;
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }

    private static String ckn(String string) {
        if (string == null) {
            return "";
        }
        return string.length() <= 300 ? string : string.substring(0, 300) + "...";
    }
}

