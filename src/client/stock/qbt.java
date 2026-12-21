// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public final class qbt {
    public static final float cdhs = 2.5f;
    public static final float cdht = 7.0f;
    public static final float cdhu = 40.0f;
    public static final double cdhv = 6.0;
    public static final float cdhw = 60.0f;
    public static final float cdhx = 15.0f;
    public static final String cfso = "us1_ai";
    public static final float cdhy = 6.0f;
    public static final double cdhz = 15.0;
    public static final float cdia = 0.35f;
    public static final double cdib = 1.5;
    public static final double cdic = 5.0;
    public static final double cdid = 5.0;
    public static final float cdie = 2.0f;
    public static final float cdif = 10.0f;
    public static final int cdig = 3;
    public static final double ciso = 2.0;
    public static final float cisp = 0.5f;
    public static final float cisq = 3.0f;
    public static final int cisr = 4;
    public static final double ciss = 1.0;
    public static final float cjon = 2.5f;
    public static final float cjoo = 1.2f;
    public static final double cjop = 1.5;
    public static final boolean cjoq = false;
    public static final boolean cjwa = false;
    public static final int cist = 2;
    public static final double cisu = 3.0;
    public static final float cisv = 1.8f;
    public static final float cisw = 4.5f;
    public static final float cisx = 14.0f;
    public static final int cdih = 3;
    public static final float cdii = 5.0f;
    public static final float cdij = 4.0f;
    public static final float cdik = 6.0f;
    public static final float cdil = 14.0f;
    public static final float cdim = 10.5f;
    public static final float cdin = 0.35f;
    public static final float cdio = 0.4f;
    public static final float cdip = 0.15f;
    public static final float cdiq = 0.05f;
    public static final float cdir = 0.05f;
    public static final float cdis = 0.15f;
    public static final double cdit = Math.PI;
    public static final double cdiu = 1.0471975511965976;
    public static final double cdiv = 1.5707963267948966;
    public static final float cdiw = 0.75f;
    public static final float cdix = 40.0f;
    public static final float cntp = 1.2f;
    public static final float cntq = 2.0f;
    public static final float cntr = 1.5f;
    public static final float cnts = 0.8f;
    public static final float cntt = 1.5f;
    public static final float cntu = 3.0f;
    public static final float cntv = 7.0f;
    public static final float cntw = 3.5f;
    public static final float cntx = 30.0f;
    public static final float cnty = 5.0f;
    private static Map cdiy = null;
    private static Set cntz = null;
    private static Map cdiz = null;
    private static Map cdja = null;
    private static Map cdjb = null;
    public static final String cnua = "r_polymorph rabbit";

    private qbt() {
    }

    public static SFVector3 aat(SFVector3 sFVector3, float f) {
        if (sFVector3 == null) {
            return null;
        }
        SFVector3 sFVector32 = sFVector3.createCopy();
        sFVector32.x += (float)Math.sin(f) * 2.0f;
        sFVector32.z += (float)Math.cos(f) * 2.0f;
        return sFVector32;
    }

    private static synchronized void initialize() {
        if (cdiy != null) {
            return;
        }
        cdiy = ner.rzk();
        qbt.adv("r_toy_goblin_scout", "r_Pet Goblin Scout");
        qbt.adv("r_toy_brownie", "r_Pet Brownie");
        qbt.adv("r_toy_tiger", "r_Pet Tiger");
        qbt.adv("r_toy_raptor", "r_Pet Raptor");
        qbt.adv("r_toy_brown_bear", "r_Pet Bear Brown");
        qbt.adv("r_toy_hobgoblin_grunt", "r_Pet Hobgoblin Grunt");
        qbt.adv("r_toy_kobold_scrapper", "r_Pet Kobold Scrapper");
        qbt.adv("r_toy_skeleton_warrior", "r_Pet Skeleton Warrior");
        qbt.adv("r_toy_troll", "r_Pet Troll");
        qbt.adv("r_toy_arctic_bear", "r_Pet Bear Arctic");
        qbt.adv("r_toy_air_elemental", "r_Pet Air Elemental");
        qbt.adv("r_toy_akathar", "r_Pet Akathar");
        qbt.adv("r_toy_baradron", "r_Pet Baradron");
        qbt.adv("r_toy_basalt_golem", "r_Pet Basalt Golem");
        qbt.adv("r_toy_black_knight", "r_Pet Black Knight");
        qbt.adv("r_toy_blood_knight", "r_Pet Blood Knight");
        qbt.adv("r_toy_bone_knight", "r_Pet Bone Knight");
        qbt.adv("r_toy_bonecrew_captain", "r_Pet Bonecrew Captain");
        qbt.adv("r_toy_bonecrew_mutineer", "r_Pet Bonecrew Mutineer");
        qbt.adv("r_toy_cave_hag", "r_Pet Cave Hag");
        qbt.adv("r_toy_cave_troll", "r_Pet Troll Cave");
        qbt.adv("r_toy_ciel_fey_druid", "r_Pet Ciel Fey Druid");
        qbt.adv("r_toy_crog", "r_Pet Crog");
        qbt.adv("r_toy_crog_magma", "r_Pet Crog Magma");
        qbt.adv("r_toy_crog_frost", "r_Pet Crog Frost");
        qbt.adv("r_toy_crog_jungle", "r_Pet Crog Jungle");
        qbt.adv("r_toy_crog_desert", "r_Pet Crog Desert");
        qbt.adv("r_toy_crog_storm", "r_Pet Crog Storm");
        qbt.adv("r_toy_the_white_rabbit", "r_Pet The White Rabbit");
        qbt.adv("r_ut_toy_the_white_rabbit", "r_Pet The White Rabbit");
        qbt.adv("r_toy_dire_zombie", "r_Pet Zombie Dire");
        qbt.adv("r_toy_elfwraith", "r_Pet Elfwraith");
        qbt.adv("r_toy_eodrin", "r_Pet Eodrin");
        qbt.adv("r_toy_evil_eye", "r_Pet Evil Eye");
        qbt.adv("r_toy_forest_prophet_female", "r_Pet Forest Prophet Female");
        qbt.adv("r_toy_forest_prophet_male", "r_Pet Forest Prophet Male");
        qbt.adv("r_toy_frostwalker", "r_Pet Frostwalker");
        qbt.adv("r_toy_gargantua", "r_Pet Gargantua");
        qbt.adv("r_toy_ghost", "r_Pet Ghost");
        qbt.adv("r_toy_giant_spider", "r_Pet Spider Giant");
        qbt.adv("r_toy_gnoll_butcher", "r_Pet Gnoll Butcher");
        qbt.adv("r_toy_gnoll_vilegaunt", "r_Pet Gnoll Vilegaunt");
        qbt.adv("r_toy_goblin_fighter", "r_Pet Goblin Fighter");
        qbt.adv("r_toy_goblin_shaman", "r_Pet Goblin Shaman");
        qbt.adv("r_toy_gorra_dar", "r_Pet Gorra Dar");
        qbt.adv("r_toy_gorra_slave", "r_Pet Gorra Slave");
        qbt.adv("r_toy_gravelord", "r_Pet Gravelord");
        qbt.adv("r_toy_gray_ork_chieftain", "r_Pet Gray Ork Chieftain");
        qbt.adv("r_toy_hairy_spider", "r_Pet Spider Hairy");
        qbt.adv("r_toy_hill_giant_clobberer", "r_Pet Hill Giant Clobber");
        qbt.adv("r_toy_hill_giant_slugger", "r_Pet Hill Giant Slugger");
        qbt.adv("r_toy_hobgoblin_officer", "r_Pet Hobgoblin Officer");
        qbt.adv("r_toy_hobgoblin_veteran", "r_Pet Hobgoblin Veteran");
        qbt.adv("r_toy_icejarl", "r_Pet Icejarl");
        qbt.adv("r_toy_kobold_raider", "r_Pet Kobold Raider");
        qbt.adv("r_toy_kobold_strongman", "r_Pet Kobold Strongman");
        qbt.adv("r_toy_leenspar_golem", "r_Pet Leenspar Golem");
        qbt.adv("r_toy_melechar", "r_Pet Melechar");
        qbt.adv("r_toy_moonbeast_ravager", "r_Pet Moonbeast Ravager");
        qbt.adv("r_toy_nalaed", "r_Pet Nalaed");
        qbt.adv("r_toy_oak_lord", "r_Pet Oak Lord");
        qbt.adv("r_toy_oathbound", "r_Pet Oathbound");
        qbt.adv("r_toy_oathliege", "r_Pet Oathliege");
        qbt.adv("r_toy_ogre_boss", "r_Pet Ogre Boss");
        qbt.adv("r_toy_ogre_bully", "r_Pet Ogre Bully");
        qbt.adv("r_toy_raven_standard_officer", "r_Pet Raven Standard Officer");
        qbt.adv("r_toy_sadayel_chief", "r_Pet Sadayel Chief");
        qbt.adv("r_toy_sadayel_guardian", "r_Pet sadayel guardian");
        qbt.adv("r_toy_serpentine", "r_Pet Serpentine");
        qbt.adv("r_toy_skeleton_archer", "r_Pet Skeleton Archer");
        qbt.adv("r_toy_spellgazer", "r_Pet Spellgazer");
        qbt.adv("r_toy_swamp_hag", "r_Pet Swamp Hag");
        qbt.adv("r_toy_theyril_golem", "r_Pet Theyril Golem");
        qbt.adv("r_toy_tomb_iklit", "r_Pet Tomb Iklit");
        qbt.adv("r_toy_troll_lord", "r_Pet Troll Lord");
        qbt.adv("r_toy_troll_shaman", "r_Pet Troll Shaman");
        qbt.adv("r_toy_undead_dwarf_miner", "r_Pet Undead Dwarf Miner");
        qbt.adv("r_toy_windlord", "r_Pet Windlord");
        qbt.adv("r_toy_beastman_destroyer", "r_Pet Beastman Destroyer");
        qbt.adv("r_toy_beastman_devastator", "r_Pet Beastman Devastator");
        qbt.adv("r_toy_beastman_rampager", "r_Pet Beastman Rampager");
        qbt.adv("r_toy_beastman_warlord", "r_Pet Beastman Warlord");
        qbt.adv("r_toy_below", "r_Pet Below");
        qbt.adv("r_toy_black_lord", "r_Pet Black Lord");
        qbt.adv("r_toy_bone_spider", "r_Pet Spider Bone");
        qbt.adv("r_toy_bonecrew_mariner", "r_Pet Bonecrew Mariner");
        qbt.adv("r_toy_cairn_giant", "r_Pet Cairn Giant");
        qbt.adv("r_toy_cave_spider", "r_Pet Spider Cave");
        qbt.adv("r_toy_celestial", "r_Pet Celestial");
        qbt.adv("r_toy_centaur_chieftain", "r_Pet Centaur Chieftain");
        qbt.adv("r_toy_centaur_huntress", "r_Pet Centaur Huntress");
        qbt.adv("r_toy_centaur_reaver", "r_Pet Centaur Reaver");
        qbt.adv("r_toy_centaur_warrior", "r_Pet Centaur Warrior");
        qbt.adv("r_toy_chieftain_khalos", "r_Pet Chieftain Khalos");
        qbt.adv("r_toy_child_of_khamset", "r_Pet Child Of Khamset");
        qbt.adv("r_toy_chosen_of_khamset", "r_Pet Chosen Of Khamset");
        qbt.adv("r_toy_ciel_fey_defender", "r_Pet Ciel Fey Defender");
        qbt.adv("r_toy_ciel_fey_forester", "r_Pet Ciel Fey Forester");
        qbt.adv("r_toy_crypt_guard", "r_Pet Crypt Guard");
        qbt.adv("r_toy_dark_dragon", "r_Pet Dragon Dark");
        qbt.adv("r_toy_deathless_mage", "r_Pet Deathless Mage");
        qbt.adv("r_toy_deathless_servant", "r_Pet Deathless Servant");
        qbt.adv("r_toy_demon_queen", "r_Pet Demon Queen");
        qbt.adv("r_toy_devil", "r_Pet Devil");
        qbt.adv("r_toy_dire_spider", "r_Pet Spider Dire");
        qbt.adv("r_toy_doom_spider", "r_Pet Spider Doom");
        qbt.adv("r_toy_earth_elemental", "r_Pet Earth Elemental");
        qbt.adv("r_toy_elfshade", "r_Pet Elfshade");
        qbt.adv("r_toy_fenris_the_alpha", "r_Pet Fenris Alpha");
        qbt.adv("r_toy_fire_elemental", "r_Pet Fire Elemental");
        qbt.adv("r_toy_fire_giant", "r_Pet Fire Giant");
        qbt.adv("r_toy_firescourge", "r_Pet Firescourge");
        qbt.adv("r_toy_flesh_golem", "r_Pet Flesh Golem");
        qbt.adv("r_toy_forest_golem", "r_Pet Forest Golem");
        qbt.adv("r_toy_frostjarl", "r_Pet Frostjarl");
        qbt.adv("r_toy_gardoroc", "r_Pet Gardoroc");
        qbt.adv("r_toy_ghost_spider", "r_Pet Spider Ghost");
        qbt.adv("r_toy_ghoul_devourer", "r_Pet Ghoul Devourer");
        qbt.adv("r_toy_giant_skeleton", "r_Pet Giant Skeleton");
        qbt.adv("r_toy_gnoll_hunter", "r_Pet Gnoll Hunter");
        qbt.adv("r_toy_gnoll_shaman", "r_Pet Gnoll Shaman");
        qbt.adv("r_toy_gnoll_tribesman", "r_Pet Gnoll Tribesman");
        qbt.adv("r_toy_goblin_marauder", "r_Pet Goblin Marauder");
        qbt.adv("r_toy_goblin_warlord", "r_Pet Goblin Warlord");
        qbt.adv("r_toy_grand_tikoloshe", "r_Pet Grand Tikoloshe");
        qbt.adv("r_toy_granite_golem", "r_Pet Granite Golem");
        qbt.adv("r_toy_gray_ork_assassin", "r_Pet Gray Ork Assassin");
        qbt.adv("r_toy_gray_ork_executioner", "r_Pet Gray Ork Executioner");
        qbt.adv("r_toy_gray_ork_mauler", "r_Pet Gray Ork Mauler");
        qbt.adv("r_toy_gray_ork_warrior", "r_Pet Gray Ork Warrior");
        qbt.adv("r_toy_greater_celestial", "r_Pet Celestial Greater");
        qbt.adv("r_toy_greater_infernal", "r_Pet Infernal Greater");
        qbt.adv("r_toy_greater_mummy", "r_Pet Mummy Greater");
        qbt.adv("r_toy_greater_servant", "r_Pet Servant Of Malaut Greater");
        qbt.adv("r_toy_hand_of_khamset", "r_Pet Hand Of Khamset");
        qbt.adv("r_toy_hellfire_juggernaught", "r_Pet Hellfire Juggernaught");
        qbt.adv("r_toy_hivekin_broodguard", "r_Pet Hivekin Broodguard");
        qbt.adv("r_toy_hivekin_forager", "r_Pet Hivekin Forager");
        qbt.adv("r_toy_hivekin_queen", "r_Pet Hivekin Queen");
        qbt.adv("r_toy_hivekin_soldier", "r_Pet Hivekin Soldier");
        qbt.adv("r_toy_hjor_the_great", "r_Pet Hjor The Great");
        qbt.adv("r_toy_infernal", "r_Pet Infernal");
        qbt.adv("r_toy_ironbark_the_ancient", "r_Pet Ironbark The Ancient");
        qbt.adv("r_toy_ironbeard_heavyfist", "r_Pet Ironbeard Heavyfist");
        qbt.adv("r_toy_kobold_scrounger", "r_Pet Kobold Scrounger");
        qbt.adv("r_toy_kobold_shaman", "r_Pet Kobold Shaman");
        qbt.adv("r_toy_kraken", "r_Pet Kraken");
        qbt.adv("r_toy_lava_golem", "r_Pet Lava Golem");
        qbt.adv("r_toy_lesser_fire_elemental", "r_Pet Fire Elemental Lesser");
        qbt.adv("r_toy_lizardman", "r_Pet Lizardman");
        qbt.adv("r_toy_malaut_acolyte", "r_Pet Malaut Acolyte");
        qbt.adv("r_toy_malaut_beguiler", "r_Pet Malaut Beguiler");
        qbt.adv("r_toy_melechar_guard", "r_Pet Melechar Guard");
        qbt.adv("r_toy_melechar_shaman", "r_Pet Melechar Shaman");
        qbt.adv("r_toy_minor_sarnakh", "r_Pet Sarnakh Minor");
        qbt.adv("r_toy_moonbeast_berserker", "r_Pet Moonbeast Berserker");
        qbt.adv("r_toy_moonbeast_commandant", "r_Pet Moonbeast Commandant");
        qbt.adv("r_toy_moonbeast_disciple", "r_Pet Moonbeast Disciple");
        qbt.adv("r_toy_moonbeast_officer", "r_Pet Moonbeast Officer");
        qbt.adv("r_toy_moonbeast_shaman", "r_Pet Moonbeast Shaman");
        qbt.adv("r_toy_mummy", "r_Pet Mummy");
        qbt.adv("r_toy_nahdruk_heretic", "r_Pet Nahdruk Heretic");
        qbt.adv("r_toy_nahdruk_outcast", "r_Pet Nahdruk Outcast");
        qbt.adv("r_toy_nalaed_elder", "r_Pet Nalaed Elder");
        qbt.adv("r_toy_neithal_golem", "r_Pet Neithal Golem");
        qbt.adv("r_toy_night_hag", "r_Pet Night Hag");
        qbt.adv("r_toy_obsidian_golem", "r_Pet Obsidian Golem");
        qbt.adv("r_toy_raven_standard_grunt", "r_Pet Raven Standard Grunt");
        qbt.adv("r_toy_raven_standard_veteran", "r_Pet Raven Standard Veteran");
        qbt.adv("r_toy_sadayel_shaman", "r_Pet Sadayel Shaman");
        qbt.adv("r_toy_salamander", "r_Pet Salamander");
        qbt.adv("r_toy_sandstone_golem", "r_Pet Sandstone Golem");
        qbt.adv("r_toy_sarlid_darkweaver", "r_Pet Sarlid Darkweaver");
        qbt.adv("r_toy_sarlid_defender", "r_Pet Sarlid Defender");
        qbt.adv("r_toy_sarlid_guard", "r_Pet Sarlid Guard");
        qbt.adv("r_toy_sarlid_poison_adept", "r_Pet Sarlid Poison Adept");
        qbt.adv("r_toy_sarnakh", "r_Pet Sarnakh");
        qbt.adv("r_toy_scumling_guard", "r_Pet Scumling Guard");
        qbt.adv("r_toy_scumling_queen", "r_Pet Scumling Queen");
        qbt.adv("r_toy_scumling_worker", "r_Pet Scumling Worker");
        qbt.adv("r_toy_seidbound", "r_Pet Seidbound");
        qbt.adv("r_toy_selentine_golem", "r_Pet Selentine Golem");
        qbt.adv("r_toy_servant_of_malaut", "r_Pet Servant Of Malaut");
        qbt.adv("r_toy_severii_archer", "r_Pet Severii Archer");
        qbt.adv("r_toy_severii_centurion", "r_Pet Severii Centurion");
        qbt.adv("r_toy_severii_legionnaire", "r_Pet Severii Legionnaire");
        qbt.adv("r_toy_shadow_knight", "r_Pet Shadow Knight");
        qbt.adv("r_toy_shadow_spirit", "r_Pet Shadow Spirit");
        qbt.adv("r_toy_shroud_knight", "r_Pet Shroud Knight");
        qbt.adv("r_toy_siharo_darkbinder", "r_Pet Siharo Darkbinder");
        qbt.adv("r_toy_slave_of_khamset", "r_Pet Slave Of Khamset");
        qbt.adv("r_toy_snowclan_elder", "r_Pet Snowclan Elder");
        qbt.adv("r_toy_snowclan_hunter", "r_Pet Snowclan Hunter");
        qbt.adv("r_toy_snowclan_oracle", "r_Pet Snowclan Oracle");
        qbt.adv("r_toy_snowclan_warrior", "r_Pet Snowclan Warrior");
        qbt.adv("r_toy_son_of_ochran", "r_Pet Son Of Ochran");
        qbt.adv("r_toy_sun_exarch", "r_Pet Sun Exarch");
        qbt.adv("r_toy_svartdvergir_doombringer", "r_Pet Svartdvergir Doombringer");
        qbt.adv("r_toy_svartdvergir_general", "r_Pet Svartdvergir General");
        qbt.adv("r_toy_svartdvergir_initiate", "r_Pet Svartdvergir Initiate");
        qbt.adv("r_toy_svartdvergir_nightaxe", "r_Pet Svartdvergir Nightaxe");
        qbt.adv("r_toy_svartdvergir_summoner", "r_Pet Svartdvergir Summoner");
        qbt.adv("r_toy_undead_dwarf_foreman", "r_Pet Undead Dwarf Foreman");
        qbt.adv("r_toy_undead_dwarf_guardian", "r_Pet Undead Dwarf Guardian");
        qbt.adv("r_toy_veilron_golem", "r_Pet Veilron Golem");
        qbt.adv("r_toy_vile_sarnakh", "r_Pet Sarnakh Vile");
        qbt.adv("r_toy_vlad_duskward", "r_Pet Vlad Duskward");
        qbt.adv("r_toy_warlord_choppah", "r_Pet Warlord Choppah");
        qbt.adv("r_toy_wildtribe_chieftain", "r_Pet Wildtribe Chieftain");
        qbt.adv("r_toy_wildtribe_mage", "r_Pet Wildtribe Mage");
        qbt.adv("r_toy_wildtribe_pathfinder", "r_Pet Wildtribe Pathfinder");
        qbt.adv("r_toy_wildtribe_shaka", "r_Pet Wildtribe Shaka");
        qbt.adv("r_toy_wildtribe_warrior", "r_Pet Wildtribe Warrior");
        qbt.adv("r_toy_wildtribe_witch_doctor", "r_Pet Wildtribe Witch Doctor");
        qbt.adv("r_toy_winterbound", "r_Pet Winterbound");
        qbt.adv("r_toy_yeti", "r_Pet Yeti");
        qbt.adv("r_toy_zombie", "r_Pet Zombie");
        qbt.adv("r_toy_zombie_warrior", "r_Pet Zombie Warrior");
        qbt.adv("r_toy_Brittle_skeleton", "r_Pet Skeleton");
        qbt.adv("r_toy_water_elemental", "r_Pet Stormgraive");
        qbt.adv("r_toy_lesser_water_elemental", "r_Pet Windgraive");
        qbt.adv("r_toy_greater_below", "r_Pet Below Uber");
        qbt.adv("r_toy_zombie_shambler", "r_Pet Zombie Shambler");
        qbt.adv("r_toy_ghoul_fleshcrafter", "r_Pet Ghoul Fleshcrafter");
        qbt.adv("r_toy_demon", "r_Pet Demon");
        qbt.adv("r_toy_fire_dragon", "r_Pet Dragon Fire");
        qbt.adv("r_toy_ice_dragon", "r_Pet Dragon Ice");
        qbt.adv("r_toy_shark", "r_Pet Shark");
        cdiz = ner.rzk();
        qbt.aae("r_Pet Brownie", 0.9f);
        qbt.aae("r_Pet Troll", 0.3f);
        qbt.aae("r_Pet Bear Brown", 0.3f);
        qbt.aae("r_Pet Bear Arctic", 0.3f);
        qbt.aae("r_Pet Akathar", 0.3f);
        qbt.aae("r_Pet Baradron", 0.3f);
        qbt.aae("r_Pet Basalt Golem", 0.3f);
        qbt.aae("r_Pet Blood Knight", 0.3f);
        qbt.aae("r_Pet Troll Cave", 0.3f);
        qbt.aae("r_Pet Crog", 0.3f);
        qbt.aae("r_Pet Crog Magma", 0.3f);
        qbt.aae("r_Pet Crog Frost", 0.3f);
        qbt.aae("r_Pet Crog Jungle", 0.3f);
        qbt.aae("r_Pet Crog Desert", 0.3f);
        qbt.aae("r_Pet Crog Storm", 0.3f);
        qbt.aae("r_Pet The White Rabbit", 2.2f);
        qbt.aae(cnua, 1.6f);
        qbt.aae("r_Pet Eodrin", 0.3f);
        qbt.aae("r_Pet Evil Eye", 0.8f);
        qbt.aae("r_Pet Frostwalker", 0.3f);
        qbt.aae("r_Pet Gargantua", 0.3f);
        qbt.aae("r_Pet Spider Giant", 0.3f);
        qbt.aae("r_Pet Gravelord", 0.3f);
        qbt.aae("r_Pet Hill Giant Clobber", 0.3f);
        qbt.aae("r_Pet Hill Giant Slugger", 0.3f);
        qbt.aae("r_Pet Icejarl", 0.3f);
        qbt.aae("r_Pet Leenspar Golem", 0.3f);
        qbt.aae("r_Pet Melechar", 0.3f);
        qbt.aae("r_Pet Moonbeast Ravager", 0.3f);
        qbt.aae("r_Pet Nalaed", 0.3f);
        qbt.aae("r_Pet Oak Lord", 0.3f);
        qbt.aae("r_Pet Ogre Boss", 0.3f);
        qbt.aae("r_Pet Ogre Bully", 0.3f);
        qbt.aae("r_Pet Serpentine", 0.3f);
        qbt.aae("r_Pet Spellgazer", 0.8f);
        qbt.aae("r_Pet Theyril Golem", 0.3f);
        qbt.aae("r_Pet Troll Lord", 0.3f);
        qbt.aae("r_Pet Troll Shaman", 0.3f);
        qbt.aae("r_Pet Windlord", 0.3f);
        qbt.aae("r_Pet Beastman Destroyer", 0.3f);
        qbt.aae("r_Pet Beastman Devastator", 0.3f);
        qbt.aae("r_Pet Beastman Rampager", 0.3f);
        qbt.aae("r_Pet Beastman Warlord", 0.3f);
        qbt.aae("r_Pet Spider Bone", 0.8f);
        qbt.aae("r_Pet Cairn Giant", 0.3f);
        qbt.aae("r_Pet Spider Cave", 0.8f);
        qbt.aae("r_Pet Centaur Chieftain", 0.3f);
        qbt.aae("r_Pet Centaur Huntress", 0.3f);
        qbt.aae("r_Pet Centaur Reaver", 0.3f);
        qbt.aae("r_Pet Centaur Warrior", 0.3f);
        qbt.aae("r_Pet Chieftain Khalos", 0.3f);
        qbt.aae("r_Pet Dragon Dark", 0.3f);
        qbt.aae("r_Pet Demon Queen", 0.3f);
        qbt.aae("r_Pet Devil", 0.3f);
        qbt.aae("r_Pet Demon", 0.3f);
        qbt.aae("r_Pet Spider Dire", 0.8f);
        qbt.aae("r_Pet Spider Doom", 0.8f);
        qbt.aae("r_Pet Fenris Alpha", 0.3f);
        qbt.aae("r_Pet Fire Giant", 0.3f);
        qbt.aae("r_Pet Firescourge", 0.3f);
        qbt.aae("r_Pet Flesh Golem", 0.3f);
        qbt.aae("r_Pet Forest Golem", 0.3f);
        qbt.aae("r_Pet Frostjarl", 0.3f);
        qbt.aae("r_Pet Gardoroc", 0.3f);
        qbt.aae("r_Pet Spider Ghost", 0.8f);
        qbt.aae("r_Pet Giant Skeleton", 0.3f);
        qbt.aae("r_Pet Granite Golem", 0.3f);
        qbt.aae("r_Pet Hellfire Juggernaught", 0.3f);
        qbt.aae("r_Pet Hivekin Broodguard", 0.8f);
        qbt.aae("r_Pet Hivekin Forager", 0.8f);
        qbt.aae("r_Pet Hivekin Queen", 0.8f);
        qbt.aae("r_Pet Hivekin Soldier", 0.8f);
        qbt.aae("r_Pet Hjor The Great", 0.3f);
        qbt.aae("r_Pet Ironbark The Ancient", 0.3f);
        qbt.aae("r_Pet Kraken", 0.3f);
        qbt.aae("r_Pet Lava Golem", 0.3f);
        qbt.aae("r_Pet Moonbeast Berserker", 0.3f);
        qbt.aae("r_Pet Moonbeast Commandant", 0.3f);
        qbt.aae("r_Pet Moonbeast Disciple", 0.3f);
        qbt.aae("r_Pet Moonbeast Officer", 0.3f);
        qbt.aae("r_Pet Moonbeast Shaman", 0.3f);
        qbt.aae("r_Pet Neithal Golem", 0.3f);
        qbt.aae("r_Pet Obsidian Golem", 0.3f);
        qbt.aae("r_Pet Salamander", 0.8f);
        qbt.aae("r_Pet Sandstone Golem", 0.3f);
        qbt.aae("r_Pet Scumling Guard", 0.8f);
        qbt.aae("r_Pet Scumling Queen", 0.8f);
        qbt.aae("r_Pet Scumling Worker", 0.8f);
        qbt.aae("r_Pet Seidbound", 0.3f);
        qbt.aae("r_Pet Selentine Golem", 0.3f);
        qbt.aae("r_Pet Son Of Ochran", 0.3f);
        qbt.aae("r_Pet Sun Exarch", 0.3f);
        qbt.aae("r_Pet Veilron Golem", 0.3f);
        qbt.aae("r_Pet Winterbound", 0.3f);
        qbt.aae("r_Pet Yeti", 0.3f);
        qbt.aae("r_Pet Dragon Fire", 0.15f);
        qbt.aae("r_Pet Dragon Ice", 0.15f);
        qbt.aae("r_Pet Shark", 0.3f);
        cdja = ner.rzk();
        qbt.aaf("r_Pet Dragon Fire", 4.0f);
        qbt.aaf("r_Pet Dragon Ice", 4.0f);
        qbt.aaf("r_Pet Shark", 2.0f);
        cdjb = ner.rzk();
        qbt.aag("r_Pet Dragon Fire", 0.0f);
        qbt.aag("r_Pet Dragon Ice", 0.0f);
        qbt.aag("r_Pet Shark", 0.0f);
        cntz = new HashSet();
        qbt.ckz("r_Pet The White Rabbit");
    }

    private static void ckz(String string) {
        int n = SFGamelogicInfo.sby().arm(string);
        if (n > 0) {
            cntz.add(n);
        }
    }

    public static boolean ezp(int n) {
        qbt.initialize();
        return cntz.contains(n);
    }

    private static void adv(String string, String string2) {
        int n = SFGamelogicInfo.sby().arm(string);
        if (n > 0) {
            cdiy.put(n, string2);
        }
    }

    private static void aae(String string, float f) {
        int n = SFGamelogicInfo.sby().arm(string);
        if (n > 0) {
            cdiz.put(n, Float.valueOf(f));
        }
    }

    private static void aaf(String string, float f) {
        int n = SFGamelogicInfo.sby().arm(string);
        if (n > 0) {
            cdja.put(n, Float.valueOf(f));
        }
    }

    private static void aag(String string, float f) {
        int n = SFGamelogicInfo.sby().arm(string);
        if (n > 0) {
            cdjb.put(n, Float.valueOf(f));
        }
    }

    public static String egd(int n) {
        qbt.initialize();
        return (String)cdiy.get(n);
    }

    public static String[] wyw() {
        qbt.initialize();
        TreeSet treeSet = new TreeSet(cdiy.values());
        if (treeSet.isEmpty()) {
            nhv.aav(4, "SFPetConstants", "getAllPetResourceNames() the pet catalog is empty - every toy lookup missed the resource tree, so it was not loaded when initialize() first ran. initialize() latches, so the Pets page stays empty until this node restarts.");
        }
        return treeSet.toArray(new String[treeSet.size()]);
    }

    public static int cla(String string) {
        qbt.initialize();
        if (string == null) {
            return 0;
        }
        int n = 0;
        for (Map.Entry entry : cdiy.entrySet()) {
            if (!((String)entry.getValue()).equals(string)) continue;
            int n2 = (Integer)entry.getKey();
            if (!SFResourceConstants.erl(n2)) {
                return n2;
            }
            n = n2;
        }
        return n;
    }

    public static boolean ezq(int n) {
        return n > 0 && n == SFGamelogicInfo.sby().arm(cnua);
    }

    public static float ege(int n) {
        qbt.initialize();
        Float f = (Float)cdiz.get(n);
        return f == null ? 0.35f : f.floatValue();
    }

    public static float egf(int n) {
        qbt.initialize();
        Float f = (Float)cdja.get(n);
        return f == null ? 4.0f : f.floatValue();
    }

    public static float egg(int n) {
        qbt.initialize();
        Float f = (Float)cdjb.get(n);
        return f == null ? 0.0f : f.floatValue();
    }
}

