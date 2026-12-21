// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class dgc
extends SFMiddlewareMessage {
    public SFGUID ab;
    public int eqm;
    public int eqn;
    public int eqo;
    public int eqp;
    public int eqq;
    public int eqr;

    dgc() {
        super(268);
    }

    public String toString() {
        return "GUID=" + this.ab + ", BPSIn=" + this.eqm + ", BPSOut=" + this.eqn + ", ImmediateLatency=" + this.eqo + ", ImmediateFPS=" + this.eqq + ", StabilizedLatency=" + this.eqp + ", MinimumLatency=" + this.eqr;
    }
}

