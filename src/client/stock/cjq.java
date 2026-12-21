// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public class cjq
extends cjc {
    private boolean plc = false;

    public cjq(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
    }

    @Override
    public final boolean gas() {
        return this.plc;
    }

    @Override
    public final boolean ano() {
        return false;
    }

    @Override
    protected void gbf() {
        assert (this.GUID != null);
        this.ple = this.GUID;
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        mpd2.dtz(1);
        mpd2.dua(64);
        mpd2.ahm(this.ple);
        mpd2.blu(this.GUID);
        mpd2.bmk(this.FileName);
        mpd2.bnr(true);
        mpd2.bmm("");
        mpd2.bml("");
        mpd2.setPosition(this.Position);
        mpd2.setRotation(this.Rotation);
        mpd2.amu(this.ResourceType);
        this.MessageDelegator.aaa(mpd2);
    }

    @Override
    protected void gbh() {
        this.plc = true;
    }
}

