// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class izu {
    private static final String jrB = "SFWaterVesselInfo";
    private static final String jrC = "SFWaterVesselInfoStartSpawningSpecialEffect";
    private static final String jrD = "SFWaterVesselInfoDamageSpecialEffect";
    private static final String jrE = "SFWaterVesselInfoKillSpecialEffect";
    private static final String jrF = "SFWaterVesselInfoUnspawnSpecialEffect";
    private static final String jrG = "SFWaterVesselInfoSinkSpecialEffect";
    private static final String jrH = "SFWaterVesselInfoPreKillSpecialEffect";
    private static final String lKh = "SFWaterVesselInfoShockChargerSpecialEffect";
    private static final String jrI = "SFWaterVesselInfoSailResourceName";
    private static final String jrJ = "SFWaterVesselInfoFishnetResourceName";
    private static final String jrK = "SFWaterVesselInfoWaterBackFX";
    private static final String jrL = "SFWaterVesselInfoWaterSideFX";
    private static final String jrM = "SFWaterVesselInfoYawTurnRate";
    private static final String jrN = "SFWaterVesselInfoMaxAcceleration";
    private static final String jrO = "SFWaterVesselInfoMaxVelocity";
    private static final String jrP = "SFWaterVesselInfoMaxBackwardVelocityPercentage";
    private static final String jrQ = "SFWaterVesselInfoTurnAccelerationRate";
    private static final String jrR = "SFWaterVesselInfoTurnDeccelerationRate";
    private static final String jrS = "SFWaterVesselInfoZeroVelocityTurnFraction";
    private static final String jrT = "SFWaterVesselInfoSinkTime";
    private static final String jrU = "SFWaterVesselInfoCorpseTime";
    private static final String jrV = "SFWaterVesselInfoPreKillTime";
    private static final String jrW = "SFWaterVesselInfoSinkDistance";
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
    public static final hhc ly = new hhc(0, 1, 0);

    public void oV(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            NodeList nodeList = document.getElementsByTagName(jrB);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bwA();
            ijq ijq2 = null;
            String string2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                ijq2 = null;
                try {
                    ijq2 = this.dq(nodeList.item(i2));
                    string2 = ijq2.bFl();
                    if (map2.containsKey(new Integer(ijq2.bFk()))) {
                        throw new iyg("A watervesselinfo with ResourceName='" + string2 + "' already exists.");
                    }
                    map2.put(new Integer(ijq2.bFk()), ijq2);
                    continue;
                }
                catch (iyg iyg2) {
                    if (ijq2 != null && string2 != null) {
                        throw new iyg("Parsing of watervesselinfo With ResourceName'" + string2 + "' failed.", iyg2);
                    }
                    throw new iyg("Parsing of watervesselinfo " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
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

    private ijq dq(Node node) {
        String string;
        Node node2 = jqv.i("SFResourceName", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFResourceName' has invalid value.");
        }
        int n2 = hsj.bvJ().getType(string2);
        if (n2 < 0) {
            throw new fwd("Node 'SFResourceName' has invalid value.");
        }
        node2 = jqv.i(jrC, node);
        String string3 = jqv.dJ(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new fwd("Node 'SFWaterVesselInfoStartSpawningSpecialEffect' has invalid value.");
        }
        node2 = jqv.i(jrD, node);
        String string4 = jqv.dJ(node2);
        if (string4 == null || string4.trim().equals("")) {
            throw new fwd("Node 'SFWaterVesselInfoDamageSpecialEffect' has invalid value.");
        }
        node2 = jqv.i(jrE, node);
        String string5 = jqv.dJ(node2);
        if (string5 == null || string5.trim().equals("")) {
            throw new fwd("Node 'SFWaterVesselInfoKillSpecialEffect' has invalid value.");
        }
        node2 = jqv.i(jrH, node);
        String string6 = jqv.dJ(node2);
        if (string6 == null || string6.trim().equals("")) {
            throw new fwd("Node 'SFWaterVesselInfoPreKillSpecialEffect' has invalid value.");
        }
        node2 = jqv.i(jrF, node);
        String string7 = jqv.dJ(node2);
        if (string7 == null || string7.trim().equals("")) {
            throw new fwd("Node 'SFWaterVesselInfoUnspawnSpecialEffect' has invalid value.");
        }
        node2 = jqv.i(jrG, node);
        String string8 = jqv.dJ(node2);
        if (string8 == null || string8.trim().equals("")) {
            throw new fwd("Node 'SFWaterVesselInfoSinkSpecialEffect' has invalid value.");
        }
        String string9 = "";
        node2 = jqv.f(lKh, node);
        if (node2 != null) {
            string9 = jqv.dJ(node2);
        }
        if ((string = jqv.dJ(node2 = jqv.i(jrI, node))) == null) {
            throw new fwd("Node 'SFWaterVesselInfoSailResourceName' has invalid value.");
        }
        node2 = jqv.i(jrJ, node);
        String string10 = jqv.dJ(node2);
        if (string10 == null) {
            throw new fwd("Node 'SFWaterVesselInfoFishnetResourceName' has invalid value.");
        }
        node2 = jqv.i(jrK, node);
        String string11 = jqv.dJ(node2);
        if (string11 == null) {
            throw new fwd("Node 'SFWaterVesselInfoWaterBackFX' has invalid value.");
        }
        node2 = jqv.i(jrL, node);
        String string12 = jqv.dJ(node2);
        if (string12 == null) {
            throw new fwd("Node 'SFWaterVesselInfoWaterSideFX' has invalid value.");
        }
        String string13 = this.b(node, fps, false);
        String string14 = this.b(node, fpt, true);
        String string15 = this.b(node, fpu, true);
        String string16 = this.b(node, fpv, true);
        String string17 = this.b(node, fpw, true);
        String string18 = this.b(node, fpx, true);
        String string19 = this.b(node, fpy, true);
        node2 = jqv.i(fpz, node);
        float f2 = jqv.dL(node2);
        node2 = jqv.i(fpA, node);
        float f3 = jqv.dL(node2);
        node2 = jqv.i(fpB, node);
        float f4 = jqv.dL(node2);
        node2 = jqv.i(jrM, node);
        float f5 = jqv.dL(node2);
        node2 = jqv.i(jrN, node);
        float f6 = jqv.dL(node2);
        node2 = jqv.i(jrO, node);
        float f7 = jqv.dL(node2);
        node2 = jqv.i(jrP, node);
        float f8 = jqv.dL(node2) * f7;
        node2 = jqv.i(jrQ, node);
        float f9 = jqv.dL(node2);
        node2 = jqv.i(jrR, node);
        float f10 = jqv.dL(node2);
        node2 = jqv.i(jrS, node);
        float f11 = jqv.dL(node2);
        float f12 = this.a(node, jrT);
        float f13 = this.a(node, jrU);
        float f14 = this.a(node, jrV);
        float f15 = this.a(node, jrW);
        ijq ijq2 = new ijq();
        ijq2.hZ(f12);
        ijq2.ia(f13);
        ijq2.ib(f14);
        ijq2.ic(f15);
        ijq2.CS(n2);
        ijq2.mj(string3);
        ijq2.mh(string4);
        ijq2.mu(string6);
        ijq2.mi(string5);
        ijq2.mt(string7);
        ijq2.nG(string8);
        ijq2.nJ(string);
        ijq2.nK(string10);
        ijq2.nH(string11);
        ijq2.nI(string12);
        ijq2.hp(f4);
        ijq2.ho(f3);
        ijq2.hn(f2);
        ijq2.su(string9);
        ijq2.mw(string13);
        ijq2.mv(string14);
        ijq2.my(string15);
        ijq2.mA(string16);
        ijq2.mz(string17);
        ijq2.mB(string18);
        ijq2.mx(string19);
        ijq2.fO(f5);
        ijq2.fX(f6);
        ijq2.setMaxVelocity(f7);
        ijq2.gb(f8);
        ijq2.fY(f9);
        ijq2.fZ(f10);
        ijq2.ga(f11);
        ijq2.akg();
        return ijq2;
    }
}

