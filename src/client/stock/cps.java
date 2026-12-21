// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants$ItemTier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public abstract class cps
extends cgf {
    private static int dah = 1;
    protected cpc qqj = null;
    protected Map qms = ner.rzk();
    protected Map qmt = new EnumMap(SFPaperdollConstants$LayerTypes.class);
    protected Map qqk = null;
    protected SFColorRGBA gsx = new SFColorRGBA(1.0f, 1.0f, 1.0f);
    protected SFColorRGBA gsy = new SFColorRGBA(1.0f, 1.0f, 1.0f);
    protected cqd qmu = null;
    protected Map qql = ner.rzk();
    protected boolean qqm = false;
    protected boolean qqn = false;
    protected boolean qqo = false;
    protected boolean qqp = false;
    protected int qqq = 0;
    protected SFGUID cnoe = null;

    public cqd wxs() {
        return this.qmu;
    }

    public cps() {
        this.ObjectType = 107;
    }

    public final cpc gsn() {
        return this.qqj;
    }

    public final void aaa(cpc cpc2) {
        assert (cpc2 != null);
        this.qqj = cpc2;
        this.qqm = SFGamelogicInfo.sby().adz(this.qqj.getResourceType(), SFResourceConstants.ucs);
        if (this.Initialized && !this.qqn && this.qqj.gdz() != null) {
            if (this instanceof cpx) {
                this.gsx();
            } else if (!this.qqo) {
                this.sendAddStatusObserverMessage(this.qqj.gdz().getGUID());
            }
        }
    }

    public final Map gso() {
        return this.qmt;
    }

    public final Map gsp() {
        return this.qqk;
    }

    public final SFColorRGBA gsq() {
        return this.gsx;
    }

    public final SFColorRGBA gsr() {
        return this.gsy;
    }

    public String bhc(int n) {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
        for (Map.Entry entry : this.qql.entrySet()) {
            Object object;
            int n2 = SFGamelogicInfo.sby().arm((String)entry.getKey());
            if (!SFGamelogicInfo.sby().adz(njb2.getType(), n2)) continue;
            Map map2 = (Map)entry.getValue();
            if (njb2.sjl() && (object = (nje)map2.get((Object)SFResourceConstants$ItemTier.Common)) != null) {
                return ((nje)map2.get((Object)SFResourceConstants$ItemTier.Common)).kfe();
            }
            object = map2.entrySet().iterator();
            while (object.hasNext()) {
                SFResourceConstants$ItemTier sFResourceConstants$ItemTier;
                Map.Entry entry2 = (Map.Entry)object.next();
                dex dex2 = (dex)SFGamelogicInfo.scr().get(SFGamelogicInfo.sby().dww(njb2.getType()));
                SFResourceConstants$ItemTier sFResourceConstants$ItemTier2 = SFResourceConstants$ItemTier.byRank(dex2.vkr);
                if (!sFResourceConstants$ItemTier2.equals((Object)(sFResourceConstants$ItemTier = SFResourceConstants$ItemTier.valueOf(((nje)entry2.getValue()).sjo())))) continue;
                return ((nje)entry2.getValue()).kfe();
            }
        }
        return njb2.kfe();
    }

    public final boolean aab(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes, int n) {
        cpf cpf2 = (cpf)this.qmt.get((Object)sFPaperdollConstants$LayerTypes);
        if (cpf2 == null) {
            return false;
        }
        return cpf2.ResourceType == n;
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": GUID=");
        stringBuilder.append(this.GUID);
        if (this.qqj != null) {
            stringBuilder.append(" ResourceType='");
            stringBuilder.append(SFGamelogicInfo.sby().dww(this.qqj.getResourceType()));
            stringBuilder.append("'");
        }
        return stringBuilder.toString();
    }

    protected final float bhd(int n) {
        assert (this.qqj != null);
        if (this.qqj instanceof SFPhysicalObject) {
            return ((SFPhysicalObject)((Object)this.qqj)).gvx().adf(n);
        }
        if (this.qqj instanceof cow) {
            return ((cow)this.qqj).bgo(n);
        }
        nhv.aav(5, "SFPaperdollManager", "getFloatAttributeValue() Unhandled dressableobject provided: " + this.qqj.getClass().getName());
        return 0.0f;
    }

    protected final SFGUID gss() {
        assert (this.qqj != null);
        assert (this.qqj.gdz() != null);
        return this.qqj.gdz().getGUID();
    }

    protected final SFVector3 gst() {
        assert (this.qqj != null);
        assert (this.qqj.gdz() != null);
        return this.qqj.gdz().gav();
    }

    protected final int gsu() {
        assert (this.qqj != null);
        if (this.qqj instanceof cza) {
            return ((cza)this.qqj).hve();
        }
        nhv.aav(5, "SFPaperdollManager", "getObjectNPCType() Invalid dressable object set: " + this.qqj.getClass().getName());
        return -1;
    }

    protected final String gsv() {
        return SFGamelogicInfo.sby().dww(this.gsw());
    }

    protected final int gsw() {
        assert (this.qqj != null);
        return this.qqj.getResourceType();
    }

    protected abstract void gsx();

    protected final void sendAddStatusObserverMessage(SFGUID sFGUID) {
        assert (this.Initialized);
        assert (this instanceof cpt);
        assert (sFGUID != null);
        assert (!this.qqo);
        this.qqq = dah++;
        gep gep2 = (gep)this.MessageDelegator.aap(12292, this.GUID, net.bowd);
        gep2.nhn = this.qqq;
        gep2.aake = 2;
        gep2.aakf = sFGUID;
        this.MessageDelegator.abd(gep2);
        this.qqo = true;
        this.cnoe = sFGUID;
    }

    protected final void sendRemoveStatusObserverMessage(SFGUID sFGUID) {
        assert (this.Initialized);
        assert (this instanceof cpt);
        assert (sFGUID != null);
        assert (this.qqo);
        assert (!this.qqp);
        gev gev2 = (gev)this.MessageDelegator.aap(12293, this.GUID, net.bowd);
        gev2.aakf = sFGUID;
        this.MessageDelegator.abd(gev2);
        this.qqp = true;
        this.qqq = 0;
    }
}

