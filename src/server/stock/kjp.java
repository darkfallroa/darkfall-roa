// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class kjp
extends hwv {
    private static final int kxJ = 0;
    private static final int kxK = 1;
    private static final int kxL = 2;
    private static final int kxM = 4;
    private static final int kxN = 5;
    private static final int kxO = 6;
    private static final int kxP = 7;
    private static final int kxQ = 8;
    private static final int kxR = 9;
    private static final int hzq = 10;
    private static final int kxS = 11;
    private static final int kxT = 12;
    private static final int kxU = 13;
    private static final int kxV = 14;
    private static final int kxW = 15;
    private static final int kxX = 16;
    private static final int kxY = 17;
    private static final int kxZ = 18;
    private static final int kya = 19;
    private static final int kyb = 20;
    private static final int kyc = 21;
    private static final int kyd = 22;
    private static final int kye = 23;
    private static final int kyf = 24;
    private static final int kyg = 25;
    protected static final int Iw = 26;
    private static final aan[] kyh = new aan[]{new aan("filename", SFChatCommandParameter$TYPE.STRING, false, eab.eOO)};
    private static final aan[] kyi = new aan[]{new aan("toggle", SFChatCommandParameter$TYPE.BOOLEAN, false, eab.eNT)};
    private static final aan[] hzO = new aan[0];
    private static final aan[] kyj = new aan[]{new aan("DENSITY", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final aan[] kyk = new aan[]{new aan("X", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("Y", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("Z", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final aan[] kyl = new aan[]{new aan("r", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("g", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT), new aan("b", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final aan[] kym = new aan[]{new aan("FOG_END", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final aan[] kyn = new aan[]{new aan("Foat Value", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final aan[] hAa = new aan[]{new aan("Percentage", SFChatCommandParameter$TYPE.FLOAT, false, eab.eNT)};
    private static final ezp[] eH = new ezp[0];
    public static final ahr hAc = new ahr(kjp.class, hwv.iDE, "ChatProxyRenderingEngine", eH, null);
    private boolean Initialized;
    private float kyo = 0.05f;
    private float kyp = 1.0f;
    private SFGUID czy;
    private SFGUID czz;
    private boolean kyq;
    private SFGUID kyr;
    private SFGUID czA;

    private void a(ny ny2) {
        hbe hbe2 = eab.eWM.a(new lns("" + ny2.getResult()));
        this.l(hbe2);
    }

    public kjp() {
        super(hAc);
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 1, "env_fog_end", eab.ePK, kym);
        this.a(SFPlayerAccessLevelType.ADMIN, 9, "env_fog_start", eab.ePK, kym);
        this.a(SFPlayerAccessLevelType.ADMIN, 10, "env_ambient_multiplier", eab.ePK, kym);
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "env_sun", eab.ePK, hzO);
        this.a(SFPlayerAccessLevelType.ADMIN, 7, "env_sun_rot", eab.ePK, kyk);
        this.a(SFPlayerAccessLevelType.ADMIN, 4, "env_meteor_belt", eab.ePK, hzO);
        this.a(SFPlayerAccessLevelType.ADMIN, 24, "env_wind_direction", eab.ePK, kyk);
        this.a(SFPlayerAccessLevelType.ADMIN, 25, "env_wind_speed", eab.ePK, kyj);
        this.a(SFPlayerAccessLevelType.ADMIN, 2, "env_rain", eab.ePK, kyj);
        this.a(SFPlayerAccessLevelType.ADMIN, 8, "env_snow", eab.ePK, kyj);
        this.a(SFPlayerAccessLevelType.ADMIN, 5, "env_stardome", eab.ePK, hzO);
        this.a(SFPlayerAccessLevelType.ADMIN, 13, "env_cloud_color", eab.ePK, kyl);
        this.a(SFPlayerAccessLevelType.ADMIN, 14, "env_atmosphere_color", eab.ePK, kyl);
        this.a(SFPlayerAccessLevelType.ADMIN, 11, "env_cloud_cover", eab.ePK, kyn);
        this.a(SFPlayerAccessLevelType.ADMIN, 12, "env_cloud_thickness", eab.ePK, kyn);
        this.a(SFPlayerAccessLevelType.ADMIN, 15, "env_fog_color", eab.ePK, kyl);
        this.a(SFPlayerAccessLevelType.ADMIN, 16, "env_fog_density", eab.ePK, kyn);
        this.a(SFPlayerAccessLevelType.ADMIN, 17, "env_sun_color", eab.ePK, kyl);
        this.a(SFPlayerAccessLevelType.ADMIN, 18, "env_moon_blue_rot", eab.ePK, kyk);
        this.a(SFPlayerAccessLevelType.ADMIN, 19, "env_moon_red_rot", eab.ePK, kyk);
        this.a(SFPlayerAccessLevelType.ADMIN, 20, "env_moon_ghost_rot", eab.ePK, kyk);
        this.a(SFPlayerAccessLevelType.ADMIN, 6, "env_load", eab.eON, kyh);
        this.a(SFPlayerAccessLevelType.ADMIN, 21, "env_config", eab.eNT, hAa);
        this.a(SFPlayerAccessLevelType.ADMIN, 22, "env_enable", eab.eNT, kyi);
        this.a(SFPlayerAccessLevelType.ADMIN, 23, "env_set", eab.eNT, kyh);
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.byv();
        super.B();
        this.Initialized = false;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 256: {
                this.a((ny)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected void a(int n2, Object[] objectArray, String string) {
        assert (this.Initialized);
        switch (n2) {
            case 0: {
                assert (objectArray.length == 0) : objectArray.length;
                this.ccc();
                return;
            }
            case 7: {
                if (objectArray.length != 3) {
                    return;
                }
                this.x(((koz)objectArray[0]).floatValue(), ((koz)objectArray[1]).floatValue(), ((koz)objectArray[2]).floatValue());
                return;
            }
            case 18: {
                if (objectArray.length != 3) {
                    return;
                }
                this.y(((koz)objectArray[0]).floatValue(), ((koz)objectArray[1]).floatValue(), ((koz)objectArray[2]).floatValue());
                return;
            }
            case 19: {
                if (objectArray.length != 3) {
                    return;
                }
                this.z(((koz)objectArray[0]).floatValue(), ((koz)objectArray[1]).floatValue(), ((koz)objectArray[2]).floatValue());
                return;
            }
            case 20: {
                if (objectArray.length != 3) {
                    return;
                }
                this.A(((koz)objectArray[0]).floatValue(), ((koz)objectArray[1]).floatValue(), ((koz)objectArray[2]).floatValue());
                return;
            }
            case 1: {
                if (objectArray.length != 1) {
                    return;
                }
                this.bv(((koz)objectArray[0]).floatValue());
                return;
            }
            case 9: {
                if (objectArray.length != 1) {
                    return;
                }
                this.bu(((koz)objectArray[0]).floatValue());
                return;
            }
            case 10: {
                if (objectArray.length != 1) {
                    return;
                }
                this.gM(((koz)objectArray[0]).floatValue());
                return;
            }
            case 2: {
                if (objectArray.length != 1) {
                    return;
                }
                this.js(((koz)objectArray[0]).floatValue());
                return;
            }
            case 24: {
                if (objectArray.length != 3) {
                    return;
                }
                this.B(((koz)objectArray[0]).floatValue(), ((koz)objectArray[1]).floatValue(), ((koz)objectArray[2]).floatValue());
                return;
            }
            case 25: {
                if (objectArray.length != 1) {
                    return;
                }
                this.jt(((koz)objectArray[0]).floatValue());
                return;
            }
            case 4: {
                this.ccd();
                return;
            }
            case 5: {
                this.cce();
                return;
            }
            case 6: {
                if (objectArray.length != 1) {
                    return;
                }
                this.qp((String)objectArray[0]);
                return;
            }
            case 8: {
                if (objectArray.length != 1) {
                    return;
                }
                this.ju(((koz)objectArray[0]).floatValue());
                return;
            }
            case 13: {
                if (objectArray.length != 3) {
                    return;
                }
                SFColorRGBA sFColorRGBA = new SFColorRGBA(((koz)objectArray[0]).floatValue(), ((koz)objectArray[1]).floatValue(), ((koz)objectArray[2]).floatValue());
                this.f(sFColorRGBA);
                return;
            }
            case 14: {
                if (objectArray.length != 3) {
                    return;
                }
                SFColorRGBA sFColorRGBA = new SFColorRGBA(((koz)objectArray[0]).floatValue(), ((koz)objectArray[1]).floatValue(), ((koz)objectArray[2]).floatValue());
                this.aa(sFColorRGBA);
                return;
            }
            case 11: {
                if (objectArray.length != 1) {
                    return;
                }
                this.bx(((koz)objectArray[0]).floatValue());
                return;
            }
            case 12: {
                if (objectArray.length != 1) {
                    return;
                }
                this.by(((koz)objectArray[0]).floatValue());
                return;
            }
            case 15: {
                if (objectArray.length != 3) {
                    return;
                }
                SFColorRGBA sFColorRGBA = new SFColorRGBA(((koz)objectArray[0]).floatValue(), ((koz)objectArray[1]).floatValue(), ((koz)objectArray[2]).floatValue());
                this.t(sFColorRGBA);
                return;
            }
            case 16: {
                if (objectArray.length != 1) {
                    return;
                }
                this.dp(((koz)objectArray[0]).floatValue());
                return;
            }
            case 17: {
                if (objectArray.length != 3) {
                    return;
                }
                SFColorRGBA sFColorRGBA = new SFColorRGBA(((koz)objectArray[0]).floatValue(), ((koz)objectArray[1]).floatValue(), ((koz)objectArray[2]).floatValue());
                this.Z(sFColorRGBA);
                return;
            }
            case 22: {
                if (objectArray.length != 1) {
                    return;
                }
                this.nR(((hnz)objectArray[0]).booleanValue());
                return;
            }
            case 23: {
                if (objectArray.length != 1) {
                    return;
                }
                this.qo((String)objectArray[0]);
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    private void qo(String string) {
        fvx fvx2 = new fvx();
        String string2 = "xml-files/object/environment/" + string;
        btu btu2 = new btu();
        btu2.a(string2, fvx2);
        if (fvx2.aWP() == 0) {
            return;
        }
        kod kod2 = (kod)this.MessageDelegator.a(1805, this.GUID, bvd.cYI);
        kod2.kFk = fvx2;
        kod2.kFl = 2.0f;
        this.MessageDelegator.w(kod2);
    }

    private void nR(boolean bl2) {
        kcz kcz2 = (kcz)this.MessageDelegator.a(1804, this.GUID, bvd.cYI);
        kcz2.ioR = bl2;
        this.a(kcz2);
    }

    private void Z(SFColorRGBA sFColorRGBA) {
        assert (this.MessageDelegator != null);
        int n2 = 64;
        ara ara2 = (ara)this.MessageDelegator.a(1797, this.GUID, bvd.cYM);
        ara2.eW(n2);
        ara2.g(sFColorRGBA);
        this.a(ara2);
    }

    private void dp(float f2) {
        assert (this.MessageDelegator != null);
        gce gce2 = (gce)this.MessageDelegator.a(1793, this.GUID, bvd.cYT);
        gce2.dp(f2);
        gce2.kd(64);
        this.MessageDelegator.w(gce2);
    }

    private void t(SFColorRGBA sFColorRGBA) {
        assert (this.MessageDelegator != null);
        gce gce2 = (gce)this.MessageDelegator.a(1793, this.GUID, bvd.cYT);
        gce2.t(sFColorRGBA);
        gce2.kd(4);
        this.MessageDelegator.w(gce2);
    }

    private void by(float f2) {
        cqk cqk2 = (cqk)this.MessageDelegator.a(1795, this.GUID, bvd.cYS);
        cqk2.by(f2);
        cqk2.mf(16);
        this.MessageDelegator.w(cqk2);
    }

    private void bx(float f2) {
        cqk cqk2 = (cqk)this.MessageDelegator.a(1795, this.GUID, bvd.cYS);
        cqk2.bx(f2);
        cqk2.mf(4);
        this.MessageDelegator.w(cqk2);
    }

    private void f(SFColorRGBA sFColorRGBA) {
        cqk cqk2 = (cqk)this.MessageDelegator.a(1795, this.GUID, bvd.cYS);
        cqk2.f(sFColorRGBA);
        cqk2.mf(8);
        this.MessageDelegator.w(cqk2);
    }

    private void aa(SFColorRGBA sFColorRGBA) {
        cqk cqk2 = (cqk)this.MessageDelegator.a(1795, this.GUID, bvd.cYS);
        cqk2.E(sFColorRGBA);
        cqk2.mf(32);
        this.MessageDelegator.w(cqk2);
    }

    private void qp(String string) {
        if (string == null || string.isEmpty()) {
            return;
        }
        if (!(string = string.toLowerCase()).endsWith(".xml")) {
            string = string + ".xml";
        }
        String string2 = hip.igT + "xml-files/objectspace/environment/" + string;
        String string3 = "xml-files/objectspace/environment/" + string;
        if (!new jtz(string2).exists()) {
            return;
        }
        iqx iqx2 = (iqx)this.MessageDelegator.a(11521, this.GUID, bvd.cUQ);
        iqx2.aL(string3);
        this.MessageDelegator.w(iqx2);
    }

    private void x(float f2, float f3, float f4) {
        this.a(f2, f3, f4, bvd.cYM);
    }

    private void y(float f2, float f3, float f4) {
        this.a(f2, f3, f4, bvd.cYN);
    }

    private void z(float f2, float f3, float f4) {
        this.a(f2, f3, f4, bvd.cYO);
    }

    private void A(float f2, float f3, float f4) {
        this.a(f2, f3, f4, bvd.cYP);
    }

    private void a(float f2, float f3, float f4, SFGUID sFGUID) {
        assert (this.MessageDelegator != null);
        int n2 = 2064;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        ara ara2 = (ara)this.MessageDelegator.a(1797, this.GUID, sFGUID);
        ara2.G(new SFVector3(f2, f3, f4));
        ara2.eW(n2);
        ara2.J(sFVector3);
        this.a(ara2);
    }

    private void bv(float f2) {
        assert (this.MessageDelegator != null);
        gce gce2 = (gce)this.MessageDelegator.a(1793, this.GUID, bvd.cYT);
        gce2.bv(f2);
        gce2.kd(16);
        this.MessageDelegator.w(gce2);
    }

    private void bu(float f2) {
        assert (this.MessageDelegator != null);
        gce gce2 = (gce)this.MessageDelegator.a(1793, this.GUID, bvd.cYT);
        gce2.bu(f2);
        gce2.kd(8);
        this.MessageDelegator.w(gce2);
    }

    private void gM(float f2) {
        assert (this.MessageDelegator != null);
        cqk cqk2 = (cqk)this.MessageDelegator.a(1795, this.GUID, bvd.cYS);
        cqk2.ju = f2;
        cqk2.mf(64);
        this.MessageDelegator.w(cqk2);
    }

    private void ccc() {
        assert (this.MessageDelegator != null);
        int n2 = 2048;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        ara ara2 = (ara)this.MessageDelegator.a(1797, this.GUID, bvd.cYM);
        if (!this.kyq) {
            sFVector3 = new SFVector3(0.0f, 0.0f, this.kyo * this.kyp);
            n2 |= 0x10;
            ara2.G(new SFVector3(0.0f, 0.0f, -0.7853982f));
            this.kyq = true;
        } else {
            this.kyq = false;
        }
        ara2.eW(n2);
        ara2.J(sFVector3);
        this.a(ara2);
    }

    private void js(float f2) {
        if (this.czy != null) {
            this.MessageDelegator.bv(this.czy);
            this.czy = null;
        } else {
            this.czy = this.MessageDelegator.DT();
            iua iua2 = new iua();
            iua2.iq(f2);
            iua2.mt(true);
            iua2.setGUID(this.czy);
            this.MessageDelegator.a(iua2);
        }
    }

    private void B(float f2, float f3, float f4) {
        dpe dpe2 = (dpe)this.MessageDelegator.aKm().bkz().br(bvd.cYQ);
        if (dpe2 == null) {
            return;
        }
        f2 = izc.r(f2, 0.0f, (float)Math.PI);
        f3 = izc.r(f3, 0.0f, (float)Math.PI);
        f4 = izc.r(f4, 0.0f, (float)Math.PI);
        dpe2.Y(new SFVector3(f2, f3, f4));
    }

    private void jt(float f2) {
        dpe dpe2 = (dpe)this.MessageDelegator.aKm().bkz().br(bvd.cYQ);
        if (dpe2 == null) {
            return;
        }
        f2 = izc.r(f2, 0.0f, 1.0f);
        dpe2.setSpeed(f2);
    }

    private void ju(float f2) {
        if (this.czz != null) {
            this.MessageDelegator.bv(this.czz);
            this.czz = null;
        } else {
            this.czz = this.MessageDelegator.DT();
            ead ead2 = new ead();
            ead2.setGUID(this.czz);
            ead2.fo(f2);
            ead2.gy(true);
            this.MessageDelegator.a(ead2);
        }
    }

    private void ccd() {
        if (this.kyr != null) {
            this.MessageDelegator.bv(this.kyr);
            this.kyr = null;
        } else {
            this.kyr = this.MessageDelegator.DT();
            ehb ehb2 = new ehb();
            ehb2.setGUID(this.kyr);
            this.MessageDelegator.a(ehb2);
        }
    }

    private void cce() {
        if (this.czA != null) {
            this.MessageDelegator.bv(this.czA);
            this.czA = null;
        } else {
            this.czA = this.MessageDelegator.DT();
            ayd ayd2 = new ayd();
            ayd2.setGUID(this.czA);
            this.MessageDelegator.a(ayd2);
        }
    }
}

