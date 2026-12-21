// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;

public class fcn
extends ked {
    private Map fWm = null;
    private static dux ResourceTree = hsj.bvJ();

    public Map aMU() {
        return this.fWm;
    }

    public final void aMV() {
        if (this.fWm == null) {
            return;
        }
        Iterator iterator = this.fWm.values().iterator();
        while (iterator.hasNext()) {
            this.b((kts)iterator.next());
        }
        this.fWm = null;
    }

    @Override
    public final void initialize() {
        assert (!this.Initialized);
        assert (!this.kmC);
        assert (this.kmz != null);
        assert (this.kmz.bu() != null);
        this.Initialized = true;
        this.aMX();
    }

    public final void n(buk buk2) {
        assert (buk2 != null);
        int n2 = buk2.br();
        if (ResourceTree.isDescendant(n2, lft.kZT)) {
            assert (buk2.Xa());
            assert (buk2.WV());
            eec eec2 = (eec)this.eh.get(buk2.getGUID());
            if (eec2 == null) {
                dkh.c(5, "SFPaperdollManagerServer", "notifyDurabilityChanged() Could not find apparelitem " + buk2.getGUID());
                return;
            }
            eec2.fgm = buk2.Xh();
            egk egk2 = (egk)this.MessageDelegator.a(12042, this.GUID, bvd.cVY);
            egk2.RV = 4;
            egk2.aGI = 3;
            egk2.dxc = eec2.aAX();
            this.MessageDelegator.w(egk2);
        } else if (ResourceTree.isDescendant(n2, lft.lcr)) {
            assert (buk2.Xa());
            assert (this.ej != null);
            assert (this.ej.GUID.equals(buk2.getGUID()));
            this.ej.fgm = buk2.Xh();
            egk egk3 = (egk)this.MessageDelegator.a(12042, this.GUID, bvd.cVY);
            egk3.RV = 16;
            egk3.aGI = 8;
            egk3.ej = this.ej.bZs();
            this.MessageDelegator.w(egk3);
        } else if (ResourceTree.isDescendant(n2, lft.kZw)) {
            assert (buk2.Xa());
            assert (this.ej != null);
            assert (this.ej.GUID.equals(buk2.getGUID()));
            this.ej.fgm = buk2.Xh();
            egk egk4 = (egk)this.MessageDelegator.a(12042, this.GUID, bvd.cVY);
            egk4.RV = 16;
            egk4.aGI = 8;
            egk4.ej = this.ej.bZs();
            this.MessageDelegator.w(egk4);
        }
    }

    public boolean Kz() {
        if (this.ej == null) {
            return true;
        }
        return this.ej.cRu;
    }

    public final boolean b(kts kts2) {
        assert (kts2 != null);
        irl irl2 = new irl(kts2.ResourceType);
        if (!this.kmA.containsKey(irl2)) {
            dkh.c(5, "SFPaperdollManagerServer", "notifyFeatureAdded() No paperdollitem mapped to key: " + irl2);
            return false;
        }
        kts kts3 = (kts)this.ei.get((Object)kts2.br);
        if (kts3 != null) {
            // empty if block
        }
        this.ei.put(kts2.br, kts2);
        egk egk2 = (egk)this.MessageDelegator.a(12042, this.GUID, bvd.cVY);
        egk2.RV = 8;
        egk2.aGI = 4;
        egk2.cQd = kts2.cgk();
        this.MessageDelegator.w(egk2);
        return true;
    }

    public final boolean c(kts kts2) {
        assert (kts2 != null);
        irl irl2 = new irl(kts2.ResourceType);
        if (!this.kmA.containsKey(irl2)) {
            dkh.c(5, "SFPaperdollManagerServer", "notifyFeatureRemoved() No paperdollitem mapped to key: " + irl2);
            return false;
        }
        kts kts3 = (kts)this.ei.remove((Object)kts2.br);
        if (kts3 == null) {
            dkh.c(5, "SFPaperdollManagerServer", "notifyFeatureRemoved() Could not find featureitem for layertype '" + kts2.WZ() + "'");
            return false;
        }
        egk egk2 = (egk)this.MessageDelegator.a(12042, this.GUID, bvd.cVY);
        egk2.RV = 8;
        egk2.aGI = 5;
        egk2.cQd = kts2.cgk();
        this.MessageDelegator.w(egk2);
        return true;
    }

    public final void K(SFColorRGBA sFColorRGBA) {
        assert (this.kD != null);
        assert (sFColorRGBA != null);
        this.kD = sFColorRGBA;
        if (!this.Initialized) {
            return;
        }
        egk egk2 = (egk)this.MessageDelegator.a(12042, this.GUID, bvd.cVY);
        egk2.RV = 1;
        egk2.kD = this.kD;
        this.MessageDelegator.w(egk2);
    }

    public final void a(buk buk2, boolean bl2) {
        Object object;
        kzt kzt2;
        assert (this.Initialized);
        assert (buk2 != null);
        assert (!buk2.WV());
        buk2.dH(true);
        eec eec2 = new eec();
        eec2.GUID = buk2.getGUID();
        eec2.ResourceType = buk2.br();
        eec2.fgl = bl2;
        eec2.fgm = buk2.Xh();
        if (bl2 && (kzt2 = (kzt)this.kmA.get(object = new irl(buk2.br()))) == null) {
            dkh.c(5, "SFPaperdollManagerServer", "notifyItemAttached() No paperdollitem mapped to key: " + object);
            dkh.c(5, "SFPaperdollManagerServer", "notifyItemAttached() Item " + buk2.getGUID() + " could not be visually attached.");
            return;
        }
        this.eh.put(eec2.GUID, eec2);
        object = (egk)this.MessageDelegator.a(12042, this.GUID, bvd.cVY);
        ((egk)object).RV = 4;
        ((egk)object).aGI = 1;
        ((egk)object).dxc = eec2.aAX();
        this.MessageDelegator.w((SFMessageBase)object);
    }

    public final void o(buk buk2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.WV());
        buk2.dH(false);
        eec eec2 = (eec)this.eh.remove(buk2.getGUID());
        if (eec2 == null) {
            dkh.c(5, "SFPaperdollManagerServer", "notifyItemDetached() Could not find apparelitem for item " + buk2.getGUID());
            return;
        }
        egk egk2 = (egk)this.MessageDelegator.a(12042, this.GUID, bvd.cVY);
        egk2.RV = 4;
        egk2.aGI = 2;
        egk2.dxc = eec2.aAX();
        this.MessageDelegator.w(egk2);
    }

    public final void L(SFColorRGBA sFColorRGBA) {
        assert (this.kE != null);
        assert (sFColorRGBA != null);
        this.kE = sFColorRGBA;
        if (!this.Initialized) {
            return;
        }
        egk egk2 = (egk)this.MessageDelegator.a(12042, this.GUID, bvd.cVY);
        egk2.RV = 2;
        egk2.kE = this.kE;
        this.MessageDelegator.w(egk2);
    }

    public final void p(buk buk2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.WU());
        assert (!buk2.WV());
        assert (this.ej == null);
        buk2.dH(true);
        this.ej = new kfq();
        this.ej.GUID = buk2.getGUID();
        this.ej.ResourceType = buk2.br();
        this.ej.cRu = true;
        egk egk2 = (egk)this.MessageDelegator.a(12042, this.GUID, bvd.cVY);
        egk2.RV = 16;
        egk2.aGI = 6;
        egk2.ej = this.ej.bZs();
        this.MessageDelegator.w(egk2);
    }

    public final void q(buk buk2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.WU());
        assert (buk2.WV());
        assert (this.ej != null);
        buk2.dH(false);
        egk egk2 = (egk)this.MessageDelegator.a(12042, this.GUID, bvd.cVY);
        egk2.RV = 16;
        egk2.aGI = 7;
        egk2.ej = this.ej.bZs();
        this.MessageDelegator.w(egk2);
        this.ej = null;
    }

    public final void j(buk buk2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.WU());
        assert (buk2.WV());
        assert (this.ej != null);
        this.ej.cRu = true;
        egk egk2 = (egk)this.MessageDelegator.a(12042, this.GUID, bvd.cVY);
        egk2.RV = 16;
        egk2.aGI = 8;
        egk2.ej = this.ej.bZs();
        this.MessageDelegator.w(egk2);
    }

    public final void k(buk buk2) {
        assert (this.Initialized);
        assert (buk2 != null);
        assert (buk2.Xc());
        assert (buk2.WV());
        assert (this.ej != null);
        this.ej.cRu = false;
        egk egk2 = (egk)this.MessageDelegator.a(12042, this.GUID, bvd.cVY);
        egk2.RV = 16;
        egk2.aGI = 8;
        egk2.ej = this.ej.bZs();
        this.MessageDelegator.w(egk2);
    }

    public final void aMW() {
        assert (this.fWm == null);
        this.fWm = new EnumMap(SFPaperdollConstants$LayerTypes.class);
        for (kts kts2 : this.ei.values()) {
            this.fWm.put(kts2.br, kts2);
            egk egk2 = (egk)this.MessageDelegator.a(12042, this.GUID, bvd.cVY);
            egk2.RV = 8;
            egk2.aGI = 5;
            egk2.cQd = kts2.cgk();
            this.MessageDelegator.w(egk2);
        }
        this.ei.clear();
    }

    @Override
    protected final void aMX() {
        assert (this.Initialized);
        assert (!this.kmC);
        assert (this.kmz != null);
        if (lft.Kz(this.ajt())) {
            this.kmA = hsj.AL(this.ajt());
            if (this.kmA == null) {
                dkh.c(5, "SFPaperdollManagerServer", "initializePaperdollManager() PaperdollItemMap is null.");
                return;
            }
        }
    }
}

