// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bgm
extends esw {
    private static awc cqT = new awc();
    private List bsb = kvs.cgy();
    private Map cqU = null;
    private int jV = 1;
    private static dux Oz = hsj.bvH();
    private static dux cqV = hsj.bvI();

    public bgm() {
        this.ObjectType = 41;
    }

    public SFGameTime yx() {
        assert (this.isInitialized());
        return this.MessageDelegator.yx();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.bsb = hsj.Hr();
    }

    public epa a(SFFunctionConstants$FunctionObjectTypes sFFunctionConstants$FunctionObjectTypes) {
        assert (sFFunctionConstants$FunctionObjectTypes != null);
        epa epa2 = cqT.a(sFFunctionConstants$FunctionObjectTypes);
        if (epa2 == null) {
            dkh.c(5, "SFFunctionManager", "createFunctionObject() FunctionObject could not be created.");
            return null;
        }
        epa2.setGUID(this.MessageDelegator.DT());
        epa2.a(this);
        this.MessageDelegator.a(epa2);
        return epa2;
    }

    public void a(epa epa2) {
        this.MessageDelegator.bv(epa2.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caF()) {
            case 9216: {
                this.a((arr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(arr arr2) {
        switch (arr2.caC()) {
            case 9223: {
                this.a((cqb)arr2);
                break;
            }
            default: {
                if (arr2 instanceof ayz) {
                    ayz ayz2 = (ayz)arr2;
                    if (ayz2.TargetObjectGUID == null) {
                        dkh.c(5, "SFFunctionManager", "handleFunctionMessage() TargetObjectGUID is null.");
                        dkh.c(5, "SFFunctionManager", "handleFunctionMessage() " + ayz2);
                        return;
                    }
                    if (ayz2.Cs()) {
                        this.a(ayz2);
                        break;
                    }
                    if (ayz2.TargetObjectGUID.equalsObjectSpace(this.GUID)) {
                        this.a(ayz2);
                        break;
                    }
                    SFGUID sFGUID = ayz2.TargetObjectGUID;
                    SFGUID sFGUID2 = new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 1036601);
                    arr2.hD(sFGUID2);
                    this.MessageDelegator.w(arr2);
                    break;
                }
                dkh.c(5, "SFFunctionManager", "handleFunctionMessage() Unhandled functionmessage received: " + arr2.getClass().getName());
                dkh.c(5, "SFFunctionManager", "handleFunctionMessage() " + arr2);
            }
        }
    }

    private void a(ayz ayz2) {
        Object object;
        if (ayz2.SourceObjectGUID == null) {
            dkh.c(5, "SFFunctionManager", "handleFunctionStartMessage() SourceObjectGUID is null.");
            return;
        }
        if (ayz2.TargetObjectGUID == null) {
            dkh.c(5, "SFFunctionManager", "handleFunctionStartMessage() TargetObjectGUID is null.");
            return;
        }
        SFGUID sFGUID = ayz2.SourceObjectGUID;
        SFGUID sFGUID2 = ayz2.TargetObjectGUID;
        int n2 = 0;
        kof kof2 = this.MessageDelegator.br(ayz2.TargetObjectGUID);
        if (kof2 == null) {
            dkh.c(5, "SFFunctionManager", "handleFunctionStartMessage() TargetObject " + ayz2.TargetObjectGUID + " was not found.");
        } else if (kof2 instanceof gcu) {
            n2 = kof2.getObjectType();
        } else if (kof2 instanceof bdf) {
            object = (bdf)kof2;
            if (((bdf)object).Jv() == null) {
                dkh.c(5, "SFFunctionManager", "handleFunctionStartMessage() TargetObject is a meshobject without a physicalobject.");
            } else {
                n2 = ((bdf)object).Jv().getObjectType();
                ayz2.TargetObjectGUID = sFGUID2 = ((bdf)object).Jv().getGUID();
            }
        } else if (kof2 instanceof asd) {
            n2 = kof2.getObjectType();
        } else if (kof2 instanceof ahv) {
            n2 = kof2.getObjectType();
        } else if (kof2 instanceof jua) {
            object = (jua)kof2;
            n2 = ((beo)((kna)object).aKg()).getObjectType();
        } else {
            dkh.c(5, "SFFunctionManager", "handleFunctionStartMessage() Object is of unknown type: " + kof2.getClass().getName());
        }
        if (n2 <= 0) {
            dkh.c(5, "SFFunctionManager", "handleFunctionStartMessage() ObjectType is invalid for targetobject " + ayz2.TargetObjectGUID);
            if (ayz2.Cq()) {
                this.c(ayz2.cC(), ayz2.bu, ayz2.bt);
            }
            return;
        }
        object = this.I(n2, ayz2.bt);
        if (object == null) {
            if (ayz2.bt == lmr.lnO) {
                this.cN(ayz2.SourceObjectGUID);
            }
            if (ayz2.Cq()) {
                this.c(ayz2.cC(), ayz2.bu, ayz2.bt);
            }
            return;
        }
        if (ayz2.SourceObjectGUID.equals(bvd.cVR) && !SFFunctionConstants$FunctionObjectTypes.isSupportReservedGUIDAsSourceObjectGUID(((csb)object).dYu)) {
            if (ayz2.bt == lmr.lnO) {
                this.cN(ayz2.SourceObjectGUID);
            }
            if (ayz2.Cq()) {
                this.c(ayz2.cC(), ayz2.bu, ayz2.bt);
            }
            return;
        }
        if (ayz2.bt == lmr.lnO) {
            int n3 = this.jV++;
            iwj iwj2 = new iwj();
            iwj2.bu = n3;
            iwj2.jkn = object;
            iwj2.jko = ayz2;
            this.a(iwj2);
            this.a(ayz2.SourceObjectGUID, n3, ayz2.TargetObjectGUID);
        } else {
            this.a((csb)object, ayz2);
        }
    }

    private void a(cqb cqb2) {
        if (cqb2.bu == -1) {
            dkh.c(5, "SFFunctionManager", "handleValidateUseResponse() MessageTag is invalid.");
            return;
        }
        iwj iwj2 = this.hD(cqb2.bu);
        if (iwj2 == null) {
            dkh.c(5, "SFFunctionManager", "handleValidateUseResponse() No functioninfo mapped to messagetag " + cqb2.bu);
            return;
        }
        if (cqb2.dTg) {
            if (iwj2.jkn.dYu == SFFunctionConstants$FunctionObjectTypes.USE_OBJECT) {
                this.cN(iwj2.jko.SourceObjectGUID);
            }
            return;
        }
        this.a(iwj2.jkn, iwj2.jko);
    }

    private csb H(int n2, int n3) {
        int n4 = this.bsb.size();
        for (int i2 = 0; i2 < n4; ++i2) {
            csb csb2 = (csb)this.bsb.get(i2);
            if (!csb2.ag(n2, n3)) continue;
            return csb2;
        }
        return null;
    }

    private String hB(int n2) {
        return Oz.getName(n2);
    }

    private String hC(int n2) {
        return kiv.hC(n2);
    }

    private csb I(int n2, int n3) {
        while (n3 > 0) {
            csb csb2 = this.J(n2, n3);
            if (csb2 != null) {
                return csb2;
            }
            n3 = Oz.ph(n3);
        }
        return null;
    }

    private void a(csb csb2, ayz ayz2) {
        assert (csb2 != null);
        assert (ayz2 != null);
        epa epa2 = this.a(csb2.dYu);
        if (epa2 == null) {
            dkh.c(5, "SFFunctionManager", "startFunction() FunctionObject " + (Object)((Object)csb2.dYu) + " could not be created.");
            return;
        }
        epa2.a(csb2.bt, ayz2);
        if (ayz2.Cp()) {
            cgx cgx2 = (cgx)this.MessageDelegator.a(9221, this.GUID, ayz2.cC());
            cgx2.dqP = epa2.getGUID();
            this.MessageDelegator.w(cgx2);
        }
        if (!ayz2.Cn() || csb2.dYv == 0) {
            // empty if block
        }
    }

    private csb J(int n2, int n3) {
        while (n2 > 0) {
            csb csb2 = this.H(n2, n3);
            if (csb2 != null) {
                return csb2;
            }
            n2 = cqV.ph(n2);
        }
        return null;
    }

    private void a(iwj iwj2) {
        assert (iwj2 != null);
        if (this.cqU == null) {
            this.cqU = kvs.cgz();
        }
        this.cqU.put(iwj2.bu, iwj2);
    }

    private iwj hD(int n2) {
        assert (n2 > 0);
        return (iwj)this.cqU.remove(n2);
    }

    private void c(SFGUID sFGUID, int n2, int n3) {
        assert (sFGUID != null);
        aw aw2 = (aw)this.MessageDelegator.a(9219, this.GUID, sFGUID);
        aw2.bu = n2;
        aw2.bt = n3;
        aw2.bs = false;
        this.MessageDelegator.w(aw2);
    }

    private void cN(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFGUID sFGUID2 = bvd.dO(sFGUID);
        dvs dvs2 = (dvs)this.MessageDelegator.a(11050, this.GUID, sFGUID2);
        this.MessageDelegator.w(dvs2);
    }

    private void a(SFGUID sFGUID, int n2, SFGUID sFGUID2) {
        zq zq2 = (zq)this.MessageDelegator.a(9222, this.GUID, sFGUID);
        zq2.bu = n2;
        zq2.aaC = sFGUID2;
        this.MessageDelegator.w(zq2);
    }
}

