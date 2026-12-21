// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFGameTime;

public abstract class cwl
extends SFPhysicalObject
implements cgj {
    private String gtf = null;

    public cwl(boolean bl) {
        super(bl);
        this.ObjectType = 124;
    }

    public final String hlo() {
        return this.gtf;
    }

    public final void apa(String string) {
        this.gtf = string;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }
}

