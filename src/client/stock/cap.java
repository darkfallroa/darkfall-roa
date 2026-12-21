// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ItemStateTypes;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class cap
extends cgf {
    private final cam nyq;
    private Map nyr = ner.rzk();
    private int nys = 0;
    private Map nyt = ner.rzk();
    private Set cnkr = ner.rzl();
    private int nyu = 0;

    public cap(cam cam2) {
        this.nyq = cam2;
    }

    public void aaa(cae cae2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        assert (cae2 != null);
        assert (sFComplexQuestDefinitionNew != null);
        caj caj2 = cae2.azu(cae2.fgy());
        assert (caj2 instanceof cag);
        cag cag2 = (cag)caj2;
        int[] nArray = cag2.fhp();
        if (nArray == null) {
            // empty if block
        }
        assert (nArray != null);
        int[] nArray2 = new int[nArray.length];
        for (int i = 0; i < nArray2.length; ++i) {
            nArray2[i] = 1;
        }
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), cae2.fgz());
        fww2.ResourceTypes = nArray;
        fww2.ahtg = nArray2;
        fww2.nhn = this.nys;
        fww2.acom = true;
        this.MessageDelegator.abd(fww2);
        this.nyr.put(this.nys, cae2);
        ++this.nys;
    }

    private void aaa(fwx fwx2) {
        int n = fwx2.nhn;
        if (!this.nyr.containsKey(n)) {
            return;
        }
        cae cae2 = (cae)this.nyr.get(fwx2.nhn);
        if (!fwx2.aikq) {
            this.nyq.abl(cae2.fgw(), cae2.fgz());
            this.nyq.aac(cae2, cae2.fha());
            this.nyq.aqt(cae2.fgw());
            return;
        }
        this.nyr.remove(n);
    }

    public void aae(cae cae2, SFGUID sFGUID) {
        assert (cae2 != null);
        int n = cae2.fgy();
        caj caj2 = cae2.azu(n);
        assert (caj2 != null);
        assert (caj2.fhk() == SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal());
        cag cag2 = (cag)caj2;
        List list = cag2.fho();
        if (list == null || list.isEmpty()) {
            assert (false);
            return;
        }
        ArrayList arrayList = ner.dwb(list.size());
        for (int i = 0; i < list.size(); ++i) {
            int n2 = SFGamelogicInfo.sby().arm((String)list.get(i));
            if (n2 == -1) {
                assert (false);
                return;
            }
            arrayList.add(n2);
        }
        this.aaa(cae2, arrayList, false);
    }

    public void aaa(cae cae2, Collection collection, boolean bl) {
        assert (cae2 != null);
        if (collection == null || collection.isEmpty()) {
            return;
        }
        if (bl) {
            LinkedHashMap<Object, ArrayList<Object>> linkedHashMap = new LinkedHashMap<Object, ArrayList<Object>>();
            for (Object object : collection) {
                ArrayList<Object> arrayList = (ArrayList<Object>)linkedHashMap.get(object);
                if (arrayList == null) {
                    arrayList = new ArrayList<Object>();
                    linkedHashMap.put(object, arrayList);
                }
                arrayList.add(object);
            }
            for (Object object : linkedHashMap.values()) {
                this.aab(cae2, (Collection)object, true);
            }
            return;
        }
        this.aab(cae2, collection, false);
    }

    private void aab(cae cae2, Collection collection, boolean bl) {
        int[] nArray = new int[collection.size()];
        int[] nArray2 = new int[collection.size()];
        int n = 0;
        for (Integer n2 : collection) {
            nArray[n] = n2;
            nArray2[n] = 1;
            ++n;
        }
        fwq fwq2 = (fwq)this.MessageDelegator.aap(7964, this.getGUID(), cae2.fgz());
        fwq2.ResourceTypes = nArray;
        fwq2.ahtg = nArray2;
        fwq2.aikc = SFInventoryConstants$ItemStateTypes.ITEM_DETACHED.ordinal();
        fwq2.aikd = true;
        fwq2.blt(this.nyu);
        this.MessageDelegator.abd(fwq2);
        this.nyt.put(this.nyu, cae2);
        if (bl) {
            this.cnkr.add(this.nyu);
        }
        ++this.nyu;
    }

    private void aaa(fwr fwr2) {
        cae cae2 = (cae)this.nyt.remove(fwr2.hqo());
        boolean bl = this.cnkr.remove(fwr2.hqo());
        if (cae2 == null) {
            assert (false);
            return;
        }
        if (fwr2.aike) {
            if (bl) {
                int[] nArray = fwr2.ResourceTypes;
                if (nArray != null && nArray.length > 1) {
                    ArrayList<Integer> arrayList = new ArrayList<Integer>(nArray.length - 1);
                    for (int i = 1; i < nArray.length; ++i) {
                        arrayList.add(nArray[i]);
                    }
                    this.aab(cae2, arrayList, true);
                    return;
                }
                return;
            }
            assert (false);
            return;
        }
        cey[] ceyArray = fwr2.aikf;
        assert (ceyArray != null && ceyArray.length > 0);
        for (int i = 0; i < ceyArray.length; ++i) {
            cey cey2 = ceyArray[i];
            cej[] cejArray = cey2.fqw();
            assert (cejArray != null && cejArray.length > 0);
            cej cej2 = cejArray[0];
            assert (cej2 != null);
            fws fws2 = (fws)this.MessageDelegator.aap(7940, this.getGUID(), cae2.fgz());
            fws2.ili = cej2.GUID;
            fws2.ord = cey2.ftl()[0];
            fws2.aikh = true;
            fws2.aikj = true;
            this.MessageDelegator.abd(fws2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        block10: {
            switch (sFMessageBase.kor()) {
                case 7956: {
                    this.aaa((fwx)sFMessageBase);
                    break;
                }
                case 7965: {
                    this.aaa((fwr)sFMessageBase);
                    break;
                }
                case 11034: {
                    gxy gxy2 = (gxy)sFMessageBase;
                    int n = gxy2.lpc();
                    int n2 = gxy2.lpb();
                    int n3 = gxy2.lpa();
                    switch (n2) {
                        case 7955: {
                            cae cae2 = (cae)this.nyr.remove(n);
                            if (cae2 != null) {
                                this.nyq.abl(cae2.fgw(), cae2.fgz());
                                this.nyq.aac(cae2, cae2.fha());
                                this.nyq.aqt(cae2.fgw());
                                break;
                            }
                            break block10;
                        }
                        case 7964: {
                            cae cae3 = (cae)this.nyt.remove(n);
                            if (cae3 != null) break;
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
}

