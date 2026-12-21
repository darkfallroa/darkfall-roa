// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import spenefett.gamelogic.framework.object.city.SFCityConverter$CityRace;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class rs {
    private String[] Nf = new String[]{"r_Clan Laboratory", "r_Clan Smithy", "r_Clan Fighters Guild", "r_Clan Mages Guild", "r_Clan General Store"};
    private String[] Ng = new String[]{"r_clan structures", "r_Bindstones", "r_Clan Stationary Guns"};
    private String Nh = "";
    private float Ni;
    public static final String Nj = "r_clanstone city";
    public static final String Nk = "r_clanstone hamlet";
    public static final String Nl = "^r_.*u[0-9]{1,2}$";

    public alr a(List list, SFCityConverter$CityRace sFCityConverter$CityRace) {
        Object object;
        Object object2;
        String string;
        Object object32;
        SFVector3 sFVector3 = null;
        float f2 = 0.0f;
        alr alr2 = new alr();
        ArrayList arrayList = kvs.cgy();
        for (Object object32 : list) {
            String string2;
            if (!(object32 instanceof izh)) continue;
            if (object32 instanceof jrm) {
                sFVector3 = ((jrm)object32).getPosition();
                f2 = ((jrm)object32).getRadius();
                string2 = "Setting City Position ->" + sFVector3 + ", and Radius = " + f2;
                this.Nh = this.Nh + "\n" + string2;
            }
            if ((string2 = ((kof)object32).getObjectDescriptionFilename()).contains("clan_building_smithery_01")) {
                // empty if block
            }
            if ((string = this.aS(string2)) == null) {
                object2 = "Object [" + object32.getClass().getSimpleName() + " | " + ((kof)object32).getObjectDescriptionFilename() + "] does not have a resource entry.";
                this.Nh = this.Nh + "\n" + (String)object2;
                continue;
            }
            object2 = new gfh();
            ((gfh)object2).kq(string);
            assert (object32 instanceof izh);
            izh izh2 = (izh)object32;
            ((gfh)object2).setPosition(izh2.getPosition());
            ((gfh)object2).setRotation(izh2.getRotation());
            assert (izh2.getGUID() != null) : "WMO GUID is null for WMO = " + izh2;
            ((gfh)object2).hP(izh2.getGUID());
            arrayList.add(object2);
        }
        alr2.v(arrayList);
        if (sFVector3 == null) {
            object = "City Position is null after processing objects. This city needs a Sphere shape object!";
            this.Nh = this.Nh + "\n" + (String)object;
            return null;
        }
        alr2.E(sFVector3);
        alr2.bp(f2);
        if (arrayList.isEmpty()) {
            object = "No resources to Convert. Invalid city!";
            this.Nh = this.Nh + "\n" + (String)object;
            return null;
        }
        object = this.a(alr2);
        if (object == SFCityType.Unknown) {
            // empty if block
        }
        alr2.cu(((Enum)object).ordinal());
        object32 = this.a((SFCityType)((Object)object), sFCityConverter$CityRace);
        boolean bl2 = this.a(alr2, (alr)object32);
        if (!bl2) {
            string = "City is not Valid! Check debug info.";
            this.Nh = this.Nh + "\n" + string;
            return null;
        }
        string = "City is Valid. Copying city element infos from default ruleset to new city.";
        this.Nh = this.Nh + "\n" + string;
        object2 = this.k(((alr)object32).zk());
        int n2 = 0;
        float f3 = 0.0f;
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            int n3;
            Object object42;
            gfh gfh2 = (gfh)iterator.next();
            Object object5 = (gfh)object2.get(gfh2.bcM());
            if (object5 == null) {
                boolean bl3 = false;
                for (Object object42 : object2.values()) {
                    int n4 = hsj.bvJ().getType(((gfh)object42).bcM());
                    n3 = hsj.bvJ().getType(gfh2.bcM());
                    bl3 = hsj.bvJ().isDescendant(n3, n4);
                    if (!bl3) continue;
                    string = "Resource [" + gfh2.bcM() + "] is Descentdant of [" + ((gfh)object42).bcL() + "]. Setting that resource as copy-elem";
                    this.Nh = this.Nh + "\n" + string;
                    object5 = object42;
                    break;
                }
                if (!bl3) {
                    string = "Resource [" + gfh2.bcM() + "] not found in default ruleset, so skipping.";
                    this.Nh = this.Nh + "\n" + string;
                    iterator.remove();
                    continue;
                }
            }
            assert (object5 != null);
            SFVector3 sFVector32 = gfh2.getPosition();
            jei jei2 = gfh2.getRotation();
            object42 = gfh2.bdb();
            gfh2.c((gfh)object5);
            gfh2.hP((SFGUID)object42);
            if (((gfh)object5).bcU() == null) {
                // empty if block
            }
            if (gfh2.bcU() == null) {
                // empty if block
            }
            gfh2.setPosition(sFVector32);
            gfh2.setRotation(jei2);
            ++n2;
            String string3 = this.aQ(gfh2.bcM());
            n3 = hsj.bvJ().getType(string3);
            cex cex2 = (cex)hsj.bvJ().pi(n3);
            if (cex2 != null) {
                f3 += cex2.acZ();
            } else {
                return null;
            }
            if (!this.a(n3, cex2.getName()) || this.a(gfh2)) continue;
            string = "Element for Resource [" + gfh2.bcM() + "] does not have required AttachPoints";
            this.Nh = this.Nh + "\n" + string;
        }
        this.Ni = f3;
        alr2.v(arrayList);
        return alr2;
    }

    private String aQ(String string) {
        String string2 = string;
        int n2 = 99;
        for (int i2 = 1; i2 < n2; ++i2) {
            String string3 = string + " u" + i2;
            if (!hsj.bvJ().contains(string3)) break;
            string2 = string3;
        }
        return string2;
    }

    private boolean a(gfh gfh2) {
        String string;
        int n2;
        String string2;
        int n3;
        int n4 = hsj.bvJ().getType(gfh2.bcM());
        cex cex2 = (cex)hsj.bvJ().pi(n4);
        if (cex2 == null) {
            return false;
        }
        String string3 = kqo.qM(cex2.bv());
        if (!this.aR(string3)) {
            return false;
        }
        int n5 = 99;
        for (n3 = 1; n3 < n5; ++n3) {
            string2 = gfh2.bcM() + " u" + n3;
            if (!hsj.bvJ().contains(string2)) break;
            n2 = hsj.bvJ().getType(string2);
            cex2 = (cex)hsj.bvJ().pi(n2);
            if (cex2 == null) {
                return false;
            }
            string = kqo.qM(cex2.bv());
            if (!this.aR(string)) {
                return false;
            }
            if (this.a(n2, cex2.getName())) continue;
            return false;
        }
        n5 = 99;
        for (n3 = 1; n3 < n5; ++n3) {
            string2 = gfh2.bcM() + " d" + n3;
            if (!hsj.bvJ().contains(string2)) break;
            n2 = hsj.bvJ().getType(string2);
            cex2 = (cex)hsj.bvJ().pi(n2);
            if (cex2 == null) {
                return false;
            }
            string = kqo.qM(cex2.bv());
            if (!this.aR(string)) {
                return false;
            }
            if (this.a(n2, cex2.getName())) continue;
            return false;
        }
        String string4 = gfh2.bcM() + " Rubble";
        if (hsj.bvJ().contains(string4)) {
            n5 = hsj.bvJ().getType(string4);
            cex2 = (cex)hsj.bvJ().pi(n5);
            if (cex2 == null) {
                return false;
            }
            if (!this.a(n5, cex2.getName())) {
                return false;
            }
        }
        return true;
    }

    private boolean aR(String string) {
        Map map2 = hsj.bwc();
        Map map3 = (Map)map2.get(string);
        if (map3 == null || map3.isEmpty()) {
            return false;
        }
        if (!map3.containsKey("AttachPoint_Structure Spawn Delta")) {
            return false;
        }
        for (String string2 : this.Nf) {
            if (!string.contains(string2) || map3.containsKey("AttachPoint_Structure Vendor 01")) continue;
            return false;
        }
        return !string.contains("clan_guard_tower") || map3.containsKey("AttachPoint_GuardTower Fire 01");
    }

    private boolean a(int n2, String string) {
        ld ld2 = (ld)hsj.bwx().get(n2);
        if (ld2 == null) {
            String string2 = "Element for Resource [" + n2 + "] does not have StructureInfo";
            this.Nh = this.Nh + "\n" + string2;
            return false;
        }
        return true;
    }

    private SFCityType a(alr alr2) {
        SFCityType sFCityType = SFCityType.Unknown;
        for (gfh gfh2 : alr2.zk()) {
            String string = gfh2.bcM().toLowerCase();
            if (string.equals(Nj)) {
                assert (sFCityType == SFCityType.Unknown) : "CityType already set!";
                sFCityType = SFCityType.ClanCity;
                continue;
            }
            if (!string.equals(Nk)) continue;
            assert (sFCityType == SFCityType.Unknown) : "CityType already set!";
            sFCityType = SFCityType.ClanHamlet;
        }
        return sFCityType;
    }

    private boolean a(alr alr2, alr alr3) {
        boolean bl2 = true;
        Map map2 = this.k(alr3.zk());
        Map map3 = this.k(alr2.zk());
        for (String string : map3.keySet()) {
            gfh gfh2 = (gfh)map2.get(string);
            if (gfh2 == null) {
                String string2 = "Resource  [" + string + "] for new City is not in default ruleset, so skipping.";
                this.Nh = this.Nh + "\n" + string2;
                continue;
            }
            bl2 = this.a(gfh2, map3, map2);
            if (bl2) continue;
        }
        return bl2;
    }

    private boolean a(gfh gfh2, Map map2, Map map3) {
        List list = gfh2.bcV();
        for (gms gms2 : list) {
            Object object;
            if (!map2.containsKey(gms2.fGI)) {
                object = hsj.bvJ().getName(gfh2.bcL());
                String string = "Level1 Resource [" + (String)gms2.fGI + "] is missing for Resource [" + (String)object + "]";
                this.Nh = this.Nh + "\n" + string;
                return false;
            }
            object = (gfh)map3.get(gms2.fGI);
            if (this.a((gfh)object, map2, map3)) continue;
            return false;
        }
        return true;
    }

    private alr a(SFCityType sFCityType, SFCityConverter$CityRace sFCityConverter$CityRace) {
        alr alr2 = null;
        aie aie2 = new aie();
        switch (sFCityType) {
            case ClanCity: {
                switch (sFCityConverter$CityRace) {
                    case UNKNOWN: {
                        assert (false);
                        break;
                    }
                    case ALFAR: {
                        alr2 = aie2.cd("alfar_default_city.xml");
                        break;
                    }
                    case DWARF: {
                        alr2 = aie2.cd("dwarf_default_city.xml");
                        break;
                    }
                    case HUMAN: {
                        alr2 = aie2.cd("human_default_city.xml");
                        break;
                    }
                    case MAHIRIM: {
                        alr2 = aie2.cd("mahirim_default_city.xml");
                        break;
                    }
                    case MIRDAIN: {
                        alr2 = aie2.cd("mirdain_default_city.xml");
                        break;
                    }
                    case ORK: {
                        alr2 = aie2.cd("ork_default_city.xml");
                    }
                }
                break;
            }
            case ClanHamlet: {
                switch (sFCityConverter$CityRace) {
                    case UNKNOWN: {
                        assert (false);
                        break;
                    }
                    case ALFAR: {
                        alr2 = aie2.cd("alfar_default_hamlet.xml");
                        break;
                    }
                    case DWARF: {
                        alr2 = aie2.cd("dwarf_default_hamlet.xml");
                        break;
                    }
                    case HUMAN: {
                        alr2 = aie2.cd("human_default_hamlet.xml");
                        break;
                    }
                    case MAHIRIM: {
                        alr2 = aie2.cd("mahirim_default_hamlet.xml");
                        break;
                    }
                    case MIRDAIN: {
                        alr2 = aie2.cd("mirdain_default_hamlet.xml");
                        break;
                    }
                    case ORK: {
                        alr2 = aie2.cd("ork_default_hamlet.xml");
                    }
                }
                break;
            }
        }
        assert (alr2 != null);
        return alr2;
    }

    private Map k(List list) {
        Map map2 = kvs.cgz();
        for (gfh gfh2 : list) {
            map2.put(gfh2.bcM(), gfh2);
        }
        return map2;
    }

    private String aS(String string) {
        int n2;
        String string2 = null;
        for (n2 = 0; n2 < this.Ng.length; ++n2) {
            cex cex2;
            int n3 = hsj.bvJ().getType(this.Ng[n2]);
            if (n3 <= 0) {
                // empty if block
            }
            if ((cex2 = hsj.bvJ().q(n3, string)) == null) continue;
            string2 = cex2.getName();
            break;
        }
        if (string2 == null) {
            return null;
        }
        if (Pattern.matches(Nl, string2 = string2.toLowerCase()) && (n2 = string2.lastIndexOf(" u")) != -1) {
            string2 = string2.substring(0, n2);
        }
        return string2;
    }

    public String mK() {
        return this.Nh;
    }

    public float mL() {
        return this.Ni;
    }
}

