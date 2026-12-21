// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class dky
extends SFMiddlewareMessage {
    public SFGUID eub;
    public SFGUID euc;
    public String eud;
    public int eue;
    public Object euf;

    dky() {
        super(270);
    }

    public String toString() {
        return "OriginalMsg: ClassName = " + this.eud + ", ToGUID = " + this.euc + ", FromGUID = " + this.eub + ", TypeID = " + this.eue;
    }
}

