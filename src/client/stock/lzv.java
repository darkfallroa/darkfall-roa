// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class lzv
extends SFMiddlewareMessage {
    public SFGUID dhk;
    public int biua;
    public int biub;
    public int biuc;
    public int biud;
    public int biue;
    public int biuf;

    lzv() {
        super(268);
    }

    public String toString() {
        return "GUID=" + String.valueOf(this.dhk) + ", BPSIn=" + this.biua + ", BPSOut=" + this.biub + ", ImmediateLatency=" + this.biuc + ", ImmediateFPS=" + this.biue + ", StabilizedLatency=" + this.biud + ", MinimumLatency=" + this.biuf;
    }
}

