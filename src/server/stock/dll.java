// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$ProgressTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$RelationTypes;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo$LocationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dll
extends knc {
    private final ltk euM;
    private hkj euN = null;
    private cnt ld = null;
    private lbg ee = null;
    private kyz euO = null;
    private agq euP = null;
    private bxn euQ = null;
    private cqu bis = null;
    private eyh euR = null;
    private dsi euS = null;
    private eaj euT = null;
    private boolean le = false;
    private dy euU = null;
    private SFGUID euV = null;
    private SFGUID euW = null;
    private boolean euX = false;
    private Map euY;
    private dhl euZ = null;
    private ksn eva = null;
    private gmy evb = null;
    private double evc = 0.0;
    private final Map ei = new EnumMap(SFPaperdollConstants$LayerTypes.class);
    private static final int eb = 14612;

    public dll() {
        super(false);
        this.euM = new ltk(this);
        this.euQ = new bxn(this);
        this.bis = new cqu(this.acE);
        this.euR = new eyh(this);
        this.euZ = new dhl(this);
        this.eva = new ksn(this);
    }

    @Override
    public final lmp eQ() {
        return this.euM;
    }

    public final hkj aqG() {
        return this.euN;
    }

    @Override
    public final exn eR() {
        return this.ld;
    }

    @Override
    public final void a(exn exn2) {
        this.ld = (cnt)exn2;
    }

    @Override
    public final ked ED() {
        return this.ee;
    }

    @Override
    public final void a(ked ked2) {
        this.ee = (lbg)ked2;
    }

    public final kyz aqH() {
        return this.euO;
    }

    public final agq aqI() {
        return this.euP;
    }

    @Override
    public final bxn aqJ() {
        return this.euQ;
    }

    public final cqu aqK() {
        return this.bis;
    }

    public final eyh aqL() {
        return this.euR;
    }

    @Override
    public final boolean eS() {
        return this.le;
    }

    public final void r(boolean bl2) {
        this.le = bl2;
        if (this.le) {
            this.euN = new hkj(this);
            this.euM.QB().bhr();
        }
    }

    public final dy aqM() {
        return this.euU;
    }

    public final void a(dy dy2) {
        this.euU = dy2;
    }

    @Override
    public void cleanUp() {
        if (this.euO != null) {
            this.MessageDelegator.bv(this.euO.getGUID());
            this.euO = null;
        }
        if (this.euZ != null) {
            this.MessageDelegator.bv(this.euZ.getGUID());
            this.euZ = null;
        }
        if (this.eva != null) {
            this.MessageDelegator.bv(this.eva.getGUID());
            this.eva = null;
        }
        if (this.euT != null) {
            this.euT.cleanUp();
            this.euT = null;
        }
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.bis.A(sFGameTime);
    }

    @Override
    public void initialize() {
        int n2;
        super.initialize();
        this.euM.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.euM);
        this.euZ.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.euZ);
        this.eva.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.eva);
        if (this.le) {
            n2 = !this.eCn.bGl() ? 1 : 0;
            ((kui)this.acE).aq(n2 != 0);
            this.euP = new agq();
            this.euP.setGUID(this.MessageDelegator.DT());
            this.euP.a(this);
            this.MessageDelegator.a(this.euP);
            this.euQ.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.euQ);
        }
        if (!hip.bqy()) {
            this.euO = new kyz();
            this.euO.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.euO);
        }
        if (this.le) {
            n2 = this.atT().asv();
            bvd.my = bvd.k(this.GUID, n2);
            this.evb = new gmy(this);
        }
        this.euT = new eaj(this);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 282: {
                this.a((hsk)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void a(hsk hsk2) {
        switch (hsk2.iE) {
            case 1: {
                hsk2.iyp = "" + hip.acL.ordinal();
                hsk2.OH = true;
                hsk2.hD(hsk2.cC());
                hsk2.l(this.getGUID());
                this.MessageDelegator.b(hsk2);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caF()) {
            case 4864: {
                if (this.euP == null) {
                    return;
                }
                this.euP.receiveMessage(sFMessageBase);
                return;
            }
            case 16384: {
                if (this.ee == null) {
                    return;
                }
                this.ee.receiveMessage(sFMessageBase);
                return;
            }
        }
        switch (sFMessageBase.caC()) {
            case 2823: {
                this.a((fsc)sFMessageBase);
                break;
            }
            case 2822: {
                this.a((eit)sFMessageBase);
                break;
            }
            case 5121: {
                this.euM.receiveMessage(sFMessageBase);
                break;
            }
            case 2569: {
                this.euP.receiveMessage(sFMessageBase);
                break;
            }
            case 9241: {
                this.a((fnw)sFMessageBase);
                break;
            }
            case 7686: {
                this.a((aey)sFMessageBase);
                break;
            }
            case 26636: {
                this.a((ahl)sFMessageBase);
                break;
            }
            case 12808: {
                if (this.euQ != null && this.euQ.YB() != null) {
                    sFMessageBase.hD(this.euQ.YB());
                    this.MessageDelegator.w(sFMessageBase);
                    break;
                }
                dkh.c(5, "SFPlayerObjectClient", "receiveMessage() Cannot relay SFCharacterProgressMessage to listener.");
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(dfi dfi2) {
        switch (dfi2.caC()) {
            case 16648: {
                if (this.evb == null) break;
                this.evb.a(dfi2);
                break;
            }
            default: {
                super.a(dfi2);
            }
        }
    }

    private void a(aey aey2) {
        switch (aey2.Type) {
            case 1: {
                this.c(aey2);
                break;
            }
            case 2: {
                this.d(aey2);
                break;
            }
            case 3: {
                this.aqO();
                break;
            }
            case 4: {
                this.b(aey2);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    public boolean aqN() {
        if (this.MessageDelegator == null) {
            return false;
        }
        return this.MessageDelegator.yx().TotalTime - this.evc < 1.0;
    }

    private void a(ahl ahl2) {
        if (this.atF() == null || !this.atF().QI()) {
            this.bu().k(ahl2.Position, ahl2.Rotation);
            this.evc = this.MessageDelegator.yx().TotalTime;
        }
    }

    private void b(aey aey2) {
        if (!this.euX) {
            return;
        }
        Map map2 = this.ee.bYh();
        this.euY = kvs.cgz();
        for (Map.Entry object2 : map2.entrySet()) {
            this.euY.put(object2.getKey(), ((kts)object2.getValue()).cgk());
        }
        Object object3 = new SFColorRGBA(this.ee.bYk());
        hro hro2 = new hro();
        hro2.Color = object3;
        hro2.br = SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR;
        this.euY.put(hro2.br, hro2);
        object3 = new SFColorRGBA(this.ee.bYj());
        hro hro3 = new hro();
        hro3.Color = object3;
        hro3.br = SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR;
        this.euY.put(hro3.br, hro3);
        object3 = (gfw)this.MessageDelegator.a(7688, this.GUID, aey2.cC());
        ((gfw)object3).ei = new HashMap(this.euY);
        ((gfw)object3).TQ = 1;
        this.MessageDelegator.w((SFMessageBase)object3);
    }

    private void c(aey aey2) {
        if (this.ee != null) {
            this.ee.kUa = true;
        }
        if (this.euX) {
            return;
        }
        this.euX = true;
        Map map2 = this.ee.bYh();
        this.euY = kvs.cgz();
        for (Map.Entry object2 : map2.entrySet()) {
            this.euY.put(object2.getKey(), ((kts)object2.getValue()).cgk());
        }
        Object object3 = new SFColorRGBA(this.ee.bYk());
        hro hro2 = new hro();
        hro2.Color = object3;
        hro2.br = SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR;
        this.euY.put(hro2.br, hro2);
        object3 = new SFColorRGBA(this.ee.bYj());
        hro hro3 = new hro();
        hro3.Color = object3;
        hro3.br = SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR;
        this.euY.put(hro3.br, hro3);
        object3 = (gfw)this.MessageDelegator.a(7688, this.GUID, aey2.cC());
        ((gfw)object3).TQ = 1;
        ((gfw)object3).ei = new HashMap(this.euY);
        this.MessageDelegator.w((SFMessageBase)object3);
    }

    private void d(aey aey2) {
        kts kts2;
        if (!this.euX) {
            return;
        }
        this.euX = false;
        Map map2 = this.ee.bYh();
        for (Map.Entry entry : map2.entrySet()) {
            kts2 = (kts)entry.getValue();
            this.d(kts2.ResourceType, kts2.br);
        }
        for (Map.Entry entry : this.euY.entrySet()) {
            vk vk2;
            kts2 = (kts)entry.getValue();
            if (kts2.br == SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR) {
                vk2 = new vk();
                vk2.tj = 3;
                vk2.TY = ((hro)kts2).Color;
                this.ee.c(vk2);
                continue;
            }
            if (kts2.br == SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR) {
                vk2 = new vk();
                vk2.tj = 2;
                vk2.TY = ((hro)kts2).Color;
                this.ee.c(vk2);
                continue;
            }
            this.c(kts2.ResourceType, kts2.br);
        }
        this.euY.clear();
        this.ei.clear();
        if (this.ee != null) {
            this.ee.kUa = false;
        }
    }

    private void aqO() {
        kts kts2;
        if (!this.euX) {
            return;
        }
        Map map2 = this.ee.bYh();
        for (Map.Entry entry : map2.entrySet()) {
            kts2 = (kts)entry.getValue();
            this.d(kts2.ResourceType, kts2.br);
        }
        for (Map.Entry entry : this.euY.entrySet()) {
            vk vk2;
            kts2 = (kts)entry.getValue();
            if (kts2.br == SFPaperdollConstants$LayerTypes.LAYER_SKIN_COLOR) {
                vk2 = new vk();
                vk2.tj = 3;
                vk2.TY = ((hro)kts2).Color;
                this.ee.c(vk2);
                continue;
            }
            if (kts2.br == SFPaperdollConstants$LayerTypes.LAYER_HAIR_COLOR) {
                vk2 = new vk();
                vk2.tj = 2;
                vk2.TY = ((hro)kts2).Color;
                this.ee.c(vk2);
                continue;
            }
            this.c(kts2.ResourceType, kts2.br);
        }
    }

    private void a(fnw fnw2) {
        if (fnw2.bt == lmr.lnP) {
            if (fnw2.FO == 1) {
                this.c(fnw2.ResourceType, this.getLayerType(fnw2.ResourceType));
            } else if (fnw2.FO == 2) {
                this.d(fnw2.ResourceType, this.getLayerType(fnw2.ResourceType));
            } else if (fnw2.FO == 3) {
                vk vk2 = new vk();
                vk2.tj = 2;
                vk2.TY = fnw2.Color;
                this.ee.c(vk2);
            } else if (fnw2.FO == 4) {
                vk vk3 = new vk();
                vk3.tj = 3;
                vk3.TY = fnw2.Color;
                this.ee.c(vk3);
            } else {
                dkh.c(5, this.getClass().getSimpleName(), "changeVisualFeature() : Function not supported!");
            }
        } else {
            dkh.c(5, this.getClass().getSimpleName(), "changeVisualFeature() : Something is wrong!");
            assert (false);
        }
    }

    private void c(int n2, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (n2 > 0);
        assert (sFPaperdollConstants$LayerTypes != null);
        if (!ResourceTree.isDescendant(n2, lft.laO)) {
            return;
        }
        kts kts2 = (kts)this.ei.get((Object)sFPaperdollConstants$LayerTypes);
        if (kts2 != null) {
            this.d(kts2.ResourceType, sFPaperdollConstants$LayerTypes);
        }
        kts2 = new kts();
        kts2.ResourceType = n2;
        kts2.br = sFPaperdollConstants$LayerTypes;
        this.ei.put(sFPaperdollConstants$LayerTypes, kts2);
        hlv hlv2 = new hlv();
        hlv2.tj = 14612;
        hlv2.aGI = 1;
        hlv2.ResourceType = kts2.ResourceType;
        this.ee.c(hlv2);
    }

    private void d(int n2, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        assert (n2 > 0);
        assert (sFPaperdollConstants$LayerTypes != null);
        if (!ResourceTree.isDescendant(n2, lft.laO)) {
            return;
        }
        kts kts2 = (kts)this.ei.remove((Object)sFPaperdollConstants$LayerTypes);
        if (kts2 == null) {
            return;
        }
        hlv hlv2 = new hlv();
        hlv2.tj = 14612;
        hlv2.aGI = 4;
        hlv2.ResourceType = kts2.ResourceType;
        this.ee.c(hlv2);
    }

    private SFPaperdollConstants$LayerTypes getLayerType(int n2) {
        cex cex2 = (cex)ResourceTree.pi(n2);
        if (cex2 == null) {
            return null;
        }
        return cex2.zr();
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        this.MessageDelegator.bv(this.euM.getGUID());
        if (this.le) {
            this.MessageDelegator.bv(this.euP.getGUID());
            this.MessageDelegator.bv(this.euQ.getGUID());
        }
        if (this.euV != null) {
            this.aqS();
        }
        if (this.euW != null) {
            this.aqT();
        }
    }

    @Override
    public final void e(boolean bl2) {
        if (this.euO == null) {
            return;
        }
        cgz cgz2 = this.euO.ciI();
        if (cgz2 != null) {
            cgz2.e(bl2);
        }
    }

    private void a(fsc fsc2) {
        if (!this.le) {
            return;
        }
        if (fsc2.aVW() == null) {
            return;
        }
        if (fsc2.getDeltaRotation() == null) {
            return;
        }
        if (fsc2.aVX() == null) {
            return;
        }
        if (this.bu() == null) {
            return;
        }
        this.euM.a(fsc2.aVW(), fsc2.getDeltaRotation(), fsc2.aVX());
    }

    private void og(int n2) {
        block0 : switch (n2) {
            case 1: {
                keb keb2 = this.acE.LI();
                if (keb2.bXY()) {
                    if (keb2.bXK() != 2) break;
                    switch (keb2.bXI()) {
                        case 2: {
                            this.acE.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STRAIGHTENED);
                            break block0;
                        }
                        case 3: {
                            this.acE.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LEANING_LEFT);
                            break block0;
                        }
                    }
                    return;
                }
                this.acE.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LEANING_LEFT);
                break;
            }
            case 2: {
                keb keb3 = this.acE.LI();
                if (keb3.bXY()) {
                    if (keb3.bXK() != 2) break;
                    switch (keb3.bXI()) {
                        case 1: {
                            this.acE.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STRAIGHTENED);
                            break block0;
                        }
                        case 3: {
                            this.acE.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LEANING_RIGHT);
                            break block0;
                        }
                    }
                    return;
                }
                this.acE.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LEANING_RIGHT);
                break;
            }
            case 3: {
                this.acE.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STRAIGHTENED);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(eit eit2) {
        if (eit2.JK <= 0) {
            dkh.c(5, "SFPlayerObjectClient", "handleObjectStateChangedMessage() ModeType is invalid.");
            return;
        }
        if (eit2.NF <= 0) {
            dkh.c(5, "SFPlayerObjectClient", "handleObjectStateChangedMessage() ModeValue is invalid.");
            return;
        }
        switch (eit2.JK) {
            case 2: {
                this.og(eit2.NF);
                break;
            }
            case 5: {
                this.oh(eit2.NF);
                break;
            }
            default: {
                dkh.c(5, "SFPlayerObjectClient", "handleObjectStateChangedMessage() Invalid modetype provided: " + eit2.JK);
                return;
            }
        }
    }

    private void oh(int n2) {
        assert (!this.ServerObject);
        assert (this.le);
        keb keb2 = this.acE.LI();
        if (keb2.aYH() == n2) {
            dkh.c(5, "SFPlayerObjectClient", "handlePostureModeChanged() OS.PostureMode == NewPostureMode == '" + keb2.bXQ() + "'");
            return;
        }
        if (keb2.Xa() || keb2.bXY()) {
            dkh.c(5, "SFPlayerObjectClient", "handlePostureModeChanged() Can't change posturemode when attached or mounted.");
            dkh.c(5, "SFPlayerObjectClient", "handlePostureModeChanged() NewPostureMode='" + this.acE.LI().bXQ() + "'");
            return;
        }
        switch (n2) {
            case 3: {
                if (this.euN != null && this.euN.brS()) {
                    return;
                }
                this.euM.cF(n2);
                break;
            }
            case 6: {
                this.euM.cF(n2);
                break;
            }
            default: {
                dkh.c(5, "SFPlayerObjectClient", "handlePostureModeChanged() Invalid posturemode provided: " + n2);
                return;
            }
        }
    }

    @Override
    protected final void aqP() {
        int n2;
        if (!this.Initialized) {
            return;
        }
        hiv hiv2 = (hiv)this.MessageDelegator.aKm().bkz().br(bvd.cWV);
        hiv2.bqS();
        int n3 = this.eCn.fmA;
        if (n3 > 0) {
            n2 = lji.a(n3, SFSkillConstants$RelationTypes.DEFAULT_WEAPON_SKILL);
            if (n2 > 0) {
                evf evf2 = (evf)this.HM.jm(n2);
                if (evf2 == null && Xl.isDescendant(n2, arc.aRR)) {
                    fcv fcv2;
                    big big2 = (big)hsj.bvK().pi(n2);
                    List list = hsj.bvK().a((fcv)big2, true);
                    Iterator iterator = list.iterator();
                    while (iterator.hasNext() && (evf2 = (evf)this.HM.jm((fcv2 = (fcv)iterator.next()).getType())) == null) {
                    }
                }
                if (evf2 == null) {
                    return;
                }
                this.euR.b(evf2);
            }
            ((kui)this.acE).d(this.eCn.Mb, this.eCn.ahJ);
        } else {
            this.euR.b(null);
            ((kui)this.acE).ql();
        }
        if (this.le) {
            n2 = !this.eCn.bGl() ? 1 : 0;
            ((kui)this.acE).aq(n2 != 0);
            int n4 = this.acE.LI().bXK();
            this.ap(7, n4);
        }
    }

    @Override
    public void a(exf exf2, boolean bl2) {
        switch (exf2.getType()) {
            case 1344: {
                this.c(exf2);
                break;
            }
            case 1312: {
                ((kui)this.acE).a(exf2);
                break;
            }
            case 10496: {
                if (this.euZ == null) break;
                this.euZ.b(exf2);
                break;
            }
            case 10928: {
                if (this.eva == null) break;
                this.eva.d(exf2);
            }
        }
        super.a(exf2, bl2);
    }

    @Override
    public final void a(efr efr2, float f2) {
        switch (efr2.getType()) {
            case 352: {
                ((kui)this.acE).b(efr2, f2);
                if (this.ee == null) break;
                this.ee.cjR();
                break;
            }
            case 354: {
                if (this.ee == null) break;
                this.ee.cjR();
                break;
            }
            case 1504: 
            case 1506: {
                if (this.euQ == null || this.euQ.YB() == null) {
                    return;
                }
                if (!this.acE.LI().isAlive()) {
                    return;
                }
                this.euQ.b(SFSkillConstants$ProgressTypes.PROGRESS_BREATH, this.GUID);
            }
        }
        super.a(efr2, f2);
    }

    @Override
    public void b(biu biu2, int n2) {
        switch (biu2.getType()) {
            case 1296: {
                ((kui)this.acE).a(biu2, n2);
                break;
            }
            case 1136: {
                this.b(biu2);
                break;
            }
            case 10400: {
                this.HM.a(SFPhysicalObject$Aspects.ASPECT_SKILLS);
                break;
            }
            case 10912: {
                if (this.euT == null) break;
                this.euT.c(biu2);
            }
        }
        super.b(biu2, n2);
    }

    @Override
    protected final void b(enm enm2) {
        switch (enm2.tj) {
            case 4: {
                keb keb2 = ((jrt)enm2).jOK;
                if (this.le) {
                    this.acE.a(keb2);
                } else {
                    this.acE.LC().b(keb2);
                    this.i(keb2);
                }
                this.a(SFPhysicalObject$Aspects.ASPECT_OBJECT_STATE);
                break;
            }
            case 5: {
                int n2 = ((kyx)enm2).Value;
                if (this.le) {
                    return;
                }
                this.euM.QB().wP(n2);
                break;
            }
            case 6: {
                if (this.le || this.bu() == null) break;
                float f2 = ((fmq)enm2).ake;
                ((kzu)this.bu()).jP(f2);
                break;
            }
            default: {
                super.b(enm2);
            }
        }
    }

    @Override
    protected final void q() {
        biu biu2;
        exf exf2;
        super.q();
        if (this.le) {
            this.euM.bIP();
        }
        if (this.ee != null) {
            this.ee.bIP();
        }
        if (this.euO != null) {
            this.euO.a(this);
        }
        if ((exf2 = this.aup().pq(1344)) != null) {
            this.c(exf2);
        }
        if ((biu2 = this.aup().ju(1136)) != null) {
            this.b(biu2);
        }
        if ((biu2 = this.aup().ju(10912)) != null && this.euT != null) {
            this.euT.c(biu2);
        }
        if ((exf2 = this.aup().pq(10496)) != null && this.euZ != null) {
            this.euZ.b(exf2);
        }
        if ((exf2 = this.aup().pq(10928)) != null & this.eva != null) {
            this.eva.d(exf2);
        }
    }

    @Override
    protected final void eT() {
        super.eT();
        if (this.le && !this.isScheduledForRemoval()) {
            this.euM.bEA();
        }
        if (this.ee != null) {
            this.ee.ciJ();
        }
        if (this.euO != null) {
            this.euO.ciJ();
        }
    }

    public final void fq(boolean bl2) {
        if (bl2) {
            if (this.euV != null) {
                return;
            }
            biu biu2 = this.aup().ju(1136);
            this.b(biu2);
        } else if (this.euV != null) {
            this.aqS();
        }
    }

    public final void aqQ() {
        if (this.euV != null) {
            this.aqS();
            return;
        }
        biu biu2 = this.aup().ju(1136);
        this.b(biu2);
    }

    private void c(exf exf2) {
        assert (this.Initialized);
        boolean bl2 = exf2.getBooleanValue();
        if (bl2 && this.euW == null) {
            this.aqR();
        } else if (!bl2 && this.euW != null) {
            this.aqT();
        }
    }

    private void b(biu biu2) {
        assert (biu2 != null);
        SFPlayerAccessLevelType sFPlayerAccessLevelType = SFPlayerAccessLevelType.getAccessLevelType(biu2.NS());
        if (sFPlayerAccessLevelType == null) {
            return;
        }
        if (this.euV != null) {
            this.aqS();
        }
        if (sFPlayerAccessLevelType.isAdmin()) {
            this.oi(lut.lxZ);
        } else if (sFPlayerAccessLevelType.isGM()) {
            this.oi(lut.lya);
        }
    }

    private void ap(int n2, int n3) {
        assert (n2 > 0);
        assert (n3 > 0);
        if (!this.le) {
            return;
        }
        assert (this.euU != null);
        switch (n2) {
            case 3: {
                this.euU.w(n3);
                break;
            }
            case 7: {
                this.euU.I(n3);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void oi(int n2) {
        assert (this.euV == null);
        if (this.bu() == null) {
            return;
        }
        this.euV = this.MessageDelegator.bk(bvd.cZb);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZb);
        gmp2.SpecialEffectType = n2;
        gmp2.kl = this.euV;
        gmp2.TargetObjectGUID = this.bu().getGUID();
        gmp2.TargetPosition = this.bu().getPosition();
        this.MessageDelegator.w(gmp2);
    }

    private void aqR() {
        assert (this.euW == null);
        if (this.bu() == null) {
            return;
        }
        this.euW = this.MessageDelegator.bk(bvd.cZb);
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZb);
        gmp2.SpecialEffectType = lut.lxM;
        gmp2.kl = this.euW;
        gmp2.TargetObjectGUID = this.bu().getGUID();
        gmp2.TargetPosition = this.bu().getPosition();
        this.MessageDelegator.w(gmp2);
    }

    private void aqS() {
        assert (this.euV != null);
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.GUID, bvd.cZb);
        cvu2.eer = 1;
        cvu2.kl = this.euV;
        this.MessageDelegator.w(cvu2);
        this.euV = null;
    }

    private void aqT() {
        assert (this.euW != null);
        cvu cvu2 = (cvu)this.MessageDelegator.a(13058, this.GUID, bvd.cZb);
        cvu2.eer = 1;
        cvu2.kl = this.euW;
        this.MessageDelegator.w(cvu2);
        this.euW = null;
    }

    @Override
    public final void KD() {
        super.KD();
        int n2 = this.acE.LI().bBF();
        this.ap(3, n2);
    }

    @Override
    public final void cn(boolean bl2) {
        super.cn(bl2);
        int n2 = this.acE.LI().bBF();
        this.ap(3, n2);
    }

    @Override
    public final void KE() {
        super.KE();
        int n2 = this.acE.LI().bBF();
        this.ap(3, n2);
    }

    @Override
    public final void KF() {
        super.KF();
        int n2 = this.acE.LI().bBF();
        this.ap(3, n2);
    }

    @Override
    public final void aqU() {
        super.aqU();
        int n2 = this.acE.LI().bBF();
        this.ap(3, n2);
    }

    @Override
    public final void KH() {
        super.KH();
        int n2 = this.acE.LI().bBF();
        this.ap(3, n2);
    }

    @Override
    public void d(SFVector3 sFVector3) {
        assert (this.le);
        this.euM.bu(sFVector3);
        ((kui)this.acE).di(sFVector3.length());
        dsy dsy2 = this.aup().js(1488);
        if (dsy2 != null) {
            bkh bkh2 = (bkh)dsy2;
            bkh2.Pe().Vt = new SFVector3(sFVector3);
        }
    }

    @Override
    public final void a(azt azt2) {
        assert (this.le);
        this.bis.a(azt2);
    }

    @Override
    public final void a(mq mq2) {
        int n2;
        assert (this.le);
        this.euM.m(mq2);
        SFVector3 sFVector3 = mq2.jI().aFp();
        if (sFVector3.getY() < -1000.0f) {
            ltp.cb = SFClientStateInfo$LocationTypes.DUNGEON;
            return;
        }
        ltp.cb = SFClientStateInfo$LocationTypes.TILE;
        ltp.ca = n2 = hip.cf(sFVector3);
    }

    @Override
    public void a(SFVector3 sFVector3, jei jei2) {
        dsy dsy2 = this.aup().js(1488);
        if (dsy2 != null) {
            this.aup().b(2, dsy2);
        }
    }

    @Override
    protected final void a(SFPhysicalObject$Aspects sFPhysicalObject$Aspects) {
        switch (sFPhysicalObject$Aspects) {
            case ASPECT_SELECTED_SKILL: {
                if (this.euS == null || this.euS.eCG >= this.MessageDelegator.yx().TickCount) break;
                this.a(this.euS.NP, this.euS.iW, sFPhysicalObject$Aspects);
                this.euS.eCG = this.MessageDelegator.yx().TickCount;
                break;
            }
            default: {
                super.a(sFPhysicalObject$Aspects);
            }
        }
    }

    @Override
    protected final void a(baj baj2) {
        SFPhysicalObject$Aspects sFPhysicalObject$Aspects = SFPhysicalObject$Aspects.getAspect(baj2.bsq);
        if (sFPhysicalObject$Aspects == null) {
            return;
        }
        switch (sFPhysicalObject$Aspects) {
            case ASPECT_SELECTED_SKILL: {
                if (baj2.iW <= 0) {
                    return;
                }
                if (this.euS != null) {
                    return;
                }
                this.euS = new dsi();
                this.euS.NP = baj2.cC();
                this.euS.iW = baj2.iW;
                break;
            }
            default: {
                super.a(baj2);
            }
        }
    }

    @Override
    protected final void a(csd csd2) {
        SFPhysicalObject$Aspects sFPhysicalObject$Aspects = SFPhysicalObject$Aspects.getAspect(csd2.bsq);
        if (sFPhysicalObject$Aspects == null) {
            return;
        }
        switch (sFPhysicalObject$Aspects) {
            case ASPECT_SELECTED_SKILL: {
                if (this.euS == null) {
                    return;
                }
                this.euS = null;
                break;
            }
            default: {
                super.a(csd2);
            }
        }
    }

    public void a(evf evf2) {
        this.euR.a(evf2);
    }

    @Override
    protected final void a(fhc fhc2) {
        switch (fhc2.caC()) {
            case 12801: {
                evf evf2 = this.euR.aKG();
                jia jia2 = (jia)this.MessageDelegator.a(12802, this.GUID, fhc2.cC());
                if (evf2 != null) {
                    jia2.jAK = evf2.getGUID();
                }
                this.MessageDelegator.d(jia2);
                break;
            }
            case 12803: {
                this.a((coa)fhc2);
                break;
            }
            case 12807: {
                assert (this.euQ != null);
                lrv lrv2 = (lrv)fhc2;
                if (lrv2.lsS == null) {
                    return;
                }
                if (lrv2.aeo) {
                    if (this.euQ.YB() != null) {
                        return;
                    }
                    this.euQ.dT(lrv2.lsS);
                    break;
                }
                if (this.euQ.YB() == null) {
                    return;
                }
                if (!this.euQ.YB().equals(lrv2.lsS)) {
                    return;
                }
                this.euQ.dT(null);
                break;
            }
            case 12810: {
                dtg dtg2 = (dtg)fhc2;
                ((kui)this.acE).P(dtg2.auT(), dtg2.isActive());
                break;
            }
            case 12809: {
                this.a((hng)fhc2);
                break;
            }
            case 12814: {
                mv mv2 = (mv)fhc2;
                keb keb2 = mv2.wJ;
                this.acE.LC().c(keb2);
                break;
            }
            case 12815: {
                bgr bgr2 = (bgr)this.MessageDelegator.a(12816, this.GUID, fhc2.cC());
                if (this.euQ != null) {
                    bgr2.crk = this.euQ.YD();
                }
                this.MessageDelegator.w(bgr2);
                break;
            }
            case 12817: {
                if (this.euQ == null) break;
                cbl cbl2 = (cbl)fhc2;
                this.euQ.kc(cbl2.bta);
                break;
            }
            default: {
                super.a(fhc2);
            }
        }
    }

    private void a(hng hng2) {
        if (hng2.iqZ <= 0) {
            return;
        }
        switch (hng2.iqZ) {
            case 1: {
                this.euR.aKH();
                break;
            }
            case 2: {
                this.euR.aKI();
                break;
            }
            case 3: {
                if (hng2.SkillType <= 0) {
                    return;
                }
                kor kor2 = this.HM.jm(hng2.SkillType);
                if (kor2 == null) {
                    return;
                }
                if (kor2 instanceof aml) {
                    return;
                }
                this.euR.a((evf)kor2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(coa coa2) {
        assert (this.le);
        evf evf2 = this.euR.aKG();
        if (evf2 == null) {
            return;
        }
        keb keb2 = this.acE.LI();
        if (keb2.Xa() && this.euM.QL() && this.euM.QF() <= 0) {
            return;
        }
        if (keb2.bXY() && (keb2.aYG() == 1 || this.acE.csc().bdt())) {
            loa loa2 = this.HM.Go(arc.aUb);
            boolean bl2 = this.HM.a(loa2.gQ(), (cgs)null);
            if (bl2 && keb2.bXI() != 3) {
                this.acE.a(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STRAIGHTENED);
            }
            return;
        }
        if (coa2.dQW) {
            this.HM.a(evf2.gQ(), (cgs)null);
            return;
        }
        this.HM.a(evf2.gQ(), (aow)null);
        big big2 = (big)Xl.pi(evf2.gQ());
        if (big2.Nq()) {
            this.euR.aKJ();
        }
    }
}

