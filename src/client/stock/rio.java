// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class rio
extends cgf
implements cgj {
    public static final String cmzz = "SFClientPropManagerClient";
    private static rio cnaa = null;
    private static final double cnab = 0.05;
    private final Map cnac = new HashMap();
    private final List cnad = new ArrayList();
    private final List cnae = new ArrayList();
    private Map cnaf = new HashMap();
    private final Set cnag = new TreeSet();
    private final Map cnah = new IdentityHashMap();
    private static Set cnai = null;
    private static final Map cnaj = new HashMap();

    public static void ckd(String string) {
        if (cnaa != null && string != null) {
            String string2 = string.toLowerCase();
            rio.cnaa.cnag.add(string2);
            cnaa.ckg(string2);
            for (riq riq2 : rio.cnaa.cnah.values()) {
                cnaa.aaa(riq2, string2);
            }
        }
    }

    public static int cke(String string) {
        if (string == null) {
            return -1;
        }
        String string2 = string.toLowerCase();
        if (cnai == null) {
            cnai = rik.wtw();
        }
        if (!cnai.contains(string2)) {
            return -1;
        }
        Integer n = (Integer)cnaj.get(string2);
        if (n == null) {
            n = rik.cka(string2);
            cnaj.put(string2, n);
            nhv.aav(3, cmzz, "levelSensorId() " + string2 + " streams in as level " + n);
        }
        return n;
    }

    public static void ckf(String string) {
        if (cnaa != null && string != null) {
            String string2 = string.toLowerCase();
            rio.cnaa.cnag.remove(string2);
            cnaa.ckh(string2);
            for (riq riq2 : rio.cnaa.cnah.values()) {
                cnaa.aab(riq2, string2);
            }
        }
    }

    public static void aaa(Object object, Set set2, String string, SFVector3 sFVector3, float f) {
        if (cnaa == null || object == null || set2 == null || set2.isEmpty() || string == null || string.isEmpty() || sFVector3 == null) {
            nhv.aav(4, cmzz, "showOverlay() nothing to show: manager " + (cnaa != null) + ", props " + String.valueOf(set2) + ", suffix '" + string + "', centre " + String.valueOf(sFVector3));
            return;
        }
        rio.afb(object);
        riq riq2 = new riq();
        riq2.cnas = new TreeSet();
        for (String string2 : set2) {
            riq2.cnas.add(rik.ckb(string2));
        }
        riq2.cnat = string;
        riq2.cnau = new SFVector3(sFVector3);
        riq2.Radius = f;
        rio.cnaa.cnah.put(object, riq2);
        for (String string2 : rio.cnaa.cnag) {
            cnaa.aaa(riq2, string2);
        }
        nhv.aav(3, cmzz, "showOverlay() " + string + " on " + riq2.cnav.size() + " placement(s) of " + riq2.cnas.size() + " prop(s) within " + f + " m of " + String.valueOf(sFVector3) + ", " + rio.cnaa.cnag.size() + " tile(s) loaded");
    }

    public static void afb(Object object) {
        if (cnaa == null || object == null) {
            return;
        }
        riq riq2 = (riq)rio.cnaa.cnah.remove(object);
        if (riq2 == null) {
            return;
        }
        cnaa.aab(riq2, null);
    }

    @Override
    public void initialize() {
        super.initialize();
        cnaa = this;
        int n = 0;
        for (rim rim2 : rik.wtx()) {
            String string = rim2.Tile.toLowerCase();
            ArrayList<rim> arrayList = (ArrayList<rim>)this.cnac.get(string);
            if (arrayList == null) {
                arrayList = new ArrayList<rim>();
                this.cnac.put(string, arrayList);
            }
            arrayList.add(rim2);
            ++n;
        }
        this.cnaf = rik.wtv();
        nhv.aav(3, cmzz, "initialize() " + n + " client-only piece(s) on " + this.cnac.size() + " tile(s), " + this.cnaf.size() + " prop(s) with a light");
    }

    @Override
    public void cleanUp() {
        if (cnaa == this) {
            cnaa = null;
        }
        super.cleanUp();
    }

    private void ckg(String string) {
        List list = (List)this.cnac.get(string);
        if (list == null) {
            return;
        }
        for (rim rim2 : list) {
            Object object2;
            boolean bl = false;
            for (Object object2 : this.cnad) {
                bl |= ((rip)object2).cnak == rim2;
            }
            if (bl) continue;
            SFVector3 sFVector3 = this.amr(rim2.cmzy);
            object2 = new cjm(SFMeshObjectConstants$MeshTypes.GENERIC_MESH);
            ((SFObject)object2).setObjectType(22);
            ((SFObject)object2).setGUID(this.MessageDelegator.kbu());
            ((cjc)object2).amr(rim2.cmzx);
            ((cjc)object2).bea(SFResourceConstants.ulj);
            ((cjc)object2).ado(new SFVector3(rim2.Position.x + sFVector3.x, rim2.Position.y + sFVector3.y, rim2.Position.z + sFVector3.z));
            ((cjc)object2).aag(rim2.Rotation);
            this.MessageDelegator.aaa((SFObject)object2);
            rip rip2 = new rip();
            rip2.cnak = rim2;
            rip2.cnal = object2;
            rip2.cnap = (ril)this.cnaf.get(rik.ckb(rim2.cmzx));
            if (rip2.cnap != null) {
                rip2.cnaq = this.aaa(rip2.cnap, rio.aaa(rip2, ((cjc)object2).gav()), 0.0);
            }
            this.cnad.add(rip2);
        }
        nhv.aav(3, cmzz, "spawnTile() " + string + ": " + list.size() + " piece(s)");
    }

    private void ckh(String string) {
        Iterator iterator = this.cnad.iterator();
        while (iterator.hasNext()) {
            rip rip2 = (rip)iterator.next();
            if (!rip2.cnak.Tile.equalsIgnoreCase(string)) continue;
            this.MessageDelegator.aoi(rip2.cnal.getGUID());
            if (rip2.cnaq != null) {
                this.MessageDelegator.aoi(rip2.cnaq.getGUID());
            }
            iterator.remove();
        }
    }

    private dwh aaa(ril ril2, SFVector3 sFVector3, double d) {
        dwh dwh2 = new dwh();
        dwh2.setObjectType(22);
        dwh2.ams(false);
        dwh2.setGUID(this.MessageDelegator.kbu());
        dwh2.setPosition(sFVector3);
        dwh2.setInnerOn(false);
        dwh2.setOuterOn(true);
        dwh2.setInnerRadius(0.0f);
        dwh2.setOuterRadius(ril2.Radius);
        dwh2.setInnerColor(ril2.Color);
        dwh2.setInnerIntensity(rio.aaa(ril2, d));
        dwh2.setOuterColorNumber(ril2.bkxz);
        this.MessageDelegator.aaa(dwh2);
        return dwh2;
    }

    private static SFVector3 aaa(rip rip2, SFVector3 sFVector3) {
        SFVector3 sFVector32 = rip2.cnak.Rotation != null ? nir.aaa(rip2.cnak.Rotation, rip2.cnap.Offset) : new SFVector3(rip2.cnap.Offset);
        return new SFVector3(sFVector3.x + sFVector32.x, sFVector3.y + sFVector32.y, sFVector3.z + sFVector32.z);
    }

    private static float aaa(ril ril2, double d) {
        if (ril2.cmzv <= 0.0f) {
            return ril2.zrr;
        }
        double d2 = Math.sin(Math.PI * 2 * d / (double)ril2.cmzw);
        return (float)((double)ril2.zrr * (1.0 + (double)ril2.cmzv * d2));
    }

    private static void aab(rip rip2, SFVector3 sFVector3) {
        if (rip2.cnaq == null) {
            return;
        }
        rip2.cnaq.setPosition(rio.aaa(rip2, sFVector3));
        rip2.cnaq.updateObject();
    }

    private void aaa(riq riq2, String string) {
        List list = rik.aaa(string, riq2.cnas, riq2.cnau, riq2.Radius);
        for (rin rin2 : list) {
            cjm cjm2 = new cjm(SFMeshObjectConstants$MeshTypes.GENERIC_MESH);
            cjm2.setObjectType(22);
            cjm2.setGUID(this.MessageDelegator.kbu());
            cjm2.amr(rio.afi(rin2.cmzx, riq2.cnat));
            cjm2.bea(SFResourceConstants.ulj);
            cjm2.ado(new SFVector3(rin2.Position));
            cjm2.aag(rin2.Rotation);
            this.MessageDelegator.aaa(cjm2);
            rir rir2 = new rir();
            rir2.Tile = string;
            rir2.cnal = cjm2;
            riq2.cnav.add(rir2);
        }
    }

    private void aab(riq riq2, String string) {
        Iterator iterator = riq2.cnav.iterator();
        while (iterator.hasNext()) {
            rir rir2 = (rir)iterator.next();
            if (string != null && !rir2.Tile.equalsIgnoreCase(string)) continue;
            this.MessageDelegator.aoi(rir2.cnal.getGUID());
            iterator.remove();
        }
    }

    private static String afi(String string, String string2) {
        int n = string.toLowerCase().endsWith(".xml") ? string.length() - 4 : string.length();
        return string.substring(0, n) + string2 + string.substring(n);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1038: {
                this.aad((gdl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aad(gdl gdl2) {
        if (gdl2.StartPosition == null || gdl2.EndPosition == null) {
            return;
        }
        SFVector3 sFVector3 = new SFVector3(gdl2.EndPosition.x - gdl2.StartPosition.x, gdl2.EndPosition.y - gdl2.StartPosition.y, gdl2.EndPosition.z - gdl2.StartPosition.z);
        this.abb(gdl2.StartPosition, sFVector3);
        double d = this.MessageDelegator.fcs().TotalTime;
        int n = 0;
        for (rip rip2 : this.cnad) {
            if (!rik.aba(rip2.cnak.cmzy, gdl2.StartPosition)) continue;
            SFVector3 sFVector32 = new SFVector3(rip2.cnak.Position.x + sFVector3.x, rip2.cnak.Position.y + sFVector3.y, rip2.cnak.Position.z + sFVector3.z);
            rip2.cnam = rio.aaa(rip2, d);
            rip2.cnan = sFVector32;
            rip2.cnao = d;
            rip2.Duration = Math.max(0.0, gdl2.Duration);
            if (rip2.Duration <= 0.0) {
                rip2.cnal.ado(new SFVector3(sFVector32));
                rio.aab(rip2, sFVector32);
            }
            ++n;
        }
        nhv.aav(3, cmzz, "handleMove() anchor " + String.valueOf(gdl2.StartPosition) + " offset " + String.valueOf(sFVector3) + " over " + gdl2.Duration + " s: " + n + " loaded piece(s)");
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        double d = sFGameTime.TotalTime;
        for (rip rip2 : this.cnad) {
            if (rip2.cnaq != null && rip2.cnap.cmzv > 0.0f && d >= rip2.cnar) {
                rip2.cnar = d + 0.05;
                rip2.cnaq.setInnerIntensity(rio.aaa(rip2.cnap, d));
                if (rip2.Duration <= 0.0) {
                    rip2.cnaq.updateObject();
                }
            }
            if (rip2.Duration <= 0.0) continue;
            if (d - rip2.cnao >= rip2.Duration) {
                rip2.Duration = 0.0;
                rip2.cnal.ado(new SFVector3(rip2.cnan));
                rio.aab(rip2, rip2.cnan);
                continue;
            }
            if (!(d > rip2.cnao)) continue;
            SFVector3 sFVector3 = rio.aaa(rip2, d);
            rip2.cnal.ado(sFVector3);
            rio.aab(rip2, sFVector3);
        }
    }

    private static SFVector3 aaa(rip rip2, double d) {
        if (rip2.Duration <= 0.0 || rip2.cnam == null) {
            return new SFVector3(rip2.cnal.gav());
        }
        double d2 = (d - rip2.cnao) / rip2.Duration;
        d2 = Math.max(0.0, Math.min(1.0, d2));
        double d3 = d2 * d2 * (3.0 - 2.0 * d2);
        return new SFVector3((double)rip2.cnam.x + (double)(rip2.cnan.x - rip2.cnam.x) * d3, (double)rip2.cnam.y + (double)(rip2.cnan.y - rip2.cnam.y) * d3, (double)rip2.cnam.z + (double)(rip2.cnan.z - rip2.cnam.z) * d3);
    }

    private SFVector3 amr(SFVector3 sFVector3) {
        for (SFVector3[] sFVector3Array : this.cnae) {
            if (!rik.aba(sFVector3Array[0], sFVector3)) continue;
            return sFVector3Array[1];
        }
        return new SFVector3();
    }

    private void abb(SFVector3 sFVector3, SFVector3 sFVector32) {
        for (SFVector3[] sFVector3Array : this.cnae) {
            if (!rik.aba(sFVector3Array[0], sFVector3)) continue;
            sFVector3Array[1] = sFVector32;
            return;
        }
        this.cnae.add(new SFVector3[]{new SFVector3(sFVector3), sFVector32});
    }
}

