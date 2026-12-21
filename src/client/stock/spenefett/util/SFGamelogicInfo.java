// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager.SFLawLessTilesConfig;
import spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager.SFNewbieTilesConfig;
import spenefett.gamelogic.framework.clientcontrol.regions.SFRegion;
import spenefett.gamelogic.framework.clientcontrol.regions.SFRegionTilesConfig;
import spenefett.gamelogic.framework.market.SFMarketRegionExemptionConfig;
import spenefett.gamelogic.framework.object.SFMasteryCraftingConfig;
import spenefett.gamelogic.framework.object.bestiary.SFBestiaryConfig;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.gamelogic.framework.object.city.SFRaceFactionCityConfig;
import spenefett.gamelogic.framework.object.city.faction.SFFactionSiegeConfig;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterConfig;
import spenefett.gamelogic.framework.object.factionwar.SFFactionWarScoreConfig;
import spenefett.gamelogic.framework.object.playervillage.config.SFDamageBasedPlayerVillageConfig;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gamelogic.framework.object.resource.SFMapLootAlwaysShownConfig;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gamelogic.framework.object.territory.SFTerritoryMapConfig;
import spenefett.gamelogic.framework.skins.SFSkinCatalogConfig;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFListItemTree;
import spenefett.util.SFListItemTree$TreeTypes;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.gui.darkfall.quest.SFQuestTarget;

public class SFGamelogicInfo {
    public static final String btbp = "new_gm";
    public static final String btbq = "new_char";
    public static final String cyjj = "new_char_tutorial";
    public static final String btbr = "all";
    private static final int btbs = 0;
    private static final int btbt = 1;
    private static final int btbu = 2;
    private static final int btbv = 3;
    private static final int btbw = 4;
    private static final int btbx = 5;
    private static final int btby = 6;
    private static SFListItemTree[] btbz = new SFListItemTree[7];
    private static Map ybp = null;
    private static Map yii = null;
    private static Map btca = null;
    private static Map btcb = null;
    private static Map btcc = null;
    private static Map nmg = null;
    private static Map btcd = null;
    private static Map btce = null;
    private static Map btcf = null;
    private static Map btcg = null;
    private static Map btch = null;
    private static Map btci = null;
    private static Map btcj = null;
    private static Map btck = null;
    private static Map btcl = null;
    private static Map btcm = null;
    private static Map btcn = null;
    private static Map bipx = null;
    private static Map btco = null;
    private static Map btcp = null;
    private static Map bitq = null;
    private static Map btcq = null;
    private static Map btcr = null;
    private static Map btcs = null;
    private static List nhr = null;
    private static Map btct = null;
    private static Map btcu = null;
    private static Map[] btcv = null;
    private static Map bnhl = null;
    private static Map bnhm = null;
    private static Map btcw = null;
    private static Map btcx = null;
    private static Map btcy = null;
    private static Map btcz = null;
    private static Map btda = null;
    private static Map gzq = null;
    private static Map btdb = null;
    private static Map btdc = null;
    private static Map btdd = null;
    private static Map btde = null;
    private static Map btdf = null;
    private static SFChatEntryConfig btdg = null;
    public static bkw btdh = null;
    public static List btdi = null;
    private static Map btdj = null;
    private static Map btdk = null;
    private static Map btdl = null;
    private static Map btdm = null;
    private static Map btdn = null;
    private static Map btdo = null;
    private static Map kyi = null;
    private static Map twb = null;
    private static Map btdp = null;
    private static Map btdq = null;
    private static dyi btdr = null;
    private static final eal btds = new eal();
    private static Map btdt = null;
    private static List btdu = null;
    private static qux cjmf = null;
    private static List ccth = null;
    private static pzm cdea = null;
    private static SFBestiaryConfig cyjk = null;
    private static Map btdv = null;
    private static Map btdw = null;
    private static Map btdx = null;
    private static Set btdy = null;
    private static Map btdz = null;
    private static Map btea = null;
    private static Map bteb = null;
    private static Map btec = null;
    private static SortedMap bted = null;
    private static SortedMap btee = null;
    private static Map btef = null;
    private static Map bteg = null;
    private static SFQuestTarget bteh = null;
    private static SFLawLessTilesConfig evt = null;
    private static SFNewbieTilesConfig btei = null;
    private static SFRegionTilesConfig btej = null;
    private static SFMarketRegionExemptionConfig cknb = null;
    private static SFMapLootAlwaysShownConfig cyjl = null;
    private static SFSkinCatalogConfig clco = null;
    private static SFTerritoryMapConfig cdvz = null;
    private static bag btek = null;
    public static Set btel = new HashSet<String>(Arrays.asList(bmc.kve));
    public static Set btem = new HashSet<String>(Arrays.asList(bmc.kvd));
    public static Set bten = new HashSet<String>(Arrays.asList(bmc.kvc));
    private static SFDamageBasedPlayerVillageConfig bteo;
    public static ccr btep;
    public static qwv cjva;
    private static SFRaceFactionCityConfig bteq;
    private static final SFFactionWarScoreConfig cyjm;
    private static final rqc cyjn;
    private static final SFFactionQuartermasterConfig cyjo;
    private static final SFFactionSiegeConfig cyjp;
    private static SFMasteryCraftingConfig bter;
    private static SFPveMasteryConfig ciqr;
    private static SFSlayerConfig cyjq;
    private static List btes;
    private static final SFGamelogicInfo btet;
    private static long ciqs;
    private static long ciqt;
    private static long cyjr;
    private static long cyjs;

    public static void keg() {
        btdr.keg();
    }

    private static Set sbt() {
        Set set2 = ner.rzl();
        if (set2.isEmpty()) {
            for (int i = 0; i < amj.ezy.length; ++i) {
                set2.add(amj.ezy[i].toLowerCase());
            }
        }
        return set2;
    }

    private SFGamelogicInfo() {
        SFGamelogicInfo.btbz[0] = new SFListItemTree(SFListItemTree$TreeTypes.ACTION_TREE, true);
        SFGamelogicInfo.btbz[1] = new SFListItemTree(SFListItemTree$TreeTypes.EFFECT_TREE, true);
        SFGamelogicInfo.btbz[2] = new SFListItemTree(SFListItemTree$TreeTypes.FUNCTION_TREE, true);
        SFGamelogicInfo.btbz[3] = new SFListItemTree(SFListItemTree$TreeTypes.OBJECT_TREE, true);
        SFGamelogicInfo.btbz[4] = new SFListItemTree(SFListItemTree$TreeTypes.RESOURCE_TREE, true);
        SFGamelogicInfo.btbz[5] = new SFListItemTree(SFListItemTree$TreeTypes.SKILL_TREE, true);
        SFGamelogicInfo.btbz[6] = new SFListItemTree(SFListItemTree$TreeTypes.SKILL_LAYOUT_TREE, true);
        ybp = ner.rzk();
        yii = ner.rzk();
        btca = ner.rzk();
        btcb = ner.rzk();
        btcc = ner.rzk();
        nmg = ner.rzk();
        btcd = ner.rzk();
        btce = ner.rzk();
        btcf = ner.rzk();
        btcg = ner.rzk();
        btch = ner.rzk();
        btci = ner.rzk();
        btcj = ner.rzk();
        btck = ner.rzk();
        btcl = ner.rzk();
        btcm = ner.rzk();
        btcn = ner.rzk();
        bipx = ner.rzk();
        btco = ner.rzk();
        btcp = ner.rzk();
        bitq = ner.rzk();
        btcq = ner.rzk();
        btcr = ner.rzk();
        btcs = ner.rzk();
        lsa lsa2 = lsa.qnk();
        nhr = lsa2.qnm();
        btct = ner.rzk();
        btcu = ner.rzk();
        btcv = new Map[19];
        int n = btcv.length;
        for (int i = 0; i < n; ++i) {
            SFGamelogicInfo.btcv[i] = ner.rzk();
        }
        bnhl = ner.rzk();
        bnhm = ner.rzk();
        btcw = ner.rzk();
        btcx = ner.rzk();
        btcy = ner.rzk();
        btcz = ner.rzk();
        btda = ner.rzk();
        gzq = ner.rzk();
        btdb = ner.rzk();
        btdc = ner.rzk();
        btdd = ner.rzk();
        btde = ner.rzk();
        btdf = new HashMap();
        btdj = ner.rzk();
        btdg = new SFChatEntryConfig();
        btdh = new bkw();
        btdi = ner.rzj();
        btdk = ner.rzk();
        btdl = ner.rzk();
        btdm = ner.rzk();
        btdn = ner.rzk();
        btdo = ner.rzk();
        kyi = new sms();
        twb = ner.rzk();
        btdq = ner.rzk();
        evt = new SFLawLessTilesConfig();
        btei = new SFNewbieTilesConfig();
        btej = new SFRegionTilesConfig();
        cknb = new SFMarketRegionExemptionConfig();
        cyjl = new SFMapLootAlwaysShownConfig();
        clco = new SFSkinCatalogConfig();
        bteq = new SFRaceFactionCityConfig();
        bter = new SFMasteryCraftingConfig();
        ciqr = new SFPveMasteryConfig();
        cyjq = new SFSlayerConfig();
        btdp = ner.rzk();
        btdr = new dyi();
        btdt = ner.rzk();
        btdz = new HashMap();
        btdv = ner.rzk();
        btdw = ner.rzk();
        btdx = ner.rzk();
        btdy = ner.rzl();
        btea = ner.rzk();
        bteb = ner.rzk();
        btec = ner.rzk();
        bted = ner.rzr();
        btee = ner.rzr();
        bteh = new SFQuestTarget();
        btef = ner.rzk();
        bteg = ner.rzk();
        bteo = new SFDamageBasedPlayerVillageConfig();
        btek = new bag();
    }

    public static SFListItemTree sbu() {
        return btbz[0];
    }

    public static SFListItemTree sbv() {
        return btbz[1];
    }

    public static SFListItemTree sbw() {
        return btbz[2];
    }

    public static SFListItemTree sbx() {
        return btbz[3];
    }

    public static SFListItemTree sby() {
        return btbz[4];
    }

    public static SFListItemTree sbz() {
        return btbz[5];
    }

    public static SFListItemTree sca() {
        return btbz[6];
    }

    public static Map scb() {
        return ybp;
    }

    public static Map jde() {
        return yii;
    }

    public static Map scc() {
        return btca;
    }

    public static Map scd() {
        return btcb;
    }

    public static Map sce() {
        return btcc;
    }

    public static Map scf() {
        return nmg;
    }

    public static Map scg() {
        return btcd;
    }

    public static Map sch() {
        return btcn;
    }

    public static Map sci() {
        return bipx;
    }

    public static Map scj() {
        return btco;
    }

    public static Map sck() {
        return btef;
    }

    public static Map scl() {
        return bteg;
    }

    public static Map scm() {
        return btcp;
    }

    public static Map scn() {
        return bitq;
    }

    public static Map sco() {
        return btcq;
    }

    public static Map scp() {
        return btcr;
    }

    public static Map scq() {
        return btcs;
    }

    public static List qnm() {
        return nhr;
    }

    public static Map scr() {
        return btct;
    }

    public static Map scs() {
        return btcu;
    }

    public static Map[] sct() {
        return btcv;
    }

    public static Map dxa(int n) {
        int n2 = SFResourceConstants.bsi(n);
        if (n2 < 0 || n2 >= btcv.length) {
            return null;
        }
        if (btcv[n2] == null) {
            return null;
        }
        return btcv[n2];
    }

    public static Map scu() {
        return bnhl;
    }

    public static Map scv() {
        return bnhm;
    }

    public static Map scw() {
        return btcw;
    }

    public static Map scx() {
        return btcx;
    }

    public static Map scy() {
        return btcy;
    }

    public static Map scz() {
        return btcz;
    }

    public static Map sda() {
        return btda;
    }

    public static Map sdb() {
        return gzq;
    }

    public static Map sdc() {
        return btdb;
    }

    public static Map sdd() {
        return btdc;
    }

    public static Map sde() {
        return btdd;
    }

    public static Map sdf() {
        return btde;
    }

    public static Map sdg() {
        return btdf;
    }

    public static Map sdh() {
        return btdj;
    }

    public static SFChatEntryConfig sdi() {
        return btdg;
    }

    public static Map sdj() {
        return btdk;
    }

    public static Map sdk() {
        return btdl;
    }

    public static bag sdl() {
        return btek;
    }

    public static Map sdm() {
        return btdm;
    }

    public static Map sdn() {
        return btdn;
    }

    public static Map sdo() {
        return btdq;
    }

    public static cfm dxb(int n) {
        return (cfm)((Object)btbz[4].dxj(n));
    }

    public static cfn dxc(int n) {
        return (cfn)((Object)btbz[5].dxj(n));
    }

    public static Map sdp() {
        return btce;
    }

    public static Map sdq() {
        return btdt;
    }

    public static List sdr() {
        return btdu;
    }

    public static void afg(List list) {
        btdu = list;
    }

    public static qux vtk() {
        return cjmf;
    }

    public static void aaa(qux qux2) {
        cjmf = qux2;
    }

    public static List urq() {
        return ccth;
    }

    public static void ahr(List list) {
        ccth = list;
    }

    public static SFBestiaryConfig yrk() {
        return cyjk;
    }

    public static void aaa(SFBestiaryConfig sFBestiaryConfig) {
        cyjk = sFBestiaryConfig;
    }

    public static pzm umq() {
        return cdea;
    }

    public static void aaa(pzm pzm2) {
        cdea = pzm2;
    }

    public static Map sds() {
        return btdz;
    }

    public static Map sdt() {
        return btcg;
    }

    public static Map sdu() {
        return btcf;
    }

    public static Map sdv() {
        return btdo;
    }

    public static Map sdw() {
        return kyi;
    }

    public static void agf(String string, String string2) {
        if (!(kyi instanceof sms)) {
            return;
        }
        if (string == null || !"ff32".equalsIgnoreCase(string)) {
            nhv.aav(4, "SFGamelogicInfo", "setIslandTileName() ignoring IslandDisplayName on tile " + string + " - only the tutorial island's tile (ff32) has one");
            return;
        }
        ((sms)SFGamelogicInfo.kyi).cyju = string2;
    }

    public static SFRaceFactionCityConfig sdx() {
        return bteq;
    }

    public static SFMasteryCraftingConfig sdy() {
        return bter;
    }

    public static SFSlayerConfig yrl() {
        long l = System.currentTimeMillis();
        if (l - cyjr >= 10000L) {
            cyjr = l;
            try {
                File file = new File("xml-files/gamelogicinfo/slayerconfig.xml");
                if (file.exists()) {
                    long l2 = file.lastModified();
                    if (cyjs == 0L) {
                        cyjs = l2;
                    } else if (l2 != cyjs) {
                        cyjs = l2;
                        SFSlayerConfig sFSlayerConfig = (SFSlayerConfig)lri.aaa(file.getPath(), SFSlayerConfig.class, new Class[0]);
                        if (sFSlayerConfig != null) {
                            cyjq.copy(sFSlayerConfig);
                            nhv.aav(3, "SFGamelogicInfo", "getSlayerConfig() Hot-reloaded slayerconfig.xml");
                        }
                    }
                }
            }
            catch (Exception exception) {
                nhv.aav(5, "SFGamelogicInfo", "getSlayerConfig() Hot-reload failed: " + String.valueOf(exception));
            }
        }
        return cyjq;
    }

    public static SFPveMasteryConfig vlv() {
        long l = System.currentTimeMillis();
        if (l - ciqs >= 10000L) {
            ciqs = l;
            try {
                File file = new File("xml-files/gamelogicinfo/pvemasteryconfig.xml");
                if (file.exists()) {
                    long l2 = file.lastModified();
                    if (ciqt == 0L) {
                        ciqt = l2;
                    } else if (l2 != ciqt) {
                        ciqt = l2;
                        SFPveMasteryConfig sFPveMasteryConfig = (SFPveMasteryConfig)lri.aaa(file.getPath(), SFPveMasteryConfig.class, new Class[0]);
                        if (sFPveMasteryConfig != null) {
                            ciqr.copy(sFPveMasteryConfig);
                            nhv.aav(3, "SFGamelogicInfo", "getPveMasteryConfig() Hot-reloaded pvemasteryconfig.xml: " + String.valueOf(ciqr));
                        }
                    }
                }
            }
            catch (Exception exception) {
                nhv.aav(5, "SFGamelogicInfo", "getPveMasteryConfig() Hot-reload failed: " + String.valueOf(exception));
            }
        }
        return ciqr;
    }

    public static boolean aaa(SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating, boolean bl) {
        if (!bter.isCapitalCityTileAllowed() && sFGamelogicInfo$TileRating.ordinal() == SFGamelogicInfo$TileRating.CAPITAL_NPC.ordinal()) {
            return false;
        }
        if (!bter.isNPCCityTileAllowed() && sFGamelogicInfo$TileRating.ordinal() == SFGamelogicInfo$TileRating.LAWFUL_NPC.ordinal()) {
            return false;
        }
        if (sFGamelogicInfo$TileRating.isLawful()) {
            if (!bter.isLawfulTileAllowed()) {
                return false;
            }
            if (!bter.isRaceFactionCityAllowed() && bl) {
                return false;
            }
        }
        return true;
    }

    public static SFDamageBasedPlayerVillageConfig sdz() {
        return bteo;
    }

    public static SFFactionWarScoreConfig yrm() {
        return cyjm;
    }

    public static rqc yrn() {
        return cyjn;
    }

    public static SFFactionQuartermasterConfig yro() {
        return cyjo;
    }

    public static SFFactionSiegeConfig yrp() {
        return cyjp;
    }

    public static SFGamelogicInfo$TileRating ajq(SFVector3 sFVector3) {
        ngk ngk2 = SFDarkfallConfig.ajg(sFVector3);
        return SFGamelogicInfo.aab(ngk2, sFVector3);
    }

    public static SFGamelogicInfo$TileRating aab(ngk ngk2, SFVector3 sFVector3) {
        String string = SFDarkfallConfig.aag(ngk2).toLowerCase();
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo$TileRating.LAWFUL;
        if (SFGamelogicInfo.crz(string)) {
            sFGamelogicInfo$TileRating = SFGamelogicInfo$TileRating.CAPITAL;
        } else if (evt.getLawLessTiles().contains(string)) {
            sFGamelogicInfo$TileRating = SFGamelogicInfo$TileRating.LAWLESS;
        }
        return sFGamelogicInfo$TileRating;
    }

    private static boolean crz(String string) {
        if (!SFGamelogicInfo.sev().getNewbieTiles().contains(string)) {
            return false;
        }
        return !"ff32".equalsIgnoreCase(string) || rep.wmo();
    }

    public static SFGamelogicInfo$TileRating brb(String string) {
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo$TileRating.LAWFUL;
        if (SFGamelogicInfo.crz(string)) {
            sFGamelogicInfo$TileRating = SFGamelogicInfo$TileRating.CAPITAL;
        } else if (evt.getLawLessTiles().contains(string)) {
            sFGamelogicInfo$TileRating = SFGamelogicInfo$TileRating.LAWLESS;
        }
        return sFGamelogicInfo$TileRating;
    }

    public static String ajr(SFVector3 sFVector3) {
        if (btes.contains(SFGamelogicInfo.ajt(sFVector3).skg().toLowerCase())) {
            return "Sewers";
        }
        return "Dungeon";
    }

    public static String ajs(SFVector3 sFVector3) {
        ngk ngk2 = SFDarkfallConfig.ajg(sFVector3);
        nkl nkl2 = SFGamelogicInfo.aai(ngk2);
        return nkl2.getDisplayName();
    }

    public static nkl ajt(SFVector3 sFVector3) {
        ngk ngk2 = SFDarkfallConfig.ajg(sFVector3);
        return SFGamelogicInfo.aai(ngk2);
    }

    public static nkl aai(ngk ngk2) {
        String string = SFDarkfallConfig.aag(ngk2);
        String string2 = (String)kyi.get(SFDarkfallConfig.aag(ngk2).toLowerCase());
        nkl nkl2 = new nkl();
        nkl2.btb(string);
        nkl2.setDisplayName(string2);
        nkl2.aaj(ngk2);
        return nkl2;
    }

    public static Map sea() {
        return twb;
    }

    public static Map seb() {
        return btdp;
    }

    public static azm brc(String string) {
        for (azm azm2 : nmg.values()) {
            if (!azm2.Name.equalsIgnoreCase(string)) continue;
            return azm2;
        }
        return null;
    }

    public static dyi sec() {
        return btdr;
    }

    public static eal sed() {
        return btds;
    }

    public static List see() {
        return btds.kid();
    }

    public static Map sef() {
        return btdv;
    }

    public static Map seg() {
        return btdw;
    }

    public static Map seh() {
        return btdx;
    }

    public static Set sei() {
        return btdy;
    }

    public static Map sej() {
        return btea;
    }

    public static final Map sek() {
        return btch;
    }

    public static final Map sel() {
        return btci;
    }

    public static Map sem() {
        return bteb;
    }

    public static Map sen() {
        return bted;
    }

    public static Map seo() {
        return btee;
    }

    public static Map sep() {
        return btec;
    }

    public static final Map seq() {
        return btcj;
    }

    public static final Map ser() {
        return btck;
    }

    public static final Map ses() {
        return btcl;
    }

    public static SFQuestTarget set() {
        return bteh;
    }

    public static SFLawLessTilesConfig seu() {
        return evt;
    }

    public static SFNewbieTilesConfig sev() {
        return btei;
    }

    public static SFRegionTilesConfig sew() {
        return btej;
    }

    public static SFMarketRegionExemptionConfig wag() {
        return cknb;
    }

    public static SFMapLootAlwaysShownConfig yrq() {
        return cyjl;
    }

    public static SFSkinCatalogConfig weh() {
        return clco;
    }

    public static SFTerritoryMapConfig utf() {
        return cdvz;
    }

    public static void aai(SFTerritoryMapConfig sFTerritoryMapConfig) {
        cdvz = sFTerritoryMapConfig;
    }

    public static SFRegion aju(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return null;
        }
        ngk ngk2 = SFDarkfallConfig.ajg(sFVector3);
        if (ngk2 == null) {
            return null;
        }
        String string = SFDarkfallConfig.aag(ngk2);
        if (string == null) {
            return null;
        }
        return btej.getClanRegionForTile(string);
    }

    public static final Map sex() {
        return btcm;
    }

    public static String dxd(int n) {
        Object object;
        dem dem2 = (dem)SFGamelogicInfo.scu().get(n);
        if (dem2 != null && (object = dem2.adl(1328)) != null) {
            return ((agi)object).aqc();
        }
        object = SFGamelogicInfo.sby().dww(n);
        if (object == null) {
            nhv.acz("SFGamelogicInfo", "getDisplayNameFromAttributesOrElseResourceName() Resource name and display name not found");
            return String.valueOf(n);
        }
        return object;
    }

    public static ccr sey() {
        return btep;
    }

    public static qwv vva() {
        return cjva;
    }

    static {
        btep = new ccr();
        cjva = new qwv();
        bteq = null;
        cyjm = new SFFactionWarScoreConfig();
        cyjn = new rqc();
        cyjo = new SFFactionQuartermasterConfig();
        cyjp = new SFFactionSiegeConfig();
        bter = null;
        ciqr = null;
        cyjq = null;
        btes = Arrays.asList("u19", "v13", "n23", "h18", "j12", "p09");
        btet = new SFGamelogicInfo();
        ciqs = 0L;
        ciqt = 0L;
        cyjr = 0L;
        cyjs = 0L;
    }
}

