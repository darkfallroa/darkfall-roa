// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Set;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFMinimapGeneratorWorker$LevelMinimapStates;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class agp
extends esw
implements lct {
    private String av = "^[a-zA-Z][a-fA-F]{0,1}[0-9]{2}.xml$";
    private boolean avb = false;
    private String[] avc = new String[]{"a08"};
    private int avd = -1;
    private int ave = 768;
    private boolean TakeWireframScreens = false;
    private boolean TakeISOScreens = false;
    private boolean LoadNeighbours = false;
    private boolean ReplaceWaterShaders = false;
    public static Set avf = kvs.cgA();
    private SFMinimapGeneratorWorker$LevelMinimapStates avg = SFMinimapGeneratorWorker$LevelMinimapStates.READY;
    private double avh;
    private SFGUID anu;
    private Set avi = kvs.cgA();

    @Override
    public void initialize() {
        bkm bkm2 = (bkm)this.MessageDelegator.br(bvd.cVT);
        assert (bkm2 != null);
        this.anu = bkm2.Pk();
        assert (this.anu != null);
        assert (this.avc != null && this.avc.length > 0);
        this.s(this.ave, this.ave);
        this.vD();
        this.avg = SFMinimapGeneratorWorker$LevelMinimapStates.START;
    }

    private void s(int n2, int n3) {
        hip.idk = n2;
        hip.idl = n3;
        if (act.afX != null) {
            act.afX.oa();
        }
        dur dur2 = (dur)this.MessageDelegator.eg(3);
        dur2.i(this.getGUID());
        dur2.oX(64);
        dur2.oY(hip.idk);
        dur2.oZ(hip.idl);
        this.MessageDelegator.a(dur2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.avg == SFMinimapGeneratorWorker$LevelMinimapStates.START) {
            if (!this.vC()) {
                this.MessageDelegator.bv(this.GUID);
            }
            this.avg = this.avi.size() == 0 ? SFMinimapGeneratorWorker$LevelMinimapStates.LEVEL_LOADED : SFMinimapGeneratorWorker$LevelMinimapStates.LOADING_LEVEL;
        } else if (this.avg == SFMinimapGeneratorWorker$LevelMinimapStates.LEVEL_LOADED) {
            this.avh = sFGameTime.TotalTime;
            this.avg = SFMinimapGeneratorWorker$LevelMinimapStates.SAFETY_WAIT;
        } else if (this.avg == SFMinimapGeneratorWorker$LevelMinimapStates.SAFETY_WAIT) {
            if (sFGameTime.TotalTime > this.avh + 1.0) {
                if (this.ReplaceWaterShaders) {
                    this.vA();
                    this.avg = SFMinimapGeneratorWorker$LevelMinimapStates.REPLACING_SHADERS;
                } else {
                    this.avg = SFMinimapGeneratorWorker$LevelMinimapStates.SHADERS_REPLACED;
                }
            }
        } else if (this.avg == SFMinimapGeneratorWorker$LevelMinimapStates.SHADERS_REPLACED) {
            this.bV(this.avc[this.avd]);
            this.avg = SFMinimapGeneratorWorker$LevelMinimapStates.TAKE_SCREEN_FROM_TOP;
        } else if (this.avg == SFMinimapGeneratorWorker$LevelMinimapStates.TAKE_SCREEN_FROM_TOP && sFGameTime.TotalTime > this.avh + 1.0) {
            this.avg = SFMinimapGeneratorWorker$LevelMinimapStates.START;
        }
    }

    private void vA() {
        gph gph2 = (gph)this.MessageDelegator.ef(3592);
        gph2.i(this.GUID);
        gph2.c(new SFGUID(0, 0, 0));
        gph2.ey(true);
        this.MessageDelegator.a(gph2);
    }

    private void j(SFGameTime sFGameTime) {
    }

    private void aT(boolean bl2) {
        cxg cxg2 = (cxg)this.MessageDelegator.ef(2054);
        cxg2.i(this.GUID);
        cxg2.ey(false);
        cxg2.mP(false);
        cxg2.ba(bvd.cyr);
        cxg2.mM(1024);
        cxg2.mN(1024);
        if (bl2) {
            dkh.c(0, "SFMinimapGeneratorWorker", "setCameraPerspective() ORTHO Camera");
            cxg2.cs(5000.0f);
            cxg2.mL(2050);
        } else {
            dkh.c(0, "SFMinimapGeneratorWorker", "setCameraPerspective() Perspective Camera");
            cxg2.cs(450.0f);
            cxg2.mL(1026);
        }
        this.MessageDelegator.a(cxg2);
    }

    private void b(SFVector3 sFVector3, SFVector3 sFVector32) {
        this.aT(true);
        SFVector3 sFVector33 = null;
        sFVector33 = hip.lI(this.avc[this.avd]);
        if (sFVector33 == null) {
            dkh.c(0, "SFWorldbuilderLogic", "setupCameraForMinimapScreenshot() CamPos still null!");
            sFVector33 = act.agL;
        }
        sFVector33.add(sFVector3);
        act.agL = sFVector33;
        aka aka2 = (aka)this.MessageDelegator.a(2049, this.GUID, this.anu);
        aka2.dZ(12);
        aka2.setRotation(new jei(sFVector32));
        aka2.setPosition(sFVector33);
        this.MessageDelegator.y(aka2);
    }

    private void vB() {
        for (int i2 = 0; i2 < this.avc.length; ++i2) {
            String string = this.bU(this.avc[i2]);
            if (avf.contains(string)) continue;
            avf.add(string);
            kkc kkc2 = (kkc)this.MessageDelegator.eh(16);
            kkc2.fG(string);
            kkc2.i(this.GUID);
            kkc2.aH(false);
            this.MessageDelegator.a(kkc2);
        }
    }

    private void bR(String string) {
        Object object;
        Object object2;
        Set set = kvs.cgA();
        if (this.LoadNeighbours) {
            int n2;
            object2 = new o(0, 0);
            for (int i2 = 0; i2 < string.length(); ++i2) {
                if (!Character.isDigit(string.charAt(i2))) continue;
                String string2 = string.substring(0, i2);
                String string3 = string.substring(i2, string.length());
                for (n2 = 0; n2 < hip.ilr.length; ++n2) {
                    if (hip.ilr[n2].toLowerCase().equals(string2)) {
                        ((o)object2).a(n2);
                    }
                    if (!hip.ils[n2].equals(string3)) continue;
                    ((o)object2).b(n2);
                }
                break;
            }
            object = new int[]{-1, -1, 0, -1, 1, -1, -1, 0, 0, 0, 1, 0, -1, 1, 0, 1, 1, 1};
            for (int i3 = 0; i3 < 9; ++i3) {
                int n3 = ((o)object2).getX() + object[i3 * 2 + 0];
                n2 = ((o)object2).getY() + object[i3 * 2 + 1];
                if (n3 < 0 || n3 >= 32 || n2 < 0 || n2 >= 32) continue;
                String string4 = (hip.ilr[n3] + hip.ils[n2]).toLowerCase();
                set.add(this.bU(string4));
            }
        } else {
            set.add(this.bU(string));
        }
        object2 = kvs.cgy();
        for (String string5 : avf) {
            if (set.contains(string5)) continue;
            object2.add(string5);
        }
        object = object2.iterator();
        while (object.hasNext()) {
            String string6 = (String)object.next();
            this.bT(string6);
        }
        for (String string7 : set) {
            this.bS(string7);
        }
    }

    private void bS(String string) {
        if (avf.contains(string)) {
            return;
        }
        kkc kkc2 = (kkc)this.MessageDelegator.eh(16);
        kkc2.fG(string);
        kkc2.i(this.GUID);
        kkc2.aH(true);
        this.MessageDelegator.a(kkc2);
        this.avi.add(string);
    }

    private void bT(String string) {
        avf.remove(string);
        dia dia2 = (dia)this.MessageDelegator.ef(1036);
        dia2.i(this.GUID);
        dia2.c(new SFGUID(0, 0, 0));
        dia2.nV(1);
        dia2.fG(string);
        this.MessageDelegator.a(dia2);
    }

    private boolean vC() {
        ++this.avd;
        if (this.avd == this.avc.length) {
            return false;
        }
        this.b(new SFVector3(512.0f, 4000.0f, 512.0f), new SFVector3(1.5707963267948966, Math.PI, 0.0));
        this.bR(this.avc[this.avd]);
        return true;
    }

    private String bU(String string) {
        if (this.avb) {
            return "empty/" + string + "_empty.lvl";
        }
        return string + ".lvl";
    }

    private void bV(String string) {
        dkh.c(0, this.getClass().getName(), "sendRenderRequest() : Taking scr");
        amn amn2 = new amn();
        amn2.setType(2);
        amn2.y(SFGUID.DUMMY_GUID);
        amn2.i(SFGUID.DUMMY_GUID);
        amn2.setPrefix("minimap_" + string + ".bmp");
        amn2.setDirectory(hip.igT + "/" + "screenshots/");
        amn2.bk(true);
        this.MessageDelegator.a(amn2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 524) {
            jna jna2 = (jna)sFResponseBase;
            if (jna2.getResult() == 0 && jna2.bSv()) {
                pd pd2 = (pd)this.MessageDelegator.ef(524);
                pd2.i(this.GUID);
                pd2.bH(2);
                pd2.a(jna2.Jr());
                this.MessageDelegator.a(pd2);
                this.avg = SFMinimapGeneratorWorker$LevelMinimapStates.LEVEL_LOADED;
            }
        } else if (sFResponseBase.azW() == 5632) {
            this.avg = SFMinimapGeneratorWorker$LevelMinimapStates.SHADERS_REPLACED;
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.aFn() == 8) {
            csa csa2 = (csa)sFResourceResponseBase;
            String string = csa2.ajk().toLowerCase();
            if (this.avi.contains(string)) {
                this.avi.remove(string);
                avf.add(string);
            }
            if (this.avi.size() == 0) {
                this.avg = SFMinimapGeneratorWorker$LevelMinimapStates.LEVEL_LOADED;
            }
            if (csa2.getResult() != 0) {
                dkh.c(5, this.getClass().getName(), "receiveResourceResponse() : failed to assemble level" + csa2.ajk());
            }
        }
    }

    private void vD() {
        int n2;
        int n3;
        Set set = kvs.cgA();
        for (n3 = 0; n3 < this.avc.length; ++n3) {
            set.add(this.avc[n3].toLowerCase());
        }
        n3 = 0;
        int n4 = 0;
        int n5 = 1;
        ArrayList arrayList = kvs.cgy();
        for (n2 = 0; n2 < 1024; ++n2) {
            String string = hip.ilr[n3] + hip.ils[n4];
            if (set.contains(string = string.toLowerCase())) {
                arrayList.add(string);
            }
            if ((n4 += n5) == 32) {
                n5 = -1;
                ++n3;
                n4 = 31;
            }
            if (n4 != -1) continue;
            n5 = 1;
            ++n3;
            n4 = 0;
        }
        this.avc = arrayList.toArray(this.avc);
        n2 = 0;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.aT(false);
        ArrayList arrayList = kvs.cgy();
        for (String string : avf) {
            arrayList.add(string);
        }
        for (String string : arrayList) {
            this.bT(string);
        }
        dkh.c(0, "SFMinimapGeneratorWorker", "cleanUp() DONE!");
    }

    public void e(String[] stringArray) {
        this.avc = stringArray;
    }

    public boolean vE() {
        return this.TakeISOScreens;
    }

    public void aU(boolean bl2) {
        this.TakeISOScreens = bl2;
    }

    public boolean vF() {
        return this.TakeWireframScreens;
    }

    public void aV(boolean bl2) {
        this.TakeWireframScreens = bl2;
    }

    public boolean vG() {
        return this.avb;
    }

    public void aW(boolean bl2) {
        this.avb = bl2;
    }

    public int vH() {
        return this.ave;
    }

    public void dH(int n2) {
        this.ave = n2;
    }

    public boolean vI() {
        return this.LoadNeighbours;
    }

    public void aX(boolean bl2) {
        this.LoadNeighbours = bl2;
    }

    public boolean vJ() {
        return this.ReplaceWaterShaders;
    }

    public void aY(boolean bl2) {
        this.ReplaceWaterShaders = bl2;
    }
}

