// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class der
extends cgf {
    private Map vjo = ner.rzk();
    private Map vjp = ner.rzk();
    private Map vjq = ner.rzk();
    private int dah = 1;
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4609: {
                this.aaa((gqn)sFMessageBase);
                break;
            }
            case 6145: {
                this.aaa((gnx)sFMessageBase);
                break;
            }
            case 6147: {
                this.aaa((goo)sFMessageBase);
                break;
            }
            case 6148: {
                this.aaa((gnv)sFMessageBase);
                break;
            }
            case 6150: {
                this.aaa((goh)sFMessageBase);
                break;
            }
            case 11527: {
                this.aab((fyh)sFMessageBase);
                break;
            }
            case 11530: {
                this.aaa((fxw)sFMessageBase);
                break;
            }
            default: {
                nhv.aav(5, "SFResourceManager", "receiveMessage() Unhandled message received: " + sFMessageBase.getClass().getName());
                assert (false);
                break;
            }
        }
    }

    private void aaa(fxw fxw2) {
        Object v = this.vjo.remove(fxw2.hqo());
        if (v instanceof nhz) {
            nhz nhz2 = (nhz)v;
            gnv gnv2 = (gnv)nhz2.bszv;
            List list = (List)nhz2.bszw;
            assert (list != null);
            assert (list.isEmpty());
            assert (gnv2 != null);
            this.aaa(gnv2.aej(), (SFPhysicalObject[])null, gnv2.hqo());
        } else if (v instanceof goh) {
            goh goh2 = (goh)v;
            this.aab(goh2.aej(), goh2.ResourceType, true, goh2.hqo());
        } else {
            gnx gnx2 = (gnx)v;
            if (gnx2 == null) {
                nhv.aav(5, "SFResourceManager", "handleIOFailureMessage() CreateMessage is null for MessageTag=" + fxw2.hqo());
                return;
            }
            this.aaa(gnx2.aej(), (SFPhysicalObject)null, gnx2.hqo());
        }
    }

    private void aab(fyh fyh2) {
        SFObject sFObject = (SFObject)fyh2.aink;
        if (sFObject == null) {
            nhv.aav(5, "SFResourceManager", "handleLoadedObjectIOMessage() LoadedObject is null.");
            assert (false);
            return;
        }
        if (sFObject instanceof dhf) {
            this.aaa(fyh2.nhn, (dhf)sFObject);
        } else if (sFObject instanceof SFPhysicalObject) {
            this.aaa(fyh2.nhn, (SFPhysicalObject)sFObject);
        } else {
            nhv.aav(5, "SFResourceManager", "handleLoadedObjectIOMessage() Unhandled object: " + sFObject.getClass().getName() + " GUID=" + String.valueOf(sFObject.getGUID()));
        }
    }

    private void aaa(int n, SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject != null);
        nhz nhz2 = (nhz)this.vjp.get(n);
        if (nhz2 != null) {
            gnv gnv2 = (gnv)nhz2.bszv;
            List list = (List)nhz2.bszw;
            njb njb2 = (njb)this.ResourceTree.dxj(sFPhysicalObject.getResourceType());
            if (njb2.fnz()) {
                if (gnv2.gjm > 0) {
                    sFPhysicalObject.bho(gnv2.gjm);
                    sFPhysicalObject.gwj();
                }
            } else if (sFPhysicalObject.gvv() != 1) {
                nhv.aav(5, "SFResourceManager", "handleLoadedResource(MULTI) Invalid quantity found in non-stackable resource.");
                nhv.aav(5, "SFResourceManager", "handleLoadedResource(MULTI) " + String.valueOf(sFPhysicalObject));
                sFPhysicalObject.bho(1);
            }
            list.add(sFPhysicalObject);
            if (list.size() != gnv2.ajmi) {
                return;
            }
            SFPhysicalObject[] sFPhysicalObjectArray = list.toArray(new SFPhysicalObject[list.size()]);
            this.aaa(gnv2.aej(), sFPhysicalObjectArray, gnv2.hqo());
            this.vjp.remove(n);
            return;
        }
        goj goj2 = (goj)this.vjo.remove(n);
        if (goj2 instanceof gnx) {
            gnx gnx2 = (gnx)goj2;
            njb njb3 = (njb)this.ResourceTree.dxj(sFPhysicalObject.getResourceType());
            if (njb3.fnz()) {
                if (gnx2.gjm > 0) {
                    sFPhysicalObject.bho(gnx2.gjm);
                    sFPhysicalObject.gwj();
                }
            } else if (sFPhysicalObject.gvv() != 1) {
                nhv.aav(5, "SFResourceManager", "handleLoadedResource(SINGLE) Invalid quantity found in non-stackable resource.");
                nhv.aav(5, "SFResourceManager", "handleLoadedResource(SINGLE) " + String.valueOf(sFPhysicalObject));
                sFPhysicalObject.bho(1);
            }
            if (gnx2.Scale != 1.0f && sFPhysicalObject.gdz() != null) {
                sFPhysicalObject.gdz().ahv(gnx2.Scale);
            }
            this.aaa(gnx2.aej(), sFPhysicalObject, gnx2.hqo());
        } else {
            goh goh2 = (goh)goj2;
            if (goh2 == null) {
                nhv.aav(5, "SFResourceManager", "handleLoadedResource() LoadMessage is null for MessageTag=" + n);
                return;
            }
            this.aab(goh2.aej(), goh2.ResourceType, true, goh2.hqo());
        }
    }

    private void aaa(int n, dhf dhf2) {
        assert (dhf2 != null);
        gqn gqn2 = (gqn)this.vjq.remove(n);
        if (gqn2 == null) {
            nhv.aav(5, "SFResourceManager", "handleLoadedSkill() SkillMessage is null for MessageTag=" + n);
            return;
        }
        if (gqn2.SkillLevel > 0.0f) {
            if (gqn2.SkillLevel > 100.0f) {
                dhf2.aku(100.0f);
            } else if (gqn2.SkillLevel < 1.0f) {
                dhf2.aku(1.0f);
            } else {
                dhf2.aku(gqn2.SkillLevel);
            }
        } else {
            dhf2.aku(1.0f);
        }
        gqo gqo2 = (gqo)this.MessageDelegator.aap(4610, this.GUID, gqn2.aej());
        gqo2.blt(n);
        gqo2.xnx = dhf2;
        this.MessageDelegator.abd(gqo2);
    }

    private void aaa(gnx gnx2) {
        fyi fyi2 = (fyi)this.MessageDelegator.aap(11526, this.GUID, net.bowh);
        fyi2.bhw(this.GUID);
        fyi2.ams(true);
        fyi2.amu(62);
        fyi2.adq(true);
        fyi2.blt(this.dah++);
        fyi2.amv(gnx2.ResourceType);
        fyi2.cpl(gnx2.aino);
        fyi2.bhv(gnx2.dpj);
        fyi2.ahm(gnx2.ajg);
        fyi2.axg(true);
        this.MessageDelegator.abd(fyi2);
        this.vjo.put(fyi2.hqo(), gnx2);
    }

    private void aaa(gnv gnv2) {
        Object object;
        if (gnv2.ajmi <= 0) {
            nhv.aav(5, "SFResourceManager", "handleResourceCreateMultiMessage() NumberOfResources is invalid.");
            gnw gnw2 = (gnw)this.MessageDelegator.aap(6149, this.GUID, gnv2.aej());
            gnw2.nhn = gnv2.nhn;
            gnw2.ajmj = null;
            this.MessageDelegator.abd(gnw2);
            return;
        }
        int n = this.dah++;
        for (int i = 0; i < gnv2.ajmi; ++i) {
            object = (fyi)this.MessageDelegator.aap(11526, this.GUID, net.bowh);
            ((fxx)object).bhw(this.GUID);
            ((fyi)object).ams(true);
            ((fyi)object).amu(62);
            ((fyi)object).adq(true);
            ((fyi)object).blt(n);
            ((fyi)object).amv(gnv2.ResourceType);
            ((fyi)object).cpl(gnv2.aino);
            ((fxx)object).bhv(gnv2.dpj);
            ((fyi)object).ahm(gnv2.ajg);
            ((fxx)object).axg(true);
            this.MessageDelegator.abd((SFMessageBase)object);
        }
        ArrayList arrayList = ner.dwb(gnv2.ajmi);
        object = new nhz(gnv2, arrayList);
        this.vjp.put(n, object);
    }

    private void aaa(goh goh2) {
        fyi fyi2 = (fyi)this.MessageDelegator.aap(11526, this.GUID, net.bowh);
        fyi2.bhw(this.GUID);
        fyi2.ams(true);
        fyi2.amu(62);
        fyi2.adq(true);
        fyi2.blt(this.dah++);
        fyi2.amv(goh2.ResourceType);
        fyi2.cpl(0);
        fyi2.bhv(null);
        fyi2.ahm(null);
        fyi2.axg(true);
        this.MessageDelegator.abd(fyi2);
        this.vjo.put(fyi2.hqo(), goh2);
    }

    private void aaa(goo goo2) {
        if (goo2.njy == null) {
            nhv.aav(5, "SFResourceManager", "handleResourceRemoveMessage() OwnerObjectGUID is null.");
            return;
        }
        if (goo2.ajg == null) {
            nhv.aav(5, "SFResourceManager", "handleResourceRemoveMessage() ResourceGUID is null.");
            return;
        }
        if (goo2.ResourceType <= 0) {
            nhv.aav(5, "SFResourceManager", "handleResourceRemoveMessage() ResourceType is invalid.");
            return;
        }
        if ((float)goo2.gjm <= 0.0f) {
            nhv.aav(5, "SFResourceManager", "handleResourceRemoveMessage() Quantity is invalid.");
            return;
        }
    }

    private void aaa(gqn gqn2) {
        fyi fyi2 = (fyi)this.MessageDelegator.aap(11526, this.GUID, net.bowh);
        fyi2.bhw(this.GUID);
        fyi2.ams(true);
        fyi2.amu(56);
        fyi2.adq(true);
        fyi2.blt(this.dah++);
        fyi2.amv(gqn2.SkillType);
        fyi2.cpl(gqn2.aino);
        fyi2.bhv(gqn2.dpj);
        fyi2.axg(true);
        this.MessageDelegator.abd(fyi2);
        this.vjq.put(fyi2.hqo(), gqn2);
    }

    private void aaa(SFGUID sFGUID, SFPhysicalObject[] sFPhysicalObjectArray, int n) {
        gnw gnw2 = (gnw)this.MessageDelegator.aap(6149, this.GUID, sFGUID);
        gnw2.nhn = n;
        gnw2.ajmj = sFPhysicalObjectArray;
        this.MessageDelegator.abd(gnw2);
    }

    private void aaa(SFGUID sFGUID, SFPhysicalObject sFPhysicalObject, int n) {
        gny gny2 = (gny)this.MessageDelegator.aap(6146, this.GUID, sFGUID);
        gny2.nhn = n;
        gny2.ajmn = sFPhysicalObject;
        this.MessageDelegator.abd(gny2);
    }

    private void aab(SFGUID sFGUID, int n, boolean bl, int n2) {
        goi goi2 = (goi)this.MessageDelegator.aap(6151, this.GUID, sFGUID);
        goi2.nhn = n2;
        goi2.ResourceType = n;
        goi2.ajms = bl;
        this.MessageDelegator.abd(goi2);
    }
}

