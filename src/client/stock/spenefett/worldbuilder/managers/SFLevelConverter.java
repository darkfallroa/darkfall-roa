// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.managers;

import com.thoughtworks.xstream.XStream;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import org.w3c.dom.Document;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.level.SFLevelMapMarker;
import spenefett.gamelogic.framework.object.level.SFLevelObject$Types;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.worldobject.representation.SFSphereShapeRepresentationObject;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.util.jni.SFJNIUtils;
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import spenefett.worldbuilder.managers.SFLevelConverter$LevelTypes;
import spenefett.worldbuilder.managers.SFLevelConverter$States;

public class SFLevelConverter
extends cgf
implements cgj {
    public static final String cbup = "full/";
    public static final String cbuq = "_full";
    public static final String cbur = "_dungeon";
    public static final String cbus = "empty/";
    public static final String cbut = "_empty";
    public static final String cbuu = ".lvl";
    private static final float cbuv = SFDarkfallConfig.bpkg.x / 2.0f;
    private String cbuw;
    private Set cywz = new TreeSet();
    private final List cyxa = new ArrayList();
    private boolean cbux = false;
    private boolean cbuy;
    private pyl cbuz;
    private String cbva;
    private SFVector3 cbvb;
    private float cbvc;
    private final Map cbvd = ner.rzk();
    private final List cbve = ner.rzj();
    private final Map cbvf = ner.rzk();
    private final List cbvg = ner.rzj();
    private final Map cbvh = ner.rzk();
    private final List cbvi = ner.rzj();
    private final Map cbvj = ner.rzk();
    private final List cbvk = ner.rzj();
    private final Map cbvl = ner.rzk();
    private final List cbvm = ner.rzj();
    private final Map cbvn = ner.rzk();
    private final List cbvo = ner.rzj();
    private final Map cbvp = ner.rzk();
    private final List cbvq = ner.rzj();
    private final Map cbvr = ner.rzk();
    private final List cbvs = ner.rzj();
    private final Map cbvt = ner.rzk();
    private final List cbvu = ner.rzj();
    private final Map cbvv = ner.rzk();
    private final List cbvw = ner.rzj();
    private boolean cbvx = true;
    private boolean aih = true;
    private cfo otd;
    private final TreeSet cbvy = ner.rzu();
    private Set cbvz = null;
    private final List cbwa = ner.rzj();
    private final List cbwb = ner.rzj();
    private final List cbwc = ner.rzj();
    private final lul cbwd = new lul();
    private long cbwe;
    private long cbwf;
    private long cbwg;
    private long cbwh;
    private long cbwi;
    private long cbwj;
    private long cbwk;
    private long cbwl;
    private long cbwm;
    private long cbwn;
    private long cbwo;
    private long cbwp;
    private boolean cbwq = true;
    private boolean cbwr = false;
    private double StartTime = 0.0;
    private SFLevelConverter$States cbws = SFLevelConverter$States.IDLE;
    private int cbwt = -1;
    private final int cbwu = SFResourceConstants.ukp;
    private ngs cbwv;
    private boolean cbww;
    private final Map cbwx = ner.rzk();
    List cbwy = ner.rzj();
    private boolean cbwz = false;
    private final Map cbxa = ner.rzk();
    private final List cbxb = ner.rzj();
    private final Map cbxc = ner.rzk();
    private final Map cbxd = ner.rzk();
    private final List cbxe = ner.rzj();

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.aih) {
            this.StartTime = sFGameTime.TotalTime;
            this.aih = false;
        }
        switch (this.cbws.ordinal()) {
            case 5: {
                if (this.cbvy.isEmpty()) {
                    this.cbws = SFLevelConverter$States.ALL_DONE;
                    this.eab();
                    return;
                }
                this.cbuz = (pyl)this.cbvy.pollFirst();
                this.cbws = SFLevelConverter$States.CONVERTING_LEVEL;
                this.uhe();
                break;
            }
            case 1: {
                break;
            }
            case 4: {
                this.agv(this.cbwc);
                break;
            }
            case 2: {
                if (!this.cbww || this.uhc()) {
                    this.agv(this.cbwa);
                    break;
                }
                this.cbws = SFLevelConverter$States.CREATE_EMPTY_LEVELS;
                break;
            }
            case 3: {
                if (this.cbuz.cbxj != SFLevelConverter$LevelTypes.DUNGEON) {
                    this.agv(this.cbwb);
                    break;
                }
                this.cbws = SFLevelConverter$States.IDLE;
                break;
            }
            case 6: 
            case 7: 
            case 8: {
                break;
            }
        }
    }

    public void aab(lqo lqo2, Map map2) {
        if (!lqo2.exists() || !lqo2.isDirectory()) {
            return;
        }
        ArrayList arrayList = ner.rzj();
        lqo[] lqoArray = lqo2.aaa(new lrb("xml"));
        String string = (SFDarkfallConfig.bprh + "xml-files/objectspace/").replace('/', '\\');
        for (lqo object : lqoArray) {
            if (object.isDirectory()) continue;
            String string2 = object.getAbsolutePath();
            assert (string2.startsWith(string));
            string2 = string2.substring(string.length());
            arrayList.add(string2);
        }
        luo luo2 = new luo();
        if (arrayList != null && !arrayList.isEmpty()) {
            for (String string3 : arrayList) {
                Map map3 = luo2.aag(lqo2, string3);
                map2.put(string3, map3);
            }
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.uhh()) {
            this.tpd();
            String string = SFDarkfallConfig.bprh + "worldbuilder/processed_terrain_tiles.txt";
            lqo lqo2 = new lqo(string);
            lqo2.delete();
            this.cbws = SFLevelConverter$States.ALL_DONE;
            return;
        }
        this.cbwg = SFJNIUtils.bvkt.buf("Effects");
        assert (this.cbwg != 0L);
        this.cbwm = SFJNIUtils.bvkt.buf("Vendors");
        assert (this.cbwm != 0L);
        this.cbwe = SFJNIUtils.bvkt.buf("Bindstones");
        assert (this.cbwe != 0L);
        this.cbwf = SFJNIUtils.bvkt.buf("NpcCities");
        assert (this.cbwf != 0L);
        this.cbwi = SFJNIUtils.bvkt.buf("Gambling");
        assert (this.cbwi != 0L);
        this.cbwj = SFJNIUtils.bvkt.buf("GuardTowers");
        assert (this.cbwj != 0L);
        this.cbwk = SFJNIUtils.bvkt.buf("Portals");
        assert (this.cbwk != 0L);
        this.cbwl = SFJNIUtils.bvkt.buf("Spawnpoints");
        assert (this.cbwl != 0L);
        this.cbwh = SFJNIUtils.bvkt.buf("GlobalEvents");
        assert (this.cbwh != 0L);
        this.cbwo = SFJNIUtils.bvkt.buf("Zones");
        assert (this.cbwo != 0L);
        this.cbwn = SFJNIUtils.bvkt.buf("SoundEmitters");
        assert (this.cbwn != 0L);
        this.cbwp = SFJNIUtils.bvkt.buf("ProcessedTerrainTiles");
        assert (this.cbwp != 0L);
        this.cbxa.put("prop/all/starting_village_props/bank_01.xml", SFResourceConstants.utj);
        this.cbxa.put("prop/all/starting_village_props/workbench_01.xml", SFResourceConstants.ukm);
        this.cbxa.put("prop/all/starting_village_props/laboratory_01.xml", SFResourceConstants.uki);
        this.cbxa.put("prop/all/starting_village_props/enchantment_wheel_01.xml", SFResourceConstants.ukh);
        this.cbxa.put("prop/all/starting_village_props/blacksmith_01.xml", SFResourceConstants.ukj);
        this.cbxa.put("prop/all/starting_village_props/smelter_01.xml", SFResourceConstants.ukl);
        this.cbxa.put("prop/all/starting_village_props/oven_01.xml", SFResourceConstants.ukk);
        if (this.cbux) {
            this.ajc();
            SFWorldbuilderGlobals.bvwy = 0L;
        } else if (this.cbvz != null) {
            this.uhd();
            SFWorldbuilderGlobals.bvwy = 0L;
        }
        assert (this.GUID != null);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 6656) {
            if (this.uhh()) {
                SFLevelConverter.aoi(0);
                return;
            }
            String string = (String)this.cbxd.get(sFResponseBase.qvs());
            if (string == null) {
                nhv.aav(5, this.getClass().getName(), "receiveResponse() : no vegetation request found for request with guid " + String.valueOf(sFResponseBase.qvs()));
                return;
            }
            this.cbxd.remove(sFResponseBase.qvs());
            this.byu(string);
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.rnu()) {
            case 7: {
                this.aaa((mqj)sFResourceResponseBase);
            }
        }
    }

    public void bso(boolean bl) {
        this.cbux = bl;
    }

    public void bsp(boolean bl) {
        this.cbuy = bl;
    }

    public void bsq(boolean bl) {
        this.cbwz = bl;
    }

    public void bsr(boolean bl) {
        this.cbvx = bl;
    }

    public void aac(List list, boolean bl) {
        for (lqo lqo2 : list) {
            pyl pyl2 = new pyl(this);
            pyl2.cbxi = lqo2;
            if (bl) {
                pyl2.cbxj = SFLevelConverter$LevelTypes.DUNGEON;
            }
            this.cbvy.add(pyl2);
        }
    }

    public void abi(Set set2) {
        this.cbvz = set2;
    }

    private boolean uhc() {
        String string = SFDarkfallConfig.bprh + "level/full/" + this.cbuw + "_full.lvl";
        return new File(string).exists();
    }

    public void bss(boolean bl) {
        this.cbwq = bl;
    }

    private void ajc() {
        if (SFWorldbuilderGlobals.bvyk) {
            this.aaa(SFLevelConverter$LevelTypes.BORDER);
            return;
        }
        if (SFWorldbuilderGlobals.bvyj) {
            this.aaa(SFLevelConverter$LevelTypes.TESTING);
            return;
        }
        this.aaa(SFLevelConverter$LevelTypes.BORDER);
        this.aaa(SFLevelConverter$LevelTypes.TESTING);
        this.aaa(SFLevelConverter$LevelTypes.DUNGEON);
        this.aaa(SFLevelConverter$LevelTypes.LAND);
        this.aaa(SFLevelConverter$LevelTypes.SEA);
    }

    private void uhd() {
        this.aaa(SFLevelConverter$LevelTypes.BORDER);
        this.aaa(SFLevelConverter$LevelTypes.DUNGEON);
        this.aaa(SFLevelConverter$LevelTypes.LAND);
        this.aaa(SFLevelConverter$LevelTypes.SEA);
        this.aaa(SFLevelConverter$LevelTypes.TESTING);
    }

    private void aay(SFObject sFObject) {
        Object object = null;
        switch (sFObject.getObjectType()) {
            case 5: 
            case 24: {
                object = this.abf(sFObject);
                break;
            }
            case 46: {
                object = this.abj(sFObject);
                break;
            }
            case 23: {
                object = this.abb(sFObject);
                break;
            }
            case 53: {
                object = this.abi(sFObject);
                break;
            }
            case 151: {
                object = this.aaz(sFObject);
                break;
            }
            case 94: {
                object = this.aba(sFObject);
                break;
            }
            case 158: {
                object = this.abd(sFObject);
                break;
            }
            case 120: {
                object = this.abe(sFObject);
                break;
            }
            case 121: {
                object = this.abh(sFObject);
                break;
            }
            case 29: 
            case 38: {
                object = this.abg(sFObject);
                break;
            }
            case 106: {
                object = this.abk(sFObject);
                break;
            }
            case 140: {
                object = this.abc(sFObject);
                break;
            }
            case 144: {
                object = this.aac((dwu)sFObject);
                break;
            }
            case 13: 
            case 37: {
                break;
            }
            case 168: {
                break;
            }
            default: {
                object = sFObject instanceof ccb ? this.abl(sFObject) : "Unknown Object -> " + String.valueOf(sFObject);
            }
        }
        if (object != null) {
            this.cbwy.add((String)object + " in " + this.cbuz.toString() + " file " + this.cbva);
        }
    }

    private void agv(List list) {
        Object object;
        Object object2;
        if (this.cbwv == null) {
            int n = 100;
            object2 = new SFVector3();
            for (ngs ngs2 : list) {
                if (ngs2.ObjectType == this.cbwu && !ngs2.XMLFileName.contains("water_level_textured")) {
                    ngs2.eer = var6_7 = new SFGUID(0, this.cbwt, 1);
                    this.cbwv = ngs2;
                } else {
                    var6_7 = new SFGUID(0, this.cbwt, n);
                    ++n;
                    ngs2.eer = var6_7;
                }
                if (this.cbuz.cbxj != SFLevelConverter$LevelTypes.DUNGEON) continue;
                float f = Math.abs(((SFVector3)object2).distanceLength(this.cbvb));
                float f2 = Math.abs(ngs2.Position.distanceLength(this.cbvb));
                if (!(f2 < f)) continue;
                object2 = ngs2.Position;
                this.cbwv = ngs2;
            }
            if (this.cbwv == null) {
                object = "Could not convert Level [" + this.cbuz.cbxi.getName() + "]. No Tile Representation object!";
                this.bys((String)object);
                this.cbwy.add(object);
                this.cbws = SFLevelConverter$States.IDLE;
                return;
            }
        }
        if (this.cbuz.cbxj == SFLevelConverter$LevelTypes.DUNGEON) {
            this.cbwv.ObjectType = this.cbwu;
            this.cbwv.btgo = true;
        }
        ngs[] ngsArray = list.toArray(new ngs[list.size()]);
        if (this.cbws == SFLevelConverter$States.CREATE_EMPTY_LEVELS) {
            ngsArray = new ngs[]{this.cbwv};
        }
        object2 = (mpi)this.MessageDelegator.aag(15);
        ((mpu)object2).blu(this.GUID);
        ((mpi)object2).bmth = 1;
        ((mpi)object2).bmti = ngsArray;
        ((mpi)object2).bmtk = this.cbwu;
        if (this.cbuz.cbxj == SFLevelConverter$LevelTypes.DUNGEON) {
            ((mpi)object2).bmtm = new njv();
            ((mpi)object2).bmtm.Center = this.cbvb;
            ((mpi)object2).bmtm.Radius = 1500.0f;
        } else {
            ((mpi)object2).bmtm = new njv();
            ((mpi)object2).bmtm.Center = this.cbwv.Position;
            ((mpi)object2).bmtm.Radius = 800.0f;
        }
        object = "";
        switch (this.cbws.ordinal()) {
            case 4: {
                object = this.cbuw + cbuu;
                this.cbws = SFLevelConverter$States.WAITING_LEVEL_CREATION_NORMAL;
                break;
            }
            case 3: {
                object = cbus + this.cbuw + "_empty.lvl";
                this.cbws = SFLevelConverter$States.WAITING_LEVEL_CREATION_EMPTY;
                break;
            }
            case 2: {
                object = cbup + this.cbuw + "_full.lvl";
                this.cbws = SFLevelConverter$States.WAITING_LEVEL_CREATION_AI;
                break;
            }
            default: {
                this.cbws = SFLevelConverter$States.IDLE;
                return;
            }
        }
        ((mpi)object2).bmtj = object;
        this.MessageDelegator.aaa((mpu)object2);
    }

    private void eab() {
        this.aaa(this.cbvf, SFLevelObject$Types.NPC_CITY, "dynamic_objects_npc_cities.xml", this.cbwf);
        this.aaa(this.cbvd, SFLevelObject$Types.BINDSTONE, "dynamic_objects_bindstones.xml", this.cbwe);
        this.aaa(this.cbvh, SFLevelObject$Types.SPECIAL_EFFECT, "dynamic_objects_effects.xml", this.cbwg);
        this.aaa(this.cbvj, SFLevelObject$Types.GAMBLING, "dynamic_objects_gambling.xml", this.cbwi);
        this.aaa(this.cbvl, SFLevelObject$Types.GUARD_TOWER, "dynamic_objects_guardtowers.xml", this.cbwj);
        this.aaa(this.cbvn, SFLevelObject$Types.PORTAL, "dynamic_objects_portals.xml", this.cbwk);
        this.aaa(this.cbvp, SFLevelObject$Types.SPAWN_POINT, "dynamic_objects_spawnpoints.xml", this.cbwl);
        this.aaa(this.cbvr, SFLevelObject$Types.INTERACTION, "dynamic_objects_vendors.xml", this.cbwm);
        this.aaa(this.cbvv, SFLevelObject$Types.SOUND_EMITTER, "dynamic_objects_sound_emitters.xml", this.cbwn);
        if (this.cbwz) {
            this.aai(this.cbxc, "map_markers.xml");
        }
        this.uhg();
        this.aab(this.cbxe, this.cbwp);
        this.MessageDelegator.aoi(this.GUID);
        boolean bl = false;
        bl = SFJNIUtils.bvkt.acj(this.cbwg);
        assert (bl);
        bl = SFJNIUtils.bvkt.acj(this.cbwm);
        assert (bl);
        bl = SFJNIUtils.bvkt.acj(this.cbwe);
        assert (bl);
        bl = SFJNIUtils.bvkt.acj(this.cbwi);
        assert (bl);
        bl = SFJNIUtils.bvkt.acj(this.cbwj);
        assert (bl);
        bl = SFJNIUtils.bvkt.acj(this.cbwf);
        assert (bl);
        bl = SFJNIUtils.bvkt.acj(this.cbwk);
        assert (bl);
        bl = SFJNIUtils.bvkt.acj(this.cbwl);
        assert (bl);
        bl = SFJNIUtils.bvkt.acj(this.cbwh);
        assert (bl);
        bl = SFJNIUtils.bvkt.acj(this.cbwo);
        assert (bl);
        bl = SFJNIUtils.bvkt.acj(this.cbwn);
        assert (bl);
        bl = SFJNIUtils.bvkt.acj(this.cbwp);
        assert (bl);
        if (!this.cbwy.isEmpty()) {
            // empty if block
        }
        this.aab("Done Level Preprocessing.", true);
        if (this.cbux || this.cbvz != null) {
            SFLevelConverter.aoi(this.cbwy.size());
        }
        this.cbwy.clear();
        this.cbwx.clear();
        this.cbwa.clear();
        this.cbwb.clear();
        this.cbwc.clear();
        this.cbvy.clear();
        this.cbve.clear();
        this.cbvg.clear();
        this.cbvi.clear();
        this.cbvk.clear();
        this.cbvm.clear();
        this.cbvo.clear();
        this.cbvq.clear();
        this.cbvs.clear();
        this.cbvw.clear();
        this.cbvu.clear();
        this.cbvd.clear();
        this.cbvf.clear();
        this.cbvh.clear();
        this.cbvj.clear();
        this.cbvl.clear();
        this.cbvn.clear();
        this.cbvp.clear();
        this.cbvr.clear();
        this.cbvv.clear();
        this.cbvt.clear();
    }

    private void aaa(SFLevelConverter$LevelTypes sFLevelConverter$LevelTypes) {
        lqo lqo2 = null;
        switch (sFLevelConverter$LevelTypes.ordinal()) {
            case 0: {
                lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/border_tiles/");
                break;
            }
            case 1: {
                lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/dungeons/");
                break;
            }
            case 2: {
                lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles/");
                break;
            }
            case 3: {
                lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/sea_tiles/");
                break;
            }
            case 4: {
                lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/testing/");
                break;
            }
            default: {
                return;
            }
        }
        if (!lqo2.exists()) {
            return;
        }
        lqo[] lqoArray = lqo2.aaa(new pyj(this));
        if (sFLevelConverter$LevelTypes != SFLevelConverter$LevelTypes.DUNGEON) {
            for (lqo lqo3 : lqoArray) {
                pyl pyl2 = new pyl(this);
                pyl2.cbxi = lqo3;
                pyl2.cbxj = sFLevelConverter$LevelTypes;
                this.cbvy.add(pyl2);
            }
        } else {
            for (lqo lqo4 : lqoArray) {
                lqo[] lqoArray2;
                for (lqo lqo5 : lqoArray2 = lqo4.aaa(new pyk(this))) {
                    pyl pyl3 = new pyl(this);
                    pyl3.cbxi = lqo5;
                    pyl3.cbxj = sFLevelConverter$LevelTypes;
                    this.cbvy.add(pyl3);
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aaa(mqj mqj2) {
        if (mqj2.rnt() != 0) {
            String string = "Error handling SFResourceLevelPreProcessResponse. ErrorCode = " + mqj2.rnt() + ", ErrorString = " + mqj2.rns();
            this.cbws = SFLevelConverter$States.IDLE;
        } else {
            this.acl(this.cbwo);
            try {
                if (this.cbvx && this.cbws != SFLevelConverter$States.WAITING_LEVEL_CREATION_AI) {
                    Object object;
                    Map map2 = null;
                    lvi lvi2 = new lvi();
                    lvi2.qoa();
                    map2 = ahe.dhd;
                    if (this.otd == null) {
                        this.otd = new cfo();
                        object = this.cbwv.Position;
                        if (this.cbuz.cbxj == SFLevelConverter$LevelTypes.DUNGEON) {
                            this.otd.osx = ((SFVector3)object).x - this.cbvc;
                            this.otd.osy = ((SFVector3)object).y - this.cbvc;
                            this.otd.osz = ((SFVector3)object).z - this.cbvc;
                            this.otd.ota = ((SFVector3)object).x + this.cbvc;
                            this.otd.otb = ((SFVector3)object).y + this.cbvc;
                            this.otd.otc = ((SFVector3)object).z + this.cbvc;
                        } else {
                            this.otd.osx = ((SFVector3)object).x - cbuv;
                            this.otd.osy = ((SFVector3)object).y - 2000.0f;
                            this.otd.osz = ((SFVector3)object).z - cbuv;
                            this.otd.ota = ((SFVector3)object).x + cbuv;
                            this.otd.otb = ((SFVector3)object).y + 2000.0f;
                            this.otd.otc = ((SFVector3)object).z + cbuv;
                        }
                    }
                    if (this.cbuz.cbxj == SFLevelConverter$LevelTypes.DUNGEON) {
                        aaa.aab(lqq.bfj(this.cbuw), map2, this.cbwt, this.otd);
                    } else {
                        object = "";
                        switch (this.cbws.ordinal()) {
                            case 7: {
                                if (!this.cbuy) break;
                                object = lqq.bfj(this.cbuz.cbxi.getName());
                                aaa.aaa((String)object, map2, this.cbwt, this.otd);
                                break;
                            }
                            case 8: {
                                object = lqq.bfj(this.cbuz.cbxi.getName());
                                aaa.aab((String)object, map2, this.cbwt, this.otd);
                                break;
                            }
                            default: {
                                assert (false);
                                break;
                            }
                        }
                    }
                }
                if (this.cbws == SFLevelConverter$States.WAITING_LEVEL_CREATION_NORMAL) {
                    this.cbws = SFLevelConverter$States.CREATE_AI_LEVELS;
                } else if (this.cbws == SFLevelConverter$States.WAITING_LEVEL_CREATION_AI) {
                    this.cbws = SFLevelConverter$States.CREATE_EMPTY_LEVELS;
                } else if (this.cbws == SFLevelConverter$States.WAITING_LEVEL_CREATION_EMPTY) {
                    this.cbws = SFLevelConverter$States.IDLE;
                }
            }
            catch (acn acn2) {
                acn2.printStackTrace();
                this.cbws = SFLevelConverter$States.IDLE;
            }
            finally {
                this.acm(this.cbwo);
            }
        }
    }

    private void acl(long l) {
        double d = System.currentTimeMillis();
        boolean bl = SFJNIUtils.bvkt.aad(l, -1);
        assert (bl);
        double d2 = System.currentTimeMillis();
    }

    private void uhe() {
        String string;
        Object object;
        this.cbvq.clear();
        this.cbvs.clear();
        this.cbvi.clear();
        this.cbve.clear();
        this.cbvg.clear();
        this.cbvk.clear();
        this.cbvm.clear();
        this.cbvo.clear();
        this.cbvw.clear();
        this.cbvu.clear();
        this.cyxa.clear();
        this.cywz = rik.wtu();
        this.cbwa.clear();
        this.cbwb.clear();
        this.cbwc.clear();
        this.cbwt = -1;
        this.cbwv = null;
        this.otd = null;
        this.cbvb = null;
        this.cbvc = 0.0f;
        this.cbww = false;
        if (this.cbuz.cbxj == SFLevelConverter$LevelTypes.DUNGEON) {
            if (!this.cbuz.cbxi.isDirectory()) {
                this.cbws = SFLevelConverter$States.IDLE;
                return;
            }
            int n = 0;
            object = this.cbuz.cbxi.getName().split("dungeon")[1];
            try {
                n = Integer.parseInt((String)object);
            }
            catch (NumberFormatException numberFormatException) {
                this.cbws = SFLevelConverter$States.IDLE;
                return;
            }
            string = lqq.bfj(this.cbuz.cbxi.qlu().getName());
            this.cbuw = string + cbur + n;
            this.cbwt = new pxh().byq(string);
            this.cbwt = this.cbwt * 10 + 2000 + n;
        } else {
            this.cbuw = lqq.bfj(this.cbuz.cbxi.getName());
        }
        Map map2 = ner.rzk();
        if (this.cbuz.cbxi.isDirectory()) {
            this.aab(this.cbuz.cbxi, map2);
        } else {
            object = new lvh();
            ((lvh)object).aaa(this.cbuz.cbxi, map2);
        }
        if (map2 == null || map2.isEmpty()) {
            this.cbws = SFLevelConverter$States.IDLE;
            return;
        }
        object = map2.keySet().iterator();
        while (object.hasNext()) {
            this.cbva = string = (String)object.next();
            for (SFObject sFObject : ((Map)map2.get(string)).values()) {
                this.aay(sFObject);
            }
        }
        rik.aac(SFDarkfallConfig.bprh, this.cbuw, this.cyxa);
        if (this.cbwt == -1) {
            this.uhf();
            return;
        }
        this.cbvp.put(this.cbwt, new ArrayList(this.cbvq));
        this.cbvr.put(this.cbwt, new ArrayList(this.cbvs));
        this.cbvh.put(this.cbwt, new ArrayList(this.cbvi));
        this.cbvd.put(this.cbwt, new ArrayList(this.cbve));
        this.cbvf.put(this.cbwt, new ArrayList(this.cbvg));
        this.cbvj.put(this.cbwt, new ArrayList(this.cbvk));
        this.cbvl.put(this.cbwt, new ArrayList(this.cbvm));
        this.cbvn.put(this.cbwt, new ArrayList(this.cbvo));
        this.cbvv.put(this.cbwt, new ArrayList(this.cbvw));
        this.cbvt.put(this.cbwt, new ArrayList(this.cbvu));
        this.cbxc.put(this.cbwt, new ArrayList(this.cbxb));
        if (!this.cbwq) {
            this.cbws = SFLevelConverter$States.IDLE;
            return;
        }
        if (this.cbuz.cbxj == SFLevelConverter$LevelTypes.DUNGEON && (this.cbvb == null || this.cbvc == 0.0f)) {
            object = "Dungeon [" + this.cbuz.cbxi.getName() + "] does not have a shape object!";
            this.bys((String)object);
            this.cbws = SFLevelConverter$States.IDLE;
            return;
        }
        if (this.cbwc.isEmpty() && this.cbwa.isEmpty() && this.cbwb.isEmpty()) {
            object = "Could not convert Level [" + this.cbuz.cbxi.getName() + "]. No meshes!";
            this.bys((String)object);
            this.cbws = SFLevelConverter$States.IDLE;
            this.cbwy.add(object);
            return;
        }
        if (this.cbwa.size() == this.cbwc.size()) {
            this.cbww = true;
        }
        this.cbws = SFLevelConverter$States.CREATE_NORMAL_LEVEL;
    }

    private String aaz(SFObject sFObject) {
        dwq dwq2 = (dwq)sFObject;
        cfw cfw2 = new cfw();
        cfw2.aev(dwq2.dxa());
        cfw2.setPosition(dwq2.getPosition());
        cfw2.setRadius(dwq2.dxb());
        this.cbvg.add(cfw2);
        ngs ngs2 = new ngs();
        ngs2.eer = dwq2.getGUID();
        ngs2.Position = new SFVector3(dwq2.getPosition());
        ngs2.Rotation = new nir();
        ngs2.btgo = false;
        ngs2.XMLFileName = null;
        ngs2.ObjectType = 1;
        return null;
    }

    private String aba(SFObject sFObject) {
        dwl dwl2 = (dwl)sFObject;
        cfs cfs2 = new cfs();
        cfs2.setName(dwl2.getBindstoneName());
        String string = this.cbwd.aay(new lqo(SFDarkfallConfig.bprh + "xml/" + dwl2.getObjectDescriptionFilename()));
        assert (string != null);
        cfs2.setResourceName(string);
        cfs2.setPosition(dwl2.getPosition());
        cfs2.setRotation(dwl2.getRotation().shq());
        this.cbve.add(cfs2);
        ngs ngs2 = new ngs();
        ngs2.eer = dwl2.getGUID();
        ngs2.Position = new SFVector3(dwl2.getPosition());
        ngs2.Rotation = dwl2.getRotation();
        ngs2.btgo = false;
        ngs2.XMLFileName = dwl2.getObjectDescriptionFilename();
        ngs2.ObjectType = 1;
        this.cbwa.add(ngs2);
        return null;
    }

    private String abb(SFObject sFObject) {
        SFGUID sFGUID;
        dwy dwy2 = (dwy)sFObject;
        ngs ngs2 = new ngs();
        ngs2.eer = sFGUID = sFObject.getGUID();
        ngs2.Position = new SFVector3(dwy2.getPosition());
        ngs2.Rotation = dwy2.getRotation();
        ngs2.btgo = false;
        ngs2.XMLFileName = dwy2.kaf();
        ngs2.ObjectType = 1;
        this.cbwc.add(ngs2);
        this.cbwa.add(ngs2);
        return null;
    }

    private String abc(SFObject sFObject) {
        Object object;
        dwo dwo2 = (dwo)sFObject;
        String string = dwo2.jyh();
        if (!dwo2.jyi()) {
            object = dwo2.getPosition();
            dwo2 = dwo.asi(string);
            if (dwo2 == null) {
                return "Global event could not be loaded from template file name " + string + " Global event will NOT BE EXPORTED!!!";
            }
            dwo2.jyj().setPosition((SFVector3)object);
        }
        object = dwo2.jyj();
        this.cbvu.add(object);
        return null;
    }

    private String aac(dwu dwu2) {
        cfy cfy2 = dwu2.jzf();
        cfy2.setPosition(dwu2.getPosition());
        cfy2.aaf(dwu2.getRotation());
        this.cbvw.add(cfy2);
        return null;
    }

    private String abd(SFObject sFObject) {
        dwn dwn2 = (dwn)sFObject;
        cft cft2 = new cft();
        String string = this.cbwd.aay(new lqo(SFDarkfallConfig.bprh + "xml/" + dwn2.getObjectDescriptionFilename()));
        assert (string != null);
        cft2.ResourceName = string;
        cft2.Position = dwn2.getPosition();
        cft2.Rotation = dwn2.getRotation().shq();
        this.cbvk.add(cft2);
        return null;
    }

    private String abe(SFObject sFObject) {
        dwp dwp2 = (dwp)sFObject;
        cfu cfu2 = new cfu();
        String string = this.cbwd.aay(new lqo(SFDarkfallConfig.bprh + "xml/" + dwp2.getObjectDescriptionFilename()));
        assert (string != null);
        cfu2.setResourceName(string);
        cfu2.setPosition(dwp2.getPosition());
        cfu2.setRotation(dwp2.getRotation().shq());
        this.cbvm.add(cfu2);
        return null;
    }

    private String abf(SFObject sFObject) {
        Object object;
        boolean bl = false;
        boolean bl2 = true;
        duw duw2 = (duw)sFObject;
        if (sFObject.getObjectType() == 24) {
            this.byt(sFObject.getObjectDescriptionFilename());
            duw2.setObjectDescriptionFilename(duw2.getObjectDescriptionFilename().toLowerCase().replace("_edit.xml", ".xml"));
            duw2.aai(this.cbwu);
            this.cbwt = duw2.getGUID().getObjectSpaceGUID();
            if (this.cbuz.cbxj == SFLevelConverter$LevelTypes.DUNGEON) assert (false) : "Dungeons do not have Terrain objects!";
            bl2 = false;
        } else {
            object = sFObject.getObjectDescriptionFilename().toLowerCase();
            boolean bl3 = lqq.bfk((String)object);
            if (bl3) {
                this.cbwt = duw2.getGUID().getObjectSpaceGUID();
                if (this.cbwt == -1) {
                    return "Found TileMesh -> " + sFObject.getObjectDescriptionFilename() + ". ResourceType must be wrong, since no TileGUID is defined!";
                }
                sFObject.setObjectType(24);
                duw2.aai(this.cbwu);
                if (this.cbuz.cbxj == SFLevelConverter$LevelTypes.DUNGEON) assert (false) : "Dungeons do not have Terrain objects!";
                bl2 = false;
            }
            if (((String)object).contains("all_clanstone_pedestal001")) {
                duw2.aai(SFResourceConstants.urx);
            } else if (((String)object).contains("all_clanstone_uber_pedestal001")) {
                duw2.aai(SFResourceConstants.ury);
            } else if (((String)object).contains("all_clanstone_uber_pedestal002")) {
                duw2.aai(SFResourceConstants.urz);
            } else if (((String)object).contains("clan_cities")) {
                duw2.aai(SFResourceConstants.uxx);
                bl = true;
            } else if (((String)object).contains("player_housing")) {
                duw2.aai(SFResourceConstants.vdh);
                bl = true;
            } else if (((String)object).contains("sea_fortress")) {
                if (((String)object).contains("_marker")) {
                    return null;
                }
                duw2.aai(SFResourceConstants.vgc);
                if (((String)object).contains("_base")) {
                    bl = true;
                }
            } else if (((String)object).contains("trading_route_base")) {
                if (((String)object).contains("_to")) {
                    return null;
                }
                duw2.aai(SFResourceConstants.vgh);
                bl = true;
            } else if (duw2.getResourceType() == 0) {
                duw2.aai(SFResourceConstants.ulj);
            }
            if (this.cbxa.containsKey(object)) {
                int n = (Integer)this.cbxa.get(object);
                String string = SFResourceConstants.brt(n);
                SFLevelMapMarker sFLevelMapMarker = new SFLevelMapMarker();
                sFLevelMapMarker.setPosition(duw2.getPosition());
                sFLevelMapMarker.setResourceName(string);
                sFLevelMapMarker.setGUID(duw2.getGUID());
                this.cbxb.add(sFLevelMapMarker);
            }
        }
        ngs ngs2 = new ngs();
        ngs2.eer = object = sFObject.getGUID();
        ngs2.Position = new SFVector3(duw2.getPosition());
        ngs2.Rotation = duw2.getRotation();
        ngs2.btgo = duw2.getResourceType() == this.cbwu;
        ngs2.XMLFileName = duw2.getObjectDescriptionFilename();
        ngs2.ObjectType = duw2.getResourceType();
        if (ngs2.Rotation != null && ngs2.Position != null && ngs2.eer != null && ngs2.XMLFileName != null && !ngs2.XMLFileName.equals("")) {
            if (!bl2) {
                this.cbwb.add(ngs2);
            }
            if (!bl) {
                this.cbwc.add(ngs2);
            }
        } else {
            return "Something wrong with ObjectRep for: " + duw2.getObjectDescriptionFilename() + ", GUID: " + String.valueOf(duw2.getGUID());
        }
        this.cbwa.add(ngs2);
        return null;
    }

    private String abg(SFObject sFObject) {
        List list = ((bps)sFObject).esm();
        if (list.isEmpty()) {
            return "Empty Collection " + String.valueOf(sFObject);
        }
        for (SFObject sFObject2 : list) {
            SFVector3 sFVector3 = ((bps)sFObject).getPosition();
            nir nir2 = ((bps)sFObject).getRotation();
            if (sFObject2 instanceof bbj) {
                bbj bbj2 = (bbj)((Object)sFObject2);
                SFVector3 sFVector32 = bbj2.getPosition();
                nir nir3 = bbj2.getRotation();
                SFVector3 sFVector33 = new SFVector3();
                nir nir4 = new nir();
                bps.aaa(sFVector32, nir3, sFVector3, nir2, sFVector33, nir4);
                bbj2.setPosition(sFVector33);
                bbj2.setRotation(nir4);
                String string = ((SFObject)((Object)bbj2)).getObjectDescriptionFilename();
                if (string != null && this.cywz.contains(rik.ckb(string))) {
                    rim rim2 = new rim();
                    rim2.Tile = this.cbuw;
                    rim2.cmzx = string.replace('\\', '/');
                    rim2.Position = new SFVector3(sFVector33);
                    rim2.Rotation = new nir(nir4);
                    rim2.cmzy = new SFVector3(sFVector3);
                    this.cyxa.add(rim2);
                    continue;
                }
                this.aay((SFObject)((Object)bbj2));
                continue;
            }
            this.aay(sFObject2);
        }
        return null;
    }

    private String abh(SFObject sFObject) {
        dwr dwr2 = (dwr)sFObject;
        cfx cfx2 = new cfx();
        String string = this.cbwd.aay(new lqo(SFDarkfallConfig.bprh + "xml/" + dwr2.getObjectDescriptionFilename()));
        assert (string != null);
        cfx2.ResourceName = string;
        cfx2.Position = dwr2.getPosition();
        cfx2.Rotation = dwr2.getRotation().shq();
        cfx2.DisplayName = dwr2.getDisplayName();
        cfx2.oup = dwr2.jyn();
        cfx2.ouo = dwr2.hlp();
        List list = dwr2.dgj();
        SFVector3[] sFVector3Array = new SFVector3[list.size()];
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            dwz dwz2 = (dwz)list.get(i);
            sFVector3Array[i] = dwz2.getPosition();
        }
        cfx2.oun = sFVector3Array;
        this.cbvo.add(cfx2);
        ngs ngs2 = new ngs();
        ngs2.eer = dwr2.getGUID();
        ngs2.Position = new SFVector3(dwr2.getPosition());
        ngs2.Rotation = dwr2.getRotation();
        ngs2.btgo = false;
        ngs2.XMLFileName = dwr2.getObjectDescriptionFilename();
        ngs2.ObjectType = 1;
        this.cbwa.add(ngs2);
        return null;
    }

    private String abi(SFObject sFObject) {
        dwv dwv2 = (dwv)sFObject;
        cfz cfz2 = new cfz();
        cfz2.setGUID(dwv2.getGUID());
        cfz2.amd(dwv2.jzk());
        cfz2.setPosition(dwv2.getPosition());
        this.cbvq.add(cfz2);
        return null;
    }

    private String abj(SFObject sFObject) {
        dww dww2 = (dww)sFObject;
        cga cga2 = new cga();
        cga2.bdh(dww2.jzp());
        cga2.adl(dww2.jzq());
        cga2.adm(dww2.getPosition());
        this.cbvi.add(cga2);
        return null;
    }

    private String abk(SFObject sFObject) {
        this.cbvb = ((SFSphereShapeRepresentationObject)sFObject).getPosition();
        this.cbvc = ((SFSphereShapeRepresentationObject)sFObject).getRadius();
        return null;
    }

    private String abl(SFObject sFObject) {
        Object object;
        ccb ccb2 = (ccb)sFObject;
        if (this.cbwx.containsKey(ccb2.getObjectDescriptionFilename())) {
            object = (String)this.cbwx.get(ccb2.getObjectDescriptionFilename());
            if (!this.cbva.startsWith("testing") && !((String)object).startsWith("testing")) {
                return "Vendor [" + ccb2.getObjectDescriptionFilename() + "] already registered on Tile [" + (String)object + "] in DynamicObjects file. This tile: " + this.cbva;
            }
        }
        object = new cfv();
        ((cfv)object).setGUID(ccb2.getGUID());
        ((cfv)object).amd(ccb2.getObjectDescriptionFilename());
        ((cfv)object).setPosition(ccb2.fkb());
        ((cfv)object).setRotation(ccb2.fkc().shq());
        this.cbwx.put(ccb2.getObjectDescriptionFilename(), this.cbva);
        this.cbvs.add(object);
        return null;
    }

    private void bys(String string) {
        this.aab(string, false);
    }

    private void aab(String string, boolean bl) {
        hhc hhc2 = (hhc)this.MessageDelegator.aap(4098, this.GUID, net.bowf);
        hhc2.ayd(string);
        hhc2.ctw(0);
        hhc2.aye("LevelConverter");
        hhc2.bak(bl);
        this.MessageDelegator.abd(hhc2);
    }

    private void uhf() {
        String string = "No tile-object defined. Probably the Tile in the TileOS doesn have the ResourceType = 24.";
        hhc hhc2 = (hhc)this.MessageDelegator.aap(4098, net.boyu, net.bowf);
        hhc2.bak(false);
        hhc2.ayd("No tile-object defined. Probably the Tile in the TileOS doesn have the ResourceType = 24.");
        hhc2.aye("Error creating Level SFFile");
        this.MessageDelegator.abd(hhc2);
    }

    private void acm(long l) {
        boolean bl = SFJNIUtils.bvkt.ack(l);
        assert (bl);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aai(Map map2, String string) {
        String string2 = "xml-files/gamelogicinfo/" + string;
        luk luk2 = new luk();
        Map map3 = ner.rzk();
        try {
            map3.putAll(luk2.bif(string2));
        }
        catch (acn acn2) {
            acn2.printStackTrace();
        }
        finally {
            map3.putAll(map2);
            Object object = map3.entrySet().iterator();
            while (object.hasNext()) {
                Map.Entry entry = object.next();
                List list = (List)entry.getValue();
                if (list != null && !list.isEmpty()) continue;
                object.remove();
            }
            object = new lvy();
            ((lvy)object).abb(map3);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aaa(Map map2, SFLevelObject$Types sFLevelObject$Types, String string, long l) {
        this.acl(l);
        String string2 = "xml-files/zones/" + string;
        ltw ltw2 = new ltw();
        Map map3 = ner.rzk();
        try {
            map3.putAll(ltw2.bht(string2));
        }
        catch (acn acn2) {
            acn2.printStackTrace();
        }
        finally {
            map3.putAll(map2);
            Object object = map3.entrySet().iterator();
            while (object.hasNext()) {
                Map.Entry entry = object.next();
                List list = (List)entry.getValue();
                if (list != null && !list.isEmpty()) continue;
                object.remove();
            }
            object = new lvt();
            ((lvt)object).aaa(map3, sFLevelObject$Types);
            this.acm(l);
        }
    }

    private static void aoi(int n) {
        System.out.flush();
        System.err.flush();
        if (System.getProperty("os.name", "").toLowerCase().startsWith("windows")) {
            try {
                Thread.sleep(300L);
                String string = Long.toString(ProcessHandle.current().pid());
                new ProcessBuilder("taskkill", "/F", "/PID", string).start();
                Thread.sleep(10000L);
            }
            catch (Exception exception) {
                nhv.aav(5, "SFLevelConverter", "exitWithoutTeardown() : " + String.valueOf(exception));
            }
        }
        System.exit(n);
    }

    private void aab(List list, long l) {
        this.acl(l);
        String string = SFDarkfallConfig.bprh + "worldbuilder/processed_terrain_tiles.txt";
        Object object = "";
        try {
            object = lqq.bez(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
        for (String string2 : list) {
            object = (String)object + string2 + ";";
        }
        lqo lqo2 = new lqo(string);
        lqq.aab(lqo2, (String)object);
        this.acm(l);
    }

    private boolean agw(List list) {
        String string = SFDarkfallConfig.bprh + "worldbuilder/processed_terrain_tiles.txt";
        String string2 = "";
        try {
            string2 = lqq.bez(string);
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getName(), "readProcessedTerrainTiles() :failed to read processed terrain tiles worldbuilder/tiles.txt file does not exist? ");
            return false;
        }
        String[] stringArray = string2.split(";");
        for (int i = 0; i < stringArray.length; ++i) {
            list.add(stringArray[i]);
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void uhg() {
        block7: {
            Object object;
            Object object2;
            this.acl(this.cbwh);
            String string = "xml-files/server/globalevents/globalevents.xml";
            Map map2 = ner.rzk();
            try {
                object2 = lqq.bex("xml-files/server/globalevents/globalevents.xml");
                object = bsq.ajk(false);
                map2.putAll((Map)((XStream)object).fromXML((String)object2));
                map2.putAll(this.cbvt);
                object2 = map2.entrySet().iterator();
            }
            catch (Exception exception) {
                nhv.aav(5, this.getClass().getName(), "writeGlobalEvents() : loading of xml-files/server/globalevents/globalevents.xml failed");
                break block7;
            }
            finally {
                map2.putAll(this.cbvt);
                Object object3 = map2.entrySet().iterator();
                while (object3.hasNext()) {
                    Map.Entry entry = object3.next();
                    List list = (List)entry.getValue();
                    if (list != null && !list.isEmpty()) continue;
                    object3.remove();
                }
                object3 = bsq.ajk(true);
                lqq.aab(new lqo(SFDarkfallConfig.bprh + "xml-files/server/globalevents/globalevents.xml"), ((XStream)object3).toXML(map2));
                this.acm(this.cbwh);
            }
            while (object2.hasNext()) {
                object = (Map.Entry)object2.next();
                List list = (List)object.getValue();
                if (list != null && !list.isEmpty()) continue;
                object2.remove();
            }
            object2 = bsq.ajk(true);
            lqq.aab(new lqo(SFDarkfallConfig.bprh + "xml-files/server/globalevents/globalevents.xml"), ((XStream)object2).toXML(map2));
            this.acm(this.cbwh);
        }
    }

    private void tpd() {
        String[] stringArray2;
        ArrayList arrayList = ner.rzj();
        if (!this.agw(arrayList)) {
            nhv.aav(5, this.getClass().getName(), "stitchNormals() :failed to read processed_terrain_tiles.txt");
            System.exit(0);
            return;
        }
        Object object = "";
        for (String[] stringArray2 : arrayList) {
            object = (String)object + (String)stringArray2 + ",";
        }
        nhv.aav(2, this.getClass().getName(), "stitchNormals() , stitching normals for modified tiles : " + (String)object);
        mor mor2 = (mor)this.MessageDelegator.aae(4111);
        stringArray2 = new String[arrayList.size()];
        stringArray2 = arrayList.toArray(stringArray2);
        mor2.abt(stringArray2);
        mor2.blu(this.GUID);
        this.MessageDelegator.aaa(mor2);
    }

    private void byt(String object) {
        Object object2;
        object = "xml/" + (String)object;
        lul lul2 = new lul();
        Document document = null;
        try {
            document = lrq.bfw((String)object);
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getName(), "processTerrain() : failed to load document " + (String)object);
            return;
        }
        String string = lul2.aal(document);
        if (!string.toLowerCase().endsWith("_edit.sftm")) {
            nhv.aav(5, this.getClass().getName(), "processTerrain() : not an editable terrain format.can not perform conversion...");
            return;
        }
        String string2 = string;
        int n = string2.lastIndexOf("_edit.sftm");
        if (n != -1) {
            string2 = string2.substring(0, n);
        }
        String string3 = SFDarkfallConfig.bprh + "mesh/" + string;
        String string4 = SFDarkfallConfig.bprh + "mesh/" + string2 + ".ter";
        boolean bl = false;
        File file = new File(string4);
        if (!file.exists()) {
            bl = true;
        } else {
            object2 = new File(string3);
            if (((File)object2).lastModified() > file.lastModified()) {
                bl = true;
            }
        }
        if (!bl) {
            return;
        }
        this.cbxe.add(string2);
        object2 = (mok)this.MessageDelegator.aae(4110);
        ((mfr)object2).blu(this.GUID);
        ((mfr)object2).avf(false);
        ((mfr)object2).bjk(false);
        ((mok)object2).bme(SFDarkfallConfig.bprh + "mesh/" + string);
        ((mok)object2).bmh(SFDarkfallConfig.bprh + "xml/terrain/");
        ((mok)object2).bmi(SFDarkfallConfig.bprh + "worldbuilder/templates/terrain_template.xml");
        ((mok)object2).bmj(string2);
        this.MessageDelegator.aaa((mfr)object2);
        String string5 = SFDarkfallConfig.bprh + "worldbuilder/vegetation/vegetation.xml";
        String string6 = SFDarkfallConfig.bprh + "veg/";
        mof mof2 = (mof)this.MessageDelegator.aae(4108);
        mof2.blu(this.GUID);
        mof2.ahm(this.GUID);
        mof2.bmg(string5);
        mof2.bmf(string6 + string2 + ".sfv");
        mof2.bme(SFDarkfallConfig.bprh + "mesh/" + string2 + ".ter");
        this.cbxd.put(mof2.getGUID(), SFDarkfallConfig.bprh + "xml/terrain/" + string2 + ".xml");
        this.MessageDelegator.aaa(mof2);
    }

    void byu(String string) {
        mpg mpg2 = (mpg)this.MessageDelegator.aag(22);
        mpg2.blu(this.GUID);
        mpg2.bmsz = mpg2.bmsy = string;
        mpg2.bmsx = 1;
        mpg2.bmtc = false;
        mpg2.bmta = true;
        if (pym.cbxl == null) {
            pym.uhl();
        }
        mpg2.bmtb = pym.cbxl;
        mpg2.Scale = 1.0f;
        this.MessageDelegator.aaa(mpg2);
    }

    public boolean uhh() {
        return this.cbwr;
    }

    public void bst(boolean bl) {
        this.cbwr = bl;
    }

    public Set uhi() {
        return this.cbvz;
    }
}

