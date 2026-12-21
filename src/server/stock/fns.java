// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class fns {
    public static int gjF = 32;
    private int gjG;
    private SFVector2[] gjH;
    private SFVector3[] gjI = new SFVector3[gjF];
    SFAIInternalMessage$SFAIInternalMessageTypes gjJ;

    public SFVector2 aRr() {
        if (this.aRs()) {
            return null;
        }
        return this.gjH[this.gjG];
    }

    public boolean aRs() {
        if (!this.px()) {
            return true;
        }
        return this.gjH.length <= this.gjG;
    }

    public boolean isPending() {
        return this.gjJ == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_PENDING;
    }

    public boolean px() {
        return this.gjJ == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY;
    }

    public List gi(float f2) {
        if (!this.px()) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        int n2 = this.gjH.length;
        arrayList.add(0, this.gjH[n2 - 1]);
        for (int i2 = n2 - 2; i2 >= 0; --i2) {
            if (!(this.gjH[i2].distanceLength((SFVector2)arrayList.get(0)) > f2)) continue;
            arrayList.add(0, this.gjH[i2]);
        }
        return arrayList;
    }

    public void next() {
        if (this.aRs()) {
            return;
        }
        ++this.gjG;
    }

    public boolean aRt() {
        if (this.gjJ == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_CONNECTION) {
            return true;
        }
        if (this.gjJ == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_DESTINATION) {
            return true;
        }
        if (this.gjJ == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_SOURCE) {
            return true;
        }
        return this.gjJ == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH;
    }

    public boolean aRu() {
        return this.gjJ == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_CONNECTION;
    }

    public boolean aRv() {
        return this.gjJ == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_DESTINATION;
    }

    public boolean aRw() {
        return this.gjJ == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH;
    }

    public boolean aRx() {
        return this.gjJ == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_SOURCE;
    }

    public boolean j(SFVector3 sFVector3, SFVector3 sFVector32) {
        int n2;
        if (sFVector3 == null) {
            return false;
        }
        if (sFVector32 == null) {
            return false;
        }
        for (n2 = 0; n2 < this.gjI.length; ++n2) {
            if (this.gjI[n2] != null) continue;
            this.gjI[n2] = sFVector3.createCopy();
            return true;
        }
        float f2 = SFVector3.distance(sFVector3, sFVector32);
        int n3 = -1;
        float f3 = 0.0f;
        for (n2 = 0; n2 < this.gjI.length; ++n2) {
            float f4;
            if (this.gjI[n2] == null || !((f4 = SFVector3.distance(sFVector32, this.gjI[n2])) >= f3)) continue;
            f3 = f4;
            n3 = n2;
        }
        if (n3 < 0) {
            return false;
        }
        if (f3 >= f2) {
            this.gjI[n3] = sFVector3.createCopy();
        }
        return true;
    }

    public SFVector3[] aRy() {
        return this.gjI;
    }

    public int aRz() {
        return this.gjI.length;
    }

    public String aRA() {
        if (this.gjJ != SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY) {
            return "N/A";
        }
        return "[" + this.gjG + "/" + this.gjH.length + "]";
    }

    public void b(SFAIInternalMessage$SFAIInternalMessageTypes sFAIInternalMessage$SFAIInternalMessageTypes, SFVector2[] sFVector2Array) {
        this.gjJ = sFAIInternalMessage$SFAIInternalMessageTypes;
        if (this.gjJ == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY && (sFVector2Array == null || sFVector2Array.length == 0)) {
            this.gjJ = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_CONNECTION;
        }
        this.gjH = sFVector2Array;
        this.gjG = 0;
    }

    public void terminate() {
        this.gjH = null;
        this.gjI = null;
    }
}

