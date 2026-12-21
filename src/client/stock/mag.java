// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.middlewaremessage.SFMiddlewareMessage;

public class mag
extends SFMiddlewareMessage {
    private SFNodeInfo[] biwj = null;

    mag() {
        super(257);
    }

    public SFNodeInfo[] qqs() {
        return this.biwj;
    }

    public void aab(SFNodeInfo[] sFNodeInfoArray) {
        this.biwj = sFNodeInfoArray;
    }
}

