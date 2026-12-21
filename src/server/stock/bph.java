// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFVector3;

public class bph
extends fli {
    protected String FileName = null;
    private SFVector3 Position = null;
    private jei Rotation = null;
    private int ResourceType = 0;

    public bph() {
        super(5);
        this.hdM = SFStateObjectConstants$StateObjectTypes.MESH;
    }

    public bph(int n2) {
        super(n2);
        this.hdM = SFStateObjectConstants$StateObjectTypes.MESH;
    }

    public final void setFileName(String string) {
        this.FileName = string;
    }

    public final void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public final void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public final void S(int n2) {
        this.ResourceType = n2;
    }

    public final int br() {
        return this.ResourceType;
    }

    @Override
    public String av(int n2) {
        switch (n2) {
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
        return super.av(n2);
    }

    @Override
    public void a(cps cps2, int n2) {
        if (cps2.caC() != 12041) {
            dkh.c(5, "SFMeshStateObject", "handleUpdateMessage() Invalid UpdateMessage received: " + cps2.getClass().getName());
            return;
        }
        aqz aqz2 = (aqz)cps2;
        Integer n3 = new Integer(n2);
        boolean bl2 = false;
        if ((aqz2.RV & 1) > 0) {
            assert (aqz2.Position != null);
            assert (aqz2.Rotation != null);
            if (!this.Position.equals(aqz2.Position)) {
                this.Position = aqz2.Position;
                this.bg(2, n2);
                bl2 = true;
            }
            if (!this.Rotation.equals(aqz2.Rotation)) {
                this.Rotation = aqz2.Rotation;
                this.bg(3, n2);
                bl2 = true;
            }
        }
        if ((aqz2.RV & 2) > 0) {
            assert (aqz2.ResourceType > 0);
            if (this.ResourceType != aqz2.ResourceType) {
                this.ResourceType = aqz2.ResourceType;
                this.bg(4, n2);
                bl2 = true;
            }
        }
        if (bl2) {
            this.baU();
        }
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" ");
        stringBuilder.append((Object)SFMeshObjectConstants$MeshTypes.getMeshType(this.Ae()));
        stringBuilder.append(" '");
        stringBuilder.append(this.FileName);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    protected SFVector3 pB() {
        return this.Position;
    }

    protected jei Pc() {
        return this.Rotation;
    }

    @Override
    protected enm h(int n2, int n3) {
        switch (n2) {
            case 1: {
                cho cho2 = new cho();
                cho2.tj = n2;
                cho2.Value = this.FileName;
                return cho2;
            }
            case 2: {
                gne gne2 = new gne();
                gne2.tj = n2;
                gne2.blw = new SFVector3(this.pB());
                return gne2;
            }
            case 3: {
                bhw bhw2 = new bhw();
                bhw2.tj = n2;
                bhw2.ctt = new jei(this.Pc());
                return bhw2;
            }
            case 4: {
                kyx kyx2 = new kyx();
                kyx2.tj = n2;
                kyx2.Value = this.ResourceType;
                return kyx2;
            }
        }
        return super.h(n2, n3);
    }
}

