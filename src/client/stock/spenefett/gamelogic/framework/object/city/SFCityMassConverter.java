// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.city.SFCityConverter;
import spenefett.gamelogic.framework.object.city.SFCityConverter$CityRace;
import spenefett.gamelogic.framework.object.city.SFCityMassConverter$States;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class SFCityMassConverter
extends cgf
implements cgj {
    private static final boolean kxx = true;
    private static final String kxy = "clan_cities";
    private SFCityMassConverter$States kxz = SFCityMassConverter$States.IDLE;
    private boolean kya = true;
    private List kyb;
    private lqo kyc;
    private SFCityConverter$CityRace kyd;
    private int kye;
    private SFCityConverter$CityRace[] kyf = SFCityConverter$CityRace.values();
    private List kyg = ner.rzj();
    private List kyh = ner.rzj();
    private Map kyi = SFGamelogicInfo.sdw();
    private List kyj = ner.rzj();

    public SFCityMassConverter() {
        this.kyj.add("all_clanstone_chaos001.xml");
        this.kyj.add("clan_building_alfar_bindstone_greater.xml");
        this.kyj.add("clan_building_dwarf_bindstone_greater.xml");
        this.kyj.add("clan_building_human_bindstone_greater.xml");
        this.kyj.add("clan_building_human_clanstone_greater.xml");
        this.kyj.add("clan_building_mahirim_bindstone_greater.xml");
        this.kyj.add("clan_building_mirdain_bindstone_greater.xml");
        this.kyj.add("clan_building_mirdain_clanstone_greater.xml");
        this.kyj.add("clan_building_ork_bindstone_greater.xml");
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.kya) {
            this.ajc();
        }
        assert (this.GUID != null);
        assert (this.kyb != null);
        assert (this.kyb.size() != 0);
    }

    private void ajc() {
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < 32; ++i) {
            for (int j = 0; j < 32; ++j) {
                lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles/" + SFDarkfallConfig.aag(new ngk(i, j)).toLowerCase());
                if (!lqo2.exists()) continue;
                arrayList.add(lqo2);
            }
        }
        this.kyb = arrayList;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        switch (this.kxz.ordinal()) {
            case 0: {
                if (this.kyb.isEmpty()) {
                    this.kxz = SFCityMassConverter$States.ALL_DONE;
                    this.eab();
                    return;
                }
                this.kyc = (lqo)this.kyb.remove(0);
                this.kxz = SFCityMassConverter$States.CONVERTING;
                this.eac();
                break;
            }
            case 1: {
                break;
            }
            case 2: {
                this.kxz = SFCityMassConverter$States.IDLE;
                break;
            }
        }
    }

    private void eab() {
        this.aab("Done City Preprocessing.", true);
        this.MessageDelegator.aoi(this.GUID);
        if (!this.kyh.isEmpty()) {
            for (String string : this.kyh) {
            }
        }
        if (!this.kyg.isEmpty()) {
            for (String string : this.kyg) {
            }
        }
        if (this.kya) {
            if (this.kye > 0) {
                System.exit(1);
                return;
            }
            System.exit(0);
        }
    }

    private void eac() {
        Map map2 = this.aaa(this.kyc);
        if (map2.isEmpty()) {
            this.kxz = SFCityMassConverter$States.FINISHED_CONVERTING;
            return;
        }
        ArrayList arrayList = new ArrayList(map2.values());
        SFCityConverter sFCityConverter = new SFCityConverter();
        if (this.kyd == null) {
            this.kxz = SFCityMassConverter$States.FINISHED_CONVERTING;
            this.kyg.add(this.kyc.getName() + " <- No Current Race");
            return;
        }
        bml bml2 = sFCityConverter.aaa(arrayList, this.kyd);
        if (bml2 == null) {
            this.kxz = SFCityMassConverter$States.FINISHED_CONVERTING;
            this.kyg.add(this.kyc.getName() + " <-- Something Missing. Sphere?");
            return;
        }
        String string = null;
        ngk ngk2 = SFDarkfallConfig.ajg(bml2.dxc());
        String string2 = SFDarkfallConfig.aag(ngk2);
        string2 = (String)this.kyi.get(string2.toLowerCase());
        assert (string2 != null) : "TileName is null for CityName = " + string;
        string = string2;
        this.kyh.add("Tile = " + this.kyc.getName() + ", CityName =" + string + ". Race =" + String.valueOf((Object)this.kyd));
        int n = 0;
        int n2 = (int)sFCityConverter.dxm() + n;
        bml2.atu(n2);
        this.aab(bml2);
        this.kxz = SFCityMassConverter$States.FINISHED_CONVERTING;
    }

    private void aab(bml bml2) {
        if (bml2 == null) {
            assert (false);
            return;
        }
        String string = SFDarkfallConfig.ajh(bml2.dxc());
        assert (string != null);
        Object object = SFDarkfallConfig.ajg(bml2.dxc());
        Object object2 = SFDarkfallConfig.aag((ngk)object);
        object2 = (String)this.kyi.get(((String)object2).toLowerCase());
        assert (object2 != null) : "TileName is null for CityName = " + string;
        string = object2;
        bml2.aev(string);
        object = bml2.dxa() + ".xml";
        object2 = new lvr();
        ((lvr)object2).bjj((String)object);
        lvs lvs2 = new lvs();
        lvs2.aaa((String)object, bml2);
        String string2 = "City saved as [" + (String)object + "]";
    }

    private void aac(bml bml2) {
        Object object4;
        Object object22;
        TreeMap treeMap = ner.rzt();
        List list = bml2.dzu();
        for (Object object22 : list) {
            object4 = (bmp)treeMap.get(((bmk)object22).dyy());
            if (object4 == null) {
                object4 = new bmp(this);
                ((bmp)object4).ResourceName = ((bmk)object22).dyy();
                ((bmp)object4).kyl = lqq.bfj(SFResourceConstants.bsc(((bmk)object22).dyx())) + ".xml";
                treeMap.put(((bmp)object4).ResourceName, object4);
            }
            ++((bmp)object4).kym;
        }
        Object object3 = "";
        for (Object object4 : treeMap.values()) {
            object3 = (String)object3 + ((bmp)object4).kyl + "," + ((bmp)object4).ResourceName + "," + ((bmp)object4).kym + "\n";
        }
        object22 = SFDarkfallConfig.ajh(bml2.dxc());
        object4 = new lqo(SFDarkfallConfig.bprh + "csv/" + (String)object22 + "_" + bml2.dxa() + ".csv");
        if (!((lqo)object4).qlu().exists()) {
            boolean bl = ((lqo)object4).qlu().mkdir();
            assert (bl);
        }
        lqq.aab((lqo)object4, (String)object3);
    }

    private Map aaa(lqo lqo2) {
        Object object;
        Map object2 = ner.rzk();
        if (!lqo2.exists() || !lqo2.isDirectory()) {
            return object2;
        }
        ArrayList arrayList = ner.rzj();
        lqo[] lqoArray = lqo2.aaa(new lrb("xml"));
        String string = (SFDarkfallConfig.bprh + "xml-files/objectspace/").replace('/', '\\');
        for (lqo object3 : lqoArray) {
            if (object3.isDirectory()) continue;
            Object object4 = object3.getAbsolutePath();
            object = null;
            try {
                object = lqq.bez((String)object4);
            }
            catch (FileNotFoundException fileNotFoundException) {
                continue;
            }
            catch (IOException iOException) {
                continue;
            }
            if (!((String)object).contains(kxy)) continue;
            this.kyd = null;
            for (SFCityConverter$CityRace sFCityConverter$CityRace : this.kyf) {
                if (!((String)object).contains(sFCityConverter$CityRace.toString())) continue;
                this.kyd = sFCityConverter$CityRace;
                break;
            }
            if (this.kyd == null) continue;
            assert (((String)object4).startsWith(string));
            object4 = ((String)object4).substring(string.length());
            arrayList.add(object4);
        }
        luo luo2 = new luo();
        if (arrayList != null && !arrayList.isEmpty()) {
            if (arrayList.size() > 1) {
                this.kyg.add("Tile [" + this.kyc.getName() + "] has [" + arrayList.size() + "] cities files..");
            }
            for (String string2 : arrayList) {
                Map map2;
                object2 = map2 = luo2.aaa(lqo2, string2, false, false);
            }
        }
        if (object2.isEmpty()) {
            return object2;
        }
        int n = 0;
        int n2 = 0;
        for (Object object4 : object2.values()) {
            object = ((SFObject)object4).getObjectDescriptionFilename();
            if (!((String)object).contains(kxy)) continue;
            ++n;
            if (!this.kyj.contains(object = lqq.bfj((String)object) + ".xml")) continue;
            ++n2;
        }
        if (n2 == 0 && n == 1) {
            object2.clear();
        }
        if (n2 == 1 && n == 1) {
            object2.clear();
        } else if (n > 0) {
            // empty if block
        }
        return object2;
    }

    private void aab(String string, boolean bl) {
        hhc hhc2 = (hhc)this.MessageDelegator.aap(4098, this.GUID, net.bowf);
        hhc2.ayd(string);
        hhc2.ctw(0);
        hhc2.aye("LevelConverter");
        hhc2.bak(bl);
        this.MessageDelegator.abd(hhc2);
    }
}

