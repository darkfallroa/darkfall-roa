// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.util.SFGamelogicInfo;

public class lyb {
    public static final nmk bily = new nmk(0, 1, 0);

    public void bkb(String string) {
        if (string == null) {
            throw new ach("FilePath is null.");
        }
        Document document = lrq.bfw(string);
        lrq.aaa(document, bily);
        try {
            NodeList nodeList = document.getElementsByTagName("SFCannonInfo");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = SFGamelogicInfo.scj();
            cks cks2 = null;
            String string2 = null;
            for (int i = 0; i < nodeList.getLength(); ++i) {
                cks2 = null;
                try {
                    cks2 = this.aja(nodeList.item(i));
                    int n = cks2.getResourceType();
                    string2 = SFGamelogicInfo.sby().dww(n);
                    if (map2.containsKey(new Integer(cks2.getResourceType()))) {
                        throw new acf("A cannoninfo with ResourceName='" + string2 + "' already exists.");
                    }
                    map2.put(new Integer(n), cks2);
                    continue;
                }
                catch (acf acf2) {
                    if (cks2 != null && string2 != null) {
                        throw new acf("Parsing of cannoninfo With ResourceName'" + string2 + "' failed.", acf2);
                    }
                    throw new acf("Parsing of cannoninfo " + i + " failed.", acf2);
                }
            }
        }
        catch (acf acf3) {
            throw new acf("Parsing of file '" + string + "' failed.", acf3);
        }
    }

    private cks aja(Node node) {
        Node node2 = lrq.aad("SFResourceName", node);
        String string = lrq.aay(node2);
        if (string == null || string.trim().equals("")) {
            throw new aci("Node 'SFResourceName' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoGunType", node);
        String string2 = lrq.aay(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new aci("Node 'SFCannonInfoGunType' has invalid value.");
        }
        String string3 = "";
        node2 = lrq.aaa("SFCannonInfoLineFireEffect", node);
        if (node2 != null && ((string3 = lrq.aay(node2)) == null || string3.trim().equals(""))) {
            throw new aci("Node 'SFCannonInfoLineFireEffect' has invalid value.");
        }
        node2 = lrq.aad("SFMissileInfoName", node);
        String string4 = lrq.aay(node2);
        if (string4 == null || string4.trim().equals("")) {
            throw new aci("Node 'SFMissileInfoName' has invalid value.");
        }
        cku cku2 = (cku)SFGamelogicInfo.sci().get(string4);
        if (cku2 == null) {
            throw new aci("MissileInfoName '" + string4 + "' is Invalid.");
        }
        node2 = lrq.aad("SFMissileRadius", node);
        float f = lrq.aba(node2);
        if (f < 0.0f) {
            throw new aci("Node 'SFMissileRadius' has invalid value.");
        }
        float f2 = 0.0f;
        node2 = lrq.aaa("SFCannonInfoLineLength", node);
        if (node2 != null && (f2 = lrq.aba(node2)) < 0.0f) {
            throw new aci("Node 'SFCannonInfoLineLength' has invalid value.");
        }
        node2 = lrq.aad("SFDamage", node);
        float f3 = lrq.aba(node2);
        node2 = lrq.aad("SFDamageName", node);
        String string5 = lrq.aay(node2);
        if (string5 == null || string5.trim().equals("")) {
            throw new aci("Node 'SFDamageName' has invalid value.");
        }
        int n = SFGamelogicInfo.sbv().arm(string5);
        if (n < 0) {
            throw new aci("Damage Effect '" + string5 + "' doesn't exist in effect tree.");
        }
        node2 = lrq.aad("SFDamageName2", node);
        String string6 = lrq.aay(node2);
        if (string6 == null) {
            throw new aci("Node 'SFDamageName2' has invalid value.");
        }
        int n2 = -1;
        if (!string6.trim().equals("") && (n2 = SFGamelogicInfo.sbv().arm(string6)) < 0) {
            throw new aci("Damage Effect '" + string6 + "' doesn't exist in effect tree.");
        }
        int n3 = SFGamelogicInfo.sby().arm(string);
        if (n3 < 0) {
            throw new aci("ResourceName '" + string + "' doesn't exist in resource tree.");
        }
        node2 = lrq.aad("SFCannonInfoAmmo", node);
        int n4 = lrq.abd(node2);
        if (n4 < -1 || n4 > 1000) {
            throw new aci("Node 'SFCannonInfoAmmo' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoMainGun", node);
        boolean bl = lrq.abf(node2);
        node2 = lrq.aad("SFCannonInfoMaxSpeed", node);
        float f4 = lrq.aba(node2);
        if (f4 < 0.0f || f4 > 4.0f) {
            throw new aci("Node 'SFCannonInfoMaxSpeed' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoYawTurnAngle", node);
        float f5 = lrq.aba(node2);
        if (f5 < 0.0f || (double)f5 > Math.PI) {
            throw new aci("Node 'SFCannonInfoYawTurnAngle' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoPitchTurnAngle", node);
        float f6 = lrq.aba(node2);
        if (f6 < 0.0f || (double)f6 > Math.PI) {
            throw new aci("Node 'SFCannonInfoPitchTurnAngle' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoAccelerationTime", node);
        float f7 = lrq.aba(node2);
        if (f7 < 0.0f || f7 > 5.0f) {
            throw new aci("Node 'SFCannonInfoAccelerationTime' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoReloadTimer", node);
        float f8 = lrq.aba(node2);
        if (f8 < 0.0f || f8 > 100.0f) {
            throw new aci("Node 'SFCannonInfoReloadTimer' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoSpawnEffect", node);
        String string7 = lrq.aay(node2);
        if (string7 == null || string7.trim().equals("")) {
            throw new aci("Node 'SFCannonInfoSpawnEffect' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoDamageEffect", node);
        String string8 = lrq.aay(node2);
        if (string8 == null || string8.trim().equals("")) {
            throw new aci("Node 'SFCannonInfoDamageEffect' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoKillEffect", node);
        String string9 = lrq.aay(node2);
        if (string9 == null || string9.trim().equals("")) {
            throw new aci("Node 'SFCannonInfoKillEffect' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoNoAmmoEffect", node);
        String string10 = lrq.aay(node2);
        if (string10 == null || string10.trim().equals("")) {
            throw new aci("Node 'SFCannonInfoNoAmmoEffect' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoExplosionEffectNormal", node);
        String string11 = lrq.aay(node2);
        if (string11 == null || string11.trim().equals("")) {
            throw new aci("Node 'SFCannonInfoExplosionEffectNormal' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoExplosionEffectWater", node);
        String string12 = lrq.aay(node2);
        if (string12 == null || string12.trim().equals("")) {
            throw new aci("Node 'SFCannonInfoExplosionEffectWater' has invalid value.");
        }
        String string13 = "";
        node2 = lrq.aae("SFCannonInfoRelationSFX", node);
        if (node2 != null && ((string13 = lrq.aay(node2)) == null || string13.trim().equals(""))) {
            throw new aci("Node 'SFCannonInfoRelationSFX' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoPrepareToKillEffect", node);
        String string14 = lrq.aay(node2);
        if (string14 == null || string14.trim().equals("")) {
            throw new aci("Node 'SFCannonInfoPrepareToKillEffect' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoCannonKillExplosionRadius", node);
        float f9 = lrq.aba(node2);
        if (f9 < 0.0f || f8 > 50.0f) {
            throw new aci("Node 'SFCannonInfoCannonKillExplosionRadius' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoCannonKillExplosionForce", node);
        float f10 = lrq.aba(node2);
        if (f10 < 0.0f || f8 > 10.0f) {
            throw new aci("Node 'SFCannonInfoCannonKillExplosionForce' has invalid value.");
        }
        node2 = lrq.aad("SFCannonInfoCannonKillDamageMagnitude", node);
        float f11 = lrq.aba(node2);
        if (f10 < 0.0f || f8 > 50.0f) {
            throw new aci("Node 'SFCannonInfoCannonKillDamageMagnitude' has invalid value.");
        }
        cks cks2 = new cks();
        cks2.agq(f3);
        cks2.ben(n);
        cks2.beq(n2);
        cks2.amu(string4);
        cks2.aie(f);
        cks2.beo(cku2.getType());
        cks2.aai(n3);
        cks2.anb(string2);
        cks2.anh(bl);
        cks2.anc(string3);
        cks2.aik(f2);
        cks2.bep(n4);
        cks2.aig(f4);
        cks2.aii(f5);
        cks2.aih(f6);
        cks2.aif(f7);
        cks2.aij(f8);
        cks2.amx(string7);
        cks2.amv(string8);
        cks2.amw(string9);
        cks2.amy(string10);
        cks2.amz(string11);
        cks2.ana(string12);
        cks2.and(string14);
        cks2.aim(f10);
        cks2.ail(f9);
        cks2.ain(f11);
        cks2.ane(string13);
        cks2.clj();
        return cks2;
    }
}

