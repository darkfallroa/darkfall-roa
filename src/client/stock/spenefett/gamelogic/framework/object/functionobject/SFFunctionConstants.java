// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.functionobject;

import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class SFFunctionConstants {
    public static int nhy;
    public static int nhz;
    public static int nia;
    public static int nib;
    public static int nic;
    public static int nid;
    public static int nie;
    public static int nif;
    public static int nig;
    public static int nih;
    public static int nii;
    public static int nij;
    public static int nik;
    public static int nil;
    public static int nim;
    public static int nin;
    public static int nio;
    public static int nip;
    public static int niq;
    public static int nir;
    public static int nis;
    public static int nit;
    public static int niu;
    public static int niv;
    public static int niw;
    public static int nix;
    public static int niy;
    public static int niz;
    public static int nja;
    public static int njb;
    public static int njc;
    private static SFListItemTree nht;

    private SFFunctionConstants() {
    }

    public static final void fcw() {
        nhz = SFFunctionConstants.alc("f_Gank Creature");
        nia = SFFunctionConstants.alc("f_Perform Advanced Effect");
        nib = SFFunctionConstants.alc("f_Revive Creature");
        nhy = SFFunctionConstants.alc("f_Perform Leech Effect");
        nic = SFFunctionConstants.alc("f_Start Area Infinite Effect");
        nid = SFFunctionConstants.alc("f_Start AreaInstantEffect");
        nie = SFFunctionConstants.alc("f_Start Area Timed Effect");
        nif = SFFunctionConstants.alc("f_Start FlameThrower Effect");
        nig = SFFunctionConstants.alc("f_Start LineInstantEffect");
        nih = SFFunctionConstants.alc("f_Trigger GuardTower");
        nii = SFFunctionConstants.alc("f_Remove InventoryItem");
        nij = SFFunctionConstants.alc("f_Use Object");
        nik = SFFunctionConstants.alc("f_Change Visual Feature");
        nil = SFFunctionConstants.alc("f_Create Construct");
        nim = SFFunctionConstants.alc("f_Create Corpse");
        nin = SFFunctionConstants.alc("f_Create Equipment");
        nio = SFFunctionConstants.alc("f_Create Resource");
        nip = SFFunctionConstants.alc("f_Create Skill");
        niq = SFFunctionConstants.alc("f_Resource Functions");
        nir = SFFunctionConstants.alc("f_Spawn Resource Mesh");
        nis = SFFunctionConstants.alc("f_Start Area Pickup Spawner");
        nit = SFFunctionConstants.alc("f_Start Monster Session");
        niu = SFFunctionConstants.alc("f_Start Player Session");
        niv = SFFunctionConstants.alc("f_Start Wildlife Session");
        niw = SFFunctionConstants.alc("f_Play Monster");
        nix = SFFunctionConstants.alc("f_Recall of Player");
        niy = SFFunctionConstants.alc("f_Set GodMode of Player");
        niz = SFFunctionConstants.alc("f_Set Player Access Level");
        nja = SFFunctionConstants.alc("f_Summon Player");
        njb = SFFunctionConstants.alc("f_Teleport to Player");
        njc = SFFunctionConstants.alc("f_Teleport to Position");
    }

    private static int alc(String string) {
        assert (string != null);
        int n = nht.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFFunctionConstants", "getFunctionType() FunctionName '" + string + "' is invalid.");
            assert (false);
            return -1;
        }
        return n;
    }

    public static String[] fcx() {
        ArrayList arrayList = ner.rzj();
        SFFunctionConstants.aaa(nht.sgl(), arrayList);
        return arrayList.toArray(new String[arrayList.size()]);
    }

    private static void aaa(ngx ngx2, List list) {
        ngx ngx3 = nht.aag(ngx2);
        while (ngx3 != null) {
            list.add(ngx3.getName());
            SFFunctionConstants.aaa(ngx3, list);
            ngx3 = nht.aah(ngx3);
        }
    }

    static {
        nht = SFGamelogicInfo.sbw();
    }
}

