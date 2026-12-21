// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.fortresssystem.SFFortressSystemType;
import spenefett.util.SFGUID;

public class au
extends ckm {
    private String bk;
    private String bl;
    private SFGUID bm;
    private SFFortressSystemType bn = SFFortressSystemType.NO_TYPE;
    private List bo = kvs.cgy();

    public final boolean S() {
        for (gyu gyu2 : this.bo) {
            if (!gyu2.bmc()) continue;
            return true;
        }
        return false;
    }

    public final gyu T() {
        for (gyu gyu2 : this.bo) {
            if (!gyu2.bmc()) continue;
            return gyu2;
        }
        return null;
    }

    public final boolean U() {
        for (gyu gyu2 : this.bo) {
            if (!gyu2.bmd()) continue;
            return true;
        }
        return false;
    }

    public final boolean V() {
        for (gyu gyu2 : this.bo) {
            if (!gyu2.bme()) continue;
            return true;
        }
        return false;
    }

    public final List W() {
        ArrayList arrayList = kvs.cgy();
        for (gyu gyu2 : this.bo) {
            if (!gyu2.bme()) continue;
            arrayList.add(gyu2);
        }
        return arrayList;
    }

    public final String X() {
        return this.bk;
    }

    public final void i(String string) {
        this.bk = string;
    }

    public final String Y() {
        return this.bl;
    }

    public final void j(String string) {
        this.bl = string;
    }

    public final SFGUID Z() {
        return this.bm;
    }

    public final void b(SFGUID sFGUID) {
        this.bm = sFGUID;
    }

    public final SFFortressSystemType aa() {
        return this.bn;
    }

    public final void a(SFFortressSystemType sFFortressSystemType) {
        this.bn = sFFortressSystemType;
    }

    public final List ab() {
        return this.bo;
    }

    public final void a(List list) {
        this.bo = list;
    }

    public final void a(gyu gyu2) {
        this.bo.add(gyu2);
    }
}

