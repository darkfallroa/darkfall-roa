// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFVector3;

class qt
implements jlq {
    final /* synthetic */ drj Ly;

    qt(drj drj2) {
        this.Ly = drj2;
    }

    @Override
    public void a(SFResponseBase sFResponseBase, Object object) {
        if (!(sFResponseBase instanceof gij)) {
            dkh.c(5, this.getClass().getName(), "handleResponse() : response is no ObjectInfoResponse!!!");
            return;
        }
        gij gij2 = (gij)sFResponseBase;
        SFVector3 sFVector3 = new SFVector3(act.agL);
        SFVector3 sFVector32 = gij2.ajK();
        float f2 = gij2.ajL();
        float f3 = 5.0f;
        if (f2 > 7.0f) {
            f3 = 15.0f;
        }
        if (f2 == 0.0f) {
            f2 = 7.0f;
        }
        sFVector3.subtract(sFVector32);
        sFVector3.add(new SFVector3(0.0f, 0.0f, f3 * f2));
        if (!(object instanceof igg)) {
            dkh.c(5, this.getClass().getName(), "handleResponse() : response data not an SFAnimatedMeshObjectClient");
            return;
        }
        igg igg2 = (igg)object;
        igg2.setPosition(sFVector3);
        if (drj.b(this.Ly) != null) {
            sFVector3.add(new SFVector3((double)f2 * 1.5, 0.0, -0.5));
            drj.b(this.Ly).setPosition(sFVector3);
        }
    }
}

