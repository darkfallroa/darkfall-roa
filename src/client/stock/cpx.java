// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants$ItemTier;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class cpx
extends cps {
    private Map qrp = null;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public Map gtu() {
        return this.qrp;
    }

    public final void gtv() {
        if (this.qrp == null) {
            return;
        }
        Iterator iterator = this.qrp.values().iterator();
        while (iterator.hasNext()) {
            this.aac((cpf)iterator.next());
        }
        this.qrp = null;
    }

    @Override
    public final void initialize() {
        assert (!this.Initialized);
        assert (!this.qqn);
        assert (this.qqj != null);
        assert (this.qqj.gdz() != null);
        this.Initialized = true;
        this.gsx();
    }

    public final void abu(cdi cdi2) {
        assert (cdi2 != null);
        int n = cdi2.getResourceType();
        if (ResourceTree.adz(n, SFResourceConstants.uja)) {
            assert (cdi2.dpb());
            assert (cdi2.fnp());
            cov cov2 = (cov)this.qms.get(cdi2.getGUID());
            if (cov2 == null) {
                nhv.aav(5, "SFPaperdollManagerServer", "notifyDurabilityChanged() Could not find apparelitem " + String.valueOf(cdi2.getGUID()));
                return;
            }
            cov2.qmg = cdi2.foh();
            cov2.qmh = cdi2.foi();
            heg heg2 = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
            heg2.afnn = 4;
            heg2.goz = 3;
            heg2.qnd = cov2.gqi();
            this.MessageDelegator.abd(heg2);
        } else if (ResourceTree.adz(n, SFResourceConstants.urk)) {
            assert (cdi2.dpb());
            assert (this.qmu != null);
            assert (this.qmu.GUID.equals(cdi2.getGUID()));
            this.qmu.qmg = cdi2.foh();
            heg heg3 = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
            heg3.afnn = 16;
            heg3.goz = 8;
            heg3.qmu = this.qmu.gun();
            this.MessageDelegator.abd(heg3);
        } else if (ResourceTree.adz(n, SFResourceConstants.ugx)) {
            assert (cdi2.dpb());
            assert (this.qmu != null);
            assert (this.qmu.GUID.equals(cdi2.getGUID()));
            this.qmu.qmg = cdi2.foh();
            heg heg4 = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
            heg4.afnn = 16;
            heg4.goz = 8;
            heg4.qmu = this.qmu.gun();
            this.MessageDelegator.abd(heg4);
        }
    }

    public boolean gtw() {
        if (this.qmu == null) {
            return true;
        }
        return this.qmu.gph;
    }

    public final boolean aac(cpf cpf2) {
        assert (cpf2 != null);
        cpp cpp2 = new cpp(cpf2.ResourceType);
        if (!this.qqk.containsKey(cpp2)) {
            nhv.aav(5, "SFPaperdollManagerServer", "notifyFeatureAdded() No paperdollitem mapped to key: " + String.valueOf(cpp2));
            return false;
        }
        cpf cpf3 = (cpf)this.qmt.get((Object)cpf2.hdo);
        if (cpf3 != null) {
            // empty if block
        }
        this.qmt.put(cpf2.hdo, cpf2);
        heg heg2 = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
        heg2.afnn = 8;
        heg2.goz = 4;
        heg2.qnr = cpf2.gqx();
        this.MessageDelegator.abd(heg2);
        return true;
    }

    public final boolean aad(cpf cpf2) {
        assert (cpf2 != null);
        cpp cpp2 = new cpp(cpf2.ResourceType);
        if (!this.qqk.containsKey(cpp2)) {
            nhv.aav(5, "SFPaperdollManagerServer", "notifyFeatureRemoved() No paperdollitem mapped to key: " + String.valueOf(cpp2));
            return false;
        }
        cpf cpf3 = (cpf)this.qmt.remove((Object)cpf2.hdo);
        if (cpf3 == null) {
            nhv.aav(5, "SFPaperdollManagerServer", "notifyFeatureRemoved() Could not find featureitem for layertype '" + cpf2.ciz() + "'");
            return false;
        }
        heg heg2 = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
        heg2.afnn = 8;
        heg2.goz = 5;
        heg2.qnr = cpf2.gqx();
        this.MessageDelegator.abd(heg2);
        return true;
    }

    public final void aai(SFColorRGBA sFColorRGBA) {
        assert (this.gsx != null);
        assert (sFColorRGBA != null);
        this.gsx = sFColorRGBA;
        if (!this.Initialized) {
            return;
        }
        heg heg2 = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
        heg2.afnn = 1;
        heg2.gsx = this.gsx;
        this.MessageDelegator.abd(heg2);
    }

    public final void aah(cdi cdi2, boolean bl) {
        Object object;
        cpo cpo2;
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (!cdi2.fnp());
        cdi2.aky(true);
        cov cov2 = new cov();
        cov2.GUID = cdi2.getGUID();
        cov2.ResourceType = cdi2.getResourceType();
        cov2.qmf = bl;
        cov2.qmg = cdi2.foh();
        cov2.qno = this.bhc(cdi2.getResourceType());
        cov2.qmh = cdi2.foi();
        if (bl && (cpo2 = (cpo)this.qqk.get(object = new cpp(cdi2.getResourceType()))) == null) {
            nhv.aav(5, "SFPaperdollManagerServer", "notifyItemAttached() No paperdollitem mapped to key: " + String.valueOf(object));
            nhv.aav(5, "SFPaperdollManagerServer", "notifyItemAttached() Item " + String.valueOf(cdi2.getGUID()) + " could not be visually attached.");
            return;
        }
        this.qms.put(cov2.GUID, cov2);
        object = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
        ((heg)object).afnn = 4;
        ((heg)object).goz = 1;
        ((heg)object).qnd = cov2.gqi();
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    public final void abv(cdi cdi2) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (cdi2.fnp());
        cdi2.aky(false);
        cov cov2 = (cov)this.qms.remove(cdi2.getGUID());
        if (cov2 == null) {
            nhv.aav(5, "SFPaperdollManagerServer", "notifyItemDetached() Could not find apparelitem for item " + String.valueOf(cdi2.getGUID()));
            return;
        }
        heg heg2 = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
        heg2.afnn = 4;
        heg2.goz = 2;
        heg2.qnd = cov2.gqi();
        this.MessageDelegator.abd(heg2);
    }

    public final void aaj(SFColorRGBA sFColorRGBA) {
        assert (this.gsy != null);
        assert (sFColorRGBA != null);
        this.gsy = sFColorRGBA;
        if (!this.Initialized) {
            return;
        }
        heg heg2 = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
        heg2.afnn = 2;
        heg2.gsy = this.gsy;
        this.MessageDelegator.abd(heg2);
    }

    public final void abw(cdi cdi2) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (cdi2.cbl());
        assert (!cdi2.fnp());
        assert (this.qmu == null);
        cdi2.aky(true);
        this.qmu = new cqd();
        this.qmu.GUID = cdi2.getGUID();
        this.qmu.ResourceType = cdi2.getResourceType();
        this.qmu.qno = this.bhc(cdi2.getResourceType());
        this.qmu.gph = true;
        heg heg2 = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
        heg2.afnn = 16;
        heg2.goz = 6;
        heg2.qmu = this.qmu.gun();
        this.MessageDelegator.abd(heg2);
    }

    public void aaa(gpx gpx2) {
        this.aod("resetSkinOnLayer() Resetting skin on layer: " + gpx2.ajok);
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.getLayerType(gpx2.ajok);
        if (sFPaperdollConstants$LayerTypes == null) {
            this.aod("resetSkinOnLayer() layer type is null");
            return;
        }
        if (sFPaperdollConstants$LayerTypes.equals((Object)SFPaperdollConstants$LayerTypes.LAYER_UNDEFINED)) {
            this.aod("resetSkinOnLayer() layer is LAYER_UNDEFINED");
            return;
        }
        if (gpx2.ajoj == null) {
            this.aod("resetSkinOnLayer() message.skinItem is null!");
            return;
        }
        Map map2 = (Map)this.qql.get(gpx2.ajoj.getResourceName());
        if (map2 == null) {
            this.aod("resetSkinOnLayer() skin map is null!");
            return;
        }
        Iterator iterator = map2.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            SFResourceConstants$ItemTier sFResourceConstants$ItemTier = (SFResourceConstants$ItemTier)((Object)entry.getKey());
            nje nje2 = (nje)entry.getValue();
            SFResourceConstants$ItemTier sFResourceConstants$ItemTier2 = SFResourceConstants$ItemTier.valueOf(gpx2.ajoj.sjo());
            if (!sFResourceConstants$ItemTier.equals((Object)sFResourceConstants$ItemTier2)) continue;
            iterator.remove();
        }
        this.aal(SFPaperdollConstants$LayerTypes.getLayerType(gpx2.ajok));
    }

    public void aab(gpx gpx2) {
        SFResourceConstants$ItemTier sFResourceConstants$ItemTier;
        nje nje2;
        if (gpx2.ajoj == null) {
            this.aod("setSkinForLayer() message.skinItem is null");
            return;
        }
        if (gpx2.ajoj.fnn().equals((Object)SFPaperdollConstants$LayerTypes.LAYER_UNDEFINED)) {
            this.aod("setSkinForLayer() message.skinItem.layerType == LAYER_UNDEFINED");
            return;
        }
        Map map2 = (Map)this.qql.get(gpx2.ajoj.getResourceName());
        if (map2 == null) {
            this.aod("setSkinForLayer() skins map is null, creating hashmap");
            map2 = ner.rzk();
        }
        if ((nje2 = (nje)map2.get((Object)(sFResourceConstants$ItemTier = SFResourceConstants$ItemTier.valueOf(gpx2.ajoj.sjo())))) != null && nje2.kfe().equals(gpx2.ajoj.kfe())) {
            this.aod("setSkinForlayer() This skin is already available!");
            return;
        }
        map2.put(sFResourceConstants$ItemTier, gpx2.ajoj);
        this.qql.put(gpx2.ajoj.getResourceName(), map2);
        this.aal(gpx2.ajoj.fnn());
    }

    private void aal(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        if (sFPaperdollConstants$LayerTypes == null) {
            this.aod("refreshCurrentSkin() layerType is null");
            return;
        }
        if (sFPaperdollConstants$LayerTypes.equals((Object)SFPaperdollConstants$LayerTypes.LAYER_WEAPON)) {
            if (this.qmu == null) {
                this.aod("refreshCurrentSkin() we don't have a weapon item, so we'll stop here.");
                return;
            }
            this.qmu.qno = this.bhc(this.qmu.ResourceType);
            heg heg2 = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
            heg2.afnn = 16;
            heg2.goz = 8;
            heg2.qmu = this.qmu.gun();
            this.aod("refreshCurrentSkin() WeaponItem Updated, updating WorldStateManager.");
            this.MessageDelegator.abd(heg2);
        } else if (sFPaperdollConstants$LayerTypes.equals((Object)SFPaperdollConstants$LayerTypes.LAYER_SHIELD)) {
            cov cov2 = this.gtc();
            if (cov2 == null) {
                this.aod("refreshCurrentSkin() shield not attached");
                return;
            }
            cov2.qno = this.bhc(cov2.ResourceType);
            heg heg3 = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
            heg3.afnn = 4;
            heg3.goz = 3;
            heg3.qnd = cov2.gqi();
            this.MessageDelegator.abd(heg3);
            this.aod("refreshCurrentSkin() Shield updated, updated WorldStateManager");
        }
    }

    private cov gtc() {
        for (cov cov2 : this.qms.values()) {
            if (!ResourceTree.adz(cov2.ResourceType, SFResourceConstants.ulo)) continue;
            return cov2;
        }
        return null;
    }

    public final void abx(cdi cdi2) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (cdi2.cbl());
        assert (cdi2.fnp());
        assert (this.qmu != null);
        cdi2.aky(false);
        heg heg2 = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
        heg2.afnn = 16;
        heg2.goz = 7;
        heg2.qmu = this.qmu.gun();
        this.MessageDelegator.abd(heg2);
        this.qmu = null;
    }

    public final void aby(cdi cdi2) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (cdi2.cbl());
        assert (cdi2.fnp());
        assert (this.qmu != null);
        this.qmu.gph = true;
        heg heg2 = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
        heg2.afnn = 16;
        heg2.goz = 8;
        heg2.qmu = this.qmu.gun();
        this.MessageDelegator.abd(heg2);
        if (this.qqm) {
            cmg.afg(this.qqj);
        }
    }

    public final void abz(cdi cdi2) {
        assert (this.Initialized);
        assert (cdi2 != null);
        assert (cdi2.foa());
        assert (cdi2.fnp());
        assert (this.qmu != null);
        this.qmu.gph = false;
        heg heg2 = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
        heg2.afnn = 16;
        heg2.goz = 8;
        heg2.qmu = this.qmu.gun();
        this.MessageDelegator.abd(heg2);
    }

    public final void gtx() {
        assert (this.qrp == null);
        this.qrp = new EnumMap(SFPaperdollConstants$LayerTypes.class);
        for (cpf cpf2 : this.qmt.values()) {
            this.qrp.put(cpf2.hdo, cpf2);
            heg heg2 = (heg)this.MessageDelegator.aap(12042, this.GUID, net.boyy);
            heg2.afnn = 8;
            heg2.goz = 5;
            heg2.qnr = cpf2.gqx();
            this.MessageDelegator.abd(heg2);
        }
        this.qmt.clear();
    }

    @Override
    protected final void gsx() {
        assert (this.Initialized);
        assert (!this.qqn);
        assert (this.qqj != null);
        if (SFResourceConstants.bvg(this.gsw())) {
            this.qqk = SFGamelogicInfo.dxa(this.gsw());
            if (this.qqk == null) {
                nhv.aav(5, "SFPaperdollManagerServer", "initializePaperdollManager() PaperdollItemMap is null.");
                return;
            }
        }
    }

    private void aod(String string) {
    }
}

