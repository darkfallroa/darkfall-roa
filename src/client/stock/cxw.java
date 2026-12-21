// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cxw
extends SFPhysicalObject
implements cgj {
    private SFVector3 ske;
    private nir skf;
    private SFVector3 skg;
    private nir skh;
    private cxy ski;

    public cxw(boolean bl) {
        super(bl);
        this.ObjectType = 146;
    }

    @Override
    public void gwm() {
        super.gwm();
        cxy cxy2 = (cxy)SFGamelogicInfo.sex().get(this.getResourceType());
        if (cxy2 == null) {
            nhv.aav(5, "SFTrackFlag", "handleMeshObjectAdded() No trackflaginfo for this: " + this.gwa());
            assert (false);
            return;
        }
        this.aaa(cxy2);
        Map map2 = afl.acb(this.gdz().getFileName());
        assert (map2 != null);
        afk afk2 = (afk)map2.get("AttachPoint Object Owner Display");
        assert (afk2 != null);
        this.skg = afk2.amy();
        this.skh = afk2.amz();
        afk2 = (afk)map2.get("AttachPoint_Structure Spawn Delta");
        assert (afk2 != null);
        this.ske = afk2.amy();
        this.skf = afk2.amz();
    }

    public final SFVector3 hpb() {
        return this.ske;
    }

    public final nir hpc() {
        return this.skf;
    }

    public final SFVector3 hpd() {
        return this.skg;
    }

    public final nir hpe() {
        return this.skh;
    }

    public final cxy hpf() {
        return this.ski;
    }

    public final void aaa(cxy cxy2) {
        this.ski = cxy2;
    }
}

