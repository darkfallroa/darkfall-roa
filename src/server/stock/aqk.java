// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aqk
extends esw {
    private static final boolean bX = true;
    private final float aOL = 1.0f;
    private final float aOM = 0.9f;
    private final float aON = 0.625f;
    private final float aOO = 2.5f;
    private double aOP;
    private boolean aOQ;
    private boolean aOR;
    private double aOS;
    private double aOT;
    private Map aOU = kvs.cgz();
    private ayd aOV;
    private static final double aOW = 1.0;
    private static final double aOX = -1.0;
    private static final double aOY = -2.0;
    private static final double aOZ = 3.0;
    SFGameTime CurrentTime = null;

    @Override
    public void initialize() {
        this.BE();
    }

    public void doTick(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
        this.l(sFGameTime);
    }

    public void BD() {
        this.bt(true);
        for (lxz lxz2 : this.aOU.values()) {
            this.a(lxz2, 0.6f);
        }
    }

    private void l(SFGameTime sFGameTime) {
        double d2 = 50400.0 + sFGameTime.TotalTime * hip.ikP;
        double d3 = d2 % 86400.0;
        double d4 = d3 / 86400.0;
        if (d4 >= 0.0 && d4 < 0.2) {
            float f2;
            this.aOP = 2.5;
            this.bt(false);
            if (d4 > 0.16) {
                if (this.aOV.Gy() && !this.aOQ) {
                    this.aOQ = true;
                    this.aOS = sFGameTime.TotalTime;
                    this.aOT = this.aOS + 1800.0 / hip.ikP;
                    this.aOR = true;
                    this.aOV.bL(1.0f);
                }
                if (this.aOQ) {
                    if (sFGameTime.TotalTime > this.aOT) {
                        this.aOV.bL(0.0f);
                        this.aOQ = false;
                        this.aOV.bT(false);
                    } else {
                        f2 = (float)((this.aOT - sFGameTime.TotalTime) / (this.aOT - this.aOS));
                        this.aOV.bL(f2);
                    }
                }
            } else if (d4 > 0.015) {
                if (!this.aOV.Gy()) {
                    this.aOQ = true;
                    this.aOS = sFGameTime.TotalTime;
                    this.aOT = this.aOS + 1800.0 / hip.ikP;
                    this.aOR = true;
                    this.aOV.bL(0.0f);
                    this.aOV.bT(true);
                }
                if (this.aOQ) {
                    if (sFGameTime.TotalTime > this.aOT) {
                        this.aOV.bL(1.0f);
                        this.aOQ = false;
                    } else {
                        f2 = (float)((sFGameTime.TotalTime - this.aOS) / (this.aOT - this.aOS));
                        this.aOV.bL(f2);
                    }
                }
            }
        } else {
            if (this.aOV.Gy()) {
                this.aOV.bT(false);
            }
            this.aOP = 0.625;
            this.bt(true);
        }
        for (lxz lxz2 : this.aOU.values()) {
            double d5 = d4;
            if (lxz2.jeK.ch() == SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SUN || lxz2.jeK.ch() == SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_BLUE) {
                d5 = d4 >= 0.0 && d4 < 0.2 ? d4 * this.aOP : 0.5 + (d4 - 0.2) * this.aOP;
            }
            this.a(lxz2, d5);
        }
    }

    private void a(lxz lxz2, double d2) {
        SFVector3 sFVector3 = new SFVector3(lxz2.dxS);
        sFVector3.multiply((float)d2);
        jei jei2 = new jei(sFVector3);
        jei2.P(lxz2.lBs);
        lxz2.jeK.i(jei2);
        sFVector3 = new SFVector3(lxz2.lBu);
        sFVector3.multiply((float)d2);
        jei2 = new jei(sFVector3);
        lxz2.jeK.j(jei2);
    }

    private void bt(boolean bl2) {
        if (bl2) {
            lxz lxz2 = (lxz)this.aOU.get((Object)SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SUN);
            if (lxz2 == null) {
                return;
            }
            lxz2.jeK.bA(1.0f);
            lxz2 = (lxz)this.aOU.get((Object)SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_BLUE);
            if (lxz2 == null) {
                return;
            }
            lxz2.jeK.bA(0.9f);
            return;
        }
        lxz lxz3 = (lxz)this.aOU.get((Object)SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SUN);
        if (lxz3 == null) {
            return;
        }
        lxz3.jeK.bA(0.9f);
        lxz3 = (lxz)this.aOU.get((Object)SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_BLUE);
        if (lxz3 == null) {
            return;
        }
        lxz3.jeK.bA(1.0f);
    }

    private void BE() {
        double d2 = Math.PI * 2;
        jei jei2 = new jei(new SFVector3(0.0, (double)0.1f, 1.5707963267948966));
        jei jei3 = new jei(new SFVector3(0.0, (double)-0.1f, 1.5707963267948966));
        jei jei4 = new jei(new SFVector3(0.0, 4.084070449666731, 1.0));
        jei jei5 = new jei(new SFVector3(0.0, 1.5707963267948966, 0.0));
        SFVector3 sFVector3 = new SFVector3(0.0, 0.0, Math.PI * 2);
        SFVector3 sFVector32 = new SFVector3(0.0, 0.0, Math.PI * -2);
        SFVector3 sFVector33 = new SFVector3(0.0, 0.0, Math.PI * -4);
        SFVector3 sFVector34 = new SFVector3(0.0, 0.0, Math.PI * 6);
        SFVector3 sFVector35 = new SFVector3(0.0f, 0.0f, 0.0f);
        SFVector3 sFVector36 = new SFVector3(3.0f, 0.0f, 1.0f);
        SFVector3 sFVector37 = new SFVector3(0.0f, 5.0f, 0.3f);
        SFVector3 sFVector38 = new SFVector3(2.0f, 0.0f, 1.0f);
        sFVector36.multiply((float)Math.PI * 2);
        sFVector37.multiply((float)Math.PI * 2);
        sFVector38.multiply((float)Math.PI * 2);
        SFVector3 sFVector39 = new SFVector3(0.0f, 350.0f, 0.0f);
        SFVector3 sFVector310 = new SFVector3(0.0f, 150.0f, 0.0f);
        SFVector3 sFVector311 = new SFVector3(0.0f, 300.0f, 0.0f);
        SFVector3 sFVector312 = new SFVector3(0.0f, 300.0f, 0.0f);
        lxz lxz2 = new lxz(this, this.BF(), jei2, sFVector3, sFVector35, sFVector39);
        this.aOU.put(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SUN, lxz2);
        lxz2 = new lxz(this, this.BG(), jei3, sFVector32, sFVector36, sFVector310);
        this.aOU.put(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_BLUE, lxz2);
        lxz2 = new lxz(this, this.BH(), jei4, sFVector33, sFVector37, sFVector311);
        this.aOU.put(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_RED, lxz2);
        lxz2 = new lxz(this, this.BI(), jei5, sFVector34, sFVector38, sFVector312);
        this.aOU.put(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_GHOST, lxz2);
        this.aOV = new ayd();
        this.MessageDelegator.a(this.aOV);
    }

    private gbc a(SFEnvironmentObjectTypes sFEnvironmentObjectTypes, SFGUID sFGUID) {
        gbc gbc2 = null;
        gbc2 = !ejd.b(sFEnvironmentObjectTypes) ? new gbc(sFEnvironmentObjectTypes) : (gbc)this.MessageDelegator.br(sFGUID);
        if (gbc2 == null) {
            assert (false) : "Could not find Planet = " + (Object)((Object)sFEnvironmentObjectTypes);
            return null;
        }
        return gbc2;
    }

    private gbc BF() {
        gbc gbc2 = this.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SUN, bvd.cYM);
        gbc2.setGUID(bvd.cYM);
        SFColorRGBA sFColorRGBA = new SFColorRGBA(1.0f, 0.8f, 0.5f, 1.0f);
        gbc2.setActive(true);
        gbc2.setVisible(true);
        gbc2.bD(1.0f);
        gbc2.bA(1.0f);
        gbc2.g(sFColorRGBA);
        gbc2.jY(true);
        gbc2.i(sFColorRGBA);
        gbc2.F(new SFVector3(0.0f, 350.0f, 0.0f));
        gbc2.k(new jei());
        gbc2.H(new SFVector3());
        gbc2.K(new SFVector3());
        gbc2.bz(1500.0f);
        gbc2.G(new SFVector3(2.1f, 0.0f, 3.21f));
        gbc2.J(new SFVector3());
        gbc2.setObjectDescriptionFilename("planets\\sun.xml");
        gbc2.I(new SFVector3());
        gbc2.setXMLName("planets\\sun.xml");
        if (!gbc2.isInitialized()) {
            this.MessageDelegator.a(gbc2);
        }
        return gbc2;
    }

    private gbc BG() {
        gbc gbc2 = this.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_BLUE, bvd.cYN);
        gbc2.setGUID(bvd.cYN);
        SFColorRGBA sFColorRGBA = new SFColorRGBA(0.0f, 0.0f, 1.0f, 1.0f);
        gbc2.setActive(true);
        gbc2.setVisible(true);
        gbc2.bD(1.0f);
        gbc2.bA(0.19f);
        gbc2.g(sFColorRGBA);
        gbc2.jY(true);
        gbc2.i(sFColorRGBA);
        gbc2.F(new SFVector3(0.0f, 150.0f, 0.0f));
        gbc2.k(new jei());
        gbc2.H(new SFVector3());
        gbc2.K(new SFVector3(0.04f, 0.0f, 0.0f));
        gbc2.bz(200.0f);
        gbc2.G(new SFVector3(0.73f, 0.0f, 0.0f));
        gbc2.J(new SFVector3(0.0f, 0.0f, 0.021f));
        gbc2.setObjectDescriptionFilename("planets/blue_moon.xml");
        gbc2.I(new SFVector3(0.0, 0.0, Math.PI));
        gbc2.setXMLName("planets/blue_moon.xml");
        if (!gbc2.isInitialized()) {
            this.MessageDelegator.a(gbc2);
        }
        return gbc2;
    }

    private gbc BH() {
        gbc gbc2 = this.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_RED, bvd.cYO);
        gbc2.setGUID(bvd.cYO);
        SFColorRGBA sFColorRGBA = new SFColorRGBA(1.0f, 0.0f, 0.0f, 1.0f);
        gbc2.setActive(true);
        gbc2.setVisible(true);
        gbc2.bD(1.0f);
        gbc2.bA(0.25f);
        gbc2.g(sFColorRGBA);
        gbc2.jY(true);
        gbc2.i(sFColorRGBA);
        gbc2.F(new SFVector3(0.0f, 300.0f, 0.0f));
        gbc2.k(new jei());
        gbc2.H(new SFVector3(1.05f, 1.74f, 3.2f));
        gbc2.K(new SFVector3(-0.03f, 0.0f, 0.0f));
        gbc2.bz(300.0f);
        gbc2.G(new SFVector3(-0.65f, 0.0f, 0.0f));
        gbc2.J(new SFVector3(0.0f, 0.0f, 0.0066f));
        gbc2.setObjectDescriptionFilename("planets/red_moon.xml");
        gbc2.I(new SFVector3());
        gbc2.setXMLName("planets/red_moon.xml");
        if (!gbc2.isInitialized()) {
            this.MessageDelegator.a(gbc2);
        }
        return gbc2;
    }

    private gbc BI() {
        gbc gbc2 = this.a(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_GHOST, bvd.cYP);
        gbc2.setGUID(bvd.cYP);
        SFColorRGBA sFColorRGBA = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
        gbc2.setActive(true);
        gbc2.setVisible(true);
        gbc2.bD(1.0f);
        gbc2.bA(0.19f);
        gbc2.g(sFColorRGBA);
        gbc2.jY(true);
        gbc2.i(sFColorRGBA);
        gbc2.F(new SFVector3(0.0f, 300.0f, 0.0f));
        gbc2.k(new jei());
        gbc2.H(new SFVector3(3.0f, 0.0f, 1.0f));
        gbc2.K(new SFVector3(0.04f, 0.0f, 0.0f));
        gbc2.bz(300.0f);
        gbc2.G(new SFVector3(0.0f, 0.0f, 1.8f));
        gbc2.J(new SFVector3(0.0f, 0.0f, 0.024f));
        gbc2.setObjectDescriptionFilename("planets/ghost_moon.xml");
        gbc2.I(new SFVector3());
        gbc2.setXMLName("planets/ghost_moon.xml");
        if (!gbc2.isInitialized()) {
            this.MessageDelegator.a(gbc2);
        }
        return gbc2;
    }
}

