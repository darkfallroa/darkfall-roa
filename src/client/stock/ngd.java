// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ngd {
    private nhv ajf = nhv.sgx();
    private boolean btex = true;
    private double btey = 3.0;
    private double btez = this.btey * 1.0;
    private SFVector3 btfa = new SFVector3(0.0f, 0.0f, 0.0f);
    private SFVector3 btfb = new SFVector3(0.0f, 0.0f, 0.0f);
    private ngl mdj = new ngl(3, 3, 3);
    private ngl agub = new ngl(0, 0, 0);
    private boolean mdl = false;
    private int btfc = 0;
    private float btfd = 0.0f;
    private List[][][] btfe = null;

    public ngd() {
        this.btfe = new List[this.mdj.X][this.mdj.Y][this.mdj.btfs];
    }

    public ngd(ngl ngl2) {
        this.mdj = ngl2;
        this.btfe = new List[this.mdj.X][this.mdj.Y][this.mdj.btfs];
    }

    public void ajv(SFVector3 sFVector3) {
        if (this.btex) {
            sFVector3.x = (float)((int)((double)sFVector3.x / this.btez)) * (float)this.btez + this.btfa.x + this.btfb.x;
            sFVector3.y = (float)((int)((double)sFVector3.y / this.btez)) * (float)this.btez + this.btfa.y + this.btfb.y;
            sFVector3.z = (float)((int)((double)sFVector3.z / this.btez)) * (float)this.btez + this.btfa.z + this.btfb.z;
            nhv.aav(0, this.getClass().getName(), "New Position within Grid is:" + String.valueOf(sFVector3));
        }
    }

    public SFVector3 aaa(ngl ngl2, SFGUID sFGUID) {
        if (ngl2 != null) {
            if (this.btfe[ngl2.X][ngl2.Y][ngl2.btfs] != null) {
                List list = this.btfe[ngl2.X][ngl2.Y][ngl2.btfs];
                list.add(sFGUID);
            } else {
                ArrayList arrayList = ner.rzj();
                arrayList.add(sFGUID);
                this.btfe[ngl2.X][ngl2.Y][ngl2.btfs] = arrayList;
            }
            ++this.btfc;
            return this.aaj(ngl2);
        }
        return null;
    }

    public SFVector3 bnc(SFGUID sFGUID) {
        ngl ngl2 = this.sfb();
        if (ngl2 != null) {
            nhv.aav(0, this.getClass().getName(), "Adding to GridCellPos:" + String.valueOf(ngl2));
            ArrayList arrayList = ner.rzj();
            arrayList.add(sFGUID);
            this.btfe[ngl2.X][ngl2.Y][ngl2.btfs] = arrayList;
            ++this.btfc;
            return this.aaj(ngl2);
        }
        return null;
    }

    public void aai(ngl ngl2) {
        if (ngl2 != null) {
            nhv.aav(0, this.getClass().getName(), "Removing from GridCellPos:" + String.valueOf(ngl2));
            List list = this.btfe[ngl2.X][ngl2.Y][ngl2.btfs];
            this.btfc -= list.size();
            this.btfe[ngl2.X][ngl2.Y][ngl2.btfs] = null;
        }
    }

    public void bnd(SFGUID sFGUID) {
        ngl ngl2 = this.bne(sFGUID);
        if (ngl2 != null) {
            List list = this.btfe[ngl2.X][ngl2.Y][ngl2.btfs];
            if (list.contains(sFGUID)) {
                list.remove(sFGUID);
                --this.btfc;
            } else {
                nhv.aav(0, this.getClass().getName(), "GUIDList at [" + String.valueOf(ngl2) + "] didnt contain GUID: " + String.valueOf(sFGUID));
            }
        } else {
            nhv.aav(5, this.getClass().getName(), "Could not find GUID[" + String.valueOf(sFGUID) + "] in Grid. Not Removed!");
        }
    }

    public ngl bne(SFGUID sFGUID) {
        int n = this.btfe.length;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < this.btfe[i].length; ++j) {
                for (int k = 0; k < this.btfe[i][j].length; ++k) {
                    List list = this.btfe[i][j][k];
                    if (list == null || !list.contains(sFGUID)) continue;
                    return new ngl(i, j, k);
                }
            }
        }
        nhv.aav(5, this.getClass().getName(), "Could not find GUID[" + String.valueOf(sFGUID) + "] in Grid. [null] Returned");
        return null;
    }

    public void sfa() {
        int n = this.btfe.length;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < this.btfe[i].length; ++j) {
                for (int k = 0; k < this.btfe[i][j].length; ++k) {
                    this.aai(new ngl(i, j, k));
                }
            }
        }
    }

    public SFVector3 etb() {
        ngl ngl2 = this.sfb();
        if (ngl2 != null) {
            return this.aaj(ngl2);
        }
        return null;
    }

    public SFVector3 aaj(ngl ngl2) {
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = (float)ngl2.X * (float)this.btez + this.btfa.x + this.btfb.x;
        sFVector3.y = (float)ngl2.Y * (float)this.btez + this.btfa.y + this.btfb.y;
        sFVector3.z = (float)ngl2.btfs * (float)this.btez + this.btfa.z + this.btfb.z;
        return sFVector3;
    }

    public SFVector3 bnf(SFGUID sFGUID) {
        ngl ngl2 = this.bne(sFGUID);
        SFVector3 sFVector3 = null;
        if (ngl2 != null) {
            sFVector3 = new SFVector3();
            sFVector3.x = (float)ngl2.X * (float)this.btez + this.btfa.x;
            sFVector3.y = (float)ngl2.Y * (float)this.btez + this.btfa.y;
            sFVector3.z = (float)ngl2.btfs * (float)this.btez + this.btfa.z;
        } else {
            nhv.aav(5, "spenefett.util.SFGrid", "getRelativeUnitPositionOfGUID() : Could not get Cellpos!");
            assert (false);
        }
        return sFVector3;
    }

    public ngl ajw(SFVector3 sFVector3) {
        ngl ngl2 = null;
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        sFVector32.subtract(this.btfb);
        int n = -1;
        int n2 = -1;
        int n3 = -1;
        n = this.aab(sFVector32.x, this.mdj.X);
        n2 = this.aab(sFVector32.y, this.mdj.Y);
        n3 = this.aab(sFVector32.z, this.mdj.btfs);
        if (n != -1 && n2 != -1 && n3 != -1) {
            ngl2 = new ngl(n, n2, n3);
        } else {
            nhv.aav(5, this.getClass().getName(), "Could not compute CELL POSIITON!!!");
        }
        return ngl2;
    }

    private int aab(float f, int n) {
        int n2 = -1;
        float f2 = (float)((double)n * this.btez);
        if (f2 >= f && f >= 0.0f) {
            for (int i = 0; i < n; ++i) {
                float f3 = (float)(this.btez * (double)(i + 1));
                if (!(f3 > f)) continue;
                n2 = i;
                break;
            }
        } else {
            n2 = f < 0.0f ? 0 : n - 1;
        }
        return n2;
    }

    public ngl sfb() {
        int n = this.btfe.length;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < this.btfe[i].length; ++j) {
                for (int k = 0; k < this.btfe[i][j].length; ++k) {
                    if (this.btfe[i][j][k] == null) {
                        return new ngl(i, j, k);
                    }
                    if (!this.btfe[i][j][k].isEmpty()) continue;
                    return new ngl(i, j, k);
                }
            }
        }
        return null;
    }

    public ngl aaa(SFGUID sFGUID, ngl ngl2) {
        ngl ngl3 = this.bne(sFGUID);
        ngl ngl4 = null;
        if (ngl3 != null && ngl2 != null) {
            ngl4 = new ngl();
            ngl4.X = ngl3.X + ngl2.X;
            ngl4.Y = ngl3.Y + ngl2.Y;
            ngl4.btfs = ngl3.btfs + ngl2.btfs;
            boolean bl = this.aak(ngl4);
            this.aaa(sFGUID, ngl3, ngl4);
        }
        return ngl4;
    }

    public ngl aaa(ngl ngl2, ngl ngl3) {
        ngl ngl4 = null;
        if (ngl2 != null && ngl3 != null) {
            ngl4 = new ngl();
            ngl4.X = ngl2.X + ngl3.X;
            ngl4.Y = ngl2.Y + ngl3.Y;
            ngl4.btfs = ngl2.btfs + ngl3.btfs;
            boolean bl = this.aak(ngl4);
        }
        return ngl4;
    }

    public ngl aaa(SFGUID sFGUID, ngl ngl2, ngl ngl3) {
        if (ngl2 != null && ngl3 != null) {
            if (this.bne(sFGUID).equals(ngl2)) {
                this.aak(ngl3);
                this.bnd(sFGUID);
                this.aaa(ngl3, sFGUID);
                return ngl3;
            }
            nhv.aav(0, this.getClass().getName(), "NOT EQUALT: OldPos [" + String.valueOf(ngl2) + "], FoundPos: [" + String.valueOf(this.bne(sFGUID)) + "]");
        } else {
            nhv.aav(5, this.getClass().getName(), "Cannot Move Contents " + String.valueOf(sFGUID) + ". Not Found!");
        }
        return null;
    }

    public ngl aaa(ngl ngl2, ngl ngl3, boolean bl) {
        if (ngl2 != null && ngl3 != null) {
            if (!this.aak(ngl2)) {
                this.aak(ngl3);
                List list = this.btfe[ngl2.X][ngl2.Y][ngl2.btfs];
                if (bl) {
                    this.btfe[ngl3.X][ngl3.Y][ngl3.btfs] = list;
                    this.aai(ngl2);
                } else {
                    List list2 = this.btfe[ngl3.X][ngl3.Y][ngl3.btfs];
                    if (list2 != null) {
                        list2.addAll(list);
                    } else {
                        this.btfe[ngl3.X][ngl3.Y][ngl3.btfs] = list;
                    }
                    this.aai(ngl2);
                }
                return ngl3;
            }
            nhv.aav(5, this.getClass().getName(), "Can not move an invalid cell!");
        } else {
            nhv.aav(5, this.getClass().getName(), "Cannot Move Contents. Position is null!");
        }
        return null;
    }

    public int sfc() {
        return this.btfc;
    }

    public boolean blo(SFGUID sFGUID) {
        int n = this.btfe.length;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < this.btfe[i].length; ++j) {
                for (int k = 0; k < this.btfe[i][j].length; ++k) {
                    List list = this.btfe[i][j][k];
                    if (list == null || !list.contains(sFGUID)) continue;
                    return true;
                }
            }
        }
        return false;
    }

    private boolean aak(ngl ngl2) {
        boolean bl = false;
        if (ngl2.X >= this.mdj.X) {
            ngl2.X = this.mdj.X - 1;
            bl = true;
        }
        if (ngl2.Y >= this.mdj.Y) {
            ngl2.Y = this.mdj.Y - 1;
            bl = true;
        }
        if (ngl2.btfs >= this.mdj.btfs) {
            ngl2.btfs = this.mdj.btfs - 1;
            bl = true;
        }
        if (ngl2.X < 0) {
            ngl2.X = 0;
            bl = true;
        }
        if (ngl2.Y < 0) {
            ngl2.Y = 0;
            bl = true;
        }
        if (ngl2.btfs < 0) {
            ngl2.btfs = 0;
            bl = true;
        }
        return bl;
    }

    public List aad(ngl ngl2) {
        nhv.aav(0, this.getClass().getName(), "Geting Contents at Gridpos:" + String.valueOf(ngl2));
        if (!this.aak(ngl2)) {
            return this.btfe[ngl2.X][ngl2.Y][ngl2.btfs];
        }
        return null;
    }

    public SFVector3 sfd() {
        return this.btfa;
    }

    public void ajx(SFVector3 sFVector3) {
        this.btfa = sFVector3;
    }

    public float sfe() {
        return this.btfd;
    }

    public void axw(float f) {
        this.btfd = f;
    }

    public ngl esx() {
        return new ngl(this.mdj);
    }

    public SFVector3 sff() {
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = (float)(this.btey * (double)this.mdj.X * 1.0);
        sFVector3.y = (float)(this.btey * (double)this.mdj.Y * 1.0);
        sFVector3.z = (float)(this.btey * (double)this.mdj.btfs * 1.0);
        return sFVector3;
    }

    public boolean aal(ngl ngl2) {
        boolean bl = false;
        if (this.mdj.equals(ngl2)) {
            return bl;
        }
        if (ngl2.X <= 0 || ngl2.Y <= 0 || ngl2.btfs <= 0) {
            return bl;
        }
        int n = Math.min(this.mdj.X, ngl2.X);
        int n2 = Math.min(this.mdj.Y, ngl2.Y);
        int n3 = Math.min(this.mdj.btfs, ngl2.btfs);
        List[][][] listArray = new List[ngl2.X][ngl2.Y][ngl2.btfs];
        int n4 = n;
        for (int i = 0; i < n4; ++i) {
            int n5 = n2;
            for (int j = 0; j < n5; ++j) {
                int n6 = n3;
                for (int k = 0; k < n6; ++k) {
                    listArray[i][j][k] = this.btfe[i][j][k];
                }
            }
        }
        if (n < this.mdj.X || n2 < this.mdj.Y || n3 < this.mdj.btfs) {
            bl = true;
        }
        this.mdj.X = ngl2.X;
        this.mdj.Y = ngl2.Y;
        this.mdj.btfs = ngl2.btfs;
        this.btfe = listArray;
        nhv.aav(0, this.getClass().getName(), "New GridSize:" + String.valueOf(this.mdj) + " is set!");
        return bl;
    }

    public SFVector3 sfg() {
        return new SFVector3(this.btfb);
    }

    public void ajy(SFVector3 sFVector3) {
        this.btfb = sFVector3;
    }

    public boolean esy() {
        return this.mdl;
    }

    public void ajc(boolean bl) {
        this.mdl = bl;
    }

    public double sfh() {
        return this.btez;
    }

    public double sfi() {
        return this.btey;
    }

    public void ain(double d) {
        this.btey = d;
        this.btez = this.btey * 1.0;
    }

    public ngl kww() {
        return new ngl(this.agub);
    }

    public void aae(ngl ngl2) {
        this.aak(ngl2);
        this.agub = ngl2;
    }

    public SFVector3 sfj() {
        return this.aaj(this.agub);
    }
}

