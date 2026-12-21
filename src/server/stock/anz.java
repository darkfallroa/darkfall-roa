// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class anz
extends qq {
    SFGUID aLK;
    SFVector3 Position;
    jei Rotation;
    String FileName;
    final /* synthetic */ lvd LC;

    anz(lvd lvd2, SFGUID sFGUID) {
        this.LC = lvd2;
        super(lvd2, null);
        this.aLK = null;
        this.Position = null;
        this.Rotation = null;
        this.FileName = "";
        this.aLK = new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID());
        kof kof2 = lvd.a(lvd2).br(sFGUID);
        if (kof2 == null) {
            return;
        }
        if (kof2 instanceof bnz) {
            bnz bnz2 = (bnz)((Object)kof2);
            this.Position = bnz2.getPosition().createCopy();
            this.Rotation = new jei(bnz2.getRotation());
        }
        this.FileName = "";
        this.FileName = kof2 instanceof gqn ? "xml-files/object/collection/" + ((gqn)kof2).big() : (kof2 instanceof hnl ? ((hnl)kof2).btD() : "xml/" + kof2.getObjectDescriptionFilename());
    }

    @Override
    public void perform() {
    }

    @Override
    public void mm() {
        if (this.FileName.length() == 0) {
            return;
        }
        gky gky2 = (gky)lvd.b(this.LC).g(4097);
        gky2.hD(bvd.cVT);
        gky2.l(bvd.cUO);
        gky2.wu(1);
        gky2.setFileName(hip.igT + this.FileName);
        if (this.Position != null && this.Rotation != null) {
            gky2.setPosition(this.Position);
            gky2.setRotation(this.Rotation.bPb());
        }
        lvd.b(this.LC).a(gky2);
    }

    @Override
    void mn() {
    }

    @Override
    boolean Y(SFGUID sFGUID) {
        return false;
    }
}

