// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.playervillage.SFPlayerVillageType;
import spenefett.util.SFGUID;

public class dpt
extends ckm {
    private String dpj;
    private String ezq;
    private SFGUID ezr;
    private SFPlayerVillageType ezs = SFPlayerVillageType.UNKNOWN_VILLAGE;
    private List ezt = kvs.cgy();

    public boolean asx() {
        for (azv azv2 : this.ezt) {
            if (!azv2.Hj()) continue;
            return true;
        }
        return false;
    }

    public int asy() {
        int n2 = 0;
        for (azv azv2 : this.ezt) {
            if (azv2.Hj()) continue;
            ++n2;
        }
        return n2;
    }

    public azv asz() {
        for (azv azv2 : this.ezt) {
            if (!azv2.Hj()) continue;
            return azv2;
        }
        return null;
    }

    public List asA() {
        ArrayList arrayList = kvs.Il(this.ezt.size());
        for (azv azv2 : this.ezt) {
            if (azv2.Hj()) continue;
            arrayList.add(azv2);
        }
        return arrayList;
    }

    public final String Zv() {
        return this.dpj;
    }

    public final void eN(String string) {
        this.dpj = string;
    }

    public final String asB() {
        return this.ezq;
    }

    public final void gN(String string) {
        this.ezq = string;
    }

    public final SFGUID asC() {
        return this.ezr;
    }

    public final void fD(SFGUID sFGUID) {
        this.ezr = sFGUID;
    }

    public final SFPlayerVillageType asD() {
        return this.ezs;
    }

    public final void a(SFPlayerVillageType sFPlayerVillageType) {
        this.ezs = sFPlayerVillageType;
    }

    public final List asE() {
        return this.ezt;
    }

    public final void X(List list) {
        this.ezt = list;
    }

    public void a(azv azv2) {
        this.ezt.add(azv2);
    }
}

