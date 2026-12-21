// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cao
extends cgf {
    private final cbv nyj;
    private final cam nyk;
    private final Map nyl = ner.rzk();
    private int nym = 0;
    private final Map nyn = ner.rzk();
    private final Map nyo = ner.rzk();

    public cao(cam cam2, cbv cbv2) {
        this.nyj = cbv2;
        this.nyk = cam2;
    }

    public void aac(cae cae2, SFGUID sFGUID, int[] nArray, int[] nArray2, gmp gmp2) {
        assert (nArray != null && nArray2 != null && nArray.length == nArray2.length);
        fwq fwq2 = (fwq)this.MessageDelegator.aap(7964, this.getGUID(), cae2.fgz());
        fwq2.ResourceTypes = nArray;
        fwq2.ahtg = nArray2;
        fwq2.aikc = SFInventoryConstants$ItemStateTypes.ITEM_DETACHED.ordinal();
        fwq2.aikd = true;
        fwq2.acom = true;
        fwq2.blt(this.nym);
        this.MessageDelegator.abd(fwq2);
        nlc nlc2 = new nlc(gmp2, cae2, sFGUID);
        this.nyl.put(this.nym, nlc2);
        ++this.nym;
    }

    private void aaa(fwr fwr2) {
        int n;
        Object object;
        int n2 = fwr2.hqo();
        nlc nlc2 = (nlc)this.nyl.get(n2);
        if (nlc2 == null) {
            assert (false);
            return;
        }
        cae cae2 = (cae)nlc2.shb();
        caj caj2 = cae2.azu(cae2.fgy());
        if (fwr2.aike) {
            this.nyj.aae((SFGUID)nlc2.bszx, this.nyk.aaa(cae2), cae2.fhc());
            this.nyl.remove(n2);
            this.nyk.aqu(cae2.fgw());
            return;
        }
        if (!(caj2 instanceof caf)) {
            this.nyl.remove(n2);
            this.nyk.aqu(cae2.fgw());
            assert (false) : "Invalid QuestType [" + caj2.fhk() + "]";
            return;
        }
        caf caf2 = (caf)caj2;
        caf2.aka(true);
        cey[] ceyArray = fwr2.aikf;
        Map map2 = ner.rzk();
        block0: for (cey cey2 : ceyArray) {
            int n3 = cey2.getResourceType();
            int n4 = cey2.byd();
            object = cey2.fqw();
            ngg[] nggArray = cey2.ftl();
            boolean bl = false;
            n = 0;
            for (int i = 0; i < ((cej[])object).length; ++i) {
                cej cej2 = object[i];
                int n5 = cej2.gjm;
                int n6 = cej2.ResourceType;
                SFGUID sFGUID = cej2.GUID;
                if (n < n4) {
                    int n7 = n4 - n;
                    int n8 = 0;
                    n8 = n5 <= n7 ? n5 : n7;
                    map2.put(sFGUID, new nlc(n6, nggArray[i], n8));
                    if ((n += n8) >= n4) {
                        bl = true;
                    }
                }
                if (bl) continue block0;
            }
        }
        Object[] objectArray = new SFGUID[map2.size()];
        ngg[] nggArray = new ngg[map2.size()];
        int n9 = 0;
        for (Map.Entry entry : map2.entrySet()) {
            fwj fwj2;
            SFGUID sFGUID = (SFGUID)entry.getKey();
            object = (nlc)entry.getValue();
            int n10 = (Integer)((nlc)object).getFirst();
            ngg ngg2 = (ngg)((nlc)object).bszw;
            n = (Integer)((nlc)object).bszx;
            njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n10);
            boolean bl = njb2.fnz();
            SFGUID sFGUID2 = cae2.fgz();
            if (bl) {
                fwj2 = (fvy)this.MessageDelegator.aap(7953, this.getGUID(), sFGUID2);
                ((fvy)fwj2).ili = sFGUID;
                ((fvy)fwj2).ord = ngg2;
                ((fvy)fwj2).aiic = n;
                ((fvy)fwj2).aiid = true;
                ((fvy)fwj2).acom = true;
                fwj2.blt(n2);
                this.MessageDelegator.abd(fwj2);
                objectArray[n9] = sFGUID;
                nggArray[n9] = ngg2;
                ++n9;
                continue;
            }
            fwj2 = (fws)this.MessageDelegator.aap(7940, this.getGUID(), sFGUID2);
            ((fws)fwj2).ili = sFGUID;
            ((fws)fwj2).ord = ngg2;
            ((fws)fwj2).aikh = true;
            ((fws)fwj2).aikj = true;
            ((fws)fwj2).acom = true;
            fwj2.blt(n2);
            this.MessageDelegator.abd(fwj2);
            objectArray[n9] = sFGUID;
            nggArray[n9] = ngg2;
            ++n9;
        }
        this.nyo.put(n2, n9);
        this.nyn.put(n2, new nlc((SFGUID)nlc2.bszx, objectArray, nggArray));
    }

    private void aaq(SFMessageBase sFMessageBase) {
        Object object;
        ceh ceh2 = null;
        int n = -1;
        if (sFMessageBase instanceof fvz) {
            object = (fvz)sFMessageBase;
            ceh2 = ((fvz)object).orf;
            n = ((fwj)object).hqo();
        }
        if (sFMessageBase instanceof fwt) {
            object = (fwt)sFMessageBase;
            ceh2 = ((fwt)object).aikk.orf;
            n = ((fwj)object).hqo();
        }
        assert (ceh2 != null && n != -1) : "ItemBase Null Or MessageTag = -1";
        object = (nlc)this.nyl.get(n);
        if (object == null) {
            assert (false);
            return;
        }
        cae cae2 = (cae)((nlc)object).shb();
        caj caj2 = cae2.azu(cae2.fgy());
        if (!(caj2 instanceof caf)) {
            this.nyo.remove(n);
            this.nyl.remove(n);
            this.nyk.aqu(cae2.fgw());
            assert (false) : "Invalid QuestType [" + caj2.fhk() + "]";
            return;
        }
        caf caf2 = (caf)caj2;
        Integer n2 = (Integer)this.nyo.get(n);
        assert (n2 != null);
        n2 = n2 - 1;
        this.nyo.put(n, n2);
        if (n2 == 0) {
            SFMessageBase sFMessageBase2;
            this.nyo.remove(n);
            Iterator iterator = caf2.fhl().keySet().iterator();
            while (iterator.hasNext()) {
                int n3 = (Integer)iterator.next();
                sFMessageBase2 = (glu)this.MessageDelegator.aap(10256, this.getGUID(), cae2.fgz());
                ((glu)sFMessageBase2).csd(2);
                ((glu)sFMessageBase2).cse(n3);
                ((glu)sFMessageBase2).bii(cae2.fha());
                ((glu)sFMessageBase2).arp(cae2.fgw());
                this.MessageDelegator.abd(sFMessageBase2);
            }
            nlc nlc2 = (nlc)this.nyn.remove(n);
            assert (nlc2 != null);
            sFMessageBase2 = (fvt)this.MessageDelegator.aap(7952, this.getGUID(), cae2.fgz());
            ((fvt)sFMessageBase2).aihv = (SFGUID[])nlc2.bszw;
            ((fvt)sFMessageBase2).osj = (ngg[])nlc2.bszx;
            ((fvt)sFMessageBase2).acom = true;
            this.MessageDelegator.abd(sFMessageBase2);
            this.nyk.aqu(cae2.fgw());
            this.nyl.remove(n);
            this.nyk.aqt(cae2.fgw());
            this.nyk.aad(cae2, caf2.fhv());
            this.nyj.aaa(cae2, (gmt)((nlc)object).bszv);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7965: {
                this.aaa((fwr)sFMessageBase);
                break;
            }
            case 7954: {
                this.aaq(sFMessageBase);
                break;
            }
            case 7941: {
                this.aaq(sFMessageBase);
                break;
            }
            case 7946: {
                fwl fwl2 = (fwl)sFMessageBase;
                assert (fwl2.agf);
                break;
            }
            case 11034: {
                gxy gxy2 = (gxy)sFMessageBase;
                int n = gxy2.lpc();
                int n2 = gxy2.lpb();
                int n3 = gxy2.lpa();
                switch (n2) {
                    case 7964: {
                        nlc nlc2 = (nlc)this.nyl.remove(n);
                        if (nlc2 == null) break;
                        cae cae2 = (cae)nlc2.bszw;
                        SFGUID sFGUID = (SFGUID)nlc2.bszx;
                        SFGUID sFGUID2 = net.bmt(sFGUID);
                        this.nyk.aqu(cae2.fgw());
                        break;
                    }
                    case 7940: 
                    case 7953: {
                        this.nyo.remove(n);
                        nlc nlc3 = (nlc)this.nyn.remove(n);
                        nlc nlc4 = (nlc)this.nyl.remove(n);
                        if (nlc4 == null || nlc3 == null) break;
                        SFGUID sFGUID = (SFGUID)nlc3.bszv;
                        SFGUID sFGUID3 = net.bmt(sFGUID);
                        cae cae3 = (cae)nlc4.bszw;
                        this.nyk.aqu(cae3.fgw());
                        break;
                    }
                    case 7952: {
                        nlc nlc5 = (nlc)this.nyl.remove(n);
                        if (nlc5 == null) break;
                        cae cae4 = (cae)nlc5.bszw;
                        caj caj2 = cae4.azu(cae4.fgy());
                        this.nyk.aqu(cae4.fgw());
                        this.nyk.aqt(cae4.fgw());
                        this.nyk.aad(cae4, caj2.fhv());
                        this.nyj.aaa(cae4, (gmt)nlc5.bszv);
                        break;
                    }
                }
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

