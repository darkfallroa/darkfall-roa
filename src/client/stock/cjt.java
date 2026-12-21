// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cjt
extends cjb {
    private final ckn pos = null;
    private mjj pot = null;
    private int pou = -1;
    public cjv pov = null;

    public final void aaa(cjv cjv2) {
        this.pov = cjv2;
    }

    public cjt(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
        switch (this.pld) {
            case GENERIC_ANIMATED_MESH: 
            case GENERIC_MESH: 
            case MESH_FOR_AQUATIC_MONSTER: 
            case MESH_FOR_FLYING_MONSTER: {
                break;
            }
            case MESH_FOR_GROUNDED_MONSTER: {
                this.pot = ckm.gfc();
                break;
            }
            case MESH_FOR_MOUNT: {
                this.pot = ckm.gfd();
                break;
            }
            case MESH_FOR_PLAYER: {
                this.pot = ckm.gfc();
                break;
            }
            case MESH_FOR_VENDOR: 
            case MESH_FOR_WILDLIFE: {
                break;
            }
            default: {
                nhv.aav(5, "SFAnimatedMeshObjectServer", "SFAnimatedMeshObjectServer() Invalid meshtype provided: " + String.valueOf((Object)this.pld));
                return;
            }
        }
    }

    public void gdd() {
        this.pot = ckm.gfe();
    }

    public final ckn gde() {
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

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7425: {
                this.aab((enh)sFMessageBase);
                break;
            }
            case 7426: {
                this.aab((eni)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aai(nir nir2) {
        assert (this.pot != null);
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 1.0f);
        SFVector3 sFVector32 = nir.aaa(nir2, sFVector3);
        sFVector32.normalize();
        this.pot.aeb(sFVector32);
    }

    @Override
    protected void gbf() {
        switch (this.pld) {
            case GENERIC_ANIMATED_MESH: 
            case GENERIC_MESH: {
                this.gbw();
                break;
            }
            case MESH_FOR_AQUATIC_MONSTER: 
            case MESH_FOR_FLYING_MONSTER: {
                this.gbw();
                break;
            }
            case MESH_FOR_GROUNDED_MONSTER: {
                this.gdf();
                break;
            }
            case MESH_FOR_MOUNT: {
                this.gdf();
                break;
            }
            case MESH_FOR_PLAYER: {
                this.gdf();
                break;
            }
            case MESH_FOR_VENDOR: {
                this.gbw();
                break;
            }
            case MESH_FOR_WILDLIFE: {
                this.gbw();
                break;
            }
            default: {
                nhv.aav(5, "SFAnimatedMeshObjectServer", "assembleMeshObject() Invalid meshtype provided: " + String.valueOf((Object)this.pld));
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
        if (SFDarkfallConfig.sah()) {
            this.ama(false);
        }
    }

    @Override
    protected void gbi() {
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
        this.unx();
        this.uny();
    }

    @Override
    protected final void aaa(mrw mrw2) {
        if (!mrw2.bndi) {
            nhv.aav(5, "SFAnimatedMeshObjectServer", "handleObjectMoveToValidParkingPositionResponse() Parking failed for " + this.toString());
            return;
        }
        this.Position = mrw2.bndj;
        this.Rotation = mrw2.bndk;
    }

    private void gbw() {
        assert (this.GUID != null);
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
        float f;
        assert (this.GUID != null);
        mpe mpe2 = (mpe)this.MessageDelegator.aag(10);
        mpe2.dub(1);
        if (this.ple == null) {
            mpe2.ahm(this.getGUID());
            mpe2.duc(32);
        } else {
            mpe2.duc(16);
            mpe2.ahm(this.ple);
        }
        this.pot.setPosition(this.Position);
        this.pot.setRotation(this.Rotation);
        if (this.cza != null && this.cza instanceof ctn && (f = ((ctn)this.cza).hcf()) > 0.0f) {
            this.pot.setRadius(f);
        }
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
            this.gbg();
        }
    }

    private void aab(enh enh2) {
        hdl hdl2 = (hdl)this.MessageDelegator.aap(12033, this.GUID, net.boyy);
        hdl2.afnn = 1;
        hdl2.glg = enh2.pou;
        hdl2.glh = enh2.glh;
        hdl2.glj = false;
        this.MessageDelegator.abd(hdl2);
        this.pou = enh2.pou;
        if (this.pov != null) {
            this.pov.beg(enh2.pou);
        }
    }

    private void aab(eni eni2) {
        hdl hdl2 = (hdl)this.MessageDelegator.aap(12033, this.GUID, net.boyy);
        hdl2.afnn = 1;
        hdl2.glg = eni2.afpz;
        hdl2.glh = 0.0f;
        hdl2.glj = true;
        this.MessageDelegator.abd(hdl2);
    }

    public final int gdh() {
        return this.pou;
    }
}

