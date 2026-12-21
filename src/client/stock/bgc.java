// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.PriorityQueue;
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$MeshCreationPhases;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bgc
extends SFAINavMeshGenerator {
    private static final int jfm = 5;
    private final float jfn;
    private SFVector3 jfo;

    public bgc(SFVector3 sFVector3, float f, SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType, String string) {
        this.Position = sFVector3.createCopy();
        this.aac(sFAINavMeshGenerator$SFAINavMeshType);
        this.FileName = this.aan(string, "tnm_");
        this.jfn = f;
        this.Radius = 500.0f;
        float f2 = this.jeg * 5.0f / 2.0f;
        this.Radius = (float)(Math.floor(this.Radius / f2) * (double)f2);
        this.jem = 2.0f * this.Radius / 5.0f;
        this.jdv = Math.round(this.Position.x - this.Radius);
        this.jdw = Math.round(this.Position.z - this.Radius);
        this.jej = (int)Math.ceil(this.Radius * 2.0f / this.jeg);
        this.jeo = this.jej * this.jej;
        this.jds = this.jej / 5;
        this.jdt = this.jej;
        this.jdu = this.jej / 5;
        this.jei = 25;
        this.jec = "[TILEMESH GENERATION]: ";
        this.jel = nfu.abs(this.jfn, 500.0f) ? 2 : 0;
        this.setActive(false);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NavMesh for: ");
        stringBuilder.append(this.FileName);
        stringBuilder.append(" res: ");
        stringBuilder.append(this.jeg);
        stringBuilder.append(" rad: ");
        stringBuilder.append(this.jfn);
        stringBuilder.append(" type: ");
        stringBuilder.append((Object)this.ixq);
        return stringBuilder.toString();
    }

    private nhz dnv() {
        nhz nhz2 = null;
        int n = 0;
        if (this.jfo == null) {
            for (int i = 0; i < this.jeb.length; ++i) {
                bfz[] bfzArray = this.jeb[i];
                if (bfzArray == null) continue;
                for (bfz bfz2 : bfzArray) {
                    nhz nhz3;
                    int n2;
                    if (bfz2.dnr() || !bfz2.dno() || n >= (n2 = this.aaa(nhz3 = new nhz(i, bfz2)))) continue;
                    n = n2;
                    nhz2 = nhz3;
                }
            }
        } else {
            int n3 = this.aaj(this.jfo.x, this.jfo.z);
            int n4 = n3 - this.jej * 20 - 20;
            for (int i = 0; i < 41; ++i) {
                for (int j = 0; j < 41; ++j) {
                    bfz[] bfzArray;
                    if (n4 + j < 0 || n4 + j >= this.jeo || (bfzArray = this.jeb[n4 + j]) == null) continue;
                    for (bfz bfz3 : bfzArray) {
                        nhz nhz4;
                        int n5;
                        if (bfz3.dnr() || !bfz3.dno() || n >= (n5 = this.aaa(nhz4 = new nhz(n4, bfz3)))) continue;
                        n = n5;
                        nhz2 = nhz4;
                    }
                }
                n4 += this.jej;
            }
        }
        return nhz2;
    }

    @Override
    public void dnd() {
        nhz nhz2 = this.dnv();
        if (nhz2 == null) {
            SFAIConstants.jaj.bro("WTF!!! no seed point!");
            this.dnb();
            return;
        }
        float[] fArray = this.asw((Integer)nhz2.bszv);
        this.Position.x = fArray[0];
        this.Position.y = ((bfz)nhz2.bszw).dnn();
        this.Position.z = fArray[1];
        this.dnk();
        this.aaa(nhz2);
        for (bfz[] bfzArray : this.jeb) {
            if (bfzArray == null) continue;
            for (bfz bfz2 : bfzArray) {
                if (bfz2.dnr()) continue;
                bfz2.dnl();
            }
        }
        for (int i = 0; i < this.jeb.length; ++i) {
            if (this.jeb[i] == null) continue;
            int n3 = 0;
            for (bfz bfzArray2 : this.jeb[i]) {
                if (!bfzArray2.dnr()) continue;
                n3 = 1;
                break;
            }
            if (n3 != 0) continue;
            int n4 = i + this.jej;
            int n5 = i + this.jej - 1;
            int n6 = i - 1;
            if (i / this.jej < this.jej - 1 && this.jeb[n4] != null) {
                for (bfz bfz3 : this.jeb[n4]) {
                    if (bfz3.asx(0) <= -1) continue;
                    n3 = 1;
                    break;
                }
            }
            if (n3 != 0) continue;
            if (i % this.jej > 0 && i / this.jej < this.jej - 1 && this.jeb[n5] != null) {
                for (bfz bfz3 : this.jeb[n5]) {
                    if (bfz3.asx(1) <= -1) continue;
                    n3 = 1;
                    break;
                }
            }
            if (n3 != 0) continue;
            if (i % this.jej > 0 && this.jeb[n6] != null) {
                for (bfz bfz3 : this.jeb[n6]) {
                    if (bfz3.asx(2) <= -1) continue;
                    n3 = 1;
                    break;
                }
            }
            if (n3 != 0) continue;
            this.jeb[i] = null;
        }
        this.dnk();
        this.dmz();
    }

    @Override
    public final int aaa(nhz nhz2) {
        PriorityQueue<nhz> priorityQueue = new PriorityQueue<nhz>();
        priorityQueue.add(nhz2);
        ((bfz)nhz2.bszw).ahj(true);
        int n = 0;
        while (!priorityQueue.isEmpty()) {
            float f;
            float f2;
            Object[] objectArray;
            float f3;
            nhz nhz3 = (nhz)priorityQueue.poll();
            int n2 = (Integer)nhz3.bszv;
            bfz bfz2 = (bfz)nhz3.bszw;
            if (this.jfo != null && (f3 = this.jfo.x - (objectArray = this.asw(n2))[0]) * f3 + (f2 = this.jfo.y - bfz2.jey) * f2 + (f = this.jfo.z - objectArray[1]) * f > this.jfn * this.jfn) continue;
            assert (bfz2.dno());
            for (int i = 0; i < 3; ++i) {
                bfz bfz3;
                byte by;
                if (i != 1 || (by = bfz2.asx(i)) < 0) continue;
                int n3 = -1;
                switch (i) {
                    case 0: {
                        n3 = n2 - this.jej;
                        break;
                    }
                    case 1: {
                        n3 = n2 - this.jej + 1;
                        break;
                    }
                    case 2: {
                        n3 = n2 + 1;
                    }
                }
                if (n3 < 0 || n3 >= this.jeo || this.jeb[n3] == null || this.jeb[n3].length <= by || !(bfz3 = this.jeb[n3][by]).dno() || bfz3.dnr()) continue;
                bfz3.ahj(true);
                ++n;
                priorityQueue.add(new nhz(n3, bfz3));
            }
            objectArray = this.jeb[n2];
            int[] nArray = new int[]{n2 + this.jej, n2 + this.jej - 1, n2 - 1};
            block7: for (int i = 0; i < nArray.length; ++i) {
                bfz[] bfzArray;
                int n4;
                if (i == 1 || (n4 = nArray[i]) < 0 || n4 >= this.jeo || (bfzArray = this.jeb[n4]) == null) continue;
                for (bfz bfz4 : bfzArray) {
                    byte by;
                    if (!bfz4.dno() || !bfz2.equals(objectArray[by = bfz4.asx(i)])) continue;
                    nhz nhz4 = new nhz(n4, bfz4);
                    if (bfz4.dnr()) continue;
                    bfz4.ahj(true);
                    ++n;
                    priorityQueue.add(nhz4);
                    continue block7;
                }
            }
        }
        return n;
    }

    @Override
    public void dmv() {
        if (++this.jef <= 25) {
            this.jdr = (this.jef - 1) / 5;
            this.jdq = (this.jef - 1) % 5;
            this.acm(this.Position);
        }
    }

    @Override
    public void aab(mrm mrm2) {
        ++this.jeh;
        for (ngc ngc2 : mrm2.bncv) {
            bfz[] bfzArray;
            boolean bl;
            float f;
            float f2;
            float f3;
            int n;
            if (!SFDarkfallConfig.sam() && SFGamelogicInfo.sby().adz(ngc2.ResourceType, SFResourceConstants.ucl) || (n = this.aaj(f3 = (float)this.jdv + this.jem * (float)this.jdq + this.jeg * (float)ngc2.btew.X, f2 = (float)this.jdw + this.jem * (float)this.jdr + this.jeg * (float)ngc2.btew.btfs)) >= this.jeo || n < 0 || !this.aac(f3, f = this.Position.y - this.Radius + this.jeg / 3.0f * (float)ngc2.btew.Y, f2)) continue;
            boolean bl2 = SFResourceConstants.bui(ngc2.ResourceType);
            boolean bl3 = bl = bl2 ? false : jdm.contains(ngc2.ResourceType);
            if (!(this.jdz == null || bl2 && this.ixq == SFAINavMeshGenerator$SFAINavMeshType.UNDERWATER)) {
                this.jdz[n] = Math.max(this.jdz[n], f);
                if (Float.compare(this.jdz[n], -3.4028235E38f) != 0) {
                    this.jea = Math.min(this.jea, this.jdz[n]);
                    this.irw = Math.max(this.irw, this.jdz[n]);
                }
            }
            if (!nfu.abs(this.jfn, 500.0f) && (this.jfo == null && SFGamelogicInfo.sby().adz(ngc2.ResourceType, SFResourceConstants.uxj) || SFGamelogicInfo.sby().adz(ngc2.ResourceType, SFResourceConstants.utj))) {
                this.jfo = new SFVector3(f3, f, f2);
            }
            if ((bfzArray = this.jeb[n]) == null) {
                bfzArray = new bfz[]{new bfz(this, f, bl2, bl)};
            } else {
                boolean bl4 = true;
                if (!bl2) {
                    for (bfz bfz2 : bfzArray) {
                        if (!bfz2.afd(f)) continue;
                        bl4 = false;
                        break;
                    }
                }
                if (bl4) {
                    bfz bfz3 = new bfz(this, f, bl2, bl);
                    bfz[] bfzArray2 = Arrays.copyOf(bfzArray, bfzArray.length + 1);
                    bfzArray2[bfzArray.length] = bfz3;
                    bfzArray = bfzArray2;
                }
            }
            this.jeb[n] = bfzArray;
        }
        mrm2.bncv = null;
        if (this.jeh >= this.jei) {
            this.dmz();
        }
    }

    @Override
    public SFAINavMeshGenerator$MeshCreationPhases dmw() {
        return SFAINavMeshGenerator$MeshCreationPhases.COMPUTING_SPECIAL_HEIGHTMAP;
    }

    @Override
    public boolean aac(float f, float f2, float f3) {
        return true;
    }
}

