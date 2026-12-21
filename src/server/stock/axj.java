// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class axj
extends awl {
    public static krk boi = null;

    @Override
    protected void FS() {
        super.FS();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    protected void cU(String string) {
        super.cU(string);
    }

    @Override
    protected void FR() {
        super.FR();
    }

    @Override
    protected void c(Map map2) {
        super.c(map2);
    }

    void ck(SFGUID sFGUID) {
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (boi != null);
        TreeMap treeMap = kvs.cgJ();
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        boolean bl2 = false;
        boolean bl3 = false;
        boolean bl4 = false;
        boolean bl5 = false;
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
        int n18 = 0;
        block8: for (Map.Entry entry : boi.ceZ().entrySet()) {
            bmq bmq2 = (bmq)entry.getValue();
            if (bmq2.getType() == 0) {
                ++n2;
                switch (bmq2.getRace()) {
                    case 1: {
                        if (bmq2.SG() == 1) {
                            ++n16;
                            continue block8;
                        }
                        ++n17;
                        continue block8;
                    }
                    case 2: {
                        if (bmq2.SG() == 1) {
                            ++n10;
                            continue block8;
                        }
                        ++n11;
                        continue block8;
                    }
                    case 3: {
                        if (bmq2.SG() == 1) {
                            ++n6;
                            continue block8;
                        }
                        ++n7;
                        continue block8;
                    }
                    case 4: {
                        if (bmq2.SG() == 1) {
                            ++n12;
                            continue block8;
                        }
                        ++n13;
                        continue block8;
                    }
                    case 5: {
                        if (bmq2.SG() == 1) {
                            ++n14;
                            continue block8;
                        }
                        ++n15;
                        continue block8;
                    }
                    case 6: {
                        if (bmq2.SG() == 1) {
                            ++n8;
                            continue block8;
                        }
                        ++n9;
                        continue block8;
                    }
                }
                ++n18;
                continue;
            }
            if (bmq2.getType() == 1) {
                ++n3;
                continue;
            }
            if (bmq2.getType() == 2) {
                ++n4;
                continue;
            }
            if (bmq2.getType() != 3) continue;
            ++n5;
        }
        treeMap.put("Total_Players", "" + n2);
        treeMap.put("Total_AI", "" + n3);
        treeMap.put("Total_Spawns", "" + n4);
        treeMap.put("Total_Cities", "" + n5);
        treeMap.put("P_Alfar_Male", "" + n16);
        treeMap.put("P_Alfar_Female", "" + n17);
        treeMap.put("P_Dwarf_Male", "" + n10);
        treeMap.put("P_Dwarf_Female", "" + n11);
        treeMap.put("P_Human_Male", "" + n6);
        treeMap.put("P_Human_Female", "" + n7);
        treeMap.put("P_Mahirim_Male", "" + n12);
        treeMap.put("P_Mahirim_Female", "" + n13);
        treeMap.put("P_Mirdain_Male", "" + n14);
        treeMap.put("P_Mirdain_Female", "" + n15);
        treeMap.put("P_Ork_Male", "" + n8);
        treeMap.put("P_Ork_Female", "" + n9);
        treeMap.put("P_Race_Unknown", "" + n18);
        treeMap.put("Boat_Raft_01", "" + axj.boi.cfd().hGy);
        treeMap.put("Boat_Ship_01", "" + axj.boi.cfd().hGz);
        treeMap.put("Boat_Ship_02", "" + axj.boi.cfd().hGA);
        treeMap.put("Boat_Ship_04", "" + axj.boi.cfd().hGB);
        treeMap.put("Boat_Ship_05", "" + axj.boi.cfd().hGC);
        treeMap.put("Boat_Ship_06", "" + axj.boi.cfd().hGD);
        treeMap.put("Boat_Ship_07", "" + axj.boi.cfd().hGE);
        treeMap.put("Boat_WarShip_01", "" + axj.boi.cfd().hGF);
        treeMap.put("Boat_WarShip_02", "" + axj.boi.cfd().hGG);
        treeMap.put("Boat_WarShip_03", "" + axj.boi.cfd().hGH);
        treeMap.put("Boat_WarShip_04", "" + axj.boi.cfd().hGI);
        treeMap.put("Boat_Unknown", "" + axj.boi.cfd().hGJ);
        treeMap.put("Mount_Horse", "" + axj.boi.cfd().hGY);
        treeMap.put("Mount_DeathPig", "" + axj.boi.cfd().hGU);
        treeMap.put("Mount_Eradan", "" + axj.boi.cfd().hGV);
        treeMap.put("Mount_Garmir", "" + axj.boi.cfd().hGW);
        treeMap.put("Mount_ShulganDrage", "" + axj.boi.cfd().hGX);
        treeMap.put("Mount_Unknown", "" + axj.boi.cfd().hGZ);
        treeMap.put("Cannon_Mortar", "" + axj.boi.cfd().hGP);
        treeMap.put("Cannon_Dragon", "" + axj.boi.cfd().hGQ);
        treeMap.put("Cannon_Headshot", "" + axj.boi.cfd().hGR);
        treeMap.put("Cannon_Clan", "" + axj.boi.cfd().hGS);
        treeMap.put("Cannon_Unknown", "" + axj.boi.cfd().hGT);
        treeMap.put("Warhulk_Vileforge", "" + axj.boi.cfd().hGL);
        treeMap.put("Warhulk_Stormhammer", "" + axj.boi.cfd().hGK);
        treeMap.put("Warhulk_SpderScarab", "" + axj.boi.cfd().hGN);
        treeMap.put("Warhulk_BattleArk", "" + axj.boi.cfd().hGM);
        treeMap.put("Warhulk_Unknown", "" + axj.boi.cfd().hGO);
        treeMap.put("NPC_Alfars", "" + axj.boi.cfd().hHa);
        treeMap.put("NPC_Humans", "" + axj.boi.cfd().hHc);
        treeMap.put("NPC_Orks", "" + axj.boi.cfd().hHf);
        treeMap.put("NPC_Dwarves", "" + axj.boi.cfd().hHb);
        treeMap.put("NPC_Mahirims", "" + axj.boi.cfd().hHd);
        treeMap.put("NPC_Mirdains", "" + axj.boi.cfd().hHe);
        treeMap.put("NPC_Unknown", "" + axj.boi.cfd().hHg);
        treeMap.put("House_01", "" + axj.boi.cfd().hHm);
        treeMap.put("House_02", "" + axj.boi.cfd().hHn);
        treeMap.put("House_03", "" + axj.boi.cfd().hHo);
        treeMap.put("House_04", "" + axj.boi.cfd().hHp);
        treeMap.put("House_Unknown", "" + axj.boi.cfd().hHq);
        treeMap.put("House_01_Base", "" + axj.boi.cfd().hHh);
        treeMap.put("House_02_Base", "" + axj.boi.cfd().hHi);
        treeMap.put("House_03_Base", "" + axj.boi.cfd().hHj);
        treeMap.put("House_04_Base", "" + axj.boi.cfd().hHk);
        treeMap.put("House_Base_Unknown", "" + axj.boi.cfd().hHl);
        treeMap.put("ControlPoint_Village", "" + axj.boi.cfd().hHr);
        treeMap.put("ControlPoint_Unknown", "" + axj.boi.cfd().hHs);
        treeMap.put("Stone_Greater", "" + axj.boi.cfd().hHu);
        treeMap.put("Stone_Chaos", "" + axj.boi.cfd().hHt);
        treeMap.put("Stone_ClanCity", "" + axj.boi.cfd().hHv);
        treeMap.put("Stone_ClanHamlet", "" + axj.boi.cfd().hHw);
        treeMap.put("Stone_Unknown", "" + axj.boi.cfd().hHx);
        treeMap.put("GuardTower_City", "" + axj.boi.cfd().hHy);
        treeMap.put("GuardTower_Clan", "" + axj.boi.cfd().hHz);
        treeMap.put("GuardTower_Unknown", "" + axj.boi.cfd().hHA);
        treeMap.put("Chest_Chaos", "" + axj.boi.cfd().hHB);
        treeMap.put("PHouse_Door", "" + axj.boi.cfd().hHC);
        treeMap.put("PHouse_ResourceSpawn", "" + axj.boi.cfd().hHD);
        treeMap.put("PHouse_Props", "" + axj.boi.cfd().hHE);
        treeMap.put("PHouse_TaxPaid", "" + axj.boi.cfd().hHF);
        treeMap.put("PHouse_TaxUnPaid", "" + axj.boi.cfd().hHG);
        treeMap.put("PHouse_WorkStation", "" + axj.boi.cfd().hHH);
        treeMap.put("Teleport_Entrance", "" + axj.boi.cfd().hHI);
        treeMap.put("Teleport_Exit", "" + axj.boi.cfd().hHJ);
        treeMap.put("CLAN_Keep", "" + axj.boi.cfd().hHK);
        treeMap.put("CLAN_RES_SPAWN", "" + axj.boi.cfd().hHL);
        treeMap.put("CLAN_WALLS", "" + axj.boi.cfd().hHM);
        treeMap.put("CLAN_WONDERS", "" + axj.boi.cfd().hHN);
        treeMap.put("CLAN_Workstations", "" + axj.boi.cfd().hHO);
        treeMap.put("CLAN_Buildings", "" + axj.boi.cfd().hHP);
        treeMap.put("CLAN_Props", "" + axj.boi.cfd().hHQ);
        treeMap.put("CLAN_Banks", "" + axj.boi.cfd().hHR);
        treeMap.put("Resource_Uknown", "" + axj.boi.cfd().hIa);
        int n19 = boi.cfb().size();
        treeMap.put("AINodes", "" + n19);
        n19 = boi.cfa().size();
        treeMap.put("StreamListeners", "" + n19);
        if (axj.boi.kID) {
            treeMap.put("UpdateAI", "true");
        } else {
            treeMap.put("UpdateAI", "false");
        }
        if (axj.boi.kIE) {
            treeMap.put("UpdatePlayer", "true");
        } else {
            treeMap.put("UpdatePlayer", "false");
        }
        treeMap.put("Frequency", "" + axj.boi.kIF);
        this.c(treeMap);
        this.FS();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }
}

