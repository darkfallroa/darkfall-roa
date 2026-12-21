// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public class us {
    public static String SY = null;
    public static String SZ = null;
    public static String Ta = null;

    private us() {
    }

    public static boolean u(jtz jtz2) {
        igg igg2 = (igg)new avq(false).a(jtz2.getName(), SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        if (igg2 == null) {
            SY = "Could not parse Animation SFFile ->" + jtz2.getName();
            return false;
        }
        return us.a(igg2.bEa());
    }

    public static boolean a(jny jny2) {
        SY = "";
        boolean bl2 = true;
        hwy hwy2 = new hwy();
        List list = null;
        try {
            list = hwy2.hm();
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
            SY = "RequiredStates fil not parsed!";
            return false;
        }
        List list2 = jny2.bSQ();
        ArrayList arrayList = kvs.cgy();
        for (Object object : list2) {
            String string = byg.ku(((hb)object).fk());
            if (string == null) {
                SY = SY + "Invalid StateID = " + ((hb)object).fk() + "\n";
                bl2 = false;
                continue;
            }
            string = string.toLowerCase();
            arrayList.add(string);
        }
        if (!bl2) {
            return bl2;
        }
        for (Object object : list) {
            if (arrayList.contains(object)) continue;
            SY = SY + "State not mapped = " + (String)object + "\n";
            bl2 = false;
        }
        for (Object object : arrayList) {
            if (list.contains(object)) continue;
            SY = SY + "State mapped, but not in ReqList = " + (String)object + ".  *Update ReqList file?*\n";
            bl2 = false;
        }
        return bl2;
    }

    public static boolean b(igg igg2) {
        boolean bl2 = true;
        Ta = "";
        if (igg2.bEc() == null) {
            Ta = Ta + "\nAnimation [" + igg2.dX() + "] does not have it's SetManager initialized!";
            return false;
        }
        if (igg2.bEc().HW().isEmpty()) {
            Ta = Ta + "\nAnimation [" + igg2.dX() + "] has an empty Set-list. No good!!";
            return false;
        }
        List list = igg2.bEa().bSQ();
        for (hb hb2 : list) {
            Object object;
            if (hb2.getSetName() == null) {
                object = byg.ku(hb2.fk());
                Ta = Ta + "\nState [" + (String)object + "] has invalid setname [null]!";
                bl2 = false;
            }
            object = igg2.bEc().HW();
            boolean bl3 = false;
            Object object2 = object.iterator();
            while (object2.hasNext()) {
                bfq bfq2 = (bfq)object2.next();
                if (!bfq2.Lv().equalsIgnoreCase(hb2.getSetName())) continue;
                bl3 = true;
                break;
            }
            if (bl3) continue;
            object2 = byg.ku(hb2.fk());
            Ta = Ta + "\nState [" + (String)object2 + "] refers to non-existing set [" + hb2.getSetName() + "] !";
            bl2 = false;
        }
        return bl2;
    }

    public static boolean bc(String string) {
        Object object;
        boolean bl2 = true;
        SZ = "";
        Map map2 = ezk.iG(string);
        assert (map2 != null);
        String[] stringArray = new String[]{"AttachPoint Character Crouch Eye Center", "AttachPoint Character Eye Center"};
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            object = (dqc)map2.get(stringArray[i2]);
            if (object == null) {
                SZ = SZ + "Could not find Attachpoin = " + stringArray[i2] + "\n";
                bl2 = false;
                continue;
            }
            if (!((dqc)object).kD().isZero()) continue;
            SZ = SZ + "AttachPoint has ZERO translation = " + ((dqc)object).getName() + "\n";
            bl2 = false;
        }
        ejj ejj2 = new ejj();
        object = null;
        try {
            object = ejj2.hm();
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
            SZ = "RequiredStates file not parsed!";
            return false;
        }
        ArrayList arrayList = kvs.cgy();
        for (Map.Entry object2 : map2.entrySet()) {
            arrayList.add(((String)object2.getKey()).toLowerCase());
        }
        if (!bl2) {
            return bl2;
        }
        Iterator iterator = object.iterator();
        while (iterator.hasNext()) {
            String string2 = (String)((Object)iterator.next());
            if (arrayList.contains(string2)) continue;
            SZ = SZ + "Missing attachpoint = " + string2 + "\n";
            bl2 = false;
        }
        for (String string3 : arrayList) {
            if (object.contains(string3)) continue;
            SZ = SZ + "Attachpoint mapped, but not in ReqList = " + string3 + ".  *Update ReqList?*\n";
            bl2 = false;
        }
        return bl2;
    }
}

