// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.ai.util;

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
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$MeshCreationPhases;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public abstract class SFAINavMeshGenerator
extends cgf
implements cgj {
    public static final float jde = 500.0f;
    public static final String jdf = "nm_";
    public static final String jdg = "snm_";
    public static final String jdh = "tnm_";
    public static final float jdi = 15.0f;
    protected static final int jdj = 0;
    protected static final int jdk = 1;
    protected static final int jdl = 2;
    protected static final Set jdm;
    protected static final int jdn = 0;
    protected static final int jdo = 1;
    protected static final int jdp = 2;
    private float iqn = Float.MAX_VALUE;
    protected int jdq;
    protected int jdr;
    protected int jds;
    protected int jdt;
    protected int jdu;
    protected int jdv;
    protected int jdw;
    protected SFVector3 jdx;
    protected String FileName;
    public float jdy;
    protected float[] jdz;
    protected float irw = -3.4028235E38f;
    protected float jea = Float.MAX_VALUE;
    protected bfz[][] jeb;
    protected String jec;
    protected boolean jed;
    protected SFAINavMeshGenerator$SFAINavMeshType ixq;
    protected SFAINavMeshGenerator$MeshCreationPhases jee = SFAINavMeshGenerator$MeshCreationPhases.WAITING_START;
    protected SFVector3 Position;
    protected float Radius;
    protected int jef = 0;
    protected float jeg;
    protected int jeh;
    protected int jei;
    protected int jej;
    protected float jek;
    protected int jel;
    protected float jem;
    protected int jen;
    protected int jeo;

    public static SFAINavMeshGenerator aaa(SFVector3 sFVector3, float f, SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType, String string) {
        return new bfy(sFVector3, f, sFAINavMeshGenerator$SFAINavMeshType, string);
    }

    public static SFAINavMeshGenerator aab(SFVector3 sFVector3, float f, SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType, String string) {
        return new bgc(sFVector3, f, sFAINavMeshGenerator$SFAINavMeshType, string);
    }

    public static SFAINavMeshGenerator aaa(SFVector3 sFVector3, SFVector3 sFVector32, float f, SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType, String string) {
        return new bgb(sFVector3, sFVector32, f, sFAINavMeshGenerator$SFAINavMeshType, string);
    }

    @Override
    public void cleanUp() {
        this.jeb = null;
        this.jdz = null;
        if (this.jed) {
            // empty if block
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TickCount - this.jen < 2) {
            return;
        }
        this.jen = sFGameTime.TickCount;
        switch (this.jee.ordinal()) {
            case 11: {
                break;
            }
            case 7: {
                this.dmv();
                break;
            }
            case 9: {
                this.dnj();
                break;
            }
            case 0: {
                this.dna();
                break;
            }
            case 8: {
                this.dnh();
                this.dmy();
                break;
            }
            case 3: {
                this.dnd();
                this.dmy();
                break;
            }
            case 2: {
                this.dnc();
                break;
            }
            case 4: {
                this.dne();
                this.dmy();
                break;
            }
            case 5: {
                this.dnf();
                this.dmy();
                break;
            }
            case 6: {
                this.dng();
                break;
            }
            case 10: {
                break;
            }
            case 1: {
                this.dnb();
                break;
            }
        }
    }

    @Override
    public void receiveAIResponse(SFAIResponseBase sFAIResponseBase) {
        if (sFAIResponseBase instanceof abv) {
            abv abv2 = (abv)sFAIResponseBase;
            this.jed = abv2.agf;
            if (!this.jed) {
                SFAIConstants.jaj.bro(this.jec + "Creation Unsuccessful for " + this.FileName);
                File file = new File(SFDarkfallConfig.bprh + "pathgraphs/" + this.FileName);
                if (file.exists()) {
                    file.delete();
                }
            }
            this.dmz();
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.kph() != 0) {
            SFAIConstants.jaj.bro(this.jec + "Response is not OK: " + String.valueOf(sFResponseBase));
            return;
        }
        switch (sFResponseBase.roa()) {
            case 4873: {
                this.aab((mrm)sFResponseBase);
                this.dmy();
                break;
            }
            default: {
                SFAIConstants.jaj.brs(this.jec + "Don't know what to do with this response: " + String.valueOf(sFResponseBase));
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void aac(SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType) {
        this.ixq = sFAINavMeshGenerator$SFAINavMeshType;
        switch (this.ixq.ordinal()) {
            case 4: {
                this.jdy = 2.2f;
                this.jeg = 0.3f;
                this.jek = 1.7f;
                break;
            }
            case 8: {
                this.jdy = 1.1f;
                this.jeg = 0.3f;
                this.jek = 1.7f;
                break;
            }
            case 1: {
                this.jdy = 3.6f;
                this.jeg = 0.45f;
                this.jek = 1.4f;
                break;
            }
            case 5: {
                this.jdy = 1.8f;
                this.jeg = 0.45f;
                this.jek = 1.4f;
                break;
            }
            case 10: {
                this.jdy = 4.0f;
                this.jeg = 0.45f;
                this.jek = 1.1f;
                break;
            }
            case 12: {
                this.jdy = 2.0f;
                this.jeg = 0.5f;
                this.jek = 1.1f;
                break;
            }
            case 3: {
                this.jdy = 5.2f;
                this.jeg = 0.7f;
                this.jek = 1.4f;
                break;
            }
            case 7: {
                this.jdy = 2.6f;
                this.jeg = 0.7f;
                this.jek = 1.4f;
                break;
            }
            case 11: {
                this.jdy = 5.0f;
                this.jeg = 5.0f;
                this.jek = 1.4f;
                break;
            }
            case 6: {
                this.jdy = 9.0f;
                this.jeg = 1.5f;
                this.jek = 1.4f;
                break;
            }
            case 2: {
                this.jdy = 8.0f;
                this.jeg = 1.0f;
                this.jek = 1.1f;
                break;
            }
            case 0: {
                this.jdy = 1000.0f;
                this.jeg = 5.0f;
                this.jek = 1.4f;
                break;
            }
            case 9: {
                this.jdy = 36.0f;
                this.jeg = 5.0f;
                this.jek = 1.4f;
                break;
            }
            default: {
                throw new bce("Wrong NavMesh Type: " + String.valueOf((Object)this.ixq));
            }
        }
    }

    public void dmx() {
        this.jeb = new bfz[this.jeo][];
        this.ack();
        this.dmz();
        this.setActive(true);
    }

    private void dmy() {
    }

    protected void dmz() {
        switch (this.jee.ordinal()) {
            case 11: {
                this.jee = SFAINavMeshGenerator$MeshCreationPhases.FINDING_HITPOINTS;
                break;
            }
            case 7: {
                this.jee = SFAINavMeshGenerator$MeshCreationPhases.MERGING_HITPOINTS;
                break;
            }
            case 9: {
                this.jee = SFAINavMeshGenerator$MeshCreationPhases.CHECKING_HEADROOM;
                break;
            }
            case 0: {
                this.jee = SFAINavMeshGenerator$MeshCreationPhases.FINDING_NEIGHBOURS;
                break;
            }
            case 8: {
                this.jee = SFAINavMeshGenerator$MeshCreationPhases.CONNECTING_HITS;
                break;
            }
            case 3: {
                this.jee = this.dmw();
                break;
            }
            case 2: {
                this.jee = SFAINavMeshGenerator$MeshCreationPhases.CREATING_HEIGHTMAP_FILE;
                break;
            }
            case 4: {
                this.jee = SFAINavMeshGenerator$MeshCreationPhases.CREATING_RAW_GRID;
                break;
            }
            case 5: {
                this.jee = SFAINavMeshGenerator$MeshCreationPhases.WAITING_NAVMESH_GENERATION;
                break;
            }
            case 6: {
                this.jee = SFAINavMeshGenerator$MeshCreationPhases.CLEANING;
                break;
            }
            case 10: {
                this.jee = SFAINavMeshGenerator$MeshCreationPhases.CLEANING;
                break;
            }
            case 1: {
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    protected String aan(String string, String string2) {
        if (string.startsWith(string2)) {
            return string;
        }
        return string2 + string;
    }

    protected void dna() {
        for (int i = 0; i < this.jeb.length; ++i) {
            ArrayList<bfz> arrayList;
            block26: {
                bfz bfz2;
                block23: {
                    float f;
                    bfz bfz32;
                    bfz[] bfzArray = this.jeb[i];
                    if (bfzArray == null) continue;
                    arrayList = new ArrayList<bfz>(bfzArray.length);
                    Collections.addAll(arrayList, bfzArray);
                    if (arrayList.size() > 1) {
                        Collections.sort(arrayList);
                    }
                    bfz2 = (bfz)arrayList.get(0);
                    if (this.ixq == SFAINavMeshGenerator$SFAINavMeshType.WATER_FLOATER) break block23;
                    block9: for (bfz bfz32 : arrayList) {
                        block25: {
                            float f2;
                            block24: {
                                f = bfz32.dnn();
                                if (bfz32.dnp()) {
                                    bfz32.ahj(true);
                                    bfz2 = bfz32;
                                    continue;
                                }
                                if (bfz32.dnq()) {
                                    bfz2 = bfz32;
                                    switch (this.ixq.ordinal()) {
                                        case 9: {
                                            this.iqn = this.iqn > f ? f : this.iqn;
                                            break;
                                        }
                                        case 0: {
                                            continue block9;
                                        }
                                    }
                                    bfz32.ahj(true);
                                    continue;
                                }
                                if (bfz2.equals(bfz32)) continue;
                                if (bfz2.dnp()) {
                                    bfz32.ahj(true);
                                    bfz2 = bfz32;
                                    continue;
                                }
                                f2 = bfz2.dnm() - f;
                                assert (f2 >= 0.0f);
                                if (!bfz2.dnq()) break block24;
                                switch (this.ixq.ordinal()) {
                                    case 9: 
                                    case 10: {
                                        if (f2 < this.jdy * 0.35f) {
                                            bfz32.ahj(true);
                                            break;
                                        }
                                        break block25;
                                    }
                                    case 0: 
                                    case 12: {
                                        bfz32.ahj(true);
                                        break;
                                    }
                                    default: {
                                        if (f2 >= this.jdy * 0.35f) {
                                            bfz32.ahj(true);
                                            break;
                                        }
                                        break block25;
                                    }
                                }
                                break block25;
                            }
                            if (f2 <= this.jdy) {
                                bfz32.ahj(true);
                            }
                        }
                        bfz2 = bfz32;
                    }
                    Iterator iterator = arrayList.iterator();
                    while (iterator.hasNext()) {
                        bfz32 = (bfz)iterator.next();
                        if (!bfz32.dnr()) continue;
                        iterator.remove();
                    }
                    if (arrayList.size() > 0) {
                        bfz2 = (bfz)arrayList.get(0);
                        iterator = arrayList.iterator();
                        while (iterator.hasNext()) {
                            bfz32 = (bfz)iterator.next();
                            if (bfz2.equals(bfz32)) continue;
                            f = bfz2.dnn() - bfz32.dnn();
                            if (f <= this.jdy) {
                                iterator.remove();
                            }
                            bfz2 = bfz32;
                        }
                    }
                    break block26;
                }
                arrayList = new ArrayList(0);
                if (bfz2.dnq()) {
                    arrayList.add(bfz2);
                }
            }
            this.jeb[i] = null;
            if (arrayList.size() <= 0) continue;
            this.jeb[i] = arrayList.toArray(new bfz[arrayList.size()]);
        }
        this.dnk();
        this.dmz();
    }

    protected void dnb() {
        this.selfDestruct();
    }

    protected void dnc() {
        this.jdz = new float[this.jeo];
        Arrays.fill(this.jdz, -3.4028235E38f);
        this.jea = Float.MAX_VALUE;
        this.irw = -3.4028235E38f;
        for (int i = this.jej - 1; i >= 0; --i) {
            for (int j = 0; j < this.jej; ++j) {
                int n;
                int n2 = j + this.jej * i;
                if (this.jeb[n2] == null) continue;
                int n3 = -1;
                for (n3 = 0; n3 < this.jeb[n2].length && !this.jeb[n2][n3].dno(); ++n3) {
                    n = j + this.jej * (i + 1);
                    int n4 = j - 1 + this.jej * (i + 1);
                    int n5 = j - 1 + this.jej * i;
                    boolean bl = false;
                    if (i < this.jej - 1 && this.jeb[n] != null) {
                        for (bfz bfz2 : this.jeb[n]) {
                            if (!bfz2.dno() || bfz2.asx(0) != n3) continue;
                            bl = true;
                            break;
                        }
                    }
                    if (bl) break;
                    if (i < this.jej - 1 && j > 0 && this.jeb[n4] != null) {
                        for (bfz bfz2 : this.jeb[n4]) {
                            if (!bfz2.dno() || bfz2.asx(1) != n3) continue;
                            bl = true;
                            break;
                        }
                    }
                    if (bl) break;
                    if (j > 0 && this.jeb[n5] != null) {
                        for (bfz bfz2 : this.jeb[n5]) {
                            if (!bfz2.dno() || bfz2.asx(2) != n3) continue;
                            bl = true;
                            break;
                        }
                    }
                    if (bl) break;
                }
                if (n3 >= this.jeb[n2].length) continue;
                for (n = this.jeb[n2].length - 1; n > n3; --n) {
                    this.jeb[n2][n].dnl();
                }
                this.jdz[n2] = Math.max(this.jdz[n2], this.jeb[n2][n3].jey);
                if (Float.compare(this.jdz[n2], -3.4028235E38f) == 0) continue;
                this.jea = Math.min(this.jea, this.jdz[n2]);
                this.irw = Math.max(this.irw, this.jdz[n2]);
            }
        }
        this.dmz();
    }

    protected void dnd() {
        nhz nhz2 = this.dni();
        if (nhz2 == null) {
            SFAIConstants.jaj.bro(this.jec + "SOMETHING WENT TERRIBLY WRONG! OHMYGODZZZZZZ");
            this.jee = SFAINavMeshGenerator$MeshCreationPhases.CLEANING;
            return;
        }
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

    protected int aaa(nhz nhz2) {
        PriorityQueue<nhz> priorityQueue = new PriorityQueue<nhz>();
        priorityQueue.add(nhz2);
        ((bfz)nhz2.bszw).ahj(true);
        int n = 0;
        while (!priorityQueue.isEmpty()) {
            int n2;
            nhz nhz3 = (nhz)priorityQueue.poll();
            int n3 = (Integer)nhz3.bszv;
            bfz bfz2 = (bfz)nhz3.bszw;
            if (!bfz2.dno()) continue;
            for (int i = 0; i < 3; ++i) {
                bfz bfz3;
                byte by;
                if (i != 1 || (by = bfz2.asx(i)) < 0) continue;
                n2 = -1;
                switch (i) {
                    case 0: {
                        n2 = n3 - this.jej;
                        break;
                    }
                    case 1: {
                        n2 = n3 - this.jej + 1;
                        break;
                    }
                    case 2: {
                        n2 = n3 + 1;
                    }
                }
                if (n2 < 0 || n2 >= this.jeo || this.jeb[n2] == null || this.jeb[n2].length <= by || !(bfz3 = this.jeb[n2][by]).dno() || bfz3.dnr()) continue;
                bfz3.ahj(true);
                ++n;
                priorityQueue.add(new nhz(n2, bfz3));
            }
            bfz[] bfzArray = this.jeb[n3];
            int[] nArray = new int[]{n3 + this.jej, n3 + this.jej - 1, n3 - 1};
            block7: for (n2 = 0; n2 < nArray.length; ++n2) {
                bfz[] bfzArray2;
                int n4;
                if (n2 == 1 || (n4 = nArray[n2]) < 0 || n4 >= this.jeo || (bfzArray2 = this.jeb[n4]) == null) continue;
                for (bfz bfz4 : bfzArray2) {
                    byte by;
                    if (!bfz4.dno() || !bfz2.equals(bfzArray[by = bfz4.asx(n2)])) continue;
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

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    protected void dne() {
        if (this.jdz == null) {
            return;
        }
        FileOutputStream fileOutputStream = null;
        FilterOutputStream filterOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(SFDarkfallConfig.bprh + "pathgraphs/" + this.FileName + "_hmp");
            filterOutputStream = new DataOutputStream(fileOutputStream);
            ((DataOutputStream)filterOutputStream).writeInt(this.jdv);
            ((DataOutputStream)filterOutputStream).writeInt(this.jdw);
            ((DataOutputStream)filterOutputStream).writeInt(this.jeo);
            ((DataOutputStream)filterOutputStream).writeInt(this.jej);
            ((DataOutputStream)filterOutputStream).writeInt(Float.floatToIntBits(this.jeg));
            ((DataOutputStream)filterOutputStream).writeInt(Float.floatToIntBits(this.iqn));
            ((DataOutputStream)filterOutputStream).writeInt(Float.floatToIntBits(this.jea));
            ((DataOutputStream)filterOutputStream).writeInt(Float.floatToIntBits(this.irw));
            float f = this.irw - this.jea;
            ByteBuffer byteBuffer = ByteBuffer.allocate(this.jdz.length * 2);
            for (float f2 : this.jdz) {
                if (Float.compare(f2, -3.4028235E38f) == 0) {
                    byteBuffer.putShort((short)Short.MIN_VALUE);
                    continue;
                }
                byteBuffer.putShort((short)((f2 - this.jea) * (65534.0f / f) - 32767.0f));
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
        this.jdz = null;
        this.dmz();
    }

    protected void dnf() {
        niw niw2 = new niw();
        niw2.btoh = this.jdv;
        niw2.btoi = this.jdw;
        niw2.ezm = this.jej;
        niw2.btoj = this.Position.x;
        niw2.btok = this.Position.y;
        niw2.btol = this.Position.z;
        niw2.btom = this.jel;
        if (this.jdx != null) {
            niw2.bton = this.jdx.x;
            niw2.btoo = this.jdx.y;
            niw2.btop = this.jdx.z;
        }
        niw2.ikk = this.jeg;
        int n = 0;
        bfz[][] bfzArray = this.jeb;
        int n2 = bfzArray.length;
        for (int i = 0; i < n2; ++i) {
            bfz[] bfzArray2 = bfzArray[i];
            if (bfzArray2 == null) continue;
            n += bfzArray2.length;
        }
        niw2.btor = new float[n];
        niw2.btos = new int[n * 3];
        niw2.btoq = new int[this.jeo];
        n = 0;
        for (int i = 0; i < this.jeb.length; ++i) {
            bfz[] bfzArray3 = this.jeb[i];
            if (bfzArray3 == null) {
                niw2.btoq[i] = 0;
                continue;
            }
            niw2.btoq[i] = bfzArray3.length;
            for (bfz bfz2 : bfzArray3) {
                niw2.btor[n] = bfz2.dnn();
                if (bfz2.dno()) {
                    byte by = bfz2.asx(0);
                    byte by2 = bfz2.asx(1);
                    byte by3 = bfz2.asx(2);
                    assert (by >= 0 && by2 >= 0 && by3 >= 0);
                    niw2.btos[3 * n + 0] = by;
                    niw2.btos[3 * n + 1] = by2;
                    niw2.btos[3 * n + 2] = by3;
                } else {
                    niw2.btos[3 * n + 0] = -1;
                    niw2.btos[3 * n + 1] = -1;
                    niw2.btos[3 * n + 2] = -1;
                }
                ++n;
                bfz2 = null;
            }
            bfzArray3 = null;
        }
        abk abk2 = (abk)this.MessageDelegator.cfs(2);
        abk2.FileName = this.FileName;
        abk2.afe = niw2;
        abk2.afd = true;
        abk2.afs = this.GUID;
        this.MessageDelegator.aaa(abk2);
        for (n2 = 0; n2 < this.jeb.length; ++n2) {
            this.jeb[n2] = null;
        }
        this.jeb = null;
        this.dmz();
    }

    protected void dng() {
        if (this.jdz != null) {
            for (int i = 0; i < this.jdz.length; ++i) {
                float f = this.jdz[i];
                if (f == Float.MAX_VALUE || f == Float.MIN_VALUE) continue;
                float[] fArray = this.asw(i);
                this.aad(new SFVector3(fArray[0], f, fArray[1]), 1.0f);
            }
        } else {
            int n = -1;
            int n2 = this.jej / 2;
            for (int i = 0; i < this.jej; ++i) {
                for (int j = 0; j < this.jej; ++j) {
                    bfz[] bfzArray;
                    if ((bfzArray = this.jeb[++n]) == null || j <= n2 - 50 || j >= n2 + 50 || i <= n2 - 50 || i >= n2 + 50) continue;
                    for (bfz bfz2 : bfzArray) {
                        float[] fArray;
                        assert (bfz2 != null);
                        if (!bfz2.dno()) continue;
                        float[] fArray2 = this.asw(n);
                        SFVector3 sFVector3 = new SFVector3(fArray2[0], bfz2.dnn(), fArray2[1]);
                        int n3 = n - this.jej;
                        int n4 = n - this.jej + 1;
                        int n5 = n + 1;
                        float[] fArray3 = n3 >= 0 && n3 < this.jeo ? this.asw(n3) : null;
                        float[] fArray4 = n4 >= 0 && n4 < this.jeo ? this.asw(n4) : null;
                        float[] fArray5 = fArray = n5 >= 0 && n5 < this.jeo ? this.asw(n5) : null;
                        if (fArray3 == null || fArray4 == null || fArray == null) continue;
                        bfz bfz3 = this.jeb[n3][bfz2.asx(0)];
                        bfz bfz4 = this.jeb[n4][bfz2.asx(1)];
                        bfz bfz5 = this.jeb[n5][bfz2.asx(2)];
                        this.aag(sFVector3, new SFVector3(fArray3[0], bfz3.dnn(), fArray3[1]));
                        this.aag(sFVector3, new SFVector3(fArray4[0], bfz4.dnn(), fArray4[1]));
                        this.aag(sFVector3, new SFVector3(fArray[0], bfz5.dnn(), fArray[1]));
                    }
                }
            }
        }
        this.dmz();
    }

    protected abstract void dmv();

    protected void dnh() {
        for (int i = 0; i < this.jeb.length; ++i) {
            int[] nArray;
            bfz[] bfzArray = this.jeb[i];
            if (bfzArray == null) continue;
            if ((i + 1) % this.jej == 0) {
                int[] nArray2 = new int[1];
                nArray = nArray2;
                nArray2[0] = i - this.jej;
            } else {
                int[] nArray3 = new int[3];
                nArray3[0] = i - this.jej;
                nArray3[1] = i - this.jej + 1;
                nArray = nArray3;
                nArray3[2] = i + 1;
            }
            int[] nArray4 = nArray;
            for (bfz bfz2 : bfzArray) {
                for (int j = 0; j < nArray4.length; ++j) {
                    bfz[] bfzArray2;
                    int n = nArray4[j];
                    if (n < 0 || n >= this.jeo || (bfzArray2 = this.jeb[n]) == null) continue;
                    for (byte by = 0; by < bfzArray2.length; by = (byte)(by + 1)) {
                        bfz bfz3 = bfzArray2[by];
                        float f = Math.abs(bfz2.dnn() - bfz3.dnn()) / this.jeg;
                        if (f > this.jek) continue;
                        bfz2.aaa(j, by);
                    }
                }
            }
        }
        this.dmz();
    }

    protected int aaj(float f, float f2) {
        int n = Math.round((f - (float)this.jdv) / this.jeg);
        int n2 = Math.round((f2 - (float)this.jdw) / this.jeg);
        n = n >= 0 ? n : 0;
        n2 = n2 >= 0 ? n2 : 0;
        return this.jej * n2 + n;
    }

    protected float[] asw(int n) {
        if (n < 0 || n >= this.jeo) {
            return null;
        }
        int n2 = n % this.jej;
        int n3 = n / this.jej;
        return new float[]{(float)this.jdv + (float)n2 * this.jeg, (float)this.jdw + (float)n3 * this.jeg};
    }

    protected nhz dni() {
        int n = this.aaj(this.Position.x, this.Position.z);
        bfz[] bfzArray = this.jeb[n];
        float f = Float.MAX_VALUE;
        int n2 = -1;
        if (bfzArray != null && bfzArray.length != 0) {
            for (int i = 0; i < bfzArray.length; ++i) {
                float f2;
                bfz bfz2 = bfzArray[i];
                if (!bfz2.dno() || !((f2 = Math.abs(bfz2.dnn() - this.Position.y)) < f)) continue;
                f = f2;
                n2 = i;
            }
            if (n2 >= 0) {
                float[] fArray = this.asw(n);
                this.Position.x = fArray[0];
                this.Position.y = bfzArray[n2].dnn();
                this.Position.z = fArray[1];
                return new nhz(n, bfzArray[n2]);
            }
        }
        return null;
    }

    protected void aab(mrm mrm2) {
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

    protected void ack() {
    }

    protected void dnj() {
        for (int i = 0; i < this.jeb.length; ++i) {
            bfz bfz2;
            bfz[] bfzArray = this.jeb[i];
            if (bfzArray == null || bfzArray.length == 0) continue;
            ArrayList arrayList = ner.rzj();
            Collections.addAll(arrayList, bfzArray);
            Collections.sort(arrayList);
            bfz bfz3 = (bfz)arrayList.get(0);
            boolean bl = false;
            for (int j = 1; j < arrayList.size(); ++j) {
                bfz2 = (bfz)arrayList.get(j);
                if (bfz2.dnq() || bfz3.dnq()) {
                    bfz3 = bfz2;
                    continue;
                }
                if (bfz2.dnn() >= bfz3.dnm()) {
                    bfz2.aff(bfz3.dnn());
                    if (bfz2.dnm() <= bfz3.dnm()) {
                        bfz3.afe(bfz2.dnm());
                    } else {
                        bfz2.afe(bfz3.dnm());
                    }
                    bfz2.ahj(true);
                    bl = true;
                }
                bfz3 = bfz2;
            }
            if (!bl) continue;
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                bfz2 = (bfz)iterator.next();
                if (!bfz2.dnr()) continue;
                iterator.remove();
            }
            this.jeb[i] = arrayList.toArray(new bfz[arrayList.size()]);
        }
        this.dnk();
        this.dmz();
    }

    protected abstract SFAINavMeshGenerator$MeshCreationPhases dmw();

    protected abstract boolean aac(float var1, float var2, float var3);

    protected void dnk() {
        for (bfz[] bfzArray : this.jeb) {
            if (bfzArray == null) continue;
            for (bfz bfz2 : bfzArray) {
                bfz2.ahj(false);
            }
        }
    }

    protected void acm(SFVector3 sFVector3) {
        float f = (float)this.jdv + this.jem * (float)this.jdq;
        float f2 = sFVector3.y - this.Radius;
        float f3 = (float)this.jdw + this.jem * (float)this.jdr;
        float f4 = (float)this.jdv + this.jem * (float)(this.jdq + 1);
        float f5 = sFVector3.y + this.Radius;
        float f6 = (float)this.jdw + this.jem * (float)(this.jdr + 1);
        nem nem2 = new nem();
        nem2.bopt = new SFVector3(f, f2, f3);
        nem2.bopu = new SFVector3(f4, f5, f6);
        mho mho2 = (mho)this.MessageDelegator.aae(2827);
        mho2.blu(this.GUID);
        mho2.bkro = nem2;
        mho2.bkrp = new ngl(this.jds, this.jdt * 3, this.jdu);
        this.MessageDelegator.aaa(mho2);
    }

    void aag(SFVector3 sFVector3, SFVector3 sFVector32) {
        miw miw2 = (miw)this.MessageDelegator.aae(1031);
        miw2.avf(false);
        miw2.bjk(false);
        miw2.ayg(false);
        miw2.blu(this.GUID);
        miw2.ahm(this.MessageDelegator.kbu());
        miw2.setLineWidth(0.004f);
        miw2.setConstantSize(false);
        miw2.setGlobalColor(new SFColorRGBA(1.0f, 0.0f, 0.0f));
        miw2.setPosition(sFVector3);
        miw2.setRotation(new nir());
        miw2.setTextureName("");
        miw2.setHasTexture(false);
        miw2.setTransformPoints(true);
        SFVector3 sFVector33 = new SFVector3(sFVector32);
        sFVector33.subtract(sFVector3);
        SFVector3 sFVector34 = new SFVector3();
        sFVector34.normalize();
        SFVector3[] sFVector3Array = new SFVector3[]{sFVector34, sFVector33};
        miw2.aak(sFVector3Array);
        miw2.dqi(1);
        this.MessageDelegator.aaa(miw2);
    }

    void aad(SFVector3 sFVector3, float f) {
        mji mji2 = (mji)this.MessageDelegator.aae(1033);
        mji2.blu(this.GUID);
        mji2.bjk(false);
        mji2.avf(false);
        mji2.ayg(false);
        mji2.cvr(1);
        mji2.ahm(this.MessageDelegator.kbu());
        mji2.setRadius(f);
        mji2.cfa(5);
        mji2.cez(5);
        mji2.setPosition(sFVector3);
        mji2.setRotation(new SFVector3());
        this.MessageDelegator.aaa(mji2);
    }

    static {
        int[] nArray;
        jdm = ner.rzl();
        for (int n : nArray = new int[]{SFResourceConstants.unk, SFResourceConstants.uxx, SFResourceConstants.utp, SFResourceConstants.vdh, SFResourceConstants.vel, SFResourceConstants.vgh, SFResourceConstants.vgc, SFResourceConstants.urw, SFResourceConstants.ulh}) {
            List list = SFGamelogicInfo.sby().aaa(SFGamelogicInfo.sby().dxj(n), true);
            if (list == null || list.isEmpty()) {
                jdm.add(n);
                continue;
            }
            for (ngx ngx2 : list) {
                jdm.add(ngx2.getType());
            }
        }
    }
}

