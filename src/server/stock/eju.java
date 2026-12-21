// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class eju {
    private static final String cku = "SFLandVehicleInfo";
    private static final String foP = "SFLandVehicleInfoStartSpawningSpecialEffect";
    private static final String foQ = "SFLandVehicleInfoPreKillSpecialEffect";
    private static final String foR = "SFLandVehicleInfoKillSpecialEffect";
    private static final String foS = "SFLandVehicleInfoUnspawnSpecialEffect";
    private static final String foT = "SFLandVehicleInfoDamageSpecialEffect";
    private static final String foU = "SFTankMainCannonInfoResourceName";
    private static final String foV = "SFTankCannon2InfoResourceName";
    private static final String foW = "SFTankCannon3InfoResourceName";
    private static final String foX = "SFTankCannon4InfoResourceName";
    private static final String foY = "SFTankCannon5InfoResourceName";
    private static final String foZ = "SFTankCannon6InfoResourceName";
    private static final String fpa = "SFTankCannon7InfoResourceName";
    private static final String fpb = "SFTankCannon8InfoResourceName";
    private static final String fpc = "SFTankCannon9InfoResourceName";
    private static final String fpd = "SFTankTurnRadius";
    private static final String fpe = "SFTankAccelerationRate";
    private static final String fpf = "SFTankDecelerationRate";
    private static final String fpg = "SFTankRollToRestDecelerationRate";
    private static final String fph = "SFTankBackwardSpeedMultiplier";
    private static final String fpi = "SFTankVelocityMultiplierThresholdAngle";
    private static final String fpj = "SFTankVelocityMultiplierBoostFactor";
    private static final String fpk = "SFTankMaxPitchRockAngle";
    private static final String fpl = "SFTankMaxRollRockAngle";
    private static final String fpm = "SFTankMinObjectCollisionRadius";
    private static final String fpn = "SFTankTurnAccelerationRate";
    private static final String fpo = "SFTankTurnDecelerationRate";
    private static final String fpp = "SFTankSpecialEffect";
    private static final String fpq = "SFTankMaxContactVelocity";
    private static final String fpr = "TankLadderResourceName";
    private static final String fps = "SFIdleUnusedAudioName";
    private static final String fpt = "SFIdleAudioName";
    private static final String fpu = "SFStartAudioName";
    private static final String fpv = "SFStopAudioName";
    private static final String fpw = "SFStartMovingAudioName";
    private static final String fpx = "SFStopMovingAudioName";
    private static final String fpy = "SFMovingAudioName";
    private static final String fpz = "SFKillExplosionRadius";
    private static final String fpA = "SFKillExplosionForce";
    private static final String fpB = "SFKillDamageMagnitude";
    private static final hhc ly = new hhc(0, 1, 0);

    public void hZ(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            NodeList nodeList = document.getElementsByTagName(cku);
            if (nodeList.getLength() == 0) {
                dkh.c(2, "SFLandVehicleInfoParser", "loadLandVehicleInfo() No 'SFLandVehicleInfo' nodes found.");
                return;
            }
            Map map2 = hsj.bwz();
            hsd hsd2 = null;
            String string2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                hsd2 = null;
                try {
                    hsd2 = this.bl(nodeList.item(i2));
                    string2 = hsd2.buA();
                    if (map2.containsKey(new Integer(hsd2.buP()))) {
                        throw new iyg("A LandVehicle with ResourceName='" + string2 + "' already exists.");
                    }
                    map2.put(new Integer(hsd2.buP()), hsd2);
                    continue;
                }
                catch (iyg iyg2) {
                    if (hsd2 != null && string2 != null) {
                        throw new iyg("Parsing of LandVehicle With ResourceName'" + string2 + "' failed.", iyg2);
                    }
                    throw new iyg("Parsing of LandVehicle " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private hsd bl(Node node) {
        String string;
        String string2;
        String string3 = this.b(node, "SFResourceName", true);
        int n2 = hsj.bvJ().getType(string3);
        if (n2 < 0) {
            throw new fwd("Node 'SFResourceName' has invalid value.");
        }
        hsd hsd2 = new hsd();
        String string4 = this.b(node, foP, true);
        String string5 = this.b(node, foQ, true);
        String string6 = this.b(node, foR, true);
        String string7 = this.b(node, foS, true);
        String string8 = this.b(node, foT, true);
        String string9 = this.b(node, foU, false);
        String string10 = this.b(node, foV, false);
        String string11 = this.b(node, foW, false);
        String string12 = this.b(node, foX, false);
        String string13 = this.b(node, foY, false);
        String string14 = this.b(node, foZ, false);
        String string15 = this.b(node, fpa, false);
        String string16 = this.b(node, fpb, false);
        String string17 = this.b(node, fpc, false);
        String string18 = this.b(node, fpr, false);
        String string19 = this.b(node, fps, false);
        String string20 = this.b(node, fpt, true);
        String string21 = this.b(node, fpu, true);
        String string22 = this.b(node, fpv, true);
        String string23 = this.b(node, fpw, true);
        String string24 = this.b(node, fpx, true);
        String string25 = this.b(node, fpy, true);
        float f2 = this.a(node, fpz);
        float f3 = this.a(node, fpA);
        float f4 = this.a(node, fpB);
        float f5 = this.a(node, fpq);
        float f6 = this.a(node, fpd);
        float f7 = this.a(node, fpe);
        float f8 = this.a(node, fpf);
        float f9 = this.a(node, fpg);
        float f10 = this.a(node, fph);
        float f11 = this.a(node, fpi);
        float f12 = this.a(node, fpj);
        float f13 = this.a(node, fpk);
        float f14 = this.a(node, fpl);
        float f15 = this.a(node, fpm);
        float f16 = this.a(node, fpn);
        float f17 = this.a(node, fpo);
        for (int i2 = 0; i2 < 20 && (string2 = this.b(node, string = fpp + i2, false)) != null; ++i2) {
            hsd2.mg(string2);
        }
        hsd2.hn(f2);
        hsd2.hp(f4);
        hsd2.ho(f3);
        hsd2.mw(string19);
        hsd2.mv(string20);
        hsd2.my(string21);
        hsd2.mA(string22);
        hsd2.mz(string23);
        hsd2.mB(string24);
        hsd2.mx(string25);
        hsd2.hq(f5);
        hsd2.Av(n2);
        hsd2.mj(string4);
        hsd2.mu(string5);
        hsd2.mi(string6);
        hsd2.mt(string7);
        hsd2.mh(string8);
        hsd2.ms(string9);
        hsd2.mk(string10);
        hsd2.ml(string11);
        hsd2.mm(string12);
        hsd2.mn(string13);
        hsd2.mo(string14);
        hsd2.mp(string15);
        hsd2.mq(string16);
        hsd2.mr(string17);
        hsd2.mC(string18);
        hsd2.hr(f6);
        hsd2.hs(f7);
        hsd2.ht(f8);
        hsd2.hu(f9);
        hsd2.hv(f10);
        hsd2.hw(f11);
        hsd2.hx(f12);
        hsd2.hy(f13);
        hsd2.hz(f14);
        hsd2.hA(f15);
        hsd2.hB(f16);
        hsd2.hC(f17);
        hsd2.akg();
        return hsd2;
    }

    private String b(Node node, String string, boolean bl2) {
        Node node2 = jqv.f(string, node);
        if (node2 == null) {
            if (bl2) {
                throw new fwd("Node '" + string + "' does not exist.");
            }
            return null;
        }
        String string2 = jqv.dJ(node2);
        if ((string2 == null || string2.trim().equals("")) && bl2) {
            throw new fwd("Node '" + string + "' has invalid value.");
        }
        return string2;
    }

    private float a(Node node, String string) {
        Node node2 = jqv.i(string, node);
        float f2 = jqv.dL(node2);
        return f2;
    }

    private int b(Node node, String string) {
        Node node2 = jqv.i(string, node);
        int n2 = jqv.dO(node2);
        return n2;
    }
}

