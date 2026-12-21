// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.city.SFCityConverter$CityRace;
import spenefett.gamelogic.framework.object.city.SFCityMassConverter$States;
import spenefett.util.SFGameTime;

public class kfr
extends esw
implements lct {
    private static final boolean kpo = true;
    private static final String kpp = "clan_cities";
    private SFCityMassConverter$States kpq = SFCityMassConverter$States.IDLE;
    private boolean kpr = true;
    private List kps;
    private jtz kpt;
    private SFCityConverter$CityRace kpu;
    private int kpv;
    private SFCityConverter$CityRace[] kpw = SFCityConverter$CityRace.values();
    private List kpx = kvs.cgy();
    private List kpy = kvs.cgy();
    private Map JN = hsj.bwC();
    private List kpz = kvs.cgy();

    public kfr() {
        this.kpz.add("all_clanstone_chaos001.xml");
        this.kpz.add("clan_building_alfar_bindstone_greater.xml");
        this.kpz.add("clan_building_dwarf_bindstone_greater.xml");
        this.kpz.add("clan_building_human_bindstone_greater.xml");
        this.kpz.add("clan_building_human_clanstone_greater.xml");
        this.kpz.add("clan_building_mahirim_bindstone_greater.xml");
        this.kpz.add("clan_building_mirdain_bindstone_greater.xml");
        this.kpz.add("clan_building_mirdain_clanstone_greater.xml");
        this.kpz.add("clan_building_ork_bindstone_greater.xml");
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.kpr) {
            this.Vl();
        }
        assert (this.GUID != null);
        assert (this.kps != null);
        assert (this.kps.size() != 0);
    }

    private void Vl() {
        ArrayList arrayList = kvs.cgy();
        for (int i2 = 0; i2 < 32; ++i2) {
            for (int i3 = 0; i3 < 32; ++i3) {
                jtz jtz2 = new jtz(hip.igT + "xml-files/objectspace/built_tiles/" + hip.i(new o(i2, i3)).toLowerCase());
                if (!jtz2.exists()) continue;
                arrayList.add(jtz2);
            }
        }
        this.kps = arrayList;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        switch (this.kpq) {
            case IDLE: {
                if (this.kps.isEmpty()) {
                    this.kpq = SFCityMassConverter$States.ALL_DONE;
                    this.Vn();
                    return;
                }
                this.kpt = (jtz)this.kps.remove(0);
                this.kpq = SFCityMassConverter$States.CONVERTING;
                this.bZt();
                break;
            }
            case CONVERTING: {
                break;
            }
            case FINISHED_CONVERTING: {
                this.kpq = SFCityMassConverter$States.IDLE;
                break;
            }
        }
    }

    private void Vn() {
        this.g("Done City Preprocessing.", true);
        this.MessageDelegator.bv(this.GUID);
        if (!this.kpy.isEmpty()) {
            for (String string : this.kpy) {
            }
        }
        if (!this.kpx.isEmpty()) {
            for (String string : this.kpx) {
            }
        }
        if (this.kpr) {
            if (this.kpv > 0) {
                System.exit(1);
                return;
            }
            System.exit(0);
        }
    }

    private void bZt() {
        Map map2 = this.ao(this.kpt);
        if (map2.isEmpty()) {
            this.kpq = SFCityMassConverter$States.FINISHED_CONVERTING;
            return;
        }
        ArrayList arrayList = new ArrayList(map2.values());
        rs rs2 = new rs();
        if (this.kpu == null) {
            this.kpq = SFCityMassConverter$States.FINISHED_CONVERTING;
            this.kpx.add(this.kpt.getName() + " <- No Current Race");
            return;
        }
        alr alr2 = rs2.a(arrayList, this.kpu);
        if (alr2 == null) {
            this.kpq = SFCityMassConverter$States.FINISHED_CONVERTING;
            this.kpx.add(this.kpt.getName() + " <-- Something Missing. Sphere?");
            return;
        }
        String string = null;
        o o2 = hip.bX(alr2.zl());
        String string2 = hip.i(o2);
        string2 = (String)this.JN.get(string2.toLowerCase());
        assert (string2 != null) : "TileName is null for CityName = " + string;
        string = string2;
        this.kpy.add("Tile = " + this.kpt.getName() + ", CityName =" + string + ". Race =" + (Object)((Object)this.kpu));
        int n2 = 0;
        int n3 = (int)rs2.mL() + n2;
        alr2.ct(n3);
        this.e(alr2);
        this.kpq = SFCityMassConverter$States.FINISHED_CONVERTING;
    }

    private void e(alr alr2) {
        if (alr2 == null) {
            assert (false);
            return;
        }
        String string = hip.bY(alr2.zl());
        assert (string != null);
        Object object = hip.bX(alr2.zl());
        Object object2 = hip.i((o)object);
        object2 = (String)this.JN.get(((String)object2).toLowerCase());
        assert (object2 != null) : "TileName is null for CityName = " + string;
        string = object2;
        alr2.bp(string);
        object = alr2.pe() + ".xml";
        object2 = new ipx();
        ((ipx)object2).of((String)object);
        nz nz2 = new nz();
        nz2.a((String)object, alr2);
        String string2 = "City saved as [" + (String)object + "]";
    }

    private void f(alr alr2) {
        Object object4;
        Object object22;
        TreeMap treeMap = kvs.cgJ();
        List list = alr2.zk();
        for (Object object22 : list) {
            object4 = (ife)treeMap.get(((gfh)object22).bcM());
            if (object4 == null) {
                object4 = new ife(this, null);
                ((ife)object4).ResourceName = ((gfh)object22).bcM();
                ((ife)object4).afr = kqo.qR(lft.Jv(((gfh)object22).bcL())) + ".xml";
                treeMap.put(((ife)object4).ResourceName, object4);
            }
            ++((ife)object4).cxD;
        }
        Object object3 = "";
        for (Object object4 : treeMap.values()) {
            object3 = (String)object3 + ((ife)object4).afr + "," + ((ife)object4).ResourceName + "," + ((ife)object4).cxD + "\n";
        }
        object22 = hip.bY(alr2.zl());
        object4 = new jtz(hip.igT + "csv" + "/" + (String)object22 + "_" + alr2.pe() + ".csv");
        if (!((jtz)object4).bUC().exists()) {
            boolean bl2 = ((jtz)object4).bUC().mkdir();
            assert (bl2);
        }
        kqo.c((jtz)object4, (String)object3);
    }

    private Map ao(jtz jtz2) {
        String string;
        Map object = kvs.cgz();
        if (!jtz2.exists() || !jtz2.isDirectory()) {
            return object;
        }
        ArrayList arrayList = kvs.cgy();
        jtz[] jtzArray = jtz2.a(new fyp("xml"));
        String string2 = (hip.igT + "xml-files/objectspace/").replace('/', '\\');
        for (jtz object2 : jtzArray) {
            if (object2.isDirectory()) continue;
            Object object3 = object2.getAbsolutePath();
            string = null;
            try {
                string = kqo.qH((String)object3);
            }
            catch (FileNotFoundException fileNotFoundException) {
                continue;
            }
            catch (IOException iOException) {
                continue;
            }
            if (!string.contains(kpp)) continue;
            this.kpu = null;
            for (SFCityConverter$CityRace sFCityConverter$CityRace : this.kpw) {
                if (!string.contains(sFCityConverter$CityRace.toString())) continue;
                this.kpu = sFCityConverter$CityRace;
                break;
            }
            if (this.kpu == null) continue;
            assert (((String)object3).startsWith(string2));
            object3 = ((String)object3).substring(string2.length());
            arrayList.add(object3);
        }
        ktd ktd2 = new ktd();
        if (arrayList != null && !arrayList.isEmpty()) {
            if (arrayList.size() > 1) {
                this.kpx.add("Tile [" + this.kpt.getName() + "] has [" + arrayList.size() + "] cities files..");
            }
            for (String string3 : arrayList) {
                Map map2;
                object = map2 = ktd2.a(jtz2, string3, false, false);
            }
        }
        if (object.isEmpty()) {
            return object;
        }
        int n2 = 0;
        int n3 = 0;
        for (Object object3 : object.values()) {
            string = ((kof)object3).getObjectDescriptionFilename();
            if (!string.contains(kpp)) continue;
            ++n2;
            if (!this.kpz.contains(string = kqo.qR(string) + ".xml")) continue;
            ++n3;
        }
        if (n3 == 0 && n2 == 1) {
            object.clear();
        }
        if (n3 == 1 && n2 == 1) {
            object.clear();
        } else if (n2 > 0) {
            // empty if block
        }
        return object;
    }

    private void g(String string, boolean bl2) {
        bim bim2 = (bim)this.MessageDelegator.a(4098, this.GUID, bvd.cUO);
        bim2.dQ(string);
        bim2.setMessageType(0);
        bim2.dR("LevelConverter");
        bim2.cL(bl2);
        this.MessageDelegator.w(bim2);
    }
}

