// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup$LinkType;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFRectangle;
import spenefett.util.SFVector3;

public class cep
extends esw
implements lct {
    private SFGUID dAO;
    private SFVector3 dAP;
    private SFGUID anu;
    private String dAQ;
    private boolean dAR;
    private SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.READY;
    private final Set dAT = kvs.cgA();
    private int dAU = -1;
    private List dAV = kvs.cgy();
    private final Set dAW = kvs.cgA();
    private int dAX = 0;
    private final auy tA = new auy();
    private final TreeSet dAY = kvs.cgK();
    private double StartTime = 0.0;
    private bkm dAZ;

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.j(sFGameTime);
    }

    @Override
    public void initialize() {
        if (act.ahw) {
            assert (act.ahx != null);
            this.dAV = act.ahx;
            for (String string : this.dAV) {
            }
        } else if (act.ahv) {
            this.Vl();
        }
        this.dAZ = (bkm)((guv)this.MessageDelegator).bkz().br(bvd.cVT);
        assert (this.dAZ != null);
        this.anu = this.dAZ.Pk();
        assert (this.anu != null);
        assert (this.dAV != null && !this.dAV.isEmpty());
        this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.START;
        act.agE = 0L;
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.aFn() == 8) {
            if (((csa)sFResourceResponseBase).getResult() == 0) {
                --this.dAU;
                if (this.dAU != 0) {
                    return;
                }
                if (this.dAS == SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.LOADING_LEVEL) {
                    this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.LEVEL_LOADED;
                }
                return;
            }
            dkh.c(5, this.getClass().getSimpleName(), "receiveResourceResponse() ERROR loading Tile " + ((csa)sFResourceResponseBase).ajk() + " !!");
            return;
        }
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 524: {
                this.a((jna)sFResponseBase);
                break;
            }
            case 1024: {
                assert (this.dAX > 0);
                --this.dAX;
                if (this.dAX != 0) break;
                this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.DONE;
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void T(List list) {
        this.dAV = list;
    }

    private void a(String string, SFRectangle sFRectangle) {
        SFRectangle sFRectangle2;
        SFVector3 sFVector3;
        String string2;
        int n2 = (int)hip.idN.x;
        int n3 = (int)hip.idN.z;
        SFVector3 sFVector32 = hip.lI(string);
        o o2 = hip.lH(string);
        int n4 = 31;
        SFRectangle sFRectangle3 = new SFRectangle((int)sFVector32.x, (int)sFVector32.z, n2, n3);
        assert (sFRectangle.intersects(sFRectangle3)) : "Spawnpoint Does not intersect with MainTile [" + string + "]. SpawnRect = " + sFRectangle + ", TileRect = " + sFRectangle3;
        if (o2.getY() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX(), o2.getY() - 1)).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n2, n3);
            if (sFRectangle2.intersects(sFRectangle) && this.dAT.add(string2) && sFRectangle.Y + sFRectangle.H > sFRectangle2.Y + sFRectangle2.H) {
                this.a(string2, sFRectangle);
            }
        }
        if (o2.getY() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX(), o2.getY() + 1)).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n2, n3);
            if (sFRectangle2.intersects(sFRectangle) && this.dAT.add(string2) && sFRectangle.Y < sFRectangle2.Y) {
                this.a(string2, sFRectangle);
            }
        }
        if (o2.getX() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX() + 1, o2.getY())).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n2, n3);
            if (sFRectangle2.intersects(sFRectangle) && this.dAT.add(string2) && sFRectangle.X < sFRectangle2.X) {
                this.a(string2, sFRectangle);
            }
        }
        if (o2.getX() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX() - 1, o2.getY())).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n2, n3);
            if (sFRectangle2.intersects(sFRectangle) && this.dAT.add(string2) && sFRectangle.X + sFRectangle.W > sFRectangle2.X + sFRectangle2.W) {
                this.a(string2, sFRectangle);
            }
        }
        if (o2.getX() > 0 && o2.getY() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX() - 1, o2.getY() - 1)).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n2, n3);
            if (sFRectangle2.intersects(sFRectangle) && this.dAT.add(string2) && sFRectangle.Y + sFRectangle.H > sFRectangle2.Y + sFRectangle2.H && sFRectangle.X + sFRectangle.W > sFRectangle2.X + sFRectangle2.W) {
                this.a(string2, sFRectangle);
            }
        }
        if (o2.getX() < 31 && o2.getY() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX() + 1, o2.getY() - 1)).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n2, n3);
            if (sFRectangle2.intersects(sFRectangle) && this.dAT.add(string2) && sFRectangle.Y + sFRectangle.H > sFRectangle2.Y + sFRectangle2.H && sFRectangle.X < sFRectangle2.X) {
                this.a(string2, sFRectangle);
            }
        }
        if (o2.getX() > 0 && o2.getY() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX() - 1, o2.getY() + 1)).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n2, n3);
            if (sFRectangle2.intersects(sFRectangle) && this.dAT.add(string2) && sFRectangle.Y < sFRectangle2.Y && sFRectangle.X + sFRectangle.W > sFRectangle2.X + sFRectangle2.W) {
                this.a(string2, sFRectangle);
            }
        }
        if (o2.getX() < 31 && o2.getY() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = hip.i(new o(o2.getX() + 1, o2.getY() + 1)).toLowerCase())) {
            sFVector3 = hip.lI(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n2, n3);
            if (sFRectangle2.intersects(sFRectangle) && this.dAT.add(string2) && sFRectangle.Y < sFRectangle2.Y && sFRectangle.X < sFRectangle2.X) {
                this.a(string2, sFRectangle);
            }
        }
    }

    private void Vl() {
        jtz[] jtzArray;
        int n2;
        ArrayList arrayList = kvs.cgy();
        for (int i2 = 0; i2 < 32; ++i2) {
            for (n2 = 0; n2 < 32; ++n2) {
                jtzArray = hip.i(new o(i2, n2)).toLowerCase();
                jtz jtz2 = new jtz(hip.igT + "xml-files/objectspace/built_tiles/" + (String)jtzArray);
                if (!jtz2.exists()) continue;
                arrayList.add(jtzArray);
            }
        }
        jtz jtz3 = new jtz(hip.igT + "xml-files/objectspace/testing/");
        assert (jtz3.exists());
        n2 = 0;
        jtzArray = jtz3.bUB();
        for (jtz jtz4 : jtzArray) {
            jtz jtz5 = jtz4;
            if (!jtz5.isDirectory() || jtz5.getName().equals("CVS") || jtz5.getName().equals(".svn")) continue;
            arrayList.add(jtz5.getName());
            ++n2;
        }
        this.dAV = arrayList;
    }

    private void j(SFGameTime sFGameTime) {
        switch (this.dAS) {
            case START: {
                if (this.dAV.isEmpty()) {
                    dkh.c(0, this.getClass().getSimpleName(), "checkLevelMinimapStatus() : --Completed NavMesh Generation. Exiting application--");
                    this.acH();
                    return;
                }
                this.dAR = false;
                this.StartTime = sFGameTime.TotalTime;
                this.dAQ = (String)this.dAV.remove(0);
                this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.GET_SPAWNPOINTS;
                break;
            }
            case GET_SPAWNPOINTS: {
                this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.MOVE_CAMERA;
                this.acJ();
                break;
            }
            case MOVE_CAMERA: {
                this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.LOAD_LEVEL;
                this.acN();
                break;
            }
            case LOAD_LEVEL: {
                this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.LOADING_LEVEL;
                this.acM();
                break;
            }
            case LOADING_LEVEL: {
                break;
            }
            case LEVEL_LOADED: {
                this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.GENERATE_GRAPH;
                break;
            }
            case GENERATE_GRAPH: {
                this.acI();
                this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.GENERATING_GRAPH;
                break;
            }
            case GENERATING_GRAPH: {
                boolean bl2 = true;
                for (SFGUID sFGUID : this.dAW) {
                    if (this.MessageDelegator.br(sFGUID) == null) continue;
                    bl2 = false;
                    break;
                }
                if (!bl2) break;
                if (!this.dAR) {
                    this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.GENERATE_GRAPH;
                    return;
                }
                this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.UNLOAD_PREVIOUS_LEVEL;
                break;
            }
            case UNLOAD_PREVIOUS_LEVEL: {
                this.acO();
                this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.UNLOADING_PREVIOUS_LEVEL;
                break;
            }
            case UNLOADING_PREVIOUS_LEVEL: {
                break;
            }
            case DONE: {
                this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.START;
                break;
            }
        }
    }

    private void acH() {
        this.cleanUp();
        System.exit(0);
    }

    private String fc(String string) {
        String string2 = "full/" + string + "_full" + ".lvl";
        if (!new File(hip.igT + "level/" + string2).exists()) {
            return string + ".lvl";
        }
        return string2;
    }

    private void acI() {
        if (this.dAY.isEmpty()) {
            this.dAR = true;
            return;
        }
        this.dAW.clear();
        jxx jxx2 = (jxx)this.dAY.pollFirst();
        for (rr rr2 : jxx2.jUh) {
            SFGUID sFGUID = this.MessageDelegator.DT();
            rr2.setGUID(sFGUID);
            this.MessageDelegator.a(rr2);
            this.dAW.add(sFGUID);
            rr2.mu();
        }
    }

    private void acJ() {
        if (Pattern.matches("[a-zA-Z][a-fA-F]{0,1}[0-9]{2}", this.dAQ)) {
            if (act.ahz) {
                this.acL();
            }
            this.acK();
            if (this.dAY.isEmpty()) {
                this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.START;
            }
            this.dAP = hip.lI(this.dAQ);
            return;
        }
        fzs fzs2 = (fzs)krb.iYS.get(this.dAQ);
        if (fzs2 == null) {
            this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.START;
            return;
        }
        if (this.dAQ.contains("_dungeon")) {
            kic kic2 = (kic)fzs2.aZL().get(0);
            assert (kic2 != null) : "Level is null for Zone = " + fzs2.aZM();
            this.le(kic2.cbj());
            this.dAP = kic2.cbk().bTK();
            return;
        }
        this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.START;
    }

    private void le(int n2) {
        if (n2 == -1) {
            dkh.c(5, this.getClass().getSimpleName(), "getSpawnpointsFromDungeon() : TileID for TileName [" + this.dAQ + "] is -1.");
            System.exit(1);
            return;
        }
        List list = (List)krb.kHS.get(n2);
        if (list == null || list.isEmpty()) {
            this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.START;
            return;
        }
        this.dAT.add(this.dAQ);
        for (ckm ckm2 : list) {
            qk qk2;
            assert (ckm2 instanceof dhi) : "LevelObject [" + ckm2 + "] is not SFLevelObjectSpawnPoint";
            dhi dhi2 = (dhi)ckm2;
            eal eal2 = this.tA.cN(dhi2.bi());
            if (eal2 == null) {
                dkh.c(5, this.getClass().getSimpleName(), "getSpawnpointsFromDungeon() : Spawnpoint [] does not exist or could not be parsed!");
                continue;
            }
            if (!this.ff(eal2.getName())) continue;
            jxx jxx2 = new jxx(this);
            jxx2.Name = eal2.getName();
            rr rr2 = rr.a(dhi2.getPosition(), eal2.getRadius(), eal2.ayI(), eal2.getName());
            jxx2.a(rr2);
            if (act.ahu && (qk2 = dxo.hF(jxx2.Name)) != null && qk2.mj() != SFAILinkedSpawnpointsGroup$LinkType.NOSTRIP) {
                for (String string : qk2.mi()) {
                    String string2;
                    if (string.equalsIgnoreCase(string2 = jxx2.Name + ".xml")) continue;
                    String string3 = string.substring(0, string.indexOf(95)).toLowerCase();
                    this.dAT.add(string3);
                    if (string2.hashCode() >= string.hashCode()) continue;
                    try {
                        rr rr3 = rr.a(dhi2.getPosition(), this.fe(string), 500.0f, eal2.ayI(), jxx2.Name + "_" + string.substring(0, string.indexOf(46)));
                        jxx2.a(rr3);
                    }
                    catch (kfc kfc2) {
                        kfc2.printStackTrace();
                    }
                }
            }
            this.dAY.add(jxx2);
        }
    }

    private void acK() {
        List list = this.fd(this.dAQ);
        if (list == null || list.isEmpty()) {
            return;
        }
        this.dAT.add(this.dAQ);
        for (ckm ckm2 : list) {
            Object object2;
            qk qk2;
            assert (ckm2 instanceof dhi) : "LevelObject [" + ckm2 + "] is not SFLevelObjectSpawnPoint";
            dhi dhi2 = (dhi)ckm2;
            eal eal2 = this.tA.cN(dhi2.bi());
            if (eal2 == null) {
                dkh.c(5, this.getClass().getSimpleName(), "getSpawnpointsFromTile() : Spawnpoint [] does not exist or could not be parsed!");
                continue;
            }
            if (!this.ff(eal2.getName())) continue;
            jxx jxx2 = new jxx(this);
            jxx2.Name = eal2.getName();
            rr rr2 = rr.a(dhi2.getPosition(), eal2.getRadius(), eal2.ayI(), eal2.getName());
            jxx2.a(rr2);
            if (act.ahu && (qk2 = dxo.hF(jxx2.Name)) != null && qk2.mj() != SFAILinkedSpawnpointsGroup$LinkType.NOSTRIP) {
                for (Object object2 : qk2.mi()) {
                    String string;
                    if (((String)object2).equalsIgnoreCase(string = jxx2.Name + ".xml")) continue;
                    String string2 = ((String)object2).substring(0, ((String)object2).indexOf(95)).toLowerCase();
                    this.dAT.add(string2);
                    if (string.hashCode() >= ((String)object2).hashCode()) continue;
                    try {
                        rr rr3 = rr.a(dhi2.getPosition(), this.fe((String)object2), 500.0f, eal2.ayI(), jxx2.Name + "_" + ((String)object2).substring(0, ((String)object2).indexOf(46)));
                        jxx2.a(rr3);
                    }
                    catch (kfc kfc2) {
                        kfc2.printStackTrace();
                    }
                }
            }
            this.dAY.add(jxx2);
            float f2 = eal2.getRadius();
            SFVector3 sFVector3 = dhi2.getPosition();
            object2 = new SFRectangle((int)(sFVector3.x - f2), (int)(sFVector3.z - f2), (int)(f2 * 2.0f), (int)(f2 * 2.0f));
            this.a(this.dAQ, (SFRectangle)object2);
        }
    }

    private List fd(String string) {
        int n2 = new egs().hX(string);
        if (n2 == -1) {
            dkh.c(5, this.getClass().getSimpleName(), "getSpawnpointsFromTile() : TileID for TileName [" + string + "] is -1.");
            System.exit(1);
        }
        return (List)krb.kHS.get(n2);
    }

    private void acL() {
        if (!this.ff(this.dAQ)) {
            return;
        }
        float f2 = gub.kT(this.dAQ);
        if (f2 < 0.0f) {
            return;
        }
        f2 = f2 == 0.0f ? 500.0f : f2;
        SFVector3 sFVector3 = hip.lI(this.dAQ);
        SFVector3 sFVector32 = new SFVector3(sFVector3.x + hip.idN.x / 2.0f, sFVector3.y, sFVector3.z + hip.idN.z / 2.0f);
        jxx jxx2 = new jxx(this);
        jxx2.Name = this.dAQ;
        rr rr2 = rr.b(sFVector32, f2, SFAINavMeshGenerator$SFAINavMeshType.WILDLIFE, jxx2.Name);
        jxx2.a(rr2);
        this.dAY.add(jxx2);
        this.dAT.add(this.dAQ);
    }

    private SFVector3 fe(String string) {
        Object object;
        StringBuilder stringBuilder = new StringBuilder();
        if (string.contains("_dungeon")) {
            stringBuilder.append("xml-files/objectspace/dungeons/");
            stringBuilder.append(string.substring(0, string.indexOf(95)));
            stringBuilder.append("/");
            stringBuilder.append("_dungeon".substring(1));
            object = string.substring(string.indexOf("_dungeon") + "_dungeon".length());
            stringBuilder.append(((String)object).substring(0, ((String)object).indexOf(95)));
            stringBuilder.append("/");
            stringBuilder.append(string);
        } else {
            stringBuilder.append("xml-files/objectspace/built_tiles/");
            stringBuilder.append(string.substring(0, string.indexOf(95)));
            stringBuilder.append("/");
            stringBuilder.append(string);
        }
        object = jqv.pK(stringBuilder.toString());
        Node node = jqv.f("SFObjectSpace", (Node)object);
        Node node2 = jqv.f("SpawnPointTemplateReference", node);
        Node node3 = jqv.f("Position", node2);
        return jqv.dS(node3);
    }

    private void a(jna jna2) {
        assert (false) : "not supported";
        if (jna2.bSv()) {
            if (jna2.bSw() == 0 && jna2.aoT() == 0) {
                dkh.c(4, this.getClass().getSimpleName(), "handleAreaLoadSensorResponse() No objects? Sensor active before loading started? LoadCount = 0, TotalCount = 0.");
                return;
            }
            this.e(true, true);
            this.dAS = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.LEVEL_LOADED;
        }
    }

    private boolean ff(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        long l2 = 0L;
        long l3 = 0L;
        long l4 = 0L;
        if (string.contains("_dungeon")) {
            stringBuilder.append(hip.igT);
            stringBuilder.append("xml-files/objectspace/dungeons/");
            stringBuilder.append(string.substring(0, string.indexOf(95)));
            stringBuilder.append("/");
            stringBuilder.append("_dungeon".substring(1));
            String string2 = string.substring(string.indexOf("_dungeon") + "_dungeon".length());
            stringBuilder.append(string2.substring(0, string2.indexOf(95)));
            jtz jtz2 = new jtz(stringBuilder.toString());
            assert (jtz2.exists());
            l2 = jtz2.lastModified();
            for (jtz jtz3 : jtz2.bUB()) {
                long l5 = jtz3.lastModified();
                if (l5 >= l2) continue;
                l2 = l5;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(hip.igT);
            stringBuilder.append("xml-files/object/spawnpoint/");
            stringBuilder.append(string);
            stringBuilder.append(".xml");
            jtz2 = new jtz(stringBuilder.toString());
            assert (jtz2.exists());
            l4 = jtz2.lastModified();
            stringBuilder = new StringBuilder();
            stringBuilder.append(hip.igT);
            stringBuilder.append("pathgraphs/");
            stringBuilder.append("nm_");
            stringBuilder.append(string);
            jtz2 = new jtz(stringBuilder.toString());
            if (!jtz2.exists()) {
                return true;
            }
            l3 = jtz2.lastModified();
            return l3 < l4 || l3 < l2;
        }
        if (string.contains("_spawns_")) {
            stringBuilder.append(hip.igT);
            stringBuilder.append("xml-files/objectspace/built_tiles/");
            stringBuilder.append(string.substring(0, string.indexOf(95)));
            jtz jtz4 = new jtz(stringBuilder.toString());
            assert (jtz4.exists());
            l2 = jtz4.lastModified();
            for (jtz jtz5 : jtz4.bUB()) {
                long l6 = jtz5.lastModified();
                if (l6 >= l2) continue;
                l2 = l6;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(hip.igT);
            stringBuilder.append("xml-files/object/spawnpoint/");
            stringBuilder.append(string);
            stringBuilder.append(".xml");
            jtz4 = new jtz(stringBuilder.toString());
            assert (jtz4.exists());
            l4 = jtz4.lastModified();
            stringBuilder = new StringBuilder();
            stringBuilder.append(hip.igT);
            stringBuilder.append("pathgraphs/");
            stringBuilder.append("nm_");
            stringBuilder.append(string);
            jtz4 = new jtz(stringBuilder.toString());
            if (!jtz4.exists()) {
                return true;
            }
            l3 = jtz4.lastModified();
            return l3 < l4 || l3 < l2;
        }
        stringBuilder.append(hip.igT);
        stringBuilder.append("xml-files/objectspace/built_tiles/");
        stringBuilder.append(string);
        jtz jtz6 = new jtz(stringBuilder.toString());
        assert (jtz6.exists());
        l2 = jtz6.lastModified();
        stringBuilder = new StringBuilder();
        for (jtz jtz7 : jtz6.bUB()) {
            long l7 = jtz7.lastModified();
            if (l7 >= l2) continue;
            l2 = l7;
        }
        stringBuilder.append(hip.igT);
        stringBuilder.append("xml-files/object/spawntile/");
        stringBuilder.append(string);
        stringBuilder.append(".xml");
        jtz6 = new jtz(stringBuilder.toString());
        if (!jtz6.exists()) {
            return false;
        }
        l4 = jtz6.lastModified();
        stringBuilder = new StringBuilder();
        stringBuilder.append(hip.igT);
        stringBuilder.append("pathgraphs/");
        stringBuilder.append("tnm_");
        stringBuilder.append(string);
        jtz6 = new jtz(stringBuilder.toString());
        if (!jtz6.exists()) {
            return true;
        }
        l3 = jtz6.lastModified();
        return l3 < l4 || l3 < l2;
    }

    private void acM() {
        this.dAU = this.dAT.size();
        for (String string : this.dAT) {
            string = this.fc(string);
            kkc kkc2 = (kkc)this.MessageDelegator.eh(16);
            kkc2.fG(string);
            kkc2.i(this.GUID);
            kkc2.aH(true);
            this.MessageDelegator.a(kkc2);
        }
    }

    private void acN() {
        SFVector3 sFVector3 = new SFVector3(512.0f, 500.0f, 512.0f);
        SFVector3 sFVector32 = new SFVector3(1.5707963267948966, 0.0, 0.0);
        SFVector3 sFVector33 = this.dAP;
        if (sFVector33 == null) {
            sFVector33 = act.agL;
        }
        sFVector33.add(sFVector3);
        aka aka2 = (aka)this.MessageDelegator.a(2049, this.GUID, this.anu);
        aka2.dZ(12);
        aka2.setRotation(new jei(sFVector32));
        aka2.setPosition(sFVector33);
        this.MessageDelegator.y(aka2);
    }

    private void e(boolean bl2, boolean bl3) {
        assert (false) : "Not supported";
        int n2 = 1;
        if (this.dAO == null) {
            if (bl3) {
                dkh.c(4, this.getClass().getSimpleName(), "sendAreaLoadSensorRequest() : Can't remove sensor. AreaSensorGUID is null.");
                return;
            }
            this.dAO = this.MessageDelegator.DT();
        } else {
            if (!bl3) assert (false) : "Can't add when sensor isn't null!";
            n2 = 2;
        }
        pd pd2 = (pd)this.MessageDelegator.ef(524);
        pd2.bH(n2);
        pd2.i(this.GUID);
        pd2.setPosition(new SFVector3());
        pd2.setRadius(100.0f);
        pd2.a(this.dAO);
        pd2.b(false);
        pd2.W(bl2);
        this.MessageDelegator.a(pd2);
        if (n2 == 2) {
            this.dAO = null;
        }
    }

    private void acO() {
        for (String string : this.dAT) {
            string = this.fc(string);
            dia dia2 = (dia)this.MessageDelegator.ef(1036);
            dia2.nV(1);
            dia2.c(SFGUID.DUMMY_GUID);
            dia2.fG(string);
            dia2.i(this.GUID);
            dia2.ey(true);
            this.MessageDelegator.a(dia2);
            ++this.dAX;
        }
    }
}

