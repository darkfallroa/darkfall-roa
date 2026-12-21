// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class koe
extends SFMiddlewareMessage {
    private SFNodeInfo[] kFm = null;

    koe() {
        super(257);
    }

    public SFNodeInfo[] cdn() {
        return this.kFm;
    }

    public void b(SFNodeInfo[] sFNodeInfoArray) {
        this.kFm = sFNodeInfoArray;
    }
}

