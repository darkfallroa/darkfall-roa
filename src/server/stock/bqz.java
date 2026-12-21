// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import org.w3c.dom.Document;
import spenefett.gamelogic.framework.object.level.SFLevelObject$Types;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.util.jni.SFJNIUtils;
import spenefett.worldbuilder.managers.SFLevelConverter$LevelTypes;
import spenefett.worldbuilder.managers.SFLevelConverter$States;

public class bqz
extends esw
implements lct {
    public static final String cLN = "full/";
    public static final String cLO = "_full";
    public static final String cLP = "_dungeon";
    public static final String cLQ = "empty/";
    public static final String cLR = "_empty";
    public static final String cLS = ".lvl";
    private static final float cLT = hip.idN.x / 2.0f;
    private String cLU;
    private boolean cLV = false;
    private boolean cLW;
    private fas cLX;
    private String cLY;
    private SFVector3 cLZ;
    private float cMa;
    private final Map cMb = kvs.cgz();
    private final List cMc = kvs.cgy();
    private final Map cMd = kvs.cgz();
    private final List cMe = kvs.cgy();
    private final Map cMf = kvs.cgz();
    private final List cMg = kvs.cgy();
    private final Map cMh = kvs.cgz();
    private final List cMi = kvs.cgy();
    private final Map cMj = kvs.cgz();
    private final List cMk = kvs.cgy();
    private final Map cMl = kvs.cgz();
    private final List cMm = kvs.cgy();
    private final Map cMn = kvs.cgz();
    private final List cMo = kvs.cgy();
    private final Map cMp = kvs.cgz();
    private final List cMq = kvs.cgy();
    private boolean cMr = true;
    private boolean vJ = true;
    private jra cMs;
    private final TreeSet cMt = kvs.cgK();
    private Set cMu = null;
    private final List cMv = kvs.cgy();
    private final List cMw = kvs.cgy();
    private final List cMx = kvs.cgy();
    private final rq nb = new rq();
    private int cMy;
    private int cMz;
    private int cMA;
    private int cMB;
    private int cMC;
    private int cMD;
    private int cME;
    private int cMF;
    private int cMG;
    private int cMH;
    private boolean cMI = true;
    private boolean cMJ = false;
    private double StartTime = 0.0;
    private SFLevelConverter$States cMK = SFLevelConverter$States.IDLE;
    private int cML = -1;
    private final int cMM = lft.laq;
    private htc cMN;
    private boolean cMO;
    private final Map cMP = kvs.cgz();
    List cMQ = kvs.cgy();
    private final Map cMR = kvs.cgz();
    private final List cMS = kvs.cgy();

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vJ) {
            this.StartTime = sFGameTime.TotalTime;
            this.vJ = false;
        }
        switch (this.cMK) {
            case IDLE: {
                if (this.cMt.isEmpty()) {
                    this.cMK = SFLevelConverter$States.ALL_DONE;
                    this.Vn();
                    return;
                }
                this.cLX = (fas)this.cMt.pollFirst();
                this.cMK = SFLevelConverter$States.CONVERTING_LEVEL;
                this.Vo();
                break;
            }
            case CONVERTING_LEVEL: {
                break;
            }
            case CREATE_NORMAL_LEVEL: {
                this.N(this.cMx);
                break;
            }
            case CREATE_AI_LEVELS: {
                if (!this.cMO) {
                    this.N(this.cMv);
                    break;
                }
                this.cMK = SFLevelConverter$States.CREATE_EMPTY_LEVELS;
                break;
            }
            case CREATE_EMPTY_LEVELS: {
                if (this.cLX.fTR != SFLevelConverter$LevelTypes.DUNGEON) {
                    this.N(this.cMw);
                    break;
                }
                this.cMK = SFLevelConverter$States.IDLE;
                break;
            }
            case WAITING_LEVEL_CREATION_AI: 
            case WAITING_LEVEL_CREATION_EMPTY: 
            case WAITING_LEVEL_CREATION_NORMAL: {
                break;
            }
        }
    }

    public void a(jtz jtz2, Map map2) {
        if (!jtz2.exists() || !jtz2.isDirectory()) {
            return;
        }
        ArrayList arrayList = kvs.cgy();
        jtz[] jtzArray = jtz2.a(new fyp("xml"));
        String string = (hip.igT + "xml-files/objectspace/").replace('/', '\\');
        for (jtz object : jtzArray) {
            if (object.isDirectory()) continue;
            String string2 = object.getAbsolutePath();
            assert (string2.startsWith(string));
            string2 = string2.substring(string.length());
            arrayList.add(string2);
        }
        ktd ktd2 = new ktd();
        if (arrayList != null && !arrayList.isEmpty()) {
            for (String string3 : arrayList) {
                Map map3 = ktd2.h(jtz2, string3);
                map2.put(string3, map3);
            }
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.Vs()) {
            this.Vr();
            String string = hip.igT + "worldbuilder/processed_terrain_tiles.txt";
            jtz jtz2 = new jtz(string);
            jtz2.delete();
            this.cMK = SFLevelConverter$States.ALL_DONE;
            return;
        }
        this.cMz = SFJNIUtils.lsb.globalMutexOpen("Effects");
        assert (this.cMz != 0);
        this.cME = SFJNIUtils.lsb.globalMutexOpen("Vendors");
        assert (this.cME != 0);
        this.cMy = SFJNIUtils.lsb.globalMutexOpen("Bindstones");
        assert (this.cMy != 0);
        this.cMB = SFJNIUtils.lsb.globalMutexOpen("GuardTowers");
        assert (this.cMB != 0);
        this.cMC = SFJNIUtils.lsb.globalMutexOpen("Portals");
        assert (this.cMC != 0);
        this.cMD = SFJNIUtils.lsb.globalMutexOpen("Spawnpoints");
        assert (this.cMD != 0);
        this.cMA = SFJNIUtils.lsb.globalMutexOpen("GlobalEvents");
        assert (this.cMA != 0);
        this.cMG = SFJNIUtils.lsb.globalMutexOpen("Zones");
        assert (this.cMG != 0);
        this.cMF = SFJNIUtils.lsb.globalMutexOpen("SoundEmitters");
        assert (this.cMF != 0);
        this.cMH = SFJNIUtils.lsb.globalMutexOpen("ProcessedTerrainTiles");
        assert (this.cMH != 0);
        if (this.cLV) {
            this.Vl();
            act.agE = 0L;
        } else if (this.cMu != null) {
            this.Vm();
            act.agE = 0L;
        }
        assert (this.GUID != null);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 6656) {
            if (this.Vs()) {
                System.exit(0);
                return;
            }
            String string = (String)this.cMR.get(sFResponseBase.gJ());
            if (string == null) {
                dkh.c(5, this.getClass().getName(), "receiveResponse() : no vegetation request found for request with guid " + sFResponseBase.gJ());
                return;
            }
            this.cMR.remove(sFResponseBase.gJ());
            this.eo(string);
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.aFn()) {
            case 7: {
                this.a((jmj)sFResourceResponseBase);
            }
        }
    }

    public void du(boolean bl2) {
        this.cLV = bl2;
    }

    public void dv(boolean bl2) {
        this.cLW = bl2;
    }

    public void dw(boolean bl2) {
        this.cMr = bl2;
    }

    public void a(List list, boolean bl2) {
        for (jtz jtz2 : list) {
            fas fas2 = new fas(this);
            fas2.fTQ = jtz2;
            if (bl2) {
                fas2.fTR = SFLevelConverter$LevelTypes.DUNGEON;
            }
            this.cMt.add(fas2);
        }
    }

    public void j(Set set) {
        this.cMu = set;
    }

    public void dx(boolean bl2) {
        this.cMI = bl2;
    }

    private void Vl() {
        if (act.ahr) {
            this.a(SFLevelConverter$LevelTypes.BORDER);
            return;
        }
        if (act.ahq) {
            this.a(SFLevelConverter$LevelTypes.TESTING);
            return;
        }
        this.a(SFLevelConverter$LevelTypes.BORDER);
        this.a(SFLevelConverter$LevelTypes.TESTING);
        this.a(SFLevelConverter$LevelTypes.DUNGEON);
        this.a(SFLevelConverter$LevelTypes.LAND);
        this.a(SFLevelConverter$LevelTypes.SEA);
    }

    private void Vm() {
        this.a(SFLevelConverter$LevelTypes.BORDER);
        this.a(SFLevelConverter$LevelTypes.DUNGEON);
        this.a(SFLevelConverter$LevelTypes.LAND);
        this.a(SFLevelConverter$LevelTypes.SEA);
        this.a(SFLevelConverter$LevelTypes.TESTING);
    }

    private void i(kof kof2) {
        String string = null;
        switch (kof2.getObjectType()) {
            case 5: 
            case 24: {
                string = this.n(kof2);
                break;
            }
            case 46: {
                string = this.r(kof2);
                break;
            }
            case 23: {
                string = this.k(kof2);
                break;
            }
            case 53: {
                string = this.q(kof2);
                break;
            }
            case 94: {
                string = this.j(kof2);
                break;
            }
            case 120: {
                string = this.m(kof2);
                break;
            }
            case 121: {
                string = this.p(kof2);
                break;
            }
            case 29: 
            case 38: {
                string = this.o(kof2);
                break;
            }
            case 106: {
                string = this.s(kof2);
                break;
            }
            case 140: {
                string = this.l(kof2);
                break;
            }
            case 144: {
                string = this.a((ibx)kof2);
                break;
            }
            case 13: 
            case 37: {
                break;
            }
            default: {
                string = kof2 instanceof inn ? this.t(kof2) : "Unknown Object -> " + kof2;
            }
        }
        if (string != null) {
            this.cMQ.add(string + " in " + this.cLX.toString() + " file " + this.cLY);
        }
    }

    private void N(List list) {
        Object object;
        Object object2;
        if (this.cMN == null) {
            int n2 = 100;
            object2 = new SFVector3();
            for (htc htc2 : list) {
                SFGUID sFGUID;
                if (htc2.ObjectType == this.cMM && !htc2.XMLFileName.contains("water_level_textured")) {
                    htc2.bT = sFGUID = new SFGUID(0, this.cML, 1);
                    this.cMN = htc2;
                } else {
                    sFGUID = new SFGUID(0, this.cML, n2);
                    ++n2;
                    htc2.bT = sFGUID;
                }
                if (this.cLX.fTR != SFLevelConverter$LevelTypes.DUNGEON) continue;
                float f2 = Math.abs(((SFVector3)object2).distanceLength(this.cLZ));
                float f3 = Math.abs(htc2.Position.distanceLength(this.cLZ));
                if (!(f3 < f2)) continue;
                object2 = htc2.Position;
                this.cMN = htc2;
            }
            if (this.cMN == null) {
                object = "Could not convert Level [" + this.cLX.fTQ.getName() + "]. No Tile Representation object!";
                this.em((String)object);
                this.cMQ.add(object);
                this.cMK = SFLevelConverter$States.IDLE;
                return;
            }
        }
        if (this.cLX.fTR == SFLevelConverter$LevelTypes.DUNGEON) {
            this.cMN.ObjectType = this.cMM;
            this.cMN.iyZ = true;
        }
        htc[] htcArray = list.toArray(new htc[list.size()]);
        if (this.cMK == SFLevelConverter$States.CREATE_EMPTY_LEVELS) {
            htcArray = new htc[]{this.cMN};
        }
        object2 = (cfb)this.MessageDelegator.eh(15);
        ((egv)object2).i(this.GUID);
        ((cfb)object2).dBZ = 1;
        ((cfb)object2).dCa = htcArray;
        ((cfb)object2).cMM = this.cMM;
        if (this.cLX.fTR == SFLevelConverter$LevelTypes.DUNGEON) {
            ((cfb)object2).dCd = new fhy();
            ((cfb)object2).dCd.Center = this.cLZ;
            ((cfb)object2).dCd.Radius = 1500.0f;
        } else {
            ((cfb)object2).dCd = new fhy();
            ((cfb)object2).dCd.Center = this.cMN.Position;
            ((cfb)object2).dCd.Radius = 800.0f;
        }
        object = "";
        switch (this.cMK) {
            case CREATE_NORMAL_LEVEL: {
                object = this.cLU + cLS;
                this.cMK = SFLevelConverter$States.WAITING_LEVEL_CREATION_NORMAL;
                break;
            }
            case CREATE_EMPTY_LEVELS: {
                object = cLQ + this.cLU + cLR + cLS;
                this.cMK = SFLevelConverter$States.WAITING_LEVEL_CREATION_EMPTY;
                break;
            }
            case CREATE_AI_LEVELS: {
                object = cLN + this.cLU + cLO + cLS;
                this.cMK = SFLevelConverter$States.WAITING_LEVEL_CREATION_AI;
                break;
            }
            default: {
                this.cMK = SFLevelConverter$States.IDLE;
                return;
            }
        }
        ((cfb)object2).dCb = object;
        this.MessageDelegator.a((egv)object2);
    }

    private void Vn() {
        this.a(this.cMb, SFLevelObject$Types.BINDSTONE, "dynamic_objects_bindstones.xml", this.cMy);
        this.a(this.cMd, SFLevelObject$Types.SPECIAL_EFFECT, "dynamic_objects_effects.xml", this.cMz);
        this.a(this.cMf, SFLevelObject$Types.GUARD_TOWER, "dynamic_objects_guardtowers.xml", this.cMB);
        this.a(this.cMh, SFLevelObject$Types.PORTAL, "dynamic_objects_portals.xml", this.cMC);
        this.a(this.cMj, SFLevelObject$Types.SPAWN_POINT, "dynamic_objects_spawnpoints.xml", this.cMD);
        this.a(this.cMl, SFLevelObject$Types.INTERACTION, "dynamic_objects_vendors.xml", this.cME);
        this.a(this.cMp, SFLevelObject$Types.SOUND_EMITTER, "dynamic_objects_sound_emitters.xml", this.cMF);
        this.Vq();
        this.b(this.cMS, this.cMH);
        this.MessageDelegator.bv(this.GUID);
        boolean bl2 = false;
        bl2 = SFJNIUtils.lsb.globalMutexClose(this.cMz);
        assert (bl2);
        bl2 = SFJNIUtils.lsb.globalMutexClose(this.cME);
        assert (bl2);
        bl2 = SFJNIUtils.lsb.globalMutexClose(this.cMy);
        assert (bl2);
        bl2 = SFJNIUtils.lsb.globalMutexClose(this.cMB);
        assert (bl2);
        bl2 = SFJNIUtils.lsb.globalMutexClose(this.cMC);
        assert (bl2);
        bl2 = SFJNIUtils.lsb.globalMutexClose(this.cMD);
        assert (bl2);
        bl2 = SFJNIUtils.lsb.globalMutexClose(this.cMA);
        assert (bl2);
        bl2 = SFJNIUtils.lsb.globalMutexClose(this.cMG);
        assert (bl2);
        bl2 = SFJNIUtils.lsb.globalMutexClose(this.cMF);
        assert (bl2);
        bl2 = SFJNIUtils.lsb.globalMutexClose(this.cMH);
        assert (bl2);
        if (!this.cMQ.isEmpty()) {
            // empty if block
        }
        this.g("Done Level Preprocessing.", true);
        if (this.cLV || this.cMu != null) {
            System.exit(this.cMQ.size());
        }
        this.cMQ.clear();
        this.cMP.clear();
        this.cMv.clear();
        this.cMw.clear();
        this.cMx.clear();
        this.cMt.clear();
        this.cMc.clear();
        this.cMe.clear();
        this.cMg.clear();
        this.cMi.clear();
        this.cMk.clear();
        this.cMm.clear();
        this.cMq.clear();
        this.cMo.clear();
        this.cMb.clear();
        this.cMd.clear();
        this.cMf.clear();
        this.cMh.clear();
        this.cMj.clear();
        this.cMl.clear();
        this.cMp.clear();
        this.cMn.clear();
    }

    private void a(SFLevelConverter$LevelTypes sFLevelConverter$LevelTypes) {
        jtz jtz2 = null;
        switch (sFLevelConverter$LevelTypes) {
            case BORDER: {
                jtz2 = new jtz(hip.igT + "xml-files/objectspace/border_tiles/");
                break;
            }
            case DUNGEON: {
                jtz2 = new jtz(hip.igT + "xml-files/objectspace/dungeons/");
                break;
            }
            case LAND: {
                jtz2 = new jtz(hip.igT + "xml-files/objectspace/built_tiles/");
                break;
            }
            case SEA: {
                jtz2 = new jtz(hip.igT + "xml-files/objectspace/sea_tiles/");
                break;
            }
            case TESTING: {
                jtz2 = new jtz(hip.igT + "xml-files/objectspace/testing/");
                break;
            }
            default: {
                return;
            }
        }
        if (!jtz2.exists()) {
            return;
        }
        jtz[] jtzArray = jtz2.a(new ial(this));
        if (sFLevelConverter$LevelTypes != SFLevelConverter$LevelTypes.DUNGEON) {
            for (jtz jtz3 : jtzArray) {
                fas fas2 = new fas(this);
                fas2.fTQ = jtz3;
                fas2.fTR = sFLevelConverter$LevelTypes;
                this.cMt.add(fas2);
            }
        } else {
            for (jtz jtz4 : jtzArray) {
                jtz[] jtzArray2;
                for (jtz jtz5 : jtzArray2 = jtz4.a(new iak(this))) {
                    fas fas3 = new fas(this);
                    fas3.fTQ = jtz5;
                    fas3.fTR = sFLevelConverter$LevelTypes;
                    this.cMt.add(fas3);
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(jmj jmj2) {
        if (jmj2.getResult() != 0) {
            String string = "Error handling SFResourceLevelPreProcessResponse. ErrorCode = " + jmj2.getResult() + ", ErrorString = " + jmj2.getErrorString();
            this.cMK = SFLevelConverter$States.IDLE;
        } else {
            this.iU(this.cMG);
            try {
                if (this.cMr && this.cMK != SFLevelConverter$States.WAITING_LEVEL_CREATION_AI) {
                    Object object;
                    Map map2 = null;
                    as as2 = new as();
                    as2.R();
                    map2 = krb.iYS;
                    if (this.cMs == null) {
                        this.cMs = new jra();
                        object = this.cMN.Position;
                        if (this.cLX.fTR == SFLevelConverter$LevelTypes.DUNGEON) {
                            this.cMs.jOm = ((SFVector3)object).x - this.cMa;
                            this.cMs.jOn = ((SFVector3)object).y - this.cMa;
                            this.cMs.jOo = ((SFVector3)object).z - this.cMa;
                            this.cMs.jOp = ((SFVector3)object).x + this.cMa;
                            this.cMs.jOq = ((SFVector3)object).y + this.cMa;
                            this.cMs.jOr = ((SFVector3)object).z + this.cMa;
                        } else {
                            this.cMs.jOm = ((SFVector3)object).x - cLT;
                            this.cMs.jOn = ((SFVector3)object).y - 2000.0f;
                            this.cMs.jOo = ((SFVector3)object).z - cLT;
                            this.cMs.jOp = ((SFVector3)object).x + cLT;
                            this.cMs.jOq = ((SFVector3)object).y + 2000.0f;
                            this.cMs.jOr = ((SFVector3)object).z + cLT;
                        }
                    }
                    if (this.cLX.fTR == SFLevelConverter$LevelTypes.DUNGEON) {
                        dtw.b(kqo.qR(this.cLU), map2, this.cML, this.cMs);
                    } else {
                        object = "";
                        switch (this.cMK) {
                            case WAITING_LEVEL_CREATION_EMPTY: {
                                if (!this.cLW) break;
                                object = kqo.qR(this.cLX.fTQ.getName());
                                dtw.a((String)object, map2, this.cML, this.cMs);
                                break;
                            }
                            case WAITING_LEVEL_CREATION_NORMAL: {
                                object = kqo.qR(this.cLX.fTQ.getName());
                                dtw.b((String)object, map2, this.cML, this.cMs);
                                break;
                            }
                            default: {
                                assert (false);
                                break;
                            }
                        }
                    }
                }
                if (this.cMK == SFLevelConverter$States.WAITING_LEVEL_CREATION_NORMAL) {
                    this.cMK = SFLevelConverter$States.CREATE_AI_LEVELS;
                } else if (this.cMK == SFLevelConverter$States.WAITING_LEVEL_CREATION_AI) {
                    this.cMK = SFLevelConverter$States.CREATE_EMPTY_LEVELS;
                } else if (this.cMK == SFLevelConverter$States.WAITING_LEVEL_CREATION_EMPTY) {
                    this.cMK = SFLevelConverter$States.IDLE;
                }
            }
            catch (kfc kfc2) {
                kfc2.printStackTrace();
                this.cMK = SFLevelConverter$States.IDLE;
            }
            finally {
                this.iV(this.cMG);
            }
        }
    }

    private void iU(int n2) {
        double d2 = System.currentTimeMillis();
        boolean bl2 = SFJNIUtils.lsb.globalMutexLock(n2, -1);
        assert (bl2);
        double d3 = System.currentTimeMillis();
    }

    private void Vo() {
        String string;
        Object object;
        this.cMk.clear();
        this.cMm.clear();
        this.cMe.clear();
        this.cMc.clear();
        this.cMg.clear();
        this.cMi.clear();
        this.cMq.clear();
        this.cMo.clear();
        this.cMv.clear();
        this.cMw.clear();
        this.cMx.clear();
        this.cML = -1;
        this.cMN = null;
        this.cMs = null;
        this.cLZ = null;
        this.cMa = 0.0f;
        this.cMO = false;
        if (this.cLX.fTR == SFLevelConverter$LevelTypes.DUNGEON) {
            if (!this.cLX.fTQ.isDirectory()) {
                this.cMK = SFLevelConverter$States.IDLE;
                return;
            }
            int n2 = 0;
            object = this.cLX.fTQ.getName().split("dungeon")[1];
            try {
                n2 = Integer.parseInt((String)object);
            }
            catch (NumberFormatException numberFormatException) {
                this.cMK = SFLevelConverter$States.IDLE;
                return;
            }
            string = kqo.qR(this.cLX.fTQ.bUC().getName());
            this.cLU = string + cLP + n2;
            this.cML = new egs().hX(string);
            this.cML = this.cML * 10 + 2000 + n2;
        } else {
            this.cLU = kqo.qR(this.cLX.fTQ.getName());
        }
        Map map2 = kvs.cgz();
        if (this.cLX.fTQ.isDirectory()) {
            this.a(this.cLX.fTQ, map2);
        } else {
            object = new cvn();
            ((cvn)object).b(this.cLX.fTQ, map2);
        }
        if (map2 == null || map2.isEmpty()) {
            this.cMK = SFLevelConverter$States.IDLE;
            return;
        }
        object = map2.keySet().iterator();
        while (object.hasNext()) {
            this.cLY = string = (String)object.next();
            for (kof kof2 : ((Map)map2.get(string)).values()) {
                this.i(kof2);
            }
        }
        if (this.cML == -1) {
            this.Vp();
            return;
        }
        this.cMj.put(this.cML, new ArrayList(this.cMk));
        this.cMl.put(this.cML, new ArrayList(this.cMm));
        this.cMd.put(this.cML, new ArrayList(this.cMe));
        this.cMb.put(this.cML, new ArrayList(this.cMc));
        this.cMf.put(this.cML, new ArrayList(this.cMg));
        this.cMh.put(this.cML, new ArrayList(this.cMi));
        this.cMp.put(this.cML, new ArrayList(this.cMq));
        this.cMn.put(this.cML, new ArrayList(this.cMo));
        if (!this.cMI) {
            this.cMK = SFLevelConverter$States.IDLE;
            return;
        }
        if (this.cLX.fTR == SFLevelConverter$LevelTypes.DUNGEON && (this.cLZ == null || this.cMa == 0.0f)) {
            object = "Dungeon [" + this.cLX.fTQ.getName() + "] does not have a shape object!";
            this.em((String)object);
            this.cMK = SFLevelConverter$States.IDLE;
            return;
        }
        if (this.cMx.isEmpty() && this.cMv.isEmpty() && this.cMw.isEmpty()) {
            object = "Could not convert Level [" + this.cLX.fTQ.getName() + "]. No meshes!";
            this.em((String)object);
            this.cMK = SFLevelConverter$States.IDLE;
            this.cMQ.add(object);
            return;
        }
        if (this.cMv.size() == this.cMx.size()) {
            this.cMO = true;
        }
        this.cMK = SFLevelConverter$States.CREATE_NORMAL_LEVEL;
    }

    private String j(kof kof2) {
        dcy dcy2 = (dcy)kof2;
        dzy dzy2 = new dzy();
        dzy2.setName(dcy2.getBindstoneName());
        String string = this.nb.s(new jtz(hip.igT + "xml/" + dcy2.getObjectDescriptionFilename()));
        assert (string != null);
        dzy2.setResourceName(string);
        dzy2.setPosition(dcy2.getPosition());
        dzy2.setRotation(dcy2.getRotation().bPb());
        this.cMc.add(dzy2);
        htc htc2 = new htc();
        htc2.bT = dcy2.getGUID();
        htc2.Position = new SFVector3(dcy2.getPosition());
        htc2.Rotation = dcy2.getRotation();
        htc2.iyZ = false;
        htc2.XMLFileName = dcy2.getObjectDescriptionFilename();
        htc2.ObjectType = 1;
        this.cMv.add(htc2);
        return null;
    }

    private String k(kof kof2) {
        SFGUID sFGUID;
        dwv dwv2 = (dwv)kof2;
        htc htc2 = new htc();
        htc2.bT = sFGUID = kof2.getGUID();
        htc2.Position = new SFVector3(dwv2.getPosition());
        htc2.Rotation = dwv2.getRotation();
        htc2.iyZ = false;
        htc2.XMLFileName = dwv2.awW();
        htc2.ObjectType = 1;
        this.cMx.add(htc2);
        this.cMv.add(htc2);
        return null;
    }

    private String l(kof kof2) {
        Object object;
        jta jta2 = (jta)kof2;
        String string = jta2.bUm();
        if (!jta2.bUn()) {
            object = jta2.getPosition();
            jta2 = jta.pQ(string);
            if (jta2 == null) {
                return "Global event could not be loaded from template file name " + string + " Global event will NOT BE EXPORTED!!!";
            }
            jta2.bUo().setPosition((SFVector3)object);
        }
        object = jta2.bUo();
        this.cMo.add(object);
        return null;
    }

    private String a(ibx ibx2) {
        bia bia2 = ibx2.bAV();
        bia2.setPosition(ibx2.getPosition());
        bia2.n(ibx2.getRotation());
        this.cMq.add(bia2);
        return null;
    }

    private String m(kof kof2) {
        foe foe2 = (foe)kof2;
        bgt bgt2 = new bgt();
        String string = this.nb.s(new jtz(hip.igT + "xml/" + foe2.getObjectDescriptionFilename()));
        assert (string != null);
        bgt2.setResourceName(string);
        bgt2.setPosition(foe2.getPosition());
        bgt2.setRotation(foe2.getRotation().bPb());
        this.cMg.add(bgt2);
        return null;
    }

    private String n(kof kof2) {
        Object object;
        boolean bl2 = false;
        boolean bl3 = true;
        izh izh2 = (izh)kof2;
        if (kof2.getObjectType() == 24) {
            this.en(kof2.getObjectDescriptionFilename());
            izh2.setObjectDescriptionFilename(izh2.getObjectDescriptionFilename().toLowerCase().replace("_edit.xml", ".xml"));
            izh2.S(this.cMM);
            this.cML = izh2.getGUID().getObjectSpaceGUID();
            if (this.cLX.fTR == SFLevelConverter$LevelTypes.DUNGEON) assert (false) : "Dungeons do not have Terrain objects!";
            bl3 = false;
        } else {
            object = kof2.getObjectDescriptionFilename().toLowerCase();
            boolean bl4 = kqo.cI((String)object);
            if (bl4) {
                this.cML = izh2.getGUID().getObjectSpaceGUID();
                if (this.cML == -1) {
                    return "Found TileMesh -> " + kof2.getObjectDescriptionFilename() + ". ResourceType must be wrong, since no TileGUID is defined!";
                }
                kof2.setObjectType(24);
                izh2.S(this.cMM);
                if (this.cLX.fTR == SFLevelConverter$LevelTypes.DUNGEON) assert (false) : "Dungeons do not have Terrain objects!";
                bl3 = false;
            }
            if (((String)object).contains("all_clanstone_pedestal001")) {
                izh2.S(lft.lcB);
            } else if (((String)object).contains("all_clanstone_uber_pedestal001")) {
                izh2.S(lft.lcC);
            } else if (((String)object).contains("clan_cities")) {
                izh2.S(lft.leB);
                bl2 = true;
            } else if (((String)object).contains("player_housing")) {
                izh2.S(lft.lfD);
                bl2 = true;
            } else if (((String)object).contains("sea_fortress")) {
                if (((String)object).contains("_marker")) {
                    return null;
                }
                izh2.S(lft.lgN);
                if (((String)object).contains("_base")) {
                    bl2 = true;
                }
            } else if (((String)object).contains("trading_route_base")) {
                if (((String)object).contains("_to")) {
                    return null;
                }
                izh2.S(lft.lgR);
                bl2 = true;
            } else if (izh2.br() == 0) {
                izh2.S(lft.laB);
            }
        }
        htc htc2 = new htc();
        htc2.bT = object = kof2.getGUID();
        htc2.Position = new SFVector3(izh2.getPosition());
        htc2.Rotation = izh2.getRotation();
        htc2.iyZ = izh2.br() == this.cMM;
        htc2.XMLFileName = izh2.getObjectDescriptionFilename();
        htc2.ObjectType = izh2.br();
        if (htc2.Rotation != null && htc2.Position != null && htc2.bT != null && htc2.XMLFileName != null && !htc2.XMLFileName.equals("")) {
            if (!bl3) {
                this.cMw.add(htc2);
            }
            if (!bl2) {
                this.cMx.add(htc2);
            }
        } else {
            return "Something wrong with ObjectRep for: " + izh2.getObjectDescriptionFilename() + ", GUID: " + izh2.getGUID();
        }
        this.cMv.add(htc2);
        return null;
    }

    private String o(kof kof2) {
        List list = ((gqn)kof2).bih();
        if (list.isEmpty()) {
            return "Empty Collection " + kof2;
        }
        for (kof kof3 : list) {
            SFVector3 sFVector3 = ((gqn)kof2).getPosition();
            jei jei2 = ((gqn)kof2).getRotation();
            if (kof3 instanceof bnz) {
                bnz bnz2 = (bnz)((Object)kof3);
                SFVector3 sFVector32 = bnz2.getPosition();
                jei jei3 = bnz2.getRotation();
                SFVector3 sFVector33 = new SFVector3();
                jei jei4 = new jei();
                gqn.a(sFVector32, jei3, sFVector3, jei2, sFVector33, jei4);
                bnz2.setPosition(sFVector33);
                bnz2.setRotation(jei4);
                this.i((kof)((Object)bnz2));
                continue;
            }
            this.i(kof3);
        }
        return null;
    }

    private String p(kof kof2) {
        gjn gjn2 = (gjn)kof2;
        kjx kjx2 = new kjx();
        String string = this.nb.s(new jtz(hip.igT + "xml/" + gjn2.getObjectDescriptionFilename()));
        assert (string != null);
        kjx2.ResourceName = string;
        kjx2.Position = gjn2.getPosition();
        kjx2.Rotation = gjn2.getRotation().bPb();
        kjx2.DisplayName = gjn2.getDisplayName();
        kjx2.dc = gjn2.beU();
        kjx2.db = gjn2.asO();
        List list = gjn2.beT();
        SFVector3[] sFVector3Array = new SFVector3[list.size()];
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            dzc dzc2 = (dzc)list.get(i2);
            sFVector3Array[i2] = dzc2.getPosition();
        }
        kjx2.da = sFVector3Array;
        this.cMi.add(kjx2);
        htc htc2 = new htc();
        htc2.bT = gjn2.getGUID();
        htc2.Position = new SFVector3(gjn2.getPosition());
        htc2.Rotation = gjn2.getRotation();
        htc2.iyZ = false;
        htc2.XMLFileName = gjn2.getObjectDescriptionFilename();
        htc2.ObjectType = 1;
        this.cMv.add(htc2);
        return null;
    }

    private String q(kof kof2) {
        cwp cwp2 = (cwp)kof2;
        dhi dhi2 = new dhi();
        dhi2.setGUID(cwp2.getGUID());
        dhi2.m(cwp2.akY());
        dhi2.setPosition(cwp2.getPosition());
        this.cMk.add(dhi2);
        return null;
    }

    private String r(kof kof2) {
        fy fy2 = (fy)kof2;
        kjv kjv2 = new kjv();
        kjv2.ab(fy2.es());
        kjv2.setSourcePosition(fy2.getSourcePosition());
        kjv2.setTargetPosition(fy2.getPosition());
        this.cMe.add(kjv2);
        return null;
    }

    private String s(kof kof2) {
        this.cLZ = ((jrm)kof2).getPosition();
        this.cMa = ((jrm)kof2).getRadius();
        return null;
    }

    private String t(kof kof2) {
        Object object;
        inn inn2 = (inn)kof2;
        if (this.cMP.containsKey(inn2.getObjectDescriptionFilename())) {
            object = (String)this.cMP.get(inn2.getObjectDescriptionFilename());
            if (!this.cLY.startsWith("testing") && !((String)object).startsWith("testing")) {
                return "Vendor [" + inn2.getObjectDescriptionFilename() + "] already registered on Tile [" + (String)object + "] in DynamicObjects file. This tile: " + this.cLY;
            }
        }
        object = new git();
        ((git)object).setGUID(inn2.getGUID());
        ((git)object).m(inn2.getObjectDescriptionFilename());
        ((git)object).setPosition(inn2.bHp());
        ((git)object).setRotation(inn2.bHq().bPb());
        this.cMP.put(inn2.getObjectDescriptionFilename(), this.cLY);
        this.cMm.add(object);
        return null;
    }

    private void em(String string) {
        this.g(string, false);
    }

    private void g(String string, boolean bl2) {
        bim bim2 = (bim)this.MessageDelegator.a(4098, this.GUID, bvd.cUO);
        bim2.dQ(string);
        bim2.setMessageType(0);
        bim2.dR("LevelConverter");
        bim2.cL(bl2);
        this.MessageDelegator.w(bim2);
    }

    private void Vp() {
        String string = "No tile-object defined. Probably the Tile in the TileOS doesn have the ResourceType = 24.";
        bim bim2 = (bim)this.MessageDelegator.a(4098, bvd.cVT, bvd.cUO);
        bim2.cL(false);
        bim2.dQ("No tile-object defined. Probably the Tile in the TileOS doesn have the ResourceType = 24.");
        bim2.dR("Error creating Level SFFile");
        this.MessageDelegator.w(bim2);
    }

    private void iV(int n2) {
        boolean bl2 = SFJNIUtils.lsb.globalMutexUnlock(n2);
        assert (bl2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(Map map2, SFLevelObject$Types sFLevelObject$Types, String string, int n2) {
        this.iU(n2);
        String string2 = "xml-files/zones/" + string;
        bva bva2 = new bva();
        Map map3 = kvs.cgz();
        try {
            map3.putAll(bva2.l(string2));
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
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
            object = new lmi();
            ((lmi)object).a(map3, sFLevelObject$Types);
            this.iV(n2);
        }
    }

    private void b(List list, int n2) {
        this.iU(n2);
        String string = hip.igT + "worldbuilder/processed_terrain_tiles.txt";
        String string2 = "";
        try {
            string2 = kqo.qH(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
        for (String string3 : list) {
            string2 = string2 + string3 + ";";
        }
        jtz jtz2 = new jtz(string);
        kqo.c(jtz2, string2);
        this.iV(n2);
    }

    private boolean O(List list) {
        String string = hip.igT + "worldbuilder/processed_terrain_tiles.txt";
        String string2 = "";
        try {
            string2 = kqo.qH(string);
        }
        catch (Exception exception) {
            dkh.c(5, this.getClass().getName(), "readProcessedTerrainTiles() :failed to read processed terrain tiles worldbuilder/tiles.txt file does not exist? ");
            return false;
        }
        String[] stringArray = string2.split(";");
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            list.add(stringArray[i2]);
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void Vq() {
        block7: {
            Object object;
            Object object2;
            this.iU(this.cMA);
            String string = "xml-files/server/globalevents/globalevents.xml";
            Map map2 = kvs.cgz();
            try {
                object2 = kqo.qF("xml-files/server/globalevents/globalevents.xml");
                object = itf.ms(false);
                map2.putAll((Map)((XStream)object).fromXML((String)object2));
                map2.putAll(this.cMn);
                object2 = map2.entrySet().iterator();
            }
            catch (Exception exception) {
                dkh.c(5, this.getClass().getName(), "writeGlobalEvents() : loading of xml-files/server/globalevents/globalevents.xml failed");
                break block7;
            }
            finally {
                map2.putAll(this.cMn);
                Object object3 = map2.entrySet().iterator();
                while (object3.hasNext()) {
                    Map.Entry entry = object3.next();
                    List list = (List)entry.getValue();
                    if (list != null && !list.isEmpty()) continue;
                    object3.remove();
                }
                object3 = itf.ms(true);
                kqo.c(new jtz(hip.igT + "xml-files/server/globalevents/globalevents.xml"), ((XStream)object3).toXML(map2));
                this.iV(this.cMA);
            }
            while (object2.hasNext()) {
                object = (Map.Entry)object2.next();
                List list = (List)object.getValue();
                if (list != null && !list.isEmpty()) continue;
                object2.remove();
            }
            object2 = itf.ms(true);
            kqo.c(new jtz(hip.igT + "xml-files/server/globalevents/globalevents.xml"), ((XStream)object2).toXML(map2));
            this.iV(this.cMA);
        }
    }

    private void Vr() {
        String[] stringArray2;
        ArrayList arrayList = kvs.cgy();
        if (!this.O(arrayList)) {
            dkh.c(5, this.getClass().getName(), "stitchNormals() :failed to read processed_terrain_tiles.txt");
            System.exit(0);
            return;
        }
        String string = "";
        for (String[] stringArray2 : arrayList) {
            string = string + (String)stringArray2 + ",";
        }
        dkh.c(2, this.getClass().getName(), "stitchNormals() , stitching normals for modified tiles : " + string);
        jkc jkc2 = (jkc)this.MessageDelegator.ef(4111);
        stringArray2 = new String[arrayList.size()];
        stringArray2 = arrayList.toArray(stringArray2);
        jkc2.C(stringArray2);
        jkc2.i(this.GUID);
        this.MessageDelegator.a(jkc2);
    }

    private void en(String string) {
        Object object;
        string = "xml/" + string;
        rq rq2 = new rq();
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (Exception exception) {
            dkh.c(5, this.getClass().getName(), "processTerrain() : failed to load document " + string);
            return;
        }
        String string2 = rq2.d(document);
        if (!string2.toLowerCase().endsWith("_edit.sftm")) {
            dkh.c(5, this.getClass().getName(), "processTerrain() : not an editable terrain format.can not perform conversion...");
            return;
        }
        String string3 = string2;
        int n2 = string3.lastIndexOf("_edit.sftm");
        if (n2 != -1) {
            string3 = string3.substring(0, n2);
        }
        String string4 = hip.igT + "mesh/" + string2;
        String string5 = hip.igT + "mesh/" + string3 + ".ter";
        boolean bl2 = false;
        File file = new File(string5);
        if (!file.exists()) {
            bl2 = true;
        } else {
            object = new File(string4);
            if (((File)object).lastModified() > file.lastModified()) {
                bl2 = true;
            }
        }
        if (!bl2) {
            return;
        }
        this.cMS.add(string3);
        object = (ikn)this.MessageDelegator.ef(4110);
        ((jad)object).i(this.GUID);
        ((jad)object).mP(false);
        ((jad)object).ey(false);
        ((ikn)object).nM(hip.igT + "mesh/" + string2);
        ((ikn)object).nN(hip.igT + "xml/terrain/");
        ((ikn)object).nO(hip.igT + "worldbuilder/templates/terrain_template.xml");
        ((ikn)object).nP(string3);
        this.MessageDelegator.a((jad)object);
        String string6 = hip.igT + "worldbuilder/" + "vegetation/vegetation.xml";
        String string7 = hip.igT + "veg/";
        imy imy2 = (imy)this.MessageDelegator.ef(4108);
        imy2.i(this.GUID);
        imy2.c(this.GUID);
        imy2.nV(string6);
        imy2.nU(string7 + string3 + ".sfv");
        imy2.nM(hip.igT + "mesh/" + string3 + ".ter");
        this.cMR.put(imy2.getGUID(), hip.igT + "xml/terrain/" + string3 + ".xml");
        this.MessageDelegator.a(imy2);
    }

    void eo(String string) {
        jbn jbn2 = (jbn)this.MessageDelegator.eh(22);
        jbn2.i(this.GUID);
        jbn2.juk = jbn2.juj = string;
        jbn2.jui = 1;
        jbn2.jun = false;
        jbn2.jul = true;
        if (ewo.fFX == null) {
            ewo.aJR();
        }
        jbn2.jum = ewo.fFX;
        jbn2.Scale = 1.0f;
        this.MessageDelegator.a(jbn2);
    }

    public boolean Vs() {
        return this.cMJ;
    }

    public void dy(boolean bl2) {
        this.cMJ = bl2;
    }

    public Set Vt() {
        return this.cMu;
    }
}

