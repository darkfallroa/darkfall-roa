// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;

public class ntn {
    public static String bvqv = null;
    public static String bvqw = null;
    public static String bvqx = null;

    private ntn() {
    }

    public static boolean abm(lqo lqo2) {
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)new lvo(false).aad(lqo2.getName(), SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        if (sFAnimatedMeshObjectClient == null) {
            bvqv = "Could not parse Animation SFFile ->" + lqo2.getName();
            return false;
        }
        return ntn.aad(sFAnimatedMeshObjectClient.gcj());
    }

    public static boolean aad(nni nni2) {
        bvqv = "";
        boolean bl = true;
        lya lya2 = new lya();
        List list = null;
        try {
            list = lya2.qoq();
        }
        catch (acn acn2) {
            acn2.printStackTrace();
            bvqv = "RequiredStates fil not parsed!";
            return false;
        }
        List list2 = nni2.sow();
        ArrayList arrayList = ner.rzj();
        for (Object object : list2) {
            String string = nnk.dzk(((nnh)object).soi());
            if (string == null) {
                bvqv = bvqv + "Invalid StateID = " + ((nnh)object).soi() + "\n";
                bl = false;
                continue;
            }
            string = string.toLowerCase();
            arrayList.add(string);
        }
        if (!bl) {
            return bl;
        }
        for (Object object : list) {
            if (arrayList.contains(object)) continue;
            bvqv = bvqv + "State not mapped = " + (String)object + "\n";
            bl = false;
        }
        for (Object object : arrayList) {
            if (list.contains(object)) continue;
            bvqv = bvqv + "State mapped, but not in ReqList = " + (String)object + ".  *Update ReqList file?*\n";
            bl = false;
        }
        return bl;
    }

    public static boolean aad(SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient) {
        boolean bl = true;
        bvqx = "";
        if (sFAnimatedMeshObjectClient.gcl() == null) {
            bvqx = bvqx + "\nAnimation [" + sFAnimatedMeshObjectClient.gar() + "] does not have it's SetManager initialized!";
            return false;
        }
        if (sFAnimatedMeshObjectClient.gcl().soc().isEmpty()) {
            bvqx = bvqx + "\nAnimation [" + sFAnimatedMeshObjectClient.gar() + "] has an empty Set-list. No good!!";
            return false;
        }
        List list = sFAnimatedMeshObjectClient.gcj().sow();
        for (nnh nnh2 : list) {
            Object object;
            if (nnh2.getSetName() == null) {
                object = nnk.dzk(nnh2.soi());
                bvqx = bvqx + "\nState [" + (String)object + "] has invalid setname [null]!";
                bl = false;
            }
            object = sFAnimatedMeshObjectClient.gcl().soc();
            boolean bl2 = false;
            Object object2 = object.iterator();
            while (object2.hasNext()) {
                nnb nnb2 = (nnb)object2.next();
                if (!nnb2.ral().equalsIgnoreCase(nnh2.getSetName())) continue;
                bl2 = true;
                break;
            }
            if (bl2) continue;
            object2 = nnk.dzk(nnh2.soi());
            bvqx = bvqx + "\nState [" + (String)object2 + "] refers to non-existing set [" + nnh2.getSetName() + "] !";
            bl = false;
        }
        return bl;
    }

    public static boolean buq(String string) {
        Object object;
        boolean bl = true;
        bvqw = "";
        Map map2 = afl.acb(string);
        assert (map2 != null);
        String[] stringArray = new String[]{"AttachPoint Character Crouch Eye Center", "AttachPoint Character Eye Center"};
        for (int i = 0; i < stringArray.length; ++i) {
            object = (afk)map2.get(stringArray[i]);
            if (object == null) {
                bvqw = bvqw + "Could not find Attachpoin = " + stringArray[i] + "\n";
                bl = false;
                continue;
            }
            if (!((afk)object).amy().isZero()) continue;
            bvqw = bvqw + "AttachPoint has ZERO translation = " + ((afk)object).getName() + "\n";
            bl = false;
        }
        lxz lxz2 = new lxz();
        object = null;
        try {
            object = lxz2.qoq();
        }
        catch (acn acn2) {
            acn2.printStackTrace();
            bvqw = "RequiredStates file not parsed!";
            return false;
        }
        ArrayList arrayList = ner.rzj();
        for (Map.Entry object2 : map2.entrySet()) {
            arrayList.add(((String)object2.getKey()).toLowerCase());
        }
        if (!bl) {
            return bl;
        }
        Iterator iterator = object.iterator();
        while (iterator.hasNext()) {
            String string2 = (String)((Object)iterator.next());
            if (arrayList.contains(string2)) continue;
            bvqw = bvqw + "Missing attachpoint = " + string2 + "\n";
            bl = false;
        }
        for (String string3 : arrayList) {
            if (object.contains(string3)) continue;
            bvqw = bvqw + "Attachpoint mapped, but not in ReqList = " + string3 + ".  *Update ReqList?*\n";
            bl = false;
        }
        return bl;
    }
}

