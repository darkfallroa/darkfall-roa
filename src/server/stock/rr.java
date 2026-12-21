// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$MeshCreationPhases;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class rr
extends esw
implements lct {
    public static final float Mr = 500.0f;
    public static final String Ms = "nm_";
    public static final String Mt = "snm_";
    public static final String Mu = "tnm_";
    public static final float Mv = 15.0f;
    protected static final int Mw = 0;
    protected static final int Mx = 1;
    protected static final int My = 2;
    protected static final Set Mz;
    protected static final int MA = 0;
    protected static final int MB = 1;
    protected static final int MC = 2;
    private float MD = Float.MAX_VALUE;
    protected int ME;
    protected int MF;
    protected int MG;
    protected int MH;
    protected int MI;
    protected int MJ;
    protected int MK;
    protected SFVector3 ML;
    protected String FileName;
    protected float MM;
    protected float[] MN;
    protected float MO = -3.4028235E38f;
    protected float MP = Float.MAX_VALUE;
    protected axz[][] MQ;
    protected String MR;
    protected boolean MS;
    protected SFAINavMeshGenerator$SFAINavMeshType MT;
    protected SFAINavMeshGenerator$MeshCreationPhases MU = SFAINavMeshGenerator$MeshCreationPhases.WAITING_START;
    protected SFVector3 Position;
    protected float Radius;
    protected int MV = 0;
    protected float MW;
    protected int MX;
    protected int MY;
    protected int MZ;
    protected float Na;
    protected int Nb;
    protected float Nc;
    protected int Nd;
    protected int Ne;

    public static rr a(SFVector3 sFVector3, float f2, SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType, String string) {
        return new krr(sFVector3, f2, sFAINavMeshGenerator$SFAINavMeshType, string);
    }

    public static rr b(SFVector3 sFVector3, float f2, SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType, String string) {
        return new vf(sFVector3, f2, sFAINavMeshGenerator$SFAINavMeshType, string);
    }

    public static rr a(SFVector3 sFVector3, SFVector3 sFVector32, float f2, SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType, String string) {
        return new che(sFVector3, sFVector32, f2, sFAINavMeshGenerator$SFAINavMeshType, string);
    }

    @Override
    public void cleanUp() {
        this.MQ = null;
        this.MN = null;
        if (this.MS) {
            // empty if block
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TickCount - this.Nd < 2) {
            return;
        }
        this.Nd = sFGameTime.TickCount;
        switch (this.MU) {
            case WAITING_START: {
                break;
            }
            case FINDING_HITPOINTS: {
                this.mE();
                break;
            }
            case MERGING_HITPOINTS: {
                this.mH();
                break;
            }
            case CHECKING_HEADROOM: {
                this.mx();
                break;
            }
            case FINDING_NEIGHBOURS: {
                this.mF();
                this.mv();
                break;
            }
            case CONNECTING_HITS: {
                this.mA();
                this.mv();
                break;
            }
            case COMPUTING_SPECIAL_HEIGHTMAP: {
                this.mz();
                break;
            }
            case CREATING_HEIGHTMAP_FILE: {
                this.mB();
                this.mv();
                break;
            }
            case CREATING_RAW_GRID: {
                this.mC();
                this.mv();
                break;
            }
            case DRAWING_MESH: {
                this.mD();
                break;
            }
            case WAITING_NAVMESH_GENERATION: {
                break;
            }
            case CLEANING: {
                this.my();
                break;
            }
        }
    }

    @Override
    public void receiveAIResponse(SFAIResponseBase sFAIResponseBase) {
        if (sFAIResponseBase instanceof gnp) {
            gnp gnp2 = (gnp)sFAIResponseBase;
            this.MS = gnp2.fm;
            if (!this.MS) {
                hpf.aP.error(this.MR + "Creation Unsuccessful for " + this.FileName);
                File file = new File(hip.igT + "pathgraphs" + "/" + this.FileName);
                if (file.exists()) {
                    file.delete();
                }
            }
            this.mw();
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.getResult() != 0) {
            hpf.aP.error(this.MR + "Response is not OK: " + sFResponseBase);
            return;
        }
        switch (sFResponseBase.azW()) {
            case 4873: {
                this.a((jjq)sFResponseBase);
                this.mv();
                break;
            }
            default: {
                hpf.aP.warning(this.MR + "Don't know what to do with this response: " + sFResponseBase);
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void a(SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType) {
        this.MT = sFAINavMeshGenerator$SFAINavMeshType;
        switch (this.MT) {
            case NORMAL: {
                this.MM = 2.2f;
                this.MW = 0.3f;
                this.Na = 1.7f;
                break;
            }
            case QUADRUPED_NORMAL: {
                this.MM = 1.1f;
                this.MW = 0.3f;
                this.Na = 1.7f;
                break;
            }
            case BIG: {
                this.MM = 3.6f;
                this.MW = 0.45f;
                this.Na = 1.4f;
                break;
            }
            case QUADRUPED_BIG: {
                this.MM = 1.8f;
                this.MW = 0.45f;
                this.Na = 1.4f;
                break;
            }
            case WATER_DWELLER: {
                this.MM = 4.0f;
                this.MW = 0.45f;
                this.Na = 1.1f;
                break;
            }
            case WILDLIFE: {
                this.MM = 2.0f;
                this.MW = 0.5f;
                this.Na = 1.1f;
                break;
            }
            case HUGE: {
                this.MM = 5.2f;
                this.MW = 0.7f;
                this.Na = 1.4f;
                break;
            }
            case QUADRUPED_HUGE: {
                this.MM = 2.6f;
                this.MW = 0.7f;
                this.Na = 1.4f;
                break;
            }
            case WATER_FLOATER: {
                this.MM = 5.0f;
                this.MW = 5.0f;
                this.Na = 1.4f;
                break;
            }
            case QUADRUPED_GIGANTIC: {
                this.MM = 9.0f;
                this.MW = 1.5f;
                this.Na = 1.4f;
                break;
            }
            case GIGANTIC: {
                this.MM = 8.0f;
                this.MW = 1.0f;
                this.Na = 1.1f;
                break;
            }
            case AIR: {
                this.MM = 1000.0f;
                this.MW = 5.0f;
                this.Na = 1.4f;
                break;
            }
            case UNDERWATER: {
                this.MM = 36.0f;
                this.MW = 5.0f;
                this.Na = 1.4f;
                break;
            }
            default: {
                throw new kat("Wrong NavMesh Type: " + (Object)((Object)this.MT));
            }
        }
    }

    public void mu() {
        this.MQ = new axz[this.Ne][];
        this.init();
        this.mw();
        this.setActive(true);
    }

    private void mv() {
        System.gc();
    }

    protected void mw() {
        switch (this.MU) {
            case WAITING_START: {
                this.MU = SFAINavMeshGenerator$MeshCreationPhases.FINDING_HITPOINTS;
                break;
            }
            case FINDING_HITPOINTS: {
                this.MU = SFAINavMeshGenerator$MeshCreationPhases.MERGING_HITPOINTS;
                break;
            }
            case MERGING_HITPOINTS: {
                this.MU = SFAINavMeshGenerator$MeshCreationPhases.CHECKING_HEADROOM;
                break;
            }
            case CHECKING_HEADROOM: {
                this.MU = SFAINavMeshGenerator$MeshCreationPhases.FINDING_NEIGHBOURS;
                break;
            }
            case FINDING_NEIGHBOURS: {
                this.MU = SFAINavMeshGenerator$MeshCreationPhases.CONNECTING_HITS;
                break;
            }
            case CONNECTING_HITS: {
                this.MU = this.mI();
                break;
            }
            case COMPUTING_SPECIAL_HEIGHTMAP: {
                this.MU = SFAINavMeshGenerator$MeshCreationPhases.CREATING_HEIGHTMAP_FILE;
                break;
            }
            case CREATING_HEIGHTMAP_FILE: {
                this.MU = SFAINavMeshGenerator$MeshCreationPhases.CREATING_RAW_GRID;
                break;
            }
            case CREATING_RAW_GRID: {
                this.MU = SFAINavMeshGenerator$MeshCreationPhases.WAITING_NAVMESH_GENERATION;
                break;
            }
            case DRAWING_MESH: {
                this.MU = SFAINavMeshGenerator$MeshCreationPhases.CLEANING;
                break;
            }
            case WAITING_NAVMESH_GENERATION: {
                this.MU = SFAINavMeshGenerator$MeshCreationPhases.CLEANING;
                break;
            }
            case CLEANING: {
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    protected String e(String string, String string2) {
        if (string.startsWith(string2)) {
            return string;
        }
        return string2 + string;
    }

    protected void mx() {
        for (int i2 = 0; i2 < this.MQ.length; ++i2) {
            ArrayList<axz> arrayList;
            block26: {
                axz axz2;
                block23: {
                    float f2;
                    axz axz32;
                    axz[] axzArray = this.MQ[i2];
                    if (axzArray == null) continue;
                    arrayList = new ArrayList<axz>(axzArray.length);
                    Collections.addAll(arrayList, axzArray);
                    if (arrayList.size() > 1) {
                        Collections.sort(arrayList);
                    }
                    axz2 = (axz)arrayList.get(0);
                    if (this.MT == SFAINavMeshGenerator$SFAINavMeshType.WATER_FLOATER) break block23;
                    block9: for (axz axz32 : arrayList) {
                        block25: {
                            float f3;
                            block24: {
                                f2 = axz32.Gi();
                                if (axz32.Gk()) {
                                    axz32.bR(true);
                                    axz2 = axz32;
                                    continue;
                                }
                                if (axz32.Gl()) {
                                    axz2 = axz32;
                                    switch (this.MT) {
                                        case UNDERWATER: {
                                            this.MD = this.MD > f2 ? f2 : this.MD;
                                            break;
                                        }
                                        case AIR: {
                                            continue block9;
                                        }
                                    }
                                    axz32.bR(true);
                                    continue;
                                }
                                if (axz2.equals(axz32)) continue;
                                if (axz2.Gk()) {
                                    axz32.bR(true);
                                    axz2 = axz32;
                                    continue;
                                }
                                f3 = axz2.Gh() - f2;
                                assert (f3 >= 0.0f);
                                if (!axz2.Gl()) break block24;
                                switch (this.MT) {
                                    case WATER_DWELLER: 
                                    case UNDERWATER: {
                                        if (f3 < this.MM * 0.35f) {
                                            axz32.bR(true);
                                            break;
                                        }
                                        break block25;
                                    }
                                    case WILDLIFE: 
                                    case AIR: {
                                        axz32.bR(true);
                                        break;
                                    }
                                    default: {
                                        if (f3 >= this.MM * 0.35f) {
                                            axz32.bR(true);
                                            break;
                                        }
                                        break block25;
                                    }
                                }
                                break block25;
                            }
                            if (f3 <= this.MM) {
                                axz32.bR(true);
                            }
                        }
                        axz2 = axz32;
                    }
                    Iterator iterator = arrayList.iterator();
                    while (iterator.hasNext()) {
                        axz32 = (axz)iterator.next();
                        if (!axz32.Gm()) continue;
                        iterator.remove();
                    }
                    if (arrayList.size() > 0) {
                        axz2 = (axz)arrayList.get(0);
                        iterator = arrayList.iterator();
                        while (iterator.hasNext()) {
                            axz32 = (axz)iterator.next();
                            if (axz2.equals(axz32)) continue;
                            f2 = axz2.Gi() - axz32.Gi();
                            if (f2 <= this.MM) {
                                iterator.remove();
                            }
                            axz2 = axz32;
                        }
                    }
                    break block26;
                }
                arrayList = new ArrayList(0);
                if (axz2.Gl()) {
                    arrayList.add(axz2);
                }
            }
            this.MQ[i2] = null;
            if (arrayList.size() <= 0) continue;
            this.MQ[i2] = arrayList.toArray(new axz[arrayList.size()]);
        }
        this.mJ();
        this.mw();
    }

    protected void my() {
        this.selfDestruct();
    }

    protected void mz() {
        this.MN = new float[this.Ne];
        Arrays.fill(this.MN, -3.4028235E38f);
        this.MP = Float.MAX_VALUE;
        this.MO = -3.4028235E38f;
        for (int i2 = this.MZ - 1; i2 >= 0; --i2) {
            for (int i3 = 0; i3 < this.MZ; ++i3) {
                int n2;
                int n3 = i3 + this.MZ * i2;
                if (this.MQ[n3] == null) continue;
                int n4 = -1;
                for (n4 = 0; n4 < this.MQ[n3].length && !this.MQ[n3][n4].Gj(); ++n4) {
                    n2 = i3 + this.MZ * (i2 + 1);
                    int n5 = i3 - 1 + this.MZ * (i2 + 1);
                    int n6 = i3 - 1 + this.MZ * i2;
                    boolean bl2 = false;
                    if (i2 < this.MZ - 1 && this.MQ[n2] != null) {
                        for (axz axz2 : this.MQ[n2]) {
                            if (!axz2.Gj() || axz2.gv(0) != n4) continue;
                            bl2 = true;
                            break;
                        }
                    }
                    if (bl2) break;
                    if (i2 < this.MZ - 1 && i3 > 0 && this.MQ[n5] != null) {
                        for (axz axz2 : this.MQ[n5]) {
                            if (!axz2.Gj() || axz2.gv(1) != n4) continue;
                            bl2 = true;
                            break;
                        }
                    }
                    if (bl2) break;
                    if (i3 > 0 && this.MQ[n6] != null) {
                        for (axz axz2 : this.MQ[n6]) {
                            if (!axz2.Gj() || axz2.gv(2) != n4) continue;
                            bl2 = true;
                            break;
                        }
                    }
                    if (bl2) break;
                }
                if (n4 >= this.MQ[n3].length) continue;
                for (n2 = this.MQ[n3].length - 1; n2 > n4; --n2) {
                    this.MQ[n3][n2].Gg();
                }
                this.MN[n3] = Math.max(this.MN[n3], this.MQ[n3][n4].boA);
                if (Float.compare(this.MN[n3], -3.4028235E38f) == 0) continue;
                this.MP = Math.min(this.MP, this.MN[n3]);
                this.MO = Math.max(this.MO, this.MN[n3]);
            }
        }
        this.mw();
    }

    protected void mA() {
        gms gms2 = this.mG();
        if (gms2 == null) {
            hpf.aP.error(this.MR + "SOMETHING WENT TERRIBLY WRONG! OHMYGODZZZZZZ");
            this.MU = SFAINavMeshGenerator$MeshCreationPhases.CLEANING;
            return;
        }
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

    protected int a(gms gms2) {
        PriorityQueue<gms> priorityQueue = new PriorityQueue<gms>();
        priorityQueue.add(gms2);
        ((axz)gms2.fGJ).bR(true);
        int n2 = 0;
        while (!priorityQueue.isEmpty()) {
            int n3;
            gms gms3 = (gms)priorityQueue.poll();
            int n4 = (Integer)gms3.fGI;
            axz axz2 = (axz)gms3.fGJ;
            if (!axz2.Gj()) continue;
            for (int i2 = 0; i2 < 3; ++i2) {
                axz axz3;
                byte by2;
                if (i2 != 1 || (by2 = axz2.gv(i2)) < 0) continue;
                n3 = -1;
                switch (i2) {
                    case 0: {
                        n3 = n4 - this.MZ;
                        break;
                    }
                    case 1: {
                        n3 = n4 - this.MZ + 1;
                        break;
                    }
                    case 2: {
                        n3 = n4 + 1;
                    }
                }
                if (n3 < 0 || n3 >= this.Ne || this.MQ[n3] == null || this.MQ[n3].length <= by2 || !(axz3 = this.MQ[n3][by2]).Gj() || axz3.Gm()) continue;
                axz3.bR(true);
                ++n2;
                priorityQueue.add(new gms(n3, axz3));
            }
            axz[] axzArray = this.MQ[n4];
            int[] nArray = new int[]{n4 + this.MZ, n4 + this.MZ - 1, n4 - 1};
            block7: for (n3 = 0; n3 < nArray.length; ++n3) {
                axz[] axzArray2;
                int n5;
                if (n3 == 1 || (n5 = nArray[n3]) < 0 || n5 >= this.Ne || (axzArray2 = this.MQ[n5]) == null) continue;
                for (axz axz4 : axzArray2) {
                    byte by3;
                    if (!axz4.Gj() || !axz2.equals(axzArray[by3 = axz4.gv(n3)])) continue;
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

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void mB() {
        if (this.MN == null) {
            return;
        }
        FileOutputStream fileOutputStream = null;
        FilterOutputStream filterOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(hip.igT + "pathgraphs/" + this.FileName + "_hmp");
            filterOutputStream = new DataOutputStream(fileOutputStream);
            ((DataOutputStream)filterOutputStream).writeInt(this.MJ);
            ((DataOutputStream)filterOutputStream).writeInt(this.MK);
            ((DataOutputStream)filterOutputStream).writeInt(this.Ne);
            ((DataOutputStream)filterOutputStream).writeInt(this.MZ);
            ((DataOutputStream)filterOutputStream).writeInt(Float.floatToIntBits(this.MW));
            ((DataOutputStream)filterOutputStream).writeInt(Float.floatToIntBits(this.MD));
            ((DataOutputStream)filterOutputStream).writeInt(Float.floatToIntBits(this.MP));
            ((DataOutputStream)filterOutputStream).writeInt(Float.floatToIntBits(this.MO));
            float f2 = this.MO - this.MP;
            ByteBuffer byteBuffer = ByteBuffer.allocate(this.MN.length * 2);
            for (float f3 : this.MN) {
                if (Float.compare(f3, -3.4028235E38f) == 0) {
                    byteBuffer.putShort((short)Short.MIN_VALUE);
                    continue;
                }
                byteBuffer.putShort((short)((f3 - this.MP) * (65534.0f / f2) - 32767.0f));
            }
            filterOutputStream.write(byteBuffer.array());
            byteBuffer.clear();
            filterOutputStream.close();
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
        finally {
            if (filterOutputStream != null) {
                try {
                    filterOutputStream.close();
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            }
        }
        this.MN = null;
        this.mw();
    }

    protected void mC() {
        iec iec2 = new iec();
        iec2.iMl = this.MJ;
        iec2.iMm = this.MK;
        iec2.size = this.MZ;
        iec2.iMn = this.Position.x;
        iec2.iMo = this.Position.y;
        iec2.iMp = this.Position.z;
        iec2.iMr = this.Nb;
        if (this.ML != null) {
            iec2.iMs = this.ML.x;
            iec2.iMt = this.ML.y;
            iec2.iMu = this.ML.z;
        }
        iec2.iMq = this.MW;
        int n2 = 0;
        axz[][] axzArray = this.MQ;
        int n3 = axzArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            axz[] axzArray2 = axzArray[i2];
            if (axzArray2 == null) continue;
            n2 += axzArray2.length;
        }
        iec2.iMw = new float[n2];
        iec2.iMx = new int[n2 * 3];
        iec2.iMv = new int[this.Ne];
        n2 = 0;
        for (int i3 = 0; i3 < this.MQ.length; ++i3) {
            axz[] axzArray3 = this.MQ[i3];
            if (axzArray3 == null) {
                iec2.iMv[i3] = 0;
                continue;
            }
            iec2.iMv[i3] = axzArray3.length;
            for (axz axz2 : axzArray3) {
                iec2.iMw[n2] = axz2.Gi();
                if (axz2.Gj()) {
                    byte by2 = axz2.gv(0);
                    byte by3 = axz2.gv(1);
                    byte by4 = axz2.gv(2);
                    assert (by2 >= 0 && by3 >= 0 && by4 >= 0);
                    iec2.iMx[3 * n2 + 0] = by2;
                    iec2.iMx[3 * n2 + 1] = by3;
                    iec2.iMx[3 * n2 + 2] = by4;
                } else {
                    iec2.iMx[3 * n2 + 0] = -1;
                    iec2.iMx[3 * n2 + 1] = -1;
                    iec2.iMx[3 * n2 + 2] = -1;
                }
                ++n2;
                axz2 = null;
            }
            axzArray3 = null;
        }
        kh kh2 = (kh)this.MessageDelegator.ei(2);
        kh2.FileName = this.FileName;
        kh2.qm = iec2;
        kh2.ql = true;
        kh2.ada = this.GUID;
        this.MessageDelegator.a(kh2);
        for (n3 = 0; n3 < this.MQ.length; ++n3) {
            this.MQ[n3] = null;
        }
        this.MQ = null;
        this.mw();
    }

    protected void mD() {
        if (this.MN != null) {
            for (int i2 = 0; i2 < this.MN.length; ++i2) {
                float f2 = this.MN[i2];
                if (f2 == Float.MAX_VALUE || f2 == Float.MIN_VALUE) continue;
                float[] fArray = this.bO(i2);
                this.a(new SFVector3(fArray[0], f2, fArray[1]), 1.0f);
            }
        } else {
            int n2 = -1;
            int n3 = this.MZ / 2;
            for (int i3 = 0; i3 < this.MZ; ++i3) {
                for (int i4 = 0; i4 < this.MZ; ++i4) {
                    axz[] axzArray;
                    if ((axzArray = this.MQ[++n2]) == null || i4 <= n3 - 50 || i4 >= n3 + 50 || i3 <= n3 - 50 || i3 >= n3 + 50) continue;
                    for (axz axz2 : axzArray) {
                        float[] fArray;
                        assert (axz2 != null);
                        if (!axz2.Gj()) continue;
                        float[] fArray2 = this.bO(n2);
                        SFVector3 sFVector3 = new SFVector3(fArray2[0], axz2.Gi(), fArray2[1]);
                        int n4 = n2 - this.MZ;
                        int n5 = n2 - this.MZ + 1;
                        int n6 = n2 + 1;
                        float[] fArray3 = n4 >= 0 && n4 < this.Ne ? this.bO(n4) : null;
                        float[] fArray4 = n5 >= 0 && n5 < this.Ne ? this.bO(n5) : null;
                        float[] fArray5 = fArray = n6 >= 0 && n6 < this.Ne ? this.bO(n6) : null;
                        if (fArray3 == null || fArray4 == null || fArray == null) continue;
                        axz axz3 = this.MQ[n4][axz2.gv(0)];
                        axz axz4 = this.MQ[n5][axz2.gv(1)];
                        axz axz5 = this.MQ[n6][axz2.gv(2)];
                        this.a(sFVector3, new SFVector3(fArray3[0], axz3.Gi(), fArray3[1]));
                        this.a(sFVector3, new SFVector3(fArray4[0], axz4.Gi(), fArray4[1]));
                        this.a(sFVector3, new SFVector3(fArray[0], axz5.Gi(), fArray[1]));
                    }
                }
            }
        }
        this.mw();
    }

    protected abstract void mE();

    protected void mF() {
        for (int i2 = 0; i2 < this.MQ.length; ++i2) {
            int[] nArray;
            axz[] axzArray = this.MQ[i2];
            if (axzArray == null) continue;
            if ((i2 + 1) % this.MZ == 0) {
                int[] nArray2 = new int[1];
                nArray = nArray2;
                nArray2[0] = i2 - this.MZ;
            } else {
                int[] nArray3 = new int[3];
                nArray3[0] = i2 - this.MZ;
                nArray3[1] = i2 - this.MZ + 1;
                nArray = nArray3;
                nArray3[2] = i2 + 1;
            }
            int[] nArray4 = nArray;
            for (axz axz2 : axzArray) {
                for (int i3 = 0; i3 < nArray4.length; ++i3) {
                    axz[] axzArray2;
                    int n2 = nArray4[i3];
                    if (n2 < 0 || n2 >= this.Ne || (axzArray2 = this.MQ[n2]) == null) continue;
                    for (byte by2 = 0; by2 < axzArray2.length; by2 = (byte)(by2 + 1)) {
                        axz axz3 = axzArray2[by2];
                        float f2 = Math.abs(axz2.Gi() - axz3.Gi()) / this.MW;
                        if (f2 > this.Na) continue;
                        axz2.a(i3, by2);
                    }
                }
            }
        }
        this.mw();
    }

    protected int a(float f2, float f3) {
        int n2 = Math.round((f2 - (float)this.MJ) / this.MW);
        int n3 = Math.round((f3 - (float)this.MK) / this.MW);
        n2 = n2 >= 0 ? n2 : 0;
        n3 = n3 >= 0 ? n3 : 0;
        return this.MZ * n3 + n2;
    }

    protected float[] bO(int n2) {
        if (n2 < 0 || n2 >= this.Ne) {
            return null;
        }
        int n3 = n2 % this.MZ;
        int n4 = n2 / this.MZ;
        return new float[]{(float)this.MJ + (float)n3 * this.MW, (float)this.MK + (float)n4 * this.MW};
    }

    protected gms mG() {
        int n2 = this.a(this.Position.x, this.Position.z);
        axz[] axzArray = this.MQ[n2];
        float f2 = Float.MAX_VALUE;
        int n3 = -1;
        if (axzArray != null && axzArray.length != 0) {
            for (int i2 = 0; i2 < axzArray.length; ++i2) {
                float f3;
                axz axz2 = axzArray[i2];
                if (!axz2.Gj() || !((f3 = Math.abs(axz2.Gi() - this.Position.y)) < f2)) continue;
                f2 = f3;
                n3 = i2;
            }
            if (n3 >= 0) {
                float[] fArray = this.bO(n2);
                this.Position.x = fArray[0];
                this.Position.y = axzArray[n3].Gi();
                this.Position.z = fArray[1];
                return new gms(n2, axzArray[n3]);
            }
        }
        return null;
    }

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

    protected void init() {
    }

    protected void mH() {
        for (int i2 = 0; i2 < this.MQ.length; ++i2) {
            axz axz2;
            axz[] axzArray = this.MQ[i2];
            if (axzArray == null || axzArray.length == 0) continue;
            ArrayList arrayList = kvs.cgy();
            Collections.addAll(arrayList, axzArray);
            Collections.sort(arrayList);
            axz axz3 = (axz)arrayList.get(0);
            boolean bl2 = false;
            for (int i3 = 1; i3 < arrayList.size(); ++i3) {
                axz2 = (axz)arrayList.get(i3);
                if (axz2.Gl() || axz3.Gl()) {
                    axz3 = axz2;
                    continue;
                }
                if (axz2.Gi() >= axz3.Gh()) {
                    axz2.bK(axz3.Gi());
                    if (axz2.Gh() <= axz3.Gh()) {
                        axz3.bJ(axz2.Gh());
                    } else {
                        axz2.bJ(axz3.Gh());
                    }
                    axz2.bR(true);
                    bl2 = true;
                }
                axz3 = axz2;
            }
            if (!bl2) continue;
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                axz2 = (axz)iterator.next();
                if (!axz2.Gm()) continue;
                iterator.remove();
            }
            this.MQ[i2] = arrayList.toArray(new axz[arrayList.size()]);
        }
        this.mJ();
        this.mw();
    }

    protected abstract SFAINavMeshGenerator$MeshCreationPhases mI();

    protected abstract boolean a(float var1, float var2, float var3);

    protected void mJ() {
        for (axz[] axzArray : this.MQ) {
            if (axzArray == null) continue;
            for (axz axz2 : axzArray) {
                axz2.bR(false);
            }
        }
    }

    protected void t(SFVector3 sFVector3) {
        float f2 = (float)this.MJ + this.Nc * (float)this.ME;
        float f3 = sFVector3.y - this.Radius;
        float f4 = (float)this.MK + this.Nc * (float)this.MF;
        float f5 = (float)this.MJ + this.Nc * (float)(this.ME + 1);
        float f6 = sFVector3.y + this.Radius;
        float f7 = (float)this.MK + this.Nc * (float)(this.MF + 1);
        fcx fcx2 = new fcx();
        fcx2.fWU = new SFVector3(f2, f3, f4);
        fcx2.fWV = new SFVector3(f5, f6, f7);
        gtf gtf2 = (gtf)this.MessageDelegator.ef(2827);
        gtf2.i(this.GUID);
        gtf2.hFz = fcx2;
        gtf2.hFA = new n(this.MG, this.MH * 3, this.MI);
        this.MessageDelegator.a(gtf2);
    }

    void a(SFVector3 sFVector3, SFVector3 sFVector32) {
        hnc hnc2 = (hnc)this.MessageDelegator.ef(1031);
        hnc2.mP(false);
        hnc2.ey(false);
        hnc2.b(false);
        hnc2.i(this.GUID);
        hnc2.c(this.MessageDelegator.DT());
        hnc2.setLineWidth(0.004f);
        hnc2.setConstantSize(false);
        hnc2.setGlobalColor(new SFColorRGBA(1.0f, 0.0f, 0.0f));
        hnc2.setPosition(sFVector3);
        hnc2.setRotation(new jei());
        hnc2.setTextureName("");
        hnc2.setHasTexture(false);
        hnc2.setTransformPoints(true);
        SFVector3 sFVector33 = new SFVector3(sFVector32);
        sFVector33.subtract(sFVector3);
        SFVector3 sFVector34 = new SFVector3();
        sFVector34.normalize();
        SFVector3[] sFVector3Array = new SFVector3[]{sFVector34, sFVector33};
        hnc2.g(sFVector3Array);
        hnc2.zQ(1);
        this.MessageDelegator.a(hnc2);
    }

    void a(SFVector3 sFVector3, float f2) {
        ayr ayr2 = (ayr)this.MessageDelegator.ef(1033);
        ayr2.i(this.GUID);
        ayr2.ey(false);
        ayr2.mP(false);
        ayr2.b(false);
        ayr2.gz(1);
        ayr2.c(this.MessageDelegator.DT());
        ayr2.setRadius(f2);
        ayr2.gB(5);
        ayr2.gA(5);
        ayr2.setPosition(sFVector3);
        ayr2.setRotation(new SFVector3());
        this.MessageDelegator.a(ayr2);
    }

    static {
        int[] nArray;
        Mz = kvs.cgA();
        for (int n2 : nArray = new int[]{lft.lbq, lft.leB, lft.lcX, lft.lfD, lft.lgd, lft.lgR, lft.lgN, lft.lcA, lft.laz}) {
            List list = hsj.bvJ().a(hsj.bvJ().pi(n2), true);
            if (list == null || list.isEmpty()) {
                Mz.add(n2);
                continue;
            }
            for (fcv fcv2 : list) {
                Mz.add(fcv2.getType());
            }
        }
    }
}

