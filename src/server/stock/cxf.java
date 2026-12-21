// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.SFObjectLogicModuleManager;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class cxf
extends SFObjectLogicModuleManager {
    protected iqt efI = null;
    protected ecl cyP = null;
    private boolean vJ = true;

    @Override
    protected void alk() {
        this.iNC.bK(1, 14);
        this.iNC.bK(1, 7);
        this.iNC.bK(1, 12);
        this.iNC.bK(1, 21);
        this.iNC.bK(1, 22);
        this.iNC.bK(1, 301);
        this.iNC.bK(1, 27);
        this.iNC.bK(1, 28);
        this.iNC.bK(1, 30);
        this.iNC.bK(1, 129);
        this.iNC.bK(1, 224);
        this.iNC.bK(1, 216);
        this.iNC.bK(1, 116);
        this.iNC.bK(1, 123);
        this.iNC.bK(1, 218);
        this.iNC.bK(1, 125);
        this.iNC.bK(1, 220);
    }

    @Override
    protected void H(List list) {
        this.iND.addAll(list);
        this.gcl = new SFObjectSpaceManager();
        this.gcl.a(this);
        this.gcl.k(this.StartTime);
        this.gcl.ej(1);
        this.kPR = this.gcl;
        this.cyP = new ecl();
        this.cyP.a(this);
        this.aln();
        this.iNC.setLevel(1);
        this.iNB = SFModuleBase$ModuleStates.MODULE_STATE_RUNNING;
    }

    private void all() {
        if (act.aho) {
            this.gcl.bs(bvd.cUP);
            dkh.c(0, this.getClass().getSimpleName(), "initCommandLineTools() : CommandLine Make Levels");
            bqz bqz2 = new bqz();
            bqz2.du(true);
            bqz2.dw(act.ahs);
            bqz2.dv(act.aht);
            bqz2.setGUID(this.gcl.bt(bvd.cUP).DT());
            this.gcl.a(bqz2);
        } else if (act.ahA) {
            this.gcl.bs(bvd.cUP);
            dkh.c(0, this.getClass().getSimpleName(), "initCommandLineTools() : CommandLine Make Levels");
            bqz bqz3 = new bqz();
            bqz3.dy(true);
            bqz3.setGUID(this.gcl.bt(bvd.cUP).DT());
            this.gcl.a(bqz3);
        } else if (act.ahp) {
            this.gcl.bs(bvd.cUP);
            dkh.c(0, this.getClass().getSimpleName(), "initCommandLineTools() : CommandLine Make Levels");
            bqz bqz4 = new bqz();
            bqz4.j(act.ahy);
            bqz4.dw(act.ahs);
            bqz4.dv(act.aht);
            bqz4.setGUID(this.gcl.bt(bvd.cUP).DT());
            this.gcl.a(bqz4);
        } else if (act.ahw || act.ahv) {
            dkh.c(0, this.getClass().getSimpleName(), "initCommandLineTools() : Command Line Make Spawnpoints");
            this.gcl.bs(bvd.cUP);
            cep cep2 = new cep();
            cep2.setGUID(this.gcl.bt(bvd.cUP).DT());
            this.gcl.a(cep2);
        } else if (act.ahn) {
            dkh.c(0, this.getClass().getSimpleName(), "initCommandLineTools() : Command Line Make Cities");
            this.gcl.bs(bvd.cUP);
            kfr kfr2 = new kfr();
            kfr2.setGUID(this.gcl.bt(bvd.cUP).DT());
            this.gcl.a(kfr2);
        }
    }

    @Override
    public void n(SFGameTime sFGameTime) {
        this.gcl.doTick(sFGameTime);
        this.cyP.doTick(sFGameTime);
        if (this.vJ) {
            guv guv2 = new guv();
            guv2.setGUID(bvd.cUF);
            guv2.xF(3);
            this.gcl.a(guv2);
            lp.hR().aO(1).ho(bvd.cUF);
            gqz gqz2 = this.alm();
            this.gcl.a(gqz2);
            bmy bmy2 = new bmy();
            bmy2.setGUID(new SFGUID(bvd.cZa.getNodeID(), bvd.cUF.getObjectSpaceGUID(), bvd.cZa.getObjectGUID()));
            this.gcl.a(bmy2);
            bkm bkm2 = new bkm();
            bkm2.setGUID(bvd.cVT);
            this.gcl.a(bkm2);
            das das2 = (das)this.gcl.a(769, bvd.cUF, bvd.cUF);
            das2.wc = bvd.cVT;
            das2.wd = bvd.cyr;
            das2.RelationType = 1025;
            this.gcl.f(das2);
            iqx iqx2 = (iqx)guv2.a(11521, bvd.cVT, bvd.cVT);
            String string = "xml-files/worlddata/worlddata_wb.xml";
            iqx2.aL(string);
            this.b(iqx2);
            this.vJ = false;
            this.all();
        }
        this.alo();
    }

    protected final gqz alm() {
        SFVector3 sFVector3 = act.agL;
        if (sFVector3 == null) {
            sFVector3 = new SFVector3();
        }
        gqz gqz2 = new gqz();
        gqz2.setGUID(bvd.cyr);
        gqz2.cr(0.25f);
        gqz2.cs(450.0f);
        gqz2.hY(hip.idk);
        gqz2.hZ(hip.idl);
        gqz2.ct(0.7853982f);
        gqz2.x(new SFVector3(0.0f, 0.01f, 0.0f));
        gqz2.setPosition(sFVector3);
        gqz2.setActive(true);
        return gqz2;
    }

    public void aln() {
        guv guv2 = new guv();
        guv2.setGUID(bvd.cUM);
        guv2.xF(2);
        this.gcl.a(guv2);
        guv guv3 = new guv();
        guv3.xF(7);
        guv3.setGUID(bvd.cUU);
        this.gcl.a(guv3);
        dpb dpb2 = new dpb();
        dpb2.setGUID(bvd.cZc);
        this.gcl.a(dpb2);
        hip.idX = true;
        guv guv4 = new guv();
        guv4.setGUID(bvd.cVa);
        guv4.xF(2);
        this.gcl.a(guv4);
    }

    @Override
    public void c(gky gky2) {
        this.cyP.x(gky2);
    }

    public void b(jjp jjp2) {
        if (this.iok != null) {
            this.iok.ac(jjp2);
        } else {
            dkh.c(5, this.getClass().getName(), "IO Out pipe null!");
        }
    }

    public void h(Map map2) {
        if (this.efI != null) {
            this.efI.ac(map2);
        } else {
            dkh.c(5, this.getClass().getName(), "OS Out pipe null!");
        }
    }

    @Override
    public void a(kot kot2, int n2) {
        super.a(kot2, n2);
        if (kot2.fa() == 301 && !kot2.cdG().equals(jtq.jQs)) {
            this.cyP.b((ljk)kot2);
        }
        if (kot2.fa() == 301 && kot2.cdG().equals(jtq.jQs)) {
            this.cyP.c((ljk)kot2);
        }
        if (kot2.fa() == 28 && kot2.cdG().equals(jtq.jQs)) {
            this.efI = (iqt)kot2;
        } else if (kot2.fa() == 12 && kot2.cdG().equals("spenefett.worldbuilder.SFWorldbuilderModuleManager") && kot2.cdH().equals(jtq.jQs)) {
            this.gcl.b(kot2);
        }
    }

    private void alo() {
        String string = "";
        bkm bkm2 = this.alp();
        if (bkm2 != null) {
            string = string + bkm2.Pm();
            if (act.agr != null) {
                kof kof2 = this.gcl.br(act.agr);
                if (kof2 != null && kof2 instanceof gqn) {
                    int n2;
                    gqn gqn2 = (gqn)kof2;
                    String string2 = gqn2.big();
                    if (string2 != null && (n2 = string2.lastIndexOf("/")) > 0) {
                        string2 = string2.substring(n2 + 1);
                    }
                    if (gqn2.bic()) {
                        string2 = "MultiSel " + gqn2.bih().size() + " objects :";
                        n2 = 1;
                        for (int i2 = gqn2.bih().size() - 1; i2 >= 0; --i2) {
                            int n3;
                            kof kof3 = (kof)gqn2.bih().get(i2);
                            String string3 = kof3.getObjectDescriptionFilename();
                            if (string3 != null && (n3 = string3.lastIndexOf("/")) > 0) {
                                string3 = string3.substring(n3 + 1);
                            }
                            if (n2 == 0) {
                                string2 = string2 + ",";
                            }
                            string2 = string3 != null ? string2 + string3 : string2 + "null";
                            n2 = 0;
                        }
                    }
                    bkm2.dY(string2);
                } else if (kof2 != null && kof2 instanceof izh) {
                    int n4;
                    String string4 = kof2.getObjectDescriptionFilename();
                    if (string4 != null && (n4 = string4.lastIndexOf("/")) > 0) {
                        string4 = string4.substring(n4 + 1);
                    }
                    bkm2.dY(string4);
                }
            } else {
                bkm2.dY("none");
            }
        }
        act.bz(string);
    }

    public void a(kof kof2) {
        this.gcl.a(kof2);
    }

    public void bs(SFGUID sFGUID) {
        this.gcl.bs(sFGUID);
    }

    public void a(egv egv2) {
        this.gcl.a(egv2);
    }

    public void a(jad jad2) {
        this.gcl.a(jad2);
    }

    public void dc(SFGUID sFGUID) {
        this.gcl.bv(sFGUID);
    }

    public void eS(SFGUID sFGUID) {
        this.gcl.bw(sFGUID);
    }

    public Map yw() {
        return this.gcl.yw();
    }

    public kof br(SFGUID sFGUID) {
        return this.gcl.br(sFGUID);
    }

    private bkm alp() {
        return (bkm)this.gcl.br(bvd.cVT);
    }

    public egv eh(int n2) {
        return this.gcl.eh(n2);
    }
}

