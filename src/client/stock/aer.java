// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.environment.SFEnvironment;
import spenefett.gamelogic.framework.object.environment.SFEnvironmentObjectTypes;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aer
extends cgf {
    private static final boolean awz = true;
    private final float axa = 1.0f;
    private final float axb = 0.9f;
    private static final double cjvy = 0.01;
    private final float axc = 0.625f;
    private final float axd = 2.5f;
    private double axe;
    private boolean axf;
    private boolean axg;
    private double axh;
    private double axi;
    private Map axj = ner.rzk();
    private dvr axk;
    private static final double axl = 1.0;
    private static final double axm = -1.0;
    private static final double axn = -2.0;
    private static final double axo = 3.0;
    SFGameTime CurrentTime = null;

    @Override
    public void initialize() {
        this.ahy();
    }

    public void doTick(SFGameTime sFGameTime) {
        this.CurrentTime = sFGameTime;
        this.aal(sFGameTime);
    }

    public void ahx() {
        this.aaq(true);
        for (aes aes2 : this.axj.values()) {
            this.aaa(aes2, 0.6f);
        }
    }

    private void aal(SFGameTime sFGameTime) {
        double d = (double)SFEnvironment.mkc + sFGameTime.TotalTime * SFDarkfallConfig.bpzt;
        double d2 = d % 86400.0;
        double d3 = d2 / 86400.0;
        this.aln(aer.alm(d3));
        if (d3 >= 0.0 && d3 < 0.2) {
            this.axe = 2.5;
            if (d3 > 0.16) {
                if (this.axk.jur() && !this.axf) {
                    this.axf = true;
                    this.axh = sFGameTime.TotalTime;
                    this.axi = this.axh + 1800.0 / SFDarkfallConfig.bpzt;
                    this.axg = true;
                    this.axk.aps(1.0f);
                }
                if (this.axf) {
                    if (sFGameTime.TotalTime > this.axi) {
                        this.axk.aps(0.0f);
                        this.axf = false;
                        this.axk.atr(false);
                    } else {
                        var8_5 = (float)((this.axi - sFGameTime.TotalTime) / (this.axi - this.axh));
                        this.axk.aps(var8_5);
                    }
                }
            } else if (d3 > 0.015) {
                if (!this.axk.jur()) {
                    this.axf = true;
                    this.axh = sFGameTime.TotalTime;
                    this.axi = this.axh + 1800.0 / SFDarkfallConfig.bpzt;
                    this.axg = true;
                    this.axk.aps(0.0f);
                    this.axk.atr(true);
                }
                if (this.axf) {
                    if (sFGameTime.TotalTime > this.axi) {
                        this.axk.aps(1.0f);
                        this.axf = false;
                    } else {
                        var8_5 = (float)((sFGameTime.TotalTime - this.axh) / (this.axi - this.axh));
                        this.axk.aps(var8_5);
                    }
                }
            }
        } else {
            if (this.axk.jur()) {
                this.axk.atr(false);
            }
            this.axe = 0.625;
        }
        for (aes aes2 : this.axj.values()) {
            double d4 = d3;
            if (aes2.axu.jtn() == SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SUN || aes2.axu.jtn() == SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_BLUE) {
                d4 = d3 >= 0.0 && d3 < 0.2 ? d3 * this.axe : 0.5 + (d3 - 0.2) * this.axe;
            }
            this.aaa(aes2, d4);
        }
    }

    private void aaa(aes aes2, double d) {
        SFVector3 sFVector3 = new SFVector3(aes2.axs);
        sFVector3.multiply((float)d);
        nir nir2 = new nir(sFVector3);
        nir2.aco(aes2.axq);
        aes2.axu.abq(nir2);
        sFVector3 = new SFVector3(aes2.axt);
        sFVector3.multiply((float)d);
        nir2 = new nir(sFVector3);
        aes2.axu.abr(nir2);
    }

    private static double alm(double d) {
        double d2 = 0.01;
        if (d >= 0.19 && d <= 0.21000000000000002) {
            return nhd.aai(0.19, 0.21000000000000002, d);
        }
        if (d >= 0.99) {
            return 1.0 - nhd.aai(0.99, 1.01, d);
        }
        if (d <= 0.01) {
            return 1.0 - nhd.aai(-0.01, 0.01, d);
        }
        return d > 0.2 ? 1.0 : 0.0;
    }

    private void aln(double d) {
        float f = (float)Math.round(((double)0.9f + 0.10000002384185791 * d) * 1000.0) / 1000.0f;
        float f2 = (float)Math.round((1.0 - 0.10000002384185791 * d) * 1000.0) / 1000.0f;
        aes aes2 = (aes)this.axj.get((Object)SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SUN);
        if (aes2 == null) {
            return;
        }
        aes2.axu.apq(f);
        aes2 = (aes)this.axj.get((Object)SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_BLUE);
        if (aes2 == null) {
            return;
        }
        aes2.axu.apq(f2);
    }

    private void aaq(boolean bl) {
        if (bl) {
            aes aes2 = (aes)this.axj.get((Object)SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SUN);
            if (aes2 == null) {
                return;
            }
            aes2.axu.apq(1.0f);
            aes2 = (aes)this.axj.get((Object)SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_BLUE);
            if (aes2 == null) {
                return;
            }
            aes2.axu.apq(0.9f);
            return;
        }
        aes aes3 = (aes)this.axj.get((Object)SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SUN);
        if (aes3 == null) {
            return;
        }
        aes3.axu.apq(0.9f);
        aes3 = (aes)this.axj.get((Object)SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_BLUE);
        if (aes3 == null) {
            return;
        }
        aes3.axu.apq(1.0f);
    }

    private void ahy() {
        double d = Math.PI * 2;
        float f = 0.4f;
        nir nir2 = new nir(new SFVector3((double)0.4f, (double)0.1f, 1.5707963267948966));
        nir nir3 = new nir(new SFVector3((double)0.4f, (double)-0.1f, 1.5707963267948966));
        nir nir4 = new nir(new SFVector3(0.0, 4.084070449666731, 1.0));
        nir nir5 = new nir(new SFVector3(0.0, 1.5707963267948966, 0.0));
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
        aes aes2 = new aes(this, this.ahz(), nir2, sFVector3, sFVector35, sFVector39);
        this.axj.put(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SUN, aes2);
        aes2 = new aes(this, this.aia(), nir3, sFVector32, sFVector36, sFVector310);
        this.axj.put(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_BLUE, aes2);
        aes2 = new aes(this, this.aib(), nir4, sFVector33, sFVector37, sFVector311);
        this.axj.put(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_RED, aes2);
        aes2 = new aes(this, this.aic(), nir5, sFVector34, sFVector38, sFVector312);
        this.axj.put(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_GHOST, aes2);
        this.axk = new dvr();
        aes aes3 = aes2 = this.axk.getGUID() != null ? this.MessageDelegator.aad(this.axk.getGUID()) : null;
        if (aes2 instanceof dvr) {
            this.axk = (dvr)((Object)aes2);
        } else {
            this.MessageDelegator.aaa(this.axk);
        }
    }

    private dvq aaa(SFEnvironmentObjectTypes sFEnvironmentObjectTypes, SFGUID sFGUID) {
        dvq dvq2 = null;
        dvq2 = !brk.aac(sFEnvironmentObjectTypes) ? new dvq(sFEnvironmentObjectTypes) : (dvq)this.MessageDelegator.aad(sFGUID);
        if (dvq2 == null) {
            assert (false) : "Could not find Planet = " + String.valueOf((Object)sFEnvironmentObjectTypes);
            return null;
        }
        return dvq2;
    }

    private dvq ahz() {
        dvq dvq2 = this.aaa(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_SUN, net.bpfh);
        dvq2.setGUID(net.bpfh);
        SFColorRGBA sFColorRGBA = new SFColorRGBA(1.0f, 0.8f, 0.5f, 1.0f);
        dvq2.setActive(true);
        dvq2.setVisible(true);
        dvq2.apo(1.0f);
        dvq2.apq(1.0f);
        dvq2.aao(sFColorRGBA);
        dvq2.atq(true);
        dvq2.aan(sFColorRGBA);
        dvq2.agh(new SFVector3(0.0f, 350.0f, 0.0f));
        dvq2.abp(new nir());
        dvq2.agj(new SFVector3());
        dvq2.agf(new SFVector3());
        dvq2.app(1500.0f);
        dvq2.agi(new SFVector3(2.1f, 0.0f, 3.21f));
        dvq2.agg(new SFVector3());
        dvq2.setObjectDescriptionFilename("planets\\sun.xml");
        dvq2.agk(new SFVector3());
        dvq2.setXMLName("planets\\sun.xml");
        if (!dvq2.isInitialized()) {
            this.MessageDelegator.aaa(dvq2);
        }
        return dvq2;
    }

    private dvq aia() {
        dvq dvq2 = this.aaa(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_BLUE, net.bpfi);
        dvq2.setGUID(net.bpfi);
        SFColorRGBA sFColorRGBA = new SFColorRGBA(0, 0, 1, 1);
        dvq2.setActive(true);
        dvq2.setVisible(true);
        dvq2.apo(1.0f);
        dvq2.apq(0.19f);
        dvq2.aao(sFColorRGBA);
        dvq2.atq(true);
        dvq2.aan(sFColorRGBA);
        dvq2.agh(new SFVector3(0.0f, 150.0f, 0.0f));
        dvq2.abp(new nir());
        dvq2.agj(new SFVector3());
        dvq2.agf(new SFVector3(0.04f, 0.0f, 0.0f));
        dvq2.app(200.0f);
        dvq2.agi(new SFVector3(0.73f, 0.0f, 0.0f));
        dvq2.agg(new SFVector3(0.0f, 0.0f, 0.021f));
        dvq2.setObjectDescriptionFilename("planets/blue_moon.xml");
        dvq2.agk(new SFVector3(0.0, 0.0, Math.PI));
        dvq2.setXMLName("planets/blue_moon.xml");
        if (!dvq2.isInitialized()) {
            this.MessageDelegator.aaa(dvq2);
        }
        return dvq2;
    }

    private dvq aib() {
        dvq dvq2 = this.aaa(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_RED, net.bpfj);
        dvq2.setGUID(net.bpfj);
        SFColorRGBA sFColorRGBA = new SFColorRGBA(1.0f, 0.0f, 0.0f, 1.0f);
        dvq2.setActive(true);
        dvq2.setVisible(true);
        dvq2.apo(1.0f);
        dvq2.apq(0.25f);
        dvq2.aao(sFColorRGBA);
        dvq2.atq(true);
        dvq2.aan(sFColorRGBA);
        dvq2.agh(new SFVector3(0.0f, 300.0f, 0.0f));
        dvq2.abp(new nir());
        dvq2.agj(new SFVector3(1.05f, 1.74f, 3.2f));
        dvq2.agf(new SFVector3(-0.03f, 0.0f, 0.0f));
        dvq2.app(300.0f);
        dvq2.agi(new SFVector3(-0.65f, 0.0f, 0.0f));
        dvq2.agg(new SFVector3(0.0f, 0.0f, 0.0066f));
        dvq2.setObjectDescriptionFilename("planets/red_moon.xml");
        dvq2.agk(new SFVector3());
        dvq2.setXMLName("planets/red_moon.xml");
        if (!dvq2.isInitialized()) {
            this.MessageDelegator.aaa(dvq2);
        }
        return dvq2;
    }

    private dvq aic() {
        dvq dvq2 = this.aaa(SFEnvironmentObjectTypes.ENVIRONMENT_TYPE_MOON_GHOST, net.bpfk);
        dvq2.setGUID(net.bpfk);
        SFColorRGBA sFColorRGBA = new SFColorRGBA(1, 1, 1, 1);
        dvq2.setActive(true);
        dvq2.setVisible(true);
        dvq2.apo(1.0f);
        dvq2.apq(0.19f);
        dvq2.aao(sFColorRGBA);
        dvq2.atq(true);
        dvq2.aan(sFColorRGBA);
        dvq2.agh(new SFVector3(0.0f, 300.0f, 0.0f));
        dvq2.abp(new nir());
        dvq2.agj(new SFVector3(3.0f, 0.0f, 1.0f));
        dvq2.agf(new SFVector3(0.04f, 0.0f, 0.0f));
        dvq2.app(300.0f);
        dvq2.agi(new SFVector3(0.0f, 0.0f, 1.8f));
        dvq2.agg(new SFVector3(0.0f, 0.0f, 0.024f));
        dvq2.setObjectDescriptionFilename("planets/ghost_moon.xml");
        dvq2.agk(new SFVector3());
        dvq2.setXMLName("planets/ghost_moon.xml");
        if (!dvq2.isInitialized()) {
            this.MessageDelegator.aaa(dvq2);
        }
        return dvq2;
    }
}

