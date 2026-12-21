// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFStateObjectManager;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class alg
extends cgf
implements cgj,
dxe {
    public static final double erk = 5.0;
    public static final double erl = 1.0;
    public static final int erm = 1;
    public static final int ern = 3;
    private final agx ero;
    private final ahc erp;
    private final awm erq;
    private final SFStateObjectManager err;
    private ako dmx = null;
    private Map ers = ner.rzk();
    private Map ert = ner.rzk();
    private List eru = ner.dwb(20);
    private List erv = ner.rzj();
    private List erw = ner.rzj();
    private LinkedList erx = ner.rzo();
    private List ery = ner.rzj();
    private List erz = ner.rzj();
    private static int ekp = 1;

    public alg() {
        this.ero = new agx(this);
        this.erp = new ahc(this);
        this.erq = new awm(this);
        this.err = new SFStateObjectManager();
    }

    public final ahc bik() {
        return this.erp;
    }

    public final SFStateObjectManager bil() {
        return this.err;
    }

    public final ako bim() {
        return this.dmx;
    }

    public final void aab(ako ako2) {
        this.dmx = ako2;
    }

    public final void aig(int n) {
        ekp = n;
    }

    public final int bin() {
        return ekp;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.erx.isEmpty()) {
            Iterator iterator = this.erx.iterator();
            while (iterator.hasNext()) {
                alh alh2 = (alh)iterator.next();
                SFGUID sFGUID = alh2.dfc.aej();
                if (this.aet(sFGUID) != null || this.agb(sFGUID)) {
                    iterator.remove();
                    this.receiveMessage(alh2.dfc);
                    continue;
                }
                ++alh2.esb;
                if (alh2.esb <= 50) continue;
                nhv.aav(5, "SFWorldStateManager", "doTick() Expiring " + String.valueOf(alh2.dfc));
                iterator.remove();
            }
        }
        this.bio();
        this.bip();
        this.aan(sFGameTime.TotalTime);
        this.biq();
    }

    public awk aet(SFGUID sFGUID) {
        return this.err.aet(sFGUID);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.erp.aaa(this.MessageDelegator);
        this.ero.setGUID(net.bozi);
        this.MessageDelegator.aaa(this.ero);
    }

    public final boolean agb(SFGUID sFGUID) {
        if (this.erv.isEmpty()) {
            return false;
        }
        int n = this.erv.size();
        for (int i = 0; i < n; ++i) {
            SFObject sFObject = (SFObject)this.erv.get(i);
            if (!sFObject.getGUID().equals(sFGUID)) continue;
            return true;
        }
        return false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block0 : switch (sFMessageBase.kov()) {
            case 768: {
                gnk gnk2 = (gnk)sFMessageBase;
                if (gnk2.llq() != 1280) {
                    return;
                }
                this.aaa(gnk2);
                break;
            }
            case 12032: {
                this.aaa((hec)sFMessageBase);
                break;
            }
            case 20992: {
                this.erp.aaa((feu)sFMessageBase);
                break;
            }
            default: {
                switch (sFMessageBase.kor()) {
                    case 13063: {
                        this.aaa((gsd)sFMessageBase);
                        break block0;
                    }
                    case 13064: {
                        this.aaa((gsh)sFMessageBase);
                        break block0;
                    }
                    case 16652: {
                        this.aaa((feq)sFMessageBase);
                        break block0;
                    }
                    case 21249: {
                        this.aaa((gsp)sFMessageBase);
                        break block0;
                    }
                }
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 270: {
                lzy lzy2 = (lzy)sFMiddlewareMessage;
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        switch (gxy2.akci) {
            case 11065: {
                break;
            }
            case 11009: {
                break;
            }
        }
    }

    private void aaa(gnk gnk2) {
        switch (gnk2.kor()) {
            case 770: {
                gnp gnp2 = (gnp)gnk2;
                awc awc2 = this.agc(gnp2.RelationGUID);
                if (awc2 != null) {
                    this.agf(awc2.cci());
                    break;
                }
                if (this.ero.acq(gnp2.RelationGUID)) {
                    this.ero.acr(gnp2.RelationGUID);
                    break;
                }
                Iterator iterator = this.ery.iterator();
                while (iterator.hasNext()) {
                    auo auo2 = (auo)iterator.next();
                    if (!auo2.cci().equals(gnp2.RelationGUID)) continue;
                    iterator.remove();
                    return;
                }
                break;
            }
            case 774: {
                gnh gnh2 = (gnh)gnk2;
                aub aub2 = (aub)this.erq.aaa(SFStateObjectConstants$StateObjectTypes.ANIMATED_FRAME_RELATION, gnh2.hlj());
                aub2.amu(37);
                aub2.amv(gnh2.RelationType);
                aub2.aiq(gnh2.llg());
                aub2.air(gnh2.llh());
                aub2.aex(gnh2.llj());
                aub2.alc(gnh2.grl());
                aub2.aby(gnh2.amx());
                aub2.abq(gnh2.lll());
                aub2.abr(gnh2.llm());
                aub2.aev(gnh2.lln());
                this.ery.add(aub2);
                break;
            }
            case 775: {
                gni gni2 = (gni)gnk2;
                avs avs2 = (avs)this.erq.aaa(SFStateObjectConstants$StateObjectTypes.OBJECT_TO_OBJECT_RELATION, gni2.hlj());
                avs2.amu(37);
                avs2.amv(gni2.RelationType);
                avs2.aiq(gni2.llg());
                avs2.air(gni2.llh());
                avs2.aex(gni2.llj());
                avs2.amo(gni2.llo());
                avs2.amp(gni2.llp());
                avs2.afd(gni2.isCollider());
                avs2.abu(gni2.getDeltaPos());
                avs2.aac(gni2.getDeltaRot());
                this.ery.add(avs2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(feq feq2) {
        if (feq2.rjq <= 0) {
            return;
        }
        switch (feq2.rjq) {
            case 3: {
                this.err.aer(feq2.eer);
                break;
            }
            case 7: {
                this.err.bgc();
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(gsd gsd2) {
        if (gsd2.hjp == null) {
            return;
        }
        if (gsd2.ajth == null) {
            return;
        }
        if (this.err.aes(gsd2.hjp)) {
            awk awk2 = this.err.aet(gsd2.hjp);
            return;
        }
        SFSpecialEffectConfig sFSpecialEffectConfig = gsd2.ajth;
        rmz.aaa(gsd2.hjp, sFSpecialEffectConfig.SpecialEffectType, sFSpecialEffectConfig.TargetPosition, sFSpecialEffectConfig.PowerRadius);
        if (!this.err.aes(sFSpecialEffectConfig.TargetObjectGUID)) {
            if (this.agb(sFSpecialEffectConfig.TargetObjectGUID)) {
                this.aac(sFSpecialEffectConfig.TargetObjectGUID, gsd2);
            }
            return;
        }
        awj awj2 = this.erq.aaa(gsd2.hjp, gsd2.ajth);
        if (awj2 == null) {
            return;
        }
        awj2.aab(this);
        awj2.amx(0);
        boolean bl = this.err.aaa(awj2);
        if (!bl) {
            return;
        }
        this.dmx.aab(awj2);
    }

    private void aaa(gsh gsh2) {
        if (gsh2.hjp == null) {
            return;
        }
        rmz.bwm(gsh2.hjp);
        awk awk2 = this.err.aev(gsh2.hjp);
        if (awk2 == null) {
            return;
        }
        this.dmx.aag(awk2);
    }

    private void aaa(gsp gsp2) {
        if (gsp2.eer == null) {
            return;
        }
        awk awk2 = this.err.aet(gsp2.eer);
        if (awk2 == null) {
            if (this.agb(gsp2.eer)) {
                this.aac(gsp2.eer, gsp2);
                return;
            }
            return;
        }
        switch (gsp2.afnn) {
            case 1: {
                if (awk2.ccl() == gsp2.gyw) {
                    return;
                }
                awk2.afe(gsp2.gyw);
                break;
            }
            case 2: {
                if (gsp2.ajtr == null || gsp2.ajtr.length == 0) {
                    return;
                }
                int[] nArray = gsp2.ajtr;
                for (int i = 0; i < nArray.length; ++i) {
                    awk2.amy(nArray[i]);
                }
                break;
            }
            case 3: {
                if (gsp2.ajtr == null || gsp2.ajtr.length == 0) {
                    return;
                }
                int[] nArray = gsp2.ajtr;
                for (int i = 0; i < nArray.length; ++i) {
                    awk2.ana(nArray[i]);
                }
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(hec hec2) {
        if (hec2.kor() == 12047) {
            hel hel2 = (hel)hec2;
            awc awc2 = this.err.aey(hel2.RelationGUID);
            if (awc2 == null) {
                return;
            }
            awc2.aaa(hec2, ekp);
        } else {
            awk awk2 = this.err.aet(hec2.aej());
            if (awk2 == null) {
                if (this.agb(hec2.aej())) {
                    this.aac(hec2.aej(), hec2);
                } else {
                    if (!(hec2 instanceof hdz) && !(hec2 instanceof hej)) {
                        nhv.aav(4, "SFWorldStateManager", "handleUpdateMessage() Received a message from object " + String.valueOf(hec2.aej()) + " without a stateobject.");
                        nhv.aav(4, "SFWorldStateManager", "handleUpdateMessage() Postponing " + String.valueOf(hec2));
                    }
                    alh alh2 = new alh(this);
                    alh2.esb = 0;
                    alh2.dfc = hec2;
                    this.erx.add(alh2);
                }
            } else {
                awk2.aaa(hec2, ekp);
            }
        }
    }

    private void bio() {
        if (this.erv.isEmpty()) {
            return;
        }
        Iterator iterator = this.erv.iterator();
        while (iterator.hasNext()) {
            SFObject sFObject = (SFObject)iterator.next();
            if (sFObject.isCleanedUp()) {
                iterator.remove();
                continue;
            }
            boolean bl = true;
            if (sFObject instanceof bps) {
                bl = false;
            } else if (sFObject instanceof dww) {
                bl = false;
            } else if (sFObject instanceof cjc) {
                cjc cjc2 = (cjc)sFObject;
                if (cjc2.isReadyToRun()) {
                    if (this.erw.contains(cjc2.getGUID())) {
                        this.erw.remove(cjc2.getGUID());
                    }
                } else {
                    if (this.erw.contains(cjc2.getGUID())) continue;
                    this.erw.add(cjc2.getGUID());
                    continue;
                }
            }
            iterator.remove();
            if (!bl) continue;
            if (sFObject instanceof dyr) {
                this.aaa((dyr)sFObject);
                continue;
            }
            this.aaf(sFObject);
        }
    }

    private void bip() {
        if (this.ery.isEmpty()) {
            return;
        }
        boolean bl = false;
        boolean bl2 = false;
        boolean bl3 = false;
        boolean bl4 = false;
        Iterator iterator = this.ery.iterator();
        while (iterator.hasNext()) {
            auo auo2 = (auo)iterator.next();
            if (this.GUID.getNodeID() != auo2.ccb().getNodeID()) {
                iterator.remove();
                continue;
            }
            awk awk2 = this.aet(auo2.ccb());
            if (awk2 == null) {
                bl = false;
                bl2 = this.agb(auo2.ccb());
            } else {
                if (!(awk2 instanceof avo)) {
                    iterator.remove();
                    continue;
                }
                bl = true;
                bl2 = true;
            }
            awk2 = this.aet(auo2.ccc());
            if (awk2 == null) {
                bl3 = false;
                bl4 = this.GUID.getNodeID() != auo2.ccc().getNodeID() ? false : this.agb(auo2.ccc());
            } else {
                if (!(awk2 instanceof avo)) {
                    iterator.remove();
                    continue;
                }
                bl3 = true;
            }
            if (bl && bl3) {
                this.aac(auo2);
                iterator.remove();
                continue;
            }
            if (bl2 && bl4) continue;
            this.ero.aaa(auo2, !bl2, !bl4);
            iterator.remove();
        }
    }

    private void biq() {
        if (this.erz.isEmpty()) {
            return;
        }
        int n = this.erz.size();
        for (int i = 0; i < n; ++i) {
            SFObject sFObject = (SFObject)this.erz.get(i);
            if (sFObject instanceof dyr) {
                if (!this.err.aew(sFObject.getGUID())) continue;
                this.agf(sFObject.getGUID());
                continue;
            }
            if (this.err.aes(sFObject.getGUID())) {
                this.aag(sFObject);
                continue;
            }
            if (!this.erw.contains(sFObject.getGUID())) continue;
            this.erw.remove(sFObject.getGUID());
        }
        this.erz.clear();
    }

    public final void aaa(auo auo2) {
        if (auo2 == null) {
            return;
        }
        this.aac(auo2);
    }

    public void aaa(awk awk2, int n) {
        if (!this.aah(awk2.cci(), n)) {
            return;
        }
        this.aaj(awk2.cci(), n);
    }

    public void aab(awk awk2, int n) {
        if (this.aah(awk2.cci(), n)) {
            return;
        }
        this.aai(awk2.cci(), n);
    }

    public final void aaa(SFGUID sFGUID, avf avf2) {
        assert (sFGUID != null);
        assert (avf2 != null);
        Set set2 = avf2.cct().keySet();
        if (set2.isEmpty()) {
            return;
        }
        for (akh akh2 : set2) {
            SFGUID sFGUID2 = net.acu(net.boyz, sFGUID.getNodeID());
            guw guw2 = (guw)this.MessageDelegator.aap(21762, this.GUID, sFGUID2);
            guw2.eeq = akh2.eja;
            guw2.ajev = new SFGUID[]{sFGUID};
            guw2.ees = null;
            guw2.eex = true;
            this.MessageDelegator.abd(guw2);
        }
    }

    public final void aab(SFGUID sFGUID, avf avf2) {
        assert (sFGUID != null);
        assert (avf2 != null);
        Set set2 = avf2.cct().keySet();
        if (set2.isEmpty()) {
            return;
        }
        for (akh akh2 : set2) {
            SFGUID sFGUID2 = net.acu(net.boyz, sFGUID.getNodeID());
            gvd gvd2 = (gvd)this.MessageDelegator.aap(21764, this.GUID, sFGUID2);
            gvd2.eeq = akh2.eja;
            gvd2.ajev = new SFGUID[]{sFGUID};
            gvd2.ajxu = null;
            gvd2.eex = true;
            gvd2.odg = avf2.cci();
            this.MessageDelegator.abd(gvd2);
        }
    }

    public final void aai(awk awk2) {
        if (awk2.ccl()) {
            return;
        }
        this.dmx.aah(awk2);
    }

    private void aac(SFGUID sFGUID, SFMessageBase sFMessageBase) {
        assert (sFGUID != null);
        assert (sFMessageBase != null);
        List list = (List)this.ers.get(sFGUID);
        if (list == null) {
            list = ner.dwb(2);
            this.ers.put(sFGUID, list);
        }
        list.add(sFMessageBase);
    }

    private void aaj(awk awk2) {
        assert (awk2 != null);
        List list = (List)this.ers.get(awk2.cci());
        if (list == null) {
            return;
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            SFMessageBase sFMessageBase = (SFMessageBase)iterator.next();
            if (sFMessageBase instanceof hec) {
                this.aaa((hec)sFMessageBase);
            } else if (sFMessageBase instanceof gsp) {
                this.aaa((gsp)sFMessageBase);
            } else if (sFMessageBase instanceof gsd) {
                this.aaa((gsd)sFMessageBase);
            }
            iterator.remove();
        }
        this.ers.remove(awk2.cci());
    }

    private void aaf(SFObject sFObject) {
        assert (sFObject != null);
        awk awk2 = this.erq.aah(sFObject);
        if (awk2 == null) {
            return;
        }
        awk2.aab(this);
        awk2.amx(0);
        boolean bl = this.err.aaa(awk2);
        if (!bl) {
            return;
        }
        this.aaj(awk2);
        this.dmx.aaf(awk2);
    }

    private void aag(SFObject sFObject) {
        assert (sFObject != null);
        awk awk2 = this.err.aev(sFObject.getGUID());
        if (awk2 == null) {
            return;
        }
        this.aak(awk2);
        this.agg(awk2.cci());
        this.ers.remove(awk2.cci());
        this.dmx.aag(awk2);
    }

    public final awc agc(SFGUID sFGUID) {
        return this.err.aey(sFGUID);
    }

    public final List agd(SFGUID sFGUID) {
        return this.err.aex(sFGUID);
    }

    public final List age(SFGUID sFGUID) {
        return this.err.afa(sFGUID);
    }

    private void aac(awc awc2) {
        assert (awc2 != null);
        awc2.aab(this);
        awc2.amx(0);
        boolean bl = this.err.aaa(awc2);
        if (!bl) {
            return;
        }
        this.aaj(awc2);
        this.dmx.aaf(awc2);
    }

    private void aaa(int n, SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        awc awc2 = this.erq.aab(n, sFGUID, sFGUID2, sFGUID3);
        assert (awc2 != null);
        this.aac(awc2);
    }

    private void aaa(dyr dyr2) {
        assert (dyr2 != null);
        awc awc2 = (awc)this.erq.aah(dyr2);
        if (awc2 == null) {
            return;
        }
        this.aac(awc2);
    }

    private void aak(awk awk2) {
        awc awc2;
        SFGUID sFGUID;
        int n;
        List list = this.age(awk2.cci());
        if (list != null && !list.isEmpty()) {
            n = 0;
            while (n < list.size()) {
                sFGUID = (SFGUID)list.get(n);
                awc2 = this.agc(sFGUID);
                if (awc2 instanceof auo) {
                    this.agf(sFGUID);
                    continue;
                }
                ++n;
            }
        }
        if ((list = this.agd(awk2.cci())) != null && !list.isEmpty()) {
            n = 0;
            while (n < list.size()) {
                sFGUID = (SFGUID)list.get(n);
                awc2 = this.agc(sFGUID);
                if (awc2 instanceof auo) {
                    this.agf(sFGUID);
                    continue;
                }
                ++n;
            }
        }
    }

    private void agf(SFGUID sFGUID) {
        awc awc2 = this.err.aey(sFGUID);
        if (awc2 == null) {
            return;
        }
        this.err.aab(awc2);
        this.ers.remove(awc2.cci());
        this.dmx.aag(awc2);
    }

    public boolean aah(SFGUID sFGUID, int n) {
        List list = (List)this.ert.get(sFGUID);
        if (list == null) {
            return false;
        }
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            ahl ahl2 = (ahl)list.get(i);
            if (ahl2.dhv != n) continue;
            return true;
        }
        return false;
    }

    private void aai(SFGUID sFGUID, int n) {
        ahl ahl2 = null;
        if (this.eru.size() > 0) {
            ahl2 = (ahl)this.eru.remove(0);
            ahl2.reset();
        } else {
            ahl2 = new ahl();
            this.eru.add(new ahl());
        }
        List list = (List)this.ert.get(sFGUID);
        if (list == null) {
            list = ner.dwb(2);
            this.ert.put(sFGUID, list);
        }
        ahl2.dhv = n;
        ahl2.dhw = this.MessageDelegator.fcs().TotalTime + 5.0;
        list.add(ahl2);
    }

    private void aan(double d) {
        if (this.ert.isEmpty()) {
            return;
        }
        Iterator iterator = this.ert.entrySet().iterator();
        if (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            SFGUID sFGUID = (SFGUID)entry.getKey();
            List list = (List)entry.getValue();
            assert (!list.isEmpty());
            this.aaa(sFGUID, list, d);
            if (list.isEmpty()) {
                iterator.remove();
            }
            return;
        }
    }

    private void aaa(SFGUID sFGUID, List list, double d) {
        if (this.ert.isEmpty()) {
            return;
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            ahl ahl2 = (ahl)iterator.next();
            if (!(ahl2.dhw <= d)) continue;
            iterator.remove();
            awk awk2 = this.aet(sFGUID);
            if (awk2 != null) {
                awk2.alg(ahl2.dhv);
            }
            ahl2.reset();
            this.eru.add(ahl2);
        }
    }

    private void aaj(SFGUID sFGUID, int n) {
        List list = (List)this.ert.get(sFGUID);
        if (list == null) {
            return;
        }
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            ahl ahl2 = (ahl)list.get(i);
            if (ahl2.dhv != n) continue;
            list.remove(i);
            ahl2.reset();
            this.eru.add(ahl2);
            if (list.isEmpty()) {
                this.ert.remove(sFGUID);
            }
            return;
        }
    }

    private void agg(SFGUID sFGUID) {
        List list = (List)this.ert.remove(sFGUID);
        if (list == null) {
            return;
        }
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            ahl ahl2 = (ahl)iterator.next();
            iterator.remove();
            ahl2.reset();
            this.eru.add(ahl2);
        }
    }

    @Override
    public SFMessageBase aaf(SFMessageBase sFMessageBase) {
        return sFMessageBase;
    }

    @Override
    public SFMessageBase aag(SFMessageBase sFMessageBase) {
        return sFMessageBase;
    }

    @Override
    public boolean aab(SFObject sFObject) {
        return true;
    }

    @Override
    public void aac(SFObject sFObject) {
        int n;
        assert (sFObject != null);
        assert (sFObject.getGUID() != null);
        if (!sFObject.isInitialized()) {
            // empty if block
        }
        if (sFObject.getObjectType() < 0) {
            return;
        }
        if (sFObject instanceof dyr) {
            if (this.err.aew(sFObject.getGUID())) {
                awc awc2 = this.err.aey(sFObject.getGUID());
                return;
            }
        } else if (this.err.aes(sFObject.getGUID())) {
            awk awk2 = this.err.aet(sFObject.getGUID());
            return;
        }
        if (this.agb(sFObject.getGUID())) {
            awk awk3 = this.err.aet(sFObject.getGUID());
            return;
        }
        if (SFDarkfallConfig.sah() && !SFDarkfallConfig.dwp(n = sFObject.getGUID().getNodeID())) {
            return;
        }
        this.erv.add(sFObject);
    }

    @Override
    public void aad(SFObject sFObject) {
        if (SFDarkfallConfig.sah() && sFObject.getGUID().getNodeID() != this.GUID.getNodeID()) {
            return;
        }
        this.erz.add(sFObject);
    }

    @Override
    public boolean aae(SFObject sFObject) {
        return true;
    }

    @Override
    public void aab(dxg dxg2) {
    }
}

