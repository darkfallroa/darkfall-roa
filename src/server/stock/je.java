// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class je
extends izh {
    protected SFGUID oJ;
    protected SFGUID oK;

    public je() {
        this.ObjectType = 64;
    }

    public abstract void v(SFGUID var1);

    public SFGUID gw() {
        return this.oJ;
    }

    public void w(SFGUID sFGUID) {
        if (this.oJ != null && sFGUID != null && this.oK.equals(sFGUID)) {
            if (act.agN) {
                clc clc2 = (clc)this.MessageDelegator.ef(778);
                clc2.amv = this.GUID;
                clc2.amw = sFGUID;
                clc2.DeltaPos = new SFVector3();
                clc2.DeltaRot = new jei();
                clc2.RelationGUID = this.oJ;
                clc2.dIO = 1;
                clc2.i(this.GUID);
                this.MessageDelegator.a(clc2);
            }
            this.oJ = null;
        } else {
            String string = "Cannot UnAttach. ActiveRelationGUID is null -> [" + this.oJ + ", or ObjectGUID is null -> " + sFGUID + ", or Trying to Unattach from wrong obj. AttachedTO " + this.oK + ", Trying to Unattach from " + sFGUID;
            dkh.c(5, "spenefett.gamelogic.framework.object.worldobject.gizmo.SFWorldMeshGizmoObject", "unattachFromObject() : " + string);
        }
        this.oK = null;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 1026: {
                bdj bdj2 = (bdj)sFResponseBase;
                if (bdj2.getResult() != 0) {
                    dkh.c(5, this.getClass().getName(), "receiveResponse() ObjectPosInfoRequest failed! GUID=" + this.GUID + " Mesh=" + this.ObjectDescriptionFilename);
                    return;
                }
                if (!bdj2.Jr().equals(this.oK)) break;
                this.setPosition(bdj2.getPosition());
                this.setRotation(bdj2.getRotation());
                this.i(this.Position, this.Rotation.bPb());
                this.v(bdj2.Jr());
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void x(SFGUID sFGUID) {
        this.oK = sFGUID;
    }
}

