// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class gw {
    public static final hhc ly = new hhc(0, 1, 0);

    public void E(String string) {
        if (string == null) {
            throw new cml("FilePath is null.");
        }
        Document document = jqv.pK(string);
        jqv.c(document, ly);
        try {
            NodeList nodeList = document.getElementsByTagName("SFCannonInfo");
            if (nodeList.getLength() == 0) {
                return;
            }
            Map map2 = hsj.bvV();
            cvt cvt2 = null;
            String string2 = null;
            for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
                cvt2 = null;
                try {
                    cvt2 = this.g(nodeList.item(i2));
                    int n2 = cvt2.br();
                    string2 = hsj.bvJ().getName(n2);
                    if (map2.containsKey(new Integer(cvt2.br()))) {
                        throw new iyg("A cannoninfo with ResourceName='" + string2 + "' already exists.");
                    }
                    map2.put(new Integer(n2), cvt2);
                    continue;
                }
                catch (iyg iyg2) {
                    if (cvt2 != null && string2 != null) {
                        throw new iyg("Parsing of cannoninfo With ResourceName'" + string2 + "' failed.", iyg2);
                    }
                    throw new iyg("Parsing of cannoninfo " + i2 + " failed.", iyg2);
                }
            }
        }
        catch (iyg iyg3) {
            throw new iyg("Parsing of file '" + string + "' failed.", iyg3);
        }
    }

    private cvt g(Node node) {
        Node node2 = jqv.i("SFResourceName", node);
        String string = jqv.dJ(node2);
        if (string == null || string.trim().equals("")) {
            throw new fwd("Node 'SFResourceName' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoGunType", node);
        String string2 = jqv.dJ(node2);
        if (string2 == null || string2.trim().equals("")) {
            throw new fwd("Node 'SFCannonInfoGunType' has invalid value.");
        }
        String string3 = "";
        node2 = jqv.f("SFCannonInfoLineFireEffect", node);
        if (node2 != null && ((string3 = jqv.dJ(node2)) == null || string3.trim().equals(""))) {
            throw new fwd("Node 'SFCannonInfoLineFireEffect' has invalid value.");
        }
        node2 = jqv.i("SFMissileInfoName", node);
        String string4 = jqv.dJ(node2);
        if (string4 == null || string4.trim().equals("")) {
            throw new fwd("Node 'SFMissileInfoName' has invalid value.");
        }
        aod aod2 = (aod)hsj.bvU().get(string4);
        if (aod2 == null) {
            throw new fwd("MissileInfoName '" + string4 + "' is Invalid.");
        }
        node2 = jqv.i("SFMissileRadius", node);
        float f2 = jqv.dL(node2);
        if (f2 < 0.0f) {
            throw new fwd("Node 'SFMissileRadius' has invalid value.");
        }
        float f3 = 0.0f;
        node2 = jqv.f("SFCannonInfoLineLength", node);
        if (node2 != null && (f3 = jqv.dL(node2)) < 0.0f) {
            throw new fwd("Node 'SFCannonInfoLineLength' has invalid value.");
        }
        node2 = jqv.i("SFDamage", node);
        float f4 = jqv.dL(node2);
        node2 = jqv.i("SFDamageName", node);
        String string5 = jqv.dJ(node2);
        if (string5 == null || string5.trim().equals("")) {
            throw new fwd("Node 'SFDamageName' has invalid value.");
        }
        int n2 = hsj.bvG().getType(string5);
        if (n2 < 0) {
            throw new fwd("Damage Effect '" + string5 + "' doesn't exist in effect tree.");
        }
        node2 = jqv.i("SFDamageName2", node);
        String string6 = jqv.dJ(node2);
        if (string6 == null) {
            throw new fwd("Node 'SFDamageName2' has invalid value.");
        }
        int n3 = -1;
        if (!string6.trim().equals("") && (n3 = hsj.bvG().getType(string6)) < 0) {
            throw new fwd("Damage Effect '" + string6 + "' doesn't exist in effect tree.");
        }
        int n4 = hsj.bvJ().getType(string);
        if (n4 < 0) {
            throw new fwd("ResourceName '" + string + "' doesn't exist in resource tree.");
        }
        node2 = jqv.i("SFCannonInfoAmmo", node);
        int n5 = jqv.dO(node2);
        if (n5 < -1 || n5 > 1000) {
            throw new fwd("Node 'SFCannonInfoAmmo' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoMainGun", node);
        boolean bl2 = jqv.dQ(node2);
        node2 = jqv.i("SFCannonInfoMaxSpeed", node);
        float f5 = jqv.dL(node2);
        if (f5 < 0.0f || f5 > 4.0f) {
            throw new fwd("Node 'SFCannonInfoMaxSpeed' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoYawTurnAngle", node);
        float f6 = jqv.dL(node2);
        if (f6 < 0.0f || (double)f6 > Math.PI) {
            throw new fwd("Node 'SFCannonInfoYawTurnAngle' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoPitchTurnAngle", node);
        float f7 = jqv.dL(node2);
        if (f7 < 0.0f || (double)f7 > Math.PI) {
            throw new fwd("Node 'SFCannonInfoPitchTurnAngle' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoAccelerationTime", node);
        float f8 = jqv.dL(node2);
        if (f8 < 0.0f || f8 > 5.0f) {
            throw new fwd("Node 'SFCannonInfoAccelerationTime' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoReloadTimer", node);
        float f9 = jqv.dL(node2);
        if (f9 < 0.0f || f9 > 100.0f) {
            throw new fwd("Node 'SFCannonInfoReloadTimer' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoSpawnEffect", node);
        String string7 = jqv.dJ(node2);
        if (string7 == null || string7.trim().equals("")) {
            throw new fwd("Node 'SFCannonInfoSpawnEffect' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoDamageEffect", node);
        String string8 = jqv.dJ(node2);
        if (string8 == null || string8.trim().equals("")) {
            throw new fwd("Node 'SFCannonInfoDamageEffect' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoKillEffect", node);
        String string9 = jqv.dJ(node2);
        if (string9 == null || string9.trim().equals("")) {
            throw new fwd("Node 'SFCannonInfoKillEffect' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoNoAmmoEffect", node);
        String string10 = jqv.dJ(node2);
        if (string10 == null || string10.trim().equals("")) {
            throw new fwd("Node 'SFCannonInfoNoAmmoEffect' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoExplosionEffectNormal", node);
        String string11 = jqv.dJ(node2);
        if (string11 == null || string11.trim().equals("")) {
            throw new fwd("Node 'SFCannonInfoExplosionEffectNormal' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoExplosionEffectWater", node);
        String string12 = jqv.dJ(node2);
        if (string12 == null || string12.trim().equals("")) {
            throw new fwd("Node 'SFCannonInfoExplosionEffectWater' has invalid value.");
        }
        String string13 = "";
        node2 = jqv.j("SFCannonInfoRelationSFX", node);
        if (node2 != null && ((string13 = jqv.dJ(node2)) == null || string13.trim().equals(""))) {
            throw new fwd("Node 'SFCannonInfoRelationSFX' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoPrepareToKillEffect", node);
        String string14 = jqv.dJ(node2);
        if (string14 == null || string14.trim().equals("")) {
            throw new fwd("Node 'SFCannonInfoPrepareToKillEffect' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoCannonKillExplosionRadius", node);
        float f10 = jqv.dL(node2);
        if (f10 < 0.0f || f9 > 50.0f) {
            throw new fwd("Node 'SFCannonInfoCannonKillExplosionRadius' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoCannonKillExplosionForce", node);
        float f11 = jqv.dL(node2);
        if (f11 < 0.0f || f9 > 10.0f) {
            throw new fwd("Node 'SFCannonInfoCannonKillExplosionForce' has invalid value.");
        }
        node2 = jqv.i("SFCannonInfoCannonKillDamageMagnitude", node);
        float f12 = jqv.dL(node2);
        if (f11 < 0.0f || f9 > 50.0f) {
            throw new fwd("Node 'SFCannonInfoCannonKillDamageMagnitude' has invalid value.");
        }
        cvt cvt2 = new cvt();
        cvt2.ed(f4);
        cvt2.mz(n2);
        cvt2.mC(n3);
        cvt2.fT(string4);
        cvt2.ee(f2);
        cvt2.mA(aod2.getType());
        cvt2.S(n4);
        cvt2.ga(string2);
        cvt2.eW(bl2);
        cvt2.gb(string3);
        cvt2.q(f3);
        cvt2.mB(n5);
        cvt2.eg(f5);
        cvt2.ei(f6);
        cvt2.eh(f7);
        cvt2.ef(f8);
        cvt2.ej(f9);
        cvt2.fW(string7);
        cvt2.fU(string8);
        cvt2.fV(string9);
        cvt2.fX(string10);
        cvt2.fY(string11);
        cvt2.fZ(string12);
        cvt2.gc(string14);
        cvt2.el(f11);
        cvt2.ek(f10);
        cvt2.em(f12);
        cvt2.gd(string13);
        cvt2.akg();
        return cvt2;
    }
}

