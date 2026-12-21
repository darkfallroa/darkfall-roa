// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import spenefett.gamelogic.framework.clientcontrol.SFCharacterConnectionManager$States;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class SFDarkfallConfig {
    public static final boolean bphs = false;
    public static final boolean cjqq = true;
    public static final boolean cxib = true;
    public static final boolean cxic = true;
    public static final boolean bpht = false;
    public static final boolean bphu = true;
    public static final int bphv = 150;
    public static final boolean bphw = true;
    public static final boolean bphx = false;
    public static final double bphy = 3.0;
    public static final float bphz = 500.0f;
    public static final boolean bpia = true;
    public static final boolean bpib = false;
    public static final boolean bpic = true;
    public static final boolean bpid = true;
    public static final boolean bpie = true;
    public static final boolean bpif = true;
    public static final boolean bpig = true;
    public static boolean bpih = true;
    public static boolean bpii = false;
    public static int cxid = 0;
    public static boolean ckhn = false;
    public static boolean ckho = false;
    public static boolean bpij = true;
    public static boolean bpik = false;
    public static boolean bpil = false;
    public static boolean bpim = true;
    public static final String bpin = "terrain_[a-zA-Z][a-fA-F]{0,1}[0-9]{2}";
    public static final String bpio = "terrain_";
    public static final String bpip = "[a-zA-Z][a-fA-F]{0,1}[0-9]{2}";
    public static final String bpiq = "[a-zA-Z][a-fA-F]{0,1}[0-9]{2}_dungeon[0-9]{1,2}";
    public static final String bpir = "DFLauncherBindstone";
    public static final String bpis = "filtered_";
    public static String dfh;
    public static boolean bpit;
    public static final boolean bpiu = true;
    public static boolean bpiv;
    public static boolean bpiw;
    public static boolean bpix;
    public static boolean bpiy;
    public static SFPlayerAccessLevelType dep;
    public static boolean cipu;
    public static boolean bpiz;
    public static int bpja;
    public static int bpjb;
    public static float bpjc;
    public static float cxie;
    public static boolean bpjd;
    public static final int bpje = 1;
    public static final int bpjf = 3;
    public static final int bpjg = 4;
    public static final int bpjh = 1024;
    public static final int bpji = 5000;
    public static final int bpjj = 7000;
    public static int abkw;
    public static int abkx;
    public static int bpjk;
    public static int bpjl;
    public static int bpjm;
    public static int bixd;
    public static final boolean bpjn;
    public static int bpjo;
    public static int bpjp;
    public static final int bpjq;
    public static final String bpjr = "Online";
    public static final int bpjs;
    public static final String bpjt = "Offline";
    public static final int bpju = 15;
    public static final int bpjv = 15;
    private static Map bpjw;
    private static final Set ciej;
    public static int bpjx;
    private static final double bpjy = 2.0;
    public static final float bpjz = 5.0E-6f;
    public static final double bpka = (double)5.0E-15f;
    public static final double bpkb = 39.3700787;
    public static final double bpkc = 1.0;
    public static final double bpkd = 78.7401574;
    public static final ngl bpke;
    public static final SFSize bpkf;
    public static final SFVector3 bpkg;
    public static final float bpkh = -1000.0f;
    public static final SFVector3 bpki;
    public static final SFVector3 bpkj;
    public static final SFVector3 bpkk;
    public static float bpkl;
    public static float bpkm;
    public static final boolean bpkn = false;
    public static final String bpko = "OPEN_FILE:";
    public static boolean bpkp;
    public static boolean bpkq;
    public static String bpkr;
    public static String bpks;
    public static boolean bpkt;
    public static boolean bpku;
    public static boolean bpkv;
    public static boolean aat;
    public static boolean bpkw;
    public static SFGUID aom;
    public static boolean bpkx;
    public static boolean bpky;
    public static boolean bpkz;
    public static boolean bpla;
    public static boolean bplb;
    public static boolean bplc;
    public static boolean bpld;
    public static boolean bple;
    public static boolean bplf;
    public static boolean cxif;
    public static boolean ccgl;
    public static boolean cipv;
    public static boolean bplg;
    public static boolean bplh;
    public static boolean bpli;
    public static boolean bplj;
    public static boolean bplk;
    public static boolean bpll;
    public static boolean bplm;
    public static boolean bpln;
    public static boolean bplo;
    public static SFGUID acji;
    public static boolean bplp;
    public static final int bplq = 0;
    public static final int bplr = 1;
    public static final int bpls = 2;
    public static final int bplt = 3;
    public static final int bplu = 4;
    public static final int bplv = 5;
    public static final int bplw = 6;
    public static final int bplx = 7;
    public static final int bply = 8;
    public static final int bplz = 9;
    public static final int bpma = 10;
    public static final int bpmb = 11;
    public static final int bpmc = 12;
    public static final int bpmd = 13;
    public static final int bpme = 14;
    public static final int bpmf = 15;
    public static final int bpmg = 20;
    public static int bpmh;
    public static String bpmi;
    public static String bpmj;
    public static final String bpmk = "alignment.xml";
    public static final String bpml = "actiontree.xml";
    public static final String bpmm = "attachpoints.xml";
    public static final String bpmn = "attribute harvester rules.xml";
    public static final String bpmo = "collisionschemeinfolist.xml";
    public static final String bpmp = "collisionschemeinfolist_for_monsters.xml";
    public static final String bpmq = "DefaultInputSettings.xml";
    public static final String bpmr = "effecttree.xml";
    public static final String bpms = "emote_commands.xml";
    public static final String bpmt = "object_library.xml";
    public static final String bpmu = "functiontree.xml";
    public static final String bpmv = "InputSettings.xml";
    public static final String bpmw = "inventory_monster.xml";
    public static final String bpmx = "Inventory_player.xml";
    public static final String bpmy = "logicobject_library.xml";
    public static final String bpmz = "missileinfolist.xml";
    public static final String bpna = "cannoninfolist.xml";
    public static final String bpnb = "deployableobjectdefinitions.xml";
    public static final String bpnc = "structuresinfolist.xml";
    public static final String bpnd = "houseinfolist.xml";
    public static final String bpne = "cityelementaddoninfolist.xml";
    public static final String bpnf = "damagebasedplayervillageconfig.xml";
    public static final String cxig = "factionwarscoreconfig.xml";
    public static final String cxih = "factionquartermaster.xml";
    public static final String cxii = "factionsiegeconfig.xml";
    public static final String bpng = "durabilitylossongankconfiguration.xml";
    public static final String cjuv = "itemdurabilityconfiguration.xml";
    public static final String bpnh = "racefactioncityconfig.xml";
    public static final String bpni = "masterycraftingconfig.xml";
    public static final String cipw = "pvemasteryconfig.xml";
    public static final String cxij = "slayerconfig.xml";
    public static final String bpnj = "structtemplate.xml";
    public static final String bpnk = "fortresssystemtypeinfo.xml";
    public static final String bpnl = "traderoutesystemtypeinfo.xml";
    public static final String bpnm = "mineinfolist.xml";
    public static final String bpnn = "mineinfotemplate.xml";
    public static final String bpno = "watervesselinfolist.xml";
    public static final String bpnp = "landvehicleinfolist.xml";
    public static final String bpnq = "objectfunctionmapping.xml";
    public static final String bpnr = "objecttree.xml";
    public static final String bpns = "chatlogconfig.xml";
    public static final String bpnt = "chatfilters.xml";
    public static final String bpnu = "chatcolors.xml";
    public static final String bpnv = "dynamiclootinfo.xml";
    public static final String bpnw = "worldeventconfig.xml";
    public static final String cxik = "triggervolumes.xml";
    public static final String cjmd = "beneaththerrootsconfig.xml";
    public static final String cctd = "nodevaults.xml";
    public static final String cdaz = "clantasks.xml";
    public static final String cxil = "bestiaryconfig.xml";
    public static final String bpnx = "obeliskspawninginfo.xml";
    public static final String bpny = "effectmodifierinfo.xml";
    public static final String bpnz = "globalloot.xml";
    public static final String bpoa = "globalevents.xml";
    public static final String bpob = "trackflaginfolist.xml";
    public static final String bpoc = "effecttospecialeffect.xml";
    public static final String bpod = "eventtospecialeffect.xml";
    public static final String bpoe = "paperdoll masterfile.xml";
    public static final String bpof = "crafting recipes_masterfile.xml";
    public static final String bpog = "RecipesEnchanting.xml";
    public static final String bpoh = "reflectedclasses.xml";
    public static final String bpoi = "resourceattributeinfo.xml";
    public static final String bpoj = "resourcevendorinfo.xml";
    public static final String bpok = "workstationinfo.xml";
    public static final String bpol = "specialeffects.xml";
    public static final String bpom = "specialeffects_1air_arc_em_fm_gm.xml";
    public static final String bpon = "specialeffects_2lm_nm_sc_wat_wc.xml";
    public static final String bpoo = "specialeffecttree.xml";
    public static final String bpop = "resourcetree.xml";
    public static final String bpoq = "gamelogicfunctionrules.xml";
    public static final String bpor = "skillblockinggroups.xml";
    public static final String bpos = "skillextensions.xml";
    public static final String bpot = "skillfunctionrules.xml";
    public static final String bpou = "skilllayouttree.xml";
    public static final String bpov = "tips.xml";
    public static final String bpow = "skilltree.xml";
    public static final String bpox = "defaultboughtskilllevels.xml";
    public static final String bpoy = "stateobjectdefinitions.xml";
    public static final String bpoz = "resourceharvestinginfolist.xml";
    public static final String bppa = "movableobjectsresourceharvestinginfo.xml";
    public static final String bppb = "skillrelationsets.xml";
    public static final String bppc = "skilltrainingrules.xml";
    public static final String cgln = "skilltags.xml";
    public static final String bppd = "targetgroups.xml";
    public static final String bppe = "timesteplists.xml";
    public static final String bppf = "throwableweaponinfolist.xml";
    public static final String bppg = "weaponpropertylist.xml";
    public static final String bpph = "weaponmagnitudemodifierlist.xml";
    public static final String bppi = "guardtowerinfolist.xml";
    public static final String bppj = "creaturemovementspeedlist.xml";
    public static final String bppk = "resourcetospecialeffectlist.xml";
    public static final String bppl = "commonconstraintmappinglist.xml";
    public static final String bppm = "object distance constraint list.xml";
    public static final String bppn = "hostileliquidinfolist.xml";
    public static final String bppo = "playerdefaultskilllist.xml";
    public static final String bppp = "enchanting info list.xml";
    public static final String bppq = "enchanting recipes_masterfile.xml";
    public static final String bppr = "enchanting resource groups.xml";
    public static final String bpps = "enchantable_gems_info_list.xml";
    public static final String bppt = "dynamic_objects_effects.xml";
    public static final String bppu = "dynamic_objects_vendors.xml";
    public static final String bppv = "dynamic_objects_spawnpoints.xml";
    public static final String bppw = "dynamic_objects_bindstones.xml";
    public static final String bppx = "dynamic_objects_npc_cities.xml";
    public static final String bppy = "dynamic_objects_gambling.xml";
    public static final String bppz = "dynamic_objects_guardtowers.xml";
    public static final String bpqa = "dynamic_objects_portals.xml";
    public static final String bpqb = "dynamic_objects_sound_emitters.xml";
    public static final String bpqc = "env_music_settings.xml";
    public static final String bpqd = "env_weather_settings.xml";
    public static final String bpqe = "env_audio_list.xml";
    public static final String bpqf = "map_markers.xml";
    public static final String cxim = "key_chest_markers.xml";
    public static final String cxin = "wilderness_bank_markers.xml";
    public static final String bpqg = "market_categories.xml";
    public static final String bpqh = "language_mapping.xml";
    public static final String bpqi = "configuration.xml";
    public static final String bpqj = "configuration_ai.xml";
    public static final String bpqk = "configuration_client.xml";
    public static final String bpql = "configuration_standalone.xml";
    public static final String bpqm = "configuration_wb.xml";
    public static final String bpqn = "tileinfomap.xml";
    public static String bpqo;
    public static final String bpqp = "cc_feature_set_human_female.xml";
    public static final String bpqq = "cc_setup.xml";
    public static final String bpqr = "cc_names.xml";
    public static final String bpqs = "reserved_words.xml";
    public static final String bpqt = "cities.xml";
    public static final String bpqu = "houseupgradedefinitions.xml";
    public static final String bpqv = "playervillages.xml";
    public static final String bpqw = "fortresssystems.xml";
    public static final String bpqx = "traderoutesystems.xml";
    public static final String bpqy = "questindex.xml";
    public static final String bpqz = "specialeffects_for_objects_index.xml";
    public static final String bpra = "taskindex.xml";
    public static final String bprb = "achievements.xml";
    public static final String bprc = "questtargets.xml";
    public static final String bprd = "conquest_config.xml";
    public static final String cxio = "runeconquestconfig.xml";
    public static final String bpre = "playervillage_rewards.xml";
    public static final String bprf = "xp_gain_config.xml";
    @Deprecated
    public static String bprg;
    public static String bprh;
    public static final String bpri = "worldbuilder/";
    public static final String bprj = "wb-backup/";
    public static final String bprk = "wb-scaled/";
    private static final String bprl = "actions/";
    public static final String bprm = "xml-files/";
    private static final String bprn = "object/";
    public static final String bpro = "xml-files/config/";
    public static final String bprp = "texture/";
    public static final String bprq = "texture/dds/";
    public static final String bprr = "xml/";
    public static final String bprs = "xml/_newxmlfiles/";
    public static final String bprt = "xml/shader/";
    public static final String bpru = "collision/";
    public static final String bprv = "mesh/";
    public static final String bprw = "mesh/_newmeshfiles/";
    public static final String bprx = "mesh/sfa/";
    public static final String bpry = "op/";
    public static final String bprz = "xml-files/object/light/";
    public static final String bpsa = "veg/";
    public static final String bpsb = "mesh/shf/";
    public static final String bpsc = "xml/sfsh/";
    public static final String bpsd = "xml/detailtexture/";
    public static final String bpse = "xml-files/zones/";
    public static final String bpsf = "level/";
    public static final String bpsg = "Run/Standalone-DEV/";
    public static final String bpsh = "Build/All/";
    public static final String bpsi = "Run/Client-DEV/";
    public static final String bpsj = "gamelogic_scripts/";
    public static final String bpsk = "screenshots/";
    public static final String bpsl = "pathgraphs/";
    public static final String bpsm = "translations/";
    public static final String bpsn = "xml-files/actions/";
    public static final String bpso = "xml-files/object/audiodesc/";
    public static final String bpsp = "xml-files/object/logicobject/";
    public static final String bpsq = "xml-files/object/specialobject/";
    public static final String bpsr = "xml-files/object/physicalobject/";
    public static final String bpss = "xml-files/object/compobject/";
    public static final String bpst = "xml-files/object/gamelogic/";
    public static final String bpsu = "xml-files/object/collection/";
    public static final String bpsv = "xml-files/object/elevator/";
    public static final String bpsw = "xml-files/objectspace/";
    public static final String bpsx = "xml-files/objectspace/built_tiles/";
    public static final String bpsy = "xml-files/objectspace/sea_tiles/";
    public static final String bpsz = "xml-files/objectspace/testing/";
    public static final String bpta = "xml-files/objectspace/border_tiles/";
    public static final String bptb = "xml-files/objectspace/dungeons/";
    public static final String bptc = "xml-files/object/particlesystem/";
    public static final String bptd = "xml-files/object/spawnpoint/";
    public static final String bpte = "xml-files/object/spawntile/";
    public static final String bptf = "xml-files/object/globalevent/";
    public static final String bptg = "xml-files/object/questtarget/";
    public static final String bpth = "xml-files/object/animation/";
    public static final String bpti = "xml-files/object/animation/parts/";
    public static final String bptj = "xml-files/object/animation/transitions/";
    public static final String bptk = "xml-files/object/animation/states/";
    public static final String bptl = "xml-files/object/animation/aac/";
    public static final String bptm = "xml-files/object/animation/effects/";
    public static final String bptn = "xml-files/object/animation/distancetimers/";
    public static final String bpto = "xml/animations/";
    public static final String bptp = "xml-files/leveldata/";
    public static final String bptq = "xml-files/gamelogicinfo/";
    public static final String bptr = "xml-files/object/item/";
    public static final String bpts = "xml-files/client/";
    public static final String bptt = "xml-files/client/gui/";
    public static final String bptu = "xml-files/client/chat/";
    public static final String bptv = "xml-files/client/input/";
    public static final String bptw = "xml-files/client/resource/";
    public static String bptx;
    public static String bpty;
    public static String bptz;
    public static final String bpua = "xml-files/common/";
    public static final String bpub = "xml-files/common/crafting/";
    public static final String bpuc = "xml-files/common/enchanting/";
    public static final String bpud = "xml-files/common/paperdoll/";
    public static final String bpue = "xml-files/common/specialeffect/";
    public static final String bpuf = "xml-files/common/specialeffect/effects_for_objects/";
    public static final String bpug = "xml-files/server/";
    public static final String bpuh = "xml-files/server/gamelogicinfo/";
    public static final String bpui = "xml-files/server/vendor/";
    public static final String bpuj = "trainingtemplates/";
    public static final String bpuk = "healingtemplates/";
    public static final String bpul = "buffstemplates/";
    public static final String bpum = "repairingtemplates/";
    public static final String bpun = "vendors/";
    public static final String bpuo = "xml-files/server/vendor/vendorbehaviortemplates/";
    public static final String bpup = "xml-files/server/chat/";
    public static final String bpuq = "xml-files/server/enchanting/";
    public static final String bpur = "xml-files/server/functionobject/";
    public static final String bpus = "xml-files/common/paperdoll/";
    public static final String bput = "xml-files/server/persistence/";
    public static final String bpuu = "xml-files/server/resource/";
    public static String bpuv;
    public static final String bpuw = "xml-files/common/specialeffect/";
    public static final String bpux = "xml-files/common/specialeffect/effects_for_objects/";
    public static final String bpuy = "xml-files/server/subscription/";
    public static final String bpuz = "xml-files/server/worldconfig/";
    public static final String bpva = "xml-files/server/environment/";
    public static final String bpvb = "xml-files/server/questvariables/";
    public static final String bpvc = "xml-files/server/aiengine/";
    public static final String bpvd = "xml-files/server/city/";
    public static final String bpve = "xml-files/server/playervillage/";
    public static final String bpvf = "xml-files/server/playervillage/vulnerabletimewindowconfig/";
    public static final String bpvg = "xml-files/server/playerhouse/";
    public static final String bpvh = "xml-files/server/fortresssystem/";
    public static final String bpvi = "xml-files/server/traderoutesystem/";
    public static final String bpvj = "xml-files/server/deployableobjects/";
    public static final String bpvk = "xml-files/server/dynamicloot/";
    public static final String bpvl = "xml-files/server/worldevent/";
    public static final String cxip = "xml-files/server/triggervolume/";
    public static final String cjme = "xml-files/server/beneathroots/";
    public static final String cctf = "xml-files/server/nodevault/";
    public static final String cdba = "xml-files/server/clantasks/";
    public static final String bpvm = "xml-files/server/obelisk/";
    public static final String bpvn = "xml-files/gamelogicinfo/";
    public static final String bpvo = "xml-files/server/globalloot/";
    public static final String bpvp = "xml-files/server/globalevents/";
    public static final String bpvq = "xml-files/server/skillmeditation/";
    public static final String bpvr = "skillmeditation.xml";
    public static final String bpvs = "xml-files/server/conquest/";
    public static final String bpvt = "lawlesstiles.xml";
    public static final String bpvu = "newbietiles.xml";
    public static final String cdvo = "territory_map.xml";
    public static final String bpvv = "xml-files/client/cc_config/";
    public static final String bpvw = "xml-files/server/resourcecontainers/";
    public static final String bpvx = "xml-files/server/resourcecontainers/chest inventory/";
    public static final String bpvy = "xml-files/server/resourcecontainers/loot inventory/";
    public static final String bpvz = "xml-files/server/resourcecontainers/monster inventory/";
    public static final String cxiq = "xml-files/server/resourcecontainers/loot tables/";
    public static final String bpwa = "xml-files/server/resourcecontainers/shop inventory/";
    public static final String bpwb = "xml-files/server/resourcecontainers/skinning inventory/";
    public static final String bpwc = "xml-files/server/resourcecontainers/treasure map inventory/";
    public static final String bpwd = "xml-files/server/resourcecontainers/obelisk inventory/";
    public static final String bpwe = "xml-files/server/resourcecontainers/village inventory/";
    public static final String bpwf = "xml-files/server/quests/";
    public static final String bpwg = "xml-files/server/quests/complex/";
    public static final String bpwh = "xml-files/server/quests/simple/";
    public static final String bpwi = "xml-files/server/tasks/";
    public static final String bpwj = "xml-files/server/tasks/simple/";
    public static final String bpwk = "xml-files/server/tasks/complex/";
    public static final String bpwl = "xml-files/server/objectdefinitions/";
    public static final String bpwm = "xml-files/objectspace/environment/";
    public static final String bpwn = "xml-files/object/environment/";
    public static final String bpwo = "worldbuilder/thumbnails/";
    public static final String bpwp = "worldbuilder/scatter/";
    public static final String bpwq = "worldbuilder/icons/";
    public static final String bpwr = "xml-files/worldbuilder/scatter-configs/";
    public static final String bpws = "xml-files/worldbuilder/structure-templates/";
    public static final String bpwt = "xml-files/worldbuilder/attachpoint-offsets/";
    public static final String bpwu = "worldbuilder/palette-configs/";
    public static final String bpwv = "worldbuilder/bone-configs/";
    public static final String bpww = "xml-files/worlddata/";
    public static final String bpwx = "xml-files/objectspace/guid_fixed/";
    public static final String bpwy = "worldbuilder/dump-lists/";
    public static final String bpwz = "worldbuilder/regionmaterial-lists/";
    public static final String bpxa = "worldbuilder/animation files/";
    public static final String bpxb = "worldbuilder/vegetation/";
    public static final String bpxc = "worldbuilder/templates/";
    public static final String bpxd = "xml/prop/all/elevators/";
    public static final String bpxe = "worldbuilder_configuration.xml";
    public static final String bpxf = "mesh_template.xml";
    public static final String bpxg = "animation_template.xml";
    public static final String bpxh = "terrain_template.xml";
    public static final String bpxi = "worldbuilder/wb_specialeffectlist.xml";
    public static final String bpxj = "xml-files/worldbuilder/used_os_guids.xml";
    public static final String bpxk = "xml-files/worldbuilder/resource2mesh_map.xml";
    public static final String bpxl = "xml-files/worldbuilder/tile_mesh_map.xml";
    public static final String bpxm = "xml-files/worldbuilder/no_collission_textures.txt";
    public static final String bpxn = "xml-files/worldbuilder/shaderexclusion.xml";
    public static final String bpxo = "xml-files/worldbuilder/object_blacklist.xml";
    public static final String bpxp = "xml-files/worldbuilder/animation_statemapping.xml";
    public static final String bpxq = "xml-files/worldbuilder/buildlog.html";
    public static final String bpxr = "xml-files/worldbuilder/minimap_config.xml";
    public static final String bpxs = "worldbuilder/camera paths/";
    public static final String bpxt = "xml-files/worldbuilder/animation_player_states_char.xml";
    public static final String bpxu = "xml-files/worldbuilder/animation_player_states_monster.xml";
    public static final String bpxv = "xml-files/worldbuilder/animation_player_time_markers.txt";
    public static final String bpxw = "xml-files/worldbuilder/animation_player_files.xml";
    public static final String bpxx = "xml-files/worldbuilder/sfx_player_time_markers.txt";
    public static final String bpxy = "prop/all/boats_playercontrolled\\boat_chest_lootbox_01.xml";
    public static final String bpxz = ".xml";
    public static final String bpya = ".op";
    public static String bpyb;
    public static String bpyc;
    public static boolean bpyd;
    public static boolean bpye;
    public static final String bpyf = "gui_persistence";
    public static final String bpyg = "gui_manager_persistence";
    public static final String bpyh = ".xml";
    public static final String bpyi = "gui_config.xml";
    public static final String bpyj = "gui/resources/doom_01.dds";
    public static final int bpyk = 32;
    public static final int bpyl = 32;
    public static final int cxir = 64;
    public static final SFSize bpym;
    public static final SFSize bpyn;
    public static final String bpyo = "mesh_of_doom.xml";
    public static final String bpyp = "gui_colors.xml";
    public static String bpyq;
    public static String bpyr;
    public static String bpys;
    public static String bpyt;
    public static String bpyu;
    public static String bpyv;
    public static final SFSize bpyw;
    public static final SFSize bpyx;
    public static final String bpyy = "bitmap/";
    public static final String bpyz = "_s.bmp";
    public static final String bpza = "chat_log.xml";
    public static final String bpzb = "chat_log_";
    public static final String bpzc = ".xml";
    public static final String bpzd = "input_persistence.xml";
    public static final String bpze = "W";
    public static final String bpzf = "E";
    public static final String bpzg = "";
    public static final String bpzh = "S";
    public static final String bpzi = "N";
    public static final int bpzj = 33;
    public static final int bpzk = 33;
    public static final float bpzl;
    public static final float bpzm;
    public static final float bpzn = 2.0f;
    public static final String bpzo = "config_client";
    public static final String bpzp = "config_standalone";
    public static final float bpzq = 214.0f;
    public static final String bpzr = "env_map.dds";
    public static String bpzs;
    public static double bpzt;
    public static final int bpzu = 86400;
    public static boolean bpzv;
    public static final String bpzw = "xml-files/zones/zone_spawnpositions.xml";
    public static final int bpzx = 1000;
    public static final String bpzy = "xml-files/toolsconfig/";
    public static final String bpzz = "required_states_characters.xml";
    public static final String bqaa = "required_attachpoints_characters.xml";
    public static final int bqab = 61440;
    public static final int bqac = 4096;
    public static final int bqad = 8192;
    public static final int bqae = 12288;
    public static final float bqaf = -1.0f;
    public static final float bqag = 0.0f;
    public static final float bqah = 0.0f;
    public static final float bqai = 1.0f;
    public static final float bqaj = 1.0f;
    public static final float bqak = 2.0f;
    public static final int bqal = 1000;
    public static final double bqam = 900000.0;
    public static final double cxis = 15000.0;
    public static final double cxit = 900000.0;
    public static final boolean cxiu = true;
    public static final long cxiv = 43200L;
    public static final double cxiw = 30000.0;
    public static final double bqap = 3.0;
    public static final double bqaq = 5.0;
    private static nei bqar;
    private static final int bqas = 100;
    private static final int bqat = 100;
    private static final int bqau = 2400;
    private static final int bqav = 2400;
    private static final float bqaw;
    private static final float bqax;
    private static SFVector3 bqay;
    public static final String[] bqaz;
    public static final String[] bqba;
    public static final String bqbb = "out_of_bounds";

    public static SFPlayerAccessLevelType vlu() {
        return cipu ? SFPlayerAccessLevelType.PLAYER : dep;
    }

    public static int sab() {
        return (int)((float)bpja / bpjc);
    }

    public static int sac() {
        return (int)((float)bpjb / bpjc);
    }

    public static void sad() {
        if (bpjw.isEmpty()) {
            bpjw.put("BindedPlayers", new nhz(SFDarkfallConfig$SortSearchBy.POPULATION.ordinal(), "Population"));
            bpjw.put("Vulnerable", new nhz(SFDarkfallConfig$SortSearchBy.VULNERABLE.ordinal(), "Vulnerable"));
            bpjw.put("Power", new nhz(SFDarkfallConfig$SortSearchBy.POWER.ordinal(), "Power"));
            bpjw.put("Alignment", new nhz(SFDarkfallConfig$SortSearchBy.ALIGNMENT.ordinal(), "Alignment"));
            bpjw.put("FullName", new nhz(SFDarkfallConfig$SortSearchBy.PLAYER_NAME.ordinal(), "FirstName"));
            bpjw.put("RankIndex", new nhz(SFDarkfallConfig$SortSearchBy.RANK.ordinal(), "RankIndex"));
            bpjw.put("Race", new nhz(SFDarkfallConfig$SortSearchBy.RACE.ordinal(), "Race"));
            bpjw.put("Gender", new nhz(SFDarkfallConfig$SortSearchBy.GENDER.ordinal(), "Gender"));
            bpjw.put("State", new nhz(SFDarkfallConfig$SortSearchBy.GAME_STATUS.ordinal(), "State"));
            bpjw.put("CityName", new nhz(SFDarkfallConfig$SortSearchBy.CITY_NAME.ordinal(), "ObjectName"));
            bpjw.put("TileName", new nhz(SFDarkfallConfig$SortSearchBy.TILE_NAME.ordinal(), "TileName"));
            bpjw.put("ClanName", new nhz(SFDarkfallConfig$SortSearchBy.CLAN_NAME.ordinal(), "ClanName"));
            bpjw.put("Kills", new nhz(SFDarkfallConfig$SortSearchBy.COUNTER.ordinal(), "Counter"));
            bpjw.put("Ganks", new nhz(SFDarkfallConfig$SortSearchBy.COUNTER.ordinal(), "Counter"));
            bpjw.put("Revives", new nhz(SFDarkfallConfig$SortSearchBy.COUNTER.ordinal(), "Counter"));
            bpjw.put("MembersNumber", new nhz(SFDarkfallConfig$SortSearchBy.COUNTER.ordinal(), "Counter"));
            bpjw.put("MonsterKills", new nhz(SFDarkfallConfig$SortSearchBy.MONSTER_KILLS.ordinal(), "Kills"));
            bpjw.put("Deaths", new nhz(SFDarkfallConfig$SortSearchBy.DEATHS.ordinal(), "Deaths"));
            bpjw.put("Ratio", new nhz(SFDarkfallConfig$SortSearchBy.RATIO.ordinal(), "Ratio"));
            bpjw.put("TimeData", new nhz(SFDarkfallConfig$SortSearchBy.TIMEDATA.ordinal(), "TimeStamp"));
            bpjw.put("StartTimeData", new nhz(SFDarkfallConfig$SortSearchBy.TIMEDATA.ordinal(), "StartTimeStamp"));
            bpjw.put("EndTimeData", new nhz(SFDarkfallConfig$SortSearchBy.TIMEDATA.ordinal(), "EndTimeStamp"));
            bpjw.put("ResourceName", new nhz(SFDarkfallConfig$SortSearchBy.RESOURCE_NAME.ordinal(), "ResourceName"));
            bpjw.put("Quantity", new nhz(SFDarkfallConfig$SortSearchBy.QUANTITY.ordinal(), "Quantity"));
            bpjw.put("Source", new nhz(SFDarkfallConfig$SortSearchBy.SOURCE.ordinal(), "OriginalResource"));
            bpjw.put("Result", new nhz(SFDarkfallConfig$SortSearchBy.RESULT.ordinal(), "ResultResource"));
            bpjw.put("Skill", new nhz(SFDarkfallConfig$SortSearchBy.SKILL.ordinal(), "SkillName"));
            bpjw.put("Title", new nhz(SFDarkfallConfig$SortSearchBy.TITLE.ordinal(), "Title"));
            bpjw.put("Text", new nhz(SFDarkfallConfig$SortSearchBy.TEXT.ordinal(), "Text"));
            bpjw.put("TitleText", new nhz(SFDarkfallConfig$SortSearchBy.TITLETEXT.ordinal(), "TitleText"));
            bpjw.put("TitleText", new nhz(SFDarkfallConfig$SortSearchBy.FORTRESS_NAME.ordinal(), "FortressName"));
            bpjw.put("StationName", new nhz(SFDarkfallConfig$SortSearchBy.STATION_NAME.ordinal(), "StationName"));
            bpjw.put("VillageName", new nhz(SFDarkfallConfig$SortSearchBy.VILLAGE_NAME.ordinal(), "VillageName"));
        }
    }

    public static Integer bqm(String string) {
        if (string == null) {
            return null;
        }
        nhz nhz2 = (nhz)bpjw.get(string);
        if (nhz2 == null) {
            return null;
        }
        return (Integer)nhz2.bszv;
    }

    public static String bqn(String string) {
        if (string == null) {
            return null;
        }
        nhz nhz2 = (nhz)bpjw.get(string);
        if (nhz2 == null) {
            return null;
        }
        return (String)nhz2.bszw;
    }

    public static String cfn(String string) {
        if (string == null) {
            return "ASC";
        }
        String string2 = string.trim();
        if (string2.equalsIgnoreCase("DESC")) {
            return "DESC";
        }
        return "ASC";
    }

    public static int bqo(String string) {
        nhz nhz2 = (nhz)bpjw.get(string);
        if (nhz2 == null) {
            return -1;
        }
        return (Integer)nhz2.bszv;
    }

    public static boolean cbl(String string) {
        return ciej.contains(string);
    }

    public static boolean yrj() {
        return bpjx == 7;
    }

    public static final SFVector3 aad(ngk ngk2) {
        assert (ngk2.qdc() >= 0) : ngk2;
        assert (ngk2.qdc() < 33) : ngk2;
        assert (ngk2.qdd() >= 0) : ngk2;
        assert (ngk2.qdd() < 33) : ngk2;
        double d = ngk2.qdc();
        d *= (double)bpzm;
        double d2 = ngk2.qdd();
        d2 *= (double)bpzl;
        SFVector3 sFVector3 = new SFVector3((float)(d += (double)bpki.getX()), 0.0f, (float)(d2 += (double)SFDarkfallConfig.bpki.z));
        assert (ngk2.equals(SFDarkfallConfig.aje(sFVector3)));
        assert (sFVector3.x >= SFDarkfallConfig.bpki.x) : sFVector3.x;
        assert (sFVector3.x <= SFDarkfallConfig.bpkj.x) : sFVector3.x;
        assert (sFVector3.y >= SFDarkfallConfig.bpki.y) : sFVector3.y;
        assert (sFVector3.y <= SFDarkfallConfig.bpkj.y) : sFVector3.y;
        assert (sFVector3.z >= SFDarkfallConfig.bpki.z) : sFVector3.z;
        assert (sFVector3.z <= SFDarkfallConfig.bpkj.z) : sFVector3.z;
        return sFVector3;
    }

    private static ngk aje(SFVector3 sFVector3) {
        double d = sFVector3.x;
        d -= (double)SFDarkfallConfig.bpki.x;
        double d2 = sFVector3.z;
        d2 -= (double)SFDarkfallConfig.bpki.z;
        return new ngk((int)(d /= (double)bpzl), (int)(d2 /= (double)bpzm));
    }

    public static final ngk ajf(SFVector3 sFVector3) {
        assert (sFVector3.x >= SFDarkfallConfig.bpki.x) : sFVector3.x;
        assert (sFVector3.x <= SFDarkfallConfig.bpkj.x) : sFVector3.x;
        assert (sFVector3.y >= SFDarkfallConfig.bpki.y) : sFVector3.y;
        assert (sFVector3.y <= SFDarkfallConfig.bpkj.y) : sFVector3.y;
        assert (sFVector3.z >= SFDarkfallConfig.bpki.z) : sFVector3.z;
        assert (sFVector3.z <= SFDarkfallConfig.bpkj.z) : sFVector3.z;
        ngk ngk2 = SFDarkfallConfig.aje(sFVector3);
        assert (ngk2.qdc() >= 0) : ngk2;
        assert (ngk2.qdc() < 33) : ngk2;
        assert (ngk2.qdd() >= 0) : ngk2;
        assert (ngk2.qdd() < 33) : ngk2;
        return ngk2;
    }

    private SFDarkfallConfig() {
    }

    public static final void bpb(boolean bl) {
        if (!bpli && !SFDarkfallConfig.sah()) {
            return;
        }
        if (bl) {
            bptx = "xml-files/client/skill_test/";
            bpuv = "xml-files/server/skill_test/";
        } else {
            bptx = "xml-files/client/skill/";
            bpuv = "xml-files/server/skill/";
        }
    }

    public static final boolean sae() {
        switch (bpmh) {
            case 10: {
                return true;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 9: 
            case 11: 
            case 12: 
            case 13: 
            case 15: {
                return false;
            }
        }
        assert (false);
        return false;
    }

    public static final boolean saf() {
        switch (bpmh) {
            case 11: {
                return true;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 9: 
            case 10: 
            case 12: 
            case 13: 
            case 15: 
            case 20: {
                return false;
            }
        }
        assert (false);
        return false;
    }

    public static final boolean sag() {
        switch (bpmh) {
            case 1: {
                return true;
            }
            case 2: 
            case 3: 
            case 4: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 15: 
            case 20: {
                return false;
            }
        }
        nhv.aav(5, "SFDarkfallConfig", "isClientNode() Invalid systemnodetype set: " + bpmh);
        assert (false);
        return false;
    }

    public static final boolean sah() {
        switch (bpmh) {
            case 2: {
                return true;
            }
            case 1: 
            case 3: 
            case 4: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 15: 
            case 20: {
                return false;
            }
        }
        assert (false);
        return false;
    }

    public static final boolean sai() {
        switch (bpmh) {
            case 9: {
                return true;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 15: 
            case 20: {
                return false;
            }
        }
        assert (false);
        return false;
    }

    public static final boolean saj() {
        switch (bpmh) {
            case 15: {
                return true;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 20: {
                return false;
            }
        }
        assert (false);
        return false;
    }

    public static final boolean sak() {
        switch (bpmh) {
            case 13: {
                return true;
            }
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 15: 
            case 20: {
                return false;
            }
        }
        assert (false);
        return false;
    }

    public static final boolean sal() {
        switch (bpmh) {
            case 4: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 15: {
                return true;
            }
            case 1: 
            case 2: 
            case 3: 
            case 20: {
                return false;
            }
        }
        assert (false);
        return false;
    }

    public static final boolean dwp(int n) {
        switch (n) {
            case 3: 
            case 4: {
                return true;
            }
        }
        return false;
    }

    public static final boolean sam() {
        switch (bpmh) {
            case 1: 
            case 2: 
            case 4: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 15: 
            case 20: {
                return false;
            }
            case 3: {
                return true;
            }
        }
        assert (false);
        return false;
    }

    public static final nei san() {
        if (bqar == null) {
            bqar = new nei(32, 32, false);
        }
        return bqar;
    }

    public static final ngk ajg(SFVector3 sFVector3) {
        ngk ngk2 = SFDarkfallConfig.ajl(sFVector3);
        return ngk2;
    }

    public static final ngk bqp(String string) {
        SFVector3 sFVector3 = SFDarkfallConfig.bqr(string);
        assert (sFVector3.x >= SFDarkfallConfig.bpki.x) : sFVector3.x;
        assert (sFVector3.x <= SFDarkfallConfig.bpkj.x) : sFVector3.x;
        assert (sFVector3.y >= SFDarkfallConfig.bpki.y) : sFVector3.y;
        assert (sFVector3.y <= SFDarkfallConfig.bpkj.y) : sFVector3.y;
        assert (sFVector3.z >= SFDarkfallConfig.bpki.z) : sFVector3.z;
        assert (sFVector3.z <= SFDarkfallConfig.bpkj.z) : sFVector3.z;
        ngk ngk2 = SFDarkfallConfig.ajl(sFVector3);
        assert (ngk2.qdc() >= 0) : ngk2;
        assert (ngk2.qdc() < SFDarkfallConfig.bpkf.W) : ngk2;
        assert (ngk2.qdd() > 0) : ngk2;
        assert (ngk2.qdd() <= SFDarkfallConfig.bpkf.H) : ngk2;
        ngk2.dli(ngk2.qdd() - 1);
        return ngk2;
    }

    public static final ngk bqq(String string) {
        String string2;
        String string3 = "[a-fA-F]{1}";
        String string4 = string.substring(1, 2);
        int n = 2;
        if (!Pattern.matches(string3, string4)) {
            string4 = null;
            n = 1;
        }
        if ((string2 = string.substring(0, n).toUpperCase()) == null) {
            return null;
        }
        int n2 = 0;
        int n3 = 0;
        try {
            n3 = Integer.parseInt(string.substring(n, string.length()));
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        String[] stringArray = bqaz;
        for (int i = 0; i < stringArray.length; ++i) {
            if (!string2.equalsIgnoreCase(stringArray[i])) continue;
            n2 = i;
            break;
        }
        return new ngk(n2, n3);
    }

    public static final SFVector3 bqr(String string) {
        String string2;
        String string3 = "[a-fA-F]{1}";
        String string4 = string.substring(1, 2);
        int n = 2;
        if (!Pattern.matches(string3, string4)) {
            string4 = null;
            n = 1;
        }
        if ((string2 = string.substring(0, n).toUpperCase()) == null) {
            return null;
        }
        int n2 = 0;
        int n3 = 0;
        try {
            n3 = Integer.parseInt(string.substring(n, string.length()));
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        String[] stringArray = bqaz;
        for (int i = 0; i < stringArray.length; ++i) {
            if (!string2.equalsIgnoreCase(stringArray[i])) continue;
            n2 = i;
            break;
        }
        SFVector3 sFVector3 = SFDarkfallConfig.aae(new ngk(n2, n3));
        return sFVector3;
    }

    public static final String ajh(SFVector3 sFVector3) {
        if (SFDarkfallConfig.sam() && !SFDarkfallConfig.aji(sFVector3)) {
            return "Outside of World";
        }
        ngk ngk2 = SFDarkfallConfig.ajg(sFVector3);
        return SFDarkfallConfig.aag(ngk2);
    }

    public static final boolean aji(SFVector3 sFVector3) {
        return !(sFVector3.x < SFDarkfallConfig.bpki.x || sFVector3.x > SFDarkfallConfig.bpkj.x || sFVector3.y < SFDarkfallConfig.bpki.y || sFVector3.y > SFDarkfallConfig.bpkj.y || sFVector3.z < SFDarkfallConfig.bpki.z) && !(sFVector3.z > SFDarkfallConfig.bpkj.z);
    }

    public static final String ajj(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return null;
        }
        if (SFDarkfallConfig.aji(sFVector3)) {
            ngk ngk2 = SFDarkfallConfig.ajg(sFVector3);
            return SFDarkfallConfig.aag(ngk2);
        }
        return null;
    }

    public static final String ajk(SFVector3 sFVector3) {
        if (SFDarkfallConfig.aji(sFVector3)) {
            ngk ngk2 = SFDarkfallConfig.ajg(sFVector3);
            String string = SFDarkfallConfig.aag(ngk2);
            return (String)SFGamelogicInfo.sdw().get(string.toLowerCase());
        }
        return "Outside Of World";
    }

    public static final SFVector3 aae(ngk ngk2) {
        assert (ngk2.qdc() >= 0) : ngk2;
        assert (ngk2.qdc() <= SFDarkfallConfig.bpkf.W) : ngk2;
        assert (ngk2.qdd() >= 0) : ngk2;
        assert (ngk2.qdd() <= SFDarkfallConfig.bpkf.H) : ngk2;
        double d = ngk2.qdc();
        d *= (double)SFDarkfallConfig.bpkg.x;
        double d2 = ngk2.qdd();
        d2 = (double)SFDarkfallConfig.bpkf.H - d2;
        d2 *= (double)SFDarkfallConfig.bpkg.z;
        SFVector3 sFVector3 = new SFVector3((float)(d += (double)SFDarkfallConfig.bpki.x), 0.0f, (float)(d2 += (double)SFDarkfallConfig.bpki.z));
        ngk ngk3 = SFDarkfallConfig.ajl(sFVector3);
        assert (ngk2.equals(ngk3)) : String.valueOf(sFVector3) + " <!=> " + String.valueOf(ngk2);
        assert (sFVector3.x >= SFDarkfallConfig.bpki.x) : sFVector3.x;
        assert (sFVector3.x <= SFDarkfallConfig.bpkj.x) : sFVector3.x;
        assert (sFVector3.y >= SFDarkfallConfig.bpki.y) : sFVector3.y;
        assert (sFVector3.y <= SFDarkfallConfig.bpkj.y) : sFVector3.y;
        assert (sFVector3.z >= SFDarkfallConfig.bpki.z) : sFVector3.z;
        assert (sFVector3.z <= SFDarkfallConfig.bpkj.z) : sFVector3.z;
        return sFVector3;
    }

    private static final ngk ajl(SFVector3 sFVector3) {
        ngk ngk2 = new ngk();
        if (sFVector3 == null) {
            return new ngk(0, 0);
        }
        double d = sFVector3.x;
        ngk2.dlh((int)((d -= (double)SFDarkfallConfig.bpki.x) / (double)SFDarkfallConfig.bpkg.x));
        double d2 = sFVector3.z;
        ngk2.dli((int)((double)SFDarkfallConfig.bpkf.H - (d2 -= (double)SFDarkfallConfig.bpki.z) / (double)SFDarkfallConfig.bpkg.z));
        return ngk2;
    }

    public static final SFVector3 sao() {
        return bqay;
    }

    public static final void ajm(SFVector3 sFVector3) {
        bqay = sFVector3;
    }

    public static final ngk ajn(SFVector3 sFVector3) {
        ngk ngk2 = new ngk((int)((sFVector3.x - 100.0f) * bqaw), (int)((SFDarkfallConfig.bpkj.z - sFVector3.z - 100.0f) * bqax));
        return ngk2;
    }

    public static final String ajo(SFVector3 sFVector3) {
        ngk ngk2 = SFDarkfallConfig.ajn(sFVector3);
        String string = ngk2.qdc() < 0 ? -ngk2.qdc() / 60 + "'" + -ngk2.qdc() % 60 + bpze : ngk2.qdc() / 60 + "'" + ngk2.qdc() % 60 + bpzf;
        string = ngk2.qdd() < 0 ? string + " " + -ngk2.qdd() / 60 + "'" + -ngk2.qdd() % 60 + bpzi : string + " " + ngk2.qdd() / 60 + "'" + ngk2.qdd() % 60 + bpzh;
        return string;
    }

    public static final SFVector3 aaf(ngk ngk2) {
        float f = SFDarkfallConfig.bpkj.z;
        SFVector3 sFVector3 = new SFVector3((float)ngk2.qdc() / bqaw + 100.0f, 0.0f, f - (float)ngk2.qdd() / bqax - 100.0f);
        return sFVector3;
    }

    public static final ngk cry(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim().toLowerCase();
        if (string2.length() == 0) {
            return null;
        }
        for (int i = 0; i < SFDarkfallConfig.bpkf.W; ++i) {
            for (int j = 0; j < SFDarkfallConfig.bpkf.H; ++j) {
                if (!string2.equals((bqaz[i] + bqba[j]).toLowerCase())) continue;
                return new ngk(i, j);
            }
        }
        return null;
    }

    public static final String aag(ngk ngk2) {
        if (ngk2.qdc() < 0 || ngk2.qdc() >= SFDarkfallConfig.bpkf.W || ngk2.qdd() < 0 || ngk2.qdd() >= SFDarkfallConfig.bpkf.W) {
            return bqbb;
        }
        assert (ngk2.qdc() >= 0 && ngk2.qdc() < SFDarkfallConfig.bpkf.W) : "Coords (W) outside of Arraybounds: " + String.valueOf(ngk2);
        assert (ngk2.qdd() >= 0 && ngk2.qdd() < SFDarkfallConfig.bpkf.H) : "Coords (H) outside of Arraybounds: " + String.valueOf(ngk2);
        String string = bqaz[ngk2.qdc()];
        String string2 = bqba[ngk2.qdd()];
        String string3 = string + string2;
        return string3;
    }

    public static final int bqs(String string) {
        ngk ngk2 = SFDarkfallConfig.bqp(string);
        return SFDarkfallConfig.aah(ngk2);
    }

    public static final int ajp(SFVector3 sFVector3) {
        ngk ngk2 = SFDarkfallConfig.ajg(sFVector3);
        return SFDarkfallConfig.aah(ngk2);
    }

    public static final int aah(ngk ngk2) {
        if (ngk2.qdc() < 0 || ngk2.qdc() >= SFDarkfallConfig.bpkf.W) {
            return 0;
        }
        if (ngk2.qdd() < 0 || ngk2.qdd() >= SFDarkfallConfig.bpkf.H) {
            return 0;
        }
        assert (ngk2.qdc() >= 0 && ngk2.qdc() < SFDarkfallConfig.bpkf.W) : "Coords (W) outside of Arraybounds: " + String.valueOf(ngk2);
        assert (ngk2.qdd() >= 0 && ngk2.qdd() < SFDarkfallConfig.bpkf.H) : "Coords (H) outside of Arraybounds: " + String.valueOf(ngk2);
        int n = 100 + ngk2.qdd() * 32 + ngk2.qdc();
        return n;
    }

    public static final String dwq(int n) {
        String string = null;
        int n2 = (n -= 100) % 32;
        int n3 = (n - n2) / 32;
        if (n2 < 0 || n2 > 31 || n3 < 0 || n3 > 31) {
            return "OutOf Bounds LevelID (" + n + ")";
        }
        string = bqaz[n2] + bqba[n3];
        return string;
    }

    public static final float abr(float f, float f2) {
        assert (f >= 0.0f && f <= 1.0000001f);
        assert (f2 >= 0.0f && f2 <= 1.0f);
        float f3 = f + f2;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        assert (f3 >= 0.0f && f3 <= 1.0f);
        return f3;
    }

    static {
        bpit = true;
        bpiv = false;
        bpiw = true;
        bpix = false;
        bpiy = true;
        dep = null;
        cipu = true;
        bpiz = false;
        bpja = 1440;
        bpjb = 900;
        bpjc = 1.0f;
        cxie = 0.0f;
        bpjd = false;
        abkw = 0;
        abkx = 0;
        bpjk = 0;
        bpjl = 0;
        bpjm = 0;
        bixd = 0;
        bpjn = Boolean.getBoolean("vulkan");
        bpjo = 10;
        bpjp = 100000;
        bpjq = SFCharacterConnectionManager$States.LOGGED_IN.ordinal();
        bpjs = SFCharacterConnectionManager$States.LOGGED_OUT.ordinal();
        bpjw = new HashMap();
        ciej = Collections.unmodifiableSet(new HashSet<String>(Arrays.asList(bpir, "Dawnshore")));
        bpjx = -1;
        bpke = new ngl(16, 0, 16);
        bpkf = new SFSize(32, 32);
        bpkg = new SFVector3(1024.0f, 0.0f, 1024.0f);
        bpki = new SFVector3((0.0f - (float)SFDarkfallConfig.bpke.X) * SFDarkfallConfig.bpkg.x, -4000.0f, (0.0f - (float)SFDarkfallConfig.bpke.btfs) * SFDarkfallConfig.bpkg.z);
        bpkj = new SFVector3((float)(SFDarkfallConfig.bpkf.W - SFDarkfallConfig.bpke.X) * SFDarkfallConfig.bpkg.x, 4000.0f, (float)(SFDarkfallConfig.bpkf.H - SFDarkfallConfig.bpke.btfs) * SFDarkfallConfig.bpkg.z);
        bpkk = new SFVector3(SFDarkfallConfig.bpkj.x - SFDarkfallConfig.bpki.x, SFDarkfallConfig.bpkj.y - SFDarkfallConfig.bpki.y, SFDarkfallConfig.bpkj.z - SFDarkfallConfig.bpki.z);
        bpkl = 1.0f;
        bpkm = 10.0f;
        bpkp = false;
        bpkq = false;
        bpkr = "zones.xml";
        bpks = null;
        bpkt = false;
        bpku = false;
        bpkv = true;
        aat = false;
        bpkw = false;
        aom = SFGUID.DUMMY_GUID;
        bpkx = true;
        bpky = false;
        bpkz = false;
        bpla = true;
        bplb = false;
        bplc = false;
        bpld = false;
        bple = true;
        bplf = true;
        cxif = true;
        ccgl = false;
        cipv = false;
        bplg = false;
        bplh = false;
        bpli = false;
        bplj = false;
        bplk = true;
        bpll = false;
        bplm = false;
        bpln = false;
        bplo = true;
        acji = null;
        bplp = true;
        bpmh = 0;
        bpmi = "worldata.xml";
        bpmj = "worldata_ai.xml";
        bpqo = null;
        bprg = "./DarkFall/Data/Dev/dfdata/";
        bprh = "./DarkFall/Data/Dev/dfdata/";
        bptx = "xml-files/client/skill/";
        bpty = "xml-files/client/skill_test/";
        bptz = "xml-files/client/defaults/";
        bpuv = "xml-files/server/skill/";
        bpyb = "xml-files/backup/";
        bpyc = "LinkedFiles/";
        bpyd = false;
        bpye = true;
        bpym = new SFSize(50, 50);
        bpyn = new SFSize(50, 50);
        bpyq = bpzg;
        bpyr = "http://forums.darkfallonline.com";
        bpys = bpzg;
        bpyt = "xml-files/gamebrowserobjects/";
        bpyu = bpyt + "clans/";
        bpyv = bpyt + "journal/";
        bpyw = new SFSize(16, 16);
        bpyx = new SFSize(28, 28);
        bpzl = SFDarkfallConfig.bpkk.x / 32.0f;
        bpzm = SFDarkfallConfig.bpkk.z / 32.0f;
        bpzs = "human_test.xml";
        bpzt = 8.0;
        bpzv = true;
        bqaw = 2400.0f / SFDarkfallConfig.bpkk.x;
        bqax = 2400.0f / SFDarkfallConfig.bpkk.z;
        bqay = new SFVector3();
        bqaz = new String[]{"A", "B", "C", "D", bpzf, "F", "G", "H", "I", "J", "K", "L", "M", bpzi, "O", "P", "Q", "R", bpzh, "T", "U", "V", bpze, "X", "Y", "Z", "AA", "BB", "CC", "DD", "EE", "FF"};
        bqba = new String[]{"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32"};
    }
}

