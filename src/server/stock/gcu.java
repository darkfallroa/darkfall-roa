// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class gcu
extends esw {
    protected final boolean ServerObject;
    private int ResourceType = 0;
    private int jW = 1;
    private bdf nH = null;
    private ljh hec = null;
    private final dxl eDg;
    private khm hed = null;
    private List hee = kvs.Il(2);
    private dsi hef = null;
    private List ckI = null;
    private SFGUID heg = null;
    protected static dux si = hsj.bvG();
    protected static dux Xl = hsj.bvK();
    protected static dux ResourceTree = hsj.bvJ();

    public gcu(boolean bl2) {
        this.ObjectType = 30;
        this.ServerObject = bl2;
        this.eDg = this.ServerObject ? new evm(this) : new crf(this);
    }

    public final boolean isServerObject() {
        return this.ServerObject;
    }

    public final int br() {
        return this.ResourceType;
    }

    public final void S(int n2) {
        this.ResourceType = n2;
    }

    public final int eo() {
        return this.jW;
    }

    public final void aa(int n2) {
        assert (this.jW >= 0);
        assert (n2 >= 1);
        this.jW = n2;
    }

    public final bdf bu() {
        return this.nH;
    }

    public final void b(bdf bdf2) {
        this.nH = bdf2;
    }

    public final ljh baX() {
        return this.hec;
    }

    public final void a(ljh ljh2) {
        assert (ljh2 != null);
        assert (this.hec == null);
        this.hec = ljh2;
    }

    public final dxl aup() {
        return this.eDg;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.ServerObject) {
            this.eDg.doTick(sFGameTime);
        }
        if (this.ckI != null) {
            this.JC();
        }
    }

    public final crf baY() {
        if (this.ServerObject) {
            return null;
        }
        return (crf)this.eDg;
    }

    public final evm baZ() {
        if (!this.ServerObject) {
            return null;
        }
        return (evm)this.eDg;
    }

    public final String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    @Override
    public void cleanUp() {
        kho.v(this);
        if (this.hed != null) {
            this.hed.cleanUp();
            this.hed = null;
        }
        if (this.nH == null && this.hec != null && this.hec.getGUID() != null) {
            this.MessageDelegator.gA(this.hec.getGUID());
        }
        super.cleanUp();
    }

    public final gcu bba() {
        gcu gcu2 = null;
        try {
            Class<?> clazz = this.getClass();
            Constructor<?>[] constructorArray = clazz.getConstructors();
            assert (constructorArray.length == 1);
            if (constructorArray[0].getParameterTypes().length == 0) {
                gcu2 = (gcu)clazz.newInstance();
                this.f(gcu2);
            } else {
                gcu2 = (gcu)constructorArray[0].newInstance(this.ServerObject);
                this.f(gcu2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return gcu2;
    }

    public bdf bbb() {
        assert (this.hec != null);
        assert (this.hec.Jq() != null);
        assert (this.hec.getGUID() != null);
        bdf bdf2 = jqf.a(this.hec.Jq());
        if (bdf2 == null) {
            return null;
        }
        bdf2.setGUID(this.hec.getGUID());
        bdf2.setFileName(this.hec.getFileName());
        bdf2.S(this.br());
        if (this.hec.getPosition() != null) {
            bdf2.setPosition(this.hec.getPosition());
        }
        if (this.hec.getRotation() != null) {
            bdf2.setRotation(this.hec.getRotation());
        }
        bdf2.e(this);
        return bdf2;
    }

    public final SFGUID cp() {
        if (this.nH != null) {
            return this.nH.getGUID();
        }
        assert (this.hec != null);
        if (this.hec == null) {
            return SFGUID.RESERVED_GUID;
        }
        return this.hec.getGUID();
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.ServerObject) {
            this.baZ().initialize();
        }
        if (this.nH != null && !this.nH.isInitialized()) {
            this.nH.e(this);
            this.MessageDelegator.a(this.nH);
            this.j(1027, this.GUID, this.nH.getGUID());
        } else if (this.nH == null || this.nH.isInitialized()) {
            // empty if block
        }
        if (!this.ServerObject && this.eDg.jr(1280)) {
            this.hed = new khm(this);
            this.hed.i(this.eDg.js(1280));
        }
        kho.u(this);
    }

    public boolean KL() {
        return false;
    }

    public boolean KO() {
        return false;
    }

    public boolean bbc() {
        return false;
    }

    public boolean bbd() {
        return false;
    }

    public boolean bbe() {
        return false;
    }

    public boolean bbf() {
        return false;
    }

    public boolean bbg() {
        return false;
    }

    public void d(SFVector3 sFVector3) {
    }

    public void a(azt azt2) {
    }

    public void a(mq mq2) {
    }

    public void a(SFVector3 sFVector3, jei jei2) {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.caF()) {
            case 1024: {
                switch (sFMessageBase.caC()) {
                    case 1028: {
                        djh djh2 = (djh)sFMessageBase;
                        djh2.hD(djh2.cC());
                        djh2.l(this.GUID);
                        if (this.nH != null) {
                            this.MessageDelegator.a(sFMessageBase, djh2);
                            djh2.Position = this.nH.getPosition();
                            djh2.Rotation = this.nH.getRotation();
                        }
                        this.MessageDelegator.w(djh2);
                        return;
                    }
                    case 1041: {
                        this.a((brq)sFMessageBase);
                        break block0;
                    }
                }
                super.receiveMessage(sFMessageBase);
                break;
            }
            case 7424: {
                if (this.nH != null) {
                    this.nH.receiveMessage(sFMessageBase);
                    break;
                }
                super.receiveMessage(sFMessageBase);
                break;
            }
            case 5376: {
                this.a((klb)sFMessageBase);
                break;
            }
            case 5632: {
                this.a((cqd)sFMessageBase);
                break;
            }
            case 8192: {
                this.eDg.receiveMessage(sFMessageBase);
                break;
            }
            case 10752: {
                this.eDg.receiveMessage(sFMessageBase);
                break;
            }
            case 12288: {
                this.a((cwg)sFMessageBase);
                break;
            }
            case 12544: {
                gsz gsz2 = this.iC();
                if (gsz2 == null) {
                    return;
                }
                gsz2.receiveMessage(sFMessageBase);
                return;
            }
            default: {
                switch (sFMessageBase.caC()) {
                    case 6401: {
                        if (this.nH == null) {
                            super.receiveMessage(sFMessageBase);
                            return;
                        }
                        this.nH.receiveMessage(sFMessageBase);
                        return;
                    }
                    case 6402: {
                        if (this.nH == null) {
                            super.receiveMessage(sFMessageBase);
                            return;
                        }
                        this.nH.receiveMessage(sFMessageBase);
                        return;
                    }
                    case 6154: {
                        this.a((buh)sFMessageBase);
                        break block0;
                    }
                    case 6155: {
                        this.a((tm)sFMessageBase);
                        break block0;
                    }
                    case 11033: {
                        brv brv2 = (brv)sFMessageBase;
                        if (brv2.Li == null) break block0;
                        this.a(brv2.Li);
                        break block0;
                    }
                    default: {
                        if (this.nH != null) {
                            this.nH.receiveMessage(sFMessageBase);
                            return;
                        }
                        super.receiveMessage(sFMessageBase);
                    }
                }
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.nH != null && this.ServerObject) {
            this.MessageDelegator.bv(this.nH.getGUID());
        }
    }

    @Override
    public void addRelation(abg abg2) {
        if (abg2 == null) {
            dkh.c(5, "SFPhysicalObject", "addRelation() NewRelation is null.");
            return;
        }
        if (abg2.rG().equals(this.GUID) && abg2.rH().equals(this.GUID)) {
            dkh.c(5, "SFPhysicalObject", "addRelation() Both relation startpoint and endpoint equals GUID: " + this.GUID);
            return;
        }
        switch (abg2.getRelationType()) {
            case 1027: {
                bdf bdf2 = (bdf)this.MessageDelegator.br(abg2.rH());
                if (bdf2 == null) {
                    dkh.c(5, "SFPhysicalObject", "addRelation() MeshObject " + abg2.rH() + " was not found.");
                    return;
                }
                if (this.nH == null) {
                    this.nH = bdf2;
                    bdf2.e(this);
                } else {
                    if (this.nH.getGUID().equals(bdf2.getGUID())) {
                        dkh.c(5, "SFPhysicalObject", "addRelation() Object already contains meshobject " + bdf2.getGUID());
                        return;
                    }
                    this.eT();
                    this.nH.e(null);
                    this.nH = bdf2;
                    bdf2.e(this);
                }
                this.q();
                break;
            }
            default: {
                super.addRelation(abg2);
            }
        }
    }

    @Override
    public void removeRelation(abg abg2) {
        if (abg2 == null) {
            dkh.c(5, "SFPhysicalObject", "removeRelation() Relation is null.");
            return;
        }
        if (abg2.rG().equals(this.GUID) && abg2.rH().equals(this.GUID)) {
            dkh.c(5, "SFPhysicalObject", "removeRelation() Both relation startpoint and endpoint equals GUID: " + this.GUID);
            return;
        }
        switch (abg2.getRelationType()) {
            case 1027: {
                if (this.nH != null) {
                    if (!this.nH.getGUID().equals(abg2.rH())) {
                        dkh.c(5, "SFPhysicalObject", "removeRelation(MO) " + this.GUID + " is not connected to unloaded meshobject " + abg2.rH() + " but to " + this.nH.getGUID());
                        return;
                    }
                    this.eT();
                    this.nH.e(null);
                    this.nH = null;
                    break;
                }
                if (this.hec != null) {
                    if (this.hec.getGUID().equals(abg2.rH())) break;
                    dkh.c(5, "SFPhysicalObject", "removeRelation(MOInfo) " + this.GUID + " is not connected to unloaded meshobject " + abg2.rH() + " but to " + this.hec.getGUID());
                    return;
                }
                dkh.c(5, "SFPhysicalObject", "removeRelation() " + this.GUID + " was not connected to meshobject " + abg2.rH());
                break;
            }
            default: {
                super.removeRelation(abg2);
            }
        }
    }

    public boolean atE() {
        return true;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": ResourceType='");
        if (this.ResourceType > 0) {
            stringBuilder.append(this.getResourceName());
        } else {
            stringBuilder.append("null");
        }
        stringBuilder.append("' GUID=");
        stringBuilder.append(this.GUID);
        if (this.jW != 1) {
            stringBuilder.append(" Quantity=");
            stringBuilder.append(this.jW);
        }
        return stringBuilder.toString();
    }

    public final void bbh() {
        assert (!this.Initialized);
        assert (this.eDg.jr(1104));
        float f2 = lft.yb(this.ResourceType);
        if (f2 < 0.0f) {
            dkh.c(5, "SFPhysicalObject", "updateWeightFromQuantity() Could not find unitweight for '" + this.getResourceName() + "'");
            assert (false);
            f2 = 0.0f;
        }
        float f3 = (float)this.jW * f2;
        this.eDg.l(1104, f3);
    }

    protected void f(gcu gcu2) {
        gcu2.setObjectType(this.ObjectType);
        gcu2.S(this.ResourceType);
        gcu2.aa(this.jW);
        if (this.nH != null) {
            gcu2.b(this.nH.Jw());
        }
        if (this.hec != null) {
            ljh ljh2 = this.hec.cmD();
            gcu2.a(ljh2);
        }
        this.eDg.b(gcu2.aup());
        int n2 = this.hee.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            ilc ilc2 = (ilc)this.hee.get(i2);
            gcu2.b(ilc2.bFQ());
        }
    }

    protected void a(klb klb2) {
        switch (klb2.caC()) {
            case 5377: 
            case 5378: 
            case 5379: {
                this.eDg.receiveMessage(klb2);
                break;
            }
        }
    }

    private void A(SFMessageBase sFMessageBase) {
        if (this.ckI == null) {
            this.ckI = kvs.Il(2);
        }
        this.ckI.add(sFMessageBase);
    }

    private void JC() {
        assert (this.ckI != null);
        Iterator iterator = this.ckI.iterator();
        block3: while (iterator.hasNext()) {
            SFMessageBase sFMessageBase = (SFMessageBase)iterator.next();
            switch (sFMessageBase.caC()) {
                case 5636: {
                    apm apm2 = (apm)sFMessageBase;
                    assert ((apm2.aNN & 2) > 0);
                    if (this.nH == null) continue block3;
                    apm2.bp = this.nH.getGUID();
                    this.MessageDelegator.w(apm2);
                    iterator.remove();
                    continue block3;
                }
            }
            iterator.remove();
        }
        if (this.ckI.isEmpty()) {
            this.ckI = null;
        }
    }

    private void a(tm tm2) {
        gwq gwq2 = (gwq)this.MessageDelegator.a(6156, this.GUID, tm2.cC());
        this.MessageDelegator.a(tm2, gwq2);
        gwq2.ResourceType = this.ResourceType;
        this.MessageDelegator.d(gwq2);
    }

    private void a(buh buh2) {
        assert (this.Initialized);
        assert (this.ServerObject);
        if (buh2.jW < 1) {
            return;
        }
        if (buh2.oN < 0.0f) {
            return;
        }
        this.jW = buh2.jW;
        this.aup().l(1104, buh2.oN);
        awd awd2 = (awd)this.MessageDelegator.a(12045, this.GUID, bvd.cVY);
        awd2.RV = 1;
        awd2.jW = this.jW;
        this.MessageDelegator.d(awd2);
    }

    public void a(exf exf2, boolean bl2) {
        if (!this.ServerObject) {
            if (exf2.getType() == 1280 && this.hed != null) {
                this.hed.i(exf2);
            }
            if (exf2.getType() == 5552 && this.bu() != null) {
                jjx jjx2 = (jjx)this.MessageDelegator.a(1029, this.getGUID(), this.bu().getGUID());
                jjx2.Fs(2);
                jjx2.setVisible(exf2.getBooleanValue());
                this.bu().receiveMessage(jjx2);
            } else if (exf2.getType() == 10960 && this.bu() != null) {
                jjx jjx3 = (jjx)this.MessageDelegator.a(1029, this.getGUID(), this.bu().getGUID());
                jjx3.Fs(4);
                jjx3.setCollider(exf2.getBooleanValue());
                this.bu().receiveMessage(jjx3);
            }
        }
    }

    public void g(efr efr2) {
        assert (this.ServerObject);
    }

    public void a(efr efr2) {
        assert (this.ServerObject);
    }

    public void a(efr efr2, float f2) {
    }

    public void b(biu biu2, int n2) {
        assert (!this.ServerObject);
    }

    public void a(eme eme2) {
        assert (!this.ServerObject);
    }

    public void b(ilc ilc2) {
        if (ilc2 == null) {
            return;
        }
        if (this.Initialized && this.hF(ilc2.getGUID())) {
            return;
        }
        this.hee.add(ilc2);
    }

    public boolean hF(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        int n2 = this.hee.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            ilc ilc2 = (ilc)this.hee.get(i2);
            if (!ilc2.getGUID().equals(sFGUID)) continue;
            return true;
        }
        return false;
    }

    public ilc hG(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        int n2 = this.hee.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            ilc ilc2 = (ilc)this.hee.get(i2);
            if (!ilc2.getGUID().equals(sFGUID)) continue;
            return ilc2;
        }
        return null;
    }

    public List bbi() {
        return this.hee;
    }

    public ilc hH(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        if (!this.hF(sFGUID)) {
            return null;
        }
        int n2 = this.hee.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            ilc ilc2 = (ilc)this.hee.get(i2);
            if (!ilc2.getGUID().equals(sFGUID)) continue;
            this.hee.remove(i2);
            return ilc2;
        }
        return null;
    }

    private void a(cqd cqd2) {
        switch (cqd2.caC()) {
            case 5633: {
                this.a((klv)cqd2);
                break;
            }
            case 5635: {
                this.b((ggn)cqd2);
                break;
            }
            case 5637: {
                this.a((jug)cqd2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void b(ggn ggn2) {
        apm apm2 = (apm)this.MessageDelegator.a(5636, this.GUID, ggn2.cC());
        this.MessageDelegator.a(ggn2, apm2);
        apm2.aNN = ggn2.aNN;
        this.a(ggn2.aNN, ggn2.hkm, apm2);
    }

    protected void a(int n2, boolean bl2, apm apm2) {
        if ((n2 & 1) > 0) {
            apm2.aau = this.GUID;
        }
        if ((n2 & 2) > 0) {
            if (this.nH != null) {
                apm2.bp = this.nH.getGUID();
            } else if (bl2 && n2 == 2) {
                this.A(apm2);
                return;
            }
        }
        if ((n2 & 4) > 0 && this.nH != null) {
            apm2.aAX = this.nH.Jr();
        }
        this.MessageDelegator.d(apm2);
    }

    private void a(klv klv2) {
        assert (this.ServerObject);
        if (klv2.kxj <= 0) {
            return;
        }
        kjg kjg2 = (kjg)this.MessageDelegator.a(5634, this.GUID, klv2.cC());
        this.MessageDelegator.a(klv2, kjg2);
        kjg2.kxj = klv2.kxj;
        kjg2.jZ = this.baZ().b(klv2.kxj, klv2.baa);
        this.MessageDelegator.w(kjg2);
    }

    private void a(jug jug2) {
        iif iif2 = (iif)this.MessageDelegator.a(5638, this.GUID, jug2.cC());
        this.MessageDelegator.a(jug2, iif2);
        iif2.kxj = jug2.kxj;
        if (jug2.kxj > 0) {
            iif2.jZ = this.baZ().b(jug2.kxj, jug2.baa);
        }
        iif2.ObjectType = this.getObjectType();
        iif2.ResourceType = this.ResourceType;
        this.MessageDelegator.w(iif2);
    }

    protected final void x(int n2, String string) {
        assert (n2 > 0);
        assert (string != null);
        SFGUID sFGUID = bvd.i(bvd.cXO, n2);
        jaz jaz2 = (jaz)this.MessageDelegator.a(2315, this.GUID, sFGUID);
        jaz2.dNi = SFChatConstants$ChatMessageTarget.CHATTARGET_USER.ordinal();
        jaz2.gcy = "";
        jaz2.dNj = "";
        jaz2.dNk = string;
        this.MessageDelegator.w(jaz2);
    }

    public gsz iC() {
        return null;
    }

    public final void a(int n2, dsr dsr2) {
        assert (n2 > 0);
        assert (dsr2 != null);
        assert (dsr2.es() > 0);
        int n3 = dsr2.es();
        int n4 = 0;
        if (si.isDescendant(n3, mk.ud)) {
            n4 = dsr2.DY() == 352 ? 2 : 3;
        } else if (si.isDescendant(n3, mk.ue)) {
            n4 = dsr2.DY() == 352 ? 4 : 1;
        } else {
            return;
        }
        float f2 = 0.0f;
        f2 = n2 == 12 ? dsr2.auf() : dsr2.aue();
        boolean bl2 = aid.dR(n2);
        gsz gsz2 = this.iC();
        if (gsz2 != null) {
            gsz2.a(n4, dsr2.bDC(), dsr2.bDD(), dsr2.bDE(), dsr2.DY(), n3, f2, bl2, dsr2.BO());
        }
    }

    public final boolean a(dsr dsr2, SFVector3 sFVector3) {
        Object object;
        boolean bl2;
        bka bka2;
        drx drx2;
        assert (this.ServerObject);
        assert (dsr2 != null);
        assert (dsr2.es() > 0);
        assert (dsr2.bDD() > 0);
        if (!this.atE()) {
            return false;
        }
        efr efr2 = this.eDg.jt(dsr2.DY());
        if (efr2 == null) {
            return false;
        }
        float f2 = 90.0f;
        float f3 = -90.0f;
        if (dsr2.aug() > 0.0f) {
            if (dsr2.aug() > f2) {
                dkh.c(5, "SFPhysicalObject", "performEffect() Total > Max: " + dsr2);
                dsr2.ff(f2);
            }
            if (dsr2.aue() > f2) {
                dkh.c(5, "SFPhysicalObject", "performEffect() Value > Max: " + dsr2);
                dsr2.fd(f2);
            }
        } else if (dsr2.aug() < 0.0f) {
            if (dsr2.aug() < f3) {
                dkh.c(5, "SFPhysicalObject", "performEffect() Total < Min: " + dsr2);
                dsr2.ff(f3);
            }
            if (dsr2.aue() < f3) {
                dkh.c(5, "SFPhysicalObject", "performEffect() Value < Min: " + dsr2);
                dsr2.fd(f3);
            }
        }
        if (this.KL() && nc.bc(efr2.getType())) {
            float f4;
            if (dsr2.bDA() > 0.0 && dsr2.bDJ()) {
                f4 = dsr2.aug() * 0.01f;
                float f5 = f4 / (float)dsr2.bDB();
                dsr2.fe(f5);
                dsr2.ff(f4);
            } else if (dsr2.btN() && dsr2.bDJ()) {
                f4 = dsr2.auf() * 0.01f;
                dsr2.fe(f4);
            } else {
                f4 = dsr2.aue() * 0.01f;
                dsr2.fd(f4);
                dsr2.ff(f4);
            }
        }
        boolean bl3 = mk.aU(dsr2.es());
        if (efr2.getType() == 352 && bl3 && this instanceof drx && (drx2 = (drx)this).atA().d(SFSkillExtension$ExtensionType.MANA_SHIELD) && !this.bbf()) {
            assert (dsr2.aug() <= 0.0f);
            float f6 = lgv.a(drx2, dsr2.aug());
            if (!(f6 >= 0.0f)) {
                float f7;
                if (dsr2.bDA() > 0.0 && dsr2.bDJ()) {
                    f7 = dsr2.aug() - f6;
                    dsr2.fe(f7 / (float)dsr2.bDB());
                    dsr2.ff(f7);
                    this.a(384, mk.us, dsr2.bDD(), dsr2.bDE(), f6, sFVector3);
                } else if (!dsr2.btN() || !dsr2.bDJ()) {
                    f7 = dsr2.aug() - f6;
                    dsr2.fd(f7);
                    dsr2.ff(f7);
                    this.a(384, mk.us, dsr2.bDD(), dsr2.bDE(), f6, sFVector3);
                }
            }
        }
        if (efr2 instanceof bka && (bka2 = (bka)efr2).b(dsr2)) {
            return false;
        }
        boolean bl4 = bl2 = (lft.Kn(dsr2.bDD()) || lft.Kp(dsr2.bDD())) && !dsr2.bDC().equals(this.GUID);
        if (this.bbg() && bl3 && this.bbf() && bl2) {
            if (ResourceTree.isDescendant(dsr2.bDD(), lft.kYg)) {
                this.e(dsr2.bDC(), SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ON_TARGET_PREVENTS_DAMAGE_SOURCE, new hbe[0]);
            }
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_STOPPED_EFFECT, new String[]{dsr2.getEffectName()});
            return false;
        }
        Map map2 = hsj.bwa();
        lqo[] lqoArray = (lqo[])map2.get(dsr2.es());
        if (lqoArray != null) {
            this.a(dsr2.DY(), lqoArray, sFVector3);
        }
        if (dsr2.DY() == 352 && bl3 && !dsr2.btN() && this instanceof drx && !((gcu)(object = (drx)this)).KL()) {
            jua jua2 = (jua)((drx)object).eR().rK();
            jua2.iN(dsr2.aug());
        }
        if (!this.eDg.pr(1344) && arc.fb(dsr2.bDE())) {
            object = (fsp)this.MessageDelegator.a(4630, this.GUID, dsr2.bDC());
            ((fsp)object).SkillType = dsr2.bDE();
            ((fsp)object).hQ = dsr2.BO();
            ((fsp)object).gQZ = bl3 && ResourceTree.isDescendant(this.ResourceType, lft.kYd);
            ((fsp)object).gRa = lft.Kk(this.ResourceType);
            ((fsp)object).TargetResourceType = this.ResourceType;
            ((fsp)object).gRb = this.eDg.q(354);
            this.MessageDelegator.w((SFMessageBase)object);
        }
        if (Xl.isDescendant(dsr2.bDE(), arc.aRP)) {
            this.baZ().aIQ().z(dsr2.bDC(), dsr2.BO());
        }
        if (dsr2.bBE()) {
            this.f(dsr2);
            this.eDg.j(dsr2.DY(), dsr2.aue());
        } else if (lft.ch(this.ResourceType, dsr2.DY())) {
            if (dsr2.bDJ()) {
                // empty if block
            }
            this.baZ().a(dsr2);
        }
        return true;
    }

    public final void a(int n2, int n3, int n4, int n5, float f2, SFVector3 sFVector3) {
        assert (this.ServerObject);
        assert (n2 > 0);
        assert (n3 > 0);
        assert (n4 > 0);
        assert (n5 > 0);
        assert (f2 != 0.0f);
        if (!this.atE()) {
            return;
        }
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.MessageDelegator.DT());
        dsr2.bm(-3.0);
        dsr2.Cb(1);
        dsr2.kF(0);
        dsr2.Cc(0);
        dsr2.jU(this.GUID);
        dsr2.Cd(n4);
        dsr2.Ce(n5);
        dsr2.ab(n3);
        dsr2.lR(1);
        dsr2.g(this.GUID);
        dsr2.fU(n2);
        dsr2.fe(0.0f);
        dsr2.fd(f2);
        dsr2.ff(f2);
        this.a(dsr2, sFVector3);
    }

    private void f(dsr dsr2) {
        assert (dsr2 != null);
        assert (dsr2.es() > 0);
        int n2 = dsr2.es();
        int n3 = 0;
        if (si.isDescendant(n2, mk.ud)) {
            n3 = dsr2.DY() == 352 ? 2 : 3;
        } else if (si.isDescendant(n2, mk.ue)) {
            n3 = dsr2.DY() == 352 ? 4 : 1;
        } else {
            return;
        }
        gsz gsz2 = this.iC();
        if (gsz2 != null) {
            gsz2.a(n3, dsr2.bDC(), dsr2.bDD(), dsr2.bDE(), dsr2.DY(), n2, dsr2.aue(), true, dsr2.BO());
        }
    }

    protected void q() {
        if (!this.ServerObject) {
            jjx jjx2;
            this.baY().aiT();
            exf exf2 = this.aup().pq(5552);
            if (exf2 != null && this.bu() != null) {
                jjx2 = (jjx)this.MessageDelegator.a(1029, this.getGUID(), this.bu().getGUID());
                jjx2.Fs(2);
                jjx2.setVisible(exf2.getBooleanValue());
                this.bu().receiveMessage(jjx2);
            }
            if ((exf2 = this.aup().pq(10960)) != null && this.bu() != null) {
                jjx2 = (jjx)this.MessageDelegator.a(1029, this.getGUID(), this.bu().getGUID());
                jjx2.Fs(4);
                jjx2.setCollider(exf2.getBooleanValue());
                this.bu().receiveMessage(jjx2);
            }
        }
    }

    protected void eT() {
    }

    protected final void j(int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        mr mr2 = (mr)this.MessageDelegator.a(776, this.GUID, this.MessageDelegator.getGUID());
        mr2.RelationType = n2;
        mr2.wc = sFGUID;
        mr2.wd = sFGUID2;
        this.MessageDelegator.y(mr2);
    }

    private void a(int n2, lqo[] lqoArray, SFVector3 sFVector3) {
        assert (n2 > 0);
        assert (lqoArray != null);
        int n3 = lqoArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!ResourceTree.isDescendant(this.ResourceType, lqoArray[i2].ResourceType) || lqoArray[i2].AttributeType != n2) continue;
            assert (lqoArray[i2].hW != null);
            int[] nArray = lqoArray[i2].hW;
            for (int i3 = 0; i3 < nArray.length; ++i3) {
                this.c(nArray[i3], sFVector3);
            }
        }
    }

    private void a(brq brq2) {
        if (brq2.cNN == null) {
            dkh.c(5, "SFPhysicalObject", "handleObjectPerformEffectMessage() Modifier is null.");
            return;
        }
        this.a(brq2.cNN, brq2.SourcePosition);
    }

    private void a(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, String[] stringArray) {
        assert (this.Initialized);
        SFGUID sFGUID = bvd.cXO;
        if (this.ServerObject) {
            sFGUID = bvd.i(bvd.cXO, ((drx)this).atU().uD());
        }
        hbe[] hbeArray = null;
        if (stringArray != null) {
            hbeArray = new hbe[stringArray.length];
            int n2 = stringArray.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                hbeArray[i2] = new lns(stringArray[i2]);
            }
        }
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private void e(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        assert (sFGUID != null);
        SFGUID sFGUID2 = bvd.dO(sFGUID);
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID2);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray != null && hbeArray.length == 1 && hbeArray[0] == null ? null : hbeArray;
        this.MessageDelegator.w(heu2);
    }

    private void c(int n2, SFVector3 sFVector3) {
        assert (n2 > 0);
        if (this.nH == null) {
            return;
        }
        SFGUID sFGUID = bvd.cZb;
        if (this.ServerObject) {
            sFGUID = bvd.cZc;
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, sFGUID);
        gmp2.SpecialEffectType = n2;
        gmp2.TargetObjectGUID = this.nH.getGUID();
        gmp2.TargetPosition = this.nH.getPosition();
        if (sFVector3 != null) {
            gmp2.hsW = 2;
            gmp2.SourcePosition = sFVector3;
        }
        this.MessageDelegator.w(gmp2);
    }

    public final void d(int n2, SFVector3 sFVector3) {
        SFGUID sFGUID = null;
        sFGUID = this.isServerObject() ? bvd.cZc : bvd.cZb;
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, sFGUID);
        gmp2.SpecialEffectType = n2;
        gmp2.SourceObjectGUID = null;
        gmp2.TargetObjectGUID = null;
        gmp2.TargetPosition = sFVector3;
        this.MessageDelegator.w(gmp2);
    }

    public final void vw(int n2) {
        if (this.bu() == null) {
            return;
        }
        if (this.bu().Jr() == null) {
            return;
        }
        SFGUID sFGUID = null;
        sFGUID = this.isServerObject() ? bvd.cZc : bvd.cZb;
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, sFGUID);
        gmp2.SpecialEffectType = n2;
        gmp2.SourceObjectGUID = null;
        gmp2.TargetObjectGUID = this.bu().Jr();
        gmp2.TargetPosition = this.bu().getPosition();
        this.MessageDelegator.w(gmp2);
    }

    public final void vx(int n2) {
        if (this.bu() == null) {
            dkh.c(5, "SFPhysicalObject", "startGenericMainSFXOnPosition() Meshobject is null.");
            return;
        }
        if (this.bu().Js() == null) {
            dkh.c(5, "SFPhysicalObject", "startGenericMainSFXOnPosition() Position is null.");
            return;
        }
        SFGUID sFGUID = null;
        sFGUID = this.isServerObject() ? bvd.cZc : bvd.cZb;
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, sFGUID);
        gmp2.SpecialEffectType = n2;
        gmp2.SourceObjectGUID = null;
        gmp2.TargetObjectGUID = null;
        gmp2.TargetPosition = this.bu().getPosition();
        this.MessageDelegator.w(gmp2);
    }

    public final void vy(int n2) {
        if (this.bu() == null) {
            dkh.c(5, "SFPhysicalObject", "startGenericMainSFXOnPositionRotation() Meshobject is null.");
            return;
        }
        if (this.bu().Js() == null) {
            dkh.c(5, "SFPhysicalObject", "startGenericMainSFXOnPositionRotation() Position is null.");
            return;
        }
        if (this.bu().Jt() == null) {
            dkh.c(5, "SFPhysicalObject", "startGenericMainSFXOnPositionRotation() Rotation is null.");
            return;
        }
        SFGUID sFGUID = null;
        sFGUID = this.isServerObject() ? bvd.cZc : bvd.cZb;
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, sFGUID);
        gmp2.SpecialEffectType = n2;
        gmp2.SourceObjectGUID = null;
        gmp2.TargetObjectGUID = null;
        gmp2.hsW = 4;
        gmp2.TargetPosition = this.bu().getPosition();
        gmp2.SourceRotation = this.bu().getRotation();
        this.MessageDelegator.w(gmp2);
    }

    public final void d(lof lof2) {
        assert (!this.ServerObject);
        this.a(SFPhysicalObject$Aspects.ASPECT_MODIFIERINFO_LIST);
        if (!this.KL() && !(this instanceof ber)) {
            this.a(SFChatConstants$ChatNotificationType.NOTIFICATION_MODIFIER_ADDED, new String[]{lof2.getEffectName()});
        }
    }

    public final void e(lof lof2) {
        assert (!this.ServerObject);
        this.a(SFPhysicalObject$Aspects.ASPECT_MODIFIERINFO_LIST);
    }

    private void a(cwg cwg2) {
        switch (cwg2.caC()) {
            case 12289: {
                this.a((baj)cwg2);
                break;
            }
            case 12290: {
                this.a((csd)cwg2);
                break;
            }
            default: {
                return;
            }
        }
    }

    protected void a(baj baj2) {
        SFPhysicalObject$Aspects sFPhysicalObject$Aspects = SFPhysicalObject$Aspects.getAspect(baj2.bsq);
        if (sFPhysicalObject$Aspects == null) {
            return;
        }
        switch (sFPhysicalObject$Aspects) {
            case ASPECT_MODIFIERINFO_LIST: {
                if (baj2.iW <= 0) {
                    return;
                }
                if (this.hef != null) {
                    return;
                }
                this.hef = new dsi();
                this.hef.NP = baj2.cC();
                this.hef.iW = baj2.iW;
                break;
            }
            default: {
                return;
            }
        }
    }

    protected void a(csd csd2) {
        SFPhysicalObject$Aspects sFPhysicalObject$Aspects = SFPhysicalObject$Aspects.getAspect(csd2.bsq);
        if (sFPhysicalObject$Aspects == null) {
            return;
        }
        switch (sFPhysicalObject$Aspects) {
            case ASPECT_MODIFIERINFO_LIST: {
                if (this.hef == null) {
                    return;
                }
                this.hef = null;
                break;
            }
            default: {
                return;
            }
        }
    }

    protected void a(SFPhysicalObject$Aspects sFPhysicalObject$Aspects) {
        assert (sFPhysicalObject$Aspects != null);
        if (this.ServerObject) {
            return;
        }
        switch (sFPhysicalObject$Aspects) {
            case ASPECT_MODIFIERINFO_LIST: {
                if (this.hef == null || this.hef.eCG >= this.MessageDelegator.yx().TickCount) break;
                this.a(this.hef.NP, this.hef.iW, sFPhysicalObject$Aspects);
                this.hef.eCG = this.MessageDelegator.yx().TickCount;
                break;
            }
            default: {
                return;
            }
        }
    }

    protected final void a(SFGUID sFGUID, int n2, SFPhysicalObject$Aspects sFPhysicalObject$Aspects) {
        ghz ghz2 = (ghz)this.MessageDelegator.a(12291, this.GUID, sFGUID);
        ghz2.iW = n2;
        this.MessageDelegator.w(ghz2);
    }

    protected void b(enm enm2) {
        switch (enm2.tj) {
            case 1: {
                this.S(((kyx)enm2).Value);
                break;
            }
            case 2: {
                this.aa(((kyx)enm2).Value);
                break;
            }
            default: {
                if (enm2 instanceof fpy) {
                    this.baY().a((fpy)enm2);
                    break;
                }
                if (enm2 instanceof hzs) {
                    this.baY().a((hzs)enm2);
                    break;
                }
                return;
            }
        }
    }

    private void a(enm[] enmArray) {
        int n2 = enmArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (enmArray[i2] == null) continue;
            this.b(enmArray[i2]);
        }
    }

    public void kg(String string) {
        dsy dsy2 = this.aup().js(1328);
        if (dsy2 != null && dsy2 instanceof eme) {
            eme eme2 = (eme)dsy2;
            if (eme2.getStringValue() != null && eme2.getStringValue().equals(string)) {
                return;
            }
            eme2.ib(string);
        }
    }

    public String bbj() {
        dsy dsy2 = this.aup().js(1328);
        if (dsy2 != null && dsy2 instanceof eme) {
            eme eme2 = (eme)dsy2;
            return eme2.getStringValue();
        }
        return null;
    }

    protected final void k(mq mq2) {
        if (this.bu() == null) {
            return;
        }
        if (mq2 == null) {
            dkh.c(5, "SFPhysicalObject", "sendUpdateMeshObjectMessage() Data is null.");
            assert (false);
            return;
        }
        aqz aqz2 = (aqz)this.MessageDelegator.a(12041, this.bu().getGUID(), bvd.cVY);
        aqz2.RV = 4;
        aqz2.aQa = mq2;
        this.MessageDelegator.w(aqz2);
    }
}

