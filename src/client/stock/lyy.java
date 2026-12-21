// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGamelogicInfo;

public class lyy {
    private static final String birk = "SFWaterVesselInfo";
    private static final String birl = "SFWaterVesselInfoStartSpawningSpecialEffect";
    private static final String birm = "SFWaterVesselInfoDamageSpecialEffect";
    private static final String birn = "SFWaterVesselInfoKillSpecialEffect";
    private static final String biro = "SFWaterVesselInfoUnspawnSpecialEffect";
    private static final String birp = "SFWaterVesselInfoSinkSpecialEffect";
    private static final String birq = "SFWaterVesselInfoPreKillSpecialEffect";
    private static final String birr = "SFWaterVesselInfoShockChargerSpecialEffect";
    private static final String birs = "SFWaterVesselInfoSailResourceName";
    private static final String birt = "SFWaterVesselInfoFishnetResourceName";
    private static final String biru = "SFWaterVesselInfoWaterBackFX";
    private static final String birv = "SFWaterVesselInfoWaterSideFX";
    private static final String birw = "SFWaterVesselInfoYawTurnRate";
    private static final String birx = "SFWaterVesselInfoMaxAcceleration";
    private static final String biry = "SFWaterVesselInfoMaxVelocity";
    private static final String birz = "SFWaterVesselInfoMaxBackwardVelocityPercentage";
    private static final String bisa = "SFWaterVesselInfoTurnAccelerationRate";
    private static final String bisb = "SFWaterVesselInfoTurnDeccelerationRate";
    private static final String bisc = "SFWaterVesselInfoZeroVelocityTurnFraction";
    private static final String bisd = "SFWaterVesselInfoSinkTime";
    private static final String bise = "SFWaterVesselInfoCorpseTime";
    private static final String bisf = "SFWaterVesselInfoPreKillTime";
    private static final String bisg = "SFWaterVesselInfoSinkDistance";
    private static final String bish = "SFWaterVesselInfoMaxConcurrentRepairers";
    private static final String bisi = "SFIdleUnusedAudioName";
    private static final String bisj = "SFIdleAudioName";
    private static final String bisk = "SFStartAudioName";
    private static final String bisl = "SFStopAudioName";
    private static final String bism = "SFStartMovingAudioName";
    private static final String bisn = "SFStopMovingAudioName";
    private static final String biso = "SFMovingAudioName";
    private static final String bisp = "SFKillExplosionRadius";
    private static final String bisq = "SFKillExplosionForce";
    private static final String bisr = "SFKillDamageMagnitude";
    public static final nmk biss = new nmk(0, 1, 0);

    public void bkz(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, biss);
        try {
            NodeList nodeList = document.getElementsByTagName(birk);
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.sdu();
            bbm bbm2 = null;
            String string2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                bbm2 = null;
                try {
                    bbm2 = this.amc(nodeList.item(i));
                    string2 = bbm2.cpb();
                    if (map2.containsKey(new Integer(bbm2.cpa()))) {
                        throw new acf("A watervesselinfo with ResourceName='" + string2 + "' already exists.");
                    }
                    map2.put(new Integer(bbm2.cpa()), bbm2);
                    continue;
                }
                catch (acf acf2) {
                    if (bbm2 != null && string2 != null) {
                        throw new acf("Parsing of watervesselinfo With ResourceName'" + string2 + "' failed.", acf2);
                    }
                    throw new acf("Parsing of watervesselinfo " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private String aae(Node node, String string, boolean bl) {
        Node node2 = lrq.aaa(string, node);
        if (node2 == null) {
            if (bl) {
                throw new aci("Node '" + string + "' does not exist.");
            }
            return null;
        }
        String string2 = lrq.aay(node2);
        if ((string2 == null || string2.trim().equals("")) && bl) {
            throw new aci("Node '" + string + "' has invalid value.");
        }
        return string2;
    }

    private float aam(Node node, String string) {
        Node node2 = lrq.aad(string, node);
        float f = lrq.aba(node2);
        return f;
    }

    private int aan(Node node, String string) {
        Node node2 = lrq.aad(string, node);
        int n = lrq.abd(node2);
        return n;
    }

    private bbm amc(Node node) {
        String string;
        Node node2 = lrq.aad("SFResourceName", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFResourceName' has invalid value.");
        }
        int n = SFGamelogicInfo.sby().arm(string2);
        if (n < 0) {
            throw new aci("Node 'SFResourceName' has invalid value.");
        }
        node2 = lrq.aad(birl, node);
        String string3 = lrq.aay(node2);
        if (string3 == null || string3.trim().equals("")) {
            throw new aci("Node 'SFWaterVesselInfoStartSpawningSpecialEffect' has invalid value.");
        }
        node2 = lrq.aad(birm, node);
        String string4 = lrq.aay(node2);
        if (string4 == null || string4.trim().equals("")) {
            throw new aci("Node 'SFWaterVesselInfoDamageSpecialEffect' has invalid value.");
        }
        node2 = lrq.aad(birn, node);
        String string5 = lrq.aay(node2);
        if (string5 == null || string5.trim().equals("")) {
            throw new aci("Node 'SFWaterVesselInfoKillSpecialEffect' has invalid value.");
        }
        node2 = lrq.aad(birq, node);
        String string6 = lrq.aay(node2);
        if (string6 == null || string6.trim().equals("")) {
            throw new aci("Node 'SFWaterVesselInfoPreKillSpecialEffect' has invalid value.");
        }
        node2 = lrq.aad(biro, node);
        String string7 = lrq.aay(node2);
        if (string7 == null || string7.trim().equals("")) {
            throw new aci("Node 'SFWaterVesselInfoUnspawnSpecialEffect' has invalid value.");
        }
        node2 = lrq.aad(birp, node);
        String string8 = lrq.aay(node2);
        if (string8 == null || string8.trim().equals("")) {
            throw new aci("Node 'SFWaterVesselInfoSinkSpecialEffect' has invalid value.");
        }
        String string9 = "";
        node2 = lrq.aaa(birr, node);
        if (node2 != null) {
            string9 = lrq.aay(node2);
        }
        if ((string = lrq.aay(node2 = lrq.aad(birs, node))) == null) {
            throw new aci("Node 'SFWaterVesselInfoSailResourceName' has invalid value.");
        }
        node2 = lrq.aad(birt, node);
        String string10 = lrq.aay(node2);
        if (string10 == null) {
            throw new aci("Node 'SFWaterVesselInfoFishnetResourceName' has invalid value.");
        }
        node2 = lrq.aad(biru, node);
        String string11 = lrq.aay(node2);
        if (string11 == null) {
            throw new aci("Node 'SFWaterVesselInfoWaterBackFX' has invalid value.");
        }
        node2 = lrq.aad(birv, node);
        String string12 = lrq.aay(node2);
        if (string12 == null) {
            throw new aci("Node 'SFWaterVesselInfoWaterSideFX' has invalid value.");
        }
        String string13 = this.aae(node, bisi, false);
        String string14 = this.aae(node, bisj, true);
        String string15 = this.aae(node, bisk, true);
        String string16 = this.aae(node, bisl, true);
        String string17 = this.aae(node, bism, true);
        String string18 = this.aae(node, bisn, true);
        String string19 = this.aae(node, biso, true);
        node2 = lrq.aad(bisp, node);
        float f = lrq.aba(node2);
        node2 = lrq.aad(bisq, node);
        float f2 = lrq.aba(node2);
        node2 = lrq.aad(bisr, node);
        float f3 = lrq.aba(node2);
        node2 = lrq.aad(birw, node);
        float f4 = lrq.aba(node2);
        node2 = lrq.aad(birx, node);
        float f5 = lrq.aba(node2);
        node2 = lrq.aad(biry, node);
        float f6 = lrq.aba(node2);
        node2 = lrq.aad(birz, node);
        float f7 = lrq.aba(node2) * f6;
        node2 = lrq.aad(bisa, node);
        float f8 = lrq.aba(node2);
        node2 = lrq.aad(bisb, node);
        float f9 = lrq.aba(node2);
        node2 = lrq.aad(bisc, node);
        float f10 = lrq.aba(node2);
        float f11 = this.aam(node, bisd);
        float f12 = this.aam(node, bise);
        float f13 = this.aam(node, bisf);
        float f14 = this.aam(node, bisg);
        int n2 = 1;
        node2 = lrq.aaa(bish, node);
        if (node2 != null) {
            n2 = lrq.abd(node2);
        }
        bbm bbm2 = new bbm();
        bbm2.adw(f11);
        bbm2.adx(f12);
        bbm2.ady(f13);
        bbm2.adz(f14);
        bbm2.are(n);
        bbm2.afn(string3);
        bbm2.afl(string4);
        bbm2.afy(string6);
        bbm2.afm(string5);
        bbm2.afx(string7);
        bbm2.agq(string8);
        bbm2.agt(string);
        bbm2.agu(string10);
        bbm2.agr(string11);
        bbm2.ags(string12);
        bbm2.act(f3);
        bbm2.acs(f2);
        bbm2.acr(f);
        bbm2.agv(string9);
        bbm2.aga(string13);
        bbm2.afz(string14);
        bbm2.agc(string15);
        bbm2.age(string16);
        bbm2.agd(string17);
        bbm2.agf(string18);
        bbm2.agb(string19);
        bbm2.adr(f4);
        bbm2.ads(f5);
        bbm2.setMaxVelocity(f6);
        bbm2.aea(f7);
        bbm2.adt(f8);
        bbm2.adu(f9);
        bbm2.adv(f10);
        bbm2.arh(n2);
        bbm2.clj();
        return bbm2;
    }
}

