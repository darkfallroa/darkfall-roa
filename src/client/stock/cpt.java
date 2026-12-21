// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem;
import spenefett.gamelogic.framework.object.paperdoll.SFMeshItem$MeshItemTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$ShaderParams;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$SubsetMeshPriorityLevels;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants$ItemTier;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public abstract class cpt
extends cps
implements cgj {
    public static final int qqs = 1;
    protected cpm qqt = null;
    protected Map qqu = null;
    private Map qqv = ner.rzk();
    private Map qqw = ner.rzk();
    private cpa qmi = new cpa();
    private List qqx = ner.dwb(5);
    private nhg ntz = new nhg();
    private boolean qqy = false;
    private boolean qqz = false;
    private boolean qra = false;
    private boolean qrb = false;
    private boolean qrc = false;
    private boolean qrd = false;
    private int cnof = 0;
    private SFGUID cnog = null;
    protected boolean qre = false;
    private static SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private List qrf = ner.dwb(2);
    private List qrg = ner.dwb(2);
    public boolean qrh = false;
    private Map qri = null;
    private static final double cnoh = 3.0;
    private static final double cnoi = 60.0;
    private double cnoj = -1.0;
    private int cnok = 0;

    public final void gsy() {
        if (this.qqn && !this.qre) {
            this.qrd = true;
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.qqo && !this.qqp && this.cnoe != null) {
            this.sendRemoveStatusObserverMessage(this.cnoe);
        }
        if (this.qqn) {
            this.gtb();
        }
    }

    @Override
    public final void doTick(SFGameTime sFGameTime) {
        if (this.qrb) {
            return;
        }
        if (this.qqz) {
            this.gtk();
            this.qqz = false;
            this.qra = false;
        }
        if (this.qrd) {
            this.gtq();
            this.qrd = false;
        }
        if (this.qqy) {
            this.gtd();
            this.qqy = false;
        }
        if (this.qqt != null) {
            this.qqt.gsf();
        }
    }

    @Override
    public final void initialize() {
        assert (!this.Initialized);
        assert (!this.qqn);
        this.Active = false;
        this.Initialized = true;
        if (this.qqj != null && this.qqj.gdz() != null && !this.qqo) {
            this.sendAddStatusObserverMessage(this.qqj.gdz().getGUID());
        }
    }

    public final void gsz() {
        assert (this.Initialized);
        assert (!this.qqn);
        assert (this.qqj != null);
        assert (this.qqj.gdz() != null);
        if (this.qqo && this.qqp && !this.isScheduledForRemoval() && !this.isCleanedUp()) {
            this.qqo = false;
            this.qqp = false;
        }
        if (!this.qqo) {
            this.sendAddStatusObserverMessage(this.qqj.gdz().getGUID());
        }
    }

    public final void gta() {
        Object object;
        if (this.qrb) {
            // empty if block
        }
        this.qrb = true;
        if (this.qqn) {
            this.gtb();
            this.qqv.clear();
            this.qqw.clear();
            this.qqx.clear();
            this.cnog = null;
            object = this.qms.values().iterator();
            while (object.hasNext()) {
                cov cov2 = (cov)object.next();
                if (cov2.gqg() == null) continue;
                cov2.gqg().wxr();
            }
            if (this.qmu != null && this.qmu.gqg() != null) {
                this.qmu.gqg().wxr();
            }
            this.qmi.wxr();
            this.qqn = false;
            this.qqz = false;
            this.qra = false;
            this.qrd = false;
            this.qre = false;
            this.cnof = 0;
        }
        if (this.qqo && !this.qqp) {
            Object object2 = this.cnoe != null ? this.cnoe : (object = this.qqj.gdz() != null ? this.qqj.gdz().getGUID() : null);
            if (object != null) {
                this.sendRemoveStatusObserverMessage((SFGUID)object);
            }
        }
    }

    public final void adm(SFGameTime sFGameTime) {
        boolean bl;
        boolean bl2 = bl = this.Initialized && !this.qqn && !this.isScheduledForRemoval() && !this.isCleanedUp() && this.qqj != null && this.qqj.gdz() != null && this.qqj.gdz().isReadyToRun();
        if (!bl) {
            this.cnoj = -1.0;
            this.cnok = 0;
            return;
        }
        if (this.cnoj < 0.0) {
            this.cnoj = sFGameTime.TotalTime;
            return;
        }
        double d = Math.min(3.0 * Math.pow(2.0, this.cnok), 60.0);
        if (sFGameTime.TotalTime - this.cnoj < d) {
            return;
        }
        ++this.cnok;
        SFGUID sFGUID = this.qqj.gdz().getGUID();
        nhv.aav(4, "SFPaperdollManagerClient", "checkDressingHandshake() " + String.valueOf(this.GUID) + " body " + sFGUID.toOutString() + " assembled but not dressed after " + (int)d + " s - statusobserver " + (String)(!this.qqo ? "never requested" : (this.qqp ? "withdrawn" : "pending for " + (this.cnoe != null ? this.cnoe.toOutString() : "null") + " tag " + this.qqq)) + ", requesting it again (retry " + this.cnok + ").");
        if (this.qqo && !this.qqp && this.cnoe != null) {
            this.sendRemoveStatusObserverMessage(this.cnoe);
        }
        this.qqo = false;
        this.qqp = false;
        this.sendAddStatusObserverMessage(sFGUID);
        this.cnoj = sFGameTime.TotalTime;
    }

    @Override
    public final void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11033: {
                gze gze2 = (gze)sFMessageBase;
                this.aaa(gze2.ajzz);
                break;
            }
            case 12294: {
                this.handleObserverObserveStatusMessage((get)sFMessageBase);
                break;
            }
            case 16385: {
                this.aaa((fza)sFMessageBase);
                break;
            }
            case 16386: {
                this.aaa((fzd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public final void aad(asq asq2) {
        assert (asq2 != null);
        this.aaa(asq2);
    }

    private void gtb() {
        assert (this.qqn);
        for (cov cov2 : this.qms.values()) {
            if (cov2.qmf) continue;
            assert (cov2.gqg() != null);
            assert (cov2.gqg().gqu());
            this.aae(cov2);
        }
        int n = this.gtm();
        for (int i = 0; i < n; ++i) {
            List list;
            cqc cqc2 = (cqc)this.qqv.get(i);
            if (cqc2 == null || (list = cqc2.guh()) == null) continue;
            coz coz2 = null;
            for (int j = 0; j < list.size(); ++j) {
                coy coy2 = (coy)list.get(j);
                cpb cpb2 = coy2.grw();
                if (cpb2 instanceof cpf) {
                    var9_11 = (cpf)cpb2;
                    coz2 = this.qmi.aaa(coy2.gqq(), ((cpf)var9_11).hdo);
                    if (coz2 == null) {
                        continue;
                    }
                } else {
                    var9_11 = (cov)cpb2;
                    coz2 = ((cov)var9_11).gqg().aaa(coy2.gqq(), var9_11.fnn());
                    if (coz2 == null) continue;
                }
                this.qqt.aaa(coz2.qnh, this.gss(), coz2.dho, coz2.AttachPointName, 0.0);
                this.qqt.aar(coz2.dho, coy2.gqr());
                this.MessageDelegator.bel(coz2.qnh);
            }
        }
        if (this.qmu != null) {
            this.gth();
        }
    }

    protected final void wxt() {
        if (this.qqt == null) {
            return;
        }
        this.MessageDelegator.aoi(this.qqt.getGUID());
        this.qqt = null;
    }

    private cov gtc() {
        for (cov cov2 : this.qms.values()) {
            if (!ResourceTree.adz(cov2.ResourceType, SFResourceConstants.ulo)) continue;
            return cov2;
        }
        return null;
    }

    private void aaa(fza fza2) {
        switch (fza2.aiph) {
            case 1: {
                if (fza2.aiph <= 0) {
                    return;
                }
                if (this.ntz.bnh(fza2.aej())) {
                    return;
                }
                nhe nhe2 = new nhe();
                nhe2.ahsc = fza2.aej();
                this.ntz.aaa(nhe2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(fzd fzd2) {
        switch (fzd2.aiph) {
            case 1: {
                if (fzd2.aiph <= 0) {
                    return;
                }
                if (!this.ntz.bnh(fzd2.aej())) {
                    return;
                }
                this.ntz.bni(fzd2.aej());
                break;
            }
            default: {
                return;
            }
        }
    }

    private void handleObserverObserveStatusMessage(get get2) {
        String string;
        int n;
        assert (this.Initialized);
        assert (!this.qqn);
        if (get2.nhn == -1) {
            return;
        }
        if (get2.aixj == null) {
            return;
        }
        if (!this.qqo) {
            return;
        }
        if (this.qqq == 0) {
            return;
        }
        assert (this.qqo) : this.GUID;
        assert (this.qqj != null);
        assert (this.qqq > 0);
        if (this.qqq != get2.nhn) {
            return;
        }
        boolean bl = true;
        if (this.qqj.gdz() == null) {
            bl = false;
        } else if (!get2.aixj.equals(this.qqj.gdz().getGUID())) {
            bl = false;
        } else if (!this.qqj.gdz().isReadyToRun()) {
            bl = false;
        }
        if (!bl) {
            return;
        }
        if (this.qrb) {
            this.qrb = false;
        }
        if (SFResourceConstants.buq(this.qqj.getResourceType()) && !SFResourceConstants.buq(n = SFResourceConstants.aqe(string = this.qqj.gdz().getFileName()))) {
            this.qre = true;
            this.qqk = null;
            nhv.aav(4, "SFPaperdollManagerClient", "handleObserverObserveStatusMessage() player " + String.valueOf(this.qqj.getGUID()) + " body " + this.qqj.gdz().getGUID().toOutString() + " '" + string + "' resolves to " + (String)(n > 0 ? "'" + ResourceTree.dww(n) + "'" : "no resource") + ", not a player race - treating it as a monster body, it will NOT be dressed.");
        }
        this.gsx();
    }

    private void gtd() {
        if (this.ntz.sgs().isEmpty()) {
            return;
        }
        cov cov2 = this.gtc();
        List list = this.ntz.sgs();
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            nhe nhe2 = (nhe)list.get(i);
            gfa gfa2 = (gfa)this.MessageDelegator.aap(20739, this.GUID, nhe2.ahsc);
            if (cov2 != null) {
                gfa2.aixu = cov2.ResourceType;
            }
            if (this.qmu != null) {
                gfa2.wym = this.qmu.ResourceType;
                gfa2.gph = this.qmu.gph;
            }
            this.MessageDelegator.abd(gfa2);
        }
    }

    protected abstract void bhe(int var1);

    private void aaa(asy asy2) {
        cov cov2;
        assert (asy2 != null);
        assert (asy2.dhv > 0);
        assert (asy2.goz > 0);
        cov cov3 = asy2.gns;
        assert (cov3 != null);
        assert (cov3.GUID != null);
        assert (cov3.ResourceType > 0);
        if (!this.Initialized || !this.qqn) {
            if ((asy2.goz & 4) > 0) {
                cov cov4 = (cov)this.qms.remove(cov3.GUID);
                if (cov4 == null) {
                    // empty if block
                }
                return;
            }
            cov3.gqh();
            this.qms.put(cov3.GUID, cov3);
            return;
        }
        if (ResourceTree.adz(cov3.ResourceType, SFResourceConstants.ulo)) {
            this.qqy = true;
        }
        if ((asy2.goz & 1) > 0) {
            cov2 = (cov)this.qms.get(cov3.GUID);
            if (cov2 != null) {
                if (!cov2.qno.equals(cov3.qno)) {
                    cov2.qno = cov3.qno;
                    this.aae(cov2);
                    this.aad(cov2);
                }
            } else {
                this.aac(cov3);
            }
        }
        if ((asy2.goz & 2) > 0 && !this.qms.containsKey(cov3.GUID)) {
            this.aac(cov3);
        }
        if ((asy2.goz & 8) > 0 && (asy2.goz & 0x20) > 0) {
            cov2 = (cov)this.qms.get(cov3.GUID);
            if (cov2 == null) {
                return;
            }
            cov2.qmg = cov3.qmg;
            cov2.qmh = cov3.qmh;
            if (this.qri != null && this.qri.containsKey(cov2.GUID)) {
                this.qri.put(cov2.GUID, cov3.qmh);
            }
            this.gsy();
        }
        if ((asy2.goz & 4) > 0) {
            cov2 = (cov)this.qms.remove(cov3.GUID);
            if (cov2 == null) {
                return;
            }
            if (cov3.qmf) {
                cpo cpo2 = (cpo)this.qqw.remove(cov3.GUID);
                if (cpo2 == null) {
                    return;
                }
            } else {
                this.aae(cov2);
            }
        }
        this.qqz = true;
    }

    private void aaa(atk atk2) {
        cpf cpf2;
        assert (atk2 != null);
        assert (atk2.dhv > 0);
        assert (atk2.goz > 0);
        njb njb2 = (njb)ResourceTree.dxj(atk2.ResourceType);
        if (njb2 == null) {
            return;
        }
        if ((atk2.goz & 1) > 0) {
            cpf2 = new cpf();
            cpf2.GUID = this.GUID;
            cpf2.ResourceType = njb2.getType();
            cpf2.hdo = njb2.fnn();
            cpf cpf3 = (cpf)this.qmt.get((Object)cpf2.hdo);
            if (cpf3 != null && !this.qrh) {
                return;
            }
            this.qmt.put(cpf2.hdo, cpf2);
        } else if ((atk2.goz & 8) > 0) {
            cpf2 = (cpf)this.qmt.get((Object)njb2.fnn());
            if (cpf2 == null) {
                if (this.qrh) {
                    cpf2 = new cpf();
                    cpf2.GUID = this.GUID;
                    cpf2.ResourceType = njb2.getType();
                    cpf2.hdo = njb2.fnn();
                    this.qmt.put(cpf2.hdo, cpf2);
                } else {
                    return;
                }
            }
            cpf2.ResourceType = njb2.getType();
            cpf2.hdo = njb2.fnn();
        }
        if ((atk2.goz & 4) > 0) {
            cpf2 = new cpf();
            cpf2.ResourceType = njb2.getType();
            cpf2.hdo = njb2.fnn();
            if (this.qmt.remove((Object)cpf2.hdo) == null) {
                return;
            }
        }
        this.qqz = true;
        this.qra = true;
    }

    private void aaa(asq asq2) {
        assert (asq2 != null);
        switch (asq2.dhv) {
            case 1: {
                int n = ((asn)asq2).Value;
                this.bhe(n);
                break;
            }
            case 2: {
                this.aac(((asi)asq2).glo);
                break;
            }
            case 3: {
                this.aab(((asi)asq2).glo);
                break;
            }
            default: {
                if (asq2 instanceof asy) {
                    this.aaa((asy)asq2);
                    break;
                }
                if (asq2 instanceof atk) {
                    this.aaa((atk)asq2);
                    break;
                }
                if (asq2 instanceof atz) {
                    this.aaa((atz)asq2);
                    break;
                }
                return;
            }
        }
    }

    private void aaa(asq[] asqArray) {
        assert (asqArray != null);
        int n = asqArray.length;
        for (int i = 0; i < n; ++i) {
            this.aaa(asqArray[i]);
        }
    }

    private void aaa(atz atz2) {
        boolean bl;
        assert (atz2 != null);
        assert (atz2.dhv > 0);
        assert (atz2.goz > 0);
        cqd cqd2 = atz2.gpn;
        assert (cqd2 != null);
        assert (cqd2.GUID != null);
        assert (cqd2.ResourceType > 0);
        if (!this.Initialized || !this.qqn) {
            if (this.qmu != null && (atz2.goz & 4) > 0) {
                this.qmu = null;
                return;
            }
            this.qmu = atz2.gpn;
            this.qmu.gum();
            return;
        }
        this.qqy = true;
        if ((atz2.goz & 1) > 0) {
            bl = true;
            if (this.qmu != null) {
                if (this.qmu.GUID.equals(cqd2.GUID)) {
                    bl = false;
                    if (!this.qmu.qno.equals(cqd2.qno)) {
                        this.gth();
                        this.qmu = null;
                        bl = true;
                    }
                } else {
                    this.gth();
                    this.qmu = null;
                }
            }
            if (bl) {
                assert (this.qmu == null);
                this.qmu = atz2.gpn;
                this.qmu.gum();
                this.gtg();
                this.gsy();
            }
        }
        if ((atz2.goz & 2) > 0) {
            bl = true;
            if (this.qmu != null) {
                if (this.qmu.GUID.equals(cqd2.GUID)) {
                    bl = false;
                } else {
                    this.gth();
                    this.qmu = null;
                }
            }
            if (bl) {
                assert (this.qmu == null);
                this.qmu = atz2.gpn;
                this.qmu.gum();
                this.gtg();
                this.gsy();
            }
        }
        if ((atz2.goz & 8) > 0) {
            if (this.qmu == null) {
                return;
            }
            if (!this.qmu.GUID.equals(cqd2.GUID)) {
                return;
            }
            if ((atz2.goz & 0x20) > 0) {
                if (this.qmu.qmg == cqd2.qmg) {
                    // empty if block
                }
                this.qmu.qmg = cqd2.qmg;
                this.gsy();
            }
            if (!((atz2.goz & 0x800) <= 0 || this.qmu.gqg().gqu() && this.qmu.gph)) {
                nnh nnh2;
                SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient;
                int n;
                this.qmu.gph = cqd2.gph;
                double d = 1.36;
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = SFInventoryConstants$WeaponTypes.getWeaponType(this.qmu.ResourceType);
                if (sFInventoryConstants$WeaponTypes != null && (n = clz.aab(sFInventoryConstants$WeaponTypes)) >= 0 && this.gsn() != null && this.gsn().gdz() != null && this.gsn().gdz() instanceof SFAnimatedMeshObjectClient && (sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)this.gsn().gdz()).gcj() != null && (nnh2 = sFAnimatedMeshObjectClient.gcj().dzd(n &= 0xFFFF)) != null) {
                    d = (double)nnh2.sok() * 0.8;
                }
                this.ael(d);
            }
            if ((atz2.goz & 0x1000) > 0 && (!this.qmu.gqg().gqu() || this.qmu.gph)) {
                this.qmu.gph = cqd2.gph;
                this.gti();
            }
        }
        if ((atz2.goz & 4) > 0) {
            if (this.qmu == null) {
                return;
            }
            if (!this.qmu.GUID.equals(cqd2.GUID)) {
                return;
            }
            this.gth();
            this.qmu = null;
        }
        if (this.qqm) {
            cmg.afg(this.gsn());
        }
    }

    protected final void gte() {
        assert (this.Initialized);
        if (!this.qms.isEmpty()) {
            for (cov cov2 : this.qms.values()) {
                assert (cov2.gqg() != null);
                assert (!cov2.gqg().gqu());
                if (cov2.qmf) {
                    cpp cpp2 = new cpp(cov2.ResourceType);
                    cpo cpo2 = (cpo)this.qqk.get(cpp2);
                    if (cpo2 == null) {
                        return;
                    }
                    cpo2 = cpo2.gsh();
                    cpo2.aab(cov2);
                    this.qqw.put(cov2.GUID, cpo2);
                    continue;
                }
                this.aad(cov2);
            }
        }
        if (this.qmu != null) {
            this.gtg();
        }
        this.qqy = true;
        this.gtf();
        this.gsy();
    }

    private void gtf() {
        gpx gpx2 = new gpx();
        gpx2.aal(this.GUID);
        gpx2.setType(gpx.ajoi);
        gpx2.bfa(net.bpct);
        this.MessageDelegator.abd(gpx2);
    }

    private void aac(cov cov2) {
        assert (cov2 != null);
        assert (cov2.gqg() == null);
        cov2.gqh();
        this.qms.put(cov2.GUID, cov2);
        if (cov2.qmf) {
            cpp cpp2 = new cpp(cov2.ResourceType);
            cpo cpo2 = (cpo)this.qqk.get(cpp2);
            if (cpo2 == null) {
                return;
            }
            cpo2 = cpo2.gsh();
            cpo2.aab(cov2);
            this.qqw.put(cov2.GUID, cpo2);
            this.gsy();
        } else {
            this.aad(cov2);
        }
    }

    private void aad(cov cov2) {
        assert (cov2 != null);
        assert (!cov2.qmf);
        assert (!cov2.gqg().gqu());
        String[] stringArray = SFPaperdollConstants.aaa(this.qqm, cov2.ResourceType, true);
        if (stringArray == null) {
            return;
        }
        this.aaa(cov2, stringArray, true, 0.0);
    }

    private void gtg() {
        assert (this.qmu != null);
        assert (!this.qmu.gqg().gqu());
        String[] stringArray = SFPaperdollConstants.aaa(this.qqm, this.qmu.ResourceType, this.qmu.gph);
        if (stringArray == null) {
            return;
        }
        this.aaa(this.qmu, stringArray, true, 0.0);
    }

    private void aae(cov cov2) {
        assert (cov2 != null);
        assert (!cov2.qmf);
        String[] stringArray = SFPaperdollConstants.aaa(this.qqm, cov2.ResourceType, true);
        if (stringArray == null) {
            return;
        }
        this.aab(cov2, stringArray, true, 0.0);
    }

    private void gth() {
        assert (this.qmu != null);
        if (!this.qmu.gqg().gqu()) {
            return;
        }
        String[] stringArray = SFPaperdollConstants.aaa(this.qqm, this.qmu.ResourceType, this.qmu.gph);
        if (stringArray == null) {
            return;
        }
        this.aab(this.qmu, stringArray, true, 0.0);
    }

    private void ael(double d) {
        String[] stringArray;
        assert (this.qmu != null);
        assert (this.qmu.gph);
        if (this.qmu.gqg().gqu()) {
            stringArray = SFPaperdollConstants.aaa(this.qqm, this.qmu.ResourceType, false);
            if (stringArray == null) {
                return;
            }
            this.aab(this.qmu, stringArray, false, d);
        }
        if ((stringArray = SFPaperdollConstants.aaa(this.qqm, this.qmu.ResourceType, true)) == null) {
            return;
        }
        this.aaa(this.qmu, stringArray, false, d);
    }

    private void gti() {
        String[] stringArray;
        assert (this.qmu != null);
        assert (!this.qmu.gph);
        if (this.qmu.gqg().gqu()) {
            stringArray = SFPaperdollConstants.aaa(this.qqm, this.qmu.ResourceType, true);
            if (stringArray == null) {
                return;
            }
            this.aab(this.qmu, stringArray, false, 0.0);
        }
        if ((stringArray = SFPaperdollConstants.aaa(this.qqm, this.qmu.ResourceType, false)) == null) {
            return;
        }
        this.aaa(this.qmu, stringArray, false, 0.0);
    }

    public void aaa(gpx gpx2) {
        if (gpx2.llx() == null) {
            return;
        }
        Map map2 = (Map)this.qql.get(gpx2.llx().getResourceName());
        if (map2 == null) {
            return;
        }
        Iterator iterator = map2.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            SFResourceConstants$ItemTier sFResourceConstants$ItemTier = (SFResourceConstants$ItemTier)((Object)entry.getKey());
            nje nje2 = (nje)entry.getValue();
            SFResourceConstants$ItemTier sFResourceConstants$ItemTier2 = SFResourceConstants$ItemTier.valueOf(gpx2.llx().sjo());
            if (!sFResourceConstants$ItemTier.equals((Object)sFResourceConstants$ItemTier2)) continue;
            iterator.remove();
        }
        this.aal(gpx2.llx().fnn());
    }

    public void aab(gpx gpx2) {
        if (gpx2.llx() == null) {
            return;
        }
        if (gpx2.llx().fnn().equals((Object)SFPaperdollConstants$LayerTypes.LAYER_UNDEFINED)) {
            return;
        }
        Map map2 = (Map)this.qql.get(gpx2.llx().getResourceName());
        if (map2 == null) {
            map2 = ner.rzk();
        }
        map2.put(SFResourceConstants$ItemTier.valueOf(gpx2.llx().sjo()), gpx2.llx());
        this.qql.put(gpx2.llx().getResourceName(), map2);
    }

    private void aal(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        if (sFPaperdollConstants$LayerTypes.equals((Object)SFPaperdollConstants$LayerTypes.LAYER_WEAPON)) {
            if (this.qmu == null) {
                return;
            }
            String[] stringArray = SFPaperdollConstants.aaa(this.qqm, this.qmu.ResourceType, this.qmu.gph);
            if (stringArray == null) {
                return;
            }
            this.aab(this.qmu, stringArray, true, 0.0);
            this.aaa(this.qmu, stringArray, true, 0.0);
        } else if (sFPaperdollConstants$LayerTypes.equals((Object)SFPaperdollConstants$LayerTypes.LAYER_SHIELD)) {
            cov cov2 = this.gtc();
            if (cov2 == null) {
                return;
            }
            String[] stringArray = SFPaperdollConstants.aaa(this.qqm, cov2.ResourceType, true);
            if (stringArray == null) {
                return;
            }
            this.aab(cov2, stringArray, true, 0.0);
            this.aaa(cov2, stringArray, true, 0.0);
        }
    }

    private void aaa(cpb cpb2, String[] stringArray, boolean bl, double d) {
        assert (cpb2 != null);
        assert (stringArray != null);
        assert (stringArray.length > 0);
        if (this.qqu == null) {
            nhv.aav(5, "SFPaperdollManagerClient", "attachMeshObject() No attachpointmap for '" + this.gsv() + "'.");
            return;
        }
        stringArray = SFPaperdollConstants.aaa(stringArray, this.qqu);
        int n = stringArray.length;
        for (int i = 0; i < n; ++i) {
            afk afk2 = (afk)this.qqu.get(stringArray[i]);
            if (afk2 == null) {
                return;
            }
            njb njb2 = (njb)ResourceTree.dxj(cpb2.ResourceType);
            assert (njb2 != null);
            coz coz2 = new coz();
            coz2.AttachPointName = afk2.getName();
            coz2.qnh = this.MessageDelegator.kbu();
            coz2.hdo = njb2.fnn();
            if (bl) {
                coz2.dho = this.MessageDelegator.kbu();
                if (i == 0) {
                    cpb2.gqg().qnk = coz2.dho;
                    var11_10 = cjo.aac(SFMeshObjectConstants$MeshTypes.MESH_FOR_ITEM);
                    var11_10.setGUID(coz2.dho);
                    if (cpb2.qno != null && !cpb2.qno.equals("")) {
                        var11_10.amr(cpb2.qno);
                    } else {
                        var11_10.amr(njb2.kfe());
                    }
                    var11_10.ado(this.gst());
                    var11_10.aag(new nir());
                    this.MessageDelegator.aaa(var11_10);
                    this.qqt.aaa(coz2.qnh, this.gss(), coz2.dho, 2, afk2, d);
                } else {
                    cpb2.gqg().qnl = coz2.dho;
                    var11_10 = cjo.aac(SFMeshObjectConstants$MeshTypes.MESH_FOR_ITEM);
                    var11_10.setGUID(coz2.dho);
                    if (cpb2.qno != null && !cpb2.qno.equals("")) {
                        var11_10.amr(cpb2.qno);
                    } else {
                        var11_10.amr(njb2.kfe());
                    }
                    var11_10.ado(this.gst());
                    var11_10.aag(new nir());
                    this.MessageDelegator.aaa(var11_10);
                    this.qqt.aaa(coz2.qnh, this.gss(), coz2.dho, 2, afk2, d);
                }
            } else {
                coz2.dho = i == 0 ? cpb2.gqg().qnk : cpb2.gqg().qnl;
                if (coz2.dho == null) {
                    return;
                }
                this.qqt.aaa(coz2.qnh, this.gss(), coz2.dho, 2, afk2, d);
            }
            cpb2.gqg().aaa(coz2);
        }
    }

    private void aab(cpb cpb2, String[] stringArray, boolean bl, double d) {
        assert (cpb2 != null);
        assert (stringArray != null);
        assert (stringArray.length > 0);
        if (this.qqu == null) {
            nhv.aav(5, "SFPaperdollManagerClient", "detachMeshObject() No attachpointmap for '" + this.gsv() + "'.");
            return;
        }
        stringArray = SFPaperdollConstants.aaa(stringArray, this.qqu);
        int n = stringArray.length;
        for (int i = 0; i < n; ++i) {
            afk afk2 = (afk)this.qqu.get(stringArray[i]);
            if (afk2 == null) {
                return;
            }
            coz coz2 = cpb2.gqg().aaa(stringArray[i], cpb2.fnn());
            if (coz2 == null) {
                return;
            }
            this.qqt.aaa(coz2.qnh, this.gss(), coz2.dho, coz2.AttachPointName, d);
            if (bl) {
                njb njb2 = (njb)ResourceTree.dxj(cpb2.ResourceType);
                assert (njb2 != null);
                this.qqt.aar(coz2.dho, njb2.kfe());
            }
            cpb2.gqg().aab(coz2);
            this.MessageDelegator.bel(coz2.qnh);
        }
    }

    protected final void gtj() {
        assert (this.qqn);
        if (this.qqk == null) {
            nhv.aav(5, "SFPaperdollManagerClient", "initializePaperdollObjectCacheMap() No paperdollitemmap for '" + this.gsv() + "'.");
            return;
        }
        cpp cpp2 = null;
        if (ResourceTree.adz(this.gsw(), SFResourceConstants.ufd)) {
            cpp2 = new cpr(this.gsw(), this.gsu());
            this.qrc = true;
        } else {
            cpp2 = new cpp(this.gsw());
            this.qrc = false;
        }
        cpo cpo2 = (cpo)this.qqk.get(cpp2);
        if (cpo2 == null) {
            if (!this.qrc) {
                nhv.aav(4, "SFPaperdollManagerClient", "initializePaperdollObjectCacheMap() No paperdollitem mapped to key: " + String.valueOf(cpp2) + " - player " + String.valueOf(this.GUID) + " will NOT be dressed.");
            }
            return;
        }
        cpo2 = cpo2.gsh();
        this.qqw.put(this.GUID, cpo2);
        this.aoa(true);
        if (!this.qms.isEmpty()) {
            for (cov cov2 : this.qms.values()) {
                if (!cov2.qmf) continue;
                cpp2 = new cpp(cov2.ResourceType);
                cpo2 = (cpo)this.qqk.get(cpp2);
                if (cpo2 == null) {
                    nhv.aav(5, "SFPaperdollManagerClient", "initializePaperdollObjectCacheMap() No paperdollitem mapped to key: " + String.valueOf(cpp2) + " - " + String.valueOf(this.GUID) + " will NOT be dressed.");
                    nhv.aav(5, "SFPaperdollManagerClient", "initializePaperdollObjectCacheMap() " + String.valueOf(cov2));
                    return;
                }
                cpo2 = cpo2.gsh();
                cpo2.aab(cov2);
                this.qqw.put(cov2.GUID, cpo2);
            }
        }
        this.Active = true;
        this.qqz = true;
        this.qra = true;
    }

    private void aaa(cqc cqc2, cqc cqc3, boolean bl) {
        Object object;
        Object object2;
        Object object3;
        assert (cqc2 != null);
        this.qrf.clear();
        this.qrg.clear();
        cpj[] cpjArray = cqc2.grv();
        boolean bl2 = false;
        boolean bl3 = false;
        int n = cpjArray.length;
        for (int i = 0; i < n; ++i) {
            Object object4;
            object3 = cpjArray[i].grf();
            bl2 = cqc3 == null || bl ? true : (object2 = cqc3.bgz(((cpi)object3).gra())) != null && !((cpj)object2).grf().equals(object3);
            if (bl2) {
                object2 = new dzc();
                ((dzc)object2).alc(cqc2.gru());
                ((dyw)object2).bgu(((cpi)object3).gra());
                ((dyw)object2).aar(((cpi)object3).grd());
                this.qrf.add(object2);
            }
            object2 = cpjArray[i].grg();
            bl3 = cqc3 == null || bl ? true : (object = cqc3.bgz(((cpi)object3).gra())) != null && !((cpj)object).grg().equals(object2);
            if (!bl3) continue;
            object = new dyz();
            ((dyz)object).alc(cqc2.gru());
            ((dyz)object).bgu(((cpz)object2).gra());
            ((dyz)object).aob(((cpz)object2).gty());
            ((dyz)object).setShaderName(((cpz)object2).gtz());
            this.qrg.add(object);
            if (cqc3 != null && (object4 = cqc3.bha(((cpz)object2).gra())) != null && ((String)object4).equalsIgnoreCase(((cpz)object2).gtz()) || cpjArray[i].grh() == null) continue;
            object4 = this.gss();
            cpb cpb2 = cpjArray[i].gri();
            cqa cqa2 = this.aaa(cpb2.GUID, (SFGUID)object4, ((dyz)object).grl(), ((dyz)object).gra(), ((dyz)object).gtz());
            if (cqa2 != null) continue;
            cqa2 = new cqa();
            cqa2.qoa = cpb2;
            cqa2.dho = object4;
            cqa2.gpt = ((dyz)object).grl();
            cqa2.qnt = ((dyz)object).gra();
            cqa2.oia = ((dyz)object).gtz();
            cqa2.nok = SFPaperdollConstants.anz(((dyz)object).gtz());
            this.aaa(cqa2);
            ((dyz)object).aaa(cpjArray[i].grh().kfa());
        }
        if (!this.qrf.isEmpty()) {
            dyw[] dywArray = new dyw[this.qrf.size()];
            this.qrf.toArray(dywArray);
            this.qqt.aaa(this.gss(), dywArray);
        }
        if (!this.qrg.isEmpty()) {
            dyz[] dyzArray = new dyz[this.qrg.size()];
            this.qrg.toArray(dyzArray);
            this.qqt.aaa(this.gss(), dyzArray);
        }
        if (cqc3 == null) {
            return;
        }
        cpj[] cpjArray2 = cqc3.grv();
        if (bl) {
            int n2 = cpjArray2.length;
            for (n = 0; n < n2; ++n) {
                object2 = cpjArray2[n].gri();
                object = cpjArray2[n].grg();
                assert (((cpb)object2).GUID != null);
                assert (((cpz)object).gtz() != null);
                if (this.aaa(((cpb)object2).GUID, this.gss(), cqc3.gru(), ((cpz)object).gra(), ((cpz)object).gtz()) == null) continue;
                this.aab(((cpb)object2).GUID, this.gss(), cqc3.gru(), ((cpz)object).gra(), ((cpz)object).gtz());
            }
        } else {
            if (cpjArray.length != cpjArray2.length) {
                // empty if block
            }
            n = 0;
            object3 = null;
            object2 = null;
            int n3 = cpjArray2.length;
            for (int i = 0; i < n3; ++i) {
                cpz cpz2;
                n = 0;
                int n4 = cpjArray.length;
                for (int j = 0; j < n4; ++j) {
                    if (cpjArray2[i].gra() != cpjArray[j].gra()) continue;
                    object3 = cpjArray[j];
                    break;
                }
                assert (object3 != null);
                assert (cpjArray2[i].gra() == ((cpj)object3).gra());
                if (!cpjArray2[i].equals(object3)) {
                    if (cpjArray2[i].gri() == null && ((cpj)object3).gri() == null) {
                        n = 1;
                        object2 = this.GUID;
                    } else if (cpjArray2[i].gri() == null && ((cpj)object3).gri() != null) {
                        n = 1;
                        object2 = this.GUID;
                    } else if (cpjArray2[i].gri() != null && ((cpj)object3).gri() == null) {
                        n = 1;
                        object2 = cpjArray2[i].gri().GUID;
                    } else if (!cpjArray2[i].gri().equals(((cpj)object3).gri())) {
                        n = 1;
                        object2 = cpjArray2[i].gri().GUID;
                    }
                }
                if (n == 0 || (cpz2 = cpjArray2[i].grg()).gtz() == null || this.aaa((SFGUID)object2, this.gss(), cqc3.gru(), cpz2.gra(), cpz2.gtz()) == null) continue;
                this.aab((SFGUID)object2, this.gss(), cqc3.gru(), cpz2.gra(), cpz2.gtz());
            }
        }
    }

    private void gtk() {
        assert (this.Initialized);
        assert (this.qqj != null);
        assert (this.qqj.gdz() != null);
        if (this.qra) {
            this.gtp();
        }
        this.gtl();
        this.gto();
        this.aoa(false);
    }

    private void wxu() {
        cpo cpo2 = (cpo)this.qqw.get(this.GUID);
        if (cpo2 == null || cpo2.gsg() == null) {
            return;
        }
        cpf cpf2 = new cpf();
        cpf2.GUID = this.GUID;
        cpf2.ResourceType = this.qqj.getResourceType();
        cpf2.hdo = SFPaperdollConstants$LayerTypes.LAYER_SKIN;
        SFMeshItem[] sFMeshItemArray = cpo2.gsg();
        int n = 0;
        for (int i = 0; i < sFMeshItemArray.length; ++i) {
            if (sFMeshItemArray[i].grk() != SFMeshItem$MeshItemTypes.ATTACHED_MESHITEM) continue;
            this.aaa((cpb)cpf2, (cox)sFMeshItemArray[i]);
            ++n;
        }
        if (n > 0) {
            this.gtn();
            this.wxv();
        }
    }

    private void aaa(cpb cpb2, cox cox2) {
        assert (cpb2 != null);
        assert (cox2 != null);
        int n = cox2.grl() + 8;
        cqc cqc2 = (cqc)this.qqv.get(n);
        if (cqc2 == null) {
            nhv.aav(5, "SFPaperdollManagerClient", "checkAttachedMeshItem() No subsetmeshnode found for subset='" + SFPaperdollConstants.bhb(n) + "'");
            return;
        }
        SFPaperdollConstants$AttachedMeshPriorityLevels sFPaperdollConstants$AttachedMeshPriorityLevels = cqc2.guk();
        if (sFPaperdollConstants$AttachedMeshPriorityLevels != null) {
            if (sFPaperdollConstants$AttachedMeshPriorityLevels.getValue() > cox2.gqm().getValue()) {
                return;
            }
            if (sFPaperdollConstants$AttachedMeshPriorityLevels.getValue() < cox2.gqm().getValue()) {
                cqc2.gul();
            }
        }
        coy coy2 = new coy();
        coy2.bgy(cox2.grl());
        coy2.aab(cox2.grm());
        coy2.aab(cox2.gqm());
        coy2.anx(cox2.getAttachPointName());
        coy2.any(cox2.gqn());
        coy2.bwv(cox2.wxp());
        coy2.anz(false);
        int n2 = coy2.grv().length;
        for (int i = 0; i < n2; ++i) {
            cpj cpj2 = coy2.grv()[i];
            cpj2.aaa(cpb2);
            this.aaa(cpb2.ResourceType, cpj2);
        }
        cqc2.aab(coy2);
    }

    private void aaa(cov cov2, cqb cqb2) {
        assert (cov2 != null);
        assert (cqb2 != null);
        int n = cqb2.grl() + 8;
        cqc cqc2 = (cqc)this.qqv.get(n);
        if (cqc2 == null) {
            cqc2 = new cqc();
            cqc2.bgy(cqb2.grl());
            cqc2.aab(cqb2.grm());
            cqc2.aab(cqb2.gub());
            cqc2.aof(cqb2.guc());
            int n2 = cqc2.grv().length;
            for (int i = 0; i < n2; ++i) {
                cpj cpj2 = cqc2.grv()[i];
                cpj2.aaa(cov2);
                this.aaa(cov2.ResourceType, cpj2);
            }
            this.qqv.put(n, cqc2);
            return;
        }
        boolean bl = false;
        if (cqc2.guf().getValue() < cqb2.gub().getValue()) {
            bl = true;
        } else if (cqc2.guf().getValue() == cqb2.gub().getValue()) {
            bl = cqb2.gue() && !cqc2.aaa(cqb2);
        }
        if (bl) {
            cqc2.reset();
            cqc2.bgy(cqb2.grl());
            cqc2.aab(cqb2.grm());
            cqc2.aab(cqb2.gub());
            cqc2.aof(cqb2.guc());
            int n3 = cqc2.grv().length;
            for (int i = 0; i < n3; ++i) {
                cpj cpj3 = cqc2.grv()[i];
                cpj3.aaa(cov2);
                this.aaa(cov2.ResourceType, cpj3);
            }
        } else {
            cpj[] cpjArray = cqb2.grm();
            int n4 = cpjArray.length;
            for (int i = 0; i < n4; ++i) {
                int n5 = cpjArray[i].gra();
                cpj cpj4 = cqc2.bgz(n5);
                if (cpj4 == null || cpj4.gre().getValue() >= cpjArray[i].gre().getValue()) continue;
                if (!cqc2.aac(cpjArray[i])) {
                    // empty if block
                }
                cpjArray[i].aaa(cov2);
                this.aaa(cov2.ResourceType, cpjArray[i]);
            }
        }
    }

    private void aaa(coy coy2) {
        Object object;
        coz coz2 = new coz();
        coz2.AttachPointName = coy2.gqq();
        coz2.dho = this.MessageDelegator.kbu();
        coz2.qnh = this.MessageDelegator.kbu();
        cpb cpb2 = coy2.grw();
        int n = 0;
        if (cpb2 == null) {
            return;
        }
        if (cpb2 instanceof cpf) {
            object = (cpf)cpb2;
            n = ((cpf)object).ResourceType;
            coz2.hdo = ((cpf)object).hdo;
            this.qmi.aaa(coz2);
        } else {
            object = (cov)cpb2;
            n = ((cov)object).ResourceType;
            coz2.hdo = ((cpb)object).fnn();
            ((cov)object).gqg().aaa(coz2);
        }
        object = cjo.aac(SFMeshObjectConstants$MeshTypes.MESH_FOR_ITEM);
        ((SFObject)object).setGUID(coz2.dho);
        ((cjc)object).amr(coy2.gqr());
        ((cjc)object).ado(this.gst());
        ((cjc)object).aag(new nir());
        this.MessageDelegator.aaa((SFObject)object);
        cpj[] cpjArray = coy2.grv();
        dyw[] dywArray = new dyw[cpjArray.length];
        dyz[] dyzArray = new dyz[cpjArray.length];
        int n2 = cpjArray.length;
        for (int i = 0; i < n2; ++i) {
            cpi cpi2 = cpjArray[i].grf();
            dzc dzc2 = new dzc();
            dzc2.alc(coy2.gru());
            dzc2.bgu(cpi2.gra());
            dzc2.aar(cpi2.grd());
            dywArray[i] = dzc2;
            cpz cpz2 = cpjArray[i].grg();
            dyz dyz2 = new dyz();
            dyz2.alc(coy2.gru());
            dyz2.bgu(cpz2.gra());
            dyz2.aob(cpz2.gty());
            dyz2.setShaderName(cpz2.gtz());
            dyzArray[i] = dyz2;
            if (cpjArray[i].grh() == null) continue;
            SFGUID sFGUID = ((SFObject)object).getGUID();
            cqa cqa2 = this.aaa(cpb2.GUID, sFGUID, dyz2.grl(), dyz2.gra(), dyz2.gtz());
            if (cqa2 != null) {
                if (!(cpb2 instanceof cov)) continue;
                continue;
            }
            cqa2 = new cqa();
            cqa2.qoa = cpb2;
            cqa2.dho = sFGUID;
            cqa2.gpt = dyz2.grl();
            cqa2.qnt = dyz2.gra();
            cqa2.oia = dyz2.gtz();
            cqa2.nok = SFPaperdollConstants.anz(dyz2.gtz());
            this.aaa(cqa2);
            dyz2.aaa(cpjArray[i].grh().kfa());
        }
        this.qqt.aaa(coz2.dho, dywArray);
        this.qqt.aaa(coz2.dho, dyzArray);
        if (this.qqu == null) {
            nhv.aav(5, "SFPaperdollManagerClient", "createMeshObjectForMeshNode() No attachpointmap for '" + this.gsv() + "' - attached piece '" + coz2.AttachPointName + "' dropped.");
            return;
        }
        afk afk2 = (afk)this.qqu.get(coz2.AttachPointName);
        if (afk2 == null) {
            return;
        }
        this.qqt.aaa(coz2.qnh, this.gss(), coz2.dho, coy2.gru(), afk2, 0.0);
    }

    private void gtl() {
        Object object;
        Object[] objectArray;
        if (this.qms.isEmpty()) {
            if (this.qrc) {
                this.wxu();
            }
            return;
        }
        List list = null;
        for (cov cov2 : this.qms.values()) {
            if (!cov2.qmf || (objectArray = (Object[])this.qqw.get(cov2.GUID)) == null) continue;
            object = objectArray.gsg();
            int n = ((SFMeshItem[])object).length;
            block6: for (int i = 0; i < n; ++i) {
                switch (object[i].grk()) {
                    case ATTACHED_MESHITEM: {
                        SFMeshItem sFMeshItem = (cox)object[i];
                        if (((cox)sFMeshItem).gqo() == null) continue block6;
                        if (list == null) {
                            list = ner.dwb(2);
                        }
                        list.add(new Object[]{cov2, sFMeshItem});
                        continue block6;
                    }
                    case DUMMY_MESHITEM: {
                        continue block6;
                    }
                    case SUBSET_MESHITEM: {
                        SFMeshItem sFMeshItem = (cqb)object[i];
                        if (((cqb)sFMeshItem).gud() == null) continue block6;
                        this.aaa(cov2, (cqb)sFMeshItem);
                        continue block6;
                    }
                }
            }
        }
        if (list != null) {
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                objectArray = (Object[])list.get(i);
                object = (cov)objectArray[0];
                cox cox2 = (cox)objectArray[1];
                this.aaa((cpb)object, cox2);
            }
            this.gtn();
            this.wxv();
        }
    }

    private void wxv() {
        int n = rkx.aci(this.qqv);
        if (rkx.anl(this.cnof, n)) {
            this.gsy();
        }
        this.cnof = n;
    }

    private int gtm() {
        if (ResourceTree.adz(this.gsw(), SFResourceConstants.ufd) && !this.wxw()) {
            return 1;
        }
        return 4;
    }

    private boolean wxw() {
        cpo cpo2 = (cpo)this.qqw.get(this.GUID);
        if (cpo2 == null) {
            return false;
        }
        SFMeshItem[] sFMeshItemArray = cpo2.gsg();
        if (sFMeshItemArray == null) {
            return false;
        }
        for (int i = 0; i < sFMeshItemArray.length; ++i) {
            String string;
            if (!sFMeshItemArray[i].grq() || (string = ((cqb)sFMeshItemArray[i]).guc()) == null || string.equalsIgnoreCase("NULL")) continue;
            return true;
        }
        return false;
    }

    private void gtn() {
        int n = 8;
        cqc cqc2 = (cqc)this.qqv.get(n);
        if (cqc2 == null) {
            return;
        }
        if (!cqc2.gui()) {
            return;
        }
        List list = cqc2.guh();
        if (list != null) {
            SFPaperdollConstants$AttachedMeshPriorityLevels sFPaperdollConstants$AttachedMeshPriorityLevels = cqc2.guk();
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                coy coy2 = (coy)iterator.next();
                if (sFPaperdollConstants$AttachedMeshPriorityLevels.getValue() <= coy2.gqp().getValue()) continue;
                iterator.remove();
            }
        }
    }

    private void aoa(boolean bl) {
        cpo cpo2 = (cpo)this.qqw.get(this.GUID);
        if (cpo2 == null) {
            return;
        }
        SFMeshItem[] sFMeshItemArray = cpo2.gsg();
        int n = sFMeshItemArray.length;
        for (int i = 0; i < n; ++i) {
            cqc cqc2;
            int n2;
            cqc cqc3;
            if (!sFMeshItemArray[i].grq()) continue;
            cqb cqb2 = (cqb)sFMeshItemArray[i];
            if (bl) {
                cpf cpf2 = new cpf();
                cpf2.GUID = this.GUID;
                cpf2.ResourceType = this.qqj.getResourceType();
                cpf2.hdo = SFPaperdollConstants$LayerTypes.LAYER_SKIN;
                cqc3 = new cqc();
                cqc3.bgy(cqb2.grl());
                cqc3.aab(cqb2.grm());
                cqc3.aab(cqb2.gub());
                cqc3.aof(cqb2.guc());
                int n3 = cqc3.grv().length;
                for (n2 = 0; n2 < n3; ++n2) {
                    cpj cpj2 = cqc3.grv()[n2];
                    cpj2.aaa(cpf2.gqx());
                    this.aaa(cpf2.ResourceType, cpj2);
                }
                n2 = sFMeshItemArray[i].grl() + 4;
                this.qqv.put(n2, cqc3);
                n3 = sFMeshItemArray[i].grl() + 8;
                this.qqv.put(n3, cqc3.guj());
                continue;
            }
            int n4 = sFMeshItemArray[i].grl() + 4;
            cqc3 = (cqc)this.qqv.get(n4);
            if (cqc3 == null || (cqc2 = (cqc)this.qqv.get(n2 = sFMeshItemArray[i].grl() + 8)) == null) continue;
            this.qqv.put(sFMeshItemArray[i].grl(), cqc2);
            this.qqv.put(n2, cqc3.guj());
        }
    }

    private void gto() {
        SFGUID sFGUID;
        Object object;
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        cqc cqc2 = null;
        cqc cqc3 = null;
        int n6 = this.gtm();
        for (int i = 0; i < n6; ++i) {
            int n7;
            int n8;
            Object object2;
            Object object3;
            Integer n9 = new Integer(i);
            cqc2 = (cqc)this.qqv.get(n9);
            if (cqc2 == null) {
                ++n;
            }
            if ((cqc3 = (cqc)this.qqv.get(object = new Integer(i + 8))) == null) {
                ++n2;
                continue;
            }
            boolean bl = false;
            boolean bl2 = false;
            if (this.qrc) {
                object3 = cqc3.gug();
                if (!(object3 == null || ((String)object3).equalsIgnoreCase("NULL") || cqc2 != null && ((String)object3).equalsIgnoreCase(cqc2.gug()))) {
                    bl = true;
                } else {
                    bl2 = true;
                }
            } else if (cqc2 == null) {
                bl = true;
            } else if (cqc2.guf().getValue() != cqc3.guf().getValue()) {
                bl = true;
            } else if (cqc2.guf().getValue() == cqc3.guf().getValue()) {
                if (cqc2.aaa(cqc3)) {
                    bl2 = true;
                } else {
                    bl = true;
                }
            } else {
                assert (false);
                bl2 = true;
            }
            if (bl) {
                this.qqt.aaa(this.gss(), true, cqc3.gru(), cqc3.gug(), true);
                this.aaa(cqc3, cqc2, true);
                ++n3;
            } else if (bl2) {
                this.aaa(cqc3, cqc2, false);
                ++n4;
            }
            if (cqc2 == null) {
                object3 = cqc3.guh();
                if (object3 == null) continue;
                int n10 = object3.size();
                for (int j = 0; j < n10; ++j) {
                    object2 = (coy)object3.get(j);
                    this.aaa((coy)object2);
                    ++n5;
                }
                continue;
            }
            if (bl) {
                object3 = cqc2.guh();
                if (object3 != null) {
                    coz coz2 = null;
                    for (int j = 0; j < object3.size(); ++j) {
                        object2 = (coy)object3.get(j);
                        cpb cpb2 = ((cpk)object2).grw();
                        if (cpb2 == null) continue;
                        if (cpb2 instanceof cpf) {
                            var19_31 = (cpf)cpb2;
                            coz2 = this.qmi.aaa(((coy)object2).gqq(), ((cpf)var19_31).hdo);
                            if (coz2 == null) continue;
                            this.qmi.aab(coz2);
                            this.MessageDelegator.bel(coz2.qnh);
                        } else {
                            var19_31 = (cov)cpb2;
                            coz2 = ((cov)var19_31).gqg().aaa(((coy)object2).gqq(), var19_31.fnn());
                            if (coz2 == null) continue;
                            ((cov)var19_31).gqg().aab(coz2);
                            this.MessageDelegator.bel(coz2.qnh);
                        }
                        this.qqt.aaa(coz2.qnh, this.gss(), coz2.dho, coz2.AttachPointName, 0.0);
                        this.qqt.aar(coz2.dho, ((coy)object2).gqr());
                    }
                }
                if ((object3 = cqc3.guh()) != null) {
                    int n11 = object3.size();
                    for (int j = 0; j < n11; ++j) {
                        object2 = (coy)object3.get(j);
                        this.aaa((coy)object2);
                    }
                }
                this.gsy();
                continue;
            }
            object3 = cqc2.guh();
            List list = cqc3.guh();
            coy coy2 = null;
            object2 = null;
            if (object3 != null) {
                n8 = object3.size();
                for (n7 = 0; n7 < n8; ++n7) {
                    cpb cpb3;
                    coy2 = (coy)object3.get(n7);
                    if (list != null && list.contains(coy2) || (cpb3 = coy2.grw()) == null) continue;
                    if (cpb3 instanceof cpf) {
                        var21_34 = (cpf)cpb3;
                        object2 = this.qmi.aaa(coy2.gqq(), ((cpf)var21_34).hdo);
                        if (object2 == null) continue;
                        this.qmi.aab((coz)object2);
                        this.MessageDelegator.bel(((coz)object2).qnh);
                    } else {
                        var21_34 = (cov)cpb3;
                        object2 = ((cov)var21_34).gqg().aaa(coy2.gqq(), var21_34.fnn());
                        if (object2 == null) continue;
                        ((cov)var21_34).gqg().aab((coz)object2);
                        this.MessageDelegator.bel(((coz)object2).qnh);
                    }
                    this.qqt.aar(((coz)object2).dho, coy2.gqr());
                }
            }
            if (list == null) continue;
            n8 = list.size();
            for (n7 = 0; n7 < n8; ++n7) {
                coy2 = (coy)list.get(n7);
                if (object3 != null && object3.contains(coy2)) continue;
                this.aaa(coy2);
            }
        }
        Integer n12 = new Integer(8);
        cqc cqc4 = (cqc)this.qqv.get(n12);
        if (cqc4 != null) {
            boolean bl = true;
            if (cqc4.guf().getValue() == SFPaperdollConstants$SubsetMeshPriorityLevels.HEAD_FULL_HELMET.getValue()) {
                bl = false;
            } else {
                object = cqc4.guk();
                if (object != null) {
                    bl = ((SFPaperdollConstants$AttachedMeshPriorityLevels)((Object)object)).getValue() <= SFPaperdollConstants$AttachedMeshPriorityLevels.HEAD_ROBE_HOOD.getValue();
                }
            }
            this.qqj.any(bl);
        }
        if (n > 0 && this.qqj.gdz() != null && (sFGUID = this.qqj.gdz().getGUID()) != null && !sFGUID.equals(this.cnog)) {
            this.cnog = sFGUID;
            boolean bl = n3 + n4 > 0;
            nhv.aav(4, "SFPaperdollManagerClient", "updateAppearance() " + (bl ? "dressed " : "could NOT dress ") + (this.qrc ? "NPC " : "") + String.valueOf(this.qqj.getGUID()) + " body " + sFGUID.toOutString() + ": " + n + " new subset(s), " + n3 + " mesh change(s), " + n4 + " re-skin(s), " + n5 + " attached piece(s)" + (String)(n2 > 0 ? ", " + n2 + " subset(s) with NO meshnode" : ""));
        }
    }

    private void aaa(cpf cpf2, cqc cqc2) {
        assert (cpf2 != null);
        assert (cqc2 != null);
        cpp cpp2 = new cpp(cpf2.ResourceType);
        cpo cpo2 = (cpo)this.qqk.get(cpp2);
        if (cpo2 == null) {
            return;
        }
        SFMeshItem[] sFMeshItemArray = cpo2.gsg();
        int n = sFMeshItemArray.length;
        block4: for (int i = 0; i < n; ++i) {
            switch (sFMeshItemArray[i].grk()) {
                case ATTACHED_MESHITEM: {
                    int n2;
                    SFMeshItem sFMeshItem = (cox)sFMeshItemArray[i];
                    cpj[] cpjArray = new coy();
                    cpjArray.bgy(sFMeshItem.grl());
                    cpjArray.aab(sFMeshItem.grm());
                    cpjArray.aab(((cox)sFMeshItem).gqm());
                    cpjArray.anx(((cox)sFMeshItem).getAttachPointName());
                    cpjArray.any(((cox)sFMeshItem).gqn());
                    cpjArray.anz(true);
                    for (n2 = 0; n2 < cpjArray.grv().length; ++n2) {
                        cpj cpj2 = cpjArray.grv()[n2];
                        cpj2.aaa(cpf2.gqx());
                        this.aaa(cpf2.ResourceType, cpj2);
                    }
                    cqc2.aab((coy)cpjArray);
                    continue block4;
                }
                case DUMMY_MESHITEM: {
                    int n2;
                    SFMeshItem sFMeshItem = (cpd)sFMeshItemArray[i];
                    cpj[] cpjArray = sFMeshItemArray[i].grm();
                    for (n2 = 0; n2 < cpjArray.length; ++n2) {
                        int n3 = cpjArray[n2].gra();
                        cpj cpj3 = cqc2.bgz(n3);
                        cpj3.aac(cpjArray[n2].grf().grc());
                        cpj3.aab(cpjArray[n2].grg().gua());
                        cpj3.aaa(cpf2.gqx());
                        this.aaa(cpf2.ResourceType, cpj3);
                    }
                    continue block4;
                }
            }
        }
    }

    private void gtp() {
        cpp cpp2 = new cpp(this.gsw());
        cpo cpo2 = (cpo)this.qqk.get(cpp2);
        if (cpo2 == null) {
            return;
        }
        cqb cqb2 = (cqb)cpo2.aaa(SFMeshItem$MeshItemTypes.SUBSET_MESHITEM, 0);
        if (cqb2 == null) {
            return;
        }
        cpf cpf22 = new cpf();
        cpf22.GUID = this.GUID;
        cpf22.ResourceType = this.gsw();
        cpf22.hdo = SFPaperdollConstants$LayerTypes.LAYER_SKIN;
        cqc cqc2 = new cqc();
        cqc2.bgy(cqb2.grl());
        cqc2.aab(cqb2.grs());
        cqc2.aab(cqb2.gub());
        cqc2.aof(cqb2.guc());
        int n = cqc2.grv().length;
        for (int i = 0; i < n; ++i) {
            cpj cpj2 = cqc2.grv()[i];
            cpj2.aaa(cpf22.gqx());
            this.aaa(cpf22.ResourceType, cpj2);
        }
        for (cpf cpf22 : this.qmt.values()) {
            assert (cpf22.GUID != null);
            this.aaa(cpf22, cqc2);
        }
        this.qqv.put(4, cqc2);
        this.qqv.put(8, cqc2.guj());
    }

    private void aac(SFColorRGBA sFColorRGBA) {
        cqc cqc2;
        Object object;
        int n;
        assert (sFColorRGBA != null);
        this.gsx = sFColorRGBA;
        if (!this.Initialized) {
            return;
        }
        this.qqz = true;
        cqc cqc3 = (cqc)this.qqv.get(4);
        if (cqc3 == null) {
            return;
        }
        if ((cqc3.guh() == null || cqc3.guh().isEmpty()) && this.qqj.getResourceType() != SFResourceConstants.ueu) {
            return;
        }
        List list = cqc3.guh();
        if (list != null) {
            n = list.size();
            for (int i = 0; i < n; ++i) {
                coy coy2 = (coy)list.get(i);
                cpj[] cpjArray = coy2.grv();
                int n2 = cpjArray.length;
                for (int j = 0; j < n2; ++j) {
                    object = (cpf)cpjArray[j].gri();
                    if (!SFPaperdollConstants$LayerTypes.isHairLayer(((cpf)object).hdo)) continue;
                    this.aaa(((cpf)object).ResourceType, cpjArray[j]);
                }
            }
        }
        if ((cqc2 = (cqc)this.qqv.get(0)) == null) {
            return;
        }
        if (this.qqj.getResourceType() == SFResourceConstants.ueu) {
            cpj[] cpjArray = cqc2.grv();
            int n3 = cpjArray.length;
            for (int i = 0; i < n3; ++i) {
                String string = cpjArray[i].grg().gtz();
                if (!SFPaperdollConstants.aob(string)) continue;
                this.aaa(this.qqj.getResourceType(), cpjArray[i]);
                cpz cpz2 = cpjArray[i].grg();
                object = this.aaa(cpjArray[i].gri().GUID, this.gss(), 0, cpz2.gra(), cpz2.gtz());
                if (object == null) {
                    nhv.aav(5, "SFPaperdollManagerClient", "setHairColor() Could not find shadermapping to update materialvalues for.");
                    continue;
                }
                this.qqt.aaa(((cqa)object).dho, ((cqa)object).gpt, ((cqa)object).qnt, cpjArray[i].grh().kfa());
            }
        }
        if (cqc2.guh() == null) {
            return;
        }
        if (cqc2.guh().isEmpty()) {
            return;
        }
        list = cqc2.guh();
        int n4 = list.size();
        for (n = 0; n < n4; ++n) {
            coy coy3 = (coy)list.get(n);
            cpj[] cpjArray = coy3.grv();
            int n5 = cpjArray.length;
            for (int i = 0; i < n5; ++i) {
                cpz cpz3;
                SFGUID sFGUID;
                cqa cqa2;
                cpb cpb2 = cpjArray[i].gri();
                if (!(cpb2 instanceof cpf)) continue;
                cpf cpf2 = (cpf)cpb2;
                if (!SFPaperdollConstants$LayerTypes.isHairLayer(cpf2.hdo)) continue;
                this.aaa(cpf2.ResourceType, cpjArray[i]);
                coz coz2 = this.qmi.aaa(coy3.gqq(), cpf2.hdo);
                if (coz2 == null || (cqa2 = this.aaa(cpf2.GUID, sFGUID = coz2.dho, 0, (cpz3 = cpjArray[i].grg()).gra(), cpz3.gtz())) == null) continue;
                this.qqt.aaa(cqa2.dho, cqa2.gpt, cqa2.qnt, cpjArray[i].grh().kfa());
            }
        }
    }

    private void aab(SFColorRGBA sFColorRGBA) {
        cpf cpf2;
        int n;
        int n2;
        cpj[] cpjArray;
        cqc cqc2;
        int n3;
        int n4;
        assert (sFColorRGBA != null);
        this.gsy = sFColorRGBA;
        if (!this.Initialized) {
            return;
        }
        this.qqz = true;
        for (n4 = 0; n4 < 4; ++n4) {
            n3 = n4 + 4;
            cqc2 = (cqc)this.qqv.get(n3);
            if (cqc2 == null) {
                return;
            }
            cpjArray = cqc2.grv();
            n2 = cpjArray.length;
            for (n = 0; n < n2; ++n) {
                cpf2 = (cpf)cpjArray[n].gri();
                if (cpf2.hdo == SFPaperdollConstants$LayerTypes.LAYER_FACIAL_VARIATION) {
                    this.aaa(cpf2.ResourceType, cpjArray[n]);
                    continue;
                }
                if (cpf2.hdo != SFPaperdollConstants$LayerTypes.LAYER_SKIN) continue;
                this.aaa(cpf2.ResourceType, cpjArray[n]);
            }
        }
        for (n4 = 0; n4 < 4; ++n4) {
            n3 = n4;
            cqc2 = (cqc)this.qqv.get(n3);
            if (cqc2 == null) {
                return;
            }
            cpjArray = cqc2.grv();
            n2 = cpjArray.length;
            for (n = 0; n < n2; ++n) {
                if (!(cpjArray[n].gri() instanceof cpf)) continue;
                cpf2 = (cpf)cpjArray[n].gri();
                if (cpf2.hdo != SFPaperdollConstants$LayerTypes.LAYER_FACIAL_VARIATION && cpf2.hdo != SFPaperdollConstants$LayerTypes.LAYER_SKIN || cpjArray[n].grh() == null) continue;
                this.aaa(cpf2.ResourceType, cpjArray[n]);
                cpz cpz2 = cpjArray[n].grg();
                cqa cqa2 = this.aaa(cpf2.GUID, this.gss(), n3, cpz2.gra(), cpz2.gtz());
                if (cqa2 == null) continue;
                this.qqt.aaa(cqa2.dho, cqa2.gpt, cqa2.qnt, cpjArray[n].grh().kfa());
            }
        }
    }

    private void aaa(int n, cpj cpj2) {
        assert (n > 0);
        assert (cpj2 != null);
        assert (cpj2.gri() != null);
        assert (cpj2.gri().GUID != null);
        String string = cpj2.grg().gtz();
        SFPaperdollConstants$ShaderParams[] sFPaperdollConstants$ShaderParamsArray = SFPaperdollConstants.aak(n, string);
        if (sFPaperdollConstants$ShaderParamsArray == null) {
            return;
        }
        dyy dyy2 = new dyy();
        int n2 = sFPaperdollConstants$ShaderParamsArray.length;
        block6: for (int i = 0; i < n2; ++i) {
            switch (sFPaperdollConstants$ShaderParamsArray[i]) {
                case DURABILITY: {
                    continue block6;
                }
                case HAIR_COLOR: {
                    assert (cpj2.gri() instanceof cpf);
                    assert (this.gsx != null);
                    dyy2.aab(this.gsx.getVector4());
                    continue block6;
                }
                case PAIN_SKIN: {
                    assert (cpj2.gri() instanceof cpf);
                    float f = 1.0f;
                    float f2 = this.bhd(352);
                    int n3 = SFAttributeTypes.aan(352, 2);
                    float f3 = this.bhd(n3);
                    if (f3 == 0.0f) continue block6;
                    f = f2 / f3;
                    nmh nmh2 = dyy2.key();
                    if (nmh2 == null) {
                        nmh2 = new nmh();
                        dyy2.aaa(nmh2);
                    }
                    nmh2.x = f;
                    continue block6;
                }
                case SKIN_COLOR: {
                    assert (cpj2.gri() instanceof cpf);
                    assert (this.gsy != null);
                    dyy2.aab(this.gsy.getVector4());
                    continue block6;
                }
            }
        }
        cpj2.aaa(dyy2);
    }

    private void gtq() {
        assert (this.Initialized);
        assert (!this.qqz);
        int n = this.gtm();
        for (int i = 0; i < n; ++i) {
            int n2 = i;
            cqc cqc2 = (cqc)this.qqv.get(n2);
            if (cqc2 == null) {
                return;
            }
            n2 = 4 + i;
            cqc cqc3 = (cqc)this.qqv.get(n2);
            if (cqc3 == null) {
                return;
            }
            this.aaa(cqc2, true);
            this.aaa(cqc3, false);
        }
        this.gtr();
    }

    protected void aab(cov cov2, cox cox2) {
        if (!cov2.qmf) {
            return;
        }
        cpa cpa2 = cov2.gqg();
        if (cpa2 == null) {
            return;
        }
        cpo cpo2 = (cpo)this.qqw.get(cov2.GUID);
        if (cpo2 == null) {
            return;
        }
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = cpo2.gsj();
        cox2.qmh = cov2.qmh == null || cov2.qmh.equals("") ? "" : cov2.qmh;
        coz coz2 = cpa2.aaa(cox2.getAttachPointName(), sFPaperdollConstants$LayerTypes);
        if (coz2 == null) {
            return;
        }
        cpj[] cpjArray = cox2.grm();
        for (int i = 0; i < cpjArray.length; ++i) {
            int n = cpjArray[i].gra();
            this.qqt.aaa(coz2.dho, cox2.grl(), n, cox2.qmh);
        }
    }

    protected void gtr() {
        if (this.qms.isEmpty()) {
            return;
        }
        for (cov cov2 : this.qms.values()) {
            cpo cpo2;
            if (!cov2.qmf || !SFResourceConstants.bvh(cov2.ResourceType) || (cpo2 = (cpo)this.qqw.get(cov2.GUID)) == null) continue;
            SFMeshItem[] sFMeshItemArray = cpo2.gsg();
            int n = sFMeshItemArray.length;
            block6: for (int i = 0; i < n; ++i) {
                switch (sFMeshItemArray[i].grk()) {
                    case ATTACHED_MESHITEM: {
                        SFMeshItem sFMeshItem = (cox)sFMeshItemArray[i];
                        cov cov3 = ((cox)sFMeshItem).gqo();
                        if (cov3 == null) continue block6;
                        this.aab(cov3, (cox)sFMeshItem);
                        continue block6;
                    }
                    case DUMMY_MESHITEM: {
                        continue block6;
                    }
                    case SUBSET_MESHITEM: {
                        SFMeshItem sFMeshItem = (cqb)sFMeshItemArray[i];
                        cov cov3 = ((cqb)sFMeshItem).gud();
                        if (cov3 == null) continue block6;
                        this.aab(cov2, (cqb)sFMeshItem);
                        continue block6;
                    }
                }
            }
        }
    }

    protected void aab(cov cov2, cqb cqb2) {
        if (!cov2.qmf) {
            return;
        }
        if (cov2.qmh == cqb2.qmh) {
            return;
        }
        cqb2.qmh = cov2.qmh == null || cov2.qmh.equals("") ? "" : cov2.qmh;
        if (this.qqj == null || this.qqj.gdz() == null) {
            return;
        }
        SFGUID sFGUID = this.qqj.gdz().getGUID();
        cpj[] cpjArray = cqb2.grm();
        for (int i = 0; i < cpjArray.length; ++i) {
            int n = cpjArray[i].gra();
            this.qqt.aaa(sFGUID, cqb2.grl(), n, cqb2.qmh);
        }
    }

    public List gts() {
        ArrayList<cpv> arrayList = new ArrayList<cpv>();
        if (this.qms == null) {
            return arrayList;
        }
        for (cov cov2 : this.qms.values()) {
            if (cov2 == null || !cov2.qmf || !SFResourceConstants.bvh(cov2.ResourceType)) continue;
            arrayList.add(new cpv(cov2.GUID, cov2.ResourceType));
        }
        return arrayList;
    }

    public String bvl(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        if (this.qri != null && this.qri.containsKey(sFGUID)) {
            return (String)this.qri.get(sFGUID);
        }
        if (this.qms == null) {
            return null;
        }
        cov cov2 = (cov)this.qms.get(sFGUID);
        return cov2 != null ? cov2.qmh : null;
    }

    public void aaa(SFGUID sFGUID, SFColorRGBA sFColorRGBA, boolean bl) {
        if (sFColorRGBA == null || this.qms == null) {
            return;
        }
        if (this.qri == null) {
            this.qri = new HashMap();
        }
        ArrayList arrayList = new ArrayList(this.qms.values());
        int n = arrayList.size();
        for (int i = 0; i < n; ++i) {
            cov cov2 = (cov)arrayList.get(i);
            if (cov2 == null || !cov2.qmf || !SFResourceConstants.bvh(cov2.ResourceType) || sFGUID != null && !sFGUID.equals(cov2.GUID)) continue;
            if (!this.qri.containsKey(cov2.GUID)) {
                this.qri.put(cov2.GUID, cov2.qmh);
            }
            float f = SFResourceConstants.bqt(cov2.ResourceType) ? 1.0f : 0.0f;
            cov2.qmh = cpt.aaa(cov2.qmh, sFColorRGBA, f, bl);
        }
        this.gsy();
    }

    public void gtt() {
        if (this.qri == null || this.qri.isEmpty()) {
            this.qri = null;
            return;
        }
        if (this.qms != null) {
            for (cov cov2 : this.qms.values()) {
                if (cov2 == null || !this.qri.containsKey(cov2.GUID)) continue;
                cov2.qmh = (String)this.qri.get(cov2.GUID);
            }
        }
        this.qri = null;
        this.gsy();
    }

    private static String aaa(String string, SFColorRGBA sFColorRGBA, float f, boolean bl) {
        Object object;
        Object object2 = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f);
        Object object3 = new SFColorRGBA(0.0f, 0.0f, 0.0f, 0.0f);
        float f2 = 0.0f;
        float f3 = 0.0f;
        if (string != null && !string.equals("")) {
            SFColorRGBA sFColorRGBA2;
            object = string.split(";");
            if (((String[])object).length > 0 && (sFColorRGBA2 = SFColorRGBA.parseColorRGBA_NoException(object[0])) != null) {
                object2 = sFColorRGBA2;
            }
            if (((String[])object).length > 1) {
                try {
                    f2 = Float.parseFloat(object[1]);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            if (((String[])object).length > 2 && (sFColorRGBA2 = SFColorRGBA.parseColorRGBA_NoException((String)object[2])) != null) {
                object3 = sFColorRGBA2;
            }
            if (((Object)object).length > 3) {
                try {
                    f3 = Float.parseFloat((String)object[3]);
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
        object = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, f);
        if (bl) {
            object3 = object;
            f3 = 1.0f;
        } else {
            object2 = object;
            f2 = 1.0f;
        }
        return ((SFColorRGBA)object2).toStringSimple() + ";" + f2 + ";" + ((SFColorRGBA)object3).toStringSimple() + ";" + f3;
    }

    private void aaa(coy coy2, boolean bl) {
        assert (coy2 != null);
        cpj[] cpjArray = coy2.grv();
        int n = cpjArray.length;
        for (int i = 0; i < n; ++i) {
            if (cpjArray[i].grh() == null) continue;
            cpf cpf2 = (cpf)cpjArray[i].gri();
            this.aaa(cpf2.ResourceType, cpjArray[i]);
            coz coz2 = this.qmi.aaa(coy2.gqq(), cpf2.hdo);
            if (coz2 == null) continue;
            SFGUID sFGUID = coz2.dho;
            cpz cpz2 = cpjArray[i].grg();
            cqa cqa2 = this.aaa(cpf2.GUID, sFGUID, coy2.gru(), cpz2.gra(), cpz2.gtz());
            if (cqa2 == null || !bl) continue;
            this.qqt.aaa(cqa2.dho, cqa2.gpt, cqa2.qnt, cpjArray[i].grh().kfa());
        }
    }

    private void aaa(cqc cqc2, boolean bl) {
        assert (cqc2 != null);
        cpj[] cpjArray = cqc2.grv();
        int n = cpjArray.length;
        for (int i = 0; i < n; ++i) {
            if (cpjArray[i].grh() == null) continue;
            cpf cpf2 = (cpf)cpjArray[i].gri();
            this.aaa(cpf2.ResourceType, cpjArray[i]);
            cpz cpz2 = cpjArray[i].grg();
            cqa cqa2 = this.aaa(cpf2.GUID, this.gss(), cqc2.gru(), cpz2.gra(), cpz2.gtz());
            if (cqa2 == null || !bl) continue;
            this.qqt.aaa(cqa2.dho, cqa2.gpt, cqa2.qnt, cpjArray[i].grh().kfa());
        }
        List list = cqc2.guh();
        if (list != null) {
            int n2 = list.size();
            for (n = 0; n < n2; ++n) {
                this.aaa((coy)list.get(n), bl);
            }
        }
    }

    private void aaa(cqa cqa2) {
        if (cqa2 == null) {
            return;
        }
        if (this.aaa(cqa2.fto(), cqa2.dho, cqa2.gpt, cqa2.qnt, cqa2.oia) != null) {
            return;
        }
        this.qqx.add(cqa2);
    }

    private cqa aaa(SFGUID sFGUID, SFGUID sFGUID2, int n, int n2, String string) {
        assert (this.Initialized);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (string != null);
        int n3 = this.qqx.size();
        for (int i = 0; i < n3; ++i) {
            cqa cqa2 = (cqa)this.qqx.get(i);
            if (!sFGUID.equals(cqa2.fto()) || !sFGUID2.equals(cqa2.dho) || n != cqa2.gpt || n2 != cqa2.qnt || !string.equalsIgnoreCase(cqa2.oia)) continue;
            return cqa2;
        }
        return null;
    }

    private void aab(SFGUID sFGUID, SFGUID sFGUID2, int n, int n2, String string) {
        assert (this.Initialized);
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (string != null);
        Iterator iterator = this.qqx.iterator();
        while (iterator.hasNext()) {
            cqa cqa2 = (cqa)iterator.next();
            if (!sFGUID.equals(cqa2.fto()) || !sFGUID2.equals(cqa2.dho) || n != cqa2.gpt || n2 != cqa2.qnt || !string.equalsIgnoreCase(cqa2.oia)) continue;
            iterator.remove();
            return;
        }
    }
}

