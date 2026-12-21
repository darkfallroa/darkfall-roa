// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fny {
    private dkh Ua = dkh.aqz();
    private boolean gjQ = true;
    private double gjR = 3.0;
    private double gjS = this.gjR * 1.0;
    private SFVector3 gjT = new SFVector3(0.0f, 0.0f, 0.0f);
    private SFVector3 gjU = new SFVector3(0.0f, 0.0f, 0.0f);
    private n flU = new n(3, 3, 3);
    private n flV = new n(0, 0, 0);
    private boolean gbF = false;
    private int gjV = 0;
    private float gjW = 0.0f;
    private List[][][] gjX = null;

    public fny() {
        this.gjX = new List[this.flU.X][this.flU.Y][this.flU.D];
    }

    public fny(n n2) {
        this.flU = n2;
        this.gjX = new List[this.flU.X][this.flU.Y][this.flU.D];
    }

    public void bh(SFVector3 sFVector3) {
        if (this.gjQ) {
            sFVector3.x = (float)((int)((double)sFVector3.x / this.gjS)) * (float)this.gjS + this.gjT.x + this.gjU.x;
            sFVector3.y = (float)((int)((double)sFVector3.y / this.gjS)) * (float)this.gjS + this.gjT.y + this.gjU.y;
            sFVector3.z = (float)((int)((double)sFVector3.z / this.gjS)) * (float)this.gjS + this.gjT.z + this.gjU.z;
            dkh.c(0, this.getClass().getName(), "New Position within Grid is:" + sFVector3);
        }
    }

    public SFVector3 a(n n2, SFGUID sFGUID) {
        if (n2 != null) {
            if (this.gjX[n2.X][n2.Y][n2.D] != null) {
                List list = this.gjX[n2.X][n2.Y][n2.D];
                list.add(sFGUID);
            } else {
                ArrayList arrayList = kvs.cgy();
                arrayList.add(sFGUID);
                this.gjX[n2.X][n2.Y][n2.D] = arrayList;
            }
            ++this.gjV;
            return this.h(n2);
        }
        return null;
    }

    public SFVector3 hc(SFGUID sFGUID) {
        n n2 = this.aRE();
        if (n2 != null) {
            dkh.c(0, this.getClass().getName(), "Adding to GridCellPos:" + n2);
            ArrayList arrayList = kvs.cgy();
            arrayList.add(sFGUID);
            this.gjX[n2.X][n2.Y][n2.D] = arrayList;
            ++this.gjV;
            return this.h(n2);
        }
        return null;
    }

    public void g(n n2) {
        if (n2 != null) {
            dkh.c(0, this.getClass().getName(), "Removing from GridCellPos:" + n2);
            List list = this.gjX[n2.X][n2.Y][n2.D];
            this.gjV -= list.size();
            this.gjX[n2.X][n2.Y][n2.D] = null;
        }
    }

    public void hd(SFGUID sFGUID) {
        n n2 = this.he(sFGUID);
        if (n2 != null) {
            List list = this.gjX[n2.X][n2.Y][n2.D];
            if (list.contains(sFGUID)) {
                list.remove(sFGUID);
                --this.gjV;
            } else {
                dkh.c(0, this.getClass().getName(), "GUIDList at [" + n2 + "] didnt contain GUID: " + sFGUID);
            }
        } else {
            dkh.c(5, this.getClass().getName(), "Could not find GUID[" + sFGUID + "] in Grid. Not Removed!");
        }
    }

    public n he(SFGUID sFGUID) {
        int n2 = this.gjX.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            for (int i3 = 0; i3 < this.gjX[i2].length; ++i3) {
                for (int i4 = 0; i4 < this.gjX[i2][i3].length; ++i4) {
                    List list = this.gjX[i2][i3][i4];
                    if (list == null || !list.contains(sFGUID)) continue;
                    return new n(i2, i3, i4);
                }
            }
        }
        dkh.c(5, this.getClass().getName(), "Could not find GUID[" + sFGUID + "] in Grid. [null] Returned");
        return null;
    }

    public void aRC() {
        int n2 = this.gjX.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            for (int i3 = 0; i3 < this.gjX[i2].length; ++i3) {
                for (int i4 = 0; i4 < this.gjX[i2][i3].length; ++i4) {
                    this.g(new n(i2, i3, i4));
                }
            }
        }
    }

    public SFVector3 aRD() {
        n n2 = this.aRE();
        if (n2 != null) {
            return this.h(n2);
        }
        return null;
    }

    public SFVector3 h(n n2) {
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = (float)n2.X * (float)this.gjS + this.gjT.x + this.gjU.x;
        sFVector3.y = (float)n2.Y * (float)this.gjS + this.gjT.y + this.gjU.y;
        sFVector3.z = (float)n2.D * (float)this.gjS + this.gjT.z + this.gjU.z;
        return sFVector3;
    }

    public SFVector3 hf(SFGUID sFGUID) {
        n n2 = this.he(sFGUID);
        SFVector3 sFVector3 = null;
        if (n2 != null) {
            sFVector3 = new SFVector3();
            sFVector3.x = (float)n2.X * (float)this.gjS + this.gjT.x;
            sFVector3.y = (float)n2.Y * (float)this.gjS + this.gjT.y;
            sFVector3.z = (float)n2.D * (float)this.gjS + this.gjT.z;
        } else {
            dkh.c(5, "spenefett.util.SFGrid", "getRelativeUnitPositionOfGUID() : Could not get Cellpos!");
            assert (false);
        }
        return sFVector3;
    }

    public n bi(SFVector3 sFVector3) {
        n n2 = null;
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        sFVector32.subtract(this.gjU);
        int n3 = -1;
        int n4 = -1;
        int n5 = -1;
        n3 = this.c(sFVector32.x, this.flU.X);
        n4 = this.c(sFVector32.y, this.flU.Y);
        n5 = this.c(sFVector32.z, this.flU.D);
        if (n3 != -1 && n4 != -1 && n5 != -1) {
            n2 = new n(n3, n4, n5);
        } else {
            dkh.c(5, this.getClass().getName(), "Could not compute CELL POSIITON!!!");
        }
        return n2;
    }

    private int c(float f2, int n2) {
        int n3 = -1;
        float f3 = (float)((double)n2 * this.gjS);
        if (f3 >= f2 && f2 >= 0.0f) {
            for (int i2 = 0; i2 < n2; ++i2) {
                float f4 = (float)(this.gjS * (double)(i2 + 1));
                if (!(f4 > f2)) continue;
                n3 = i2;
                break;
            }
        } else {
            n3 = f2 < 0.0f ? 0 : n2 - 1;
        }
        return n3;
    }

    public n aRE() {
        int n2 = this.gjX.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            for (int i3 = 0; i3 < this.gjX[i2].length; ++i3) {
                for (int i4 = 0; i4 < this.gjX[i2][i3].length; ++i4) {
                    if (this.gjX[i2][i3][i4] == null) {
                        return new n(i2, i3, i4);
                    }
                    if (!this.gjX[i2][i3][i4].isEmpty()) continue;
                    return new n(i2, i3, i4);
                }
            }
        }
        return null;
    }

    public n a(SFGUID sFGUID, n n2) {
        n n3 = this.he(sFGUID);
        n n4 = null;
        if (n3 != null && n2 != null) {
            n4 = new n();
            n4.X = n3.X + n2.X;
            n4.Y = n3.Y + n2.Y;
            n4.D = n3.D + n2.D;
            boolean bl2 = this.i(n4);
            this.a(sFGUID, n3, n4);
        }
        return n4;
    }

    public n a(n n2, n n3) {
        n n4 = null;
        if (n2 != null && n3 != null) {
            n4 = new n();
            n4.X = n2.X + n3.X;
            n4.Y = n2.Y + n3.Y;
            n4.D = n2.D + n3.D;
            boolean bl2 = this.i(n4);
        }
        return n4;
    }

    public n a(SFGUID sFGUID, n n2, n n3) {
        if (n2 != null && n3 != null) {
            if (this.he(sFGUID).equals(n2)) {
                this.i(n3);
                this.hd(sFGUID);
                this.a(n3, sFGUID);
                return n3;
            }
            dkh.c(0, this.getClass().getName(), "NOT EQUALT: OldPos [" + n2 + "], FoundPos: [" + this.he(sFGUID) + "]");
        } else {
            dkh.c(5, this.getClass().getName(), "Cannot Move Contents " + sFGUID + ". Not Found!");
        }
        return null;
    }

    public n a(n n2, n n3, boolean bl2) {
        if (n2 != null && n3 != null) {
            if (!this.i(n2)) {
                this.i(n3);
                List list = this.gjX[n2.X][n2.Y][n2.D];
                if (bl2) {
                    this.gjX[n3.X][n3.Y][n3.D] = list;
                    this.g(n2);
                } else {
                    List list2 = this.gjX[n3.X][n3.Y][n3.D];
                    if (list2 != null) {
                        list2.addAll(list);
                    } else {
                        this.gjX[n3.X][n3.Y][n3.D] = list;
                    }
                    this.g(n2);
                }
                return n3;
            }
            dkh.c(5, this.getClass().getName(), "Can not move an invalid cell!");
        } else {
            dkh.c(5, this.getClass().getName(), "Cannot Move Contents. Position is null!");
        }
        return null;
    }

    public int aRF() {
        return this.gjV;
    }

    public boolean hg(SFGUID sFGUID) {
        int n2 = this.gjX.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            for (int i3 = 0; i3 < this.gjX[i2].length; ++i3) {
                for (int i4 = 0; i4 < this.gjX[i2][i3].length; ++i4) {
                    List list = this.gjX[i2][i3][i4];
                    if (list == null || !list.contains(sFGUID)) continue;
                    return true;
                }
            }
        }
        return false;
    }

    private boolean i(n n2) {
        boolean bl2 = false;
        if (n2.X >= this.flU.X) {
            n2.X = this.flU.X - 1;
            bl2 = true;
        }
        if (n2.Y >= this.flU.Y) {
            n2.Y = this.flU.Y - 1;
            bl2 = true;
        }
        if (n2.D >= this.flU.D) {
            n2.D = this.flU.D - 1;
            bl2 = true;
        }
        if (n2.X < 0) {
            n2.X = 0;
            bl2 = true;
        }
        if (n2.Y < 0) {
            n2.Y = 0;
            bl2 = true;
        }
        if (n2.D < 0) {
            n2.D = 0;
            bl2 = true;
        }
        return bl2;
    }

    public List j(n n2) {
        dkh.c(0, this.getClass().getName(), "Geting Contents at Gridpos:" + n2);
        if (!this.i(n2)) {
            return this.gjX[n2.X][n2.Y][n2.D];
        }
        return null;
    }

    public SFVector3 aRG() {
        return this.gjT;
    }

    public void bj(SFVector3 sFVector3) {
        this.gjT = sFVector3;
    }

    public float aRH() {
        return this.gjW;
    }

    public void gj(float f2) {
        this.gjW = f2;
    }

    public n aCK() {
        return new n(this.flU);
    }

    public SFVector3 aRI() {
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = (float)(this.gjR * (double)this.flU.X * 1.0);
        sFVector3.y = (float)(this.gjR * (double)this.flU.Y * 1.0);
        sFVector3.z = (float)(this.gjR * (double)this.flU.D * 1.0);
        return sFVector3;
    }

    public boolean k(n n2) {
        boolean bl2 = false;
        if (this.flU.equals(n2)) {
            return bl2;
        }
        if (n2.X <= 0 || n2.Y <= 0 || n2.D <= 0) {
            return bl2;
        }
        int n3 = Math.min(this.flU.X, n2.X);
        int n4 = Math.min(this.flU.Y, n2.Y);
        int n5 = Math.min(this.flU.D, n2.D);
        List[][][] listArray = new List[n2.X][n2.Y][n2.D];
        int n6 = n3;
        for (int i2 = 0; i2 < n6; ++i2) {
            int n7 = n4;
            for (int i3 = 0; i3 < n7; ++i3) {
                int n8 = n5;
                for (int i4 = 0; i4 < n8; ++i4) {
                    listArray[i2][i3][i4] = this.gjX[i2][i3][i4];
                }
            }
        }
        if (n3 < this.flU.X || n4 < this.flU.Y || n5 < this.flU.D) {
            bl2 = true;
        }
        this.flU.X = n2.X;
        this.flU.Y = n2.Y;
        this.flU.D = n2.D;
        this.gjX = listArray;
        dkh.c(0, this.getClass().getName(), "New GridSize:" + this.flU + " is set!");
        return bl2;
    }

    public SFVector3 aRJ() {
        return new SFVector3(this.gjU);
    }

    public void bk(SFVector3 sFVector3) {
        this.gjU = sFVector3;
    }

    public boolean aOF() {
        return this.gbF;
    }

    public void setShowGrid(boolean bl2) {
        this.gbF = bl2;
    }

    public double aRK() {
        return this.gjS;
    }

    public double aRL() {
        return this.gjR;
    }

    public void ay(double d2) {
        this.gjR = d2;
        this.gjS = this.gjR * 1.0;
    }

    public n aCL() {
        return new n(this.flV);
    }

    public void e(n n2) {
        this.i(n2);
        this.flV = n2;
    }

    public SFVector3 aRM() {
        return this.h(this.flV);
    }
}

