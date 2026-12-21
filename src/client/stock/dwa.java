// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class dwa
extends dwc {
    @Override
    public void auz(SFGUID sFGUID) {
        if (this.zvg == null) {
            this.zvh = sFGUID;
            this.zvg = this.MessageDelegator.kbu();
            if (SFWorldbuilderGlobals.bvxh) {
                if (this.GUID.equals(sFGUID)) {
                    nhv.aav(4, this.getClass().getSimpleName(), "attachToObject() : Cannot attach gizmo to gizmo!");
                    return;
                }
                mlg mlg2 = (mlg)this.MessageDelegator.aae(782);
                mlg2.qqb = this.GUID;
                mlg2.qqc = sFGUID;
                mlg2.DeltaPos = new SFVector3();
                mlg2.DeltaRot = new nir();
                mlg2.njs = false;
                mlg2.RelationGUID = this.zvg;
                mlg2.blzl = 12;
                mlg2.afs = this.GUID;
                this.MessageDelegator.aaa(mlg2);
            }
        } else {
            nhv.aav(5, "spenefett.gamelogic.framework.object.worldobject.gizmo.SFWorldGizmoAxisMoveObject", "attachToObject() : Could not attach. ActiveRelationGUID should be null -> [" + String.valueOf(this.zvg) + "]");
        }
    }
}

