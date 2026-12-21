// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import spenefett.gamelogic.framework.clientcontrol.SFCharacterConnectionManager$States;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class hip {
    public static final boolean icK = true;
    public static final int icL = 150;
    public static final boolean icM = true;
    public static final boolean icN = true;
    public static final boolean icO = true;
    public static final boolean icP = true;
    public static final boolean icQ = true;
    public static boolean icR = true;
    public static boolean icS = false;
    public static boolean icT = true;
    public static boolean icU = false;
    public static boolean icV = false;
    public static boolean icW = true;
    public static final String icX = "terrain_[a-zA-Z][a-fA-F]{0,1}[0-9]{2}";
    public static final String icY = "terrain_";
    public static final String icZ = "[a-zA-Z][a-fA-F]{0,1}[0-9]{2}";
    public static final String ida = "[a-zA-Z][a-fA-F]{0,1}[0-9]{2}_dungeon[0-9]{1,2}";
    public static final String idb = "DFLauncherBindstone";
    public static final String idc = "filtered_";
    public static String OO;
    public static boolean idd;
    public static final boolean ide = true;
    public static boolean idf;
    public static boolean idg;
    public static boolean idh;
    public static boolean idi;
    public static SFPlayerAccessLevelType acL;
    public static boolean idj;
    public static int idk;
    public static int idl;
    public static final int idm = 1;
    public static final int idn = 3;
    public static final int ido = 4;
    public static final int idp = 1024;
    public static final int idq = 5000;
    public static final int idr = 7000;
    public static int bba;
    public static int bbb;
    public static int ids;
    public static int idt;
    public static int idu;
    public static int axc;
    public static int idv;
    public static int idw;
    public static final int idx;
    public static final String idy = "Online";
    public static final int idz;
    public static final String idA = "Offline";
    public static final int idB = 15;
    public static final int idC = 10;
    private static Map idD;
    public static int idE;
    private static final double idF = 2.0;
    public static final float idG = 5.0E-6f;
    public static final double idH = (double)5.0E-15f;
    public static final double idI = 39.3700787;
    public static final double idJ = 1.0;
    public static final double idK = 78.7401574;
    public static final n idL;
    public static final SFSize idM;
    public static final SFVector3 idN;
    public static final float idO = -1000.0f;
    public static final SFVector3 idP;
    public static final SFVector3 idQ;
    public static final SFVector3 idR;
    public static float idS;
    public static float idT;
    public static final boolean idU = false;
    public static final String idV = "OPEN_FILE:";
    public static boolean idW;
    public static boolean idX;
    public static String idY;
    public static String idZ;
    public static boolean iea;
    public static boolean ieb;
    public static boolean iec;
    public static boolean fHv;
    public static boolean ied;
    public static SFGUID gQ;
    public static boolean iee;
    public static boolean ief;
    public static boolean ieg;
    public static boolean ieh;
    public static boolean iei;
    public static boolean iej;
    public static boolean iek;
    public static boolean iel;
    public static boolean iem;
    public static boolean ien;
    public static boolean ieo;
    public static boolean iep;
    public static boolean ieq;
    public static boolean ier;
    public static boolean ies;
    public static boolean iet;
    public static boolean ieu;
    public static boolean iev;
    public static SFGUID aaC;
    public static boolean iew;
    public static final int iex = 0;
    public static final int iey = 1;
    public static final int iez = 2;
    public static final int ieA = 3;
    public static final int ieB = 4;
    public static final int ieC = 5;
    public static final int ieD = 6;
    public static final int ieE = 7;
    public static final int ieF = 8;
    public static final int ieG = 9;
    public static final int ieH = 10;
    public static final int ieI = 11;
    public static final int ieJ = 12;
    public static final int ieK = 13;
    public static final int ieL = 14;
    public static final int ieM = 15;
    public static final int ieN = 20;
    public static int ieO;
    public static String ieP;
    public static String ieQ;
    public static final String ieR = "actiontree.xml";
    public static final String ieS = "attachpoints.xml";
    public static final String ieT = "attribute harvester rules.xml";
    public static final String ieU = "collisionschemeinfolist.xml";
    public static final String ieV = "collisionschemeinfolist_for_monsters.xml";
    public static final String ieW = "DefaultInputSettings.xml";
    public static final String ieX = "effecttree.xml";
    public static final String ieY = "emote_commands.xml";
    public static final String ieZ = "object_library.xml";
    public static final String ifa = "functiontree.xml";
    public static final String ifb = "InputSettings.xml";
    public static final String ifc = "inventory_monster.xml";
    public static final String ifd = "Inventory_player.xml";
    public static final String ife = "logicobject_library.xml";
    public static final String iff = "missileinfolist.xml";
    public static final String ifg = "cannoninfolist.xml";
    public static final String ifh = "deployableobjectdefinitions.xml";
    public static final String ifi = "structuresinfolist.xml";
    public static final String ifj = "houseinfolist.xml";
    public static final String ifk = "structtemplate.xml";
    public static final String ifl = "fortresssystemtypeinfo.xml";
    public static final String ifm = "traderoutesystemtypeinfo.xml";
    public static final String ifn = "mineinfolist.xml";
    public static final String ifo = "mineinfotemplate.xml";
    public static final String ifp = "watervesselinfolist.xml";
    public static final String ifq = "landvehicleinfolist.xml";
    public static final String ifr = "objectfunctionmapping.xml";
    public static final String ifs = "objecttree.xml";
    public static final String ift = "chatlogconfig.xml";
    public static final String ifu = "chatfilters.xml";
    public static final String ifv = "chatcolors.xml";
    public static final String ifw = "dynamiclootinfo.xml";
    public static final String ifx = "globalloot.xml";
    public static final String ify = "globalevents.xml";
    public static final String ifz = "trackflaginfolist.xml";
    public static final String ifA = "effecttospecialeffect.xml";
    public static final String ifB = "eventtospecialeffect.xml";
    public static final String ifC = "paperdoll masterfile.xml";
    public static final String ifD = "crafting recipes_masterfile.xml";
    public static final String ifE = "RecipesEnchanting.xml";
    public static final String ifF = "reflectedclasses.xml";
    public static final String ifG = "resourceattributeinfo.xml";
    public static final String ifH = "resourcevendorinfo.xml";
    public static final String ifI = "workstationinfo.xml";
    public static final String ifJ = "specialeffects.xml";
    public static final String ifK = "specialeffects_1air_arc_em_fm_gm.xml";
    public static final String ifL = "specialeffects_2lm_nm_sc_wat_wc.xml";
    public static final String ifM = "specialeffecttree.xml";
    public static final String ifN = "resourcetree.xml";
    public static final String ifO = "gamelogicfunctionrules.xml";
    public static final String ifP = "skillblockinggroups.xml";
    public static final String ifQ = "skillextensions.xml";
    public static final String ifR = "skillfunctionrules.xml";
    public static final String ifS = "skilllayouttree.xml";
    public static final String ifT = "skilltree.xml";
    public static final String ifU = "stateobjectdefinitions.xml";
    public static final String ifV = "resourceharvestinginfolist.xml";
    public static final String lJL = "movableobjectsresourceharvestinginfo.xml";
    public static final String ifW = "skillrelationsets.xml";
    public static final String ifX = "skilltrainingrules.xml";
    public static final String ifY = "targetgroups.xml";
    public static final String ifZ = "timesteplists.xml";
    public static final String iga = "throwableweaponinfolist.xml";
    public static final String igb = "weaponpropertylist.xml";
    public static final String igc = "weaponmagnitudemodifierlist.xml";
    public static final String igd = "guardtowerinfolist.xml";
    public static final String ige = "creaturemovementspeedlist.xml";
    public static final String igf = "resourcetospecialeffectlist.xml";
    public static final String igg = "commonconstraintmappinglist.xml";
    public static final String igh = "object distance constraint list.xml";
    public static final String igi = "hostileliquidinfolist.xml";
    public static final String igj = "playerdefaultskilllist.xml";
    public static final String igk = "enchanting info list.xml";
    public static final String igl = "enchanting recipes_masterfile.xml";
    public static final String igm = "enchanting resource groups.xml";
    public static final String ign = "dynamic_objects_effects.xml";
    public static final String igo = "dynamic_objects_vendors.xml";
    public static final String igp = "dynamic_objects_spawnpoints.xml";
    public static final String igq = "dynamic_objects_bindstones.xml";
    public static final String igr = "dynamic_objects_guardtowers.xml";
    public static final String igs = "dynamic_objects_portals.xml";
    public static final String igt = "dynamic_objects_sound_emitters.xml";
    public static final String igu = "env_music_settings.xml";
    public static final String igv = "env_weather_settings.xml";
    public static final String igw = "env_audio_list.xml";
    public static final String igx = "language_mapping.xml";
    public static final String igy = "configuration.xml";
    public static final String igz = "configuration_ai.xml";
    public static final String igA = "configuration_client.xml";
    public static final String igB = "configuration_standalone.xml";
    public static final String igC = "configuration_wb.xml";
    public static final String igD = "tileinfomap.xml";
    public static String igE;
    public static final String igF = "cc_feature_set_human_female.xml";
    public static final String igG = "cc_setup.xml";
    public static final String igH = "cc_names.xml";
    public static final String igI = "reserved_words.xml";
    public static final String igJ = "cities.xml";
    public static final String igK = "houseupgradedefinitions.xml";
    public static final String igL = "playervillages.xml";
    public static final String igM = "fortresssystems.xml";
    public static final String igN = "traderoutesystems.xml";
    public static final String igO = "questindex.xml";
    public static final String igP = "specialeffects_for_objects_index.xml";
    public static final String igQ = "achievements.xml";
    public static final String igR = "questtargets.xml";
    @Deprecated
    public static String igS;
    public static String igT;
    public static final String igU = "worldbuilder/";
    public static final String igV = "wb-backup/";
    public static final String igW = "wb-scaled/";
    private static final String igX = "actions/";
    public static final String igY = "xml-files/";
    private static final String igZ = "object/";
    public static final String iha = "xml-files/config/";
    public static final String ihb = "texture/";
    public static final String ihc = "texture/dds/";
    public static final String ihd = "xml/";
    public static final String ihe = "xml/_newxmlfiles/";
    public static final String ihf = "xml/shader/";
    public static final String ihg = "collision/";
    public static final String ihh = "mesh/";
    public static final String ihi = "mesh/_newmeshfiles/";
    public static final String ihj = "mesh/sfa/";
    public static final String ihk = "op/";
    public static final String ihl = "xml-files/object/light/";
    public static final String ihm = "veg/";
    public static final String ihn = "mesh/shf/";
    public static final String iho = "xml/sfsh/";
    public static final String ihp = "xml/detailtexture/";
    public static final String ihq = "xml-files/zones/";
    public static final String ihr = "level/";
    public static final String ihs = "Run/Standalone-DEV/";
    public static final String iht = "Build/All/";
    public static final String ihu = "Run/Client-DEV/";
    public static final String ihv = "gamelogic_scripts/";
    public static final String ihw = "screenshots/";
    public static final String ihx = "pathgraphs/";
    public static final String ihy = "xml-files/actions/";
    public static final String ihz = "xml-files/object/audiodesc/";
    public static final String ihA = "xml-files/object/logicobject/";
    public static final String ihB = "xml-files/object/specialobject/";
    public static final String ihC = "xml-files/object/physicalobject/";
    public static final String ihD = "xml-files/object/compobject/";
    public static final String ihE = "xml-files/object/gamelogic/";
    public static final String ihF = "xml-files/object/collection/";
    public static final String ihG = "xml-files/object/elevator/";
    public static final String ihH = "xml-files/objectspace/";
    public static final String ihI = "xml-files/objectspace/built_tiles/";
    public static final String ihJ = "xml-files/objectspace/sea_tiles/";
    public static final String ihK = "xml-files/objectspace/testing/";
    public static final String ihL = "xml-files/objectspace/border_tiles/";
    public static final String ihM = "xml-files/objectspace/dungeons/";
    public static final String ihN = "xml-files/object/particlesystem/";
    public static final String ihO = "xml-files/object/spawnpoint/";
    public static final String ihP = "xml-files/object/spawntile/";
    public static final String ihQ = "xml-files/object/globalevent/";
    public static final String ihR = "xml-files/object/questtarget/";
    public static final String ihS = "xml-files/object/animation/";
    public static final String ihT = "xml-files/object/animation/parts/";
    public static final String ihU = "xml-files/object/animation/transitions/";
    public static final String ihV = "xml-files/object/animation/states/";
    public static final String ihW = "xml-files/object/animation/aac/";
    public static final String ihX = "xml-files/object/animation/effects/";
    public static final String ihY = "xml-files/object/animation/distancetimers/";
    public static final String ihZ = "xml/animations/";
    public static final String iia = "xml-files/leveldata/";
    public static final String iib = "xml-files/gamelogicinfo/";
    public static final String iic = "xml-files/object/item/";
    public static final String iid = "xml-files/client/";
    public static final String iie = "xml-files/client/gui/";
    public static final String iif = "xml-files/client/chat/";
    public static final String iig = "xml-files/client/input/";
    public static final String iih = "xml-files/client/resource/";
    public static String iii;
    public static String iij;
    public static final String iik = "xml-files/common/";
    public static final String iil = "xml-files/common/crafting/";
    public static final String iim = "xml-files/common/enchanting/";
    public static final String iin = "xml-files/common/paperdoll/";
    public static final String iio = "xml-files/common/specialeffect/";
    public static final String iip = "xml-files/common/specialeffect/effects_for_objects/";
    public static final String iiq = "xml-files/server/";
    public static final String iir = "xml-files/server/gamelogicinfo/";
    public static final String iis = "xml-files/server/vendor/";
    public static final String iit = "trainingtemplates/";
    public static final String iiu = "healingtemplates/";
    public static final String iiv = "buffstemplates/";
    public static final String iiw = "repairingtemplates/";
    public static final String iix = "vendors/";
    public static final String iiy = "xml-files/server/vendor/vendorbehaviortemplates/";
    public static final String iiz = "xml-files/server/chat/";
    public static final String iiA = "xml-files/server/enchanting/";
    public static final String iiB = "xml-files/server/functionobject/";
    public static final String iiC = "xml-files/common/paperdoll/";
    public static final String iiD = "xml-files/server/persistence/";
    public static final String iiE = "xml-files/server/resource/";
    public static String iiF;
    public static final String iiG = "xml-files/common/specialeffect/";
    public static final String iiH = "xml-files/common/specialeffect/effects_for_objects/";
    public static final String iiI = "xml-files/server/subscription/";
    public static final String iiJ = "xml-files/server/worldconfig/";
    public static final String iiK = "xml-files/server/environment/";
    public static final String iiL = "xml-files/server/questvariables/";
    public static final String iiM = "xml-files/server/aiengine/";
    public static final String iiN = "xml-files/server/city/";
    public static final String iiO = "xml-files/server/playervillage/";
    public static final String iiP = "xml-files/server/playerhouse/";
    public static final String iiQ = "xml-files/server/fortresssystem/";
    public static final String iiR = "xml-files/server/traderoutesystem/";
    public static final String iiS = "xml-files/server/deployableobjects/";
    public static final String iiT = "xml-files/server/dynamicloot/";
    public static final String iiU = "xml-files/server/globalloot/";
    public static final String iiV = "xml-files/server/globalevents/";
    public static final String iiW = "xml-files/server/skillmeditation/";
    public static final String iiX = "skillmeditation.xml";
    public static final String lLl = "lawlesstiles.xml";
    public static final String iiY = "xml-files/client/cc_config/";
    public static final String iiZ = "xml-files/server/resourcecontainers/";
    public static final String ija = "xml-files/server/resourcecontainers/chest inventory/";
    public static final String ijb = "xml-files/server/resourcecontainers/loot inventory/";
    public static final String ijc = "xml-files/server/resourcecontainers/monster inventory/";
    public static final String ijd = "xml-files/server/resourcecontainers/shop inventory/";
    public static final String ije = "xml-files/server/resourcecontainers/skinning inventory/";
    public static final String ijf = "xml-files/server/resourcecontainers/treasure map inventory/";
    public static final String ijg = "xml-files/server/quests/";
    public static final String ijh = "xml-files/server/quests/complex/";
    public static final String iji = "xml-files/server/quests/simple/";
    public static final String ijj = "xml-files/server/objectdefinitions/";
    public static final String ijk = "xml-files/objectspace/environment/";
    public static final String ijl = "xml-files/object/environment/";
    public static final String ijm = "worldbuilder/thumbnails/";
    public static final String ijn = "worldbuilder/scatter/";
    public static final String ijo = "worldbuilder/icons/";
    public static final String ijp = "xml-files/worldbuilder/scatter-configs/";
    public static final String ijq = "xml-files/worldbuilder/structure-templates/";
    public static final String ijr = "xml-files/worldbuilder/attachpoint-offsets/";
    public static final String ijs = "worldbuilder/palette-configs/";
    public static final String ijt = "worldbuilder/bone-configs/";
    public static final String iju = "xml-files/worlddata/";
    public static final String ijv = "xml-files/objectspace/guid_fixed/";
    public static final String ijw = "worldbuilder/dump-lists/";
    public static final String ijx = "worldbuilder/regionmaterial-lists/";
    public static final String ijy = "worldbuilder/animation files/";
    public static final String ijz = "worldbuilder/vegetation/";
    public static final String ijA = "worldbuilder/templates/";
    public static final String ijB = "xml/prop/all/elevators/";
    public static final String ijC = "worldbuilder_configuration.xml";
    public static final String ijD = "mesh_template.xml";
    public static final String ijE = "animation_template.xml";
    public static final String ijF = "terrain_template.xml";
    public static final String ijG = "worldbuilder/wb_specialeffectlist.xml";
    public static final String ijH = "xml-files/worldbuilder/used_os_guids.xml";
    public static final String ijI = "xml-files/worldbuilder/resource2mesh_map.xml";
    public static final String ijJ = "xml-files/worldbuilder/tile_mesh_map.xml";
    public static final String ijK = "xml-files/worldbuilder/no_collission_textures.txt";
    public static final String ijL = "xml-files/worldbuilder/shaderexclusion.xml";
    public static final String ijM = "xml-files/worldbuilder/object_blacklist.xml";
    public static final String ijN = "xml-files/worldbuilder/animation_statemapping.xml";
    public static final String ijO = "xml-files/worldbuilder/buildlog.html";
    public static final String ijP = "xml-files/worldbuilder/minimap_config.xml";
    public static final String ijQ = "worldbuilder/camera paths/";
    public static final String ijR = "xml-files/worldbuilder/animation_player_states_char.xml";
    public static final String ijS = "xml-files/worldbuilder/animation_player_states_monster.xml";
    public static final String ijT = "xml-files/worldbuilder/animation_player_time_markers.txt";
    public static final String ijU = "xml-files/worldbuilder/animation_player_files.xml";
    public static final String ijV = "xml-files/worldbuilder/sfx_player_time_markers.txt";
    public static final String exL = "prop/all/boats_playercontrolled\\boat_chest_lootbox_01.xml";
    public static final String ijW = ".xml";
    public static final String ijX = ".op";
    public static String ijY;
    public static String ijZ;
    public static boolean ika;
    public static boolean ikb;
    public static final String ikc = "gui_persistence";
    public static final String ikd = "gui_manager_persistence";
    public static final String ike = ".xml";
    public static final String ikf = "gui_config.xml";
    public static final String ikg = "gui/resources/doom_01.dds";
    public static final int ikh = 32;
    public static final int iki = 32;
    public static final SFSize ikj;
    public static final SFSize ikk;
    public static final String ikl = "mesh_of_doom.xml";
    public static final String ikm = "gui_colors.xml";
    public static String ikn;
    public static String iko;
    public static String ikp;
    public static String ikq;
    public static String ikr;
    public static String iks;
    public static final SFSize ikt;
    public static final String iku = "bitmap/";
    public static final String ikv = "_s.bmp";
    public static final String ikw = "chat_log.xml";
    public static final String ikx = "chat_log_";
    public static final String iky = ".xml";
    public static final String ikz = "input_persistence.xml";
    public static final String ikA = "W";
    public static final String ikB = "E";
    public static final String ikC = "";
    public static final String ikD = "S";
    public static final String ikE = "N";
    public static final int ikF = 33;
    public static final int ikG = 33;
    public static final float ikH;
    public static final float ikI;
    public static final float ikJ = 2.0f;
    public static final String ikK = "config_client";
    public static final String ikL = "config_standalone";
    public static final float ikM = 215.0f;
    public static final String ikN = "env_map.dds";
    public static String ikO;
    public static double ikP;
    public static final int ikQ = 86400;
    public static boolean ikR;
    public static final String ikS = "xml-files/zones/zone_spawnpositions.xml";
    public static final int ikT = 60;
    public static final String ikU = "xml-files/toolsconfig/";
    public static final String ikV = "required_states_characters.xml";
    public static final String ikW = "required_attachpoints_characters.xml";
    public static final int ikX = 61440;
    public static final int ikY = 4096;
    public static final int ikZ = 8192;
    public static final int ila = 12288;
    public static final float ilb = -1.0f;
    public static final float ilc = 0.0f;
    public static final float ild = 0.0f;
    public static final float ile = 1.0f;
    public static final float ilf = 1.0f;
    public static final float ilg = 2.0f;
    public static final int ilh = 1000;
    public static final double ili = 10.0;
    public static final double ilj = 1.0;
    private static kyi ilk;
    private static final int ill = 100;
    private static final int ilm = 100;
    private static final int iln = 2400;
    private static final int ilo = 2400;
    private static final float ilp;
    private static final float ilq;
    public static final String[] ilr;
    public static final String[] ils;
    public static final String ilt = "out_of_bounds";

    public static void bqw() {
        if (idD.isEmpty()) {
            idD.put("BindedPlayers", new gms(SFDarkfallConfig$SortSearchBy.POPULATION.ordinal(), "Population"));
            idD.put("Vulnerable", new gms(SFDarkfallConfig$SortSearchBy.VULNERABLE.ordinal(), "Vulnerable"));
            idD.put("Power", new gms(SFDarkfallConfig$SortSearchBy.POWER.ordinal(), "Power"));
            idD.put("Alignment", new gms(SFDarkfallConfig$SortSearchBy.ALIGNMENT.ordinal(), "Alignment"));
            idD.put("FullName", new gms(SFDarkfallConfig$SortSearchBy.PLAYER_NAME.ordinal(), "FirstName"));
            idD.put("RankIndex", new gms(SFDarkfallConfig$SortSearchBy.RANK.ordinal(), "RankIndex"));
            idD.put("Race", new gms(SFDarkfallConfig$SortSearchBy.RACE.ordinal(), "Race"));
            idD.put("Gender", new gms(SFDarkfallConfig$SortSearchBy.GENDER.ordinal(), "Gender"));
            idD.put("State", new gms(SFDarkfallConfig$SortSearchBy.GAME_STATUS.ordinal(), "State"));
            idD.put("CityName", new gms(SFDarkfallConfig$SortSearchBy.CITY_NAME.ordinal(), "ObjectName"));
            idD.put("TileName", new gms(SFDarkfallConfig$SortSearchBy.TILE_NAME.ordinal(), "TileName"));
            idD.put("ClanName", new gms(SFDarkfallConfig$SortSearchBy.CLAN_NAME.ordinal(), "ClanName"));
            idD.put("Kills", new gms(SFDarkfallConfig$SortSearchBy.COUNTER.ordinal(), "Counter"));
            idD.put("Ganks", new gms(SFDarkfallConfig$SortSearchBy.COUNTER.ordinal(), "Counter"));
            idD.put("Revives", new gms(SFDarkfallConfig$SortSearchBy.COUNTER.ordinal(), "Counter"));
            idD.put("MembersNumber", new gms(SFDarkfallConfig$SortSearchBy.COUNTER.ordinal(), "Counter"));
            idD.put("MonsterKills", new gms(SFDarkfallConfig$SortSearchBy.MONSTER_KILLS.ordinal(), "Kills"));
            idD.put("Deaths", new gms(SFDarkfallConfig$SortSearchBy.DEATHS.ordinal(), "Deaths"));
            idD.put("Ratio", new gms(SFDarkfallConfig$SortSearchBy.RATIO.ordinal(), "Ratio"));
            idD.put("TimeData", new gms(SFDarkfallConfig$SortSearchBy.TIMEDATA.ordinal(), "TimeStamp"));
            idD.put("StartTimeData", new gms(SFDarkfallConfig$SortSearchBy.TIMEDATA.ordinal(), "StartTimeStamp"));
            idD.put("EndTimeData", new gms(SFDarkfallConfig$SortSearchBy.TIMEDATA.ordinal(), "EndTimeStamp"));
            idD.put("ResourceName", new gms(SFDarkfallConfig$SortSearchBy.RESOURCE_NAME.ordinal(), "ResourceName"));
            idD.put("Quantity", new gms(SFDarkfallConfig$SortSearchBy.QUANTITY.ordinal(), "Quantity"));
            idD.put("Source", new gms(SFDarkfallConfig$SortSearchBy.SOURCE.ordinal(), "OriginalResource"));
            idD.put("Result", new gms(SFDarkfallConfig$SortSearchBy.RESULT.ordinal(), "ResultResource"));
            idD.put("Skill", new gms(SFDarkfallConfig$SortSearchBy.SKILL.ordinal(), "SkillName"));
            idD.put("Title", new gms(SFDarkfallConfig$SortSearchBy.TITLE.ordinal(), "Title"));
            idD.put("Text", new gms(SFDarkfallConfig$SortSearchBy.TEXT.ordinal(), "Text"));
            idD.put("TitleText", new gms(SFDarkfallConfig$SortSearchBy.TITLETEXT.ordinal(), "TitleText"));
            idD.put("TitleText", new gms(SFDarkfallConfig$SortSearchBy.FORTRESS_NAME.ordinal(), "FortressName"));
            idD.put("StationName", new gms(SFDarkfallConfig$SortSearchBy.STATION_NAME.ordinal(), "StationName"));
            idD.put("VillageName", new gms(SFDarkfallConfig$SortSearchBy.VILLAGE_NAME.ordinal(), "VillageName"));
        }
    }

    public static Integer lE(String string) {
        if (string == null) {
            return null;
        }
        gms gms2 = (gms)idD.get(string);
        if (gms2 == null) {
            return null;
        }
        return (Integer)gms2.fGI;
    }

    public static String lF(String string) {
        if (string == null) {
            return null;
        }
        gms gms2 = (gms)idD.get(string);
        if (gms2 == null) {
            return null;
        }
        return (String)gms2.fGJ;
    }

    public static int lG(String string) {
        gms gms2 = (gms)idD.get(string);
        if (gms2 == null) {
            return -1;
        }
        return (Integer)gms2.fGI;
    }

    public static final SFVector3 f(o o2) {
        assert (o2.getX() >= 0) : o2;
        assert (o2.getX() < 33) : o2;
        assert (o2.getY() >= 0) : o2;
        assert (o2.getY() < 33) : o2;
        double d2 = o2.getX();
        d2 *= (double)ikI;
        double d3 = o2.getY();
        d3 *= (double)ikH;
        SFVector3 sFVector3 = new SFVector3((float)(d2 += (double)idP.getX()), 0.0f, (float)(d3 += (double)hip.idP.z));
        assert (o2.equals(hip.bV(sFVector3)));
        assert (sFVector3.x >= hip.idP.x) : sFVector3.x;
        assert (sFVector3.x <= hip.idQ.x) : sFVector3.x;
        assert (sFVector3.y >= hip.idP.y) : sFVector3.y;
        assert (sFVector3.y <= hip.idQ.y) : sFVector3.y;
        assert (sFVector3.z >= hip.idP.z) : sFVector3.z;
        assert (sFVector3.z <= hip.idQ.z) : sFVector3.z;
        return sFVector3;
    }

    private static o bV(SFVector3 sFVector3) {
        double d2 = sFVector3.x;
        d2 -= (double)hip.idP.x;
        double d3 = sFVector3.z;
        d3 -= (double)hip.idP.z;
        return new o((int)(d2 /= (double)ikH), (int)(d3 /= (double)ikI));
    }

    public static final o bW(SFVector3 sFVector3) {
        assert (sFVector3.x >= hip.idP.x) : sFVector3.x;
        assert (sFVector3.x <= hip.idQ.x) : sFVector3.x;
        assert (sFVector3.y >= hip.idP.y) : sFVector3.y;
        assert (sFVector3.y <= hip.idQ.y) : sFVector3.y;
        assert (sFVector3.z >= hip.idP.z) : sFVector3.z;
        assert (sFVector3.z <= hip.idQ.z) : sFVector3.z;
        o o2 = hip.bV(sFVector3);
        assert (o2.getX() >= 0) : o2;
        assert (o2.getX() < 33) : o2;
        assert (o2.getY() >= 0) : o2;
        assert (o2.getY() < 33) : o2;
        return o2;
    }

    private hip() {
    }

    public static final void lh(boolean bl2) {
        if (!iep && !hip.bqA()) {
            return;
        }
        if (bl2) {
            iii = "xml-files/client/skill_test/";
            iiF = "xml-files/server/skill_test/";
        } else {
            iii = "xml-files/client/skill/";
            iiF = "xml-files/server/skill/";
        }
    }

    public static final boolean bqx() {
        switch (ieO) {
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
            case 15: {
                return false;
            }
        }
        assert (false);
        return false;
    }

    public static final boolean bqy() {
        switch (ieO) {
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
            case 15: 
            case 20: {
                return false;
            }
        }
        assert (false);
        return false;
    }

    public static final boolean bqz() {
        switch (ieO) {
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
            case 15: 
            case 20: {
                return false;
            }
        }
        dkh.c(5, "SFDarkfallConfig", "isClientNode() Invalid systemnodetype set: " + ieO);
        assert (false);
        return false;
    }

    public static final boolean bqA() {
        switch (ieO) {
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
            case 15: 
            case 20: {
                return false;
            }
        }
        assert (false);
        return false;
    }

    public static final boolean bqB() {
        switch (ieO) {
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
            case 15: 
            case 20: {
                return false;
            }
        }
        assert (false);
        return false;
    }

    public static final boolean bqC() {
        switch (ieO) {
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
            case 20: {
                return false;
            }
        }
        assert (false);
        return false;
    }

    public static final boolean bqD() {
        switch (ieO) {
            case 4: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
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

    public static final boolean zl(int n2) {
        switch (n2) {
            case 3: 
            case 4: {
                return true;
            }
        }
        return false;
    }

    public static final boolean bqE() {
        switch (ieO) {
            case 1: 
            case 2: 
            case 4: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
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

    public static final kyi bqF() {
        if (ilk == null) {
            ilk = new kyi(32, 32, false);
        }
        return ilk;
    }

    public static final o bX(SFVector3 sFVector3) {
        o o2 = hip.cc(sFVector3);
        return o2;
    }

    public static final o lH(String string) {
        SFVector3 sFVector3 = hip.lI(string);
        assert (sFVector3.x >= hip.idP.x) : sFVector3.x;
        assert (sFVector3.x <= hip.idQ.x) : sFVector3.x;
        assert (sFVector3.y >= hip.idP.y) : sFVector3.y;
        assert (sFVector3.y <= hip.idQ.y) : sFVector3.y;
        assert (sFVector3.z >= hip.idP.z) : sFVector3.z;
        assert (sFVector3.z <= hip.idQ.z) : sFVector3.z;
        o o2 = hip.cc(sFVector3);
        assert (o2.getX() >= 0) : o2;
        assert (o2.getX() < hip.idM.W) : o2;
        assert (o2.getY() > 0) : o2;
        assert (o2.getY() <= hip.idM.H) : o2;
        o2.b(o2.getY() - 1);
        return o2;
    }

    public static final o sy(String string) {
        String string2;
        String string3 = "[a-f]{1}";
        String string4 = string.substring(1, 2);
        int n2 = 2;
        if (!Pattern.matches(string3, string4)) {
            string4 = null;
            n2 = 1;
        }
        if ((string2 = string.substring(0, n2).toUpperCase()) == null) {
            return null;
        }
        int n3 = 0;
        int n4 = 0;
        try {
            n4 = Integer.parseInt(string.substring(n2, string.length()));
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        String[] stringArray = ilr;
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (!string2.equalsIgnoreCase(stringArray[i2])) continue;
            n3 = i2;
            break;
        }
        return new o(n3, n4);
    }

    public static final SFVector3 lI(String string) {
        String string2;
        String string3 = "[a-f]{1}";
        String string4 = string.substring(1, 2);
        int n2 = 2;
        if (!Pattern.matches(string3, string4)) {
            string4 = null;
            n2 = 1;
        }
        if ((string2 = string.substring(0, n2).toUpperCase()) == null) {
            return null;
        }
        int n3 = 0;
        int n4 = 0;
        try {
            n4 = Integer.parseInt(string.substring(n2, string.length()));
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        String[] stringArray = ilr;
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (!string2.equalsIgnoreCase(stringArray[i2])) continue;
            n3 = i2;
            break;
        }
        SFVector3 sFVector3 = hip.g(new o(n3, n4));
        return sFVector3;
    }

    public static final String bY(SFVector3 sFVector3) {
        if (hip.bqE() && !hip.bZ(sFVector3)) {
            return "Outside of World";
        }
        o o2 = hip.bX(sFVector3);
        return hip.i(o2);
    }

    public static final boolean bZ(SFVector3 sFVector3) {
        return !(sFVector3.x < hip.idP.x || sFVector3.x > hip.idQ.x || sFVector3.y < hip.idP.y || sFVector3.y > hip.idQ.y || sFVector3.z < hip.idP.z) && !(sFVector3.z > hip.idQ.z);
    }

    public static final String ca(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return null;
        }
        if (hip.bZ(sFVector3)) {
            o o2 = hip.bX(sFVector3);
            return hip.i(o2);
        }
        return null;
    }

    public static final String cb(SFVector3 sFVector3) {
        if (hip.bZ(sFVector3)) {
            o o2 = hip.bX(sFVector3);
            String string = hip.i(o2);
            return (String)hsj.bwC().get(string.toLowerCase());
        }
        return "Outside Of World";
    }

    public static final SFVector3 g(o o2) {
        assert (o2.getX() >= 0) : o2;
        assert (o2.getX() <= hip.idM.W) : o2;
        assert (o2.getY() >= 0) : o2;
        assert (o2.getY() <= hip.idM.H) : o2;
        double d2 = o2.getX();
        d2 *= (double)hip.idN.x;
        double d3 = o2.getY();
        d3 = (double)hip.idM.H - d3;
        d3 *= (double)hip.idN.z;
        SFVector3 sFVector3 = new SFVector3((float)(d2 += (double)hip.idP.x), 0.0f, (float)(d3 += (double)hip.idP.z));
        o o3 = hip.cc(sFVector3);
        assert (o2.equals(o3)) : sFVector3 + " <!=> " + o2;
        assert (sFVector3.x >= hip.idP.x) : sFVector3.x;
        assert (sFVector3.x <= hip.idQ.x) : sFVector3.x;
        assert (sFVector3.y >= hip.idP.y) : sFVector3.y;
        assert (sFVector3.y <= hip.idQ.y) : sFVector3.y;
        assert (sFVector3.z >= hip.idP.z) : sFVector3.z;
        assert (sFVector3.z <= hip.idQ.z) : sFVector3.z;
        return sFVector3;
    }

    private static final o cc(SFVector3 sFVector3) {
        o o2 = new o();
        if (sFVector3 == null) {
            return new o(0, 0);
        }
        double d2 = sFVector3.x;
        o2.a((int)((d2 -= (double)hip.idP.x) / (double)hip.idN.x));
        double d3 = sFVector3.z;
        o2.b((int)((double)hip.idM.H - (d3 -= (double)hip.idP.z) / (double)hip.idN.z));
        return o2;
    }

    public static final o cd(SFVector3 sFVector3) {
        o o2 = new o((int)((sFVector3.x - 100.0f) * ilp), (int)((hip.idQ.z - sFVector3.z - 100.0f) * ilq));
        return o2;
    }

    public static final String ce(SFVector3 sFVector3) {
        o o2 = hip.cd(sFVector3);
        String string = o2.getX() < 0 ? ikC + -o2.getX() / 60 + "'" + -o2.getX() % 60 + ikA : ikC + o2.getX() / 60 + "'" + o2.getX() % 60 + ikB;
        string = o2.getY() < 0 ? string + " " + -o2.getY() / 60 + "'" + -o2.getY() % 60 + ikE : string + " " + o2.getY() / 60 + "'" + o2.getY() % 60 + ikD;
        return string;
    }

    public static final SFVector3 h(o o2) {
        float f2 = hip.idQ.z;
        SFVector3 sFVector3 = new SFVector3((float)o2.getX() / ilp + 100.0f, 0.0f, f2 - (float)o2.getY() / ilq - 100.0f);
        return sFVector3;
    }

    public static final String i(o o2) {
        if (o2.getX() < 0 || o2.getX() >= hip.idM.W || o2.getY() < 0 || o2.getY() >= hip.idM.W) {
            return ilt;
        }
        assert (o2.getX() >= 0 && o2.getX() < hip.idM.W) : "Coords (W) outside of Arraybounds: " + o2;
        assert (o2.getY() >= 0 && o2.getY() < hip.idM.H) : "Coords (H) outside of Arraybounds: " + o2;
        String string = ilr[o2.getX()];
        String string2 = ils[o2.getY()];
        String string3 = string + string2;
        return string3;
    }

    public static final int lJ(String string) {
        o o2 = hip.lH(string);
        return hip.j(o2);
    }

    public static final int cf(SFVector3 sFVector3) {
        o o2 = hip.bX(sFVector3);
        return hip.j(o2);
    }

    public static final int j(o o2) {
        if (o2.getX() < 0 || o2.getX() >= hip.idM.W) {
            return 0;
        }
        if (o2.getY() < 0 || o2.getY() >= hip.idM.H) {
            return 0;
        }
        assert (o2.getX() >= 0 && o2.getX() < hip.idM.W) : "Coords (W) outside of Arraybounds: " + o2;
        assert (o2.getY() >= 0 && o2.getY() < hip.idM.H) : "Coords (H) outside of Arraybounds: " + o2;
        int n2 = 100 + o2.getY() * 32 + o2.getX();
        return n2;
    }

    public static final String zm(int n2) {
        String string = null;
        int n3 = (n2 -= 100) % 32;
        int n4 = (n2 - n3) / 32;
        if (n3 < 0 || n3 > 31 || n4 < 0 || n4 > 31) {
            return "OutOf Bounds LevelID (" + n2 + ")";
        }
        string = ilr[n3] + ils[n4];
        return string;
    }

    public static final float v(float f2, float f3) {
        assert (f2 >= 0.0f && f2 <= 1.0000001f);
        assert (f3 >= 0.0f && f3 <= 1.0f);
        float f4 = f2 + f3;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        assert (f4 >= 0.0f && f4 <= 1.0f);
        return f4;
    }

    static {
        idd = true;
        idf = false;
        idg = true;
        idh = false;
        idi = true;
        acL = null;
        idj = false;
        idk = 1440;
        idl = 900;
        bba = 0;
        bbb = 0;
        ids = 0;
        idt = 0;
        idu = 0;
        axc = 0;
        idv = 60;
        idw = 45000;
        idx = SFCharacterConnectionManager$States.LOGGED_IN.ordinal();
        idz = SFCharacterConnectionManager$States.LOGGED_OUT.ordinal();
        idD = new HashMap();
        idE = -1;
        idL = new n(16, 0, 16);
        idM = new SFSize(32, 32);
        idN = new SFVector3(1024.0f, 0.0f, 1024.0f);
        idP = new SFVector3((0.0f - (float)hip.idL.X) * hip.idN.x, -4000.0f, (0.0f - (float)hip.idL.D) * hip.idN.z);
        idQ = new SFVector3((float)(hip.idM.W - hip.idL.X) * hip.idN.x, 4000.0f, (float)(hip.idM.H - hip.idL.D) * hip.idN.z);
        idR = new SFVector3(hip.idQ.x - hip.idP.x, hip.idQ.y - hip.idP.y, hip.idQ.z - hip.idP.z);
        idS = 1.0f;
        idT = 10.0f;
        idW = false;
        idX = false;
        idY = "zones.xml";
        idZ = null;
        iea = false;
        ieb = false;
        iec = true;
        fHv = false;
        ied = false;
        gQ = SFGUID.DUMMY_GUID;
        iee = true;
        ief = false;
        ieg = false;
        ieh = true;
        iei = false;
        iej = false;
        iek = false;
        iel = true;
        iem = true;
        ien = false;
        ieo = false;
        iep = false;
        ieq = false;
        ier = true;
        ies = false;
        iet = false;
        ieu = false;
        iev = true;
        aaC = null;
        iew = true;
        ieO = 0;
        ieP = "worldata.xml";
        ieQ = "worldata_ai.xml";
        igE = null;
        igS = "./DarkFall/Data/Dev/dfdata/";
        igT = "./DarkFall/Data/Dev/dfdata/";
        iii = "xml-files/client/skill/";
        iij = "xml-files/client/skill_test/";
        iiF = "xml-files/server/skill/";
        ijY = "xml-files/backup/";
        ijZ = "LinkedFiles/";
        ika = false;
        ikb = true;
        ikj = new SFSize(50, 50);
        ikk = new SFSize(50, 50);
        ikn = ikC;
        iko = "http://forums.darkfallonline.com";
        ikp = ikC;
        ikq = "xml-files/gamebrowserobjects/";
        ikr = ikq + "clans" + "/";
        iks = ikq + "journal" + "/";
        ikt = new SFSize(16, 16);
        ikH = hip.idR.x / 32.0f;
        ikI = hip.idR.z / 32.0f;
        ikO = "human_test.xml";
        ikP = 8.0;
        ikR = true;
        ilp = 2400.0f / hip.idR.x;
        ilq = 2400.0f / hip.idR.z;
        ilr = new String[]{"A", "B", "C", "D", ikB, "F", "G", "H", "I", "J", "K", "L", "M", ikE, "O", "P", "Q", "R", ikD, "T", "U", "V", ikA, "X", "Y", "Z", "AA", "BB", "CC", "DD", "EE", "FF"};
        ils = new String[]{"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31", "32"};
    }
}

