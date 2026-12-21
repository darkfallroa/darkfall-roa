// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class zk
extends ids {
    public static final int Zt = 0;
    public static final int Zu = 1;
    public static final int Zv = 2;
    public static final int Zw = 3;
    public static final int Zx = 0;
    public static final int Zy = 1;
    public static final int Zz = 2;
    public final dck ZA;
    public final dck ZB;
    public final dck ZC;
    public final dck ZD;
    public final dck ZE;
    public final dck ZF;
    public final dck ZG;
    public final dck ZH;
    public final dck ZI;
    public final dck ZJ;
    public final dck ZK;
    public final dck ZL;
    public final dck ZM;
    public final dck ZN;
    public final dck ZO;
    public final dck ZP;
    public final dck ZQ;
    public final dck ZR;
    public final dck ZS;
    public final dck ZT;
    public final dck ZU;
    public final dck[] ZV;
    public final dck ZW;
    public final dck[] ZX;
    public final bua ZY;
    public final bua ZZ;
    public final bua aaa;
    public final bcs aK;
    private Map aab = kvs.cgz();
    private final fpc aac;
    private hcz aad = new kbg(this);
    private hcz aae = new kbj(this);
    private hcz aaf = new kbi(this);

    public zk(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, bsp bsp2, fpc fpc2) {
        super(hnf2, string, sFPoint, sFSize, bsp2);
        dck dck2;
        int n2;
        this.aK = (bcs)hnf2;
        this.aac = fpc2;
        int n3 = 10;
        int n4 = 130;
        int n5 = 10;
        int n6 = sFSize.W - 2 * n3;
        int n7 = n4 - 2 * n3;
        int n8 = sFSize.W - n4 - n3;
        int n9 = n3 + (n4 - n3) / 2;
        int n10 = n6 - n3 - n9;
        n9 = n4;
        n10 = n8;
        int n11 = 15;
        int n12 = 5;
        this.ZA = new dck(hnf2, "Label PlayerInfo", new SFPoint(n3, n5), new SFSize(n7, n11), this.aK.kDg, "Player:");
        this.c(this.ZA);
        this.ZB = new dck(hnf2, "Text PlayerInfo", new SFPoint(n4, n5), new SFSize(n8, n11), this.aK.kDh, "");
        this.c(this.ZB);
        this.ZC = new dck(hnf2, "Label Online", new SFPoint(n3, n5 += n11 + n12), new SFSize(n7, n11), this.aK.kDg, "Online:");
        this.c(this.ZC);
        this.ZD = new dck(hnf2, "Text Online", new SFPoint(n4, n5), new SFSize(n8, n11), this.aK.kDh, "");
        this.c(this.ZD);
        this.ZE = new dck(hnf2, "Label Clan", new SFPoint(n3, n5 += n11 + n12), new SFSize(n7, n11), this.aK.kDg, "Clan:");
        this.c(this.ZE);
        this.ZF = new dck(hnf2, "Text Clan", new SFPoint(n4, n5), new SFSize(n8, n11), this.aK.kDh, "");
        this.c(this.ZF);
        this.ZG = new dck(hnf2, "Label Modes", new SFPoint(n3, n5 += n11 + n12), new SFSize(n7, n11), this.aK.kDg, "Modes:");
        this.c(this.ZG);
        this.ZH = new dck(hnf2, "Text Modes", new SFPoint(n4, n5), new SFSize(n8, n11), this.aK.kDh, "");
        this.c(this.ZH);
        this.ZI = new dck(hnf2, "Label VitalStats", new SFPoint(n3, n5 += n11 + n12), new SFSize(n7, n11), this.aK.kDg, "Vital Stats:");
        this.c(this.ZI);
        this.ZJ = new dck(hnf2, "Text VitalStatsHealth", new SFPoint(n4, n5), new SFSize(n8, n11), this.aK.kDh, "");
        this.c(this.ZJ);
        this.ZK = new dck(hnf2, "Text VitalStatsStamina", new SFPoint(n4, n5 += n11), new SFSize(n8, n11), this.aK.kDh, "");
        this.c(this.ZK);
        this.ZL = new dck(hnf2, "Text VitalStatsMana", new SFPoint(n4, n5 += n11), new SFSize(n8, n11), this.aK.kDh, "");
        this.c(this.ZL);
        this.ZM = new dck(hnf2, "Label ResourceTypeAboveBelow", new SFPoint(n3, n5 += n11 + n12), new SFSize(n7, n11), this.aK.kDg, "Closest objects:");
        this.c(this.ZM);
        this.ZN = new dck(hnf2, "Text ResourceTypeAbove", new SFPoint(n4, n5), new SFSize(n8, n11), this.aK.kDh, "");
        this.c(this.ZN);
        this.ZO = new dck(hnf2, "Text ResourceTypeBelow", new SFPoint(n4, n5 += n11), new SFSize(n8, n11), this.aK.kDh, "");
        this.c(this.ZO);
        this.ZP = new dck(hnf2, "Label Position", new SFPoint(n3, n5 += n11 + n12), new SFSize(n7, n11), this.aK.kDg, "Position:");
        this.c(this.ZP);
        this.ZQ = new dck(hnf2, "Text Position", new SFPoint(n4, n5), new SFSize(n8, n11), this.aK.kDh, "");
        this.c(this.ZQ);
        this.ZR = new dck(hnf2, "Label Velocity", new SFPoint(n3, n5 += n11 + n12), new SFSize(n7, n11), this.aK.kDg, "Velocity:");
        this.c(this.ZR);
        this.ZS = new dck(hnf2, "Text Velocity", new SFPoint(n4, n5), new SFSize(n8, n11), this.aK.kDh, "");
        this.c(this.ZS);
        this.ZT = new dck(hnf2, "Label AnimationState", new SFPoint(n3, n5 += n11 + n12), new SFSize(n7, n11), this.aK.kDg, "Animation States:");
        this.c(this.ZT);
        this.ZU = new dck(hnf2, "Text Velocity", new SFPoint(n4, n5), new SFSize(n8, n11), this.aK.kDh, "");
        this.c(this.ZU);
        n5 += n11;
        this.ZV = new dck[10];
        for (n2 = 0; n2 < this.ZV.length; ++n2) {
            dck2 = new dck(hnf2, "Text AnimationState " + n2, new SFPoint(n9, n5), new SFSize(n10, n11), this.aK.kDh, "");
            this.c(dck2);
            this.ZV[9 - n2] = dck2;
            n5 += n11;
        }
        this.ZW = new dck(hnf2, "Label SkillHistory", new SFPoint(n3, n5 += n12), new SFSize(n7, n11), this.aK.kDg, "Skills:");
        this.c(this.ZW);
        this.ZX = new dck[10];
        for (n2 = 0; n2 < this.ZX.length; ++n2) {
            dck2 = new dck(hnf2, "Text SkillHistory " + n2, new SFPoint(n9, n5), new SFSize(n10, n11), this.aK.kDh, "");
            this.c(dck2);
            this.ZX[9 - n2] = dck2;
            n5 += n11;
        }
        n5 += n12;
        this.ZY = new bua(hnf2, "Button Attach", new SFPoint(5, this.getHeight() - 35 - 40 - 40), new SFSize(80, 30), SFControlButton$Mode.Click, this.aK.kDZ, "Attach");
        this.c(this.ZY);
        this.ZY.eB().a(true, this.aaf);
        this.aaa = new bua(hnf2, "Button ItemList", new SFPoint(5, this.getHeight() - 35 - 40), new SFSize(80, 30), SFControlButton$Mode.Click, this.aK.kDZ, "Item List");
        this.c(this.aaa);
        this.aaa.eB().a(true, this.aae);
        this.ZZ = new bua(hnf2, "Button Teleport", new SFPoint(5, this.getHeight() - 35), new SFSize(80, 30), SFControlButton$Mode.Click, this.aK.kDZ, "Teleport");
        this.c(this.ZZ);
        this.ZZ.eB().a(true, this.aad);
        this.a(0, this.ZS);
        this.a(0, this.ZU);
        this.a(1, this.ZK);
        this.a(1, this.ZU);
        this.a(2, this.ZN);
        this.a(2, this.ZO);
    }

    private final void a(int n2, dck dck2) {
        Set set = (Set)this.aab.get(n2);
        if (set == null) {
            set = kvs.cgA();
            this.aab.put(n2, set);
        }
        set.add(dck2);
    }

    public void a(String string, String string2, int n2, int n3) {
        String string3 = "[" + string + "] " + string2 + " (" + igs.Cq(n2) + " " + igs.Cy(n3) + ")";
        this.ZB.D(string3);
    }

    public void a(boolean bl2, double d2) {
        String string = bl2 ? "Online " + this.a(d2, false) : "Offline";
        this.ZD.D(string);
    }

    public void setPosition(SFVector3 sFVector3) {
        int n2;
        if (sFVector3 == null) {
            sFVector3 = SFVector3.ZERO;
        }
        o o2 = hip.cd(sFVector3);
        String string = "";
        if (o2.getX() < 0) {
            n2 = -o2.getX();
            string = string + n2 / 60 + "'" + n2 % 60 + "\"W";
        } else {
            n2 = o2.getX();
            string = string + n2 / 60 + "'" + n2 % 60 + "\"E";
        }
        string = string + " ";
        if (o2.getY() < 0) {
            n2 = -o2.getY();
            string = string + n2 / 60 + "'" + n2 % 60 + "\"N";
        } else {
            n2 = o2.getY();
            string = string + n2 / 60 + "'" + n2 % 60 + "\"S";
        }
        string = string + " (" + hip.bY(sFVector3) + " - " + hip.cb(sFVector3) + ")";
        this.ZQ.D(string);
    }

    public void a(double d2, double d3, boolean bl2) {
        String string = String.format("%1.2f", d2) + " m/sec total, " + String.format("%1.2f", d3) + " m/sec horizontal ";
        if (bl2) {
            string = string + " (Encumbered)";
        }
        this.ZS.D(string);
    }

    public void a(cwz cwz2) {
        if (cwz2 == null) {
            this.ZU.D("");
        } else {
            this.ZU.D(cwz2.getName());
        }
    }

    public void l(List list) {
        int n2 = 0;
        int n3 = list.size() - this.ZV.length;
        while (n2 < this.ZV.length) {
            if (n3 < 0 || n3 >= list.size()) {
                this.ZV[n2].D("");
            } else {
                cwz cwz2 = (cwz)list.get(n3);
                String string = "[" + this.a(cwz2.aLe, true) + "] " + cwz2.getName();
                this.ZV[n2].D(string);
            }
            ++n2;
            ++n3;
        }
    }

    public void m(List list) {
        int n2 = 0;
        int n3 = list.size() - this.ZX.length;
        while (n2 < this.ZX.length) {
            if (n3 < 0 || n3 >= list.size()) {
                this.ZX[n2].D("");
            } else {
                dbb dbb2 = (dbb)list.get(n3);
                String string = "[" + this.a(dbb2.aLe, true) + "]";
                string = dbb2.elZ ? string + " Start " : string + " Stop ";
                string = string + arc.eY(dbb2.SkillType) + " (" + String.format("%1.1f", Float.valueOf(dbb2.SkillLevel)) + ")";
                boolean bl2 = false;
                if (dbb2.ema != null) {
                    for (int i2 = 0; i2 < dbb2.ema.length; ++i2) {
                        int n4 = dbb2.ema[i2];
                        if (n4 < 0 || n4 >= SFSkillExtension$ExtensionType.values().length) continue;
                        SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = SFSkillExtension$ExtensionType.values()[n4];
                        string = !bl2 ? string + "[" : string + ",";
                        bl2 = true;
                        string = string + sFSkillExtension$ExtensionType.toString();
                    }
                }
                if (bl2) {
                    string = string + "]";
                }
                this.ZX[n2].D(string);
            }
            ++n2;
            ++n3;
        }
    }

    public void f(String string, int n2) {
        String string2 = string == null ? "<none>" : SFClanAccessLevelType.getClanAccessLevelTypeFromType(n2).h() + " of '" + string + "'";
        this.ZF.D(string2);
    }

    private final String cK(int n2) {
        String string;
        switch (n2) {
            case -1: {
                string = "<unknown>";
                break;
            }
            case 0: {
                string = "none";
                break;
            }
            default: {
                cex cex2 = (cex)hsj.bvJ().pi(n2);
                if (cex2 == null) {
                    string = "<invalid>";
                    break;
                }
                string = cex2.getName();
                if (string != null && !string.trim().isEmpty()) break;
                string = "<no desc>";
            }
        }
        return string;
    }

    public void q(int n2, int n3) {
        this.ZN.D(this.cK(n2) + " above player");
        this.ZO.D(this.cK(n3) + " below player");
    }

    public void a(float f2, float f3, float f4, float f5, float f6, float f7) {
        this.ZJ.D(String.format("%1.1f / %1.1f health", Float.valueOf(f2), Float.valueOf(f3)));
        this.ZK.D(String.format("%1.1f / %1.1f stamina", Float.valueOf(f4), Float.valueOf(f5)));
        this.ZL.D(String.format("%1.1f / %1.1f mana", Float.valueOf(f6), Float.valueOf(f7)));
    }

    private String a(double d2, boolean bl2) {
        int n2 = (int)d2;
        int n3 = (int)((d2 - (double)n2) * 1000.0);
        int n4 = n2 % 60;
        int n5 = (n2 /= 60) % 60;
        int n6 = n2 /= 60;
        if (bl2) {
            return String.format("%02d:%02d:%02d.%03d", n6, n5, n4, n3);
        }
        return String.format("%02d:%02d:%02d", n6, n5, n4);
    }

    private String b(String string, int n2, int n3) {
        String string2 = bwm.N(n3, n2);
        if (string2 == null) {
            string2 = "<Invalid " + n3 + "/" + n2 + ">";
        } else {
            int n4 = string2.indexOf(32);
            if (n4 > 0) {
                string2 = string2.substring(n4 + 1);
            }
        }
        if (string == null || string.isEmpty()) {
            return string2;
        }
        return string + ", " + string2;
    }

    public void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        String string = null;
        string = this.b(string, n4, 3);
        string = this.b(string, n6, 5);
        string = this.b(string, n5, 4);
        string = this.b(string, n2, 1);
        string = this.b(string, n8, 7);
        if (n7 != 1) {
            string = this.b(string, n7, 6);
        }
        this.ZH.D(string);
    }

    public void e(int[] nArray) {
        Object object;
        Iterator iterator;
        IdentityHashMap<Object, Integer> identityHashMap = new IdentityHashMap<Object, Integer>();
        for (Object object2 : this.aab.values()) {
            iterator = object2.iterator();
            while (iterator.hasNext()) {
                object = (dck)iterator.next();
                identityHashMap.put(object, 0);
            }
        }
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            Object object2;
            if (nArray[i2] == 0 || (object2 = (Set)this.aab.get(i2)) == null) continue;
            iterator = object2.iterator();
            while (iterator.hasNext()) {
                object = (dck)iterator.next();
                if (nArray[i2] <= (Integer)identityHashMap.get(object)) continue;
                identityHashMap.put(object, nArray[i2]);
            }
        }
        for (Object object2 : identityHashMap.keySet()) {
            int n2 = (Integer)identityHashMap.get(object2);
            object = null;
            switch (n2) {
                case 0: {
                    object = this.aK.kDh;
                    break;
                }
                case 1: {
                    object = this.aK.kDi;
                    break;
                }
                case 2: {
                    object = this.aK.kDj;
                    break;
                }
                default: {
                    object = ((dck)object2).aou();
                }
            }
            ((dck)object2).a((evp)object);
        }
    }

    private final void qC() {
        this.aac.aSC();
    }

    private final void qD() {
        this.aac.aSE();
    }

    private final void qE() {
        this.aac.aSD();
    }

    static /* synthetic */ void a(zk zk2) {
        zk2.qC();
    }

    static /* synthetic */ void b(zk zk2) {
        zk2.qD();
    }

    static /* synthetic */ void c(zk zk2) {
        zk2.qE();
    }
}

