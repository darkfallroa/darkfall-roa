// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.fortresssystem.SFFortressSystemType;
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.util.SFGUID;

public class bvn
extends SFLevelObject {
    private String nfh;
    private String nfi;
    private SFGUID flu;
    private SFFortressSystemType nfj = SFFortressSystemType.NO_TYPE;
    private List nfk = ner.rzj();

    public final boolean far() {
        for (bvl bvl2 : this.nfk) {
            if (!bvl2.fag()) continue;
            return true;
        }
        return false;
    }

    public final bvl fas() {
        for (bvl bvl2 : this.nfk) {
            if (!bvl2.fag()) continue;
            return bvl2;
        }
        return null;
    }

    public final boolean fat() {
        for (bvl bvl2 : this.nfk) {
            if (!bvl2.fah()) continue;
            return true;
        }
        return false;
    }

    public final boolean fau() {
        for (bvl bvl2 : this.nfk) {
            if (!bvl2.fai()) continue;
            return true;
        }
        return false;
    }

    public final List fav() {
        ArrayList arrayList = ner.rzj();
        for (bvl bvl2 : this.nfk) {
            if (!bvl2.fai()) continue;
            arrayList.add(bvl2);
        }
        return arrayList;
    }

    public final String faw() {
        return this.nfh;
    }

    public final void akx(String string) {
        this.nfh = string;
    }

    public final String fax() {
        return this.nfi;
    }

    public final void aky(String string) {
        this.nfi = string;
    }

    public final SFGUID fay() {
        return this.flu;
    }

    public final void apl(SFGUID sFGUID) {
        this.flu = sFGUID;
    }

    public final SFFortressSystemType faz() {
        return this.nfj;
    }

    public final void aaa(SFFortressSystemType sFFortressSystemType) {
        this.nfj = sFFortressSystemType;
    }

    public final List fba() {
        return this.nfk;
    }

    public final void abx(List list) {
        this.nfk = list;
    }

    public final void aaa(bvl bvl2) {
        this.nfk.add(bvl2);
    }
}

