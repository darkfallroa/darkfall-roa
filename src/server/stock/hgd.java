// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hgd
extends je {
    @Override
    public void v(SFGUID sFGUID) {
        if (this.oJ == null) {
            this.oK = sFGUID;
            this.oJ = this.MessageDelegator.DT();
            if (act.agN) {
                if (this.GUID.equals(sFGUID)) {
                    dkh.c(4, this.getClass().getSimpleName(), "attachToObject() : Cannot attach gizmo to gizmo!");
                    return;
                }
                lcu lcu2 = (lcu)this.MessageDelegator.ef(782);
                lcu2.amv = this.GUID;
                lcu2.amw = sFGUID;
                lcu2.DeltaPos = new SFVector3();
                lcu2.DeltaRot = new jei();
                lcu2.V = false;
                lcu2.RelationGUID = this.oJ;
                lcu2.dIO = 4;
                lcu2.ada = this.GUID;
                this.MessageDelegator.a(lcu2);
            }
        } else {
            dkh.c(5, "spenefett.gamelogic.framework.object.worldobject.gizmo.SFWorldGizmoAxisMoveObject", "attachToObject() : Could not attach. ActiveRelationGUID should be null -> [" + this.oJ + "]");
        }
    }
}

