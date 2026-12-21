// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.city.SFCityConverter$CityRace;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class SFCityConverter {
    private String[] kvs = new String[]{"r_Clan Laboratory", "r_Clan Smithy", "r_Clan Fighters Guild", "r_Clan Mages Guild", "r_Clan General Store"};
    private String[] kvt = new String[]{"r_clan structures", "r_Bindstones", "r_Clan Stationary Guns"};
    private String kvu = "";
    private float kvv;
    public static final String kvw = "r_clanstone city";
    public static final String kvx = "r_clanstone hamlet";
    public static final String kvy = "^r_.*u[0-9]{1,2}$";

    public bml aaa(List list, SFCityConverter$CityRace sFCityConverter$CityRace) {
        Object object;
        Object object2;
        Object object3;
        Object object42;
        SFVector3 sFVector3 = null;
        float f = 0.0f;
        bml bml2 = new bml();
        ArrayList arrayList = ner.rzj();
        for (Object object42 : list) {
            Object object5;
            if (!(object42 instanceof duw)) continue;
            if (object42 instanceof SFSphereShapeRepresentationObject) {
                sFVector3 = ((SFSphereShapeRepresentationObject)object42).getPosition();
                f = ((SFSphereShapeRepresentationObject)object42).getRadius();
                object5 = "Setting City Position ->" + String.valueOf(sFVector3) + ", and Radius = " + f;
                this.kvu = this.kvu + "\n" + (String)object5;
            }
            if (((String)(object5 = ((SFObject)object42).getObjectDescriptionFilename())).contains("clan_building_smithery_01")) {
                // empty if block
            }
            if ((object3 = this.ajk((String)object5)) == null) {
                object2 = "Object [" + object42.getClass().getSimpleName() + " | " + ((SFObject)object42).getObjectDescriptionFilename() + "] does not have a resource entry.";
                this.kvu = this.kvu + "\n" + (String)object2;
                continue;
            }
            object2 = new bmk();
            ((bmk)object2).ajl((String)object3);
            assert (object42 instanceof duw);
            duw duw2 = (duw)object42;
            ((bmk)object2).setPosition(duw2.getPosition());
            ((bmk)object2).setRotation(duw2.getRotation());
            assert (duw2.getGUID() != null) : "WMO GUID is null for WMO = " + String.valueOf(duw2);
            ((bmk)object2).aka(duw2.getGUID());
            arrayList.add(object2);
        }
        bml2.abk(arrayList);
        if (sFVector3 == null) {
            object = "City Position is null after processing objects. This city needs a Sphere shape object!";
            this.kvu = this.kvu + "\n" + (String)object;
            return null;
        }
        bml2.abs(sFVector3);
        bml2.abo(f);
        if (arrayList.isEmpty()) {
            object = "No resources to Convert. Invalid city!";
            this.kvu = this.kvu + "\n" + (String)object;
            return null;
        }
        object = this.aaa(bml2);
        if (object == SFCityType.Unknown) {
            // empty if block
        }
        bml2.aug(((Enum)object).ordinal());
        object42 = this.aaa((SFCityType)((Object)object), sFCityConverter$CityRace);
        boolean bl = this.aab(bml2, (bml)object42);
        if (!bl) {
            object3 = "City is not Valid! Check debug info.";
            this.kvu = this.kvu + "\n" + (String)object3;
            return null;
        }
        object3 = "City is Valid. Copying city element infos from default ruleset to new city.";
        this.kvu = this.kvu + "\n" + (String)object3;
        object2 = this.abi(((bml)object42).dzu());
        int n = 0;
        float f2 = 0.0f;
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            int n2;
            Object object62;
            bmk bmk2 = (bmk)iterator.next();
            Object object7 = (bmk)object2.get(bmk2.dyy());
            if (object7 == null) {
                boolean bl2 = false;
                for (Object object62 : object2.values()) {
                    int n3 = SFGamelogicInfo.sby().arm(((bmk)object62).dyy());
                    n2 = SFGamelogicInfo.sby().arm(bmk2.dyy());
                    bl2 = SFGamelogicInfo.sby().adz(n2, n3);
                    if (!bl2) continue;
                    object3 = "Resource [" + bmk2.dyy() + "] is Descentdant of [" + ((bmk)object62).dyx() + "]. Setting that resource as copy-elem";
                    this.kvu = this.kvu + "\n" + (String)object3;
                    object7 = object62;
                    break;
                }
                if (!bl2) {
                    object3 = "Resource [" + bmk2.dyy() + "] not found in default ruleset, so skipping.";
                    this.kvu = this.kvu + "\n" + (String)object3;
                    iterator.remove();
                    continue;
                }
            }
            assert (object7 != null);
            SFVector3 sFVector32 = bmk2.getPosition();
            nir nir2 = bmk2.getRotation();
            object62 = bmk2.dzm();
            bmk2.aac((bmk)object7);
            bmk2.aka((SFGUID)object62);
            if (((bmk)object7).dzi() == null) {
                // empty if block
            }
            if (bmk2.dzi() == null) {
                // empty if block
            }
            bmk2.setPosition(sFVector32);
            bmk2.setRotation(nir2);
            ++n;
            String string = this.aji(bmk2.dyy());
            n2 = SFGamelogicInfo.sby().arm(string);
            njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n2);
            if (njb2 != null) {
                f2 += njb2.sjg();
            } else {
                return null;
            }
            if (!this.aaf(n2, njb2.getName()) || this.aaa(bmk2)) continue;
            object3 = "Element for Resource [" + bmk2.dyy() + "] does not have required AttachPoints";
            this.kvu = this.kvu + "\n" + (String)object3;
        }
        this.kvv = f2;
        bml2.abk(arrayList);
        return bml2;
    }

    private String aji(String string) {
        Object object = string;
        int n = 99;
        for (int i = 1; i < n; ++i) {
            String string2 = string + " u" + i;
            if (!SFGamelogicInfo.sby().aje(string2)) break;
            object = string2;
        }
        return object;
    }

    private boolean aaa(bmk bmk2) {
        String string;
        int n;
        String string2;
        int n2;
        int n3 = SFGamelogicInfo.sby().arm(bmk2.dyy());
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n3);
        if (njb2 == null) {
            return false;
        }
        String string3 = lqq.bfe(njb2.kfe());
        if (!this.ajj(string3)) {
            return false;
        }
        int n4 = 99;
        for (n2 = 1; n2 < n4; ++n2) {
            string2 = bmk2.dyy() + " u" + n2;
            if (!SFGamelogicInfo.sby().aje(string2)) break;
            n = SFGamelogicInfo.sby().arm(string2);
            njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
            if (njb2 == null) {
                return false;
            }
            string = lqq.bfe(njb2.kfe());
            if (!this.ajj(string)) {
                return false;
            }
            if (this.aaf(n, njb2.getName())) continue;
            return false;
        }
        n4 = 99;
        for (n2 = 1; n2 < n4; ++n2) {
            string2 = bmk2.dyy() + " d" + n2;
            if (!SFGamelogicInfo.sby().aje(string2)) break;
            n = SFGamelogicInfo.sby().arm(string2);
            njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
            if (njb2 == null) {
                return false;
            }
            string = lqq.bfe(njb2.kfe());
            if (!this.ajj(string)) {
                return false;
            }
            if (this.aaf(n, njb2.getName())) continue;
            return false;
        }
        String string4 = bmk2.dyy() + " Rubble";
        if (SFGamelogicInfo.sby().aje(string4)) {
            n4 = SFGamelogicInfo.sby().arm(string4);
            njb2 = (njb)SFGamelogicInfo.sby().dxj(n4);
            if (njb2 == null) {
                return false;
            }
            if (!this.aaf(n4, njb2.getName())) {
                return false;
            }
        }
        return true;
    }

    private boolean ajj(String string) {
        Map map2 = SFGamelogicInfo.scq();
        Map map3 = (Map)map2.get(string);
        if (map3 == null || map3.isEmpty()) {
            return false;
        }
        if (!map3.containsKey("AttachPoint_Structure Spawn Delta")) {
            return false;
        }
        for (String string2 : this.kvs) {
            if (!string.contains(string2) || map3.containsKey("AttachPoint_Structure Vendor 01")) continue;
            return false;
        }
        return !string.contains("clan_guard_tower") || map3.containsKey("AttachPoint_GuardTower Fire 01");
    }

    private boolean aaf(int n, String string) {
        bbl bbl2 = (bbl)SFGamelogicInfo.sdp().get(n);
        if (bbl2 == null) {
            String string2 = "Element for Resource [" + n + "] does not have StructureInfo";
            this.kvu = this.kvu + "\n" + string2;
            return false;
        }
        return true;
    }

    private SFCityType aaa(bml bml2) {
        SFCityType sFCityType = SFCityType.Unknown;
        for (bmk bmk2 : bml2.dzu()) {
            String string = bmk2.dyy().toLowerCase();
            if (!string.equals(kvw) && !string.equals(kvx)) continue;
            assert (sFCityType == SFCityType.Unknown) : "CityType already set!";
            sFCityType = SFCityType.fromBindStoneResourceNameAndPosition(string, bmk2.getPosition());
        }
        return sFCityType;
    }

    private boolean aab(bml bml2, bml bml3) {
        boolean bl = true;
        Map map2 = this.abi(bml3.dzu());
        Map map3 = this.abi(bml2.dzu());
        for (String string : map3.keySet()) {
            bmk bmk2 = (bmk)map2.get(string);
            if (bmk2 == null) {
                String string2 = "Resource  [" + string + "] for new City is not in default ruleset, so skipping.";
                this.kvu = this.kvu + "\n" + string2;
                continue;
            }
            bl = this.aaa(bmk2, map3, map2);
            if (bl) continue;
        }
        return bl;
    }

    private boolean aaa(bmk bmk2, Map map2, Map map3) {
        List list = bmk2.dzj();
        for (nhz nhz2 : list) {
            Object object;
            if (!map2.containsKey(nhz2.bszv)) {
                object = SFGamelogicInfo.sby().dww(bmk2.dyx());
                String string = "Level1 Resource [" + (String)nhz2.bszv + "] is missing for Resource [" + (String)object + "]";
                this.kvu = this.kvu + "\n" + string;
                return false;
            }
            object = (bmk)map3.get(nhz2.bszv);
            if (this.aaa((bmk)object, map2, map3)) continue;
            return false;
        }
        return true;
    }

    private bml aaa(SFCityType sFCityType, SFCityConverter$CityRace sFCityConverter$CityRace) {
        bml bml2 = null;
        ltt ltt2 = new ltt();
        switch (sFCityType) {
            case City: {
                switch (sFCityConverter$CityRace.ordinal()) {
                    case 0: {
                        assert (false);
                        break;
                    }
                    case 1: {
                        bml2 = ltt2.bhr("alfar_default_city.xml");
                        break;
                    }
                    case 2: {
                        bml2 = ltt2.bhr("dwarf_default_city.xml");
                        break;
                    }
                    case 3: {
                        bml2 = ltt2.bhr("human_default_city.xml");
                        break;
                    }
                    case 4: {
                        bml2 = ltt2.bhr("mahirim_default_city.xml");
                        break;
                    }
                    case 5: {
                        bml2 = ltt2.bhr("mirdain_default_city.xml");
                        break;
                    }
                    case 6: {
                        bml2 = ltt2.bhr("ork_default_city.xml");
                    }
                }
                break;
            }
            case Hamlet: {
                switch (sFCityConverter$CityRace.ordinal()) {
                    case 0: {
                        assert (false);
                        break;
                    }
                    case 1: {
                        bml2 = ltt2.bhr("alfar_default_hamlet.xml");
                        break;
                    }
                    case 2: {
                        bml2 = ltt2.bhr("dwarf_default_hamlet.xml");
                        break;
                    }
                    case 3: {
                        bml2 = ltt2.bhr("human_default_hamlet.xml");
                        break;
                    }
                    case 4: {
                        bml2 = ltt2.bhr("mahirim_default_hamlet.xml");
                        break;
                    }
                    case 5: {
                        bml2 = ltt2.bhr("mirdain_default_hamlet.xml");
                        break;
                    }
                    case 6: {
                        bml2 = ltt2.bhr("ork_default_hamlet.xml");
                    }
                }
                break;
            }
            case Unknown: {
                break;
            }
            default: {
                nhv.acz("SFCityConverter", "Non generic types not supported at this time. Received CityType " + String.valueOf((Object)sFCityType));
            }
        }
        assert (bml2 != null);
        return bml2;
    }

    private Map abi(List list) {
        Map map2 = ner.rzk();
        for (bmk bmk2 : list) {
            map2.put(bmk2.dyy(), bmk2);
        }
        return map2;
    }

    private String ajk(String string) {
        int n;
        String string2 = null;
        for (n = 0; n < this.kvt.length; ++n) {
            njb njb2;
            int n2 = SFGamelogicInfo.sby().arm(this.kvt[n]);
            if (n2 <= 0) {
                // empty if block
            }
            if ((njb2 = SFGamelogicInfo.sby().aca(n2, string)) == null) continue;
            string2 = njb2.getName();
            break;
        }
        if (string2 == null) {
            return null;
        }
        if (Pattern.matches(kvy, string2 = string2.toLowerCase()) && (n = string2.lastIndexOf(" u")) != -1) {
            string2 = string2.substring(0, n);
        }
        return string2;
    }

    public String dxl() {
        return this.kvu;
    }

    public float dxm() {
        return this.kvv;
    }
}

