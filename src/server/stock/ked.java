// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class ked
extends esw {
    private static int jV = 1;
    protected rw kmz = null;
    protected Map eh = kvs.cgz();
    protected Map ei = new EnumMap(SFPaperdollConstants$LayerTypes.class);
    protected Map kmA = null;
    protected SFColorRGBA kD = new SFColorRGBA(1.0f, 1.0f, 1.0f);
    protected SFColorRGBA kE = new SFColorRGBA(1.0f, 1.0f, 1.0f);
    protected kfq ej = null;
    protected boolean kmB = false;
    protected boolean kmC = false;
    protected boolean kmD = false;
    protected boolean kmE = false;
    protected int kmF = 0;

    public ked() {
        this.ObjectType = 107;
    }

    public final rw bYg() {
        return this.kmz;
    }

    public final void a(rw rw2) {
        assert (rw2 != null);
        this.kmz = rw2;
        this.kmB = hsj.bvJ().isDescendant(this.kmz.br(), lft.kYg);
        if (this.Initialized && !this.kmC && this.kmz.bu() != null) {
            if (this instanceof fcn) {
                this.aMX();
            } else if (!this.kmD) {
                this.sendAddStatusObserverMessage(this.kmz.bu().getGUID());
            }
        }
    }

    public final Map bYh() {
        return this.ei;
    }

    public final Map bYi() {
        return this.kmA;
    }

    public final SFColorRGBA bYj() {
        return this.kD;
    }

    public final SFColorRGBA bYk() {
        return this.kE;
    }

    public final boolean c(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes, int n2) {
        kts kts2 = (kts)this.ei.get((Object)sFPaperdollConstants$LayerTypes);
        if (kts2 == null) {
            return false;
        }
        return kts2.ResourceType == n2;
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": GUID=");
        stringBuilder.append(this.GUID);
        if (this.kmz != null) {
            stringBuilder.append(" ResourceType='");
            stringBuilder.append(hsj.bvJ().getName(this.kmz.br()));
            stringBuilder.append("'");
        }
        return stringBuilder.toString();
    }

    protected final float q(int n2) {
        assert (this.kmz != null);
        if (this.kmz instanceof gcu) {
            return ((gcu)((Object)this.kmz)).aup().q(n2);
        }
        if (this.kmz instanceof cs) {
            return ((cs)this.kmz).q(n2);
        }
        dkh.c(5, "SFPaperdollManager", "getFloatAttributeValue() Unhandled dressableobject provided: " + this.kmz.getClass().getName());
        return 0.0f;
    }

    protected final SFGUID cp() {
        assert (this.kmz != null);
        assert (this.kmz.bu() != null);
        return this.kmz.bu().getGUID();
    }

    protected final SFVector3 ahN() {
        assert (this.kmz != null);
        assert (this.kmz.bu() != null);
        return this.kmz.bu().getPosition();
    }

    protected final int bYl() {
        assert (this.kmz != null);
        if (this.kmz instanceof ifc) {
            return ((ifc)this.kmz).mM();
        }
        dkh.c(5, "SFPaperdollManager", "getObjectNPCType() Invalid dressable object set: " + this.kmz.getClass().getName());
        return -1;
    }

    protected final String aju() {
        return hsj.bvJ().getName(this.ajt());
    }

    protected final int ajt() {
        assert (this.kmz != null);
        return this.kmz.br();
    }

    protected abstract void aMX();

    protected final void sendAddStatusObserverMessage(SFGUID sFGUID) {
        assert (this.Initialized);
        assert (this instanceof lbg);
        assert (sFGUID != null);
        assert (!this.kmD);
        this.kmF = jV++;
        kz kz2 = (kz)this.MessageDelegator.a(12292, this.GUID, bvd.cUM);
        kz2.bu = this.kmF;
        kz2.ri = 2;
        kz2.rj = sFGUID;
        this.MessageDelegator.w(kz2);
        this.kmD = true;
    }

    protected final void sendRemoveStatusObserverMessage(SFGUID sFGUID) {
        assert (this.Initialized);
        assert (this instanceof lbg);
        assert (sFGUID != null);
        assert (this.kmD);
        assert (!this.kmE);
        hki hki2 = (hki)this.MessageDelegator.a(12293, this.GUID, bvd.cUM);
        hki2.rj = sFGUID;
        this.MessageDelegator.w(hki2);
        this.kmE = true;
        this.kmF = 0;
    }
}

