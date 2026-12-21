// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.response.SFResponseBase;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

class oes
implements hgd {
    final /* synthetic */ oen bwyu;

    oes(oen oen2) {
        this.bwyu = oen2;
    }

    @Override
    public void aaa(SFResponseBase sFResponseBase, Object object) {
        if (!(sFResponseBase instanceof msl)) {
            nhv.aav(5, this.getClass().getName(), "handleResponse() : response is no ObjectInfoResponse!!!");
            return;
        }
        msl msl2 = (msl)sFResponseBase;
        SFVector3 sFVector3 = new SFVector3(SFWorldbuilderGlobals.bvxf);
        SFVector3 sFVector32 = msl2.ron();
        float f = msl2.roo();
        float f2 = 5.0f;
        if (f > 7.0f) {
            f2 = 15.0f;
        }
        if (f == 0.0f) {
            f = 7.0f;
        }
        sFVector3.subtract(sFVector32);
        sFVector3.add(new SFVector3(0.0f, 0.0f, f2 * f));
        if (!(object instanceof SFAnimatedMeshObjectClient)) {
            nhv.aav(5, this.getClass().getName(), "handleResponse() : response data not an SFAnimatedMeshObjectClient");
            return;
        }
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)object;
        sFAnimatedMeshObjectClient.ado(sFVector3);
        if (this.bwyu.bwyd != null) {
            sFVector3.add(new SFVector3((double)f * 1.5, 0.0, -0.5));
            this.bwyu.bwyd.ado(sFVector3);
        }
    }
}

