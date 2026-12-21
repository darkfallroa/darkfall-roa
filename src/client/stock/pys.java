// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class pys
extends pyp {
    SFGUID aksn;
    SFVector3 Position;
    nir Rotation;
    String FileName;
    final /* synthetic */ pyo cbyk;

    pys(pyo pyo2, SFGUID sFGUID) {
        this.cbyk = pyo2;
        super(pyo2);
        this.aksn = null;
        this.Position = null;
        this.Rotation = null;
        this.FileName = "";
        this.aksn = new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
        SFObject sFObject = pyo2.kbs().aad(sFGUID);
        if (sFObject == null) {
            return;
        }
        if (sFObject instanceof bbj) {
            bbj bbj2 = (bbj)((Object)sFObject);
            this.Position = bbj2.getPosition().createCopy();
            this.Rotation = new nir(bbj2.getRotation());
        }
        this.FileName = "";
        this.FileName = sFObject instanceof bps ? "xml-files/object/collection/" + ((bps)sFObject).esl() : (sFObject instanceof dwx ? ((dwx)sFObject).fjx() : "xml/" + sFObject.getObjectDescriptionFilename());
    }

    @Override
    public void uia() {
    }

    @Override
    public void uib() {
        if (this.FileName.length() == 0) {
            return;
        }
        hge hge2 = (hge)this.cbyk.bwdk.aac(4097);
        hge2.bfa(net.boyu);
        hge2.aal(net.bowf);
        hge2.cvj(1);
        hge2.setFileName(SFDarkfallConfig.bprh + this.FileName);
        if (this.Position != null && this.Rotation != null) {
            hge2.setPosition(this.Position);
            hge2.setRotation(this.Rotation.shq());
        }
        this.cbyk.bwdk.aaa(hge2);
    }

    @Override
    void uic() {
    }

    @Override
    boolean bny(SFGUID sFGUID) {
        return false;
    }
}

