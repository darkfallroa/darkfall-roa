// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.w3c.dom.Document;
import spenefett.gamelogic.framework.clientcontrol.SFMeditationInfo;
import spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager.SFLawLessTilesConfig;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.io.SFIOLoadResponseMessage$ResponseTypes;
import spenefett.gamelogic.message.io.SFIOTextFileLoadResponseMessage$RESULT;
import spenefett.io.SFIOManager;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class lov
extends lbc {
    private SFIOManager JM;
    private final List lpA = kvs.cgy();
    private final pu bbH = new pu();
    private cvn lpB = null;
    private avq lpC = null;
    private avq lpD = null;
    private oi lpE;
    private aie lpF;
    private gdd lpG;
    private sv lpH;
    private hdl lpI;
    private bhk hTW;
    private bpk lpJ;
    private eph knB;
    private hdl lpK;
    private bhk hTV;
    private klh lpL;
    private final boolean bX = false;
    private final boolean Yu = false;
    doq lpM = new doq();

    public hdl cci() {
        if (hip.bqz() && hip.fHv) {
            return this.lpK;
        }
        return this.lpI;
    }

    public void initialize() {
        assert (this.JM != null) : "IOManager is null!";
        this.lpE = new oi();
        this.lpE.a(this.JM);
        try {
            this.coM();
            this.coN();
        }
        catch (iyg iyg2) {
            dkh.log("SFIOFileManager", iyg2);
            throw new haf("SFIOFileManager failed to initialize.", iyg2);
        }
    }

    private void coM() {
        gwt gwt2 = new gwt();
        gwt2.lg("xml-files/gamelogicinfo/resourcetree.xml");
        gwt2.lh("xml-files/gamelogicinfo/skilltree.xml");
        if (hip.bqz() || hip.bqA()) {
            dvc dvc2 = new dvc();
            dvc2.hw("xml-files/client/gui/skilllayouttree.xml");
        }
    }

    private void coN() {
        block33: {
            Object object;
            Object object2;
            Object object3;
            Object object4;
            Object object5;
            block32: {
                Object object6;
                String string = "xml-files/gamelogicinfo/tileinfomap.xml";
                this.lpE.at(string);
                if (hip.ieO != 12) {
                    Object object7;
                    Object object8;
                    Object object9;
                    Object object10;
                    Object object11;
                    Object object12;
                    Object object13;
                    Object object14;
                    Object object15;
                    object5 = new gwt();
                    ((gwt)object5).lc("xml-files/gamelogicinfo/actiontree.xml");
                    ((gwt)object5).ld("xml-files/gamelogicinfo/effecttree.xml");
                    ((gwt)object5).le("xml-files/gamelogicinfo/functiontree.xml");
                    ((gwt)object5).lf("xml-files/gamelogicinfo/objecttree.xml");
                    string = "xml-files/gamelogicinfo/timesteplists.xml";
                    object4 = new gjl();
                    ((gjl)object4).kz(string);
                    string = "xml-files/gamelogicinfo/skillrelationsets.xml";
                    object3 = new tl();
                    ((tl)object3).aW(string);
                    string = "xml-files/gamelogicinfo/targetgroups.xml";
                    object2 = new lc();
                    ((lc)object2).M(string);
                    string = "xml-files/gamelogicinfo/skillextensions.xml";
                    object = new giq(false);
                    ((giq)object).kx(string);
                    string = "xml-files/gamelogicinfo/gamelogicfunctionrules.xml";
                    object6 = new ioe();
                    ((ioe)object6).oc(string);
                    string = "xml-files/gamelogicinfo/skillfunctionrules.xml";
                    ((ioe)object6).od(string);
                    if (!hip.bqz()) {
                        string = "xml-files/server/gamelogicinfo/resourceharvestinginfolist.xml";
                        object15 = new ktp();
                        ((ktp)object15).qX(string);
                        object14 = new mck();
                        ((mck)object14).cwA();
                        string = "xml-files/server/gamelogicinfo/throwableweaponinfolist.xml";
                        new bpf().ej(string);
                        string = "xml-files/server/gamelogicinfo/weaponmagnitudemodifierlist.xml";
                        new jsj().pO(string);
                    }
                    object15 = new ehv();
                    ((ehv)object15).aCU();
                    kxb.cia();
                    dai.amX();
                    object14 = new jtj();
                    ((jtj)object14).pR("xml-files/common/paperdoll/paperdoll masterfile.xml");
                    string = "xml-files/gamelogicinfo/skillblockinggroups.xml";
                    bkf bkf2 = new bkf();
                    bkf2.dV(string);
                    if (!hip.bqz()) {
                        object13 = azx.Hp();
                        ((azx)object13).do("xml-files/server/gamelogicinfo/objectfunctionmapping.xml");
                        this.lpH = new sv();
                    }
                    this.knB = new eph();
                    this.lpK = new hdl(false);
                    this.hTV = new bhk(false);
                    string = "xml-files/common/crafting/crafting recipes_masterfile.xml";
                    object13 = new ibf();
                    ((ibf)object13).np(string);
                    jmg jmg2 = new jmg();
                    jmg2.pC("xml-files/common/crafting/resourceattributeinfo.xml");
                    jmg2.pD("xml-files/common/crafting/resourcevendorinfo.xml");
                    jmg2.pE("xml-files/common/crafting/workstationinfo.xml");
                    this.lpI = new hdl(true);
                    this.hTW = this.lpI.boV();
                    if (!hip.bqz() && !hip.bqy()) {
                        this.lpG = new gdd();
                        this.lpJ = new bpk();
                        object12 = new hvw();
                        ((hvw)object12).mP("xml-files/server/subscription/stateobjectdefinitions.xml");
                    }
                    object12 = new jsn();
                    ((jsn)object12).R();
                    string = "xml-files/common/specialeffect/reflectedclasses.xml";
                    lun lun2 = new lun();
                    lun2.si(string);
                    this.coO();
                    string = "xml-files/gamelogicinfo/missileinfolist.xml";
                    dpl dpl2 = new dpl();
                    dpl2.gL(string);
                    string = "xml-files/gamelogicinfo/cannoninfolist.xml";
                    gw gw2 = new gw();
                    gw2.E(string);
                    string = "xml-files/gamelogicinfo/structuresinfolist.xml";
                    kdd kdd2 = new kdd();
                    kdd2.qe(string);
                    string = "xml-files/gamelogicinfo/watervesselinfolist.xml";
                    izu izu2 = new izu();
                    izu2.oV(string);
                    string = "xml-files/gamelogicinfo/landvehicleinfolist.xml";
                    eju eju2 = new eju();
                    eju2.hZ(string);
                    string = "xml-files/gamelogicinfo/guardtowerinfolist.xml";
                    gla gla2 = new gla();
                    gla2.kC(string);
                    if (!hip.bqz() && !hip.bqy()) {
                        string = "xml-files/server/gamelogicinfo/mineinfolist.xml";
                        new kmf().qs(string);
                        object11 = new lr();
                        ((lr)object11).T("xml-files/server/gamelogicinfo/effecttospecialeffect.xml");
                        object10 = new cih();
                        ((cih)object10).fk("xml-files/server/gamelogicinfo/eventtospecialeffect.xml");
                    }
                    this.lpL = new klh();
                    this.lpC = new avq(false);
                    this.lpD = new avq(true);
                    object11 = new kuq();
                    ((kuq)object11).qY("xml-files/gamelogicinfo/collisionschemeinfolist.xml");
                    ((kuq)object11).qZ("xml-files/gamelogicinfo/collisionschemeinfolist_for_monsters.xml");
                    object10 = new mao();
                    ((mao)object10).cuR();
                    jht jht2 = new jht();
                    jht2.pu("xml-files/client/chat/emote_commands.xml");
                    string = "xml-files/common/enchanting/enchanting resource groups.xml";
                    evh evh2 = new evh();
                    evh2.it(string);
                    string = "xml-files/common/enchanting/enchanting info list.xml";
                    evh2.is(string);
                    if (!hip.bqz()) {
                        string = "xml-files/server/enchanting/enchanting recipes_masterfile.xml";
                        evh2.iu(string);
                        object9 = new xn();
                        ((xn)object9).pm();
                        object8 = new iig();
                        ((iig)object8).bES();
                    }
                    string = "xml-files/gamelogicinfo/creaturemovementspeedlist.xml";
                    object9 = new hjj();
                    ((hjj)object9).lM(string);
                    string = "xml-files/gamelogicinfo/resourcetospecialeffectlist.xml";
                    object8 = new lju();
                    ((lju)object8).rM(string);
                    string = "xml-files/gamelogicinfo/commonconstraintmappinglist.xml";
                    bjd bjd2 = new bjd();
                    bjd2.dS(string);
                    if (!hip.bqz()) {
                        string = "xml-files/server/gamelogicinfo/object distance constraint list.xml";
                        new ito().on(string);
                    }
                    string = "xml-files/gamelogicinfo/hostileliquidinfolist.xml";
                    new grq().kL(string);
                    if (hip.bqA()) {
                        string = "xml-files/gamelogicinfo/playerdefaultskilllist.xml";
                        new drg().gP(string);
                    }
                    if (hip.iep) {
                        // empty if block
                    }
                    if (hip.igE != null) {
                        try {
                            object7 = new jbo();
                            ((jbo)object7).do("xml-files/config/" + hip.igE);
                        }
                        catch (iyg iyg2) {
                            dkh.c(5, "SFIOFileManager", "initialize() Failed to parse gamelogic configfile '" + hip.igE + "'");
                            dkh.log("SFIOFileManager", iyg2);
                        }
                    }
                    object7 = new lye();
                    ((lye)object7).R();
                    if (!hip.bqz() || hip.bqA()) {
                        object7 = new aym();
                        ((aym)object7).cW("xml-files/server/deployableobjects/deployableobjectdefinitions.xml");
                    }
                    if (hip.ieO == 15 || hip.ieO == 11) {
                        // empty if block
                    }
                    if (hip.bqz() || hip.bqA() || hip.bqE()) {
                        bmy.SO();
                    }
                }
                if (hip.ieO == 12) {
                    object5 = new jmg();
                    ((jmg)object5).pC("xml-files/common/crafting/resourceattributeinfo.xml");
                    dkh.c(5, this.getClass().getSimpleName(), "loadEverythingElse() Parsing resourceharvestinginfolist.xml for webgate module.");
                }
                ilh.bFV();
                if (hip.bqE()) {
                    object5 = new hst();
                    ((hst)object5).bwW();
                }
                if (hip.ieO != 12) {
                    string = "xml-files/gamelogicinfo/houseinfolist.xml";
                    object5 = new bel();
                    ((bel)object5).dG(string);
                }
                if (!hip.bqz() && !hip.bqy()) {
                    string = "xml-files/server/fortresssystem/fortresssystemtypeinfo.xml";
                    object5 = new dhf();
                    ((dhf)object5).gy(string);
                    string = "xml-files/server/traderoutesystem/traderoutesystemtypeinfo.xml";
                    object4 = new ipu();
                    ((ipu)object4).oe(string);
                }
                if (hip.bqz() || hip.bqA() || hip.bqB() || hip.bqy()) {
                    string = "xml-files/gamelogicinfo/trackflaginfolist.xml";
                    object5 = new kiq();
                    ((kiq)object5).qm(string);
                }
                if (hip.bqB() || hip.ieO == 12 || hip.bqA()) {
                    object5 = new XStream(new DomDriver());
                    ((XStream)object5).setClassLoader(igi.iQm);
                    Annotations.configureAliases((XStream)object5, SFMeditationInfo.class);
                    object4 = "xml-files/server/skillmeditation/skillmeditation.xml";
                    try {
                        object3 = jqv.pK("xml-files/server/skillmeditation/skillmeditation.xml");
                        assert (object3 != null);
                        object2 = gbw.p((Document)object3);
                        assert (object2 != null);
                        object = ((XStream)object5).fromXML((String)object2);
                        assert (object instanceof SFMeditationInfo);
                        object6 = (SFMeditationInfo)object;
                        ((SFMeditationInfo)object6).copyTo(hsj.cwo());
                    }
                    catch (kfc kfc2) {
                        kfc2.printStackTrace();
                        if (s) break block32;
                        throw new AssertionError();
                    }
                }
            }
            if (hip.bqB() || hip.bqA() || hip.bqE()) {
                object5 = new XStream(new DomDriver());
                ((XStream)object5).setClassLoader(igi.iQm);
                Annotations.configureAliases((XStream)object5, SFLawLessTilesConfig.class);
                object4 = "xml-files/server/gamelogicinfo/lawlesstiles.xml";
                try {
                    object3 = jqv.pK("xml-files/server/gamelogicinfo/lawlesstiles.xml");
                    assert (object3 != null);
                    object2 = gbw.p((Document)object3);
                    assert (object2 != null);
                    object = ((XStream)object5).fromXML((String)object2);
                    if (object instanceof SFLawLessTilesConfig) {
                        hsj.cwG().copy((SFLawLessTilesConfig)object);
                    }
                }
                catch (kfc kfc3) {
                    kfc3.printStackTrace();
                    if (s) break block33;
                    throw new AssertionError();
                }
            }
        }
    }

    private void coO() {
        jal jal2 = new jal();
        jal2.bNL();
    }

    public void doTick(SFGameTime sFGameTime) {
        boolean bl2;
        if (this.lpB != null && !(bl2 = this.lpB.B(sFGameTime))) {
            this.lpB = null;
        }
        this.yE();
    }

    public void fQ(String string) {
        if (this.lpB == null) {
            this.lpB = new cvn();
            this.lpB.b(this.JM);
        }
        this.lpB.fQ(string);
    }

    public void yE() {
        jjp jjp2 = null;
        for (int i2 = 0; i2 < this.lpA.size(); ++i2) {
            bod bod2 = (bod)this.lpA.get(i2);
            if (bod2 == null || bod2.isEmpty()) continue;
            while (!bod2.isEmpty()) {
                jjp2 = (jjp)bod2.getObject();
                if (this.P(jjp2)) continue;
                int n2 = jjp2.caC();
                switch (n2) {
                    case 11521: {
                        this.a((iqx)jjp2);
                        break;
                    }
                    case 11522: {
                        this.a((bvh)jjp2);
                        break;
                    }
                    case 11523: {
                        this.b((ipl)jjp2);
                        break;
                    }
                    case 11526: {
                        this.a((anh)jjp2);
                        break;
                    }
                    case 11528: {
                        this.a(bod2, (klu)jjp2);
                        break;
                    }
                    case 11531: {
                        this.a((gtu)jjp2);
                        break;
                    }
                }
            }
        }
    }

    private boolean P(SFMessageBase sFMessageBase) {
        if (sFMessageBase instanceof awv) {
            this.a((awv)sFMessageBase);
            return true;
        }
        if (sFMessageBase instanceof kjy) {
            this.a((kjy)sFMessageBase);
            return true;
        }
        if (sFMessageBase instanceof jge) assert (false);
        return false;
    }

    private void a(bod bod2, klu klu2) {
        lax lax2 = this.lpE.a(klu2);
        if (lax2 != null) {
            ArrayList arrayList = (ArrayList)this.kTF.get(bod2.cdF());
            kot kot2 = null;
            for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                kot2 = (kot)this.kTC.get(arrayList.get(i2));
                if (kot2.fa() != 30) continue;
                ((bod)kot2).ac(lax2);
            }
        }
    }

    private void a(iqx iqx2) {
        assert (this.JM != null) : "IOModuleManager is null!";
        double d2 = System.currentTimeMillis();
        String string = iqx2.ms();
        if (string == null) {
            return;
        }
        string = string.toLowerCase();
        if (!iqx2.isServerObject() && this.lpM.c(string, iqx2.Jq())) {
            fr fr2 = this.lpM.d(string, iqx2.Jq());
            fr2.setGUID(iqx2.rF());
            fr2.setPosition(iqx2.getPosition());
            fr2.x(iqx2.getRotation());
            this.a(fr2, iqx2);
            return;
        }
        if ((hip.bqz() || hip.bqD() || hip.bqA()) && !kqo.qN(string)) {
            String string2 = "Filename is not relative! -> " + string;
            assert (false) : string2;
            return;
        }
        if (!kqo.qN(string)) {
            string = kqo.qO(string);
        }
        assert (string != null);
        String string3 = this.bbH.az(string);
        if (!kqo.qG(string) || string3 == null) {
            if (string3 != null && string3.equals("SFObjectSpace") && iqx2.bIp() != null) {
                this.q(iqx2.bIp(), string);
            } else if (iqx2.bIr()) {
                this.p(iqx2.cC(), iqx2.ms());
            }
            return;
        }
        if (string3.equals("SFObjectCollectionTemplate") || string3.equals("SFObjectModuleCollectionTemplate")) {
            String string4 = "xml-files/object/collection/";
            if (!string.startsWith(string4 = string4.toLowerCase().replace('\\', '/'))) {
                return;
            }
            string = string.substring(string4.length());
            isf isf2 = new isf(iqx2.rF());
            ffz ffz2 = new ffz();
            ffz2.setObjectDescriptionFilename(string);
            ffz2.setPosition(iqx2.getPosition());
            ffz2.x(iqx2.getRotation());
            ffz2.setGUID(iqx2.rF());
            gqn gqn2 = isf2.a(ffz2);
            isf2.b(gqn2);
            if (gqn2 != null) {
                this.a(gqn2, iqx2);
            }
            return;
        }
        if (string3.equals("SFWorldData")) {
            d2 = ((double)System.currentTimeMillis() - d2) / 1000.0;
            if (this.lpB == null) {
                this.lpB = new cvn();
                this.lpB.b(this.JM);
            }
            this.lpB.fQ(string);
        } else if (string3.equals("SFObjectSpace")) {
            String string5 = "xml-files/objectspace/".toLowerCase();
            if (string.startsWith(string5)) {
                string = string.substring(string5.length());
            } else if (string.startsWith(string5 = string5.toLowerCase().replace('\\', '/'))) {
                string = string.substring(string5.length());
            }
            ktd ktd2 = new ktd();
            ktd2.ip(iqx2.bIp());
            ktd2.b(this.JM);
            ktd2.qW(string);
        } else if (string3.equals("SFObject")) {
            Object object;
            String string6;
            rq rq2 = new rq();
            String string7 = null;
            String string8 = "xml/".toLowerCase();
            String string9 = rq2.aM(string);
            if (hip.iep && (string6 = rq2.aN(string)) != null && !((File)(object = new jtz(hip.igT + "mesh/" + string6))).exists()) {
                if (iqx2.bIr()) {
                    this.p(iqx2.cC(), string6);
                }
                return;
            }
            string7 = string.replace('\\', '/');
            if (string.startsWith(string8 = string8.toLowerCase().replace('\\', '/'))) {
                string7 = string.substring(string8.length());
            } else assert (false);
            int n2 = this.bbH.aB(string);
            if (n2 == 5) {
                object = new izh();
                ((izh)object).oS(string9);
                SFVector3 sFVector3 = iqx2.getPosition();
                ((izh)object).setPosition(sFVector3);
                sFVector3 = iqx2.getRotation();
                ((izh)object).x(sFVector3);
                ((kof)object).setGUID(iqx2.rF());
                ((kof)object).setObjectDescriptionFilename(string7);
                ((izh)object).mH(iqx2.bfw());
                ((lzg)object).setServerObject(iqx2.isServerObject());
                if (!iqx2.isServerObject()) {
                    ((lzg)object).fT(((kof)object).getGUID());
                }
                this.a((kof)object, iqx2);
            } else if (n2 == 13) {
                return;
            }
        } else if (string3.equals("SFGlobalEventTemplate")) {
            jta jta2 = jta.pQ(string);
            if (jta2 != null) {
                jta2.setGUID(iqx2.rF());
                jta2.setPosition(iqx2.getPosition());
                this.a(jta2, iqx2);
            } else {
                dkh.c(5, this.getClass().getName(), "loadFile() :failed to load global event from file " + string);
            }
        } else if (string3.equals("SFAudio")) {
            ibx ibx2 = new ibx();
            String string10 = string.substring(4);
            ibx2.bAV().dO(string10);
            ibx2.setGUID(iqx2.rF());
            ibx2.setPosition(iqx2.getPosition());
            this.a(ibx2, iqx2);
        } else if (string3.equals("SFAnimationTemplate")) {
            if (iqx2.Jq() == null) {
                if (hip.iep) {
                    iqx2.d(SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
                } else {
                    return;
                }
            }
            string = this.rT(string);
            fr fr3 = null;
            if (iqx2.isServerObject()) {
                fr3 = this.lpD.a(string, iqx2.Jq());
            } else {
                fr3 = this.lpC.a(string, iqx2.Jq());
                if (!this.lpM.c(string, iqx2.Jq())) {
                    this.lpM.a(iqx2.ms().toLowerCase(), (fr)fr3.Jw(), iqx2.Jq());
                }
            }
            fr3.setGUID(iqx2.rF());
            fr3.setPosition(iqx2.getPosition());
            fr3.x(iqx2.getRotation());
            this.a(fr3, iqx2);
        } else if (!string3.equals("SFLogicObject")) {
            if (string3.equals("SFStandardParticleSystemTemplate")) {
                return;
            }
            if (string3.equals("SFTri1ParticleSystemTemplate")) {
                return;
            }
            if (string3.equals("SFSpawnPoint")) {
                auy auy2 = new auy();
                eal eal2 = auy2.cN(string = this.rT(string));
                if (eal2 != null) {
                    eal2.setObjectDescriptionFilename(string);
                    eal2.setGUID(iqx2.rF());
                    eal2.setPosition(iqx2.getPosition());
                    this.a(eal2, iqx2);
                }
            } else if (string3.equals("SFResource")) {
                int n3 = 0;
                dux dux2 = hsj.bvJ();
                String string11 = string;
                int n4 = string11.lastIndexOf(".");
                if (n4 > 0) {
                    string11 = string11.substring(0, n4);
                }
                n3 = dux2.getType(string11);
                assert (n3 > 0);
                anh anh2 = (anh)this.JM.g(11526);
                anh2.l(bvd.cVT);
                anh2.kh(bvd.cVT);
                anh2.setPosition(iqx2.getPosition());
                anh2.setRotation(new SFVector3());
                anh2.setServerObject(true);
                anh2.setObjectType(62);
                anh2.bm(true);
                anh2.j(0);
                anh2.er(n3);
                anh2.es(1);
                anh2.aH(iqx2.rF());
                anh2.mo(true);
                this.a(anh2);
            } else if (string3.equals("SFInteractionInventory")) {
                try {
                    assert (false) : "TEST.. loading interaction inventory=?!";
                    this.knB.j(string, true);
                }
                catch (iyg iyg2) {}
            } else if (string3.equals("SFInteractionTemplate")) {
                string = this.rT(string);
                fcf fcf2 = new fcf(iqx2.rF().getOSGUID(), this.JM);
                inn inn2 = fcf2.iM(string);
                inn2.mk(iqx2.bIq());
                inn2.setGUID(iqx2.rF());
                inn2.ct(iqx2.getPosition());
                if (iqx2.getRotation() == null) {
                    inn2.N(new jei());
                } else {
                    inn2.N(new jei(iqx2.getRotation()));
                }
                jlu jlu2 = fcf2.a(inn2);
                if (hip.iep) {
                    bdf bdf2 = fcf2.b(inn2);
                    bdf2.setGUID(iqx2.rF());
                    bdf2.setObjectType(45);
                    this.I(bdf2);
                } else {
                    this.I(inn2);
                    if (iqx2.bIo() != null) {
                        fmo fmo2 = (fmo)this.JM.g(11527);
                        fmo2.l(bvd.cUQ);
                        fmo2.hD(iqx2.bIo());
                        fmo2.eQ = jlu2.getGUID();
                        fmo2.ghI = jlu2;
                        fmo2.bu = iqx2.ac();
                        this.JM.a(fmo2);
                    }
                }
            } else if (string3.equals("SFCity")) {
                string = this.rT(string);
                this.j(string, iqx2.cC());
            }
        }
    }

    private String rT(String string) {
        int n2 = string.lastIndexOf("\\");
        if (n2 == -1) {
            n2 = string.lastIndexOf("/");
        }
        if (n2 != -1) {
            string = string.substring(n2 + 1);
        }
        return string;
    }

    private void j(String string, SFGUID sFGUID) {
        alr alr2;
        if (this.lpF == null) {
            this.lpF = new aie();
        }
        if ((alr2 = this.lpF.cd(string)) == null) {
            return;
        }
        List list = alr2.zk();
        for (gfh gfh2 : list) {
            gfh2.bcH();
        }
        fhs fhs2 = (fhs)this.JM.g(18689);
        fhs2.l(sFGUID);
        fhs2.hD(bvd.cXs);
        fhs2.c(alr2);
        this.JM.a(fhs2);
    }

    private void p(SFGUID sFGUID, String string) {
        bs bs2 = (bs)this.JM.g(11538);
        bs2.hD(sFGUID);
        bs2.l(bvd.cUQ);
        bs2.aL(string);
        bs2.cx = SFIOLoadResponseMessage$ResponseTypes.LOAD_FAILED;
        this.JM.a(bs2);
    }

    private void q(SFGUID sFGUID, String string) {
        cwm cwm2 = (cwm)this.JM.g(8711);
        cwm2.l(bvd.cUQ);
        cwm2.hD(sFGUID);
        cwm2.mG(2);
        cwm2.ge(string);
        this.a(cwm2);
    }

    private void a(anh anh2) {
        Object object = null;
        switch (anh2.getObjectType()) {
            case 55: {
                assert (false);
                break;
            }
            case 56: {
                if (anh2.isServerObject()) {
                    object = this.hTW.hG(anh2.Ae());
                    if (object == null) break;
                    this.lpI.b((kor)object, anh2.rF());
                    break;
                }
                object = this.hTV.hG(anh2.Ae());
                break;
            }
            case 62: {
                if (anh2.isServerObject()) {
                    if (anh2.Ad()) {
                        object = this.lpI.E(anh2.Ae(), true);
                        if (object == null) break;
                        int n2 = anh2.Af();
                        if (n2 == 1) {
                            this.lpI.a((gcu)object, anh2.rF(), anh2.aj());
                            break;
                        }
                        if (n2 == 2) assert (false);
                        break;
                    }
                    object = this.lpI.Q(anh2.getDirectoryName(), anh2.ms());
                    if (object == null) break;
                    this.lpI.n((gcu)object);
                    break;
                }
                object = this.lpK.D(anh2.Ae(), true);
                break;
            }
            case 63: {
                try {
                    if (!anh2.isServerObject()) break;
                    String string = anh2.getDirectoryName() + "/" + anh2.ms();
                    object = this.knB.d(new jtz(string), anh2.Ad());
                    break;
                }
                catch (iyg iyg2) {
                    assert (false);
                    break;
                }
            }
            case 13: {
                if (anh2.Jq() == null) break;
                if (anh2.isServerObject()) {
                    object = this.lpD.a(anh2.ms(), anh2.Jq());
                    break;
                }
                if (!anh2.isServerObject() && this.lpM.c(anh2.ms(), anh2.Jq())) {
                    object = this.lpM.d(anh2.ms(), anh2.Jq());
                    break;
                }
                object = this.lpC.a(anh2.ms(), anh2.Jq());
                if (this.lpM.c(anh2.ms(), anh2.Jq())) break;
                this.lpM.a(anh2.ms(), (fr)((fr)object).Jw(), anh2.Jq());
                break;
            }
            case 71: {
                try {
                    object = this.lpH.d(anh2.ms(), anh2.Ae());
                }
                catch (iyg iyg3) {}
                break;
            }
            default: {
                assert (false);
                return;
            }
        }
        if (object == null) {
            hfj hfj2 = (hfj)this.JM.g(11530);
            hfj2.l(bvd.cUQ);
            hfj2.hD(anh2.bIo());
            hfj2.j(anh2.ac());
            this.JM.a(hfj2);
            return;
        }
        if (anh2.bIn()) {
            fmo fmo2 = (fmo)this.JM.g(11527);
            fmo2.l(bvd.cUQ);
            fmo2.hD(anh2.bIo());
            fmo2.eQ = anh2.rF();
            fmo2.ghI = object;
            fmo2.bu = anh2.ac();
            this.JM.a(fmo2);
        } else assert (false);
    }

    private void a(bvh bvh2) {
        Object object = bvh2.Xt();
        String string = bvh2.ms();
        assert (object != null) : "Object to save is null!";
        assert (string != null) : "FileName is null!";
        if (!(object instanceof arf) && !(object instanceof bjs)) {
            if (object instanceof gqn) {
                bev bev2 = new bev();
                bev2.a((gqn)bvh2.Xt(), bvh2.ms());
            } else if (object instanceof eal) {
                jew jew2 = new jew();
                jew2.c((eal)bvh2.Xt());
            } else if (object instanceof gcu) {
                this.lpJ.a((gcu)object, bvh2.getDirectoryName(), bvh2.ms());
            }
        }
    }

    private void a(kof kof2, iqx iqx2) {
        if (iqx2.bIn() && iqx2.bIo() != null) {
            khn khn2 = (khn)this.JM.g(9475);
            khn2.hD(iqx2.bIo());
            khn2.l(bvd.cUQ);
            khn2.F(kof2);
            this.JM.a(khn2);
        } else {
            this.I(kof2);
        }
    }

    public void I(kof kof2) {
        this.JM.I(kof2);
    }

    public void g(guv guv2) {
        this.JM.g(guv2);
    }

    public void a(SFIOManager sFIOManager) {
        this.JM = sFIOManager;
    }

    @Override
    public void b(kot kot2) {
        if (kot2.fa() == 30 && !kot2.cdG().equals(jtq.jQt)) {
            this.lpA.add(kot2);
        }
    }

    protected void logError(String string) {
    }

    private void b(ipl ipl2) {
        Object object;
        aaz aaz2 = null;
        if (this.rU(ipl2.getDirectoryName())) {
            try {
                object = "xml-files/server/persistence/" + ipl2.getDirectoryName() + "/" + ipl2.ms();
                aaz2 = this.lpG.k((String)object, false);
                aaz2.V(ipl2.kP());
                SFGUID sFGUID = aaz2.rB();
                aaz2.aG(bvd.i(sFGUID, ipl2.kP().getNodeID()));
                aaz2.ax(false);
            }
            catch (iyg iyg2) {
                hfj hfj2 = (hfj)this.JM.g(11530);
                hfj2.l(bvd.cUQ);
                hfj2.hD(ipl2.cC());
                hfj2.aL(ipl2.ms());
                hfj2.iQ(ipl2.kP());
                this.JM.a(hfj2);
                return;
            }
        } else assert (false);
        assert (aaz2 != null);
        object = (ipl)this.JM.g(11523);
        ((SFMessageBase)object).l(bvd.cUQ);
        ((SFMessageBase)object).hD(ipl2.cC());
        ((ipl)object).V(ipl2.kP());
        ((ipl)object).a(aaz2);
        this.JM.a((SFMessageBase)object);
    }

    private boolean rU(String string) {
        String string2 = "xml-files/server/persistence/" + string + "/" + "character.xml";
        return kqo.qG(string2);
    }

    public SFGUID bk(SFGUID sFGUID) {
        return this.JM.bk(sFGUID);
    }

    public abg q(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        return this.lpL.o(n2, sFGUID, sFGUID2);
    }

    private void a(gtu gtu2) {
        if (this.lpB == null) {
            this.lpB = new cvn();
            this.lpB.b(this.JM);
        }
        String[] stringArray = this.lpB.fS(gtu2.bju());
        gtu gtu3 = (gtu)this.JM.g(11531);
        gtu3.l(bvd.cUQ);
        gtu3.hD(gtu2.cC());
        gtu3.kP(hip.ieP);
        gtu3.t(stringArray);
        this.JM.a(gtu3);
    }

    private void a(kjy kjy2) {
        dlu dlu2 = new dlu();
        List list = dlu2.a(kjy2.ms(), kjy2.getNodeType(), kjy2.ccj(), kjy2.cck(), kjy2.Ht(), new hhc(1, 0));
        fbh fbh2 = (fbh)this.n(11533, kjy2.cC());
        fbh2.l(kjy2.alC());
        fbh2.aL(kjy2.ms());
        fbh2.setNodeType(kjy2.getNodeType());
        fbh2.a(kjy2.Ht());
        fbh2.al(list);
        this.a(fbh2);
    }

    private SFMessageBase n(int n2, SFGUID sFGUID) {
        SFMessageBase sFMessageBase = this.JM.g(n2);
        assert (sFMessageBase != null);
        assert (sFMessageBase.caC() == 0 || sFMessageBase.caC() == n2);
        sFMessageBase.l(bvd.cUQ);
        sFMessageBase.hD(sFGUID);
        return sFMessageBase;
    }

    private void a(SFMessageBase sFMessageBase) {
        assert (sFMessageBase != null);
        assert (sFMessageBase.cC().equals(bvd.cUQ));
        assert (sFMessageBase.alC() != null);
        this.JM.a(sFMessageBase);
    }

    private void a(awv awv2) {
        String string = awv2.ms();
        fkz fkz2 = (fkz)this.n(11537, awv2.cC());
        try {
            fkz2.ggv = this.rV(string);
            fkz2.ggw = SFIOTextFileLoadResponseMessage$RESULT.OK;
        }
        catch (FileNotFoundException fileNotFoundException) {
            fkz2.ggw = SFIOTextFileLoadResponseMessage$RESULT.FILE_NOT_FOUND;
        }
        catch (Exception exception) {
            fkz2.ggw = SFIOTextFileLoadResponseMessage$RESULT.ERROR_READING;
        }
        fkz2.aL(awv2.ms());
        this.a(fkz2);
    }

    /*
     * Exception decompiling
     */
    private String[] rV(String var1_1) {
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

    private String[] a(BufferedReader bufferedReader) {
        String[] stringArray;
        LinkedList linkedList = kvs.cgD();
        while ((stringArray = bufferedReader.readLine()) != null) {
            linkedList.add(stringArray);
        }
        stringArray = new String[linkedList.size()];
        linkedList.toArray(stringArray);
        return stringArray;
    }
}

