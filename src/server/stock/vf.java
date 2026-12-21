// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.PriorityQueue;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$MeshCreationPhases;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.util.SFVector3;

class vf
extends rr {
    private static final int TG = 5;
    private final float TH;
    private SFVector3 TI;

    protected vf(SFVector3 sFVector3, float f2, SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType, String string) {
        this.Position = sFVector3.createCopy();
        this.a(sFAINavMeshGenerator$SFAINavMeshType);
        this.FileName = this.e(string, "tnm_");
        this.TH = f2;
        this.Radius = 500.0f;
        float f3 = this.MW * 5.0f / 2.0f;
        this.Radius = (float)(Math.floor(this.Radius / f3) * (double)f3);
        this.Nc = 2.0f * this.Radius / 5.0f;
        this.MJ = Math.round(this.Position.x - this.Radius);
        this.MK = Math.round(this.Position.z - this.Radius);
        this.MZ = (int)Math.ceil(this.Radius * 2.0f / this.MW);
        this.Ne = this.MZ * this.MZ;
        this.MG = this.MZ / 5;
        this.MH = this.MZ;
        this.MI = this.MZ / 5;
        this.MY = 25;
        this.MR = "[TILEMESH GENERATION]: ";
        this.Nb = koz.E(this.TH, 500.0f) ? 2 : 0;
        this.setActive(false);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NavMesh for: ");
        stringBuilder.append(this.FileName);
        stringBuilder.append(" res: ");
        stringBuilder.append(this.MW);
        stringBuilder.append(" rad: ");
        stringBuilder.append(this.TH);
        stringBuilder.append(" type: ");
        stringBuilder.append((Object)this.MT);
        return stringBuilder.toString();
    }

    private gms on() {
        gms gms2 = null;
        int n2 = 0;
        if (this.TI == null) {
            for (int i2 = 0; i2 < this.MQ.length; ++i2) {
                axz[] axzArray = this.MQ[i2];
                if (axzArray == null) continue;
                for (axz axz2 : axzArray) {
                    gms gms3;
                    int n3;
                    if (axz2.Gm() || !axz2.Gj() || n2 >= (n3 = this.a(gms3 = new gms(i2, axz2)))) continue;
                    n2 = n3;
                    gms2 = gms3;
                }
            }
        } else {
            int n4 = this.a(this.TI.x, this.TI.z);
            int n5 = n4 - this.MZ * 20 - 20;
            for (int i3 = 0; i3 < 41; ++i3) {
                for (int i4 = 0; i4 < 41; ++i4) {
                    axz[] axzArray;
                    if (n5 + i4 < 0 || n5 + i4 >= this.Ne || (axzArray = this.MQ[n5 + i4]) == null) continue;
                    for (axz axz3 : axzArray) {
                        gms gms4;
                        int n6;
                        if (axz3.Gm() || !axz3.Gj() || n2 >= (n6 = this.a(gms4 = new gms(n5, axz3)))) continue;
                        n2 = n6;
                        gms2 = gms4;
                    }
                }
                n5 += this.MZ;
            }
        }
        return gms2;
    }

    @Override
    protected void mA() {
        gms gms2 = this.on();
        if (gms2 == null) {
            hpf.aP.error("WTF!!! no seed point!");
            this.my();
            return;
        }
        float[] fArray = this.bO((Integer)gms2.fGI);
        this.Position.x = fArray[0];
        this.Position.y = ((axz)gms2.fGJ).Gi();
        this.Position.z = fArray[1];
        this.mJ();
        this.a(gms2);
        for (axz[] axzArray : this.MQ) {
            if (axzArray == null) continue;
            for (axz axz2 : axzArray) {
                if (axz2.Gm()) continue;
                axz2.Gg();
            }
        }
        for (int i2 = 0; i2 < this.MQ.length; ++i2) {
            if (this.MQ[i2] == null) continue;
            int n4 = 0;
            for (axz axzArray2 : this.MQ[i2]) {
                if (!axzArray2.Gm()) continue;
                n4 = 1;
                break;
            }
            if (n4 != 0) continue;
            int n5 = i2 + this.MZ;
            int n6 = i2 + this.MZ - 1;
            int n7 = i2 - 1;
            if (i2 / this.MZ < this.MZ - 1 && this.MQ[n5] != null) {
                for (axz axz3 : this.MQ[n5]) {
                    if (axz3.gv(0) <= -1) continue;
                    n4 = 1;
                    break;
                }
            }
            if (n4 != 0) continue;
            if (i2 % this.MZ > 0 && i2 / this.MZ < this.MZ - 1 && this.MQ[n6] != null) {
                for (axz axz3 : this.MQ[n6]) {
                    if (axz3.gv(1) <= -1) continue;
                    n4 = 1;
                    break;
                }
            }
            if (n4 != 0) continue;
            if (i2 % this.MZ > 0 && this.MQ[n7] != null) {
                for (axz axz3 : this.MQ[n7]) {
                    if (axz3.gv(2) <= -1) continue;
                    n4 = 1;
                    break;
                }
            }
            if (n4 != 0) continue;
            this.MQ[i2] = null;
        }
        this.mJ();
        this.mw();
    }

    @Override
    protected final int a(gms gms2) {
        PriorityQueue<gms> priorityQueue = new PriorityQueue<gms>();
        priorityQueue.add(gms2);
        ((axz)gms2.fGJ).bR(true);
        int n2 = 0;
        while (!priorityQueue.isEmpty()) {
            float f2;
            float f3;
            Object[] objectArray;
            float f4;
            gms gms3 = (gms)priorityQueue.poll();
            int n3 = (Integer)gms3.fGI;
            axz axz2 = (axz)gms3.fGJ;
            if (this.TI != null && (f4 = this.TI.x - (objectArray = this.bO(n3))[0]) * f4 + (f3 = this.TI.y - axz2.boA) * f3 + (f2 = this.TI.z - objectArray[1]) * f2 > this.TH * this.TH) continue;
            assert (axz2.Gj());
            for (int i2 = 0; i2 < 3; ++i2) {
                axz axz3;
                byte by2;
                if (i2 != 1 || (by2 = axz2.gv(i2)) < 0) continue;
                int n4 = -1;
                switch (i2) {
                    case 0: {
                        n4 = n3 - this.MZ;
                        break;
                    }
                    case 1: {
                        n4 = n3 - this.MZ + 1;
                        break;
                    }
                    case 2: {
                        n4 = n3 + 1;
                    }
                }
                if (n4 < 0 || n4 >= this.Ne || this.MQ[n4] == null || this.MQ[n4].length <= by2 || !(axz3 = this.MQ[n4][by2]).Gj() || axz3.Gm()) continue;
                axz3.bR(true);
                ++n2;
                priorityQueue.add(new gms(n4, axz3));
            }
            objectArray = this.MQ[n3];
            int[] nArray = new int[]{n3 + this.MZ, n3 + this.MZ - 1, n3 - 1};
            block7: for (int i3 = 0; i3 < nArray.length; ++i3) {
                axz[] axzArray;
                int n5;
                if (i3 == 1 || (n5 = nArray[i3]) < 0 || n5 >= this.Ne || (axzArray = this.MQ[n5]) == null) continue;
                for (axz axz4 : axzArray) {
                    byte by3;
                    if (!axz4.Gj() || !axz2.equals(objectArray[by3 = axz4.gv(i3)])) continue;
                    gms gms4 = new gms(n5, axz4);
                    if (axz4.Gm()) continue;
                    axz4.bR(true);
                    ++n2;
                    priorityQueue.add(gms4);
                    continue block7;
                }
            }
        }
        return n2;
    }

    @Override
    protected void mE() {
        if (++this.MV <= 25) {
            this.MF = (this.MV - 1) / 5;
            this.ME = (this.MV - 1) % 5;
            this.t(this.Position);
        }
    }

    @Override
    protected void a(jjq jjq2) {
        ++this.MX;
        for (hmg hmg2 : jjq2.jGM) {
            axz[] axzArray;
            boolean bl2;
            float f2;
            float f3;
            float f4;
            int n2;
            if (!hip.bqE() && hsj.bvJ().isDescendant(hmg2.ResourceType, lft.kYb) || (n2 = this.a(f4 = (float)this.MJ + this.Nc * (float)this.ME + this.MW * (float)hmg2.ipn.X, f3 = (float)this.MK + this.Nc * (float)this.MF + this.MW * (float)hmg2.ipn.D)) >= this.Ne || n2 < 0 || !this.a(f4, f2 = this.Position.y - this.Radius + this.MW / 3.0f * (float)hmg2.ipn.Y, f3)) continue;
            boolean bl3 = lft.Kh(hmg2.ResourceType);
            boolean bl4 = bl2 = bl3 ? false : Mz.contains(hmg2.ResourceType);
            if (!(this.MN == null || bl3 && this.MT == SFAINavMeshGenerator$SFAINavMeshType.UNDERWATER)) {
                this.MN[n2] = Math.max(this.MN[n2], f2);
                if (Float.compare(this.MN[n2], -3.4028235E38f) != 0) {
                    this.MP = Math.min(this.MP, this.MN[n2]);
                    this.MO = Math.max(this.MO, this.MN[n2]);
                }
            }
            if (!koz.E(this.TH, 500.0f) && (this.TI == null && hsj.bvJ().isDescendant(hmg2.ResourceType, lft.let) || hsj.bvJ().isDescendant(hmg2.ResourceType, lft.lcT))) {
                this.TI = new SFVector3(f4, f2, f3);
            }
            if ((axzArray = this.MQ[n2]) == null) {
                axzArray = new axz[]{new axz(this, f2, bl3, bl2)};
            } else {
                boolean bl5 = true;
                if (!bl3) {
                    for (axz axz2 : axzArray) {
                        if (!axz2.bI(f2)) continue;
                        bl5 = false;
                        break;
                    }
                }
                if (bl5) {
                    axz axz3 = new axz(this, f2, bl3, bl2);
                    axz[] axzArray2 = Arrays.copyOf(axzArray, axzArray.length + 1);
                    axzArray2[axzArray.length] = axz3;
                    axzArray = axzArray2;
                }
            }
            this.MQ[n2] = axzArray;
        }
        jjq2.jGM = null;
        if (this.MX >= this.MY) {
            this.mw();
        }
    }

    @Override
    protected SFAINavMeshGenerator$MeshCreationPhases mI() {
        return SFAINavMeshGenerator$MeshCreationPhases.COMPUTING_SPECIAL_HEIGHTMAP;
    }

    @Override
    protected boolean a(float f2, float f3, float f4) {
        return true;
    }
}

