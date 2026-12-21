// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hul {
    public SFGUID lms;
    public String gql;
    public SFVector3 Position;
    public int ResourceType;
    public boolean dlx;

    public hul(fqe fqe2, int n) {
        this.lms = fqe2.ahye[n];
        this.gql = fqe2.aghr[n];
        this.Position = fqe2.aghs[n];
        this.ResourceType = SFResourceConstants.vey;
        this.dlx = fqe2.aghj[n];
    }

    public hul(fqb fqb2, int n) {
        this.lms = fqb2.aghe[n];
        this.gql = fqb2.aghc[n];
        this.Position = fqb2.aghk[n];
        this.ResourceType = fqb2.ahyd[n];
        this.dlx = true;
    }

    public String toString() {
        return "GUID " + String.valueOf(this.lms) + " Name " + this.gql + " Position " + String.valueOf(this.Position) + " RT " + this.ResourceType;
    }
}

