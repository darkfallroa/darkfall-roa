// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.logicobject.worldbuilder;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAILinkedSpawnpointsGroup$LinkType;
import spenefett.gamelogic.framework.object.ai.spawnpoint.SFAISpawnpoint;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFRectangle;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class SFSpawnpointNavMeshGeneratorWorker
extends cgf
implements cgj {
    private SFGUID azd;
    private SFVector3 aze;
    private SFGUID ayg;
    private String azf;
    private boolean azg;
    private SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.READY;
    private final Set azi = ner.rzl();
    private int azj = -1;
    private List azk = ner.rzj();
    private final Set azl = ner.rzl();
    private int azm = 0;
    private final luy azn = new luy();
    private final TreeSet azo = ner.rzu();
    private double StartTime = 0.0;
    private aev azp;

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.aam(sFGameTime);
    }

    @Override
    public void initialize() {
        if (SFWorldbuilderGlobals.bvyp) {
            assert (SFWorldbuilderGlobals.bvyq != null);
            this.azk = SFWorldbuilderGlobals.bvyq;
            for (String string : this.azk) {
            }
        } else if (SFWorldbuilderGlobals.bvyo) {
            this.ajc();
        }
        this.azp = (aev)((dxg)this.MessageDelegator).kbs().aad(net.boyu);
        assert (this.azp != null);
        this.ayg = this.azp.ajr();
        assert (this.ayg != null);
        assert (this.azk != null && !this.azk.isEmpty());
        this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.START;
        SFWorldbuilderGlobals.bvwy = 0L;
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.rnu() == 8) {
            if (((mqi)sFResourceResponseBase).rnr() == 0) {
                --this.azj;
                if (this.azj != 0) {
                    return;
                }
                if (this.azh == SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.LOADING_LEVEL) {
                    this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.LEVEL_LOADED;
                }
                return;
            }
            nhv.aav(5, this.getClass().getSimpleName(), "receiveResourceResponse() ERROR loading Tile " + ((mqi)sFResourceResponseBase).rnq() + " !!");
            return;
        }
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 524: {
                this.aaa((msp)sFResponseBase);
                break;
            }
            case 1024: {
                assert (this.azm > 0);
                --this.azm;
                if (this.azm != 0) break;
                this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.DONE;
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void aaq(List list) {
        this.azk = list;
    }

    private void aaa(String string, SFRectangle sFRectangle) {
        SFRectangle sFRectangle2;
        SFVector3 sFVector3;
        String string2;
        int n = (int)SFDarkfallConfig.bpkg.x;
        int n2 = (int)SFDarkfallConfig.bpkg.z;
        SFVector3 sFVector32 = SFDarkfallConfig.bqr(string);
        ngk ngk2 = SFDarkfallConfig.bqp(string);
        int n3 = 31;
        SFRectangle sFRectangle3 = new SFRectangle((int)sFVector32.x, (int)sFVector32.z, n, n2);
        assert (sFRectangle.intersects(sFRectangle3)) : "Spawnpoint Does not intersect with MainTile [" + string + "]. SpawnRect = " + String.valueOf(sFRectangle) + ", TileRect = " + String.valueOf(sFRectangle3);
        if (ngk2.qdd() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc(), ngk2.qdd() - 1)).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n, n2);
            if (sFRectangle2.intersects(sFRectangle) && this.azi.add(string2) && sFRectangle.Y + sFRectangle.H > sFRectangle2.Y + sFRectangle2.H) {
                this.aaa(string2, sFRectangle);
            }
        }
        if (ngk2.qdd() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc(), ngk2.qdd() + 1)).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n, n2);
            if (sFRectangle2.intersects(sFRectangle) && this.azi.add(string2) && sFRectangle.Y < sFRectangle2.Y) {
                this.aaa(string2, sFRectangle);
            }
        }
        if (ngk2.qdc() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc() + 1, ngk2.qdd())).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n, n2);
            if (sFRectangle2.intersects(sFRectangle) && this.azi.add(string2) && sFRectangle.X < sFRectangle2.X) {
                this.aaa(string2, sFRectangle);
            }
        }
        if (ngk2.qdc() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc() - 1, ngk2.qdd())).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n, n2);
            if (sFRectangle2.intersects(sFRectangle) && this.azi.add(string2) && sFRectangle.X + sFRectangle.W > sFRectangle2.X + sFRectangle2.W) {
                this.aaa(string2, sFRectangle);
            }
        }
        if (ngk2.qdc() > 0 && ngk2.qdd() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc() - 1, ngk2.qdd() - 1)).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n, n2);
            if (sFRectangle2.intersects(sFRectangle) && this.azi.add(string2) && sFRectangle.Y + sFRectangle.H > sFRectangle2.Y + sFRectangle2.H && sFRectangle.X + sFRectangle.W > sFRectangle2.X + sFRectangle2.W) {
                this.aaa(string2, sFRectangle);
            }
        }
        if (ngk2.qdc() < 31 && ngk2.qdd() > 0 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc() + 1, ngk2.qdd() - 1)).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n, n2);
            if (sFRectangle2.intersects(sFRectangle) && this.azi.add(string2) && sFRectangle.Y + sFRectangle.H > sFRectangle2.Y + sFRectangle2.H && sFRectangle.X < sFRectangle2.X) {
                this.aaa(string2, sFRectangle);
            }
        }
        if (ngk2.qdc() > 0 && ngk2.qdd() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc() - 1, ngk2.qdd() + 1)).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n, n2);
            if (sFRectangle2.intersects(sFRectangle) && this.azi.add(string2) && sFRectangle.Y < sFRectangle2.Y && sFRectangle.X + sFRectangle.W > sFRectangle2.X + sFRectangle2.W) {
                this.aaa(string2, sFRectangle);
            }
        }
        if (ngk2.qdc() < 31 && ngk2.qdd() < 31 && !"out_of_bounds".equalsIgnoreCase(string2 = SFDarkfallConfig.aag(new ngk(ngk2.qdc() + 1, ngk2.qdd() + 1)).toLowerCase())) {
            sFVector3 = SFDarkfallConfig.bqr(string2);
            sFRectangle2 = new SFRectangle((int)sFVector3.x, (int)sFVector3.z, n, n2);
            if (sFRectangle2.intersects(sFRectangle) && this.azi.add(string2) && sFRectangle.Y < sFRectangle2.Y && sFRectangle.X < sFRectangle2.X) {
                this.aaa(string2, sFRectangle);
            }
        }
    }

    private void ajc() {
        lqo[] lqoArray;
        int n;
        ArrayList arrayList = ner.rzj();
        for (int i = 0; i < 32; ++i) {
            for (n = 0; n < 32; ++n) {
                lqoArray = SFDarkfallConfig.aag(new ngk(i, n)).toLowerCase();
                lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/built_tiles/" + (String)lqoArray);
                if (!lqo2.exists()) continue;
                arrayList.add(lqoArray);
            }
        }
        lqo lqo3 = new lqo(SFDarkfallConfig.bprh + "xml-files/objectspace/testing/");
        assert (lqo3.exists());
        n = 0;
        lqoArray = lqo3.qlt();
        for (lqo lqo4 : lqoArray) {
            lqo lqo5 = lqo4;
            if (!lqo5.isDirectory() || lqo5.getName().equals("CVS") || lqo5.getName().equals(".svn")) continue;
            arrayList.add(lqo5.getName());
            ++n;
        }
        this.azk = arrayList;
    }

    private void aam(SFGameTime sFGameTime) {
        switch (this.azh.ordinal()) {
            case 9: {
                if (this.azk.isEmpty()) {
                    nhv.aav(0, this.getClass().getSimpleName(), "checkLevelMinimapStatus() : --Completed NavMesh Generation. Exiting application--");
                    this.ajd();
                    return;
                }
                this.azg = false;
                this.StartTime = sFGameTime.TotalTime;
                this.azf = (String)this.azk.remove(0);
                this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.GET_SPAWNPOINTS;
                break;
            }
            case 3: {
                this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.MOVE_CAMERA;
                this.ajf();
                break;
            }
            case 7: {
                this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.LOAD_LEVEL;
                this.ajj();
                break;
            }
            case 5: {
                this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.LOADING_LEVEL;
                this.aji();
                break;
            }
            case 6: {
                break;
            }
            case 4: {
                this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.GENERATE_GRAPH;
                break;
            }
            case 1: {
                this.aje();
                this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.GENERATING_GRAPH;
                break;
            }
            case 2: {
                boolean bl = true;
                for (SFGUID sFGUID : this.azl) {
                    if (this.MessageDelegator.aad(sFGUID) == null) continue;
                    bl = false;
                    break;
                }
                if (!bl) break;
                if (!this.azg) {
                    this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.GENERATE_GRAPH;
                    return;
                }
                this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.UNLOAD_PREVIOUS_LEVEL;
                break;
            }
            case 10: {
                this.ajk();
                this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.UNLOADING_PREVIOUS_LEVEL;
                break;
            }
            case 11: {
                break;
            }
            case 0: {
                this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.START;
                break;
            }
        }
    }

    private void ajd() {
        this.cleanUp();
        SFSpawnpointNavMeshGeneratorWorker.aoi(0);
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
                nhv.aav(5, "SFSpawnpointNavMeshGeneratorWorker", "exitWithoutTeardown() : " + String.valueOf(exception));
            }
        }
        System.exit(n);
    }

    private String abr(String string) {
        String string2 = "full/" + string + "_full.lvl";
        if (!new File(SFDarkfallConfig.bprh + "level/" + string2).exists()) {
            return string + ".lvl";
        }
        return string2;
    }

    private void aje() {
        if (this.azo.isEmpty()) {
            this.azg = true;
            return;
        }
        this.azl.clear();
        aeu aeu2 = (aeu)this.azo.pollFirst();
        for (SFAINavMeshGenerator sFAINavMeshGenerator : aeu2.azs) {
            SFGUID sFGUID = this.MessageDelegator.kbu();
            sFAINavMeshGenerator.setGUID(sFGUID);
            this.MessageDelegator.aaa(sFAINavMeshGenerator);
            this.azl.add(sFGUID);
            sFAINavMeshGenerator.dmx();
        }
    }

    private void ajf() {
        if (Pattern.matches("[a-zA-Z][a-fA-F]{0,1}[0-9]{2}", this.azf)) {
            if (SFWorldbuilderGlobals.bvys) {
                this.ajh();
            }
            this.ajg();
            if (this.azo.isEmpty()) {
                this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.START;
            }
            this.aze = SFDarkfallConfig.bqr(this.azf);
            return;
        }
        cgb cgb2 = (cgb)ahe.dhd.get(this.azf);
        if (cgb2 == null) {
            this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.START;
            return;
        }
        if (this.azf.contains("_dungeon")) {
            cfp cfp2 = (cfp)cgb2.fux().get(0);
            assert (cfp2 != null) : "Level is null for Zone = " + cgb2.fuy();
            this.acl(cfp2.fud());
            this.aze = cfp2.fue().fub();
            return;
        }
        this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.START;
    }

    private void acl(int n) {
        if (n == -1) {
            nhv.aav(5, this.getClass().getSimpleName(), "getSpawnpointsFromDungeon() : TileID for TileName [" + this.azf + "] is -1.");
            SFSpawnpointNavMeshGeneratorWorker.aoi(1);
            return;
        }
        List list = (List)ahe.dgv.get(n);
        if (list == null || list.isEmpty()) {
            this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.START;
            return;
        }
        this.azi.add(this.azf);
        for (SFLevelObject sFLevelObject : list) {
            SFAILinkedSpawnpointsGroup sFAILinkedSpawnpointsGroup;
            assert (sFLevelObject instanceof cfz) : "LevelObject [" + String.valueOf(sFLevelObject) + "] is not SFLevelObjectSpawnPoint";
            cfz cfz2 = (cfz)sFLevelObject;
            SFAISpawnpoint sFAISpawnpoint = this.azn.bis(cfz2.fum());
            if (sFAISpawnpoint == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "getSpawnpointsFromDungeon() : Spawnpoint [] does not exist or could not be parsed!");
                continue;
            }
            if (!this.abu(sFAISpawnpoint.getName())) continue;
            aeu aeu2 = new aeu(this);
            aeu2.Name = sFAISpawnpoint.getName();
            SFAINavMeshGenerator sFAINavMeshGenerator = SFAINavMeshGenerator.aaa(cfz2.getPosition(), sFAISpawnpoint.dij(), sFAISpawnpoint.dic(), sFAISpawnpoint.getName());
            aeu2.aaa(sFAINavMeshGenerator);
            if (SFWorldbuilderGlobals.bvyn && (sFAILinkedSpawnpointsGroup = lsz.bhc(aeu2.Name)) != null && sFAILinkedSpawnpointsGroup.dho() != SFAILinkedSpawnpointsGroup$LinkType.NOSTRIP) {
                for (String string : sFAILinkedSpawnpointsGroup.dhn()) {
                    String string2;
                    if (string.equalsIgnoreCase(string2 = aeu2.Name + ".xml")) continue;
                    String string3 = string.substring(0, string.indexOf(95)).toLowerCase();
                    this.azi.add(string3);
                    if (string2.hashCode() >= string.hashCode()) continue;
                    try {
                        SFAINavMeshGenerator sFAINavMeshGenerator2 = SFAINavMeshGenerator.aaa(cfz2.getPosition(), this.abt(string), 500.0f, sFAISpawnpoint.dic(), aeu2.Name + "_" + string.substring(0, string.indexOf(46)));
                        aeu2.aaa(sFAINavMeshGenerator2);
                    }
                    catch (acn acn2) {
                        acn2.printStackTrace();
                    }
                }
            }
            this.azo.add(aeu2);
        }
    }

    private void ajg() {
        List list = this.abs(this.azf);
        if (list == null || list.isEmpty()) {
            return;
        }
        this.azi.add(this.azf);
        for (SFLevelObject sFLevelObject : list) {
            Object object2;
            SFAILinkedSpawnpointsGroup sFAILinkedSpawnpointsGroup;
            assert (sFLevelObject instanceof cfz) : "LevelObject [" + String.valueOf(sFLevelObject) + "] is not SFLevelObjectSpawnPoint";
            cfz cfz2 = (cfz)sFLevelObject;
            SFAISpawnpoint sFAISpawnpoint = this.azn.bis(cfz2.fum());
            if (sFAISpawnpoint == null) {
                nhv.aav(5, this.getClass().getSimpleName(), "getSpawnpointsFromTile() : Spawnpoint [] does not exist or could not be parsed!");
                continue;
            }
            if (!this.abu(sFAISpawnpoint.getName())) continue;
            aeu aeu2 = new aeu(this);
            aeu2.Name = sFAISpawnpoint.getName();
            SFAINavMeshGenerator sFAINavMeshGenerator = SFAINavMeshGenerator.aaa(cfz2.getPosition(), sFAISpawnpoint.dij(), sFAISpawnpoint.dic(), sFAISpawnpoint.getName());
            aeu2.aaa(sFAINavMeshGenerator);
            if (SFWorldbuilderGlobals.bvyn && (sFAILinkedSpawnpointsGroup = lsz.bhc(aeu2.Name)) != null && sFAILinkedSpawnpointsGroup.dho() != SFAILinkedSpawnpointsGroup$LinkType.NOSTRIP) {
                for (Object object2 : sFAILinkedSpawnpointsGroup.dhn()) {
                    String string;
                    if (((String)object2).equalsIgnoreCase(string = aeu2.Name + ".xml")) continue;
                    String string2 = ((String)object2).substring(0, ((String)object2).indexOf(95)).toLowerCase();
                    this.azi.add(string2);
                    if (string.hashCode() >= ((String)object2).hashCode()) continue;
                    try {
                        SFAINavMeshGenerator sFAINavMeshGenerator2 = SFAINavMeshGenerator.aaa(cfz2.getPosition(), this.abt((String)object2), 500.0f, sFAISpawnpoint.dic(), aeu2.Name + "_" + ((String)object2).substring(0, ((String)object2).indexOf(46)));
                        aeu2.aaa(sFAINavMeshGenerator2);
                    }
                    catch (acn acn2) {
                        acn2.printStackTrace();
                    }
                }
            }
            this.azo.add(aeu2);
            float f = sFAISpawnpoint.dij();
            SFVector3 sFVector3 = cfz2.getPosition();
            object2 = new SFRectangle((int)(sFVector3.x - f), (int)(sFVector3.z - f), (int)(f * 2.0f), (int)(f * 2.0f));
            this.aaa(this.azf, (SFRectangle)object2);
        }
    }

    private List abs(String string) {
        int n = new pxh().byq(string);
        if (n == -1) {
            nhv.aav(5, this.getClass().getSimpleName(), "getSpawnpointsFromTile() : TileID for TileName [" + string + "] is -1.");
            SFSpawnpointNavMeshGeneratorWorker.aoi(1);
        }
        return (List)ahe.dgv.get(n);
    }

    private void ajh() {
        if (!this.abu(this.azf)) {
            return;
        }
        float f = luz.bix(this.azf);
        if (f < 0.0f) {
            return;
        }
        f = f == 0.0f ? 500.0f : f;
        SFVector3 sFVector3 = SFDarkfallConfig.bqr(this.azf);
        SFVector3 sFVector32 = new SFVector3(sFVector3.x + SFDarkfallConfig.bpkg.x / 2.0f, sFVector3.y, sFVector3.z + SFDarkfallConfig.bpkg.z / 2.0f);
        aeu aeu2 = new aeu(this);
        aeu2.Name = this.azf;
        SFAINavMeshGenerator sFAINavMeshGenerator = SFAINavMeshGenerator.aab(sFVector32, f, SFAINavMeshGenerator$SFAINavMeshType.WILDLIFE, aeu2.Name);
        aeu2.aaa(sFAINavMeshGenerator);
        this.azo.add(aeu2);
        this.azi.add(this.azf);
    }

    private SFVector3 abt(String string) {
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
        object = lrq.bfw(stringBuilder.toString());
        Node node = lrq.aaa("SFObjectSpace", (Node)object);
        Node node2 = lrq.aaa("SpawnPointTemplateReference", node);
        Node node3 = lrq.aaa("Position", node2);
        return lrq.abh(node3);
    }

    private void aaa(msp msp2) {
        assert (false) : "not supported";
        if (msp2.hvo()) {
            if (msp2.lft() == 0 && msp2.dsx() == 0) {
                nhv.aav(4, this.getClass().getSimpleName(), "handleAreaLoadSensorResponse() No objects? Sensor active before loading started? LoadCount = 0, TotalCount = 0.");
                return;
            }
            this.aad(true, true);
            this.azh = SFSpawnpointNavMeshGeneratorWorker$LevelMinimapStates.LEVEL_LOADED;
        }
    }

    private boolean abu(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        long l = 0L;
        long l2 = 0L;
        long l3 = 0L;
        if (string.contains("_dungeon")) {
            stringBuilder.append(SFDarkfallConfig.bprh);
            stringBuilder.append("xml-files/objectspace/dungeons/");
            stringBuilder.append(string.substring(0, string.indexOf(95)));
            stringBuilder.append("/");
            stringBuilder.append("_dungeon".substring(1));
            String string2 = string.substring(string.indexOf("_dungeon") + "_dungeon".length());
            stringBuilder.append(string2.substring(0, string2.indexOf(95)));
            lqo lqo2 = new lqo(stringBuilder.toString());
            assert (lqo2.exists());
            l = lqo2.lastModified();
            for (lqo lqo3 : lqo2.qlt()) {
                long l4 = lqo3.lastModified();
                if (l4 >= l) continue;
                l = l4;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(SFDarkfallConfig.bprh);
            stringBuilder.append("xml-files/object/spawnpoint/");
            stringBuilder.append(string);
            stringBuilder.append(".xml");
            lqo2 = new lqo(stringBuilder.toString());
            assert (lqo2.exists());
            l3 = lqo2.lastModified();
            stringBuilder = new StringBuilder();
            stringBuilder.append(SFDarkfallConfig.bprh);
            stringBuilder.append("pathgraphs/");
            stringBuilder.append("nm_");
            stringBuilder.append(string);
            lqo2 = new lqo(stringBuilder.toString());
            if (!lqo2.exists()) {
                return true;
            }
            l2 = lqo2.lastModified();
            return l2 < l3 || l2 < l;
        }
        if (string.contains("_spawns_")) {
            stringBuilder.append(SFDarkfallConfig.bprh);
            stringBuilder.append("xml-files/objectspace/built_tiles/");
            stringBuilder.append(string.substring(0, string.indexOf(95)));
            lqo lqo4 = new lqo(stringBuilder.toString());
            assert (lqo4.exists());
            l = lqo4.lastModified();
            for (lqo lqo5 : lqo4.qlt()) {
                long l5 = lqo5.lastModified();
                if (l5 >= l) continue;
                l = l5;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(SFDarkfallConfig.bprh);
            stringBuilder.append("xml-files/object/spawnpoint/");
            stringBuilder.append(string);
            stringBuilder.append(".xml");
            lqo4 = new lqo(stringBuilder.toString());
            assert (lqo4.exists());
            l3 = lqo4.lastModified();
            stringBuilder = new StringBuilder();
            stringBuilder.append(SFDarkfallConfig.bprh);
            stringBuilder.append("pathgraphs/");
            stringBuilder.append("nm_");
            stringBuilder.append(string);
            lqo4 = new lqo(stringBuilder.toString());
            if (!lqo4.exists()) {
                return true;
            }
            l2 = lqo4.lastModified();
            return l2 < l3 || l2 < l;
        }
        stringBuilder.append(SFDarkfallConfig.bprh);
        stringBuilder.append("xml-files/objectspace/built_tiles/");
        stringBuilder.append(string);
        lqo lqo6 = new lqo(stringBuilder.toString());
        assert (lqo6.exists());
        l = lqo6.lastModified();
        stringBuilder = new StringBuilder();
        for (lqo lqo7 : lqo6.qlt()) {
            long l6 = lqo7.lastModified();
            if (l6 >= l) continue;
            l = l6;
        }
        stringBuilder.append(SFDarkfallConfig.bprh);
        stringBuilder.append("xml-files/object/spawntile/");
        stringBuilder.append(string);
        stringBuilder.append(".xml");
        lqo6 = new lqo(stringBuilder.toString());
        if (!lqo6.exists()) {
            return false;
        }
        l3 = lqo6.lastModified();
        stringBuilder = new StringBuilder();
        stringBuilder.append(SFDarkfallConfig.bprh);
        stringBuilder.append("pathgraphs/");
        stringBuilder.append("tnm_");
        stringBuilder.append(string);
        lqo6 = new lqo(stringBuilder.toString());
        if (!lqo6.exists()) {
            return true;
        }
        l2 = lqo6.lastModified();
        return l2 < l3 || l2 < l;
    }

    private void aji() {
        this.azj = this.azi.size();
        for (String string : this.azi) {
            string = this.abr(string);
            mph mph2 = (mph)this.MessageDelegator.aag(16);
            mph2.bmn(string);
            mph2.blu(this.GUID);
            mph2.bnt(true);
            this.MessageDelegator.aaa(mph2);
        }
    }

    private void ajj() {
        SFVector3 sFVector3 = new SFVector3(512.0f, 500.0f, 512.0f);
        SFVector3 sFVector32 = new SFVector3(1.5707963267948966, 0.0, 0.0);
        SFVector3 sFVector33 = this.aze;
        if (sFVector33 == null) {
            sFVector33 = SFWorldbuilderGlobals.bvxf;
        }
        sFVector33.add(sFVector3);
        equ equ2 = (equ)this.MessageDelegator.aap(2049, this.GUID, this.ayg);
        equ2.cjg(12);
        equ2.setRotation(new nir(sFVector32));
        equ2.setPosition(sFVector33);
        this.MessageDelegator.abg(equ2);
    }

    private void aad(boolean bl, boolean bl2) {
        assert (false) : "Not supported";
        int n = 1;
        if (this.azd == null) {
            if (bl2) {
                nhv.aav(4, this.getClass().getSimpleName(), "sendAreaLoadSensorRequest() : Can't remove sensor. AreaSensorGUID is null.");
                return;
            }
            this.azd = this.MessageDelegator.kbu();
        } else {
            if (!bl2) assert (false) : "Can't add when sensor isn't null!";
            n = 2;
        }
        mly mly2 = (mly)this.MessageDelegator.aae(524);
        mly2.dsr(n);
        mly2.blu(this.GUID);
        mly2.setPosition(new SFVector3());
        mly2.setRadius(100.0f);
        mly2.bll(this.azd);
        mly2.ayg(false);
        mly2.axl(bl);
        this.MessageDelegator.aaa(mly2);
        if (n == 2) {
            this.azd = null;
        }
    }

    private void ajk() {
        for (String string : this.azi) {
            string = this.abr(string);
            miv miv2 = (miv)this.MessageDelegator.aae(1036);
            miv2.dqh(1);
            miv2.ahm(SFGUID.DUMMY_GUID);
            miv2.blx(string);
            miv2.blu(this.GUID);
            miv2.bjk(true);
            this.MessageDelegator.aaa(miv2);
            ++this.azm;
        }
    }
}

