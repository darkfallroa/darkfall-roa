// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

public class cyc {
    public final SFPhysicalObject slc;
    public double gfe;
    public double gff;
    public double gfg;
    public double sld;
    public boolean sle;
    public boolean slf;
    public boolean slg;
    public boolean slh;

    public cyc(SFPhysicalObject sFPhysicalObject) {
        this.slc = sFPhysicalObject;
        this.gfe = -1.0;
        this.gff = -1.0;
        this.gfg = -1.0;
        this.sld = -1.0;
        this.sle = false;
        this.slf = SFResourceConstants.btw(sFPhysicalObject.getResourceType());
        this.slg = false;
    }
}

