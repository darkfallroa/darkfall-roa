// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.logicobject.worldbuilder;

import java.util.ArrayList;
import java.util.Set;
import spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFMinimapGeneratorWorker$LevelMinimapStates;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class SFMinimapGeneratorWorker
extends cgf
implements cgj {
    private String axy = "^[a-zA-Z][a-fA-F]{0,1}[0-9]{2}.xml$";
    private boolean axz = false;
    private String[] aya = new String[]{"a08"};
    private int ayb = -1;
    private int ayc = 768;
    private boolean TakeWireframScreens = false;
    private boolean TakeISOScreens = false;
    private boolean LoadNeighbours = false;
    private boolean ReplaceWaterShaders = false;
    public static Set ayd = ner.rzl();
    private SFMinimapGeneratorWorker$LevelMinimapStates aye = SFMinimapGeneratorWorker$LevelMinimapStates.READY;
    private double ayf;
    private SFGUID ayg;
    private Set ayh = ner.rzl();

    @Override
    public void initialize() {
        aev aev2 = (aev)this.MessageDelegator.aad(net.boyu);
        assert (aev2 != null);
        this.ayg = aev2.ajr();
        assert (this.ayg != null);
        assert (this.aya != null && this.aya.length > 0);
        this.aig();
        this.aye = SFMinimapGeneratorWorker$LevelMinimapStates.START;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.aye == SFMinimapGeneratorWorker$LevelMinimapStates.START) {
            if (!this.aif()) {
                this.MessageDelegator.aoi(this.GUID);
            }
            this.aye = this.ayh.size() == 0 ? SFMinimapGeneratorWorker$LevelMinimapStates.LEVEL_LOADED : SFMinimapGeneratorWorker$LevelMinimapStates.LOADING_LEVEL;
        } else if (this.aye == SFMinimapGeneratorWorker$LevelMinimapStates.LEVEL_LOADED) {
            this.ayf = sFGameTime.TotalTime;
            this.aye = SFMinimapGeneratorWorker$LevelMinimapStates.SAFETY_WAIT;
        } else if (this.aye == SFMinimapGeneratorWorker$LevelMinimapStates.SAFETY_WAIT) {
            if (sFGameTime.TotalTime > this.ayf + 1.0) {
                if (this.ReplaceWaterShaders) {
                    this.aid();
                    this.aye = SFMinimapGeneratorWorker$LevelMinimapStates.REPLACING_SHADERS;
                } else {
                    this.aye = SFMinimapGeneratorWorker$LevelMinimapStates.SHADERS_REPLACED;
                }
            }
        } else if (this.aye == SFMinimapGeneratorWorker$LevelMinimapStates.SHADERS_REPLACED) {
            this.abq(this.aya[this.ayb]);
            this.aye = SFMinimapGeneratorWorker$LevelMinimapStates.TAKE_SCREEN_FROM_TOP;
        } else if (this.aye == SFMinimapGeneratorWorker$LevelMinimapStates.TAKE_SCREEN_FROM_TOP && sFGameTime.TotalTime > this.ayf + 1.0) {
            this.aye = SFMinimapGeneratorWorker$LevelMinimapStates.START;
        }
    }

    private void aid() {
        mnp mnp2 = (mnp)this.MessageDelegator.aae(3592);
        mnp2.blu(this.GUID);
        mnp2.ahm(new SFGUID(0, 0, 0));
        mnp2.bjk(true);
        this.MessageDelegator.aaa(mnp2);
    }

    private void aam(SFGameTime sFGameTime) {
    }

    private void aar(boolean bl) {
        mha mha2 = (mha)this.MessageDelegator.aae(2054);
        mha2.blu(this.GUID);
        mha2.bjk(false);
        mha2.avf(false);
        mha2.bgk(net.bbr);
        int n = Math.min(SFDarkfallConfig.bpja, SFDarkfallConfig.bpjb);
        mha2.dph(1024 * SFDarkfallConfig.bpja / n);
        mha2.dpi(1024 * SFDarkfallConfig.bpjb / n);
        if (bl) {
            nhv.aav(0, "SFMinimapGeneratorWorker", "setCameraPerspective() ORTHO Camera");
            mha2.aoe(5000.0f);
            mha2.dpg(2050);
        } else {
            nhv.aav(0, "SFMinimapGeneratorWorker", "setCameraPerspective() Perspective Camera");
            mha2.aoe(450.0f);
            mha2.dpg(1026);
        }
        this.MessageDelegator.aaa(mha2);
    }

    private void aaa(SFVector3 sFVector3, SFVector3 sFVector32) {
        this.aar(true);
        SFVector3 sFVector33 = null;
        sFVector33 = SFDarkfallConfig.bqr(this.aya[this.ayb]);
        if (sFVector33 == null) {
            nhv.aav(0, "SFWorldbuilderLogic", "setupCameraForMinimapScreenshot() CamPos still null!");
            sFVector33 = SFWorldbuilderGlobals.bvxf;
        }
        sFVector33.add(sFVector3);
        SFWorldbuilderGlobals.bvxf = sFVector33;
        equ equ2 = (equ)this.MessageDelegator.aap(2049, this.GUID, this.ayg);
        equ2.cjg(12);
        equ2.setRotation(new nir(sFVector32));
        equ2.setPosition(sFVector33);
        this.MessageDelegator.abg(equ2);
    }

    private void aie() {
        for (int i = 0; i < this.aya.length; ++i) {
            String string = this.abp(this.aya[i]);
            if (ayd.contains(string)) continue;
            ayd.add(string);
            mph mph2 = (mph)this.MessageDelegator.aag(16);
            mph2.bmn(string);
            mph2.blu(this.GUID);
            mph2.bnt(false);
            this.MessageDelegator.aaa(mph2);
        }
    }

    private void abm(String string) {
        Object object;
        Object object2;
        Set set2 = ner.rzl();
        if (this.LoadNeighbours) {
            int n;
            object2 = new ngk(0, 0);
            for (int i = 0; i < string.length(); ++i) {
                if (!Character.isDigit(string.charAt(i))) continue;
                String string2 = string.substring(0, i);
                String string3 = string.substring(i, string.length());
                for (n = 0; n < SFDarkfallConfig.bqaz.length; ++n) {
                    if (SFDarkfallConfig.bqaz[n].toLowerCase().equals(string2)) {
                        ((ngk)object2).dlh(n);
                    }
                    if (!SFDarkfallConfig.bqba[n].equals(string3)) continue;
                    ((ngk)object2).dli(n);
                }
                break;
            }
            object = new int[]{-1, -1, 0, -1, 1, -1, -1, 0, 0, 0, 1, 0, -1, 1, 0, 1, 1, 1};
            for (int i = 0; i < 9; ++i) {
                int n2 = ((ngk)object2).qdc() + object[i * 2 + 0];
                n = ((ngk)object2).qdd() + object[i * 2 + 1];
                if (n2 < 0 || n2 >= 32 || n < 0 || n >= 32) continue;
                String string4 = (SFDarkfallConfig.bqaz[n2] + SFDarkfallConfig.bqba[n]).toLowerCase();
                set2.add(this.abp(string4));
            }
        } else {
            set2.add(this.abp(string));
        }
        object2 = ner.rzj();
        for (String string5 : ayd) {
            if (set2.contains(string5)) continue;
            object2.add(string5);
        }
        object = object2.iterator();
        while (object.hasNext()) {
            String string6 = (String)object.next();
            this.abo(string6);
        }
        for (String string7 : set2) {
            this.abn(string7);
        }
    }

    private void abn(String string) {
        if (ayd.contains(string)) {
            return;
        }
        mph mph2 = (mph)this.MessageDelegator.aag(16);
        mph2.bmn(string);
        mph2.blu(this.GUID);
        mph2.bnt(true);
        this.MessageDelegator.aaa(mph2);
        this.ayh.add(string);
    }

    private void abo(String string) {
        ayd.remove(string);
        miv miv2 = (miv)this.MessageDelegator.aae(1036);
        miv2.blu(this.GUID);
        miv2.ahm(new SFGUID(0, 0, 0));
        miv2.dqh(1);
        miv2.blx(string);
        this.MessageDelegator.aaa(miv2);
    }

    private boolean aif() {
        ++this.ayb;
        if (this.ayb == this.aya.length) {
            return false;
        }
        this.aaa(new SFVector3(512.0f, 4000.0f, 512.0f), new SFVector3(1.5707963267948966, Math.PI, 0.0));
        this.abm(this.aya[this.ayb]);
        return true;
    }

    private String abp(String string) {
        if (this.axz) {
            return "empty/" + string + "_empty.lvl";
        }
        return string + ".lvl";
    }

    private void abq(String string) {
        nhv.aav(0, this.getClass().getName(), "sendRenderRequest() : Taking scr, " + SFDarkfallConfig.bpja + "x" + SFDarkfallConfig.bpjb + " - the tile is the centred square of the shot");
        mfd mfd2 = new mfd();
        mfd2.setType(2);
        mfd2.blt(SFGUID.DUMMY_GUID);
        mfd2.blu(SFGUID.DUMMY_GUID);
        mfd2.blr("minimap_" + string + ".bmp");
        String string2 = SFDarkfallConfig.bprh + "/screenshots/";
        new lqo(string2).mkdirs();
        mfd2.blq(string2);
        mfd2.bjz(true);
        this.MessageDelegator.aab(mfd2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 524) {
            msp msp2 = (msp)sFResponseBase;
            if (msp2.kph() == 0 && msp2.hvo()) {
                mly mly2 = (mly)this.MessageDelegator.aae(524);
                mly2.blu(this.GUID);
                mly2.dsr(2);
                mly2.bll(msp2.gau());
                this.MessageDelegator.aaa(mly2);
                this.aye = SFMinimapGeneratorWorker$LevelMinimapStates.LEVEL_LOADED;
            }
        } else if (sFResponseBase.roa() == 5632) {
            this.aye = SFMinimapGeneratorWorker$LevelMinimapStates.SHADERS_REPLACED;
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.rnu() == 8) {
            mqi mqi2 = (mqi)sFResourceResponseBase;
            String string = mqi2.rnq().toLowerCase();
            if (this.ayh.contains(string)) {
                this.ayh.remove(string);
                ayd.add(string);
            }
            if (this.ayh.size() == 0) {
                this.aye = SFMinimapGeneratorWorker$LevelMinimapStates.LEVEL_LOADED;
            }
            if (mqi2.rnr() != 0) {
                nhv.aav(5, this.getClass().getName(), "receiveResourceResponse() : failed to assemble level" + mqi2.rnq());
            }
        }
    }

    private void aig() {
        int n;
        int n2;
        Set set2 = ner.rzl();
        for (n2 = 0; n2 < this.aya.length; ++n2) {
            set2.add(this.aya[n2].toLowerCase());
        }
        n2 = 0;
        int n3 = 0;
        int n4 = 1;
        ArrayList arrayList = ner.rzj();
        for (n = 0; n < 1024; ++n) {
            Object object = SFDarkfallConfig.bqaz[n2] + SFDarkfallConfig.bqba[n3];
            if (set2.contains(object = ((String)object).toLowerCase())) {
                arrayList.add(object);
            }
            if ((n3 += n4) == 32) {
                n4 = -1;
                ++n2;
                n3 = 31;
            }
            if (n3 != -1) continue;
            n4 = 1;
            ++n2;
            n3 = 0;
        }
        this.aya = arrayList.toArray(this.aya);
        n = 0;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.aar(false);
        ArrayList arrayList = ner.rzj();
        for (String string : ayd) {
            arrayList.add(string);
        }
        for (String string : arrayList) {
            this.abo(string);
        }
        nhv.aav(0, "SFMinimapGeneratorWorker", "cleanUp() DONE!");
    }

    public void aab(String[] stringArray) {
        this.aya = stringArray;
    }

    public boolean aih() {
        return this.TakeISOScreens;
    }

    public void aas(boolean bl) {
        this.TakeISOScreens = bl;
    }

    public boolean aii() {
        return this.TakeWireframScreens;
    }

    public void aat(boolean bl) {
        this.TakeWireframScreens = bl;
    }

    public boolean aij() {
        return this.axz;
    }

    public void aau(boolean bl) {
        this.axz = bl;
    }

    public int aik() {
        return this.ayc;
    }

    public void ach(int n) {
        this.ayc = n;
    }

    public boolean ail() {
        return this.LoadNeighbours;
    }

    public void aav(boolean bl) {
        this.LoadNeighbours = bl;
    }

    public boolean aim() {
        return this.ReplaceWaterShaders;
    }

    public void aaw(boolean bl) {
        this.ReplaceWaterShaders = bl;
    }
}

