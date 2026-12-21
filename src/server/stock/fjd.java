// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class fjd {
    public final ak geX;
    public final String cV;
    public bcs aK;
    public gnq geY;
    cud geZ;
    private Map gcb = kvs.cgJ();
    private final hcz gfa = new idc(this);

    public fjd(ak ak2, String string) {
        this.geX = ak2;
        this.cV = string;
    }

    public egc aQl() {
        SFPoint sFPoint = new SFPoint(200, 100);
        egc egc2 = new egc(this.aK, this.cV, sFPoint, new SFSize(400, 585), this.aK.byE, new kfn(new fsj(this.cV + " item list")), new coz(this.gfa), new pi(true), new kwl(this.geY.alS()));
        SFSize sFSize = egc2.getSize().i(egc2.aBW().ggb.iWk.Tl.bIy());
        this.geZ = new cud(this.aK, null, SFPoint.ZERO, sFSize, this.aK.kES);
        egc2.y(this.geZ);
        return egc2;
    }

    public void aQm() {
        if (amh.aHw == null) {
            assert (false);
            return;
        }
        this.aK = amh.aHw.cM();
        this.geY = new gnq(this);
        this.geY.aGS();
        for (Integer n2 : this.gcb.keySet()) {
            this.geZ.a(this.tB(n2), (dij[])this.gcb.get(n2));
        }
    }

    private final String tB(int n2) {
        switch (n2) {
            case 1: {
                return "Backpack";
            }
            case 2: {
                return "Bank";
            }
            case 5: {
                return "Clan Bank";
            }
            case 3: {
                return "House Bank";
            }
            case 4: {
                return "House Vendor";
            }
        }
        return "" + n2;
    }

    public void a(cbz cbz2) {
        dij[] dijArray = this.e(cbz2.dwZ);
        this.gcb.put(cbz2.dxa, dijArray);
        if (this.geZ != null) {
            this.geZ.a(this.tB(cbz2.dxa), dijArray);
        }
    }

    private dij[] e(dij[] dijArray) {
        TreeMap treeMap = kvs.cgJ();
        for (dij dij2 : dijArray) {
            String string = hsj.bvJ().getName(dij2.ResourceType);
            dij dij3 = (dij)treeMap.get(string);
            if (dij3 == null) {
                dij3 = new dij();
                treeMap.put(string, dij3);
                dij3.jW = dij2.jW;
                dij3.ResourceType = dij2.ResourceType;
                continue;
            }
            dij3.jW += dij2.jW;
        }
        return treeMap.values().toArray(new dij[treeMap.size()]);
    }
}

