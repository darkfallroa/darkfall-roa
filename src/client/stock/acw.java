// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.SFObjectLogicModuleManager;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFSpawnpointNavMeshGeneratorWorker;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.city.SFCityMassConverter;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import spenefett.worldbuilder.managers.SFLevelConverter;
import spenefett.worldbuilder.managers.SFWorldbuilderActionManager;

public class acw
extends SFObjectLogicModuleManager {
    protected mej aip = null;
    protected SFWorldbuilderActionManager aiq = null;
    private boolean aih = true;

    @Override
    public void abt() {
        this.biyf.ajj(1, 14);
        this.biyf.ajj(1, 7);
        this.biyf.ajj(1, 12);
        this.biyf.ajj(1, 21);
        this.biyf.ajj(1, 22);
        this.biyf.ajj(1, 301);
        this.biyf.ajj(1, 27);
        this.biyf.ajj(1, 28);
        this.biyf.ajj(1, 30);
        this.biyf.ajj(1, 129);
        this.biyf.ajj(1, 224);
        this.biyf.ajj(1, 216);
        this.biyf.ajj(1, 116);
        this.biyf.ajj(1, 123);
        this.biyf.ajj(1, 218);
        this.biyf.ajj(1, 125);
        this.biyf.ajj(1, 220);
    }

    @Override
    public void aaa(List list) {
        this.biyg.addAll(list);
        this.aic = new SFObjectSpaceManager();
        this.aic.aaa(this);
        this.aic.ack(this.StartTime);
        this.aic.cfw(1);
        this.aid = this.aic;
        this.aiq = new SFWorldbuilderActionManager();
        this.aiq.aaa(this);
        this.abw();
        this.biyf.cga(1);
        this.biye = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
    }

    private void abu() {
        if (SFWorldbuilderGlobals.bvyh) {
            this.aic.aaa(net.bowg);
            nhv.aav(0, this.getClass().getSimpleName(), "initCommandLineTools() : CommandLine Make Levels");
            SFLevelConverter sFLevelConverter = new SFLevelConverter();
            sFLevelConverter.bso(true);
            sFLevelConverter.bsr(SFWorldbuilderGlobals.bvyl);
            sFLevelConverter.bsp(SFWorldbuilderGlobals.bvym);
            sFLevelConverter.setGUID(this.aic.ben(net.bowg).kbu());
            this.aic.aaa(sFLevelConverter);
        } else if (SFWorldbuilderGlobals.bvyt) {
            this.aic.aaa(net.bowg);
            nhv.aav(0, this.getClass().getSimpleName(), "initCommandLineTools() : CommandLine Make Levels");
            SFLevelConverter sFLevelConverter = new SFLevelConverter();
            sFLevelConverter.bst(true);
            sFLevelConverter.setGUID(this.aic.ben(net.bowg).kbu());
            this.aic.aaa(sFLevelConverter);
        } else if (SFWorldbuilderGlobals.bvyi) {
            this.aic.aaa(net.bowg);
            nhv.aav(0, this.getClass().getSimpleName(), "initCommandLineTools() : CommandLine Make Levels");
            SFLevelConverter sFLevelConverter = new SFLevelConverter();
            sFLevelConverter.abi(SFWorldbuilderGlobals.bvyr);
            sFLevelConverter.bsr(SFWorldbuilderGlobals.bvyl);
            sFLevelConverter.bsp(SFWorldbuilderGlobals.bvym);
            sFLevelConverter.setGUID(this.aic.ben(net.bowg).kbu());
            this.aic.aaa(sFLevelConverter);
        } else if (SFWorldbuilderGlobals.bvyp || SFWorldbuilderGlobals.bvyo) {
            nhv.aav(0, this.getClass().getSimpleName(), "initCommandLineTools() : Command Line Make Spawnpoints");
            this.aic.aaa(net.bowg);
            SFSpawnpointNavMeshGeneratorWorker sFSpawnpointNavMeshGeneratorWorker = new SFSpawnpointNavMeshGeneratorWorker();
            sFSpawnpointNavMeshGeneratorWorker.setGUID(this.aic.ben(net.bowg).kbu());
            this.aic.aaa(sFSpawnpointNavMeshGeneratorWorker);
        } else if (SFWorldbuilderGlobals.bvyg) {
            nhv.aav(0, this.getClass().getSimpleName(), "initCommandLineTools() : Command Line Make Cities");
            this.aic.aaa(net.bowg);
            SFCityMassConverter sFCityMassConverter = new SFCityMassConverter();
            sFCityMassConverter.setGUID(this.aic.ben(net.bowg).kbu());
            this.aic.aaa(sFCityMassConverter);
        }
    }

    @Override
    public void aae(SFGameTime sFGameTime) {
        this.aic.doTick(sFGameTime);
        this.aiq.doTick(sFGameTime);
        if (this.aih) {
            dxg dxg2 = new dxg();
            dxg2.setGUID(net.bovw);
            dxg2.cfu(3);
            this.aic.aac(dxg2);
            ngb.sbn().dwy(1).azw(net.bovw);
            dpv dpv2 = this.abv();
            this.aic.aaa(dpv2);
            dvm dvm2 = new dvm();
            dvm2.setGUID(new SFGUID(net.bpfv.getNodeID(), net.bovw.getObjectSpaceGUID(), net.bpfv.getObjectGUID()));
            this.aic.aaa(dvm2);
            aev aev2 = new aev();
            aev2.setGUID(net.boyu);
            this.aic.aaa(aev2);
            gnj gnj2 = (gnj)this.aic.aar(769, net.bovw, net.bovw);
            gnj2.gym = net.boyu;
            gnj2.gyn = net.bbr;
            gnj2.RelationType = 1025;
            this.aic.abo(gnj2);
            fxx fxx2 = (fxx)dxg2.aap(11521, net.boyu, net.boyu);
            String string = "xml-files/worlddata/worlddata_wb.xml";
            fxx2.avo(string);
            this.aaa(fxx2);
            this.aih = false;
            this.abu();
        }
        this.abx();
    }

    protected final dpv abv() {
        SFVector3 sFVector3 = SFWorldbuilderGlobals.bvxf;
        if (sFVector3 == null) {
            sFVector3 = new SFVector3();
        }
        dpv dpv2 = new dpv();
        dpv2.setGUID(net.bbr);
        dpv2.aod(0.25f);
        dpv2.aoe(450.0f);
        dpv2.ccr(SFDarkfallConfig.bpja);
        dpv2.ccs(SFDarkfallConfig.bpjb);
        dpv2.aof(0.7853982f);
        dpv2.aab(new SFVector3(0.0f, 0.01f, 0.0f));
        dpv2.setPosition(sFVector3);
        dpv2.setActive(true);
        return dpv2;
    }

    public void abw() {
        dxg dxg2 = new dxg();
        dxg2.setGUID(net.bowd);
        dxg2.cfu(2);
        this.aic.aac(dxg2);
        dxg dxg3 = new dxg();
        dxg3.cfu(7);
        dxg3.setGUID(net.bowl);
        this.aic.aac(dxg3);
        doy doy2 = new doy();
        doy2.setGUID(net.bpfx);
        this.aic.aaa(doy2);
        SFDarkfallConfig.bpkq = true;
        dxg dxg4 = new dxg();
        dxg4.setGUID(net.bowr);
        dxg4.cfu(2);
        this.aic.aac(dxg4);
    }

    @Override
    public void aaa(hge hge2) {
        this.aiq.aaz(hge2);
    }

    public void aaa(fya fya2) {
        if (this.aia != null) {
            this.aia.abn(fya2);
        } else {
            nhv.aav(5, this.getClass().getName(), "IO Out pipe null!");
        }
    }

    public void aaa(Map map2) {
        if (this.aip != null) {
            this.aip.abn(map2);
        } else {
            nhv.aav(5, this.getClass().getName(), "OS Out pipe null!");
        }
    }

    @Override
    public void aaa(mcz mcz2, int n) {
        super.aaa(mcz2, n);
        if (mcz2.qtc() == 301 && !mcz2.qtf().equals(max.bize)) {
            this.aiq.aac((men)mcz2);
        }
        if (mcz2.qtc() == 301 && mcz2.qtf().equals(max.bize)) {
            this.aiq.aad((men)mcz2);
        }
        if (mcz2.qtc() == 28 && mcz2.qtf().equals(max.bize)) {
            this.aip = (mej)mcz2;
        } else if (mcz2.qtc() == 12 && mcz2.qtf().equals("spenefett.worldbuilder.SFWorldbuilderModuleManager") && mcz2.qtg().equals(max.bize)) {
            this.aic.aaa(mcz2);
        }
    }

    private void abx() {
        Object object = "";
        aev aev2 = this.abz();
        if (aev2 != null) {
            object = (String)object + aev2.ajt();
            if (SFWorldbuilderGlobals.zvd != null) {
                SFObject sFObject = this.aic.aad(SFWorldbuilderGlobals.zvd);
                if (sFObject != null && sFObject instanceof bps) {
                    int n;
                    bps bps2 = (bps)sFObject;
                    Object object2 = bps2.esl();
                    if (object2 != null && (n = ((String)object2).lastIndexOf("/")) > 0) {
                        object2 = ((String)object2).substring(n + 1);
                    }
                    if (bps2.esh()) {
                        object2 = "MultiSel " + bps2.esm().size() + " objects :";
                        n = 1;
                        for (int i = bps2.esm().size() - 1; i >= 0; --i) {
                            int n2;
                            SFObject sFObject2 = (SFObject)bps2.esm().get(i);
                            String string = sFObject2.getObjectDescriptionFilename();
                            if (string != null && (n2 = string.lastIndexOf("/")) > 0) {
                                string = string.substring(n2 + 1);
                            }
                            if (n == 0) {
                                object2 = (String)object2 + ",";
                            }
                            object2 = string != null ? (String)object2 + string : (String)object2 + "null";
                            n = 0;
                        }
                    }
                    aev2.abv((String)object2);
                } else if (sFObject != null && sFObject instanceof duw) {
                    int n;
                    String string = sFObject.getObjectDescriptionFilename();
                    if (string != null && (n = string.lastIndexOf("/")) > 0) {
                        string = string.substring(n + 1);
                    }
                    aev2.abv(string);
                }
            } else {
                aev2.abv("none");
            }
        }
        SFWorldbuilderGlobals.buu((String)object);
    }

    public void aaa(SFObject sFObject) {
        this.aic.aaa(sFObject);
    }

    public void aaa(SFGUID sFGUID) {
        this.aic.aaa(sFGUID);
    }

    public void aaa(mpu mpu2) {
        this.aic.aaa(mpu2);
    }

    public void aaa(mfr mfr2) {
        this.aic.aaa(mfr2);
    }

    public void aab(SFGUID sFGUID) {
        this.aic.aoi(sFGUID);
    }

    public void aac(SFGUID sFGUID) {
        this.aic.bep(sFGUID);
    }

    public Map aby() {
        return this.aic.aby();
    }

    public SFObject aad(SFGUID sFGUID) {
        return this.aic.aad(sFGUID);
    }

    private aev abz() {
        return (aev)this.aic.aad(net.boyu);
    }

    public mpu aag(int n) {
        return this.aic.aag(n);
    }
}

