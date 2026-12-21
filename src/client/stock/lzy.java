// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class lzy
extends SFMiddlewareMessage {
    public SFGUID nvz;
    public SFGUID acon;
    public String biuk;
    public int biul;
    public Object bium;

    lzy() {
        super(270);
    }

    public String toString() {
        return "OriginalMsg: ClassName = " + this.biuk + ", ToGUID = " + String.valueOf(this.acon) + ", FromGUID = " + String.valueOf(this.nvz) + ", TypeID = " + this.biul;
    }
}

