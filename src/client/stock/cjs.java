// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFGUID;

public class cjs
extends cjt {
    public cjs(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        super(sFMeshObjectConstants$MeshTypes);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.aml(false);
    }

    @Override
    protected final void gbi() {
        cux cux2;
        super.gbi();
        this.aml(true);
        if (this.cza instanceof cux && (cux2 = (cux)this.cza).bes() != null) {
            cux2.bes().ayd();
            qki.aas(cux2.bes());
            owi.aas(cux2.bes());
            cjs.aaw(cux2.bes());
        }
    }

    private static void aaw(aiq aiq2) {
        try {
            if (aiq2.ayo() != null) {
                aiq2.ayo().wmd();
            }
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFAnimatedMeshObjectPlayerServer", "creditCarriedCreations() " + String.valueOf(runtimeException));
        }
    }

    private void aml(boolean bl) {
        SFGUID sFGUID = net.bozm;
        gzo gzo2 = (gzo)this.MessageDelegator.aap(11056, this.GUID, sFGUID);
        gzo2.aadk = bl;
        this.MessageDelegator.abd(gzo2);
    }
}

