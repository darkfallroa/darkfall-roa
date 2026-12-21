// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFVector3;

public class avo
extends awr {
    protected String FileName = null;
    private SFVector3 Position = null;
    private nir Rotation = null;
    private int ResourceType = 0;

    public avo() {
        super(5);
        this.gyt = SFStateObjectConstants$StateObjectTypes.MESH;
    }

    public avo(int n) {
        super(n);
        this.gyt = SFStateObjectConstants$StateObjectTypes.MESH;
    }

    public final void setFileName(String string) {
        this.FileName = string;
    }

    public final String getFileName() {
        return this.FileName;
    }

    public final void abt(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public final void aab(nir nir2) {
        this.Rotation = nir2;
    }

    public final void aml(int n) {
        this.ResourceType = n;
    }

    public final int cbv() {
        return this.ResourceType;
    }

    @Override
    public String ald(int n) {
        switch (n) {
            case 1: {
                return "FileName";
            }
            case 2: {
                return "Position";
            }
            case 3: {
                return "Rotation";
            }
            case 4: {
                return "ResourceType";
            }
        }
        return super.ald(n);
    }

    @Override
    public void aaa(hec hec2, int n) {
        if (hec2.kor() != 12041) {
            nhv.aav(5, "SFMeshStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + hec2.getClass().getName());
            return;
        }
        heb heb2 = (heb)hec2;
        Integer n2 = new Integer(n);
        boolean bl = false;
        if ((heb2.afnn & 1) > 0) {
            assert (heb2.Position != null);
            assert (heb2.Rotation != null);
            if (!this.Position.equals(heb2.Position)) {
                this.Position = heb2.Position;
                this.abo(2, n);
                bl = true;
            }
            if (!this.Rotation.equals(heb2.Rotation)) {
                this.Rotation = heb2.Rotation;
                this.abo(3, n);
                bl = true;
            }
        }
        if ((heb2.afnn & 2) > 0) {
            assert (heb2.ResourceType > 0);
            if (this.ResourceType != heb2.ResourceType) {
                this.ResourceType = heb2.ResourceType;
                this.abo(4, n);
                bl = true;
            }
        }
        if (bl) {
            this.ccr();
        }
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ");
        stringBuilder.append((Object)SFMeshObjectConstants$MeshTypes.getMeshType(this.cck()));
        stringBuilder.append(" '");
        stringBuilder.append(this.FileName);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    protected SFVector3 cbw() {
        return this.Position;
    }

    protected nir cbx() {
        return this.Rotation;
    }

    @Override
    protected asq abi(int n, int n2) {
        switch (n) {
            case 1: {
                asu asu2 = new asu();
                asu2.dhv = n;
                asu2.Value = this.FileName;
                return asu2;
            }
            case 2: {
                asw asw2 = new asw();
                asw2.dhv = n;
                asw2.czi = new SFVector3(this.cbw());
                return asw2;
            }
            case 3: {
                ass ass2 = new ass();
                ass2.dhv = n;
                ass2.gnn = new nir(this.cbx());
                return ass2;
            }
            case 4: {
                asn asn2 = new asn();
                asn2.dhv = n;
                asn2.Value = this.ResourceType;
                return asn2;
            }
        }
        return super.abi(n, n2);
    }
}

