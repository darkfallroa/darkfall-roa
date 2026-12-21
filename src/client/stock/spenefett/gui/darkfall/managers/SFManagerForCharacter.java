// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.managers;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.market.SFMarketConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.clan.SFClanTag;
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$CharacterEffectTypes;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.gamelogic.framework.warpgate.clan.SFWarpGateClanManager$ClanRequestType;
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultSourceFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultTypeFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.character.SFCharacterToClientSQLResultMessage;
import spenefett.gamelogic.message.character.SFCharacterToClientSQLResultMessage$ResultTypes;
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall$OBSERVER_SOURCE;
import spenefett.gui.darkfall.SFStore$Expected;
import spenefett.gui.darkfall.managers.SFManagerForCharacter$WayToTrack;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFVector3;

public class SFManagerForCharacter {
    public static final jlv aukh = new jlv("ClanRoles", nrd.bvit, new nmc("Clan Roles"), SFManagerForCharacter$WayToTrack.ByWiretap, 9842);
    public static final jlv auki = new jlv("ClanAccessLevel", nrd.bvit, new nmc("Clan Access Level"), SFManagerForCharacter$WayToTrack.ByWiretap, 9841);
    public static final jlv aukj = new jlv("TileRating", nrd.bvit, new nmc("Tile Rating"), SFManagerForCharacter$WayToTrack.ByWiretap, 9843);
    public static final jlv ciot = new jlv("PveMasteryActive", nrd.bvit, new nly("PvE Mastery Active"), SFManagerForCharacter$WayToTrack.ByWiretap, 4103);
    public static final jlv ciou = new jlv("PveMasteryXpVampire", nrd.bvit, new nly("PvE Mastery XP Vampire"), SFManagerForCharacter$WayToTrack.ByWiretap, 4104);
    public static final jlv ciov = new jlv("PveMasteryXpAssassin", nrd.bvit, new nly("PvE Mastery XP Assassin"), SFManagerForCharacter$WayToTrack.ByWiretap, 4105);
    public static final jlv ciow = new jlv("PveMasteryXpIndomitable", nrd.bvit, new nly("PvE Mastery XP Indomitable"), SFManagerForCharacter$WayToTrack.ByWiretap, 4106);
    public static final jlv ciox = new jlv("PveMasteryXpArchmage", nrd.bvit, new nly("PvE Mastery XP Archmage"), SFManagerForCharacter$WayToTrack.ByWiretap, 4107);
    public static final jlv cioy = new jlv("PveMasteryTierVampire", nrd.bvit, new nly("PvE Mastery Tier Vampire"), SFManagerForCharacter$WayToTrack.ByWiretap, 4108);
    public static final jlv cioz = new jlv("PveMasteryTierAssassin", nrd.bvit, new nly("PvE Mastery Tier Assassin"), SFManagerForCharacter$WayToTrack.ByWiretap, 4109);
    public static final jlv cipa = new jlv("PveMasteryTierIndomitable", nrd.bvit, new nly("PvE Mastery Tier Indomitable"), SFManagerForCharacter$WayToTrack.ByWiretap, 4110);
    public static final jlv cipb = new jlv("PveMasteryTierArchmage", nrd.bvit, new nly("PvE Mastery Tier Archmage"), SFManagerForCharacter$WayToTrack.ByWiretap, 4111);
    public static final jlv cipc = new jlv("PveEssencePool", nrd.bvit, new nly("PvE Essence Pool"), SFManagerForCharacter$WayToTrack.ByWiretap, 4112);
    public static final jlv cvin = new jlv("PveMasteryTrial", nrd.bvit, new nly("PvE Mastery Trial"), SFManagerForCharacter$WayToTrack.ByWiretap, 4837);
    public static final jlv cvio = new jlv("PveMasteryRankChoice", nrw.bvke, new nly("PvE Mastery Rank Choice"), SFManagerForCharacter$WayToTrack.ByWiretap, 4842);
    public static final jlv cmck = new jlv("PveMasterySwapTime", nrd.bvit, new nly("PvE Mastery Swap Time"), SFManagerForCharacter$WayToTrack.ByWiretap, 4113);
    public static final jlv cipd = new jlv("PveMasteryXpOracle", nrd.bvit, new nly("PvE Mastery XP Oracle"), SFManagerForCharacter$WayToTrack.ByWiretap, 4121);
    public static final jlv cipe = new jlv("PveMasteryXpBlightcaller", nrd.bvit, new nly("PvE Mastery XP Blightcaller"), SFManagerForCharacter$WayToTrack.ByWiretap, 4122);
    public static final jlv cipf = new jlv("PveMasteryXpDeadeye", nrd.bvit, new nly("PvE Mastery XP Deadeye"), SFManagerForCharacter$WayToTrack.ByWiretap, 4123);
    public static final jlv cipg = new jlv("PveMasteryTierOracle", nrd.bvit, new nly("PvE Mastery Tier Oracle"), SFManagerForCharacter$WayToTrack.ByWiretap, 4124);
    public static final jlv ciph = new jlv("PveMasteryTierBlightcaller", nrd.bvit, new nly("PvE Mastery Tier Blightcaller"), SFManagerForCharacter$WayToTrack.ByWiretap, 4125);
    public static final jlv cipi = new jlv("PveMasteryTierDeadeye", nrd.bvit, new nly("PvE Mastery Tier Deadeye"), SFManagerForCharacter$WayToTrack.ByWiretap, 4126);
    public static final jlv[] cipj = new jlv[]{ciou, ciov, ciow, ciox, cipd, cipe, cipf};
    public static final jlv[] cipk = new jlv[]{cioy, cioz, cipa, cipb, cipg, ciph, cipi};
    public static final jlv cipl = new jlv("PveTemporaryHealth", nqv.bvic, new nly("PvE Temporary Health"), SFManagerForCharacter$WayToTrack.ByWiretap, 7328);
    public static final jlv cipm = new jlv("PveCadenceProgress", nqv.bvic, new nly("Deadeye Cadence Progress"), SFManagerForCharacter$WayToTrack.ByWiretap, 7520);
    public static final jlv cipn = new jlv("PveSecondNatureStacks", nqv.bvic, new nly("Deadeye Second Nature Stacks"), SFManagerForCharacter$WayToTrack.ByWiretap, 7568);
    public static final jlv cjvv = new jlv("PveBleedStacks", nqv.bvic, new nly("Cutthroat Bleed Stacks"), SFManagerForCharacter$WayToTrack.ByWiretap, 7584);
    public static final jlv cjvw = new jlv("PveRuptureStacks", nqv.bvic, new nly("Cutthroat Rupture Stacks"), SFManagerForCharacter$WayToTrack.ByWiretap, 7600);
    public static final jlv cjvx = new jlv("PveBleedSeconds", nqv.bvic, new nly("Cutthroat Bleed Seconds"), SFManagerForCharacter$WayToTrack.ByWiretap, 7632);
    public static final jlv cipo = new jlv("PveCadenceTarget", nqv.bvic, new nly("Deadeye Cadence Target"), SFManagerForCharacter$WayToTrack.ByWiretap, 7536);
    public static final jlv aukk = new jlv("Name", nrw.bvke, nfb.brex, SFManagerForCharacter$WayToTrack.None, -1);
    public static final jlv aukl = new jlv("Health", nqv.bvic, nfb.brey, SFManagerForCharacter$WayToTrack.ByWiretap, 352);
    public static final jlv aukm = new jlv("HealthMax", nqv.bvic, nfb.brez, SFManagerForCharacter$WayToTrack.ByWiretap, 354);
    public static final jlv aukn = new jlv("Stamina", nqv.bvic, nfb.brfa, SFManagerForCharacter$WayToTrack.ByWiretap, 400);
    public static final jlv auko = new jlv("StaminaMax", nqv.bvic, nfb.brfb, SFManagerForCharacter$WayToTrack.ByWiretap, 402);
    public static final jlv aukp = new jlv("Mana", nqv.bvic, nfb.brfc, SFManagerForCharacter$WayToTrack.ByWiretap, 384);
    public static final jlv aukq = new jlv("ManaMax", nqv.bvic, nfb.brfd, SFManagerForCharacter$WayToTrack.ByWiretap, 386);
    public static final jlv aukr = new jlv("MountHealth", nqv.bvic, nfb.brey, SFManagerForCharacter$WayToTrack.ByWiretap, 12288);
    public static final jlv auks = new jlv("MountHealthMax", nqv.bvic, nfb.brez, SFManagerForCharacter$WayToTrack.ByWiretap, 12290);
    public static final jlv aukt = new jlv("MountStamina", nqv.bvic, nfb.brfa, SFManagerForCharacter$WayToTrack.ByWiretap, 12304);
    public static final jlv auku = new jlv("MountStaminaMax", nqv.bvic, nfb.brfb, SFManagerForCharacter$WayToTrack.ByWiretap, 12306);
    public static final jlv aukv = new jlv("MountName", nrw.bvke, nfb.brex, SFManagerForCharacter$WayToTrack.ByWiretap, 12320);
    public static final jlv aukw = new jlv("Currency", nrw.bvke, nfb.brew, SFManagerForCharacter$WayToTrack.ByWiretap, 4096);
    public static final jlv cvip = new jlv("SlayerXp", nrd.bvit, new nmc("Slayer XP"), SFManagerForCharacter$WayToTrack.ByWiretap, 4115);
    public static final jlv cviq = new jlv("SlayerPoints", nrd.bvit, new nmc("Slayer Points"), SFManagerForCharacter$WayToTrack.ByWiretap, 4120);
    public static final jlv cvir = new jlv("FactionPoints", nrd.bvit, new nmc("Faction Points"), SFManagerForCharacter$WayToTrack.ByWiretap, 4688);
    public static final jlv cvis = new jlv("FactionRank", nrd.bvit, new nmc("Faction Rank"), SFManagerForCharacter$WayToTrack.ByWiretap, 4689);
    public static final jlv cvit = new jlv("RaceAllianceOrdinal", nrd.bvit, new nmc("Race Alliance"), SFManagerForCharacter$WayToTrack.ByWiretap, 11136);
    public static final jlv cviu = new jlv("IsLawfulFlag", npx.bvgg, new nmc("Is Lawful"), SFManagerForCharacter$WayToTrack.ByWiretap, 11120);
    public static final jlv cviv = new jlv("SlayerCompleted", nrd.bvit, new nmc("Slayer Contracts Completed"), SFManagerForCharacter$WayToTrack.ByWiretap, 4118);
    public static final jlv cviw = new jlv("SlayerSlotsPurchased", nrd.bvit, new nmc("Slayer Contract Slots Bought"), SFManagerForCharacter$WayToTrack.ByWiretap, 4833);
    public static final jlv cvix = new jlv("SlayerCosmetics", nrd.bvit, new nly("Slayer Unlocks"), SFManagerForCharacter$WayToTrack.ByWiretap, 4835);
    public static final jlv cviy = new jlv("SlayerGuideStep", nrd.bvit, new nly("Slayer Guide Step"), SFManagerForCharacter$WayToTrack.ByWiretap, 4840);
    public static final jlv cviz = new jlv("SlayerGuidePath", nrd.bvit, new nly("Slayer Guide Path"), SFManagerForCharacter$WayToTrack.ByWiretap, 4841);
    public static final jlv cvja = new jlv("SlayerTalismanSlotsPurchased", nrd.bvit, new nly("Slayer Talisman Slots Bought"), SFManagerForCharacter$WayToTrack.ByWiretap, 4839);
    public static final jlv cvjb = new jlv("SlayerActiveTasks", nrw.bvke, new nmc("Slayer Active Contracts"), SFManagerForCharacter$WayToTrack.ByWiretap, 4832);
    public static final jlv cvjc = new jlv("SlayerBoardDeal", nrw.bvke, new nly("Slayer Board Deal"), SFManagerForCharacter$WayToTrack.ByWiretap, 4838);
    public static final jlv cvjd = new jlv("ResearchPapyrusSupply", nrd.bvit, new nly("Research Papyrus Supply"), SFManagerForCharacter$WayToTrack.ByWiretap, 11328);
    public static final jlv cvje = new jlv("ResearchInkSupply", nrd.bvit, new nly("Research Ink Supply"), SFManagerForCharacter$WayToTrack.ByWiretap, 11344);
    public static final jlv aukx = new jlv("Combat", npx.bvgg, new nmc("In Combat"), SFManagerForCharacter$WayToTrack.ByWiretap, 4102);
    public static final jlv cvjf = new jlv("PvPCombat", npx.bvgg, new nmc("In PvP Combat"), SFManagerForCharacter$WayToTrack.ByWiretap, 14688);
    public static final jlv auky = new jlv("Added Effects", nrd.bvit, new nmc("Added Effects"), SFManagerForCharacter$WayToTrack.ByWiretap, 4097);
    public static final jlv aukz = new jlv("Active Effects", nrd.bvit, new nmc("Active Effects"), SFManagerForCharacter$WayToTrack.ByWiretap, 4098);
    public static final jlv cvjg = new jlv("AutoEatDisabled", nrd.bvit, new nly("Auto Eat Disabled"), SFManagerForCharacter$WayToTrack.ByWiretap, 4720);
    public static final jlv aula = new jlv("PersonalBankExtension1", nrd.bvit, new nly("Personal Bank Extension 1"), SFManagerForCharacter$WayToTrack.ByWiretap, 4099);
    public static final jlv aulb = new jlv("Alignment", nrd.bvit, nfb.brfe, SFManagerForCharacter$WayToTrack.ByWiretap, 1296);
    public static final jlv aulc = new jlv("Alignment Reset", npx.bvgg, new nmc("Description of Alignment Reset"), SFManagerForCharacter$WayToTrack.ByWiretap, 1301);
    public static final jlv auld = new jlv("Suspect", npx.bvgg, nfb.brff, SFManagerForCharacter$WayToTrack.ByWiretap, 1312);
    public static final jlv aule = new jlv("PvpFlag", nrd.bvit, nfb.brfg, SFManagerForCharacter$WayToTrack.ByWiretap, 11104);
    public static final jlv aulf = new jlv(null, null, null, SFManagerForCharacter$WayToTrack.ByWiretap, 1488);
    public static final jlv aulg = new jlv("Strength", nqv.bvic, nfb.brfm, SFManagerForCharacter$WayToTrack.ByWiretap, 208);
    public static final jlv aulh = new jlv("Vitality", nqv.bvic, nfb.brfn, SFManagerForCharacter$WayToTrack.ByWiretap, 224);
    public static final jlv auli = new jlv("Dexterity", nqv.bvic, nfb.brfo, SFManagerForCharacter$WayToTrack.ByWiretap, 160);
    public static final jlv aulj = new jlv("Quickness", nqv.bvic, nfb.brfp, SFManagerForCharacter$WayToTrack.ByWiretap, 192);
    public static final jlv aulk = new jlv("Intelligence", nqv.bvic, nfb.brfq, SFManagerForCharacter$WayToTrack.ByWiretap, 176);
    public static final jlv aull = new jlv("Wisdom", nqv.bvic, nfb.brfr, SFManagerForCharacter$WayToTrack.ByWiretap, 240);
    public static final jlv aulm = new jlv("Encumbrance", nqv.bvic, nfb.brfs, SFManagerForCharacter$WayToTrack.Specially, 768);
    public static final jlv auln = new jlv("Arrow", nqv.bvic, nfb.brft, SFManagerForCharacter$WayToTrack.Specially, 6416);
    public static final jlv aulo = new jlv("Bludgeoning", nqv.bvic, nfb.brfu, SFManagerForCharacter$WayToTrack.Specially, 1936);
    public static final jlv aulp = new jlv("Piercing", nqv.bvic, nfb.brfv, SFManagerForCharacter$WayToTrack.Specially, 4496);
    public static final jlv aulq = new jlv("Slashing", nqv.bvic, nfb.brfw, SFManagerForCharacter$WayToTrack.Specially, 4912);
    public static final jlv aulr = new jlv("Acid", nqv.bvic, nfb.brfx, SFManagerForCharacter$WayToTrack.Specially, 1680);
    public static final jlv auls = new jlv("Arcane", nqv.bvic, nfb.brfy, SFManagerForCharacter$WayToTrack.Specially, 1744);
    public static final jlv ault = new jlv("Cold", nqv.bvic, nfb.brfz, SFManagerForCharacter$WayToTrack.Specially, 2096);
    public static final jlv aulu = new jlv("Fire", nqv.bvic, nfb.brga, SFManagerForCharacter$WayToTrack.Specially, 2704);
    public static final jlv aulv = new jlv("Holy", nqv.bvic, nfb.brgb, SFManagerForCharacter$WayToTrack.Specially, 3248);
    public static final jlv aulw = new jlv("Impact", nqv.bvic, nfb.brgc, SFManagerForCharacter$WayToTrack.Specially, 3280);
    public static final jlv aulx = new jlv("Lightning", nqv.bvic, nfb.brgd, SFManagerForCharacter$WayToTrack.Specially, 3536);
    public static final jlv auly = new jlv("Unholy", nqv.bvic, nfb.brge, SFManagerForCharacter$WayToTrack.Specially, 5536);
    public static final jlv aulz = new jlv("Malediction", nqv.bvic, nfb.brgf, SFManagerForCharacter$WayToTrack.Specially, 3568);
    public static final jlv auma = new jlv("Mental", nqv.bvic, nfb.brgg, SFManagerForCharacter$WayToTrack.Specially, 4016);
    public static final jlv aumb = new jlv("Infliction", nqv.bvic, nfb.brgh, SFManagerForCharacter$WayToTrack.Specially, 4464);
    public static final jlv aumc = new jlv("Archery", nqv.bvic, nfb.brgi, SFManagerForCharacter$WayToTrack.Specially, 720);
    public static final jlv aumd = new jlv("Magic", nqv.bvic, nfb.brgj, SFManagerForCharacter$WayToTrack.Specially, 736);
    public static final jlv aume = new jlv("Melee", nqv.bvic, nfb.brgk, SFManagerForCharacter$WayToTrack.Specially, 752);
    public static final nhw aumf = hhq.akxy;
    private static final Collection aumg = nle.aaa(SFManagerForCharacter.class, jlv.class, null, true, true, false);
    public static final Map aumh;
    private static final int[] aumi;
    private static final int[] aumj;
    private final int aumk = 1;
    public final jon auml;
    private final nda aumm;
    public final SFGUID aumn;
    public final int aumo;
    private final SFGUID aump;
    public final htz aumq;
    public final htr aumr;
    public final htr aums;
    public final htr aumt;
    public final htr aumu;
    public final htr aumv;
    public final htr aumw;
    private final nfo aumx = new nfo();
    public final nfo aumy = new nfo();
    public final nfo aumz = new nfo();
    private final nfo auna = new nfo();
    public final nfr aunb = new nfr();
    public final nfr clfy = new nfr();
    public final nfr aunc = new nfr();
    public final nfr aund = new nfr();
    public final nfr aune = new nfr();
    public final nfr aunf = new nfr();
    public final nfr aung = new nfr();
    private final nfr aunh = new nfr();
    public final nfo auni = new nfo();
    private final nfo aunj = new nfo();
    public final nfo aunk = new nfo();
    private final nfo aunl = new nfo();
    private static final nfo aunm;
    private final nfo aunn = new nfo();
    private final nfo auno = new nfo();
    private final nfr aunp = new nfr();
    public final nfr cfqw = new nfr();
    private final nfo aunq = new nfo();
    public final nfo aunr = new nfo();
    private final nfo auns = new nfo();
    private final nfo aunt = new nfo();
    private final nfo aunu = new nfo();
    private final nfo aunv = new nfo();
    private SFGUID aunw = null;
    private final nfo aunx = new nfo();
    private final nfo auny = new nfo();
    public final nfo aunz = new nfo();
    public SFGUID[] auoa = new SFGUID[0];
    public String[] auob = new String[0];
    public String[] auoc = new String[0];
    public int auod = 0;
    public final njj auoe;
    public Map auof;
    private SFGamelogicInfo$TileRating aphj;
    private SFClanAccessLevelType auog = SFClanAccessLevelType.NoMember;
    public kdw auoh;
    private kdw auoi;
    public static final kuw auoj;
    private static final kuw auok;
    public boolean auol = false;
    private static final npb auom;
    public final npa auon = new npa(auom);
    public final npa auoo = new npa(auom);
    private final ndk auop = new jka(this);
    private final ndf auoq = new jkl(this);
    private final ndf auor = new jkw(this);
    private final ndf auos = new jlh(this);
    public final sfu cvjh = new sfu();
    private static final String cvji = "road_speed";
    public final nkh cvjj = new nkh(SFDarkfallConfig.bpym, "gui/player_modifiers/ef_road_speed.dds");
    private final ndf cvjk = new jln(this);
    private final ndf auot = new jlo(this);
    private final ndf auou = new jlp(this);
    private final ndf auov = new jlq(this);
    private final ndf auow = new jlr(this);
    private final ndf auox = new jkb(this);
    private final ndf auoy = new jkc(this);
    private final ndf auoz = new jkd(this);
    private final ndf aupa = new jke(this);
    private final ndf aupb = new jkf(this);
    private final ndf aupc = new jkg(this);
    private final ndf aupd = new jkh(this);
    private final ndf aupe = new jki(this);
    private final ndf aupf = new jkj(this);
    public SFGUID aupg = null;
    private final ndf auph = new jkk(this);
    private final ndf aupi = new jkm(this);
    private final ndf aupj = new jkn(this);
    private final ndf aupk = new jko(this);
    private final ndf aupl = new jkp(this);
    private final ndf aupm = new jkq(this);
    private final ndf aupn = new jkr(this);
    private final ndf aupo = new jks(this);
    private final ndf aupp = new jkt(this);
    private final ndf aupq = new jku(this);
    public SFGUID[] aupr = new SFGUID[0];
    public String[] aups = new String[0];
    public String[] aupt = new String[0];
    public int aupu = 0;
    public final nfo aupv = new nfo();
    private final ndf aupw = new jkv(this);
    public SFGUID cfqx = null;
    public String cfqy = null;
    public final nfo cfqz = new nfo();
    private final ndf cfra = new jkx(this);
    public SFGUID cfrb = null;
    public int cfrc = 0;
    public int cfrd = 0;
    public int cfre = SFClanOperationsResult.NO_RESULT.ordinal();
    public final nfo cfrf = new nfo();
    private final ndf cfrg = new jky(this);
    public EnumSet cfrh = null;
    public int cfri = SFClanOperationsResult.NO_RESULT.ordinal();
    public final nfo cfrj = new nfo();
    private final ndf cfrk = new jkz(this);
    private final ndf aupx = new jla(this);
    private final ndf aupy = new jlb(this);
    private final ndf cfrl = new jlc(this);
    private final ndf aupz = new jld(this);
    private final ndf auqa = new jle(this);
    private final ndf auqb = new jlf(this);
    private final ndf auqc = new jlg(this);
    private final ndf auqd = new jli(this);
    private final ndf auqe = new jlj(this);
    private final ndf auqf = new jlk(this);
    private final ndf auqg = new jll(this);
    private final ndf auqh = new jlm(this);
    private final ndk auqi = new qlp(this);
    public boolean auqj = false;
    private final ndk auqk = new qlq(this);
    private boolean amkw;
    private SFGUID auql;
    private static SFVector3 Position;
    private static int cvjl;
    private nir Rotation = new nir();
    public hsf auqm;
    public bab[] auqn = new bab[0];
    private hsc auqo;
    private boolean auqp;
    public SFGuiManagerDarkfall auqq;
    private Map rqs = ner.rzk();
    private int[] afzf = new int[0];
    private Map auqr = ner.rzk();
    private Map auqs = ner.rzk();
    private List auqt = new ArrayList();
    private List auqu = new ArrayList();
    private int maa = 0;
    private Map auqv = new HashMap();
    public jls auqw = new jls(this);
    private jlw auqx = new jlw(this);
    private boolean auqy = true;
    private long dqy = 0L;
    public long auqz = 0L;
    private boolean aura = false;
    public kdw aurb;
    private static final kuw aurc;
    public int[] ciyq = null;
    private List aurd = new ArrayList();
    public final Set clfz = new HashSet();
    public SFGUID clga = null;
    public final nfo clgb = new nfo();
    private final ndf clgc = new rch(this);
    private SFGUID aure = null;
    private final Map aurf = new HashMap();
    private fcf aurg;
    public static final int aurh = 0;
    public static final int auri = 1;
    public static final int aurj = 2;
    private fbs aurk;
    private final nfo aurl = new nfo();
    public nlc aurm = new nlc();
    public long clgd;

    private static List oag() {
        ArrayList<npc> arrayList = new ArrayList<npc>(aumg.size());
        for (jlv jlv2 : aumg) {
            if (jlv2.auui == null) continue;
            arrayList.add(new npc(jlv2.auui, jlv2.auuh));
        }
        return arrayList;
    }

    public final sft[] yld() {
        return this.cvjh.ykw();
    }

    public nfr wfg() {
        return this.clfy;
    }

    public nfr oah() {
        return this.aunb;
    }

    public final void oai() {
        ezs ezs2 = (ezs)this.auoe.btqa.atl(13962);
        ezs2.aal(this.auqq.bcan);
        ezs2.bfa(this.aump);
        this.auoe.btqb.aah(ezs2);
    }

    public void aab(fah fah2) {
        SFGUID sFGUID = this.auqw.autk;
        this.auqw.autk = fah2.auz();
        this.auqw.auhk = fah2.eff();
        this.auqw.autl = fah2.kut();
        this.auqw.autm = fah2.kus();
        this.auqw.amo = fah2.awc();
        SFClientStateInfo.kaj().acy(this.auqw.amo);
        this.auqw.autn = fah2.efg();
        this.auqw.agrm = fah2.eel();
        this.auqw.auto = this.obd();
        this.auqw.ajnr = fah2.isLawful();
        this.auqw.ciyr = true;
        if (sFGUID == null || !sFGUID.equals(this.auqw.autk)) {
            this.aunw = null;
        }
        if (this.auqw.autk != null && !this.auqw.autk.equals(this.aunw) && (this.auqw.agoc == null || this.auqw.agoc.length() == 0 || this.auqw.agoc.equals("Motto not set"))) {
            this.aunw = this.auqw.autk;
            this.oda();
        }
        this.auqw.autp = fah2.efj();
        this.auqw.autq = fah2.efk();
        if (this.ciyq != null && this.auqw.autk != null) {
            this.vmu();
        }
        this.aunr.say();
    }

    public void aag(fah fah2) {
        this.auqx = new jlw(this);
        this.auqx.dch(fah2.efj());
        this.auqx.clc(fah2.efk());
        this.auqx.bkl(fah2.auz());
        this.auqx.avu(fah2.isLawful());
        this.auqx.aai(SFRaceAlliance.getRaceAllianceFromOrdinal(fah2.ktn()));
        this.auns.say();
    }

    public void vty() {
        SFClientStateInfo.kaj().aab(this.auob, this.auoc);
    }

    public final void aas(SFGUID sFGUID, int n, int n2) {
        if (sFGUID == null) {
            nhv.aav(5, "SFManagerForCharacter", "interactionRequestSlayer() no NPC logic - transaction " + n + " not sent. The window was opened without the NPC it belongs to.");
            return;
        }
        fun fun2 = fun.aaa(this.auoe.btqa, sFGUID, this.aumn, this.aumq.aoly.aobr, null);
        fun2.yzq = n;
        fun2.SkillType = n2;
        this.auoe.btqb.aah(fun2);
    }

    public SFGUID eyp() {
        return this.aump;
    }

    public List oaj() {
        return this.auqt;
    }

    public void aaa(fck fck2) {
        this.auqt.clear();
        for (int i = 0; i < fck2.kvs().length; ++i) {
            jjm jjm2 = new jjm();
            jjm2.agnr = fck2.kvs()[i];
            jjm2.edl = fck2.kvu()[i];
            jjm2.edm = fck2.kvt()[i];
            jjm2.auhj = jjm2.edl + " " + jjm2.edm;
            jjm2.auhk = fck2.kvx()[i];
            jjm2.afsj = fck2.kvy()[i];
            jjm2.mjb = SFDarkfallConstants.aaq(fck2.kvv()[i]);
            jjm2.auhl = SFDarkfallConstants.aas(fck2.kvw()[i]);
            if (fck2.uxa().length > i) {
                jjm2.cfqt = fck2.uxa()[i];
            }
            if (fck2.uxb().length > i) {
                jjm2.cfqu = fck2.uxb()[i];
            }
            nhv.aav(5, "SFManagerForCharacter", "handleClanRecruitsResponseMessage() DEBUG playtimeSeconds.length=" + fck2.uxa().length + " player.playtimeSeconds=" + jjm2.cfqt + " player.previousAliases=" + jjm2.cfqu);
            this.auqt.add(jjm2);
        }
        this.aunq.say();
    }

    public List oak() {
        return this.auqu;
    }

    public int erf() {
        return this.maa;
    }

    public final void aac(fbe fbe2) {
        this.aunp.abt(fbe2);
    }

    public boolean oal() {
        return this.auqw != null && this.auqw.isValid();
    }

    public jls oam() {
        return this.auqw;
    }

    public jlw oan() {
        return this.auqx;
    }

    public SFManagerForCharacter(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2, jon jon2, nda nda2, SFGUID sFGUID, int n, SFGUID sFGUID2, SFGUID sFGUID3, SFGUID sFGUID4, SFGUID sFGUID5, SFGUID sFGUID6, SFGUID sFGUID7) {
        this.auqq = sFGuiManagerDarkfall;
        this.auoe = njj2;
        this.auml = jon2;
        this.aumm = nda2;
        this.aumn = sFGUID;
        this.aumo = n;
        this.aumq = this.auml.avfj;
        this.aump = net.dwn(this.aumo);
        String string = SFClientStateInfo.kaj().awb();
        ((nrt)this.auoo.btz(SFManagerForCharacter.aukk.auuh)).buc(string);
        hsc hsc2 = this.auml.avfe.aaa(sFGUID2, SFStore$Expected.Success);
        this.aumr = new htr(null, this.auoe, this.auml, this.aumq, hsc2, hsc2, SFInventoryConstants$InventoryType.INVENTORY_BACKPACK, nfb.brci, true);
        hsc2 = this.auml.avfe.aaa(sFGUID3, SFStore$Expected.Failure);
        this.aums = new htr(null, this.auoe, this.auml, this.aumq, hsc2, hsc2, SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_PAPERDOLL, new nmc("Character"), true);
        this.aums.mmh();
        hsc2 = this.auml.avfe.aaa(sFGUID6, SFStore$Expected.Success);
        this.aumv = new htr(null, this.auoe, this.auml, this.auml.avfk, hsc2, hsc2, SFInventoryConstants$InventoryType.INVENTORY_BANK, nfb.brcj, true);
        hsc2 = this.auml.avfe.aaa(sFGUID7, SFStore$Expected.Success);
        this.aumw = new htr(null, this.auoe, this.auml, this.auml.avfl, hsc2, hsc2, SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION, nfb.brck, true);
        hsc2 = this.auml.avfe.aaa(sFGUID4, SFStore$Expected.Failure);
        this.aumt = new htr(null, this.auoe, this.auml, this.aumq, hsc2, hsc2, SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_ENCHANTMENT, null, true);
        this.aumt.mmi();
        hsc2 = this.auml.avfe.aaa(sFGUID5, SFStore$Expected.Failure);
        this.aumu = new htr(null, this.auoe, this.auml, this.aumq, hsc2, hsc2, SFInventoryConstants$InventoryType.INVENTORY_CONTAINER_RESEARCH, null, true);
        this.aumu.mmi();
        this.amkw = true;
        this.bat(true);
        this.ocq();
        this.ocr();
        this.oco();
        this.ocp();
        this.ods();
        this.odt();
        this.oct();
        this.och();
    }

    public void dispose() {
        assert (this.amkw);
        if (this.aumv.mmg()) {
            this.aumv.mmk();
        }
        this.aumv.mlq();
        if (this.aums.mmg()) {
            this.aums.mmk();
        }
        this.aums.mlq();
        if (this.aumr.mmg()) {
            this.aumr.mmk();
        }
        this.aumr.mlq();
        if (this.aumt.mmg()) {
            this.aumt.mmk();
        }
        this.aumt.mlq();
        if (this.aumu.mmg()) {
            this.aumu.mmk();
        }
        this.aumu.mlq();
        this.bat(false);
        this.cvjh.clear();
        this.bei(false);
        this.auoo.squ();
        assert (this.aumy.saz());
        assert (this.aumz.saz());
        assert (this.auna.saz());
        assert (this.auni.saz());
        assert (this.aunl.saz());
        assert (this.aunj.saz());
        assert (this.aunk.saz());
        this.amkw = false;
    }

    public nfo oao() {
        return this.aumx;
    }

    public final ndi oap() {
        return this.aumy;
    }

    public final ndi oaq() {
        return this.aumz;
    }

    public final ndi oar() {
        return this.auoo.sqw();
    }

    public final ndi oas() {
        return this.auna;
    }

    public nfr oat() {
        return this.aunc;
    }

    public nfr oau() {
        return this.aund;
    }

    public nfr oav() {
        return this.aune;
    }

    public nfr oaw() {
        return this.aunf;
    }

    public nfr oax() {
        return this.aung;
    }

    public final ndi oay() {
        return this.auni;
    }

    public final ndi oaz() {
        return aunm;
    }

    public final void aai(SFGUID sFGUID, int n, int n2) {
        fun fun2 = fun.aaa(this.auoe.btqa, sFGUID, this.aumn, this.aumq.aoly.aobr, sFGUID);
        fun2.yzq = 1;
        fun2.ork = n;
        fun2.yzx = n2;
        this.auoe.btqb.aah(fun2);
    }

    public final void aac(SFGUID sFGUID, int n, int n2, int n3) {
        fun fun2 = fun.aaa(this.auoe.btqa, sFGUID, this.aumn, this.aumq.aoly.aobr, sFGUID);
        fun2.yzq = 2;
        fun2.ork = n;
        fun2.zah = n2;
        fun2.yzx = n3;
        this.auoe.btqb.aah(fun2);
    }

    public final void aam(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        fun fun2 = fun.aaa(this.auoe.btqa, sFGUID, this.aumn, this.aumq.aoly.aobr, sFGUID2);
        fun2.aigp = n;
        this.auoe.btqb.aah(fun2);
    }

    public final void aae(SFGUID sFGUID, SFGUID[] sFGUIDArray) {
        if (sFGUID == null || sFGUIDArray == null || sFGUIDArray.length <= 0) {
            nhv.aav(5, "SFManagerForCharacter", "interactionRequestRepair() Nothing to repair, or no repair logic.");
            return;
        }
        qwz qwz2 = (qwz)this.auoe.btqa.atl(11805);
        qwz2.bfa(sFGUID);
        qwz2.aal(net.bpct);
        qwz2.dqd = this.aumn;
        qwz2.cjru = sFGUID;
        qwz2.aihv = sFGUIDArray;
        this.auoe.btqb.aah(qwz2);
    }

    public final void bkf(SFGUID sFGUID) {
        this.auoe.btqb.aah(fun.aaa(this.auoe.btqa, sFGUID, this.aumn, this.aumq.aoly.aobr, null));
    }

    public SFMessageBase chs(int n) {
        return (SFMessageBase)this.auoe.btqa.atl(n);
    }

    public final void abz(SFMessageBase sFMessageBase) {
        this.auoe.btqb.aah(sFMessageBase);
    }

    public final boolean aaf(hsa hsa2) {
        hsf hsf2 = this.aag(hsa2);
        if (hsf2 == null) {
            return false;
        }
        return hsf2.mkr() > 0.0f;
    }

    public final hsf aag(hsa hsa2) {
        Collection collection = this.aumq.mmo();
        Collection collection2 = nle.aaa(collection, hsf.class);
        for (hsf hsf2 : collection2) {
            if (!hsf2.aobs.aac(hsa2)) continue;
            return hsf2;
        }
        return null;
    }

    public final float dby(int n) {
        Collection collection = this.aumq.mmo();
        Collection collection2 = nle.aaa(collection, hsf.class);
        for (hsf hsf2 : collection2) {
            if (hsf2.aobs.Type != n) continue;
            return hsf2.mkr();
        }
        return 0.0f;
    }

    public final float dbz(int n) {
        Collection collection = this.aumq.mmo();
        Collection collection2 = nle.aaa(collection, hsf.class);
        for (hsf hsf2 : collection2) {
            if (hsf2.aobs.Type != n) continue;
            return hsf2.getAdvancementRate();
        }
        return 0.0f;
    }

    public final hsf oba() {
        return this.auqm;
    }

    public final SFVector3 obb() {
        return new SFVector3(Position);
    }

    public static SFVector3 cbw() {
        return Position;
    }

    public static int yle() {
        return cvjl;
    }

    public final SFVector3 obc() {
        return this.Rotation.shq();
    }

    public final int obd() {
        return ((nra)this.auoo.btz(SFManagerForCharacter.auki.auuh)).sti();
    }

    public final int obe() {
        return ((nra)this.auoo.btz(SFManagerForCharacter.aukj.auuh)).sti();
    }

    public final int ylf() {
        now now2 = this.auoo.btz(SFManagerForCharacter.cvja.auuh);
        int n = now2 instanceof nra ? ((nra)now2).sti() : 0;
        SFSlayerConfig sFSlayerConfig = SFGamelogicInfo.yrl();
        int n2 = sFSlayerConfig == null ? 0 : sFSlayerConfig.getBuyableTalismanSlots();
        return 1 + Math.min(Math.max(0, n), n2);
    }

    public SFClanAccessLevelType obf() {
        return SFClanAccessLevelType.getValueByOrdinal(this.obd());
    }

    public final EnumSet obg() {
        nra nra2 = (nra)this.auoo.btz(SFManagerForCharacter.aukh.auuh);
        if (nra2 == null) {
            return EnumSet.noneOf(SFClanRole.class);
        }
        int n = nra2.sti();
        return SFClanRole.decode(n, SFClanRole.class);
    }

    public final String obh() {
        String string = ((nrt)this.auoo.btz(SFManagerForCharacter.aukw.auuh)).suf();
        return string == null ? "0" : string;
    }

    public boolean obi() {
        npu npu2 = (npu)this.auoo.btz(SFManagerForCharacter.aukx.auuh);
        if (npu2 == null) {
            return false;
        }
        return npu2.sse();
    }

    public ndi obj() {
        return this.auoo.btz(SFManagerForCharacter.aukx.auuh).sqw();
    }

    public boolean xav() {
        npu npu2 = (npu)this.auoo.btz(SFManagerForCharacter.cvjf.auuh);
        if (npu2 == null) {
            return false;
        }
        return npu2.sse();
    }

    public ndi ylg() {
        return this.auoo.btz(SFManagerForCharacter.cvjf.auuh).sqw();
    }

    public final List bbz(String string) {
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : this.rqs.entrySet()) {
            nje nje2 = (nje)entry.getValue();
            if (!nje2.getResourceName().equals(string)) continue;
            arrayList.add(nje2);
        }
        return arrayList;
    }

    public final List aam(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : this.rqs.entrySet()) {
            nje nje2 = (nje)entry.getValue();
            if (!nje2.fnn().equals((Object)sFPaperdollConstants$LayerTypes)) continue;
            if (sFPaperdollConstants$LayerTypes.equals((Object)SFPaperdollConstants$LayerTypes.LAYER_WEAPON)) {
                arrayList.add(nje2);
                continue;
            }
            arrayList.add(nje2);
        }
        return arrayList;
    }

    public final Map obk() {
        return this.rqs;
    }

    public final int obl() {
        return ((nra)this.auoo.btz(SFManagerForCharacter.auky.auuh)).sti();
    }

    public final int obm() {
        return ((nra)this.auoo.btz(SFManagerForCharacter.aukz.auuh)).sti();
    }

    public final Map obn() {
        int n = this.obl();
        return SFSpecialEffectConstants.ccf(n);
    }

    public Map obo() {
        return SFSpecialEffectConstants.ccg(this.obm());
    }

    public void aaa(SFSpecialEffectConstants$CharacterEffectTypes sFSpecialEffectConstants$CharacterEffectTypes, int n) {
        int n2 = this.obm();
        Integer n3 = (Integer)this.auqs.get((Object)sFSpecialEffectConstants$CharacterEffectTypes);
        if (n3 == null) {
            n3 = 0;
        }
        n2 &= ~n3.intValue();
        afx afx2 = new afx();
        afx2.setType(4098);
        ((afm)afx2).aae(n2 |= n);
        SFGUID sFGUID = net.dgh;
        this.auoe.btqb.aah(eof.aaa(this.auoe.btqa, sFGUID, afx2));
    }

    public boolean ylh() {
        return ((nra)this.auoo.btz(SFManagerForCharacter.cvjg.auuh)).sti() == 0;
    }

    public void bzy(boolean bl) {
        afx afx2 = new afx();
        afx2.setType(4720);
        ((afm)afx2).aae(bl ? 0 : 1);
        SFGUID sFGUID = net.dgh;
        this.auoe.btqb.aah(eof.aaa(this.auoe.btqa, sFGUID, afx2));
    }

    public final boolean bca(String string) {
        BigDecimal bigDecimal;
        try {
            bigDecimal = new BigDecimal(string);
        }
        catch (NumberFormatException numberFormatException) {
            aumf.bro("Number format exception: " + String.valueOf(numberFormatException));
            return false;
        }
        return this.yli().compareTo(bigDecimal) >= 0;
    }

    public final BigDecimal yli() {
        BigDecimal bigDecimal;
        BigDecimal bigDecimal2 = new BigDecimal(Float.toString(this.aumq.mng()));
        try {
            bigDecimal = new BigDecimal(this.obh());
        }
        catch (NumberFormatException numberFormatException) {
            bigDecimal = new BigDecimal("0");
        }
        return bigDecimal2.max(bigDecimal);
    }

    public final String obp() {
        BigDecimal bigDecimal = new BigDecimal("0");
        try {
            bigDecimal = new BigDecimal(this.obh());
        }
        catch (NumberFormatException numberFormatException) {
            aumf.bro("Number format exception: " + String.valueOf(numberFormatException));
            return "0.00";
        }
        return SFMarketConstants.aab(bigDecimal);
    }

    public final String obq() {
        return ((nrt)this.auoo.btz(SFManagerForCharacter.aukk.auuh)).suf();
    }

    public final float obr() {
        return ((nqs)this.auoo.btz(SFManagerForCharacter.aukr.auuh)).sta();
    }

    public final float obs() {
        return ((nqs)this.auoo.btz(SFManagerForCharacter.auks.auuh)).sta();
    }

    public final float obt() {
        return ((nqs)this.auoo.btz(SFManagerForCharacter.aukt.auuh)).sta();
    }

    public final float obu() {
        return ((nqs)this.auoo.btz(SFManagerForCharacter.auku.auuh)).sta();
    }

    public final String obv() {
        String string = ((nrt)this.auoo.btz(SFManagerForCharacter.aukv.auuh)).suf();
        return string == null ? "" : string;
    }

    public final float obw() {
        return ((nqs)this.auoo.btz(SFManagerForCharacter.aukl.auuh)).sta();
    }

    public final float obx() {
        return ((nqs)this.auoo.btz(SFManagerForCharacter.aukm.auuh)).sta();
    }

    public final float vlq() {
        return ((nqs)this.auoo.btz(SFManagerForCharacter.cipl.auuh)).sta();
    }

    public final float vlr() {
        return ((nqs)this.auoo.btz(SFManagerForCharacter.cipm.auuh)).sta();
    }

    public final String ylj() {
        now now2 = this.auoo.btz(SFManagerForCharacter.cvio.auuh);
        String string = now2 instanceof nrt ? ((nrt)now2).suf() : null;
        return string == null ? "" : string;
    }

    public final float vls() {
        now now2 = this.auoo.btz(SFManagerForCharacter.cipn.auuh);
        return now2 instanceof nqs ? ((nqs)now2).sta() : 0.0f;
    }

    public final float vvj() {
        now now2 = this.auoo.btz(SFManagerForCharacter.cjvv.auuh);
        return now2 instanceof nqs ? ((nqs)now2).sta() : 0.0f;
    }

    public final float vvk() {
        now now2 = this.auoo.btz(SFManagerForCharacter.cjvw.auuh);
        return now2 instanceof nqs ? ((nqs)now2).sta() : 0.0f;
    }

    public final float vvl() {
        now now2 = this.auoo.btz(SFManagerForCharacter.cjvx.auuh);
        return now2 instanceof nqs ? ((nqs)now2).sta() : 0.0f;
    }

    public final float vlt() {
        return ((nqs)this.auoo.btz(SFManagerForCharacter.cipo.auuh)).sta();
    }

    public final float oby() {
        return ((nqs)this.auoo.btz(SFManagerForCharacter.aukn.auuh)).sta();
    }

    public final int obz() {
        return ((nra)this.auoo.btz(SFManagerForCharacter.aule.auuh)).sti();
    }

    public final float oca() {
        return ((nqs)this.auoo.btz(SFManagerForCharacter.auko.auuh)).sta();
    }

    public final float ocb() {
        return ((nqs)this.auoo.btz(SFManagerForCharacter.aukp.auuh)).sta();
    }

    public final float occ() {
        return ((nqs)this.auoo.btz(SFManagerForCharacter.aukq.auuh)).sta();
    }

    public final int ocd() {
        return ((nra)this.auoo.btz(SFManagerForCharacter.aula.auuh)).sti();
    }

    public final int oce() {
        return ((nra)this.auoo.btz(SFManagerForCharacter.aulb.auuh)).sti();
    }

    public final boolean ocf() {
        return ((npu)this.auoo.btz(SFManagerForCharacter.aulc.auuh)).sse();
    }

    public final boolean ocg() {
        return ((npu)this.auoo.btz(SFManagerForCharacter.auld.auuh)).sse();
    }

    public final void abj(hsc hsc2) {
        agj agj2 = hsc2.cxq(9648);
        if (agj2 == null) {
            return;
        }
        this.auoe.btqb.aah(eof.aaa(this.auoe.btqa, net.dgh, agj2));
    }

    private void och() {
        gzi gzi2 = (gzi)this.chs(11114);
        gzi2.bfa(this.aump);
        gzi2.aal(this.auqq.bcan);
        this.abz(gzi2);
    }

    public boolean bas() {
        return this.auqy;
    }

    public long bat() {
        return this.dqy;
    }

    public final void aab(gzj gzj2) {
        this.auqy = gzj2.lpo();
        this.dqy = gzj2.bat();
        this.aunx.say();
    }

    public final bab[] oci() {
        return this.auqn;
    }

    public final void ocj() {
        if (this.xav()) {
            this.auqq.aaa(new nlg[]{nfb.cyhd}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        fup fup2 = (fup)this.auoe.btqa.atl(8009);
        fup2.bfa(this.aumr.aoly.aobr);
        this.auoe.btqb.aah(fup2);
    }

    public final void abk(hsc hsc2) {
        if (hsc2.aobs.Type != SFResourceConstants.ukv) {
            return;
        }
        fvw fvw2 = (fvw)this.auoe.btqa.atl(7960);
        fvw2.bfa(hsc2.mjy());
        fvw2.zbe = hsc2.mjx();
        fvw2.ahxo = hsc2.aobr;
        fvw2.aiib = true;
        this.auoe.btqb.aah(fvw2);
    }

    public final void bcb(String string) {
        fvl fvl2 = (fvl)this.auoe.btqa.atl(8014);
        fvl2.bfa(this.aumv.aolx.aoly.aobr);
        fvl2.aigv = this.aumr.aolx.aoly.aobr;
        fvl2.zbf = this.aumr.aoly.aobr;
        fvl2.aihk = string;
        this.auoe.btqb.aah(fvl2);
    }

    public final void aau(hrv hrv2) {
        assert (this.amkw);
        assert (hrv2 != null);
        if (hrv2 instanceof hsc) {
            fvo fvo2 = (fvo)this.auoe.btqa.atl(7959);
            fvo2.bfa(((hsc)hrv2).mjy());
            fvo2.ili = hrv2.aobr;
            fvo2.xoi = true;
            this.auoe.btqb.aah(fvo2);
        }
    }

    public final void ock() {
        this.auqz = System.currentTimeMillis() + 2500L;
        this.ocl();
        if (!this.aura) {
            this.aumq.mma().aaa(true, new qlr(this));
            this.aura = true;
        }
    }

    public final void ocl() {
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes;
        hsc hsc2;
        HashSet<SFPaperdollConstants$LayerTypes> hashSet = new HashSet<SFPaperdollConstants$LayerTypes>();
        for (hrv hrv2 : this.aumq.mmo()) {
            if (!(hrv2 instanceof hsc) || !(hsc2 = (hsc)hrv2).mke() || (sFPaperdollConstants$LayerTypes = hsc2.mkb()) == null) continue;
            hashSet.add(sFPaperdollConstants$LayerTypes);
        }
        for (hrv hrv2 : this.aumq.mmo()) {
            if (!(hrv2 instanceof hsc) || (hsc2 = (hsc)hrv2).mke() || (sFPaperdollConstants$LayerTypes = hsc2.mkb()) == null) continue;
            boolean bl = false;
            for (SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes2 : SFPaperdollConstants$LayerTypes.ApparelLayerTypes) {
                if (sFPaperdollConstants$LayerTypes2 != sFPaperdollConstants$LayerTypes) continue;
                bl = true;
                break;
            }
            if (!bl || sFPaperdollConstants$LayerTypes != SFPaperdollConstants$LayerTypes.LAYER_RINGS && hashSet.contains((Object)sFPaperdollConstants$LayerTypes)) continue;
            this.aav(hsc2);
            hashSet.add(sFPaperdollConstants$LayerTypes);
        }
    }

    public final hsc whb() {
        for (hrv hrv2 : this.aumq.mmo()) {
            hsc hsc2;
            if (!(hrv2 instanceof hsc) || (hsc2 = (hsc)hrv2).mkb() != SFPaperdollConstants$LayerTypes.LAYER_LOOT_BAG || !hsc2.mke()) continue;
            return hsc2;
        }
        return null;
    }

    public final void aav(hrv hrv2) {
        assert (this.amkw);
        assert (hrv2 != null);
        if (this.auqq.mkz().antn.mfm()) {
            this.auqq.mkz().aaa("Oops!", "This action cannot be performed with the market window open!", new kuw[]{aurc}, null, aurc, aurc, new qls(this));
            return;
        }
        if (hrv2 instanceof hsf) {
            this.auoe.btqb.aah(esq.aaa(this.auoe.btqa, this.aumn, 3, hrv2.aobs.Type));
        } else if (hrv2 instanceof hsc) {
            this.auoe.btqb.aah(fvo.aad(this.auoe.btqa, ((hsc)hrv2).mjy(), hrv2.aobr));
        } else assert (false) : hrv2;
    }

    public final void bef(boolean bl) {
        fsk fsk2 = (fsk)new ekn().chs(2818);
        fsk2.bfa(net.bpbg);
        fsk2.aal(this.aumn);
        fsk2.agur = lnj.bdvk;
        fsk2.aicl = bl;
        this.auoe.btqb.aah(fsk2);
    }

    public void aap(boolean bl, boolean bl2) {
        fsk fsk2 = (fsk)new ekn().chs(2818);
        fsk2.bfa(net.bpbg);
        fsk2.aal(this.aumn);
        fsk2.agur = lnj.bduz;
        fsk2.aicl = bl;
        fsk2.aicm = bl2;
        this.auoe.btqb.aah(fsk2);
    }

    public void aaq(boolean bl, boolean bl2) {
        fsk fsk2 = (fsk)new ekn().chs(2818);
        fsk2.bfa(net.bpbg);
        fsk2.aal(this.aumn);
        fsk2.agur = lnj.bdva;
        fsk2.aicl = bl;
        fsk2.aicm = bl2;
        this.auoe.btqb.aah(fsk2);
    }

    public final void ocm() {
        esl esl2 = (esl)new ekn().chs(12803);
        esl2.bfa(this.aumn);
        esl2.afyg = true;
        this.auoe.btqb.aah(esl2);
    }

    public final void ocn() {
        esl esl2 = (esl)new ekn().chs(12803);
        esl2.bfa(this.aumn);
        esl2.afyg = false;
        this.auoe.btqb.aah(esl2);
    }

    public final void oco() {
        this.auoe.btqb.aah(esj.aaa(this.auoe.btqa, this.aumn));
    }

    public final void ocp() {
        this.auoe.btqb.aah(ess.aaa(this.auoe.btqa, this.aumn, aumj));
    }

    public final void ocq() {
        this.auoe.btqb.aah(gqu.aah(this.auoe.btqa, this.aumn, 1));
    }

    public final void ocr() {
        this.auoe.btqb.aah(gqu.aah(this.auoe.btqa, this.aumn, 2));
    }

    public final void aaa(String string, Set set2) {
        this.ciyq = null;
        if (set2 != null && !set2.isEmpty()) {
            this.ciyq = new int[set2.size()];
            int n = 0;
            for (Integer n2 : set2) {
                this.ciyq[n++] = n2;
            }
        }
        ezo ezo2 = (ezo)this.chs(13831);
        ezo2.bfa(this.aump);
        ezo2.aal(this.auqq.bcan);
        ezo2.acy(string);
        ezo2.bgr(this.aump);
        this.abz(ezo2);
    }

    public final void bcc(String string) {
        this.aaa(string, null);
    }

    private void vmu() {
        ezm ezm2 = (ezm)this.chs(13915);
        ezm2.aal(this.auqq.bcan);
        ezm2.bfa(this.auqw.autk);
        ezm2.agms = this.aump;
        ezm2.qxs = this.ciyq;
        ezm2.llc = this.auqw.isLawful();
        ezm2.llb = !this.auqw.isLawful();
        ezm2.aboj = true;
        this.abz(ezm2);
        this.ciyq = null;
    }

    public final void aab(SFGUID sFGUID, SFClanPoliticsTypes sFClanPoliticsTypes) {
        if (!this.oal()) {
            return;
        }
        if (!this.obg().contains((Object)SFClanRole.DIPLOMAT)) {
            return;
        }
        fbz fbz2 = (fbz)this.chs(13838);
        fbz2.aal(this.auqq.bcan);
        fbz2.bfa(this.auqw.autk);
        fbz2.ahp(sFGUID);
        fbz2.bgq(this.aump);
        fbz2.clj(sFClanPoliticsTypes.ordinal());
        this.abz(fbz2);
    }

    public final void bcd(String string) {
        if (!this.oal()) {
            return;
        }
        emw emw2 = (emw)this.chs(30209);
        emw2.aal(this.auqq.bcan);
        emw2.bfa(this.aump);
        emw2.bgb(this.auqw.autk);
        emw2.bgc(this.aump);
        emw2.ajo(string);
        this.abz(emw2);
    }

    public final void aaa(jls jls2) {
        if (!this.oal()) {
            return;
        }
        if (jls2.aab(this.auqw)) {
            return;
        }
        ezm ezm2 = (ezm)this.chs(13915);
        ezm2.aal(this.auqq.bcan);
        ezm2.bfa(this.auqw.autk);
        ezm2.agms = this.aump;
        ezm2.qxs = jls2.aban;
        int n = 0;
        if (jls2.abam != null) {
            for (int n2 : jls2.abam) {
                n += n2;
            }
        }
        ezm2.llb = n <= 0;
        ezm2.llc = n >= 0;
        ezm2.aboj = jls2.agod == 1;
        this.abz(ezm2);
    }

    public final void aaa(SFGUID[] sFGUIDArray, int[] nArray, int[] nArray2) {
        if (!this.oal()) {
            return;
        }
        SFGUID sFGUID = net.dwn(this.aumo);
        fba fba2 = (fba)this.auoe.btqa.atl(13893);
        fba2.aal(this.auqq.bcan);
        fba2.bfa(this.auqw.autk);
        fba2.aglw = sFGUID;
        fba2.afoz = this.obd();
        fba2.abyi = sFGUIDArray;
        fba2.abop = nArray;
        fba2.aboq = nArray2;
        this.auoe.btqb.aah(fba2);
    }

    public final void aaw(Map map2) {
        fav fav2 = (fav)this.chs(13947);
        fav2.aal(this.auqq.bcan);
        fav2.bfa(this.auqw.autk);
        fav2.bgt(this.aump);
        int n = 0;
        SFGUID[] sFGUIDArray = new SFGUID[map2.size()];
        int[] nArray = new int[map2.size()];
        for (Map.Entry entry : map2.entrySet()) {
            SFGUID sFGUID = (SFGUID)entry.getKey();
            EnumSet enumSet = (EnumSet)entry.getValue();
            sFGUIDArray[n] = sFGUID;
            nArray[n] = SFClanRole.encode(enumSet);
            ++n;
        }
        fav2.aar(sFGUIDArray);
        fav2.abp(nArray);
        this.abz(fav2);
    }

    public void aac(fau fau2) {
        this.bce(null);
    }

    private static String aab(String[] stringArray, int n, String string) {
        return stringArray != null && n >= 0 && n < stringArray.length && stringArray[n] != null ? stringArray[n] : string;
    }

    private static int aab(int[] nArray, int n, int n2) {
        return nArray != null && n >= 0 && n < nArray.length ? nArray[n] : n2;
    }

    public List ocs() {
        return this.aurd;
    }

    public void aaa(fcs fcs2) {
        SFWarpGateClanManager$ClanRequestType sFWarpGateClanManager$ClanRequestType = SFWarpGateClanManager$ClanRequestType.getType(fcs2.getRequestType());
        switch (sFWarpGateClanManager$ClanRequestType) {
            case BrowseClan: {
                this.aurd.clear();
                for (int i = 0; i < fcs2.kwc().length; ++i) {
                    ArrayList<String> arrayList = new ArrayList<String>();
                    jlt jlt2 = new jlt(this);
                    jlt2.autk = fcs2.kwc()[i];
                    jlt2.amo = SFManagerForCharacter.aab(fcs2.kwd(), i, "");
                    jlt2.autw = SFManagerForCharacter.aab(fcs2.kwe(), i, 0);
                    jlt2.autx = SFManagerForCharacter.aab(fcs2.kwf(), i, "");
                    jlt2.abal = fcs2.kwm();
                    jlt2.clgi = SFManagerForCharacter.aab(fcs2.kwj(), i, -1);
                    for (int j = SFManagerForCharacter.aab(fcs2.kwg(), i, 0); j != 0; j ^= Integer.lowestOneBit(j)) {
                        int n = Integer.numberOfTrailingZeros(j);
                        String string = SFDarkfallConstants.aal(n);
                        if (string == null) continue;
                        arrayList.add(string);
                        jlt2.anz.add(n);
                    }
                    jlt2.agrm = arrayList.toArray(new String[0]);
                    jlt2.agoc = SFManagerForCharacter.aab(fcs2.kwh(), i, "");
                    if (fcs2.uxd() != null && i < fcs2.uxd().length) {
                        jlt2.cfrt = SFClanRole.decode(fcs2.uxd()[i], SFClanTag.class);
                    }
                    this.aurd.add(jlt2);
                    if (!this.oal() || this.auqw.autk == null || !this.auqw.autk.equals(jlt2.autk)) continue;
                    this.auqw.agoc = jlt2.agoc;
                    this.aunr.say();
                }
                this.aunu.say();
                break;
            }
            case ClanConfiguration: {
                this.auqw.abam = fcs2.kwj();
                this.auqw.aban = fcs2.kwk();
                this.auqw.agod = fcs2.kwl();
                this.aunr.say();
                break;
            }
            case OwnClanMotto: {
                if (!this.oal()) break;
                this.auqw.agoc = fcs2.kwh() != null && fcs2.kwh().length > 0 ? fcs2.kwh()[0] : "Motto not set";
                this.aunr.say();
                break;
            }
            default: {
                aumf.bro("Request not recognized: " + String.valueOf((Object)sFWarpGateClanManager$ClanRequestType));
            }
        }
    }

    public void aab(fbb fbb2) {
        for (int i = 0; i < fbb2.abyi.length; ++i) {
            SFGUID sFGUID = fbb2.abyi[i];
            jjm jjm2 = (jjm)this.auqv.get(sFGUID);
            if (jjm2 == null) continue;
            jjm2.auhg = jjm2.auhf;
        }
        this.aaa((Integer)this.aurm.bszv, (Integer)this.aurm.bszw, (String)this.aurm.bszx, SFClanRole.MEMBER);
    }

    public nfo wfh() {
        return this.clgb;
    }

    public boolean bte(SFGUID sFGUID) {
        return sFGUID != null && this.clfz.contains(sFGUID);
    }

    public final void bkg(SFGUID sFGUID) {
        this.clga = sFGUID;
        fcv fcv2 = (fcv)this.chs(13917);
        fcv2.aal(this.auqq.bcan);
        fcv2.bfa(this.aump);
        fcv2.esz = sFGUID;
        fcv2.mvx = this.aump;
        this.abz(fcv2);
    }

    public final void aee(List list) {
        if (!this.oal()) {
            return;
        }
        if (list.isEmpty()) {
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[list.size()];
        int[] nArray = new int[sFGUIDArray.length];
        for (int i = 0; i < list.size(); ++i) {
            sFGUIDArray[i] = ((kni)list.get(i)).fkx();
            nArray[i] = ((kni)list.get(i)).pjn();
        }
        SFGUID sFGUID = net.dwn(this.aumo);
        fat fat2 = (fat)this.auoe.btqa.atl(13834);
        fat2.aal(this.auqq.bcan);
        fat2.bfa(this.auqw.autk);
        fat2.aglw = sFGUID;
        fat2.abyi = sFGUIDArray;
        fat2.aboo = nArray;
        this.auoe.btqb.aah(fat2);
    }

    public final void oct() {
        this.ocu();
        this.odd();
        this.odc();
    }

    public final void ocu() {
        fag fag2 = (fag)this.auoe.btqa.atl(13825);
        fag2.aal(this.auqq.bcan);
        fag2.bfa(this.aump);
        this.auoe.btqb.aah(fag2);
    }

    public final void bkh(SFGUID sFGUID) {
        this.auqx = null;
        fag fag2 = (fag)this.auoe.btqa.atl(13825);
        fag2.aal(this.auqq.bcan);
        fag2.bfa(sFGUID);
        fag2.blt(-4);
        this.auoe.btqb.aah(fag2);
    }

    public final void acr(SFGUID sFGUID, int n) {
        if (!this.oal()) {
            return;
        }
        if (!this.obg().contains((Object)SFClanRole.DIPLOMAT)) {
            return;
        }
        fbz fbz2 = (fbz)this.chs(13838);
        fbz2.aal(this.auqq.bcan);
        fbz2.bfa(this.auqw.autk);
        fbz2.ahp(sFGUID);
        fbz2.bgq(this.aump);
        fbz2.clk(n);
        fbz2.clj(SFClanPoliticsTypes.SET_STANDING.ordinal());
        this.aure = sFGUID;
        this.abz(fbz2);
    }

    public final void aab(SFGUID sFGUID, int n, String string) {
        if (!this.oal()) {
            return;
        }
        if (!this.obg().contains((Object)SFClanRole.DIPLOMAT)) {
            return;
        }
        fbz fbz2 = (fbz)this.chs(13838);
        fbz2.aal(this.auqq.bcan);
        fbz2.bfa(this.auqw.autk);
        fbz2.ahp(sFGUID);
        fbz2.acy(string);
        fbz2.bgq(this.aump);
        fbz2.clj(n);
        this.aure = sFGUID;
        this.abz(fbz2);
    }

    private boolean aaa(SFClanOperationsResult sFClanOperationsResult) {
        switch (sFClanOperationsResult) {
            case CLAN_SET_AS_ALLY: 
            case CLAN_SET_AS_ENEMY: 
            case CLAN_SET_AS_NEUTRAL: 
            case CLAN_SET_AS_FRIEND: 
            case CLAN_SET_AS_WEARY: 
            case WAR_TIMER_STARTED: {
                return true;
            }
        }
        return false;
    }

    private nlg ocv() {
        long l;
        long l2;
        if (this.aure != null && this.aurf.containsKey(this.aure) && (l2 = 1200000L - (l = System.currentTimeMillis() - (Long)this.aurf.get(this.aure))) > 0L) {
            long l3 = l2 / 60000L;
            long l4 = l2 % 60000L / 1000L;
            String string = l3 + " min, " + l4 + " sec";
            return nfb.bshk.aad(new nly(string));
        }
        return nfb.bshj;
    }

    public void aab(fca fca2) {
        nlg nlg2;
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.getValueByOrdinal(fca2.kva());
        if (this.aure != null && this.aaa(sFClanOperationsResult)) {
            this.aurf.put(this.aure, System.currentTimeMillis());
        }
        switch (sFClanOperationsResult) {
            case CLAN_SET_AS_ALLY: 
            case CLAN_SET_AS_ENEMY: 
            case CLAN_SET_AS_NEUTRAL: 
            case CLAN_SET_AS_FRIEND: 
            case CLAN_SET_AS_WEARY: {
                nlg2 = nfb.bshh;
                break;
            }
            case WAR_TIMER_STARTED: {
                nlg2 = nfb.bshi;
                break;
            }
            case TIME_STILL_FROZEN: {
                nlg2 = this.ocv();
                break;
            }
            case NOT_ENOUGH_GOLD_TO_START_A_WAR: {
                nlg2 = nfb.bshl;
                break;
            }
            case NOT_CORRECT_PREVIOUS_STATE: {
                nlg2 = nfb.bshm;
                break;
            }
            case STATE_ALREADY_SET: {
                nlg2 = nfb.bshn;
                break;
            }
            case INVALID_ACCESS_LEVEL: 
            case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                nlg2 = nfb.bsho;
                break;
            }
            case WAR_ALREADY_REQUESTED: 
            case ANOTHER_WAR_ALREADY_REQUESTED: 
            case PENDING_WAR_ALREADY_REQUESTED_FROM_TARGET_CLAN: {
                nlg2 = nfb.bshp;
                break;
            }
            case CAN_NOT_START_ANOTHER_WAR: {
                nlg2 = nfb.bshq;
                break;
            }
            case PEACE_OFFER_SENT: {
                nlg2 = nfb.bshr;
                break;
            }
            case PEACE_OFFER_ACCEPTED: {
                nlg2 = nfb.bshs;
                break;
            }
            case PEACE_OFFER_REJECTED: {
                nlg2 = nfb.bsht;
                break;
            }
            case PEACE_OFFER_CANCELED: {
                nlg2 = nfb.bshu;
                break;
            }
            case NO_PEACE_OFFER_FROM: {
                nlg2 = nfb.bshv;
                break;
            }
            case NO_PEACE_OFFER_TO: {
                nlg2 = nfb.bshw;
                break;
            }
            case CLAN_LOCKED_FOR_CONQUEST: {
                nlg2 = nfb.bshx;
                break;
            }
            case LAWFUL_LAWLESS_OR_RACE_ALLIANCE_MISMATCH: {
                nlg2 = nfb.clir;
                break;
            }
            case NO_RESULT: {
                return;
            }
            default: {
                nlg2 = nfb.bshy;
            }
        }
        if (this.oal() && this.aab(sFClanOperationsResult)) {
            this.ocx();
        }
        this.auqq.aaa(new nlg[]{nlg2}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
    }

    private boolean aab(SFClanOperationsResult sFClanOperationsResult) {
        return sFClanOperationsResult == SFClanOperationsResult.PEACE_OFFER_SENT || sFClanOperationsResult == SFClanOperationsResult.PEACE_OFFER_ACCEPTED || sFClanOperationsResult == SFClanOperationsResult.PEACE_OFFER_REJECTED || sFClanOperationsResult == SFClanOperationsResult.PEACE_OFFER_CANCELED || sFClanOperationsResult == SFClanOperationsResult.NO_PEACE_OFFER_FROM || sFClanOperationsResult == SFClanOperationsResult.NO_PEACE_OFFER_TO;
    }

    public final void bki(SFGUID sFGUID) {
        fce fce2 = (fce)this.chs(13929);
        fce2.bfa(this.auqw.autk);
        fce2.aal(this.auqq.bcan);
        fce2.aghw = new SFGUID[]{sFGUID};
        fce2.afxe = -1;
        fce2.afxf = 0;
        this.abz(fce2);
    }

    public fcf ocw() {
        return this.aurg;
    }

    public final void aab(fcf fcf2) {
        this.aurg = fcf2;
        this.auny.say();
    }

    public final void ocx() {
        if (!this.oal()) {
            return;
        }
        fbr fbr2 = (fbr)this.chs(13869);
        fbr2.bfa(this.auqw.autk);
        fbr2.aal(this.auqq.bcan);
        fbr2.aglw = this.aump;
        fbr2.afxe = 0;
        fbr2.afxf = 20;
        this.abz(fbr2);
    }

    public nfo ocy() {
        return this.aurl;
    }

    public final int bkj(SFGUID sFGUID) {
        fbs fbs2 = this.aurk;
        if (fbs2 == null || sFGUID == null || fbs2.aghw == null || fbs2.agqd == null) {
            return 0;
        }
        for (int i = 0; i < fbs2.aghw.length && i < fbs2.agqd.length; ++i) {
            if (!sFGUID.equals(fbs2.aghw[i])) continue;
            return fbs2.agqd[i] ? 1 : 2;
        }
        return 0;
    }

    public final void aaa(fbs fbs2) {
        this.aurk = fbs2;
        this.aurl.say();
    }

    public final void ocz() {
        if (!this.oal()) {
            return;
        }
        fcr fcr2 = (fcr)this.chs(13949);
        fcr2.bfa(this.auqw.autk);
        fcr2.clt(SFWarpGateClanManager$ClanRequestType.ClanConfiguration.ordinal());
        fcr2.aal(this.auqq.bcan);
        if (this.oal()) {
            fcr2.bge(this.auqw.autk);
            fcr2.ahp(this.auqw.autk);
        }
        this.abz(fcr2);
    }

    public final void aaa(int n, int n2, String string, String string2, String string3) {
        this.aaa(n, n2, string, string2, string3, null);
    }

    public final void aaa(int n, int n2, String string, String string2, String string3, int[] nArray) {
        this.aaa(n, n2, string, string2, string3, nArray, null);
    }

    public final void aaa(int n, int n2, String string, String string2, String string3, int[] nArray, int[] nArray2) {
        fcr fcr2 = (fcr)this.chs(13949);
        fcr2.bfa(this.aump);
        fcr2.clt(SFWarpGateClanManager$ClanRequestType.BrowseClan.ordinal());
        fcr2.aal(this.auqq.bcan);
        fcr2.clr(n);
        fcr2.cls(n2);
        fcr2.auu(string);
        fcr2.auw(string2);
        fcr2.auv(string3);
        fcr2.adm(nArray);
        fcr2.ads(nArray2);
        if (this.oal()) {
            fcr2.bge(this.auqw.autk);
        }
        this.abz(fcr2);
    }

    public final void oda() {
        if (!this.oal()) {
            return;
        }
        fcr fcr2 = (fcr)this.chs(13949);
        fcr2.bfa(this.aump);
        fcr2.clt(SFWarpGateClanManager$ClanRequestType.OwnClanMotto.ordinal());
        fcr2.aal(this.auqq.bcan);
        fcr2.bge(this.auqw.autk);
        this.abz(fcr2);
    }

    public final void aaa(Filters$TimeFilters filters$TimeFilters, Filters$VaultSourceFilters filters$VaultSourceFilters, Filters$VaultTypeFilters filters$VaultTypeFilters, String string, String string2, String string3, int n, int n2) {
        if (this.auqw == null) {
            nhv.acv("SFManagerForCharacter", "sendClanVaultRequest() player does not have a clan.");
            return;
        }
        if (this.auqw.ehf() == null) {
            nhv.acv("SFManagerForCharacter", "sendClanVaultRequest() player clan guid is null.");
            return;
        }
        if (!this.obg().contains((Object)SFClanRole.AUDITOR)) {
            nhv.acv("SFManagerForCharacter", "sendClanVaultRequest() player does not have auditor role.");
            return;
        }
        fdg fdg2 = (fdg)this.chs(13956);
        fdg2.bfa(this.aump);
        fdg2.agsz = filters$VaultTypeFilters.ordinal();
        fdg2.agpw = filters$TimeFilters.ordinal();
        fdg2.agsy = filters$VaultSourceFilters.ordinal();
        fdg2.agrw = string;
        fdg2.agrx = string2;
        fdg2.agry = string3;
        fdg2.agtb = n;
        fdg2.agtc = n2;
        fdg2.abab = this.auqw.ehf();
        fdg2.aal(this.auqq.bcan);
        this.abz(fdg2);
    }

    public final boolean aai(String string, String string2, int n) {
        if (this.auqw == null) {
            return false;
        }
        if (this.auqw.ehf() == null) {
            return false;
        }
        ewl ewl2 = (ewl)this.chs(18702);
        ewl2.bfa(this.aump);
        ewl2.aal(this.auqq.bcan);
        ewl2.gql = string;
        ewl2.ablp = string2;
        ewl2.aggz = n;
        ewl2.aghb = SFClanRole.encode(this.obg());
        ewl2.hnr = this.auqw.ehf();
        this.abz(ewl2);
        return true;
    }

    public final void aaa(int n, String string, int[] nArray) {
        if (this.auqw == null) {
            return;
        }
        if (this.auqw.ehf() == null) {
            return;
        }
        fbn fbn2 = (fbn)this.chs(13958);
        fbn2.bfa(this.aump);
        fbn2.agpw = n;
        fbn2.agpx = string;
        fbn2.agpy = nArray;
        fbn2.abab = this.auqw.ehf();
        fbn2.aal(this.auqq.bcan);
        this.abz(fbn2);
    }

    public final void ahb(int n, int n2) {
        this.aaa(n, n2, null, SFClanRole.MEMBER);
    }

    public final void aaa(int n, int n2, String string, SFClanRole sFClanRole) {
        int n3 = 0;
        if (n2 >= 1) {
            n3 = n2 * n - n;
        }
        fbd fbd2 = (fbd)this.chs(13845);
        fbd2.bfa(this.aump);
        fbd2.dqd = this.aump;
        fbd2.afxf = n;
        fbd2.afxe = n3;
        fbd2.aggz = SFDarkfallConfig$SortSearchBy.RANK.ordinal();
        fbd2.ablp = "desc";
        fbd2.agpi = string;
        fbd2.agpj = sFClanRole.ordinal();
        this.abz(fbd2);
        this.aurm.bszv = n;
        this.aurm.bszw = n3;
        this.aurm.bszx = string;
    }

    public final boolean wfi() {
        if (this.clgd == 0L) {
            return false;
        }
        if (System.currentTimeMillis() >= this.clgd) {
            this.clgd = 0L;
            return false;
        }
        return true;
    }

    public final long wfj() {
        if (!this.wfi()) {
            return 0L;
        }
        return this.clgd - System.currentTimeMillis();
    }

    public final void odb() {
        if (this.wfi()) {
            return;
        }
        fax fax2 = (fax)this.chs(13836);
        fax2.aal(this.auqq.bcan);
        fax2.bfa(this.auqw.autk);
        fax2.cle(SFClanMemberOperations.MemberLeave.ordinal());
        fax2.bgq(this.aump);
        fax2.cld(SFClanAccessLevelType.NoMember.ordinal());
        fax2.aru(this.aump);
        this.abz(fax2);
        this.clgd = System.currentTimeMillis() + 900000L;
        this.aunr.say();
    }

    public final void dca(int n) {
        if (this.auqw == null) {
            return;
        }
        if (!this.obg().contains((Object)SFClanRole.DIPLOMAT)) {
            return;
        }
        faa faa2 = (faa)this.chs(13954);
        faa2.blt(faa.agnq);
        faa2.bfa(this.auqw.autk);
        faa2.bgs(this.aump);
        faa2.ahp(this.auqw.autk);
        faa2.ckv(n);
        this.abz(faa2);
    }

    public final void aaa(Map.Entry entry) {
        if (this.auqw == null) {
            return;
        }
        if (!this.obg().contains((Object)SFClanRole.DIPLOMAT)) {
            return;
        }
        SFGUID sFGUID = (SFGUID)entry.getKey();
        bpi bpi2 = (bpi)entry.getValue();
        faa faa2 = (faa)this.chs(13954);
        faa2.blt(faa.agno);
        faa2.bfa(sFGUID);
        faa2.cku(bpi2.erc());
        faa2.bgs(this.aump);
        faa2.ahp(this.auqw.autk);
        faa2.ckv(bpi2.ere());
        faa2.aix(bpi2.erd());
        this.abz(faa2);
    }

    public final void odc() {
        if (this.auqw == null) {
            return;
        }
        if (!this.obg().contains((Object)SFClanRole.DIPLOMAT)) {
            return;
        }
        faa faa2 = (faa)this.chs(13954);
        faa2.blt(faa.agnn);
        faa2.aal(this.auqq.bcan);
        faa2.bgs(this.aump);
        faa2.bfa(this.auqw.autk);
        this.abz(faa2);
    }

    public void aab(fab fab2) {
        this.auqu.clear();
        Collections.addAll(this.auqu, fab2.kup());
        this.maa = fab2.erf();
        this.aumx.say();
    }

    public final void bce(String string) {
        if (!this.obg().contains((Object)SFClanRole.PERSONNEL_AUDITING)) {
            return;
        }
        fcj fcj2 = (fcj)this.chs(13877);
        fcj2.aal(this.auqq.bcan);
        fcj2.bgs(this.aump);
        fcj2.bfa(this.aump);
        fcj2.aut(string);
        this.abz(fcj2);
    }

    public final void odd() {
        if (this.auqw == null || this.auqw.autk == null || this.auqw.autk == SFGUID.DUMMY_GUID) {
            return;
        }
        eyt eyt2 = (eyt)this.chs(13939);
        eyt2.aal(this.auqq.bcan);
        eyt2.bfa(this.auqw.autk);
        this.abz(eyt2);
    }

    public final void ode() {
        if (this.auqw == null || this.auqw.autk == null || this.auqw.autk == SFGUID.DUMMY_GUID) {
            return;
        }
        fae fae2 = (fae)this.chs(13873);
        fae2.aal(this.auqq.bcan);
        fae2.bfa(this.auqw.autk);
        this.abz(fae2);
    }

    public final void bcf(String string) {
        if (this.auqw == null || this.auqw.autk == null || this.auqw.autk == SFGUID.DUMMY_GUID) {
            return;
        }
        if (string == null) {
            string = "";
        }
        fcu fcu2 = (fcu)this.chs(13965);
        fcu2.aal(this.auqq.bcan);
        fcu2.bfa(this.auqw.autk);
        fcu2.aglw = this.aump;
        fcu2.abxn = string;
        this.abz(fcu2);
        this.auqw.agoc = string;
        this.aunr.say();
    }

    public final boolean odf() {
        return this.oal() && this.obf() != null && this.obf().canEditMotto();
    }

    public final void odg() {
        if (this.auqw == null || this.auqw.autk == null || this.auqw.autk == SFGUID.DUMMY_GUID) {
            return;
        }
        fal fal2 = (fal)this.chs(13863);
        fal2.aal(this.auqq.bcan);
        fal2.bfa(this.auqw.autk);
        fal2.aru(this.aump);
        this.abz(fal2);
    }

    public final void abk(String string, String string2) {
        if (this.auqw == null || this.auqw.autk == null || this.auqw.autk == SFGUID.DUMMY_GUID) {
            return;
        }
        if (string == null || string2 == null || string.trim().length() == 0 || string2.trim().length() == 0) {
            return;
        }
        fan fan2 = (fan)this.chs(13861);
        fan2.aal(this.auqq.bcan);
        fan2.bfa(this.auqw.autk);
        fan2.aglw = this.aump;
        fan2.rjq = SFClanKOSOperationType.AddPlayer.ordinal();
        fan2.FirstName = string.trim();
        fan2.LastName = string2.trim();
        this.abz(fan2);
    }

    public final void bkk(SFGUID sFGUID) {
        if (this.auqw == null || this.auqw.autk == null || this.auqw.autk == SFGUID.DUMMY_GUID || sFGUID == null) {
            return;
        }
        fan fan2 = (fan)this.chs(13861);
        fan2.aal(this.auqq.bcan);
        fan2.bfa(this.auqw.autk);
        fan2.aglw = this.aump;
        fan2.rjq = SFClanKOSOperationType.RemovePlayer.ordinal();
        fan2.agou = sFGUID;
        this.abz(fan2);
    }

    public final nfo odh() {
        return this.aunz;
    }

    public final SFGUID[] odi() {
        return this.auoa;
    }

    public final String[] odj() {
        return this.auob;
    }

    public final String[] odk() {
        return this.auoc;
    }

    public final int odl() {
        return this.auod;
    }

    public final void odm() {
        if (this.auqw == null || this.auqw.autk == null || this.auqw.autk == SFGUID.DUMMY_GUID) {
            return;
        }
        eyv eyv2 = (eyv)this.chs(13888);
        eyv2.aal(this.auqq.bcan);
        eyv2.bfa(this.auqw.autk);
        eyv2.dqd = this.aump;
        eyv2.rjq = 0;
        eyv2.afxe = 0;
        eyv2.afxf = 1000;
        this.abz(eyv2);
    }

    public final void abl(String string, String string2) {
        if (this.auqw == null || this.auqw.autk == null || this.auqw.autk == SFGUID.DUMMY_GUID) {
            return;
        }
        if (string == null || string2 == null || string.trim().length() == 0 || string2.trim().length() == 0) {
            return;
        }
        eyv eyv2 = (eyv)this.chs(13888);
        eyv2.aal(this.auqq.bcan);
        eyv2.bfa(this.auqw.autk);
        eyv2.dqd = this.aump;
        eyv2.rjq = 1;
        eyv2.FirstName = string.trim();
        eyv2.LastName = string2.trim();
        this.abz(eyv2);
    }

    public final void abm(String string, String string2) {
        if (this.auqw == null || this.auqw.autk == null || this.auqw.autk == SFGUID.DUMMY_GUID) {
            return;
        }
        if (string == null || string2 == null || string.trim().length() == 0 || string2.trim().length() == 0) {
            return;
        }
        eyv eyv2 = (eyv)this.chs(13888);
        eyv2.aal(this.auqq.bcan);
        eyv2.bfa(this.auqw.autk);
        eyv2.dqd = this.aump;
        eyv2.rjq = 2;
        eyv2.FirstName = string.trim();
        eyv2.LastName = string2.trim();
        this.abz(eyv2);
    }

    public final nfo odn() {
        return this.aupv;
    }

    public final SFGUID[] odo() {
        return this.aupr;
    }

    public final String[] odp() {
        return this.aups;
    }

    public final String[] odq() {
        return this.aupt;
    }

    public final int odr() {
        return this.aupu;
    }

    public final void bqa(SFGUID sFGUID) {
        if (this.auqw == null || this.auqw.autk == null || this.auqw.autk == SFGUID.DUMMY_GUID || sFGUID == null) {
            nhv.aav(0, "SFManagerForCharacter", "sendClanMemberNoteFetchRequest() blocked by guard - clan=" + String.valueOf(this.auqw) + " clan.guid=" + String.valueOf(this.auqw == null ? "n/a" : this.auqw.autk) + " memberGuid=" + String.valueOf(sFGUID));
            return;
        }
        nhv.aav(0, "SFManagerForCharacter", "sendClanMemberNoteFetchRequest() sending for memberGuid=" + String.valueOf(sFGUID) + " RequesterGUID(playerPSOGUID)=" + String.valueOf(this.aump) + " clan.guid=" + String.valueOf(this.auqw.autk));
        knd knd2 = (knd)this.chs(13970);
        knd2.aal(this.auqq.bcan);
        knd2.bfa(this.auqw.autk);
        knd2.ccpc = this.aump;
        knd2.dqd = sFGUID;
        knd2.rjq = 0;
        this.abz(knd2);
    }

    public final void abl(SFGUID sFGUID, String string) {
        if (this.auqw == null || this.auqw.autk == null || this.auqw.autk == SFGUID.DUMMY_GUID || sFGUID == null) {
            return;
        }
        knd knd2 = (knd)this.chs(13970);
        knd2.aal(this.auqq.bcan);
        knd2.bfa(this.auqw.autk);
        knd2.ccpc = this.aump;
        knd2.dqd = sFGUID;
        knd2.rjq = 1;
        knd2.bvqm = string != null ? string : "";
        this.abz(knd2);
    }

    public final nfo vbn() {
        return this.cfqz;
    }

    public final SFGUID vbo() {
        return this.cfqx;
    }

    public final String vbp() {
        return this.cfqy;
    }

    public final void aam(SFGUID sFGUID, int n, int n2) {
        if (this.auqw == null || this.auqw.autk == null || this.auqw.autk == SFGUID.DUMMY_GUID || sFGUID == null) {
            return;
        }
        knh knh2 = (knh)this.chs(13974);
        knh2.aal(this.auqq.bcan);
        knh2.bfa(this.auqw.autk);
        knh2.ccpc = this.aump;
        knh2.lms = sFGUID;
        knh2.aglv = n;
        knh2.abor = n2;
        this.abz(knh2);
    }

    public final nfo vbq() {
        return this.cfrf;
    }

    public final SFGUID vbr() {
        return this.cfrb;
    }

    public final int vbs() {
        return this.cfrc;
    }

    public final int vbt() {
        return this.cfrd;
    }

    public final int vbu() {
        return this.cfre;
    }

    public final void vbv() {
        if (this.auqw == null || this.auqw.autk == null || this.auqw.autk == SFGUID.DUMMY_GUID) {
            return;
        }
        kvk kvk2 = (kvk)this.chs(13972);
        kvk2.aal(this.auqq.bcan);
        kvk2.bfa(this.auqw.autk);
        kvk2.ccpc = this.aump;
        kvk2.rjq = 0;
        this.abz(kvk2);
    }

    public final void adq(int[] nArray) {
        if (this.auqw == null || this.auqw.autk == null || this.auqw.autk == SFGUID.DUMMY_GUID) {
            return;
        }
        kvk kvk2 = (kvk)this.chs(13972);
        kvk2.aal(this.auqq.bcan);
        kvk2.bfa(this.auqw.autk);
        kvk2.ccpc = this.aump;
        kvk2.rjq = 1;
        kvk2.cewj = nArray != null ? nArray : new int[]{};
        this.abz(kvk2);
    }

    public final nfo vbw() {
        return this.cfrj;
    }

    public final EnumSet vbx() {
        return this.cfrh;
    }

    public final int vby() {
        return this.cfri;
    }

    public final void dcb(int n) {
        this.auqw.auts = n;
        if (this.auqw.auts == this.auqw.autr) {
            return;
        }
        if (!this.oal()) {
            return;
        }
        eyp eyp2 = (eyp)this.chs(13941);
        eyp2.aal(this.auqq.bcan);
        eyp2.aglv = n;
        eyp2.bfa(this.auqw.ehf());
        eyp2.aglw = this.aump;
        this.abz(eyp2);
    }

    public final void dcc(int n) {
        this.auqw.autu = n;
        if (this.auqw.autu == this.auqw.autt) {
            return;
        }
        if (!this.oal()) {
            return;
        }
        fac fac2 = (fac)this.chs(13871);
        fac2.aal(this.auqq.bcan);
        fac2.abor = n;
        fac2.bfa(this.auqw.ehf());
        fac2.aglw = this.aump;
        this.abz(fac2);
    }

    public final void ods() {
        this.auoe.btqb.aah(fjf.aae(this.auoe.btqa, this.aumn));
    }

    public final void abe(int n, boolean bl) {
        esr esr2 = (esr)this.auoe.btqa.atl(12843);
        esr2.bfa(this.aump);
        esr2.aft = bl ? 2 : 3;
        esr2.afyv = n;
        this.abz(esr2);
    }

    public final void odt() {
        esr esr2 = (esr)this.auoe.btqa.atl(12843);
        esr2.bfa(net.dgh);
        esr2.aft = 1;
        this.auoe.btqb.aah(esr2);
    }

    public int[] hgc() {
        return this.afzf;
    }

    public void odu() {
        if (this.afzf == null) {
            this.afzf = new int[0];
        }
        this.auno.say();
    }

    public void dcd(int n) {
        esz esz2 = (esz)this.chs(12846);
        esz2.bfa(this.aump);
        esz2.afzq = n;
        this.abz(esz2);
    }

    public final void odv() {
        this.auoe.btqb.aah(esd.aaa(this.auoe.btqa, this.aumn, 5));
    }

    public final void odw() {
        this.auoe.btqb.aah(esd.aaa(this.auoe.btqa, this.aumn, 8));
    }

    public final nfo odx() {
        return this.aunj;
    }

    public final nfo ody() {
        return this.aumy;
    }

    public final nfo odz() {
        assert (this.amkw);
        return this.aunk;
    }

    public final nfo oea() {
        return this.aunl;
    }

    public final nfo oeb() {
        return this.aunn;
    }

    public nfo oec() {
        return this.auno;
    }

    public nfr oed() {
        return this.aunp;
    }

    public nfr vbz() {
        return this.cfqw;
    }

    public final void vca() {
        knf knf2 = (knf)this.chs(13967);
        knf2.aal(this.auqq.bcan);
        knf2.bfa(this.auqw.autk);
        this.abz(knf2);
    }

    public final void abt(Map map2) {
        kvj kvj2 = (kvj)this.chs(13969);
        kvj2.aal(this.auqq.bcan);
        kvj2.bfa(this.auqw.autk);
        kvj2.bgt(this.aump);
        int n = 0;
        int[] nArray = new int[map2.size()];
        int[] nArray2 = new int[map2.size()];
        for (Map.Entry entry : map2.entrySet()) {
            nArray[n] = ((SFClanAccessLevelType)((Object)entry.getKey())).ordinal();
            nArray2[n] = SFClanRole.encode((EnumSet)entry.getValue());
            ++n;
        }
        kvj2.ado(nArray);
        kvj2.adp(nArray2);
        this.abz(kvj2);
    }

    public nfo oee() {
        return this.aunq;
    }

    public nfo oef() {
        return this.aunr;
    }

    public nfo oeg() {
        return this.auns;
    }

    public nfo oeh() {
        return this.aunt;
    }

    public nfo oei() {
        return this.aunv;
    }

    public nfo oej() {
        return this.aunx;
    }

    public nfo oek() {
        return this.auny;
    }

    public nfo oel() {
        return this.aunu;
    }

    public boolean oem() {
        return this.oen().ordinal() > SFGamelogicInfo$TileRating.MIDDLE.ordinal();
    }

    public SFGamelogicInfo$TileRating oen() {
        return this.aphj;
    }

    public final hsc oeo() {
        return this.auqo;
    }

    public final boolean oep() {
        return this.auqp;
    }

    public final SFGuiManagerDarkfall oeq() {
        return this.auqq;
    }

    private SFGUID aaa(SFGUID sFGUID, dun dun2) {
        SFGUID sFGUID2 = this.aumm.lwl();
        dun2.setGUID(sFGUID2);
        dun2.bdd(net.bpct);
        hfo hfo2 = hfo.aag(this.auoe.btqa);
        hfo2.akmv = dun2;
        hfo2.bfa(sFGUID);
        this.auoe.btqb.aah(hfo2);
        return sFGUID2;
    }

    private void aco(SFGUID sFGUID, SFGUID sFGUID2) {
        hfs hfs2 = hfs.aai(this.auoe.btqa);
        hfs2.jih = sFGUID;
        hfs2.bfa(sFGUID2);
        this.auoe.btqb.aah(hfs2);
        this.aumm.bjy(sFGUID);
    }

    public void aaa(SFGUID sFGUID, afm afm2) {
        if (sFGUID.equals(this.auql)) {
            int n = afm2.getType();
            switch (n) {
                case 1488: {
                    age age2 = (age)afm2.anl();
                    SFVector3 sFVector3 = age2.Position;
                    nir nir2 = age2.Rotation;
                    Position = new SFVector3(sFVector3);
                    this.Rotation = new nir(nir2);
                    ++cvjl;
                    this.auna.say();
                    this.aunh.abt(Position);
                    break;
                }
                case 4097: {
                    this.auqr = SFSpecialEffectConstants.ccf(((afx)afm2).aop());
                    SFManagerForCharacter.aaa(afm2, this.auoo, this.auon, aumh);
                    break;
                }
                case 4098: {
                    this.auqs = SFSpecialEffectConstants.ccg(((afx)afm2).aop());
                    SFManagerForCharacter.aaa(afm2, this.auoo, this.auon, aumh);
                    break;
                }
                case 9842: {
                    SFManagerForCharacter.aaa(afm2, this.auoo, this.auon, aumh);
                    this.aunr.say();
                    break;
                }
                case 9841: {
                    if (afm2 instanceof afx) {
                        int n2 = ((afx)afm2).aop();
                        this.auog = SFClanAccessLevelType.getValueByOrdinal(n2);
                    }
                    SFManagerForCharacter.aaa(afm2, this.auoo, this.auon, aumh);
                    this.aunr.say();
                    break;
                }
                case 9843: {
                    this.aah(SFGamelogicInfo$TileRating.valueByOrdinal(((afx)afm2).aop()));
                    SFManagerForCharacter.aaa(afm2, this.auoo, this.auon, aumh);
                    break;
                }
                default: {
                    SFManagerForCharacter.aaa(afm2, this.auoo, this.auon, aumh);
                    break;
                }
            }
        } else assert (false);
    }

    private void beg(boolean bl) {
        if (bl) {
            dun dun2 = new dun();
            dun2.abi(aumi);
            this.auql = this.aaa(this.aumn, dun2);
        } else {
            this.aco(this.auql, this.aumn);
        }
    }

    private static int[] aaa(SFManagerForCharacter$WayToTrack wayToTrack) {
        int[] nArray = new int[aumg.size()];
        int n = 0;
        for (jlv jlv2 : aumg) {
            if (jlv2.auul != wayToTrack) continue;
            nArray[n++] = jlv2.auum;
        }
        return Arrays.copyOf(nArray, n);
    }

    public static void aaa(afm afm2, nox nox2, nox nox3, Map map2) {
        jlv jlv2 = (jlv)map2.get(new Integer(afm2.getType()));
        if (jlv2 == null) {
            return;
        }
        now now2 = nox2.btz(jlv2.auuh);
        assert (now2 != null) : afm2.getType();
        if (now2 instanceof nqs) {
            float f = ((afu)afm2).aom();
            int n = ((afu)afm2).aol();
            float f2 = switch (n) {
                case 2 -> f + 1.0f;
                case 3 -> f - 1.0f;
                case 1 -> f;
                default -> {
                    if (!aurn) {
                        throw new AssertionError();
                    }
                    yield f;
                }
            };
            nqs nqs2 = (nqs)nox3.btz(jlv2.auuh);
            nqs2.ayr(f2);
            nqs nqs3 = (nqs)now2;
            nqs3.ayr(f);
        } else if (now2 instanceof nra) {
            int n = ((afx)afm2).aop();
            nra nra2 = (nra)now2;
            nra2.eag(n);
            nra nra3 = (nra)nox3.btz(jlv2.auuh);
            nra3.eag(n);
        } else if (now2 instanceof npu) {
            ((npu)now2).bqe(((afs)afm2).aoa());
        } else if (now2 instanceof nrt) {
            ((nrt)now2).buc(((agi)afm2).aqc());
        } else assert (false) : afm2.ane();
        if (afm2.getType() == 11104) {
            aunm.say();
        }
    }

    public void oer() {
        hsc hsc2 = null;
        for (hsc hsc3 : nle.aaa(this.aumq.mmo(), hsc.class)) {
            if (!hsc3.mke() || !hsc3.mjw().aab(hry.aocn)) continue;
            hsc2 = hsc3;
            break;
        }
        if (hsc2 == null) {
            this.beh(false);
        }
        this.abl(hsc2);
        if (hsc2 != null) {
            this.beh(hsc2.mkg());
        }
        if (this.auqq.mkz() != null && this.auqq.mkz().anwh != null && hsc2 != null && SFResourceConstants.buf(hsc2.mjw().Type)) {
            if (hsc2.mjw().Type == SFResourceConstants.uhn) {
                ActionObservers$EVENT.EQUIP_LEAFBLADE.triggerEvent();
                if (hsc2.mkg()) {
                    ActionObservers$EVENT.UNSHEATHE_LEAFBLADE.triggerEvent();
                }
            }
            if (hsc2.mjw().Type == SFResourceConstants.uhl) {
                ActionObservers$EVENT.EQUIP_DAWNSTAFF.triggerEvent();
                if (hsc2.mkg()) {
                    ActionObservers$EVENT.UNSHEATHE_DAWNSTAFF.triggerEvent();
                }
            }
        }
        if (this.auqq.mkz() != null && this.auqq.mkz().anst != null && this.auqq.mkz().anst.mfm()) {
            this.auqq.mkz().anst.osb().nfe();
        }
    }

    private void abl(hsc hsc2) {
        if (nle.aaj(hsc2, this.auqo)) {
            return;
        }
        this.auqo = hsc2;
        this.aunj.say();
    }

    private void beh(boolean bl) {
        if (bl == this.auqp) {
            return;
        }
        this.auqp = bl;
        this.aunl.say();
        if (this.auqq.mkz().anwh != null) {
            ActionObservers$EVENT.UNSHEATHE.triggerEvent();
        }
    }

    private void aah(SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        this.aphj = sFGamelogicInfo$TileRating;
        this.aunn.say();
    }

    public void aaa(SFCharacterToClientSQLResultMessage sFCharacterToClientSQLResultMessage) {
        SFCharacterToClientSQLResultMessage$ResultTypes sFCharacterToClientSQLResultMessage$ResultTypes = SFCharacterToClientSQLResultMessage$ResultTypes.fromInt(sFCharacterToClientSQLResultMessage.afze);
        switch (sFCharacterToClientSQLResultMessage$ResultTypes) {
            case SKIN_RESULT: {
                this.rqs.clear();
                for (int i = 0; i < sFCharacterToClientSQLResultMessage.afzd.sql().length; ++i) {
                    noj[] nojArray = sFCharacterToClientSQLResultMessage.afzd.sql()[i].sqn();
                    nje nje2 = new nje();
                    nje2.aaa(nojArray);
                    this.rqs.put(nje2.eld(), nje2);
                    if (this.auqq == null || this.auqq.mkz() == null || this.auqq.mkz().anst == null || !this.auqq.mkz().anst.mfm()) continue;
                    this.auqq.mkz().anst.osb().nfd();
                }
                this.afzf = sFCharacterToClientSQLResultMessage.afzf;
                sFCharacterToClientSQLResultMessage.bfa(this.aumn);
                sFCharacterToClientSQLResultMessage.aal(this.auqq.bcan);
                this.abz(sFCharacterToClientSQLResultMessage);
                this.odu();
                break;
            }
            case CLAN_RELATION: {
                noo noo2 = sFCharacterToClientSQLResultMessage.afzd;
                assert (noo2 != null);
                noh[] nohArray = noo2.sqk();
                nop[] nopArray = noo2.sql();
                this.aunv.say();
                break;
            }
        }
    }

    public Map oes() {
        return this.rqs;
    }

    public Map oet() {
        return this.auof;
    }

    public nfr oeu() {
        return this.aunh;
    }

    public void bei(boolean bl) {
        EnumSet enumSet = this.obg();
        this.auoe.btpz.aab(bl, fam.class, this.aupq);
        if (bl && this.oal()) {
            this.odg();
        }
        if (enumSet.contains((Object)SFClanRole.VIEW_DIPLOMACY)) {
            this.auoe.btpz.aab(bl, eyu.class, this.aupm);
            this.auoe.btpz.aab(bl, eyq.class, this.aupn);
            this.auoe.btpz.aab(bl, faf.class, this.aupo);
            this.auoe.btpz.aab(bl, fad.class, this.aupp);
            this.auoe.btpz.aab(bl, eyw.class, this.aupw);
            this.auoe.btpz.aab(bl, fao.class, this.aupx);
        }
        if (enumSet.contains((Object)SFClanRole.PERSONNEL_AUDITING)) {
            this.auoe.btpz.aab(bl, fck.class, this.aupz);
        }
        if (enumSet.contains((Object)SFClanRole.PERSONNEL_NOTES)) {
            this.auoe.btpz.aab(bl, kne.class, this.cfra);
        }
        if (enumSet.contains((Object)SFClanRole.DIRECTOR)) {
            this.auoe.btpz.aab(bl, kng.class, this.cfrl);
        }
        if (enumSet.contains((Object)SFClanRole.PERSONNEL_AUDITING) || this.auog.canChangeRank()) {
            this.auoe.btpz.aab(bl, fbb.class, this.auqa);
        }
        if (enumSet.contains((Object)SFClanRole.PERSONNEL_MANAGER)) {
            this.auoe.btpz.aab(bl, fau.class, this.auqb);
            this.auoe.btpz.aab(bl, ezn.class, this.aupc);
        }
        if (enumSet.contains((Object)SFClanRole.DIPLOMAT)) {
            this.auoe.btpz.aab(bl, fab.class, this.auqh);
            this.auoe.btpz.aab(bl, fca.class, this.aupj);
            this.auoe.btpz.aab(bl, kvi.class, this.cfrg);
        }
        this.auoe.btpz.aab(bl, fbe.class, this.aupy);
        this.auoe.btpz.aab(bl, qen.class, this.cfrk);
        this.auoe.btpz.aab(bl, fcf.class, this.aupa);
        this.auoe.btpz.aab(bl, fbs.class, this.aupb);
        this.auoe.btpz.aab(bl, fay.class, this.aupf);
    }

    public void aaa(boolean bl, Class clazz, ndf ndf2) {
        this.auoe.btpz.aab(bl, clazz, ndf2);
    }

    private void bat(boolean bl) {
        this.aunr.aaa(bl, this.auqk);
        this.auoe.btpz.aab(bl, ezt.class, this.aupk);
        this.auoe.btpz.aab(bl, fcs.class, this.auqc);
        this.auoe.btpz.aab(bl, fdh.class, this.auqd);
        this.auoe.btpz.aab(bl, fbo.class, this.auqe);
        this.auoe.btpz.aab(bl, ewm.class, this.auqf);
        this.auoe.btpz.aab(bl, evn.class, this.auqg);
        this.auoe.btpz.aab(bl, gqv.class, this.auoq);
        this.auoe.btpz.aab(bl, esk.class, this.auor);
        this.auoe.btpz.aab(bl, fjg.class, this.auos);
        this.auoe.btpz.aab(bl, rsm.class, this.cvjk);
        this.auoe.btpz.aab(bl, hfq.class, this.auot);
        this.auoe.btpz.aab(bl, hfr.class, this.auou);
        this.auoe.btpz.aab(bl, est.class, this.auov);
        this.auoe.btpz.aab(bl, esm.class, this.auow);
        this.auoe.btpz.aab(bl, SFCharacterToClientSQLResultMessage.class, this.auoz);
        this.auoe.btpz.aab(bl, gpx.class, this.auox);
        this.auoe.btpz.aab(bl, gzj.class, this.auoy);
        this.auoe.btpz.aab(bl, fpo.class, this.auph);
        this.auoe.btpz.aab(bl, fah.class, this.aupl);
        this.auoe.btpz.aab(bl, ezp.class, this.aupd);
        this.auoe.btpz.aab(bl, fcw.class, this.clgc);
        this.auoe.btpz.aab(bl, ezc.class, this.aupe);
        this.auoe.btpz.aab(bl, ffd.class, this.aupi);
        nle.aaa(bl, this.auoe, this.aumn, SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS.ordinal(), SFGuiManagerDarkfall$OBSERVER_SOURCE.PLAYER_SKILL_EXTENSIONS_UPDATE.ordinal());
        nle.aaa(bl, this.auoe, this.aumn, SFPhysicalObject$Aspects.ASPECT_SKILLS.ordinal(), SFGuiManagerDarkfall$OBSERVER_SOURCE.PLAYER_SKILLS_UPDATE.ordinal());
        nle.aaa(bl, this.auoe, this.aumn, SFPhysicalObject$Aspects.ASPECT_SELECTED_SKILL.ordinal(), SFGuiManagerDarkfall$OBSERVER_SOURCE.CURRENT_ITEM_UPDATE.ordinal());
        this.beg(bl);
        nle.aaa(bl, this.auoe, this.aumn, SFPhysicalObject$Aspects.ASPECT_MODIFIERINFO_LIST.ordinal(), SFGuiManagerDarkfall$OBSERVER_SOURCE.PLAYER_MODIFIERS_UPDATE.ordinal());
        nle.aaa(bl, this.auoe, this.aumn, SFPhysicalObject$Aspects.ASPECT_CREATURE_STATS.ordinal(), SFGuiManagerDarkfall$OBSERVER_SOURCE.PLAYER_STATS_UPDATE.ordinal());
        this.auoe.btqb.aah(esg.aaa(this.auoe.btqa, this.aumn, bl));
        this.aumq.mma().aaa(bl, this.auqi);
    }

    static {
        HashMap<Integer, jlv> hashMap = new HashMap<Integer, jlv>();
        for (jlv jlv2 : aumg) {
            Integer n = new Integer(jlv2.auum);
            assert (!hashMap.containsKey(n));
            hashMap.put(n, jlv2);
        }
        aumh = hashMap;
        aumi = SFManagerForCharacter.aaa(SFManagerForCharacter$WayToTrack.ByWiretap);
        aumj = SFManagerForCharacter.aaa(SFManagerForCharacter$WayToTrack.Specially);
        aunm = new nfo();
        auoj = new kuw(nfb.bqla);
        auok = new kuw(nfb.bqlb, true);
        auom = new npb(null, SFManagerForCharacter.oag());
        Position = new SFVector3();
        aurc = new kuw(nfb.bqlc);
    }
}

