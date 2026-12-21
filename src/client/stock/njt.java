// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFVector3;

public class njt
extends SFObject {
    private SFVector3 SourcePosition;
    private SFVector3 TargetPosition;
    private String btwx;

    public final SFVector3 skc() {
        return this.SourcePosition;
    }

    public final void ake(SFVector3 sFVector3) {
        this.SourcePosition = sFVector3;
    }

    public final String skd() {
        return this.btwx;
    }

    public final void bsy(String string) {
        this.btwx = string;
    }

    public final SFVector3 ske() {
        return this.TargetPosition;
    }

    public final void akf(SFVector3 sFVector3) {
        this.TargetPosition = sFVector3;
    }
}

