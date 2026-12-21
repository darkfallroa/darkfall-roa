// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class btq
extends bte {
    public static bsz dgg = null;

    @Override
    protected void ezk() {
        super.ezk();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    protected void akq(String string) {
        super.akq(string);
    }

    @Override
    protected void ezj() {
        super.ezj();
    }

    @Override
    protected void aal(Map map2) {
        super.aal(map2);
    }

    void apf(SFGUID sFGUID) {
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (dgg != null);
        TreeMap treeMap = ner.rzt();
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        boolean bl = false;
        boolean bl2 = false;
        boolean bl3 = false;
        boolean bl4 = false;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        int n9 = 0;
        int n10 = 0;
        int n11 = 0;
        int n12 = 0;
        int n13 = 0;
        int n14 = 0;
        int n15 = 0;
        int n16 = 0;
        int n17 = 0;
        block8: for (Map.Entry entry : dgg.eyv().entrySet()) {
            bsy bsy2 = (bsy)entry.getValue();
            if (bsy2.getType() == 0) {
                ++n;
                switch (bsy2.eyt()) {
                    case 1: {
                        if (bsy2.eyu() == 1) {
                            ++n15;
                            continue block8;
                        }
                        ++n16;
                        continue block8;
                    }
                    case 2: {
                        if (bsy2.eyu() == 1) {
                            ++n9;
                            continue block8;
                        }
                        ++n10;
                        continue block8;
                    }
                    case 3: {
                        if (bsy2.eyu() == 1) {
                            ++n5;
                            continue block8;
                        }
                        ++n6;
                        continue block8;
                    }
                    case 4: {
                        if (bsy2.eyu() == 1) {
                            ++n11;
                            continue block8;
                        }
                        ++n12;
                        continue block8;
                    }
                    case 5: {
                        if (bsy2.eyu() == 1) {
                            ++n13;
                            continue block8;
                        }
                        ++n14;
                        continue block8;
                    }
                    case 6: {
                        if (bsy2.eyu() == 1) {
                            ++n7;
                            continue block8;
                        }
                        ++n8;
                        continue block8;
                    }
                }
                ++n17;
                continue;
            }
            if (bsy2.getType() == 1) {
                ++n2;
                continue;
            }
            if (bsy2.getType() == 2) {
                ++n3;
                continue;
            }
            if (bsy2.getType() != 3) continue;
            ++n4;
        }
        treeMap.put("Total_Players", "" + n);
        treeMap.put("Total_AI", "" + n2);
        treeMap.put("Total_Spawns", "" + n3);
        treeMap.put("Total_Cities", "" + n4);
        treeMap.put("P_Alfar_Male", "" + n15);
        treeMap.put("P_Alfar_Female", "" + n16);
        treeMap.put("P_Dwarf_Male", "" + n9);
        treeMap.put("P_Dwarf_Female", "" + n10);
        treeMap.put("P_Human_Male", "" + n5);
        treeMap.put("P_Human_Female", "" + n6);
        treeMap.put("P_Mahirim_Male", "" + n11);
        treeMap.put("P_Mahirim_Female", "" + n12);
        treeMap.put("P_Mirdain_Male", "" + n13);
        treeMap.put("P_Mirdain_Female", "" + n14);
        treeMap.put("P_Ork_Male", "" + n7);
        treeMap.put("P_Ork_Female", "" + n8);
        treeMap.put("P_Race_Unknown", "" + n17);
        treeMap.put("Boat_Raft_01", "" + btq.dgg.eza().mxf);
        treeMap.put("Boat_Ship_01", "" + btq.dgg.eza().mxg);
        treeMap.put("Boat_Ship_02", "" + btq.dgg.eza().mxh);
        treeMap.put("Boat_Ship_04", "" + btq.dgg.eza().mxj);
        treeMap.put("Boat_Ship_05", "" + btq.dgg.eza().mxk);
        treeMap.put("Boat_Ship_06", "" + btq.dgg.eza().mxl);
        treeMap.put("Boat_Ship_07", "" + btq.dgg.eza().mxm);
        treeMap.put("Boat_WarShip_01", "" + btq.dgg.eza().mxn);
        treeMap.put("Boat_WarShip_02", "" + btq.dgg.eza().mxo);
        treeMap.put("Boat_WarShip_03", "" + btq.dgg.eza().mxp);
        treeMap.put("Boat_WarShip_04", "" + btq.dgg.eza().mxq);
        treeMap.put("Boat_Unknown", "" + btq.dgg.eza().mxr);
        treeMap.put("Mount_Horse", "" + btq.dgg.eza().myg);
        treeMap.put("Mount_DeathPig", "" + btq.dgg.eza().myc);
        treeMap.put("Mount_Eradan", "" + btq.dgg.eza().myd);
        treeMap.put("Mount_Garmir", "" + btq.dgg.eza().mye);
        treeMap.put("Mount_ShulganDrage", "" + btq.dgg.eza().myf);
        treeMap.put("Mount_Unknown", "" + btq.dgg.eza().myh);
        treeMap.put("Cannon_Mortar", "" + btq.dgg.eza().mxx);
        treeMap.put("Cannon_Dragon", "" + btq.dgg.eza().mxy);
        treeMap.put("Cannon_Headshot", "" + btq.dgg.eza().mxz);
        treeMap.put("Cannon_Clan", "" + btq.dgg.eza().mya);
        treeMap.put("Cannon_Unknown", "" + btq.dgg.eza().myb);
        treeMap.put("Warhulk_Vileforge", "" + btq.dgg.eza().mxt);
        treeMap.put("Warhulk_Stormhammer", "" + btq.dgg.eza().mxs);
        treeMap.put("Warhulk_SpderScarab", "" + btq.dgg.eza().mxv);
        treeMap.put("Warhulk_BattleArk", "" + btq.dgg.eza().mxu);
        treeMap.put("Warhulk_Unknown", "" + btq.dgg.eza().mxw);
        treeMap.put("NPC_Alfars", "" + btq.dgg.eza().myi);
        treeMap.put("NPC_Humans", "" + btq.dgg.eza().myk);
        treeMap.put("NPC_Orks", "" + btq.dgg.eza().myn);
        treeMap.put("NPC_Dwarves", "" + btq.dgg.eza().myj);
        treeMap.put("NPC_Mahirims", "" + btq.dgg.eza().myl);
        treeMap.put("NPC_Mirdains", "" + btq.dgg.eza().mym);
        treeMap.put("NPC_Unknown", "" + btq.dgg.eza().myo);
        treeMap.put("House_01", "" + btq.dgg.eza().myu);
        treeMap.put("House_02", "" + btq.dgg.eza().myv);
        treeMap.put("House_03", "" + btq.dgg.eza().myw);
        treeMap.put("House_04", "" + btq.dgg.eza().myx);
        treeMap.put("House_Unknown", "" + btq.dgg.eza().myy);
        treeMap.put("House_01_Base", "" + btq.dgg.eza().myp);
        treeMap.put("House_02_Base", "" + btq.dgg.eza().myq);
        treeMap.put("House_03_Base", "" + btq.dgg.eza().myr);
        treeMap.put("House_04_Base", "" + btq.dgg.eza().mys);
        treeMap.put("House_Base_Unknown", "" + btq.dgg.eza().myt);
        treeMap.put("ControlPlatform_Village", "" + btq.dgg.eza().myz);
        treeMap.put("ControlPoint_Village", "" + btq.dgg.eza().mza);
        treeMap.put("ControlPoint_Unknown", "" + btq.dgg.eza().mzb);
        treeMap.put("Stone_Greater", "" + btq.dgg.eza().mze);
        treeMap.put("Stone_Minor", "" + btq.dgg.eza().mzf);
        treeMap.put("Stone_Chaos", "" + btq.dgg.eza().mzc);
        treeMap.put("Stone_ClanCity", "" + btq.dgg.eza().mzg);
        treeMap.put("Stone_ClanHamlet", "" + btq.dgg.eza().mzh);
        treeMap.put("Stone_Unknown", "" + btq.dgg.eza().mzi);
        treeMap.put("GuardTower_City", "" + btq.dgg.eza().mzj);
        treeMap.put("GuardTower_Clan", "" + btq.dgg.eza().mzk);
        treeMap.put("GuardTower_Unknown", "" + btq.dgg.eza().mzl);
        treeMap.put("Chest_Chaos", "" + btq.dgg.eza().mzm);
        treeMap.put("PHouse_Door", "" + btq.dgg.eza().mzn);
        treeMap.put("PHouse_ResourceSpawn", "" + btq.dgg.eza().mzo);
        treeMap.put("PHouse_Props", "" + btq.dgg.eza().mzp);
        treeMap.put("PHouse_TaxPaid", "" + btq.dgg.eza().mzq);
        treeMap.put("PHouse_TaxUnPaid", "" + btq.dgg.eza().mzr);
        treeMap.put("PHouse_WorkStation", "" + btq.dgg.eza().mzs);
        treeMap.put("Teleport_Entrance", "" + btq.dgg.eza().mzt);
        treeMap.put("Teleport_Exit", "" + btq.dgg.eza().mzu);
        treeMap.put("CLAN_Keep", "" + btq.dgg.eza().mzv);
        treeMap.put("CLAN_RES_SPAWN", "" + btq.dgg.eza().mzw);
        treeMap.put("CLAN_WALLS", "" + btq.dgg.eza().mzx);
        treeMap.put("CLAN_WONDERS", "" + btq.dgg.eza().mzy);
        treeMap.put("CLAN_Workstations", "" + btq.dgg.eza().mzz);
        treeMap.put("CLAN_Buildings", "" + btq.dgg.eza().naa);
        treeMap.put("CLAN_Props", "" + btq.dgg.eza().nab);
        treeMap.put("CLAN_Banks", "" + btq.dgg.eza().nac);
        treeMap.put("Resource_Uknown", "" + btq.dgg.eza().nal);
        int n18 = dgg.eyx().size();
        treeMap.put("AINodes", "" + n18);
        n18 = dgg.eyw().size();
        treeMap.put("StreamListeners", "" + n18);
        if (btq.dgg.mwy) {
            treeMap.put("UpdateAI", "true");
        } else {
            treeMap.put("UpdateAI", "false");
        }
        if (btq.dgg.mwz) {
            treeMap.put("UpdatePlayer", "true");
        } else {
            treeMap.put("UpdatePlayer", "false");
        }
        treeMap.put("Frequency", "" + btq.dgg.mxa);
        this.aal(treeMap);
        this.ezk();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }
}

