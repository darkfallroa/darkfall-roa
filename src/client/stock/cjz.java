// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cjz
extends cjc {
    private boolean plc = false;
    private boolean ppa = false;
    private ckn pos = null;
    private mjj pot = null;

    public cjz(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
        switch (this.pld) {
            case GENERIC_MESH: 
            case MESH_FOR_CORPSE: 
            case MESH_FOR_GUN: 
            case MESH_FOR_STRUCTURE: {
                break;
            }
            case MESH_FOR_BOAT: {
                this.pot = ckm.gfh();
                break;
            }
            case MESH_FOR_GUNBASE: {
                this.pot = ckm.gfg();
                break;
            }
            case MESH_FOR_WARHULK: {
                this.pot = ckm.gff();
                break;
            }
            default: {
                return;
            }
        }
    }

    public void gdd() {
        this.pot = ckm.gfe();
    }

    public final void amm(boolean bl) {
        this.ppa = bl;
    }

    @Override
    public final boolean gas() {
        return this.plc;
    }

    public final ckn gdj() {
        return this.pos;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (!this.plc && this.pos != null) {
            this.gdg();
        }
    }

    @Override
    public final boolean ano() {
        return true;
    }

    public final void aaj(nir nir2) {
        assert (this.pot != null);
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
        SFVector3 sFVector32 = nir.aaa(nir2, sFVector3);
        sFVector32.normalize();
        this.pot.aeb(sFVector32);
    }

    @Override
    protected void gbf() {
        switch (this.pld) {
            case GENERIC_MESH: 
            case MESH_FOR_CORPSE: 
            case MESH_FOR_GUN: 
            case MESH_FOR_STRUCTURE: {
                this.gbw();
                break;
            }
            case MESH_FOR_BOAT: 
            case MESH_FOR_GUNBASE: 
            case MESH_FOR_WARHULK: {
                this.gdf();
                break;
            }
            default: {
                return;
            }
        }
    }

    @Override
    protected void gbh() {
        this.plc = true;
        if (this.pos != null) {
            this.MessageDelegator.aoi(this.pos.getGUID());
        }
        if (this.ppa) {
            this.gbe();
        }
    }

    @Override
    protected final void gbi() {
        if (this.pos == null) {
            this.gbh();
            this.gbg();
        } else {
            this.pos.setGUID(this.MessageDelegator.kbu());
            this.pos.avi(this.gau());
            this.pos.avj(this.getGUID());
            this.pos.aea(this.Position);
            this.pos.aad(this.Rotation);
            this.pos.setObjectType(this.ResourceType);
            this.MessageDelegator.aaa(this.pos);
            this.pos.gfi();
        }
    }

    private void gbw() {
        assert (this.GUID != null);
        assert (this.Position != null);
        assert (this.Rotation != null);
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        mpd2.dtz(1);
        if (this.ple == null) {
            mpd2.dua(8);
        } else {
            mpd2.dua(4);
            mpd2.ahm(this.ple);
        }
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

    private void gdf() {
        assert (this.GUID != null);
        mpe mpe2 = (mpe)this.MessageDelegator.aag(10);
        mpe2.dub(1);
        if (this.ple == null) {
            mpe2.duc(32);
            mpe2.ahm(this.getGUID());
        } else {
            mpe2.duc(16);
            mpe2.ahm(this.ple);
        }
        this.pot.setPosition(this.Position);
        this.pot.setRotation(this.Rotation);
        this.pot.setScale(this.gaz());
        mpe2.blu(this.GUID);
        mpe2.bmk(this.FileName);
        mpe2.bnr(true);
        mpe2.bmm("");
        mpe2.bml("");
        mpe2.aab(this.pot);
        this.MessageDelegator.aaa(mpe2);
    }

    private void gdg() {
        assert (!this.plc);
        assert (this.pos != null);
        if (!this.pos.gfp() && this.pos.gfj() && this.pos.gfl()) {
            this.Position = this.pos.gfm();
            this.Rotation = this.pos.gfn();
            this.pos.anb(true);
            this.gbh();
        }
    }
}

