// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ixa {
    private String ResourceName;
    private int ResourceType;
    private dsy[] jZ;
    private ixa[] jkM;
    private int jW;
    private gzx bkg;
    private int UM;

    private ixa() {
    }

    public ixa(int n2, dsy[] dsyArray, int n3, gzx gzx2, int n4) {
        this.ResourceType = n2;
        this.jZ = dsyArray;
        this.jW = n3;
        this.bkg = gzx2;
        this.UM = n4;
    }

    public ixa(ixa ixa2) {
        int n2;
        this.ResourceName = ixa2.ResourceName;
        this.ResourceType = ixa2.ResourceType;
        this.jW = ixa2.jW;
        this.bkg = ixa2.bkg;
        this.UM = ixa2.UM;
        if (ixa2.jZ != null) {
            this.jZ = new dsy[ixa2.jZ.length];
            for (n2 = 0; n2 < this.jZ.length; ++n2) {
                if (ixa2.jZ[n2] == null) continue;
                this.jZ[n2] = ixa2.jZ[n2].FE();
            }
        }
        if (ixa2.jkM != null) {
            this.jkM = new ixa[ixa2.jkM.length];
            for (n2 = 0; n2 < this.jkM.length; ++n2) {
                if (ixa2.jkM[n2] == null) continue;
                this.jkM[n2] = ixa2.jkM[n2].bLe();
            }
        }
    }

    public ixa bLe() {
        return new ixa(this);
    }

    public ixa(buk buk2, gzx gzx2, int n2) {
        this.ResourceType = buk2.br();
        this.jW = buk2.eo();
        this.jZ = new dsy[buk2.getAttributes().size()];
        int n3 = 0;
        for (dsy dsy2 : buk2.getAttributes()) {
            this.jZ[n3++] = dsy2.FE();
        }
        this.bkg = gzx2;
        this.UM = n2;
        this.jkM = null;
    }

    public String getResourceName() {
        if (this.ResourceName == null) {
            this.ResourceName = hsj.bvJ().getName(this.ResourceType);
            if (this.ResourceName == null) {
                this.ResourceName = "" + this.ResourceType;
            }
        }
        return this.ResourceName;
    }

    public int eo() {
        return this.jW;
    }

    public void aa(int n2) {
        this.jW = n2;
    }

    public gzx bLf() {
        return this.bkg;
    }

    public void f(gzx gzx2) {
        this.bkg = gzx2;
    }

    public int bLg() {
        return this.UM;
    }

    public void En(int n2) {
        this.UM = n2;
    }

    public int br() {
        return this.ResourceType;
    }

    public dsy[] ey() {
        return this.jZ;
    }

    public boolean zu() {
        cex cex2 = (cex)hsj.bvJ().pi(this.ResourceType);
        if (cex2 == null) {
            return false;
        }
        return cex2.zu();
    }
}

