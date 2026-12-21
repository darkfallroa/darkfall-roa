// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGamelogicInfo;

public class lyn {
    private static final String bino = "SFLandVehicleInfo";
    private static final String binp = "SFLandVehicleInfoStartSpawningSpecialEffect";
    private static final String binq = "SFLandVehicleInfoPreKillSpecialEffect";
    private static final String binr = "SFLandVehicleInfoKillSpecialEffect";
    private static final String bins = "SFLandVehicleInfoUnspawnSpecialEffect";
    private static final String bint = "SFLandVehicleInfoDamageSpecialEffect";
    private static final String binu = "SFTankMainCannonInfoResourceName";
    private static final String binv = "SFTankCannon2InfoResourceName";
    private static final String binw = "SFTankCannon3InfoResourceName";
    private static final String binx = "SFTankCannon4InfoResourceName";
    private static final String biny = "SFTankCannon5InfoResourceName";
    private static final String binz = "SFTankCannon6InfoResourceName";
    private static final String bioa = "SFTankCannon7InfoResourceName";
    private static final String biob = "SFTankCannon8InfoResourceName";
    private static final String bioc = "SFTankCannon9InfoResourceName";
    private static final String biod = "SFTankTurnRadius";
    private static final String bioe = "SFTankTimeFromZeroToMaxSpeed";
    private static final String biof = "SFTankTimeFromMaxToZeroSpeed";
    private static final String biog = "SFTankRollToRestDecelerationRate";
    private static final String bioh = "SFTankBackwardSpeedMultiplier";
    private static final String bioi = "SFTankVelocityMultiplierThresholdAngle";
    private static final String bioj = "SFTankVelocityMultiplierBoostFactor";
    private static final String biok = "SFTankMaxPitchRockAngle";
    private static final String biol = "SFTankMaxRollRockAngle";
    private static final String biom = "SFTankMinObjectCollisionRadius";
    private static final String bion = "SFTankTimeFromZeroToMaxTurnRate";
    private static final String bioo = "SFTankTimeFromMaxToZeroTurnRate";
    private static final String biop = "SFTankTurnAttenuationFactor";
    private static final String bioq = "SFTankSpecialEffect";
    private static final String bior = "SFTankMaxContactVelocity";
    private static final String bios = "TankLadderResourceName";
    private static final String biot = "SFIdleUnusedAudioName";
    private static final String biou = "SFIdleAudioName";
    private static final String biov = "SFStartAudioName";
    private static final String biow = "SFStopAudioName";
    private static final String biox = "SFStartMovingAudioName";
    private static final String bioy = "SFStopMovingAudioName";
    private static final String bioz = "SFMovingAudioName";
    private static final String bipa = "SFKillExplosionRadius";
    private static final String bipb = "SFKillExplosionForce";
    private static final String bipc = "SFKillDamageMagnitude";
    private static final nmk bipd = new nmk(0, 1, 0);

    public void bkq(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bipd);
        try {
            NodeList nodeList = document.getElementsByTagName(bino);
            if (nodeList.getLength() == 0) {
                nhv.aav(2, "SFLandVehicleInfoParser", "loadLandVehicleInfo() No 'SFLandVehicleInfo' nodes found.");
                return;
            }
            Map map2 = SFGamelogicInfo.sdt();
            bbd bbd2 = null;
            String string2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                bbd2 = null;
                try {
                    bbd2 = this.ale(nodeList.item(i));
                    string2 = bbd2.ckt();
                    if (map2.containsKey(new Integer(bbd2.cli()))) {
                        throw new acf("A LandVehicle with ResourceName='" + string2 + "' already exists.");
                    }
                    map2.put(new Integer(bbd2.cli()), bbd2);
                    continue;
                }
                catch (acf acf2) {
                    if (bbd2 != null && string2 != null) {
                        throw new acf("Parsing of LandVehicle With ResourceName'" + string2 + "' failed.", acf2);
                    }
                    throw new acf("Parsing of LandVehicle " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private bbd ale(Node node) {
        String string;
        String string2;
        String string3 = this.aae(node, "SFResourceName", true);
        int n = SFGamelogicInfo.sby().arm(string3);
        if (n < 0) {
            throw new aci("Node 'SFResourceName' has invalid value.");
        }
        bbd bbd2 = new bbd();
        String string4 = this.aae(node, binp, true);
        String string5 = this.aae(node, binq, true);
        String string6 = this.aae(node, binr, true);
        String string7 = this.aae(node, bins, true);
        String string8 = this.aae(node, bint, true);
        String string9 = this.aae(node, binu, false);
        String string10 = this.aae(node, binv, false);
        String string11 = this.aae(node, binw, false);
        String string12 = this.aae(node, binx, false);
        String string13 = this.aae(node, biny, false);
        String string14 = this.aae(node, binz, false);
        String string15 = this.aae(node, bioa, false);
        String string16 = this.aae(node, biob, false);
        String string17 = this.aae(node, bioc, false);
        String string18 = this.aae(node, bios, false);
        String string19 = this.aae(node, biot, false);
        String string20 = this.aae(node, biou, true);
        String string21 = this.aae(node, biov, true);
        String string22 = this.aae(node, biow, true);
        String string23 = this.aae(node, biox, true);
        String string24 = this.aae(node, bioy, true);
        String string25 = this.aae(node, bioz, true);
        float f = this.aam(node, bipa);
        float f2 = this.aam(node, bipb);
        float f3 = this.aam(node, bipc);
        float f4 = this.aam(node, bior);
        float f5 = this.aam(node, biod);
        float f6 = this.aam(node, bioe);
        float f7 = this.aam(node, biof);
        float f8 = this.aam(node, biog);
        float f9 = this.aam(node, bioh);
        float f10 = this.aam(node, bioi);
        float f11 = this.aam(node, bioj);
        float f12 = this.aam(node, biok);
        float f13 = this.aam(node, biol);
        float f14 = this.aam(node, biom);
        float f15 = this.aam(node, bion);
        float f16 = this.aam(node, bioo);
        float f17 = this.aam(node, biop);
        for (int i = 0; i < 20 && (string2 = this.aae(node, string = bioq + i, false)) != null; ++i) {
            bbd2.afk(string2);
        }
        bbd2.acr(f);
        bbd2.act(f3);
        bbd2.acs(f2);
        bbd2.aga(string19);
        bbd2.afz(string20);
        bbd2.agc(string21);
        bbd2.age(string22);
        bbd2.agd(string23);
        bbd2.agf(string24);
        bbd2.agb(string25);
        bbd2.acu(f4);
        bbd2.aps(n);
        bbd2.afn(string4);
        bbd2.afy(string5);
        bbd2.afm(string6);
        bbd2.afx(string7);
        bbd2.afl(string8);
        bbd2.afw(string9);
        bbd2.afo(string10);
        bbd2.afp(string11);
        bbd2.afq(string12);
        bbd2.afr(string13);
        bbd2.afs(string14);
        bbd2.aft(string15);
        bbd2.afu(string16);
        bbd2.afv(string17);
        bbd2.agg(string18);
        bbd2.acv(f5);
        bbd2.acw(f6);
        bbd2.acx(f7);
        bbd2.acy(f8);
        bbd2.acz(f9);
        bbd2.ada(f10);
        bbd2.adb(f11);
        bbd2.adc(f12);
        bbd2.add(f13);
        bbd2.ade(f14);
        bbd2.adf(f15);
        bbd2.adg(f16);
        bbd2.adh(f17);
        bbd2.clj();
        return bbd2;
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
}

