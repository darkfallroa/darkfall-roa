// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.w3c.dom.Document;
import spenefett.gamelogic.framework.clientcontrol.SFMeditationInfo;
import spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager.SFCapitalAreaConfig;
import spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager.SFLawLessTilesConfig;
import spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager.SFNewbieTilesConfig;
import spenefett.gamelogic.framework.clientcontrol.regions.SFRegionTilesConfig;
import spenefett.gamelogic.framework.market.SFMarketRegionExemptionConfig;
import spenefett.gamelogic.framework.object.SFMasteryCraftingConfig;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.city.SFRaceFactionCityConfig;
import spenefett.gamelogic.framework.object.city.faction.SFFactionSiegeConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterConfig;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterEntry;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterStockRow;
import spenefett.gamelogic.framework.object.factionwar.SFFactionWarScoreConfig;
import spenefett.gamelogic.framework.object.factionwar.SFFactionXpBoostConfig;
import spenefett.gamelogic.framework.object.factionwar.SFFactionXpBoostItem;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.playervillage.config.SFDamageBasedPlayerVillageConfig;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gamelogic.framework.object.resource.SFMapLootAlwaysShownConfig;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.slayer.SFSlayerConfig;
import spenefett.gamelogic.framework.skins.SFSkinCatalogAppliesTo;
import spenefett.gamelogic.framework.skins.SFSkinCatalogConfig;
import spenefett.gamelogic.framework.skins.SFSkinCatalogEntry;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.io.SFIOLoadResponseMessage;
import spenefett.gamelogic.message.io.SFIOLoadResponseMessage$ResponseTypes;
import spenefett.gamelogic.message.io.SFIOTextFileLoadResponseMessage;
import spenefett.gamelogic.message.io.SFIOTextFileLoadResponseMessage$RESULT;
import spenefett.io.SFIOManager;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class lri
extends mav {
    private SFIOManager beml;
    private final List bemm = ner.rzj();
    private final lrv bemn = new lrv();
    private lvh bemo = null;
    private lvo bemp = null;
    private lvo bemq = null;
    private lvb bemr;
    private ltt bems;
    private lrx bemt;
    private lrz bemu;
    private dep bemv;
    private dhj bemw;
    private lxy bemx;
    private lxd bemy;
    private dep bemz;
    private dhj bena;
    private dys benb;
    private final boolean benc = false;
    private final boolean bend = false;
    lrj bene = new lrj();
    private static final Class[] cxfo = new Class[]{SFPveMasteryConfig.class, SFSlayerConfig.class};

    public dep qma() {
        if (SFDarkfallConfig.sag() && SFDarkfallConfig.aat) {
            return this.bemz;
        }
        return this.bemv;
    }

    public void initialize() {
        assert (this.beml != null) : "IOManager is null!";
        this.bemr = new lvb();
        this.bemr.aaa(this.beml);
        try {
            this.qnd();
            this.qne();
        }
        catch (acf acf2) {
            nhv.aad("SFIOFileManager", acf2);
            throw new acr("SFIOFileManager failed to initialize.", acf2);
        }
    }

    private void qnd() {
        lsm lsm2 = new lsm();
        lsm2.bgp("xml-files/gamelogicinfo/resourcetree.xml");
        lsm2.bgq("xml-files/gamelogicinfo/skilltree.xml");
        if (SFDarkfallConfig.sag() || SFDarkfallConfig.sah()) {
            lsw lsw2 = new lsw();
            lsw2.bha("xml-files/client/gui/skilllayouttree.xml");
        }
    }

    private void qne() {
        Object object17;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        String string2;
        block98: {
            block97: {
                block96: {
                    block95: {
                        Object object6;
                        string2 = "xml-files/gamelogicinfo/tileinfomap.xml";
                        this.bemr.biz(string2);
                        if (SFDarkfallConfig.bpmh != 12) {
                            Object object7;
                            Object object8;
                            Object object9;
                            Object object10;
                            Object object11;
                            Object object12;
                            Object object13;
                            Object object14;
                            Object object15;
                            Object object16;
                            object5 = new lsm();
                            ((lsm)object5).bgl("xml-files/gamelogicinfo/actiontree.xml");
                            ((lsm)object5).bgm("xml-files/gamelogicinfo/effecttree.xml");
                            ((lsm)object5).bgn("xml-files/gamelogicinfo/functiontree.xml");
                            ((lsm)object5).bgo("xml-files/gamelogicinfo/objecttree.xml");
                            string2 = "xml-files/gamelogicinfo/timesteplists.xml";
                            object4 = new ltg();
                            ((ltg)object4).bhi(string2);
                            string2 = "xml-files/gamelogicinfo/skillrelationsets.xml";
                            object3 = new lsx();
                            ((lsx)object3).bhb(string2);
                            string2 = "xml-files/gamelogicinfo/targetgroups.xml";
                            object2 = new ltd();
                            ((ltd)object2).bhe(string2);
                            string2 = "xml-files/gamelogicinfo/skillextensions.xml";
                            object17 = new lsu(false);
                            ((lsu)object17).bgx(string2);
                            string2 = "xml-files/gamelogicinfo/gamelogicfunctionrules.xml";
                            object6 = new lsv();
                            ((lsv)object6).bgy(string2);
                            string2 = "xml-files/gamelogicinfo/skillfunctionrules.xml";
                            ((lsv)object6).bgz(string2);
                            if (!SFDarkfallConfig.sag()) {
                                string2 = "xml-files/server/gamelogicinfo/resourceharvestinginfolist.xml";
                                object16 = new lxm();
                                ((lxm)object16).bjv(string2);
                                object15 = new lxh();
                                ((lxh)object15).qpw();
                                string2 = "xml-files/server/gamelogicinfo/throwableweaponinfolist.xml";
                                new lyw().bkx(string2);
                                string2 = "xml-files/server/gamelogicinfo/weaponmagnitudemodifierlist.xml";
                                new lti().bhj(string2);
                                string2 = "xml-files/server/gamelogicinfo/defaultboughtskilllevels.xml";
                                new lyj().bkh(string2);
                            }
                            object16 = new lth();
                            ((lth)object16).qnw();
                            object15 = new qor();
                            ((qor)object15).ved();
                            lse.qnq();
                            lsc.qnn();
                            lxk lxk2 = new lxk();
                            lxk2.bju("xml-files/common/paperdoll/paperdoll masterfile.xml");
                            string2 = "xml-files/gamelogicinfo/skillblockinggroups.xml";
                            lss lss2 = new lss();
                            lss2.bgw(string2);
                            if (!SFDarkfallConfig.sag()) {
                                object14 = lsa.qnk();
                                ((lsa)object14).bgd("xml-files/server/gamelogicinfo/objectfunctionmapping.xml");
                                this.bemu = new lrz();
                            }
                            this.bemy = new lxd();
                            this.bemz = new dep(false);
                            this.bena = new dhj(false);
                            string2 = "xml-files/common/crafting/crafting recipes_masterfile.xml";
                            object14 = new lxa();
                            ((lxa)object14).bjo(string2);
                            dhc.vzw();
                            lyi lyi2 = new lyi();
                            lyi2.bke("xml-files/common/crafting/resourceattributeinfo.xml");
                            lyi2.bkf("xml-files/common/crafting/resourcevendorinfo.xml");
                            lyi2.bkg("xml-files/common/crafting/workstationinfo.xml");
                            this.bemv = new dep(true);
                            this.bemw = this.bemv.igt();
                            if (!SFDarkfallConfig.sag() && !SFDarkfallConfig.saf()) {
                                this.bemt = new lrx();
                                this.bemx = new lxy();
                                object13 = new ltb();
                                ((ltb)object13).bhd("xml-files/server/subscription/stateobjectdefinitions.xml");
                            }
                            object13 = new lww();
                            ((lww)object13).qoa();
                            string2 = "xml-files/common/specialeffect/reflectedclasses.xml";
                            lws lws2 = new lws();
                            lws2.bjl(string2);
                            this.qnf();
                            string2 = "xml-files/gamelogicinfo/missileinfolist.xml";
                            lyp lyp2 = new lyp();
                            lyp2.bkt(string2);
                            string2 = "xml-files/gamelogicinfo/cannoninfolist.xml";
                            lyb lyb2 = new lyb();
                            lyb2.bkb(string2);
                            string2 = "xml-files/gamelogicinfo/structuresinfolist.xml";
                            lyv lyv2 = new lyv();
                            lyv2.bkv(string2);
                            string2 = "xml-files/gamelogicinfo/watervesselinfolist.xml";
                            lyy lyy2 = new lyy();
                            lyy2.bkz(string2);
                            string2 = "xml-files/gamelogicinfo/landvehicleinfolist.xml";
                            lyn lyn2 = new lyn();
                            lyn2.bkq(string2);
                            string2 = "xml-files/gamelogicinfo/guardtowerinfolist.xml";
                            lud lud2 = new lud();
                            lud2.bia(string2);
                            if (!SFDarkfallConfig.sag() && !SFDarkfallConfig.saf()) {
                                string2 = "xml-files/server/gamelogicinfo/mineinfolist.xml";
                                new lyo().bkr(string2);
                                SFGamelogicInfo.afg(duq.jqn());
                                SFGamelogicInfo.aaa(quy.vqd());
                                SFGamelogicInfo.ahr(pzy.uqr());
                                SFGamelogicInfo.aaa(pzn.ulm());
                                if ((SFDarkfallConfig.sai() || SFDarkfallConfig.sah()) && SFGamelogicInfo.umq() != null && SFGamelogicInfo.umq().wta()) {
                                    rih.wtr();
                                }
                                SFGamelogicInfo.aaa(rfn.wpk());
                                object12 = new lsi();
                                ((lsi)object12).bgi("xml-files/server/gamelogicinfo/effecttospecialeffect.xml");
                                object11 = new lsk();
                                ((lsk)object11).bgk("xml-files/server/gamelogicinfo/eventtospecialeffect.xml");
                            }
                            this.benb = new dys();
                            this.bemp = new lvo(false);
                            this.bemq = new lvo(true);
                            object12 = new lwz();
                            ((lwz)object12).bjm("xml-files/gamelogicinfo/collisionschemeinfolist.xml");
                            ((lwz)object12).bjn("xml-files/gamelogicinfo/collisionschemeinfolist_for_monsters.xml");
                            object11 = new lyz();
                            ((lyz)object11).qqb();
                            lsj lsj2 = new lsj();
                            lsj2.bgj("xml-files/client/chat/emote_commands.xml");
                            string2 = "xml-files/common/enchanting/enchanting resource groups.xml";
                            lyl lyl2 = new lyl();
                            lyl2.bkk(string2);
                            string2 = "xml-files/common/enchanting/enchanting info list.xml";
                            lyl2.bkj(string2);
                            string2 = "xml-files/common/enchanting/enchantable_gems_info_list.xml";
                            lyl2.bko(string2);
                            string2 = "xml-files/common/enchanting/enchanting recipes_masterfile.xml";
                            lyl2.bkl(string2);
                            if (!SFDarkfallConfig.sag()) {
                                object10 = new lwy();
                                ((lwy)object10).qpr();
                                object9 = new lxo();
                                ((lxo)object9).qpy();
                                object8 = SFGamelogicInfo.seb();
                                object7 = new lts();
                                List list = ((lts)object7).qop();
                                ltt ltt2 = new ltt();
                                for (String string3 : list) {
                                    bml bml2 = ltt2.bhr(string3);
                                    if (bml2 == null) continue;
                                    String string4 = bml2.dxa();
                                    object8.put(string4, bml2);
                                }
                            }
                            string2 = "xml-files/gamelogicinfo/creaturemovementspeedlist.xml";
                            object10 = new lso();
                            ((lso)object10).bgr(string2);
                            string2 = "xml-files/gamelogicinfo/resourcetospecialeffectlist.xml";
                            object9 = new lsr();
                            ((lsr)object9).bgv(string2);
                            string2 = "xml-files/gamelogicinfo/commonconstraintmappinglist.xml";
                            object8 = new lyf();
                            ((lyf)object8).bkd(string2);
                            if (!SFDarkfallConfig.sag()) {
                                string2 = "xml-files/server/gamelogicinfo/object distance constraint list.xml";
                                new lyq().bku(string2);
                            }
                            string2 = "xml-files/gamelogicinfo/hostileliquidinfolist.xml";
                            new lxc().bjp(string2);
                            if (SFDarkfallConfig.sah()) {
                                string2 = "xml-files/gamelogicinfo/playerdefaultskilllist.xml";
                                new lsf().bgf(string2);
                            }
                            if (SFDarkfallConfig.bpli) {
                                // empty if block
                            }
                            if (SFDarkfallConfig.bpqo != null) {
                                try {
                                    object7 = new lsl();
                                    ((lsl)object7).bgd("xml-files/config/" + SFDarkfallConfig.bpqo);
                                }
                                catch (acf acf2) {
                                    nhv.aav(5, "SFIOFileManager", "initialize() Failed to parse gamelogic configfile '" + SFDarkfallConfig.bpqo + "'");
                                    nhv.aad("SFIOFileManager", acf2);
                                }
                            }
                            object7 = new ltr();
                            ((ltr)object7).qoa();
                            if (!SFDarkfallConfig.sag() || SFDarkfallConfig.sah()) {
                                object7 = new lyk();
                                ((lyk)object7).bki("xml-files/server/deployableobjects/deployableobjectdefinitions.xml");
                            } else {
                                try {
                                    object7 = new lyk();
                                    ((lyk)object7).bki("xml-files/server/deployableobjects/deployableobjectdefinitions.xml");
                                }
                                catch (Throwable throwable) {
                                    // empty catch block
                                }
                            }
                            if (SFDarkfallConfig.bpmh == 15 || SFDarkfallConfig.bpmh == 11) {
                                // empty if block
                            }
                            if (SFDarkfallConfig.sag() || SFDarkfallConfig.sah() || SFDarkfallConfig.sam()) {
                                dvm.jtt();
                            }
                        }
                        if (SFDarkfallConfig.bpmh == 12) {
                            object5 = new lyi();
                            ((lyi)object5).bke("xml-files/common/crafting/resourceattributeinfo.xml");
                            nhv.aav(5, this.getClass().getSimpleName(), "loadEverythingElse() Parsing resourceharvestinginfolist.xml for webgate module.");
                        }
                        lsd.qnp();
                        if (SFDarkfallConfig.sam()) {
                            object5 = new lxg();
                            ((lxg)object5).qpv();
                        }
                        if (SFDarkfallConfig.bpmh != 12) {
                            string2 = "xml-files/gamelogicinfo/houseinfolist.xml";
                            object5 = new lym();
                            ((lym)object5).bkp(string2);
                        }
                        if (!(SFDarkfallConfig.sag() || SFDarkfallConfig.saf() || SFDarkfallConfig.sam())) {
                            string2 = "xml-files/server/fortresssystem/fortresssystemtypeinfo.xml";
                            object5 = new luc();
                            ((luc)object5).bhz(string2);
                            string2 = "xml-files/server/traderoutesystem/traderoutesystemtypeinfo.xml";
                            object4 = new lve();
                            ((lve)object4).bjb(string2);
                        }
                        if (SFDarkfallConfig.sai() || SFDarkfallConfig.saj() || SFDarkfallConfig.sah()) {
                            SFClanConquestConfig.eny();
                        }
                        if (SFDarkfallConfig.sai() || SFDarkfallConfig.saj() || SFDarkfallConfig.sah()) {
                            string2 = "xml-files/server/gamelogicinfo/factionsiegeconfig.xml";
                            object5 = (SFFactionSiegeConfig)this.aaa(string2, SFFactionSiegeConfig.class, "Faction siege config");
                            if (object5 != null) {
                                SFGamelogicInfo.yrp().copy((SFFactionSiegeConfig)object5);
                                nhv.aav(2, "SFIOFIleManager", "Parsed faction siege config: " + String.valueOf(SFGamelogicInfo.yrp()));
                            } else {
                                nhv.aav(4, "SFIOFIleManager", "Faction sieges run on the Java defaults: " + String.valueOf(SFGamelogicInfo.yrp()));
                            }
                        }
                        if (SFDarkfallConfig.sai() || SFDarkfallConfig.sah()) {
                            string2 = "xml-files/server/conquest/runeconquestconfig.xml";
                            object5 = lrq.bfx(string2);
                            if (object5 == null) {
                                nhv.aav(4, "SFIOFIleManager", "Rune conquest runs on the Java defaults (" + string2 + " unreadable): " + String.valueOf(SFGamelogicInfo.yrn()));
                            } else {
                                object4 = new rqd();
                                ((rqd)object4).aaa((Document)object5, false, SFGamelogicInfo.yrn());
                                nhv.aav(2, "SFIOFIleManager", "Parsed rune conquest config (" + ((rqd)object4).xll() + " applied, " + ((rqd)object4).xlm() + " skipped, " + ((rqd)object4).xln() + " missing): " + String.valueOf(SFGamelogicInfo.yrn()));
                            }
                        }
                        if (SFDarkfallConfig.sai()) {
                            lus.qpd();
                            new lxp().qpz();
                            ltj.ckp();
                            string2 = "xml-files/server/gamelogicinfo/damagebasedplayervillageconfig.xml";
                            object5 = (SFDamageBasedPlayerVillageConfig)lri.aaa(string2, SFDamageBasedPlayerVillageConfig.class, SFDamageBasedPlayerVillageConfig.getSubclasses());
                            SFGamelogicInfo.sdz().copy((SFDamageBasedPlayerVillageConfig)object5);
                            nhv.aav(2, "SFIOFIleManager", "Parsed player village config: " + String.valueOf(object5));
                            string2 = "xml-files/server/gamelogicinfo/factionwarscoreconfig.xml";
                            object4 = (SFFactionWarScoreConfig)this.aaa(string2, SFFactionWarScoreConfig.class, "Faction war score");
                            if (object4 != null) {
                                SFGamelogicInfo.yrm().copy((SFFactionWarScoreConfig)object4);
                                nhv.aav(2, "SFIOFIleManager", "Parsed faction war score config: " + String.valueOf(object4));
                            }
                        }
                        if (SFDarkfallConfig.sag() || SFDarkfallConfig.sah() || SFDarkfallConfig.sai() || SFDarkfallConfig.saf()) {
                            string2 = "xml-files/gamelogicinfo/trackflaginfolist.xml";
                            object5 = new lyx();
                            ((lyx)object5).bky(string2);
                        }
                        if (!SFDarkfallConfig.sag() && !SFDarkfallConfig.saf() && SFDarkfallConfig.bpmh != 12) {
                            string2 = "xml-files/gamelogicinfo/cityelementaddoninfolist.xml";
                            object5 = new lyc();
                            ((lyc)object5).bkc(string2);
                        }
                        if (!SFDarkfallConfig.sag() && !SFDarkfallConfig.saf() && SFDarkfallConfig.bpmh != 12) {
                            object5 = new lxi();
                            ((lxi)object5).qpx();
                        }
                        if (SFDarkfallConfig.bpmh != 12) {
                            object5 = new bah();
                            ((bah)object5).ckh();
                        }
                        if (SFDarkfallConfig.sai() || SFDarkfallConfig.bpmh == 12 || SFDarkfallConfig.sah()) {
                            object5 = new XStream(new DomDriver());
                            ((XStream)object5).setClassLoader(NativeClassLoader.Instance);
                            ((XStream)object5).allowTypes(new Class[]{SFMeditationInfo.class});
                            ((XStream)object5).processAnnotations(SFMeditationInfo.class);
                            object4 = "xml-files/server/skillmeditation/skillmeditation.xml";
                            try {
                                object3 = lrq.bfw("xml-files/server/skillmeditation/skillmeditation.xml");
                                assert (object3 != null);
                                object2 = lrr.aac((Document)object3);
                                assert (object2 != null);
                                object17 = ((XStream)object5).fromXML((String)object2);
                                assert (object17 instanceof SFMeditationInfo);
                                object6 = (SFMeditationInfo)object17;
                                ((SFMeditationInfo)object6).copyTo(SFGamelogicInfo.seo());
                            }
                            catch (acn acn2) {
                                acn2.printStackTrace();
                                if (benf) break block95;
                                throw new AssertionError();
                            }
                        }
                    }
                    if (SFDarkfallConfig.sag() || SFDarkfallConfig.sai() || SFDarkfallConfig.sah() || SFDarkfallConfig.sam()) {
                        object5 = new XStream(new DomDriver());
                        ((XStream)object5).setClassLoader(NativeClassLoader.Instance);
                        ((XStream)object5).allowTypes(new Class[]{SFLawLessTilesConfig.class});
                        ((XStream)object5).processAnnotations(SFLawLessTilesConfig.class);
                        object4 = "xml-files/gamelogicinfo/lawlesstiles.xml";
                        try {
                            object3 = lrq.bfw("xml-files/gamelogicinfo/lawlesstiles.xml");
                            assert (object3 != null);
                            object2 = lrr.aac((Document)object3);
                            assert (object2 != null);
                            object17 = ((XStream)object5).fromXML((String)object2);
                            if (object17 instanceof SFLawLessTilesConfig) {
                                SFGamelogicInfo.seu().copy((SFLawLessTilesConfig)object17);
                            }
                        }
                        catch (acn acn3) {
                            acn3.printStackTrace();
                            if (benf) break block96;
                            throw new AssertionError();
                        }
                    }
                }
                if (SFDarkfallConfig.sag() || SFDarkfallConfig.sai() || SFDarkfallConfig.sah() || SFDarkfallConfig.sam()) {
                    object5 = new XStream(new DomDriver());
                    ((XStream)object5).setClassLoader(NativeClassLoader.Instance);
                    ((XStream)object5).allowTypes(new Class[]{SFNewbieTilesConfig.class, SFCapitalAreaConfig.class});
                    ((XStream)object5).processAnnotations(SFNewbieTilesConfig.class);
                    object4 = "xml-files/gamelogicinfo/newbietiles.xml";
                    try {
                        object3 = lrq.bfw("xml-files/gamelogicinfo/newbietiles.xml");
                        assert (object3 != null);
                        object2 = lrr.aac((Document)object3);
                        assert (object2 != null);
                        object17 = ((XStream)object5).fromXML((String)object2);
                        if (object17 instanceof SFNewbieTilesConfig) {
                            SFGamelogicInfo.sev().copy((SFNewbieTilesConfig)object17);
                        }
                    }
                    catch (acn acn4) {
                        acn4.printStackTrace();
                        if (benf) break block97;
                        throw new AssertionError();
                    }
                }
            }
            if (SFDarkfallConfig.sag() || SFDarkfallConfig.sai() || SFDarkfallConfig.saj() || SFDarkfallConfig.sah() || SFDarkfallConfig.sam()) {
                object5 = new XStream(new DomDriver());
                ((XStream)object5).setClassLoader(NativeClassLoader.Instance);
                ((XStream)object5).allowTypes(new Class[]{SFRegionTilesConfig.class});
                ((XStream)object5).processAnnotations(SFRegionTilesConfig.class);
                object4 = "xml-files/gamelogicinfo/regiontiles.xml";
                try {
                    object3 = lrq.bfw("xml-files/gamelogicinfo/regiontiles.xml");
                    assert (object3 != null);
                    object2 = lrr.aac((Document)object3);
                    assert (object2 != null);
                    object17 = ((XStream)object5).fromXML((String)object2);
                    if (object17 instanceof SFRegionTilesConfig) {
                        SFGamelogicInfo.sew().copy((SFRegionTilesConfig)object17);
                    }
                }
                catch (acn acn5) {
                    acn5.printStackTrace();
                    if (benf) break block98;
                    throw new AssertionError();
                }
            }
        }
        if (SFDarkfallConfig.sag() || SFDarkfallConfig.sai() || SFDarkfallConfig.saj() || SFDarkfallConfig.sam()) {
            object5 = new XStream(new DomDriver());
            ((XStream)object5).setClassLoader(NativeClassLoader.Instance);
            ((XStream)object5).allowTypes(new Class[]{SFMarketRegionExemptionConfig.class});
            ((XStream)object5).processAnnotations(SFMarketRegionExemptionConfig.class);
            object4 = "xml-files/gamelogicinfo/marketregionexemptions.xml";
            try {
                object3 = lrq.bfw("xml-files/gamelogicinfo/marketregionexemptions.xml");
                if (object3 == null) {
                    nhv.aav(5, "SFIOFileManager", "loadEverythingElse() missing xml-files/gamelogicinfo/marketregionexemptions.xml - no market region exemptions loaded");
                } else {
                    object2 = lrr.aac((Document)object3);
                    object17 = ((XStream)object5).fromXML((String)object2);
                    if (object17 instanceof SFMarketRegionExemptionConfig) {
                        SFGamelogicInfo.wag().copy((SFMarketRegionExemptionConfig)object17);
                    }
                }
            }
            catch (acn acn6) {
                nhv.aav(5, "SFIOFileManager", "loadEverythingElse() could not parse xml-files/gamelogicinfo/marketregionexemptions.xml: " + String.valueOf(acn6));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFIOFileManager", "loadEverythingElse() could not read xml-files/gamelogicinfo/marketregionexemptions.xml - no market region exemptions loaded: " + String.valueOf(exception));
            }
        }
        if (SFDarkfallConfig.saf()) {
            object5 = new XStream(new DomDriver());
            ((XStream)object5).setClassLoader(NativeClassLoader.Instance);
            ((XStream)object5).allowTypes(new Class[]{SFMapLootAlwaysShownConfig.class});
            ((XStream)object5).processAnnotations(SFMapLootAlwaysShownConfig.class);
            object4 = "xml-files/gamelogicinfo/maplootalwaysshown.xml";
            try {
                object3 = lrq.bfw("xml-files/gamelogicinfo/maplootalwaysshown.xml");
                if (object3 == null) {
                    nhv.aav(5, "SFIOFileManager", "loadEverythingElse() missing xml-files/gamelogicinfo/maplootalwaysshown.xml - map markers list only drops above 10%");
                } else {
                    object2 = lrr.aac((Document)object3);
                    object17 = ((XStream)object5).fromXML((String)object2);
                    if (object17 instanceof SFMapLootAlwaysShownConfig) {
                        SFGamelogicInfo.yrq().copy((SFMapLootAlwaysShownConfig)object17);
                    }
                }
            }
            catch (acn acn7) {
                nhv.aav(5, "SFIOFileManager", "loadEverythingElse() could not parse xml-files/gamelogicinfo/maplootalwaysshown.xml: " + String.valueOf(acn7));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFIOFileManager", "loadEverythingElse() could not read xml-files/gamelogicinfo/maplootalwaysshown.xml - map markers list only drops above 10%: " + String.valueOf(exception));
            }
        }
        if (SFDarkfallConfig.sag()) {
            object5 = new XStream(new DomDriver());
            ((XStream)object5).setClassLoader(NativeClassLoader.Instance);
            ((XStream)object5).allowTypes(new Class[]{SFSkinCatalogConfig.class, SFSkinCatalogEntry.class, SFSkinCatalogAppliesTo.class});
            ((XStream)object5).processAnnotations(SFSkinCatalogConfig.class);
            ((XStream)object5).processAnnotations(SFSkinCatalogEntry.class);
            ((XStream)object5).processAnnotations(SFSkinCatalogAppliesTo.class);
            object4 = "xml-files/gamelogicinfo/skincatalog.xml";
            try {
                object3 = lrq.bfw("xml-files/gamelogicinfo/skincatalog.xml");
                if (object3 == null) {
                    nhv.aav(5, "SFIOFileManager", "loadEverythingElse() missing xml-files/gamelogicinfo/skincatalog.xml - no skin catalog loaded");
                } else {
                    object2 = lrr.aac((Document)object3);
                    object17 = ((XStream)object5).fromXML((String)object2);
                    if (object17 instanceof SFSkinCatalogConfig) {
                        SFGamelogicInfo.weh().copy((SFSkinCatalogConfig)object17);
                    }
                }
            }
            catch (acn acn8) {
                nhv.aav(5, "SFIOFileManager", "loadEverythingElse() could not parse xml-files/gamelogicinfo/skincatalog.xml: " + String.valueOf(acn8));
            }
            catch (Exception exception) {
                nhv.aav(5, "SFIOFileManager", "loadEverythingElse() could not read xml-files/gamelogicinfo/skincatalog.xml - no skin catalog loaded: " + String.valueOf(exception));
            }
        }
        if (SFDarkfallConfig.sag() || SFDarkfallConfig.sai() || SFDarkfallConfig.saj() || SFDarkfallConfig.sah() || SFDarkfallConfig.sam()) {
            object5 = new qdg();
            SFGamelogicInfo.aai(((qdg)object5).ute());
        }
        if (!SFDarkfallConfig.sag() && !SFDarkfallConfig.saf() && SFDarkfallConfig.bpmh != 12) {
            string2 = "xml-files/server/gamelogicinfo/durabilitylossongankconfiguration.xml";
            object5 = new lsg();
            ((lsg)object5).bgg(string2);
        }
        if (!SFDarkfallConfig.saf() && SFDarkfallConfig.bpmh != 12) {
            string2 = "xml-files/gamelogicinfo/itemdurabilityconfiguration.xml";
            object5 = new qxi();
            ((qxi)object5).cfo(string2);
        }
        if (!SFDarkfallConfig.saf() && SFDarkfallConfig.bpmh != 12) {
            string2 = "xml-files/gamelogicinfo/racefactioncityconfig.xml";
            object5 = (SFRaceFactionCityConfig)lri.aaa(string2, SFRaceFactionCityConfig.class, SFRaceFactionCityConfig.getSubclasses());
            SFGamelogicInfo.sdx().copy((SFRaceFactionCityConfig)object5);
            nhv.aav(2, "SFIOFIleManager", "Parsed race faction city config: " + String.valueOf(object5));
        }
        if (!SFDarkfallConfig.saf() && SFDarkfallConfig.bpmh != 12) {
            string2 = "xml-files/gamelogicinfo/masterycraftingconfig.xml";
            object5 = (SFMasteryCraftingConfig)lri.aaa(string2, SFMasteryCraftingConfig.class, new Class[0]);
            SFGamelogicInfo.sdy().copy((SFMasteryCraftingConfig)object5);
            string2 = "xml-files/gamelogicinfo/slayerconfig.xml";
            object4 = (SFSlayerConfig)this.aaa(string2, SFSlayerConfig.class, "Slayer");
            if (object4 != null) {
                SFGamelogicInfo.yrl().copy((SFSlayerConfig)object4);
                nhv.aav(2, "SFIOFIleManager", "Parsed slayer config: " + SFGamelogicInfo.yrl().getTasks().length + " contract(s)");
            } else {
                nhv.aav(5, "SFIOFIleManager", "Could not parse " + string2 + " - the slayer board will be empty.");
            }
            string2 = "xml-files/gamelogicinfo/factionquartermaster.xml";
            try {
                object3 = (SFFactionQuartermasterConfig)lri.aaa(string2, SFFactionQuartermasterConfig.class, SFFactionQuartermasterEntry.class, SFFactionQuartermasterStockRow.class, SFFactionXpBoostConfig.class, SFFactionXpBoostItem.class);
                for (Object object17 : ((SFFactionQuartermasterConfig)object3).validate(string -> SFGamelogicInfo.sby().arm((String)string), n -> SFResourceConstants.ero(n) || SFResourceConstants.fdn(n))) {
                    nhv.aav(5, "SFIOFIleManager", "Faction quartermasters: " + (String)object17);
                }
                SFGamelogicInfo.yro().copy((SFFactionQuartermasterConfig)object3);
            }
            catch (RuntimeException runtimeException) {
                nhv.aav(5, "SFIOFIleManager", "Faction quartermasters are OFF on this node: " + string2 + " could not be parsed (" + String.valueOf(runtimeException) + ").");
                nhv.aad("SFIOFileManager", runtimeException);
            }
            string2 = "xml-files/gamelogicinfo/pvemasteryconfig.xml";
            object3 = (SFPveMasteryConfig)this.aaa(string2, SFPveMasteryConfig.class, "PvE Mastery");
            if (object3 != null) {
                SFGamelogicInfo.vlv().copy((SFPveMasteryConfig)object3);
                nhv.aav(2, "SFIOFIleManager", "Parsed PvE mastery config: " + String.valueOf(SFGamelogicInfo.vlv()));
                if (SFGamelogicInfo.vlv().isSystemEnabled()) {
                    qsz.xct();
                    float f = SFGamelogicInfo.vlv().getDevOrbDropMultiplier();
                    if (f != 1.0f) {
                        nhv.aav(5, "SFIOFIleManager", "PvE mastery: DevOrbDropMultiplier is " + f + ", NOT 1.0 - orb drop rates are multiplied by it. This is a testing switch; set it back to 1.0 before this server is played on.");
                    }
                }
            }
        }
    }

    private void qnf() {
        lzj lzj2 = new lzj();
        lzj2.qqe();
    }

    public void doTick(SFGameTime sFGameTime) {
        boolean bl;
        if (this.bemo != null && !(bl = this.bemo.acs(sFGameTime))) {
            this.bemo = null;
        }
        this.abk();
    }

    public void bfl(String string) {
        if (this.bemo == null) {
            this.bemo = new lvh();
            this.bemo.aab(this.beml);
        }
        this.bemo.bfl(string);
    }

    public void abk() {
        fya fya2 = null;
        for (int i = 0; i < this.bemm.size(); ++i) {
            mee mee2 = (mee)this.bemm.get(i);
            if (mee2 == null || mee2.isEmpty()) continue;
            while (!mee2.isEmpty()) {
                fya2 = (fya)mee2.qtt();
                if (this.aci(fya2)) continue;
                int n = fya2.kor();
                switch (n) {
                    case 11521: {
                        this.aaa((fxx)fya2);
                        break;
                    }
                    case 11522: {
                        this.aaa((fyd)fya2);
                        break;
                    }
                    case 11523: {
                        this.aab((fxt)fya2);
                        break;
                    }
                    case 11526: {
                        this.aaa((fyi)fya2);
                        break;
                    }
                    case 11528: {
                        this.aaa(mee2, (fyf)fya2);
                        break;
                    }
                    case 11531: {
                        this.aaa((fyc)fya2);
                        break;
                    }
                }
            }
        }
    }

    private boolean aci(SFMessageBase sFMessageBase) {
        if (sFMessageBase instanceof fye) {
            this.aaa((fye)sFMessageBase);
            return true;
        }
        if (sFMessageBase instanceof fxy) {
            this.aaa((fxy)sFMessageBase);
            return true;
        }
        if (sFMessageBase instanceof fxu) assert (false);
        return false;
    }

    private void aaa(mee mee2, fyf fyf2) {
        fyg fyg2 = this.bemr.aaa(fyf2);
        if (fyg2 != null) {
            ArrayList arrayList = (ArrayList)this.biyw.get(mee2.qte());
            mcz mcz2 = null;
            for (int i = 0; i < arrayList.size(); ++i) {
                mcz2 = (mcz)this.biyt.get(arrayList.get(i));
                if (mcz2.qtc() != 30) continue;
                ((mee)mcz2).abn(fyg2);
            }
        }
    }

    private void aaa(fxx fxx2) {
        assert (this.beml != null) : "IOModuleManager is null!";
        double d = System.currentTimeMillis();
        String string = fxx2.lfj();
        if (string == null) {
            return;
        }
        string = string.toLowerCase();
        if (!fxx2.ano() && this.bene.aab(string, fxx2.gat())) {
            cjb cjb2 = this.bene.aac(string, fxx2.gat());
            cjb2.setGUID(fxx2.leu());
            cjb2.ado(fxx2.getPosition());
            cjb2.adq(fxx2.getRotation());
            this.aaa(cjb2, fxx2);
            return;
        }
        if ((SFDarkfallConfig.sag() || SFDarkfallConfig.sal() || SFDarkfallConfig.sah()) && !lqq.bff(string)) {
            String string2 = "Filename is not relative! -> " + string;
            assert (false) : string2;
            return;
        }
        if (!lqq.bff(string)) {
            string = lqq.bfg(string);
        }
        assert (string != null);
        String string3 = this.bemn.bgb(string);
        if (!lqq.bey(string) || string3 == null) {
            if (string3 != null && string3.equals("SFObjectSpace") && fxx2.ley() != null) {
                this.abc(fxx2.ley(), string);
            } else if (fxx2.lfa()) {
                this.abb(fxx2.aej(), fxx2.lfj());
            }
            return;
        }
        if (string3.equals("SFObjectCollectionTemplate") || string3.equals("SFObjectModuleCollectionTemplate")) {
            String string4 = "xml-files/object/collection/";
            if (!string.startsWith(string4 = string4.toLowerCase().replace('\\', '/'))) {
                return;
            }
            string = string.substring(string4.length());
            ltu ltu2 = new ltu(fxx2.leu());
            bpu bpu2 = new bpu();
            bpu2.setObjectDescriptionFilename(string);
            bpu2.setPosition(fxx2.getPosition());
            bpu2.aab(fxx2.getRotation());
            bpu2.setGUID(fxx2.leu());
            bps bps2 = ltu2.aaa(bpu2);
            ltu2.aaa(bps2);
            if (bps2 != null) {
                this.aaa(bps2, fxx2);
            }
            return;
        }
        if (string3.equals("SFWorldData")) {
            d = ((double)System.currentTimeMillis() - d) / 1000.0;
            if (this.bemo == null) {
                this.bemo = new lvh();
                this.bemo.aab(this.beml);
            }
            this.bemo.bfl(string);
        } else if (string3.equals("SFObjectSpace")) {
            String string5 = "xml-files/objectspace/".toLowerCase();
            if (string.startsWith(string5)) {
                string = string.substring(string5.length());
            } else if (string.startsWith(string5 = string5.toLowerCase().replace('\\', '/'))) {
                string = string.substring(string5.length());
            }
            luo luo2 = new luo();
            luo2.bem(fxx2.ley());
            luo2.aab(this.beml);
            luo2.bik(string);
        } else if (string3.equals("SFObject")) {
            Object object;
            String string6;
            lul lul2 = new lul();
            String string7 = null;
            String string8 = "xml/".toLowerCase();
            String string9 = lul2.big(string);
            if (SFDarkfallConfig.bpli && (string6 = lul2.bih(string)) != null && !((File)(object = new lqo(SFDarkfallConfig.bprh + "mesh/" + string6))).exists()) {
                if (fxx2.lfa()) {
                    this.abb(fxx2.aej(), string6);
                }
                return;
            }
            string7 = string.replace('\\', '/');
            if (string.startsWith(string8 = string8.toLowerCase().replace('\\', '/'))) {
                string7 = string.substring(string8.length());
            } else assert (false);
            int n = this.bemn.agj(string);
            if (n == 5) {
                object = new duw();
                ((duw)object).asb(string9);
                SFVector3 sFVector3 = fxx2.getPosition();
                ((duw)object).setPosition(sFVector3);
                sFVector3 = fxx2.getRotation();
                ((duw)object).aab(sFVector3);
                ((SFObject)object).setGUID(fxx2.leu());
                ((SFObject)object).setObjectDescriptionFilename(string7);
                ((duw)object).atd(fxx2.lex());
                ((duz)object).ams(fxx2.ano());
                if (!fxx2.ano()) {
                    ((duz)object).bdt(((SFObject)object).getGUID());
                }
                this.aaa((SFObject)object, fxx2);
            } else if (n == 13) {
                return;
            }
        } else if (string3.equals("SFGlobalEventTemplate")) {
            dwo dwo2 = dwo.asi(string);
            if (dwo2 != null) {
                dwo2.setGUID(fxx2.leu());
                dwo2.setPosition(fxx2.getPosition());
                this.aaa(dwo2, fxx2);
            } else {
                nhv.aav(5, this.getClass().getName(), "loadFile() :failed to load global event from file " + string);
            }
        } else if (string3.equals("SFAudio")) {
            dwu dwu2 = new dwu();
            String string10 = string.substring(4);
            dwu2.jzf().ame(string10);
            dwu2.setGUID(fxx2.leu());
            dwu2.setPosition(fxx2.getPosition());
            this.aaa(dwu2, fxx2);
        } else if (string3.equals("SFAnimationTemplate")) {
            if (fxx2.gat() == null) {
                if (SFDarkfallConfig.bpli) {
                    fxx2.aae(SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
                } else {
                    return;
                }
            }
            string = this.bfr(string);
            cjb cjb3 = null;
            if (fxx2.ano()) {
                cjb3 = this.bemq.aad(string, fxx2.gat());
            } else {
                cjb3 = this.bemp.aad(string, fxx2.gat());
                if (!this.bene.aab(string, fxx2.gat())) {
                    this.bene.aaa(fxx2.lfj().toLowerCase(), (cjb)cjb3.gbd(), fxx2.gat());
                }
            }
            cjb3.setGUID(fxx2.leu());
            cjb3.ado(fxx2.getPosition());
            cjb3.adq(fxx2.getRotation());
            this.aaa(cjb3, fxx2);
        } else if (!string3.equals("SFLogicObject")) {
            if (string3.equals("SFStandardParticleSystemTemplate")) {
                return;
            }
            if (string3.equals("SFTri1ParticleSystemTemplate")) {
                return;
            }
            if (string3.equals("SFSpawnPoint")) {
                luy luy2 = new luy();
                SFAISpawnpoint sFAISpawnpoint = luy2.bis(string = this.bfr(string));
                if (sFAISpawnpoint != null) {
                    sFAISpawnpoint.setObjectDescriptionFilename(string);
                    sFAISpawnpoint.setGUID(fxx2.leu());
                    sFAISpawnpoint.acf(fxx2.getPosition());
                    this.aaa(sFAISpawnpoint, fxx2);
                }
            } else if (string3.equals("SFResource")) {
                int n = 0;
                SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
                String string11 = string;
                int n2 = string11.lastIndexOf(".");
                if (n2 > 0) {
                    string11 = string11.substring(0, n2);
                }
                n = sFListItemTree.arm(string11);
                assert (n > 0);
                fyi fyi2 = (fyi)this.beml.aac(11526);
                fyi2.aal(net.boyu);
                fyi2.bhw(net.boyu);
                fyi2.setPosition(fxx2.getPosition());
                fyi2.setRotation(new SFVector3());
                fyi2.ams(true);
                fyi2.amu(62);
                fyi2.adq(true);
                fyi2.blt(0);
                fyi2.amv(n);
                fyi2.cpl(1);
                fyi2.bhv(fxx2.leu());
                fyi2.axg(true);
                this.aaa(fyi2);
            } else if (string3.equals("SFInteractionInventory")) {
                try {
                    assert (false) : "TEST.. loading interaction inventory=?!";
                    this.bemy.aau(string, true);
                }
                catch (acf acf2) {}
            } else if (string3.equals("SFInteractionTemplate")) {
                string = this.bfr(string);
                lug lug2 = new lug(fxx2.leu().getOSGUID(), this.beml);
                ccb ccb2 = lug2.bic(string);
                ccb2.aki(fxx2.lez());
                ccb2.setGUID(fxx2.leu());
                ccb2.adg(fxx2.getPosition());
                if (fxx2.getRotation() == null) {
                    ccb2.aae(new nir());
                } else {
                    ccb2.aae(new nir(fxx2.getRotation()));
                }
                czb czb2 = lug2.aaa(ccb2);
                if (czb2 == null) {
                    nhv.aav(5, "SFIOFileManager", "loadFile() Interaction '" + string + "' could not be created - SKIPPING it. The node stays up; see the error above for which resource failed.");
                    return;
                }
                if (SFDarkfallConfig.bpli) {
                    cjc cjc2 = lug2.aab(ccb2);
                    cjc2.setGUID(fxx2.leu());
                    cjc2.setObjectType(45);
                    this.aaq(cjc2);
                } else {
                    this.aaq(ccb2);
                    if (fxx2.lew() != null) {
                        fyh fyh2 = (fyh)this.beml.aac(11527);
                        fyh2.aal(net.bowh);
                        fyh2.bfa(fxx2.lew());
                        fyh2.saj = czb2.getGUID();
                        fyh2.aink = czb2;
                        fyh2.nhn = fxx2.hqo();
                        this.beml.aaa(fyh2);
                    }
                }
            } else if (string3.equals("SFCity")) {
                string = this.bfr(string);
                this.aag(string, fxx2.aej());
            }
        }
    }

    private String bfr(String string) {
        int n = string.lastIndexOf("\\");
        if (n == -1) {
            n = string.lastIndexOf("/");
        }
        if (n != -1) {
            string = string.substring(n + 1);
        }
        return string;
    }

    private void aag(String string, SFGUID sFGUID) {
        bml bml2;
        if (this.bems == null) {
            this.bems = new ltt();
        }
        if ((bml2 = this.bems.bhr(string)) == null) {
            return;
        }
        List list = bml2.dzu();
        for (bmk bmk2 : list) {
            bmk2.dyt();
        }
        ewh ewh2 = (ewh)this.beml.aac(18689);
        ewh2.aal(sFGUID);
        ewh2.bfa(net.bpcc);
        ewh2.aae(bml2);
        this.beml.aaa(ewh2);
    }

    private void abb(SFGUID sFGUID, String string) {
        SFIOLoadResponseMessage sFIOLoadResponseMessage = (SFIOLoadResponseMessage)this.beml.aac(11538);
        sFIOLoadResponseMessage.bfa(sFGUID);
        sFIOLoadResponseMessage.aal(net.bowh);
        sFIOLoadResponseMessage.avo(string);
        sFIOLoadResponseMessage.aimv = SFIOLoadResponseMessage$ResponseTypes.LOAD_FAILED;
        this.beml.aaa(sFIOLoadResponseMessage);
    }

    private void abc(SFGUID sFGUID, String string) {
        fia fia2 = (fia)this.beml.aac(8711);
        fia2.aal(net.bowh);
        fia2.bfa(sFGUID);
        fia2.cmp(2);
        fia2.avi(string);
        this.aaa(fia2);
    }

    private void aaa(fyi fyi2) {
        Object object = null;
        switch (fyi2.ccj()) {
            case 55: {
                assert (false);
                break;
            }
            case 56: {
                if (fyi2.ano()) {
                    object = this.bemw.bxw(fyi2.cck());
                    if (object == null) break;
                    this.bemv.aaa((dhf)object, fyi2.leu());
                    break;
                }
                object = this.bena.bxw(fyi2.cck());
                break;
            }
            case 62: {
                if (fyi2.ano()) {
                    if (fyi2.bdy()) {
                        object = this.bemv.aas(fyi2.cck(), true);
                        if (object == null) break;
                        int n = fyi2.lfs();
                        if (n == 1) {
                            this.bemv.aaa((SFPhysicalObject)object, fyi2.leu(), fyi2.bsf());
                            break;
                        }
                        if (n == 2) assert (false);
                        break;
                    }
                    object = this.bemv.aaz(fyi2.bdx(), fyi2.lfj());
                    if (object == null) break;
                    this.bemv.aav((SFPhysicalObject)object);
                    break;
                }
                object = this.bemz.aar(fyi2.cck(), true);
                break;
            }
            case 63: {
                try {
                    if (!fyi2.ano()) break;
                    String string = fyi2.bdx() + "/" + fyi2.lfj();
                    object = this.bemy.aae(new lqo(string), fyi2.bdy());
                    break;
                }
                catch (acf acf2) {
                    assert (false);
                    break;
                }
            }
            case 13: {
                if (fyi2.gat() == null) break;
                if (fyi2.ano()) {
                    object = this.bemq.aad(fyi2.lfj(), fyi2.gat());
                    break;
                }
                if (!fyi2.ano() && this.bene.aab(fyi2.lfj(), fyi2.gat())) {
                    object = this.bene.aac(fyi2.lfj(), fyi2.gat());
                    break;
                }
                object = this.bemp.aad(fyi2.lfj(), fyi2.gat());
                if (this.bene.aab(fyi2.lfj(), fyi2.gat())) break;
                this.bene.aaa(fyi2.lfj(), (cjb)((cjb)object).gbd(), fyi2.gat());
                break;
            }
            case 71: {
                try {
                    object = this.bemu.abe(fyi2.lfj(), fyi2.cck());
                }
                catch (acf acf3) {}
                break;
            }
            default: {
                assert (false);
                return;
            }
        }
        if (object == null) {
            fxw fxw2 = (fxw)this.beml.aac(11530);
            fxw2.aal(net.bowh);
            fxw2.bfa(fyi2.lew());
            fxw2.blt(fyi2.hqo());
            this.beml.aaa(fxw2);
            return;
        }
        if (fyi2.lev()) {
            fyh fyh2 = (fyh)this.beml.aac(11527);
            fyh2.aal(net.bowh);
            fyh2.bfa(fyi2.lew());
            fyh2.saj = fyi2.leu();
            fyh2.aink = object;
            fyh2.nhn = fyi2.hqo();
            this.beml.aaa(fyh2);
        } else assert (false);
    }

    private void aaa(fyd fyd2) {
        Object object = fyd2.lfm();
        String string = fyd2.lfj();
        assert (object != null) : "Object to save is null!";
        assert (string != null) : "FileName is null!";
        if (!(object instanceof dwk) && !(object instanceof dwj)) {
            if (object instanceof bps) {
                lwa lwa2 = new lwa();
                lwa2.aaa((bps)fyd2.lfm(), fyd2.lfj());
            } else if (object instanceof SFAISpawnpoint) {
                lwf lwf2 = new lwf();
                lwf2.aaa((SFAISpawnpoint)fyd2.lfm());
            } else if (object instanceof SFPhysicalObject) {
                this.bemx.aaa((SFPhysicalObject)object, fyd2.bdx(), fyd2.lfj());
            }
        }
    }

    private void aaa(SFObject sFObject, fxx fxx2) {
        if (fxx2.lev() && fxx2.lew() != null) {
            fdu fdu2 = (fdu)this.beml.aac(9475);
            fdu2.bfa(fxx2.lew());
            fdu2.aal(net.bowh);
            fdu2.aao(sFObject);
            this.beml.aaa(fdu2);
        } else {
            this.aaq(sFObject);
        }
    }

    public void aaq(SFObject sFObject) {
        this.beml.aaq(sFObject);
    }

    public void aaf(dxg dxg2) {
        this.beml.aaf(dxg2);
    }

    public void aaa(SFIOManager sFIOManager) {
        this.beml = sFIOManager;
    }

    @Override
    public void aaa(mcz mcz2) {
        if (mcz2.qtc() == 30 && !mcz2.qtf().equals(max.bizf)) {
            this.bemm.add(mcz2);
        }
    }

    protected void avt(String string) {
    }

    private void aab(fxt fxt2) {
        Object object;
        ahb ahb2 = null;
        if (this.bfs(fxt2.bdx())) {
            try {
                object = "xml-files/server/persistence/" + fxt2.bdx() + "/" + fxt2.lfj();
                ahb2 = this.bemt.aat((String)object, false);
                ahb2.acs(fxt2.asi());
                SFGUID sFGUID = ahb2.asm();
                ahb2.acw(net.acu(sFGUID, fxt2.asi().getNodeID()));
                ahb2.acu(false);
            }
            catch (acf acf2) {
                fxw fxw2 = (fxw)this.beml.aac(11530);
                fxw2.aal(net.bowh);
                fxw2.bfa(fxt2.aej());
                fxw2.avo(fxt2.lfj());
                fxw2.bhu(fxt2.asi());
                this.beml.aaa(fxw2);
                return;
            }
        } else assert (false);
        assert (ahb2 != null);
        object = (fxt)this.beml.aac(11523);
        ((SFMessageBase)object).aal(net.bowh);
        ((SFMessageBase)object).bfa(fxt2.aej());
        ((fxt)object).acs(fxt2.asi());
        ((fxt)object).aaa(ahb2);
        this.beml.aaa((SFMessageBase)object);
    }

    private boolean bfs(String string) {
        String string2 = "xml-files/server/persistence/" + string + "/character.xml";
        return lqq.bey(string2);
    }

    public SFGUID azx(SFGUID sFGUID) {
        return this.beml.azx(sFGUID);
    }

    public dyr aau(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        return this.benb.aat(n, sFGUID, sFGUID2);
    }

    private void aaa(fyc fyc2) {
        if (this.bemo == null) {
            this.bemo = new lvh();
            this.bemo.aab(this.beml);
        }
        String[] stringArray = this.bemo.bjd(fyc2.lfk());
        fyc fyc3 = (fyc)this.beml.aac(11531);
        fyc3.aal(net.bowh);
        fyc3.bfa(fyc2.aej());
        fyc3.avp(SFDarkfallConfig.bpmi);
        fyc3.abi(stringArray);
        this.beml.aaa(fyc3);
    }

    private void aaa(fxy fxy2) {
        lrn lrn2 = new lrn();
        List list = lrn2.aaa(fxy2.lfj(), fxy2.lfc(), fxy2.lfd(), fxy2.lfe(), fxy2.lff(), new nmk(1, 0));
        fxz fxz2 = (fxz)this.aaf(11533, fxy2.aej());
        fxz2.aal(fxy2.ess());
        fxz2.avo(fxy2.lfj());
        fxz2.avn(fxy2.lfc());
        fxz2.aac(fxy2.lff());
        fxz2.adf(list);
        this.aaa(fxz2);
    }

    private SFMessageBase aaf(int n, SFGUID sFGUID) {
        SFMessageBase sFMessageBase = this.beml.aac(n);
        assert (sFMessageBase != null);
        assert (sFMessageBase.kor() == 0 || sFMessageBase.kor() == n);
        sFMessageBase.aal(net.bowh);
        sFMessageBase.bfa(sFGUID);
        return sFMessageBase;
    }

    private void aaa(SFMessageBase sFMessageBase) {
        assert (sFMessageBase != null);
        assert (sFMessageBase.aej().equals(net.bowh));
        assert (sFMessageBase.ess() != null);
        this.beml.aaa(sFMessageBase);
    }

    private void aaa(fye fye2) {
        String string = fye2.lfj();
        SFIOTextFileLoadResponseMessage sFIOTextFileLoadResponseMessage = (SFIOTextFileLoadResponseMessage)this.aaf(11537, fye2.aej());
        try {
            sFIOTextFileLoadResponseMessage.ainb = this.bft(string);
            sFIOTextFileLoadResponseMessage.ainc = SFIOTextFileLoadResponseMessage$RESULT.OK;
        }
        catch (FileNotFoundException fileNotFoundException) {
            sFIOTextFileLoadResponseMessage.ainc = SFIOTextFileLoadResponseMessage$RESULT.FILE_NOT_FOUND;
        }
        catch (Exception exception) {
            sFIOTextFileLoadResponseMessage.ainc = SFIOTextFileLoadResponseMessage$RESULT.ERROR_READING;
        }
        sFIOTextFileLoadResponseMessage.avo(fye2.lfj());
        this.aaa(sFIOTextFileLoadResponseMessage);
    }

    /*
     * Exception decompiling
     */
    private String[] bft(String var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private String[] aaa(BufferedReader bufferedReader) {
        String[] stringArray;
        LinkedList linkedList = ner.rzo();
        while ((stringArray = bufferedReader.readLine()) != null) {
            linkedList.add(stringArray);
        }
        stringArray = new String[linkedList.size()];
        linkedList.toArray(stringArray);
        return stringArray;
    }

    private static boolean age(String string, String string2) {
        String string3 = "<" + string2;
        int n = string.indexOf(string3);
        while (n >= 0) {
            char c;
            int n2 = n + string3.length();
            if (n2 < string.length() && ((c = string.charAt(n2)) == '>' || c == '/' || c == ' ' || c == '\t' || c == '\r' || c == '\n')) {
                return true;
            }
            n = string.indexOf(string3, n + 1);
        }
        return false;
    }

    private static void aaa(Object object, Class clazz, String string) {
        Object t;
        if (object == null) {
            return;
        }
        try {
            t = clazz.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        }
        catch (Exception exception) {
            nhv.aav(5, "SFIOFileManager", "defaultNullFields() cannot construct " + clazz.getName() + " to read its defaults: " + String.valueOf(exception));
            return;
        }
        Field[] fieldArray = clazz.getDeclaredFields();
        for (int i = 0; i < fieldArray.length; ++i) {
            Object object2;
            Field field = fieldArray[i];
            if (Modifier.isStatic(field.getModifiers()) || Modifier.isTransient(field.getModifiers())) continue;
            if (field.getType().isPrimitive()) {
                if (string == null || lri.age(string, field.getName())) continue;
                try {
                    field.setAccessible(true);
                    object2 = field.get(t);
                    if (object2 == null || object2.equals(field.get(object))) continue;
                    field.set(object, object2);
                    nhv.aav(3, "SFIOFileManager", "defaultNullFields() " + clazz.getSimpleName() + "." + field.getName() + " is absent from the file - keeping the declared default " + String.valueOf(object2) + " instead of loading zero");
                }
                catch (Exception exception) {
                    nhv.aav(5, "SFIOFileManager", "defaultNullFields() could not default " + clazz.getSimpleName() + "." + field.getName() + ": " + String.valueOf(exception));
                }
                continue;
            }
            try {
                field.setAccessible(true);
                if (field.get(object) != null) continue;
                object2 = field.get(t);
                field.set(object, object2);
                if (object2 == null) continue;
                nhv.aav(3, "SFIOFileManager", "defaultNullFields() " + clazz.getSimpleName() + "." + field.getName() + " is absent from the file - using the declared default");
                continue;
            }
            catch (Exception exception) {
                nhv.aav(5, "SFIOFileManager", "defaultNullFields() could not default " + clazz.getSimpleName() + "." + field.getName() + ": " + String.valueOf(exception));
            }
        }
    }

    private static boolean aag(Class clazz) {
        for (int i = 0; i < cxfo.length; ++i) {
            if (cxfo[i] != clazz) continue;
            return true;
        }
        return false;
    }

    private Object aaa(String string, Class clazz, String string2) {
        try {
            return lri.aaa(string, clazz, new Class[0]);
        }
        catch (RuntimeException runtimeException) {
            nhv.aav(5, "SFIOFileManager", string2 + " is OFF on this node: " + string + " could not be parsed by this jar (" + String.valueOf(runtimeException) + "). The node boots without it; fix or roll back the file - a corrected file is picked up by the hot reload.");
            nhv.aad("SFIOFileManager", runtimeException);
            return null;
        }
    }

    public static Object aaa(String string, Class clazz, Class ... classArray) {
        boolean bl = lri.aag(clazz);
        XStream xStream = bl ? new smk(new DomDriver()) : new XStream(new DomDriver());
        xStream.setClassLoader(NativeClassLoader.Instance);
        xStream.allowTypes(new Class[]{clazz});
        xStream.allowTypes(classArray);
        xStream.processAnnotations(clazz);
        xStream.processAnnotations(classArray);
        try {
            sml sml2;
            Document document = lrq.bfw(string);
            assert (document != null);
            String string2 = lrr.aac(document);
            assert (string2 != null);
            Object object = xStream.fromXML(string2);
            Object t = clazz.cast(object);
            if (bl && (sml2 = (sml)xStream.getMapper().lookupMapperOfType(sml.class)) != null && !sml2.cxfp.isEmpty()) {
                nhv.aav(5, "SFIOFileManager", string + " sets " + String.valueOf(sml2.cxfp) + ", which " + clazz.getSimpleName() + " in this jar does not have - IGNORED. The data is ahead of the jar: deploy the jar that declares them.");
            }
            lri.aaa(t, clazz, string2);
            return t;
        }
        catch (acn acn2) {
            acn2.printStackTrace();
            assert (false);
            throw new RuntimeException("Failed to parse XML configuration file with path [" + string + "] and class [" + String.valueOf(clazz) + "]");
        }
    }
}

