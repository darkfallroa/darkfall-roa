// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public abstract class dwc
extends duw {
    protected SFGUID zvg;
    protected SFGUID zvh;
    private SFGUID cqmr;

    public dwc() {
        this.ObjectType = 64;
    }

    public abstract void auz(SFGUID var1);

    public SFGUID jvx() {
        return this.zvg;
    }

    public void bdv(SFGUID sFGUID) {
        if (this.zvg != null && sFGUID != null && this.zvh.equals(sFGUID)) {
            if (SFWorldbuilderGlobals.bvxh) {
                mlh mlh2 = (mlh)this.MessageDelegator.aae(778);
                mlh2.qqb = this.GUID;
                mlh2.qqc = sFGUID;
                mlh2.DeltaPos = new SFVector3();
                mlh2.DeltaRot = new nir();
                mlh2.RelationGUID = this.zvg;
                mlh2.blzl = 1;
                mlh2.blu(this.GUID);
                this.MessageDelegator.aaa(mlh2);
            }
            this.zvg = null;
        } else {
            String string = "Cannot UnAttach. ActiveRelationGUID is null -> [" + String.valueOf(this.zvg) + ", or ObjectGUID is null -> " + String.valueOf(sFGUID) + ", or Trying to Unattach from wrong obj. AttachedTO " + String.valueOf(this.zvh) + ", Trying to Unattach from " + String.valueOf(sFGUID);
            nhv.aav(5, "spenefett.gamelogic.framework.object.worldobject.gizmo.SFWorldMeshGizmoObject", "unattachFromObject() : " + string);
        }
        this.zvh = null;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 1026: {
                mrx mrx2 = (mrx)sFResponseBase;
                if (mrx2.kph() != 0) {
                    nhv.aav(5, this.getClass().getName(), "receiveResponse() ObjectPosInfoRequest failed! GUID=" + String.valueOf(this.GUID) + " Mesh=" + this.ObjectDescriptionFilename);
                    return;
                }
                if (mrx2.gau().equals(this.zvh)) {
                    this.setPosition(mrx2.getPosition());
                    this.setRotation(mrx2.getRotation());
                    this.abf(this.Position, this.Rotation);
                    mja mja2 = (mja)this.MessageDelegator.aae(1027);
                    mja2.blaj = 3;
                    mja2.ahm(this.ple);
                    mja2.blu(this.GUID);
                    mja2.bjk(true);
                    this.cqmr = this.zvh;
                    this.MessageDelegator.aaa(mja2);
                    break;
                }
                if (this.zvh == null || !mrx2.gau().equals(this.ple) || this.cqmr == null || !this.cqmr.equals(this.zvh)) break;
                this.cqmr = null;
                this.auz(this.zvh);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void bdw(SFGUID sFGUID) {
        if (sFGUID == null || !sFGUID.equals(this.zvh)) {
            this.cqmr = null;
        }
        this.zvh = sFGUID;
    }
}

