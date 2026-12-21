// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFVector3;

public class alk
extends gcu
implements lct {
    private SFVector3 aGn;
    private jei aGo;
    private SFVector3 aGp;
    private jei aGq;
    private ciw aGr;

    public alk(boolean bl2) {
        super(bl2);
        this.ObjectType = 146;
    }

    @Override
    protected void q() {
        super.q();
        ciw ciw2 = (ciw)hsj.bwS().get(this.br());
        if (ciw2 == null) {
            dkh.c(5, "SFTrackFlag", "handleMeshObjectAdded() No trackflaginfo for this: " + this.getResourceName());
            assert (false);
            return;
        }
        this.a(ciw2);
        Map map2 = ezk.iG(this.bu().getFileName());
        assert (map2 != null);
        dqc dqc2 = (dqc)map2.get("AttachPoint Object Owner Display");
        assert (dqc2 != null);
        this.aGp = dqc2.kD();
        this.aGq = dqc2.asF();
        dqc2 = (dqc)map2.get("AttachPoint_Structure Spawn Delta");
        assert (dqc2 != null);
        this.aGn = dqc2.kD();
        this.aGo = dqc2.asF();
    }

    public final SFVector3 yV() {
        return this.aGn;
    }

    public final jei yW() {
        return this.aGo;
    }

    public final SFVector3 yX() {
        return this.aGp;
    }

    public final jei yY() {
        return this.aGq;
    }

    public final ciw yZ() {
        return this.aGr;
    }

    public final void a(ciw ciw2) {
        this.aGr = ciw2;
    }
}

