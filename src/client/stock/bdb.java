// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.ai.internalmessage.SFAIInternalMessage$SFAIInternalMessageTypes;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class bdb {
    public static int imm = 32;
    private int imn;
    private SFVector2[] imo;
    private SFVector3[] imp = new SFVector3[imm];
    SFAIInternalMessage$SFAIInternalMessageTypes imq;

    public SFVector2 cym() {
        if (this.cyn()) {
            return null;
        }
        return this.imo[this.imn];
    }

    public boolean cyn() {
        if (!this.cqx()) {
            return true;
        }
        return this.imo.length <= this.imn;
    }

    public boolean cyo() {
        return this.imq == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_PENDING;
    }

    public boolean cqx() {
        return this.imq == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY;
    }

    public List aeg(float f) {
        if (!this.cqx()) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        int n = this.imo.length;
        arrayList.add(0, this.imo[n - 1]);
        for (int i = n - 2; i >= 0; --i) {
            if (!(this.imo[i].distanceLength((SFVector2)arrayList.get(0)) > f)) continue;
            arrayList.add(0, this.imo[i]);
        }
        return arrayList;
    }

    public void cyp() {
        if (this.cyn()) {
            return;
        }
        ++this.imn;
    }

    public boolean cyq() {
        if (this.imq == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_CONNECTION) {
            return true;
        }
        if (this.imq == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_DESTINATION) {
            return true;
        }
        if (this.imq == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_SOURCE) {
            return true;
        }
        return this.imq == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH;
    }

    public boolean cyr() {
        return this.imq == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_CONNECTION;
    }

    public boolean cys() {
        return this.imq == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_DESTINATION;
    }

    public boolean cyt() {
        return this.imq == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_NAVMESH;
    }

    public boolean cyu() {
        return this.imq == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_SOURCE;
    }

    public boolean aae(SFVector3 sFVector3, SFVector3 sFVector32) {
        int n;
        if (sFVector3 == null) {
            return false;
        }
        if (sFVector32 == null) {
            return false;
        }
        for (n = 0; n < this.imp.length; ++n) {
            if (this.imp[n] != null) continue;
            this.imp[n] = sFVector3.createCopy();
            return true;
        }
        float f = SFVector3.distance(sFVector3, sFVector32);
        int n2 = -1;
        float f2 = 0.0f;
        for (n = 0; n < this.imp.length; ++n) {
            float f3;
            if (this.imp[n] == null || !((f3 = SFVector3.distance(sFVector32, this.imp[n])) >= f2)) continue;
            f2 = f3;
            n2 = n;
        }
        if (n2 < 0) {
            return false;
        }
        if (f2 >= f) {
            this.imp[n2] = sFVector3.createCopy();
        }
        return true;
    }

    public SFVector3[] cyv() {
        return this.imp;
    }

    public int cyw() {
        return this.imp.length;
    }

    public String cyx() {
        if (this.imq != SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY) {
            return "N/A";
        }
        return "[" + this.imn + "/" + this.imo.length + "]";
    }

    public void aab(SFAIInternalMessage$SFAIInternalMessageTypes sFAIInternalMessage$SFAIInternalMessageTypes, SFVector2[] sFVector2Array) {
        this.imq = sFAIInternalMessage$SFAIInternalMessageTypes;
        if (this.imq == SFAIInternalMessage$SFAIInternalMessageTypes.PATH_READY && (sFVector2Array == null || sFVector2Array.length == 0)) {
            this.imq = SFAIInternalMessage$SFAIInternalMessageTypes.PATH_NO_CONNECTION;
        }
        this.imo = sFVector2Array;
        this.imn = 0;
    }

    public void cww() {
        this.imo = null;
        this.imp = null;
    }
}

