// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFGUID;

public class cjw
extends cjt {
    private cke poy = null;

    public cjw(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.aml(false);
        if (this.poy != null) {
            this.MessageDelegator.aoi(this.poy.getGUID());
            this.poy = null;
        }
    }

    @Override
    protected final void gbi() {
        super.gbi();
        this.aml(true);
    }

    private void aml(boolean bl) {
        SFGUID sFGUID = net.bozm;
        gzo gzo2 = (gzo)this.MessageDelegator.aap(11056, this.GUID, sFGUID);
        gzo2.aadk = bl;
        this.MessageDelegator.abd(gzo2);
    }

    @Override
    protected void gbh() {
        super.gbh();
        this.poy = new cke(this);
        this.poy.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.poy);
        this.poy.gds();
    }

    public final cke gdi() {
        return this.poy;
    }
}

