// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class bvw
extends cgf {
    private static bvz nhq = new bvz();
    private List nhr = ner.rzj();
    private Map nhs = null;
    private int dah = 1;
    private static SFListItemTree nht = SFGamelogicInfo.sbw();
    private static SFListItemTree nhu = SFGamelogicInfo.sbx();

    public bvw() {
        this.ObjectType = 41;
    }

    public SFGameTime fcs() {
        assert (this.isInitialized());
        return this.MessageDelegator.fcs();
    }

    @Override
    public void initialize() {
        super.initialize();
        this.nhr = SFGamelogicInfo.qnm();
    }

    public bvy aaa(SFFunctionConstants$FunctionObjectTypes functionObjectTypes) {
        assert (functionObjectTypes != null);
        bvy bvy2 = nhq.aaa(functionObjectTypes);
        if (bvy2 == null) {
            nhv.aav(5, "SFFunctionManager", "createFunctionObject() FunctionObject could not be created.");
            return null;
        }
        bvy2.setGUID(this.MessageDelegator.kbu());
        bvy2.aaa(this);
        this.MessageDelegator.aaa(bvy2);
        return bvy2;
    }

    public void aaa(bvy bvy2) {
        this.MessageDelegator.aoi(bvy2.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kov()) {
            case 9216: {
                this.aaa((fnx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fnx fnx2) {
        switch (fnx2.kor()) {
            case 9223: {
                this.aaa((foy)fnx2);
                break;
            }
            default: {
                if (fnx2 instanceof foo) {
                    foo foo2 = (foo)fnx2;
                    if (foo2.TargetObjectGUID == null) {
                        nhv.aav(5, "SFFunctionManager", "handleFunctionMessage() TargetObjectGUID is null.");
                        nhv.aav(5, "SFFunctionManager", "handleFunctionMessage() " + String.valueOf(foo2));
                        return;
                    }
                    if (foo2.lby()) {
                        this.aaa(foo2);
                        break;
                    }
                    if (foo2.TargetObjectGUID.equalsObjectSpace(this.GUID)) {
                        this.aaa(foo2);
                        break;
                    }
                    SFGUID sFGUID = foo2.TargetObjectGUID;
                    SFGUID sFGUID2 = new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 1036601);
                    fnx2.bfa(sFGUID2);
                    this.MessageDelegator.abd(fnx2);
                    break;
                }
                nhv.aav(5, "SFFunctionManager", "handleFunctionMessage() Unhandled functionmessage received: " + fnx2.getClass().getName());
                nhv.aav(5, "SFFunctionManager", "handleFunctionMessage() " + String.valueOf(fnx2));
            }
        }
    }

    private void aaa(foo foo2) {
        Object object;
        if (foo2.SourceObjectGUID == null) {
            nhv.aav(5, "SFFunctionManager", "handleFunctionStartMessage() SourceObjectGUID is null.");
            return;
        }
        if (foo2.TargetObjectGUID == null) {
            nhv.aav(5, "SFFunctionManager", "handleFunctionStartMessage() TargetObjectGUID is null.");
            return;
        }
        SFGUID sFGUID = foo2.SourceObjectGUID;
        SFGUID sFGUID2 = foo2.TargetObjectGUID;
        int n = 0;
        SFObject sFObject = this.MessageDelegator.aad(foo2.TargetObjectGUID);
        if (sFObject == null) {
            nhv.aav(5, "SFFunctionManager", "handleFunctionStartMessage() TargetObject " + String.valueOf(foo2.TargetObjectGUID) + " was not found.");
        } else if (sFObject instanceof SFPhysicalObject) {
            n = sFObject.getObjectType();
        } else if (sFObject instanceof cjc) {
            object = (cjc)sFObject;
            if (((cjc)object).gbc() == null) {
                nhv.aav(5, "SFFunctionManager", "handleFunctionStartMessage() TargetObject is a meshobject without a physicalobject.");
            } else {
                n = ((cjc)object).gbc().getObjectType();
                foo2.TargetObjectGUID = sFGUID2 = ((cjc)object).gbc().getGUID();
            }
        } else if (sFObject instanceof bnl) {
            n = sFObject.getObjectType();
        } else if (sFObject instanceof bcf) {
            n = sFObject.getObjectType();
        } else if (sFObject instanceof cdx) {
            object = (cdx)sFObject;
            n = ((cux)((cdb)object).fmd()).getObjectType();
        } else {
            nhv.aav(5, "SFFunctionManager", "handleFunctionStartMessage() Object is of unknown type: " + sFObject.getClass().getName());
        }
        if (n <= 0) {
            nhv.aav(5, "SFFunctionManager", "handleFunctionStartMessage() ObjectType is invalid for targetobject " + String.valueOf(foo2.TargetObjectGUID));
            if (foo2.lbw()) {
                this.aab(foo2.aej(), foo2.nhn, foo2.hig);
            }
            return;
        }
        object = this.acn(n, foo2.hig);
        if (object == null) {
            if (foo2.hig == SFFunctionConstants.nij) {
                this.apo(foo2.SourceObjectGUID);
            }
            if (foo2.lbw()) {
                this.aab(foo2.aej(), foo2.nhn, foo2.hig);
            }
            return;
        }
        if (foo2.SourceObjectGUID.equals(net.boys) && !SFFunctionConstants$FunctionObjectTypes.isSupportReservedGUIDAsSourceObjectGUID(((bvx)object).nhw)) {
            if (foo2.hig == SFFunctionConstants.nij) {
                this.apo(foo2.SourceObjectGUID);
            }
            if (foo2.lbw()) {
                this.aab(foo2.aej(), foo2.nhn, foo2.hig);
            }
            return;
        }
        if (foo2.hig == SFFunctionConstants.nij) {
            int n2 = this.dah++;
            bvv bvv2 = new bvv();
            bvv2.nhn = n2;
            bvv2.nho = object;
            bvv2.nhp = foo2;
            this.aaa(bvv2);
            this.aab(foo2.SourceObjectGUID, n2, foo2.TargetObjectGUID);
        } else {
            this.aaa((bvx)object, foo2);
        }
    }

    private void aaa(foy foy2) {
        if (foy2.nhn == -1) {
            nhv.aav(5, "SFFunctionManager", "handleValidateUseResponse() MessageTag is invalid.");
            return;
        }
        bvv bvv2 = this.ayq(foy2.nhn);
        if (bvv2 == null) {
            nhv.aav(5, "SFFunctionManager", "handleValidateUseResponse() No functioninfo mapped to messagetag " + foy2.nhn);
            return;
        }
        if (foy2.ahww) {
            if (bvv2.nho.nhw == SFFunctionConstants$FunctionObjectTypes.USE_OBJECT) {
                this.apo(bvv2.nhp.SourceObjectGUID);
            }
            return;
        }
        this.aaa(bvv2.nho, bvv2.nhp);
    }

    private bvx acm(int n, int n2) {
        int n3 = this.nhr.size();
        for (int i = 0; i < n3; ++i) {
            bvx bvx2 = (bvx)this.nhr.get(i);
            if (!bvx2.acp(n, n2)) continue;
            return bvx2;
        }
        return null;
    }

    private String ayp(int n) {
        return nht.dww(n);
    }

    private String aqq(int n) {
        return bbi.aqq(n);
    }

    private bvx acn(int n, int n2) {
        while (n2 > 0) {
            bvx bvx2 = this.aco(n, n2);
            if (bvx2 != null) {
                return bvx2;
            }
            n2 = nht.dxi(n2);
        }
        return null;
    }

    private void aaa(bvx bvx2, foo foo2) {
        assert (bvx2 != null);
        assert (foo2 != null);
        bvy bvy2 = this.aaa(bvx2.nhw);
        if (bvy2 == null) {
            nhv.aav(5, "SFFunctionManager", "startFunction() FunctionObject " + String.valueOf((Object)bvx2.nhw) + " could not be created.");
            return;
        }
        bvy2.aaa(bvx2.hig, foo2);
        if (foo2.lbv()) {
            fob fob2 = (fob)this.MessageDelegator.aap(9221, this.GUID, foo2.aej());
            fob2.xky = bvy2.getGUID();
            this.MessageDelegator.abd(fob2);
        }
        if (!foo2.lbt() || bvx2.nhx == 0) {
            // empty if block
        }
    }

    private bvx aco(int n, int n2) {
        while (n > 0) {
            bvx bvx2 = this.acm(n, n2);
            if (bvx2 != null) {
                return bvx2;
            }
            n = nhu.dxi(n);
        }
        return null;
    }

    private void aaa(bvv bvv2) {
        assert (bvv2 != null);
        if (this.nhs == null) {
            this.nhs = ner.rzk();
        }
        this.nhs.put(bvv2.nhn, bvv2);
    }

    private bvv ayq(int n) {
        assert (n > 0);
        return (bvv)this.nhs.remove(n);
    }

    private void aab(SFGUID sFGUID, int n, int n2) {
        assert (sFGUID != null);
        fnl fnl2 = (fnl)this.MessageDelegator.aap(9219, this.GUID, sFGUID);
        fnl2.nhn = n;
        fnl2.hig = n2;
        fnl2.ahuc = false;
        this.MessageDelegator.abd(fnl2);
    }

    private void apo(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFGUID sFGUID2 = net.bmt(sFGUID);
        gzp gzp2 = (gzp)this.MessageDelegator.aap(11050, this.GUID, sFGUID2);
        this.MessageDelegator.abd(gzp2);
    }

    private void aab(SFGUID sFGUID, int n, SFGUID sFGUID2) {
        fox fox2 = (fox)this.MessageDelegator.aap(9222, this.GUID, sFGUID);
        fox2.nhn = n;
        fox2.acji = sFGUID2;
        this.MessageDelegator.abd(fox2);
    }
}

