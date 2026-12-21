// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.physicalobject;

import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillModeTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class SFPhysicalObject
extends cgf {
    protected final boolean qva;
    private int ResourceType = 0;
    private int hij = 0;
    private int gjm = 1;
    private cjc dhq = null;
    private cqv qvb = null;
    private final afo qvc;
    private cqo qvd = null;
    private List qve = ner.dwb(2);
    private nhe qvf = null;
    private List plh = null;
    private SFGUID qvg = null;
    private float qvh = 0.0f;
    protected static SFListItemTree caw = SFGamelogicInfo.sbv();
    protected static SFListItemTree kps = SFGamelogicInfo.sbz();
    protected static SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    public SFPhysicalObject(boolean bl) {
        this.ObjectType = 30;
        this.qva = bl;
        this.qvc = this.qva ? new afq(this) : new afp(this);
    }

    public final boolean gvu() {
        return this.qva;
    }

    public final int getResourceType() {
        return this.ResourceType;
    }

    public final void bhn(int n) {
        this.ResourceType = n;
    }

    public final int gvv() {
        return this.gjm;
    }

    public final void bho(int n) {
        assert (this.gjm >= 0);
        assert (n >= 1);
        this.gjm = n;
    }

    public final cjc gdz() {
        return this.dhq;
    }

    public final void aae(cjc cjc2) {
        this.dhq = cjc2;
    }

    public final cqv gvw() {
        return this.qvb;
    }

    public final void aaa(cqv cqv2) {
        assert (cqv2 != null);
        assert (this.qvb == null);
        this.qvb = cqv2;
    }

    public final afo gvx() {
        return this.qvc;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.qva) {
            this.qvc.doTick(sFGameTime);
        }
        if (this.plh != null) {
            this.gbl();
        }
    }

    public final afp gvy() {
        if (this.qva) {
            return null;
        }
        return (afp)this.qvc;
    }

    public final afq gvz() {
        if (!this.qva) {
            return null;
        }
        return (afq)this.qvc;
    }

    public final String gwa() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public int fnm() {
        return this.hij;
    }

    public void bdd(int n) {
        this.hij = n;
    }

    @Override
    public void cleanUp() {
        cqw.aar(this);
        if (this.qvd != null) {
            this.qvd.cleanUp();
            this.qvd = null;
        }
        if (this.dhq == null && this.qvb != null && this.qvb.getGUID() != null) {
            this.MessageDelegator.bel(this.qvb.getGUID());
        }
        super.cleanUp();
    }

    public final SFPhysicalObject gwb() {
        SFPhysicalObject sFPhysicalObject = null;
        try {
            Class<?> clazz = this.getClass();
            Constructor<?>[] constructorArray = clazz.getConstructors();
            assert (constructorArray.length == 1);
            if (constructorArray[0].getParameterTypes().length == 0) {
                sFPhysicalObject = (SFPhysicalObject)clazz.newInstance();
                this.aap(sFPhysicalObject);
            } else {
                sFPhysicalObject = (SFPhysicalObject)constructorArray[0].newInstance(this.qva);
                this.aap(sFPhysicalObject);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return sFPhysicalObject;
    }

    public cjc gwc() {
        assert (this.qvb != null);
        assert (this.qvb.gat() != null);
        assert (this.qvb.getGUID() != null);
        cjc cjc2 = cjx.aad(this.qvb.gat());
        if (cjc2 == null) {
            return null;
        }
        cjc2.setGUID(this.qvb.getGUID());
        cjc2.amr(this.qvb.getFileName());
        cjc2.bea(this.getResourceType());
        if (this.qvb.getPosition() != null) {
            cjc2.ado(this.qvb.getPosition());
        }
        if (this.qvb.getRotation() != null) {
            cjc2.aag(this.qvb.getRotation());
        }
        cjc2.aao(this);
        return cjc2;
    }

    public final SFGUID gwd() {
        if (this.dhq != null) {
            return this.dhq.getGUID();
        }
        assert (this.qvb != null);
        if (this.qvb == null) {
            return SFGUID.RESERVED_GUID;
        }
        return this.qvb.getGUID();
    }

    @Override
    public void initialize() {
        super.initialize();
        if (SFResourceConstants.bur(this.getResourceType()) && this.qva) {
            nhv.aav(4, "TreasureMapPO", String.format("TMAPDEBUG_1::Initializing treasure map PO. GUID: %s", this.GUID));
        }
        if (this.qva) {
            this.gvz().ant();
        }
        if (this.dhq != null && !this.dhq.isInitialized()) {
            this.dhq.aao(this);
            this.MessageDelegator.aaa(this.dhq);
            this.aam(1027, this.GUID, this.dhq.getGUID());
        } else if (this.dhq == null || this.dhq.isInitialized()) {
            // empty if block
        }
        if (!this.qva && this.qvc.acw(1280)) {
            this.qvd = new cqo(this);
            this.qvd.aal(this.qvc.acx(1280));
        }
        if (SFResourceConstants.bur(this.getResourceType()) && this.qva) {
            nhv.aav(4, "TreasureMapPO", String.format("TMAPDEBUG_1::Post-initializing treasure map PO. GUID: %s", this.GUID));
        }
        cqw.aaq(this);
    }

    public boolean dpd() {
        return false;
    }

    public boolean dpe() {
        return false;
    }

    public boolean dpf() {
        return false;
    }

    public boolean gwe() {
        return false;
    }

    public boolean gwf() {
        return false;
    }

    public boolean gwg() {
        return false;
    }

    public boolean gwh() {
        return false;
    }

    public int ayu() {
        return 0;
    }

    public boolean dph() {
        return false;
    }

    public void ads(SFVector3 sFVector3) {
    }

    public void aaa(cod cod2) {
    }

    public void aae(nip nip2) {
    }

    public void aap(SFVector3 sFVector3, nir nir2) {
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.kov()) {
            case 1024: {
                switch (sFMessageBase.kor()) {
                    case 1028: {
                        gde gde2 = (gde)sFMessageBase;
                        gde2.bfa(gde2.aej());
                        gde2.aal(this.GUID);
                        if (this.dhq != null) {
                            this.MessageDelegator.aab(sFMessageBase, gde2);
                            gde2.Position = this.dhq.gav();
                            gde2.Rotation = this.dhq.gax();
                        }
                        this.MessageDelegator.abd(gde2);
                        return;
                    }
                    case 1041: {
                        this.aaa((gdc)sFMessageBase);
                        break block0;
                    }
                }
                super.receiveMessage(sFMessageBase);
                break;
            }
            case 7424: {
                if (this.dhq != null) {
                    this.dhq.receiveMessage(sFMessageBase);
                    break;
                }
                super.receiveMessage(sFMessageBase);
                break;
            }
            case 5376: {
                this.aaa((gbe)sFMessageBase);
                break;
            }
            case 5632: {
                this.aaa((gdx)sFMessageBase);
                break;
            }
            case 8192: {
                this.qvc.receiveMessage(sFMessageBase);
                break;
            }
            case 10752: {
                this.qvc.receiveMessage(sFMessageBase);
                break;
            }
            case 12288: {
                this.aaa((geq)sFMessageBase);
                break;
            }
            case 12544: {
                bsh bsh2 = this.gwl();
                if (bsh2 == null) {
                    return;
                }
                bsh2.receiveMessage(sFMessageBase);
                return;
            }
            default: {
                switch (sFMessageBase.kor()) {
                    case 6401: {
                        if (this.dhq == null) {
                            super.receiveMessage(sFMessageBase);
                            return;
                        }
                        this.dhq.receiveMessage(sFMessageBase);
                        return;
                    }
                    case 6402: {
                        if (this.dhq == null) {
                            super.receiveMessage(sFMessageBase);
                            return;
                        }
                        this.dhq.receiveMessage(sFMessageBase);
                        return;
                    }
                    case 6154: {
                        this.aaa((gos)sFMessageBase);
                        break block0;
                    }
                    case 6155: {
                        this.aaa((goq)sFMessageBase);
                        break block0;
                    }
                    case 11033: {
                        gze gze2 = (gze)sFMessageBase;
                        if (gze2.ajzz == null) break block0;
                        this.aac(gze2.ajzz);
                        break block0;
                    }
                    default: {
                        if (this.dhq != null) {
                            this.dhq.receiveMessage(sFMessageBase);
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
        if (this.dhq != null && this.qva) {
            this.MessageDelegator.aoi(this.dhq.getGUID());
        }
    }

    @Override
    public void addRelation(dyr dyr2) {
        if (dyr2 == null) {
            nhv.aav(5, "SFPhysicalObject", "addRelation() NewRelation is null.");
            return;
        }
        if (dyr2.ccb().equals(this.GUID) && dyr2.ccc().equals(this.GUID)) {
            nhv.aav(5, "SFPhysicalObject", "addRelation() Both relation startpoint and endpoint equals GUID: " + String.valueOf(this.GUID));
            return;
        }
        switch (dyr2.getRelationType()) {
            case 1027: {
                cjc cjc2 = (cjc)this.MessageDelegator.aad(dyr2.ccc());
                if (cjc2 == null) {
                    nhv.aav(5, "SFPhysicalObject", "addRelation() MeshObject " + String.valueOf(dyr2.ccc()) + " was not found.");
                    return;
                }
                if (this.dhq == null) {
                    this.dhq = cjc2;
                    cjc2.aao(this);
                } else {
                    if (this.dhq.getGUID().equals(cjc2.getGUID())) {
                        nhv.aav(5, "SFPhysicalObject", "addRelation() Object already contains meshobject " + String.valueOf(cjc2.getGUID()));
                        return;
                    }
                    this.gwn();
                    this.dhq.aao(null);
                    this.dhq = cjc2;
                    cjc2.aao(this);
                }
                this.gwm();
                break;
            }
            default: {
                super.addRelation(dyr2);
            }
        }
    }

    @Override
    public void removeRelation(dyr dyr2) {
        if (dyr2 == null) {
            nhv.aav(5, "SFPhysicalObject", "removeRelation() Relation is null.");
            return;
        }
        if (dyr2.ccb().equals(this.GUID) && dyr2.ccc().equals(this.GUID)) {
            nhv.aav(5, "SFPhysicalObject", "removeRelation() Both relation startpoint and endpoint equals GUID: " + String.valueOf(this.GUID));
            return;
        }
        switch (dyr2.getRelationType()) {
            case 1027: {
                if (this.dhq != null) {
                    if (!this.dhq.getGUID().equals(dyr2.ccc())) {
                        nhv.aav(5, "SFPhysicalObject", "removeRelation(MO) " + String.valueOf(this.GUID) + " is not connected to unloaded meshobject " + String.valueOf(dyr2.ccc()) + " but to " + String.valueOf(this.dhq.getGUID()));
                        return;
                    }
                    this.gwn();
                    this.dhq.aao(null);
                    this.dhq = null;
                    break;
                }
                if (this.qvb != null) {
                    if (this.qvb.getGUID().equals(dyr2.ccc())) break;
                    nhv.aav(5, "SFPhysicalObject", "removeRelation(MOInfo) " + String.valueOf(this.GUID) + " is not connected to unloaded meshobject " + String.valueOf(dyr2.ccc()) + " but to " + String.valueOf(this.qvb.getGUID()));
                    return;
                }
                nhv.aav(5, "SFPhysicalObject", "removeRelation() " + String.valueOf(this.GUID) + " was not connected to meshobject " + String.valueOf(dyr2.ccc()));
                break;
            }
            default: {
                super.removeRelation(dyr2);
            }
        }
    }

    public boolean gwi() {
        return true;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": ResourceType='");
        if (this.ResourceType > 0) {
            stringBuilder.append(this.gwa());
        } else {
            stringBuilder.append("null");
        }
        stringBuilder.append("' GUID=");
        stringBuilder.append(this.GUID);
        if (this.gjm != 1) {
            stringBuilder.append(" Quantity=");
            stringBuilder.append(this.gjm);
        }
        return stringBuilder.toString();
    }

    public final void gwj() {
        assert (!this.Initialized);
        assert (this.qvc.acw(1104));
        float f = SFResourceConstants.bcp(this.ResourceType);
        if (f < 0.0f) {
            nhv.aav(5, "SFPhysicalObject", "updateWeightFromQuantity() Could not find unitweight for '" + this.gwa() + "'");
            assert (false);
            f = 0.0f;
        }
        float f2 = (float)this.gjm * f;
        this.qvc.aac(1104, f2);
    }

    public void aap(SFPhysicalObject sFPhysicalObject) {
        sFPhysicalObject.setObjectType(this.ObjectType);
        sFPhysicalObject.bhn(this.ResourceType);
        sFPhysicalObject.bho(this.gjm);
        if (this.dhq != null) {
            sFPhysicalObject.aae(this.dhq.gbd());
        }
        if (this.qvb != null) {
            cqv cqv2 = this.qvb.gvt();
            sFPhysicalObject.aaa(cqv2);
        }
        this.qvc.aab(sFPhysicalObject.gvx());
        int n = this.qve.size();
        for (int i = 0; i < n; ++i) {
            azr azr2 = (azr)this.qve.get(i);
            sFPhysicalObject.aab(azr2.chv());
        }
    }

    public void aaa(gbe gbe2) {
        switch (gbe2.kor()) {
            case 5377: 
            case 5378: 
            case 5379: {
                this.qvc.receiveMessage(gbe2);
                break;
            }
        }
    }

    private void aax(SFMessageBase sFMessageBase) {
        if (this.plh == null) {
            this.plh = ner.dwb(2);
        }
        this.plh.add(sFMessageBase);
    }

    private void gbl() {
        assert (this.plh != null);
        Iterator iterator = this.plh.iterator();
        block3: while (iterator.hasNext()) {
            SFMessageBase sFMessageBase = (SFMessageBase)iterator.next();
            switch (sFMessageBase.kor()) {
                case 5636: {
                    gdw gdw2 = (gdw)sFMessageBase;
                    assert ((gdw2.aiwq & 2) > 0);
                    if (this.dhq == null) continue block3;
                    gdw2.dho = this.dhq.getGUID();
                    this.MessageDelegator.abd(gdw2);
                    iterator.remove();
                    continue block3;
                }
            }
            iterator.remove();
        }
        if (this.plh.isEmpty()) {
            this.plh = null;
        }
    }

    private void aaa(goq goq2) {
        gor gor2 = (gor)this.MessageDelegator.aap(6156, this.GUID, goq2.aej());
        this.MessageDelegator.aab(goq2, gor2);
        gor2.ResourceType = this.ResourceType;
        this.MessageDelegator.abc(gor2);
    }

    private void aaa(gos gos2) {
        assert (this.Initialized);
        assert (this.qva);
        if (gos2.gjm < 1) {
            return;
        }
        if (gos2.god < 0.0f) {
            return;
        }
        this.gjm = gos2.gjm;
        this.gvx().aac(1104, gos2.god);
        hej hej2 = (hej)this.MessageDelegator.aap(12045, this.GUID, net.boyy);
        hej2.afnn = 1;
        hej2.gjm = this.gjm;
        this.MessageDelegator.abc(hej2);
    }

    public void aab(afs afs2, boolean bl) {
        if (!this.qva) {
            if (afs2.getType() == 1280 && this.qvd != null) {
                this.qvd.aal(afs2);
            }
            if (afs2.getType() == 5552 && this.gdz() != null) {
                gdf gdf2 = (gdf)this.MessageDelegator.aap(1029, this.getGUID(), this.gdz().getGUID());
                gdf2.cqm(2);
                gdf2.setVisible(afs2.aoa());
                this.gdz().receiveMessage(gdf2);
            } else if (afs2.getType() == 10960 && this.gdz() != null) {
                gdf gdf3 = (gdf)this.MessageDelegator.aap(1029, this.getGUID(), this.gdz().getGUID());
                gdf3.cqm(4);
                gdf3.axt(afs2.aoa());
                this.gdz().receiveMessage(gdf3);
            }
        }
    }

    public void aaa(afu afu2) {
        assert (this.qva);
    }

    public void aaf(afu afu2) {
        assert (this.qva);
    }

    public void aad(afu afu2, float f) {
    }

    public void aac(afx afx2, int n) {
        assert (!this.qva);
    }

    public void aad(agi agi2) {
        assert (!this.qva);
    }

    public void aab(azr azr2) {
        if (azr2 == null) {
            return;
        }
        if (this.Initialized && this.awa(azr2.getGUID())) {
            return;
        }
        this.qve.add(azr2);
    }

    public boolean awa(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        int n = this.qve.size();
        for (int i = 0; i < n; ++i) {
            azr azr2 = (azr)this.qve.get(i);
            if (!azr2.getGUID().equals(sFGUID)) continue;
            return true;
        }
        return false;
    }

    public azr awb(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        int n = this.qve.size();
        for (int i = 0; i < n; ++i) {
            azr azr2 = (azr)this.qve.get(i);
            if (!azr2.getGUID().equals(sFGUID)) continue;
            return azr2;
        }
        return null;
    }

    public List gwk() {
        return this.qve;
    }

    public azr awc(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        if (!this.awa(sFGUID)) {
            return null;
        }
        int n = this.qve.size();
        for (int i = 0; i < n; ++i) {
            azr azr2 = (azr)this.qve.get(i);
            if (!azr2.getGUID().equals(sFGUID)) continue;
            this.qve.remove(i);
            return azr2;
        }
        return null;
    }

    private void aaa(gdx gdx2) {
        switch (gdx2.kor()) {
            case 5633: {
                this.aaa((gdq)gdx2);
                break;
            }
            case 5635: {
                this.aac((gdv)gdx2);
                break;
            }
            case 5637: {
                this.aaa((gdt)gdx2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aac(gdv gdv2) {
        gdw gdw2 = (gdw)this.MessageDelegator.aap(5636, this.GUID, gdv2.aej());
        this.MessageDelegator.aab(gdv2, gdw2);
        gdw2.aiwq = gdv2.aiwq;
        this.aaa(gdv2.aiwq, gdv2.aiwr, gdw2);
    }

    public void aaa(int n, boolean bl, gdw gdw2) {
        if ((n & 1) > 0) {
            gdw2.nla = this.GUID;
        }
        if ((n & 2) > 0) {
            if (this.dhq != null) {
                gdw2.dho = this.dhq.getGUID();
            } else if (bl && n == 2) {
                this.aax(gdw2);
                return;
            }
        }
        if ((n & 4) > 0 && this.dhq != null) {
            gdw2.dhp = this.dhq.gau();
        }
        this.MessageDelegator.abc(gdw2);
    }

    private void aaa(gdq gdq2) {
        assert (this.qva);
        if (gdq2.aiwd <= 0) {
            return;
        }
        gdr gdr2 = (gdr)this.MessageDelegator.aap(5634, this.GUID, gdq2.aej());
        this.MessageDelegator.aab(gdq2, gdr2);
        gdr2.aiwd = gdq2.aiwd;
        gdr2.caq = this.gvz().aaa(gdq2.aiwd, gdq2.nok);
        this.MessageDelegator.abd(gdr2);
    }

    private void aaa(gdt gdt2) {
        gdu gdu2 = (gdu)this.MessageDelegator.aap(5638, this.GUID, gdt2.aej());
        this.MessageDelegator.aab(gdt2, gdu2);
        gdu2.aiwd = gdt2.aiwd;
        if (gdt2.aiwd > 0) {
            gdu2.caq = this.gvz().aaa(gdt2.aiwd, gdt2.nok);
        }
        gdu2.ObjectType = this.getObjectType();
        gdu2.ResourceType = this.ResourceType;
        this.MessageDelegator.abd(gdu2);
    }

    protected final void aal(int n, String string) {
        assert (n > 0);
        assert (string != null);
        SFGUID sFGUID = net.acu(net.bpdb, n);
        euk euk2 = (euk)this.MessageDelegator.aap(2315, this.GUID, sFGUID);
        euk2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_USER.ordinal();
        euk2.agbp = "";
        euk2.agbq = "";
        euk2.agbr = string;
        this.MessageDelegator.abd(euk2);
    }

    public bsh gwl() {
        return null;
    }

    protected void aaa(azz azz2, float f) {
    }

    public final void aaa(int n, azz azz2) {
        assert (n > 0);
        assert (azz2 != null);
        assert (azz2.cit() > 0);
        int n2 = azz2.cit();
        int n3 = 0;
        if (caw.adz(n2, bsb.mpo)) {
            n3 = azz2.cif() == 352 ? 2 : 3;
        } else if (caw.adz(n2, bsb.mpp)) {
            n3 = azz2.cif() == 352 ? 4 : 1;
        } else {
            return;
        }
        if (n3 == 2) {
            if (n == 12 && azz2.cjb()) {
                this.aaa(azz2, Math.abs(azz2.cii()));
            } else if (n == 13) {
                this.aaa(azz2, Math.abs(azz2.cih()));
            }
        }
        float f = 0.0f;
        f = n == 12 ? azz2.cii() : azz2.cih();
        boolean bl = bsf.ayc(n);
        bsh bsh2 = this.gwl();
        if (bsh2 != null) {
            bsh2.aaa(n3, azz2.cip(), azz2.ciq(), azz2.cir(), azz2.cif(), n2, f, bl, azz2.ciu());
        }
    }

    private static boolean ezu(int n) {
        ngx ngx2 = caw.dxj(n);
        if (!(ngx2 instanceof nfl)) {
            return false;
        }
        neh[] nehArray = ((nfl)ngx2).sau();
        for (int i = 0; nehArray != null && i < nehArray.length; ++i) {
            if (nehArray[i].AttributeType != 352 || !(nehArray[i].bopc < 0.0f)) continue;
            return true;
        }
        return false;
    }

    private static boolean ezv(int n) {
        if (n <= 0 || !SFGamelogicInfo.sbz().adz(n, SFSkillConstants.wdl)) {
            return false;
        }
        return SFSkillConstants$MagicSkillModeTypes.getMagicSkillModeTypeFromSkillType(n) == SFSkillConstants$MagicSkillModeTypes.MODE_OFFENSIVE;
    }

    public final boolean aaa(azz azz2, SFVector3 sFVector3) {
        return this.aaa(azz2, sFVector3, null);
    }

    private boolean aag(azz azz2) {
        doi doi2;
        SFObject sFObject = this.MessageDelegator.aad(azz2.cip());
        if (sFObject instanceof css && (doi2 = ((css)sFObject).haf()) != null) {
            return SFResourceConstants.eiu(doi2.gdu);
        }
        return false;
    }

    public final boolean aaa(azz azz2, SFVector3 sFVector3, azk azk2) {
        css css2;
        aiq aiq2;
        boolean bl;
        aga aga2;
        css css3;
        float f;
        float f2;
        Object object;
        azz2.afom = azk2;
        if (this instanceof cux && (object = ((cux)this).bes()) != null) {
            if (((aiq)object).vyk().aal(azz2)) {
                return false;
            }
            ((aiq)object).vyk().aam(azz2);
        }
        assert (this.qva);
        assert (azz2 != null);
        assert (azz2.cit() > 0);
        assert (azz2.ciq() > 0);
        if (!this.gwi()) {
            return false;
        }
        if (SFResourceConstants.egh(this.ResourceType)) {
            return false;
        }
        if (this instanceof ctn) {
            ((ctn)this).aah(azz2);
        }
        if ((object = this.qvc.adb(azz2.cif())) == null) {
            return false;
        }
        float f3 = 90.0f;
        float f4 = -90.0f;
        if (SFGamelogicInfo.sby().adz(azz2.ciq(), SFResourceConstants.ucn) || SFGamelogicInfo.sby().adz(azz2.ciq(), SFResourceConstants.vgb)) {
            if (SFGamelogicInfo.sby().adz(this.getResourceType(), SFResourceConstants.ucs)) {
                f3 = 500.0f;
                f4 = -500.0f;
            } else {
                f3 = 90.0f;
                f4 = -90.0f;
            }
        }
        if (this.aag(azz2)) {
            f3 = 1000000.0f;
            f4 = -1000000.0f;
        }
        if (azz2.cij() > 0.0f) {
            if (azz2.cij() > f3) {
                nhv.aav(5, "SFPhysicalObject", "performEffect() Total > Max: " + String.valueOf(azz2));
                azz2.acm(f3);
            }
            if (azz2.cih() > f3) {
                nhv.aav(5, "SFPhysicalObject", "performEffect() Value > Max: " + String.valueOf(azz2));
                azz2.ack(f3);
            }
        } else if (azz2.cij() < 0.0f) {
            if (azz2.cij() < f4) {
                nhv.aav(5, "SFPhysicalObject", "performEffect() Total < Min: " + String.valueOf(azz2));
                azz2.acm(f4);
            }
            if (azz2.cih() < f4) {
                nhv.aav(5, "SFPhysicalObject", "performEffect() Value < Min: " + String.valueOf(azz2));
                azz2.ack(f4);
            }
        }
        if (this.dpd() && SFAttributeTypes.adt(((afm)object).getType())) {
            if (azz2.cil() > 0.0 && azz2.cjf()) {
                var7_7 = azz2.cij() * 0.01f;
                float f5 = var7_7 / (float)azz2.cio();
                azz2.acl(f5);
                azz2.acm(var7_7);
            } else if (azz2.cjg() && azz2.cjf()) {
                var7_7 = azz2.cii() * 0.01f;
                azz2.acl(var7_7);
            } else {
                var7_7 = azz2.cih() * 0.01f;
                azz2.ack(var7_7);
                azz2.acm(var7_7);
            }
        }
        boolean bl2 = bsb.aya(azz2.cit());
        if (azz2.cis() && bl2) {
            azz2.ack(azz2.cih() * 1000000.0f);
            azz2.acm(azz2.cij() * 1000000.0f);
        }
        if (((afm)object).getType() == 352 && bl2 && !azz2.cis() && this instanceof ctn && ((ctn)this).aan(azz2)) {
            ctn ctn2 = (ctn)this;
            f2 = ctn2.xal();
            boolean bl3 = false;
            if (azz2.cil() > 0.0 && azz2.cjf()) {
                f = azz2.cij();
                if (f < 0.0f && azz2.cio() > 0 && -f > f2) {
                    azz2.acl(-f2 / (float)azz2.cio());
                    azz2.acm(-f2);
                    bl3 = true;
                }
            } else if ((!azz2.cjg() || !azz2.cjf()) && azz2.cih() < 0.0f && -azz2.cih() > f2) {
                f = -azz2.cih() - f2;
                azz2.ack(-f2);
                azz2.acm(azz2.cij() + f);
                bl3 = true;
            }
            if (bl3) {
                ctn2.xao();
            }
        }
        if (((afm)object).getType() == 352 && bl2 && !azz2.cis() && this.dph() && SFResourceConstants.emt(azz2.ciq())) {
            afu afu2;
            if (this instanceof cux && ((cux)this).bes() != null) {
                ((cux)this).bes().vin().vkl();
            }
            float f6 = f2 = (afu2 = this.qvc.adb(7328)) == null ? 0.0f : afu2.aom();
            if (f2 > 0.0f) {
                float f7 = 0.0f;
                if (azz2.cil() > 0.0 && azz2.cjf()) {
                    f = azz2.cij();
                    if (f < 0.0f && azz2.cio() > 0) {
                        f7 = Math.min(f2, -f);
                        float f8 = f + f7;
                        azz2.acl(f8 / (float)azz2.cio());
                        azz2.acm(f8);
                    }
                } else if (!(azz2.cjg() && azz2.cjf() || !(azz2.cih() < 0.0f))) {
                    f7 = Math.min(f2, -azz2.cih());
                    azz2.ack(azz2.cih() + f7);
                    azz2.acm(azz2.cij() + f7);
                }
                if (f7 > 0.0f) {
                    afu2.aak(f2 - f7);
                    if (this instanceof cux && ((cux)this).bes() != null && SFGamelogicInfo.vlv() != null && SFGamelogicInfo.vlv().isDevKillFeedback()) {
                        ((cux)this).bes().aaa("[Mastery] Temporary health absorbs " + Math.round(f7) + " (" + Math.round(f2 - f7) + " left).", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                    }
                }
            }
        }
        if (((afm)object).getType() == 352 && bl2 && !azz2.cis() && this.dph() && SFResourceConstants.emt(azz2.ciq()) && this instanceof cux && ((cux)this).bes() != null) {
            ((cux)this).bes().vin().aab(azz2.cip(), azz2.ciq(), azz2.cir(), sFVector3);
        }
        if (((afm)object).getType() == 352 && bl2 && this instanceof css && (css3 = (css)this).haf().aad(SFSkillExtension$ExtensionType.MANA_SHIELD) && !this.gwg()) {
            assert (azz2.cij() <= 0.0f);
            f2 = cuq.aaa(css3, azz2.cij());
            if (!(f2 >= 0.0f)) {
                if (azz2.cil() > 0.0 && azz2.cjf()) {
                    float f9 = azz2.cij() - f2;
                    azz2.acl(f9 / (float)azz2.cio());
                    azz2.acm(f9);
                    this.aaa(384, bsb.mqf, azz2.ciq(), azz2.cir(), f2, sFVector3);
                } else if (!azz2.cjg() || !azz2.cjf()) {
                    float f10 = azz2.cij() - f2;
                    azz2.ack(f10);
                    azz2.acm(f10);
                    this.aaa(384, bsb.mqf, azz2.ciq(), azz2.cir(), f2, sFVector3);
                }
            }
        }
        if (object instanceof aga && (aga2 = (aga)object).aae(azz2)) {
            return false;
        }
        boolean bl4 = (SFResourceConstants.buq(azz2.ciq()) || SFResourceConstants.bus(azz2.ciq())) && !azz2.cip().equals(this.GUID);
        boolean bl5 = bl = this.dph() && (this.gwg() || this.umg()) || this.dpe() && this.umg();
        if (bl && bl2 && bl4) {
            if (ResourceTree.adz(azz2.ciq(), SFResourceConstants.ucs)) {
                this.aae(azz2.cip(), SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ON_TARGET_PREVENTS_DAMAGE_SOURCE, new nlg[0]);
            }
            this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_STOPPED_EFFECT, new String[]{azz2.ciy()});
            return false;
        }
        if (!this.dph() && bl2 && bl4 && SFResourceConstants.btj(this.ResourceType) && this.umg()) {
            this.aae(azz2.cip(), SFChatConstants$ChatNotificationType.NOTIFICATION_NEWBIE_PROTECTION_ON_TARGET_PREVENTS_DAMAGE_SOURCE, new nlg[0]);
            return false;
        }
        if (bl2 && this instanceof ctn && this.qvc.ada(1344)) {
            return false;
        }
        if (!bl2 && azz2.cif() == 352 && !azz2.cjf() && this instanceof cux && (aiq2 = ((cux)this).bes()) != null && aiq2.vin() != null && aiq2.vin().aao(azz2)) {
            return false;
        }
        if (bl2 && bl4 && SFResourceConstants.but(this.ResourceType) && (azz2.bas() || this.awd(azz2.cip()))) {
            this.aae(azz2.cip(), SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_IS_TRIAL_ACCOUNT_CAN_NOT_DAMAGE_CLAN_ASSETS, new nlg[0]);
            return false;
        }
        Map map2 = SFGamelogicInfo.sco();
        nja[] njaArray = (nja[])map2.get(azz2.cit());
        if (njaArray != null) {
            this.aaa(azz2.cif(), njaArray, sFVector3);
        }
        if (azz2.cif() == 352 && bl2 && !azz2.cjg() && this instanceof css && !(css2 = (css)this).dpd()) {
            cdx cdx2 = (cdx)css2.hag().fgb();
            cdx2.ahk(azz2.cij());
        }
        if (!this.qvc.ada(1344)) {
            boolean bl6;
            boolean bl7 = bl2 && azz2.cif() == 352;
            boolean bl8 = SFSkillConstants.fdz(azz2.cir());
            float f11 = Math.abs(azz2.cij());
            float f12 = 5.0f;
            boolean bl9 = bl7 && !bl8 && f11 <= f12;
            boolean bl10 = bl2 && !bl7 && SFPhysicalObject.ezu(azz2.cit());
            boolean bl11 = bl6 = bl2 && !bl7 && SFPhysicalObject.ezv(azz2.cir());
            if (SFSkillConstants.bwr(azz2.cir()) && !bl9 && !bl10 && !bl6) {
                gqp gqp2 = (gqp)this.MessageDelegator.aap(4630, this.GUID, azz2.cip());
                gqp2.SkillType = azz2.cir();
                gqp2.hjo = azz2.ciu();
                gqp2.ajqs = bl2 && ResourceTree.adz(this.ResourceType, SFResourceConstants.ucn);
                gqp2.ajqt = SFResourceConstants.bul(this.ResourceType);
                gqp2.TargetResourceType = this.ResourceType;
                gqp2.ajqu = this.qvc.adf(354);
                gqp2.ajqv = this.qvh;
                this.MessageDelegator.abd(gqp2);
            }
        }
        if (azz2.cis() && bl2 && azz2.cif() == 352) {
            this.qvc.aaa(azz2.cif(), -1.0E7f);
            return true;
        }
        if (azz2.cjc()) {
            this.aaf(azz2);
            this.gvz().aaj(azz2);
        } else if (SFResourceConstants.ady(this.ResourceType, azz2.cif())) {
            if (azz2.cjf()) {
                // empty if block
            }
            this.gvz().aaa((azx)azz2);
        }
        return true;
    }

    public final void aaa(int n, int n2, int n3, int n4, float f, SFVector3 sFVector3) {
        assert (this.qva);
        assert (n > 0);
        assert (n2 > 0);
        assert (n3 > 0);
        assert (n4 > 0);
        assert (f != 0.0f);
        if (!this.gwi()) {
            return;
        }
        azz azz2 = new azz();
        azz2.aiu(this.MessageDelegator.kbu());
        azz2.abc(-3.0);
        azz2.aou(1);
        azz2.aov(0);
        azz2.aow(0);
        azz2.aiv(this.GUID);
        azz2.aox(n3);
        azz2.aoy(n4);
        azz2.aoz(n2);
        azz2.apa(1);
        azz2.aiw(this.GUID);
        azz2.aot(n);
        azz2.acl(0.0f);
        azz2.ack(f);
        azz2.acm(f);
        this.aaa(azz2, sFVector3);
    }

    private void aaf(azz azz2) {
        assert (azz2 != null);
        assert (azz2.cit() > 0);
        int n = azz2.cit();
        int n2 = 0;
        if (caw.adz(n, bsb.mpo)) {
            n2 = azz2.cif() == 352 ? 2 : 3;
            float f = Math.abs(azz2.cih());
            this.qvh += f;
            if (azz2.cif() == 352) {
                this.aaa(azz2, f);
            }
        } else if (caw.adz(n, bsb.mpp)) {
            n2 = azz2.cif() == 352 ? 4 : 1;
        } else {
            return;
        }
        bsh bsh2 = this.gwl();
        if (bsh2 != null) {
            bsh2.aaa(n2, azz2.cip(), azz2.ciq(), azz2.cir(), azz2.cif(), n, azz2.cih(), true, azz2.ciu());
        }
    }

    public void gwm() {
        if (!this.qva) {
            gdf gdf2;
            this.gvy().anr();
            afs afs2 = this.gvx().acz(5552);
            if (afs2 != null && this.gdz() != null) {
                gdf2 = (gdf)this.MessageDelegator.aap(1029, this.getGUID(), this.gdz().getGUID());
                gdf2.cqm(2);
                gdf2.setVisible(afs2.aoa());
                this.gdz().receiveMessage(gdf2);
            }
            if ((afs2 = this.gvx().acz(10960)) != null && this.gdz() != null) {
                gdf2 = (gdf)this.MessageDelegator.aap(1029, this.getGUID(), this.gdz().getGUID());
                gdf2.cqm(4);
                gdf2.axt(afs2.aoa());
                this.gdz().receiveMessage(gdf2);
            }
        }
    }

    public void gwn() {
    }

    protected final void aam(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        gno gno2 = (gno)this.MessageDelegator.aap(776, this.GUID, this.MessageDelegator.getGUID());
        gno2.RelationType = n;
        gno2.gym = sFGUID;
        gno2.gyn = sFGUID2;
        this.MessageDelegator.abg(gno2);
    }

    private void aaa(int n, nja[] njaArray, SFVector3 sFVector3) {
        assert (n > 0);
        assert (njaArray != null);
        int n2 = njaArray.length;
        for (int i = 0; i < n2; ++i) {
            if (!ResourceTree.adz(this.ResourceType, njaArray[i].ResourceType) || njaArray[i].AttributeType != n) continue;
            assert (njaArray[i].btpx != null);
            int[] nArray = njaArray[i].btpx;
            for (int j = 0; j < nArray.length; ++j) {
                this.aai(nArray[j], sFVector3);
            }
        }
    }

    private void aaa(gdc gdc2) {
        if (gdc2.aiur == null) {
            nhv.aav(5, "SFPhysicalObject", "handleObjectPerformEffectMessage() Modifier is null.");
            return;
        }
        this.aaa(gdc2.aiur, gdc2.SourcePosition);
    }

    private void aab(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, String[] stringArray) {
        assert (this.Initialized);
        SFGUID sFGUID = net.bpdb;
        if (this.qva) {
            if (!(this instanceof css)) {
                return;
            }
            sFGUID = net.acu(net.bpdb, ((css)this).hbg().axt());
        }
        nlg[] nlgArray = null;
        if (stringArray != null) {
            nlgArray = new nlg[stringArray.length];
            int n = stringArray.length;
            for (int i = 0; i < n; ++i) {
                nlgArray[i] = new nly(stringArray[i]);
            }
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private boolean umg() {
        if (this.gdz() == null || this.gdz().gaw() == null) {
            return false;
        }
        String string = SFDarkfallConfig.ajj(this.gdz().gaw());
        return SFDarkfallConstants.ayl(string);
    }

    private boolean awd(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        cgf cgf2 = (cgf)this.MessageDelegator.aad(sFGUID);
        for (int i = 0; i < 4 && cgf2 != null; ++i) {
            Object object;
            if (cgf2 instanceof cux) {
                object = (cux)cgf2;
                return ((cux)object).bes() != null && ((cux)object).bes().bas();
            }
            if (cgf2 instanceof cys) {
                object = ((cys)cgf2).hlg();
                if (object == null || ((SFGUID)object).equals(cgf2.getGUID())) {
                    return false;
                }
            } else {
                return false;
            }
            cgf2 = (cgf)this.MessageDelegator.aad((SFGUID)object);
        }
        return false;
    }

    private void aae(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        assert (sFGUID != null);
        SFGUID sFGUID2 = net.bmt(sFGUID);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID2);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray != null && nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    public void aai(int n, SFVector3 sFVector3) {
        assert (n > 0);
        if (this.dhq == null) {
            return;
        }
        SFGUID sFGUID = net.bpfw;
        if (this.qva) {
            sFGUID = net.bpfx;
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.SpecialEffectType = n;
        gsk2.TargetObjectGUID = this.dhq.getGUID();
        gsk2.TargetPosition = this.dhq.gav();
        if (sFVector3 != null) {
            gsk2.ajtk = 2;
            gsk2.SourcePosition = sFVector3;
        }
        this.MessageDelegator.abd(gsk2);
    }

    public final void aaj(int n, SFVector3 sFVector3) {
        SFGUID sFGUID = null;
        sFGUID = this.gvu() ? net.bpfx : net.bpfw;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.SpecialEffectType = n;
        gsk2.SourceObjectGUID = null;
        gsk2.TargetObjectGUID = null;
        gsk2.TargetPosition = sFVector3;
        this.MessageDelegator.abd(gsk2);
    }

    public final void bhp(int n) {
        if (this.gdz() == null) {
            return;
        }
        if (this.gdz().gau() == null) {
            return;
        }
        SFGUID sFGUID = null;
        sFGUID = this.gvu() ? net.bpfx : net.bpfw;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.SpecialEffectType = n;
        gsk2.SourceObjectGUID = null;
        gsk2.TargetObjectGUID = this.gdz().gau();
        gsk2.TargetPosition = this.gdz().gav();
        this.MessageDelegator.abd(gsk2);
    }

    public final void bhq(int n) {
        if (this.gdz() == null) {
            nhv.aav(5, "SFPhysicalObject", "startGenericMainSFXOnPosition() Meshobject is null.");
            return;
        }
        if (this.gdz().gaw() == null) {
            nhv.aav(5, "SFPhysicalObject", "startGenericMainSFXOnPosition() Position is null.");
            return;
        }
        SFGUID sFGUID = null;
        sFGUID = this.gvu() ? net.bpfx : net.bpfw;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.SpecialEffectType = n;
        gsk2.SourceObjectGUID = null;
        gsk2.TargetObjectGUID = null;
        gsk2.TargetPosition = this.gdz().gav();
        this.MessageDelegator.abd(gsk2);
    }

    public final void bhr(int n) {
        if (this.gdz() == null) {
            nhv.aav(5, "SFPhysicalObject", "startGenericMainSFXOnPositionRotation() Meshobject is null.");
            return;
        }
        if (this.gdz().gaw() == null) {
            nhv.aav(5, "SFPhysicalObject", "startGenericMainSFXOnPositionRotation() Position is null.");
            return;
        }
        if (this.gdz().gay() == null) {
            nhv.aav(5, "SFPhysicalObject", "startGenericMainSFXOnPositionRotation() Rotation is null.");
            return;
        }
        SFGUID sFGUID = null;
        sFGUID = this.gvu() ? net.bpfx : net.bpfw;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.SpecialEffectType = n;
        gsk2.SourceObjectGUID = null;
        gsk2.TargetObjectGUID = null;
        gsk2.ajtk = 4;
        gsk2.TargetPosition = this.gdz().gav();
        gsk2.SourceRotation = this.gdz().gax();
        this.MessageDelegator.abd(gsk2);
    }

    public final void aae(bab bab2) {
        assert (!this.qva);
        this.aaa(SFPhysicalObject$Aspects.ASPECT_MODIFIERINFO_LIST);
        if (!this.dpd() && !(this instanceof cyp) && bab2.cff() != bsb.mqr) {
            this.aab(SFChatConstants$ChatNotificationType.NOTIFICATION_MODIFIER_ADDED, new String[]{bab2.cjn()});
        }
    }

    public final void aaf(bab bab2) {
        assert (!this.qva);
        this.aaa(SFPhysicalObject$Aspects.ASPECT_MODIFIERINFO_LIST);
    }

    private void aaa(geq geq2) {
        switch (geq2.kor()) {
            case 12289: {
                this.aac((geo)geq2);
                break;
            }
            case 12290: {
                this.aab((geu)geq2);
                break;
            }
            default: {
                return;
            }
        }
    }

    public void aac(geo geo2) {
        SFPhysicalObject$Aspects sFPhysicalObject$Aspects = SFPhysicalObject$Aspects.getAspect(geo2.aiph);
        if (sFPhysicalObject$Aspects == null) {
            return;
        }
        switch (sFPhysicalObject$Aspects.ordinal()) {
            case 1: {
                if (geo2.pnz <= 0) {
                    return;
                }
                if (this.qvf != null) {
                    return;
                }
                this.qvf = new nhe();
                this.qvf.ahsc = geo2.aej();
                this.qvf.pnz = geo2.pnz;
                break;
            }
            default: {
                return;
            }
        }
    }

    public void aab(geu geu2) {
        SFPhysicalObject$Aspects sFPhysicalObject$Aspects = SFPhysicalObject$Aspects.getAspect(geu2.aiph);
        if (sFPhysicalObject$Aspects == null) {
            return;
        }
        switch (sFPhysicalObject$Aspects.ordinal()) {
            case 1: {
                if (this.qvf == null) {
                    return;
                }
                this.qvf = null;
                break;
            }
            default: {
                return;
            }
        }
    }

    public void aaa(SFPhysicalObject$Aspects sFPhysicalObject$Aspects) {
        assert (sFPhysicalObject$Aspects != null);
        if (this.qva) {
            return;
        }
        switch (sFPhysicalObject$Aspects.ordinal()) {
            case 1: {
                if (this.qvf == null || this.qvf.bthu >= this.MessageDelegator.fcs().TickCount) break;
                this.aaa(this.qvf.ahsc, this.qvf.pnz, sFPhysicalObject$Aspects);
                this.qvf.bthu = this.MessageDelegator.fcs().TickCount;
                break;
            }
            default: {
                return;
            }
        }
    }

    protected final void aaa(SFGUID sFGUID, int n, SFPhysicalObject$Aspects sFPhysicalObject$Aspects) {
        ges ges2 = (ges)this.MessageDelegator.aap(12291, this.GUID, sFGUID);
        ges2.pnz = n;
        this.MessageDelegator.abd(ges2);
    }

    public void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 1: {
                this.bhn(((asn)asq2).Value);
                break;
            }
            case 2: {
                this.bho(((asn)asq2).Value);
                break;
            }
            default: {
                if (asq2 instanceof asz) {
                    this.gvy().aaa((asz)asq2);
                    break;
                }
                if (asq2 instanceof atq) {
                    this.gvy().aaa((atq)asq2);
                    break;
                }
                return;
            }
        }
    }

    private void aac(asq[] asqArray) {
        int n = asqArray.length;
        for (int i = 0; i < n; ++i) {
            if (asqArray[i] == null) continue;
            this.aaa(asqArray[i]);
        }
    }

    public void aoh(String string) {
        afm afm2 = this.gvx().acx(1328);
        if (afm2 != null && afm2 instanceof agi) {
            agi agi2 = (agi)afm2;
            if (agi2.aqc() != null && agi2.aqc().equals(string)) {
                return;
            }
            agi2.ach(string);
        }
    }

    public String gwo() {
        afm afm2 = this.gvx().acx(1328);
        if (afm2 != null && afm2 instanceof agi) {
            agi agi2 = (agi)afm2;
            return agi2.aqc();
        }
        return null;
    }

    protected final void aaf(nip nip2) {
        if (this.gdz() == null) {
            return;
        }
        if (nip2 == null) {
            nhv.aav(5, "SFPhysicalObject", "sendUpdateMeshObjectMessage() Data is null.");
            assert (false);
            return;
        }
        heb heb2 = (heb)this.MessageDelegator.aap(12041, this.gdz().getGUID(), net.boyy);
        heb2.afnn = 4;
        heb2.pql = nip2;
        this.MessageDelegator.abd(heb2);
    }
}

