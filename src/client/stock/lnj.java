// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class lnj {
    public static int bdtr;
    public static int bdts;
    public static int bdtt;
    public static int bdtu;
    public static int bdtv;
    public static int bdtw;
    public static int bdtx;
    public static int bdty;
    public static int bdtz;
    public static int bdua;
    public static int bdub;
    public static int bduc;
    public static int bdud;
    public static int bdue;
    public static int bduf;
    public static int bdug;
    public static int bduh;
    public static int ckwl;
    public static int ckwm;
    public static int ckwn;
    public static int ckwo;
    public static int ckwp;
    public static int ckwq;
    public static int bdui;
    public static int bduj;
    public static int bduk;
    public static int bdul;
    public static int cxdw;
    public static int bdum;
    public static int bdun;
    public static int bduo;
    public static int bdup;
    public static int bduq;
    public static int bdur;
    public static int bdus;
    public static int bdut;
    public static int bduu;
    public static int bduv;
    public static int bduw;
    public static int bdux;
    public static int bduy;
    public static int cxdx;
    public static int bduz;
    public static int bdva;
    public static int bdvb;
    public static int bdvc;
    public static int bdvd;
    public static int bdve;
    public static int bdvf;
    public static int bdvg;
    public static int bdvh;
    public static int bdvi;
    public static int bdvj;
    public static int bdvk;
    public static int bdvl;
    public static int bdvm;
    public static int bdvn;
    public static int bdvo;
    public static int bdvp;
    public static int bdvq;
    public static int bdvr;
    public static int bdvs;
    public static int bdvt;
    public static int bdvu;
    public static int bdvv;
    public static int bdvw;
    public static int bdvx;
    public static int bdvy;
    public static int bdvz;
    private static SFListItemTree bdwa;

    private lnj() {
    }

    public static final void qho() {
        bdtr = lnj.ber("a_CoordinatorActions");
        bdts = lnj.ber("a_MovementActions");
        bdtt = lnj.ber("a_RotationActions");
        bdtu = lnj.ber("a_TestActions");
        bdtv = lnj.ber("a_Request_EngineData");
        bdtw = lnj.ber("a_Screenshot");
        bdtx = lnj.ber("a_Select_Default_Skill");
        bdty = lnj.ber("a_Select_Gank_Skill");
        bdtz = lnj.ber("a_Select_Previous_Skill");
        bdua = lnj.ber("a_Select_Revive_Skill");
        bdub = lnj.ber("a_Zoom_In");
        bduc = lnj.ber("a_Zoom_Out");
        bdud = lnj.ber("a_Toggle_Camera_Relation");
        bdue = lnj.ber("a_Toggle_Camera_View");
        bduf = lnj.ber("a_Toggle_Enable_Alternative_Attack");
        bdug = lnj.ber("a_Toggle_Invert_Mouse");
        bduh = lnj.ber("a_Toggle_Move_Camera");
        ckwl = lnj.ber("a_Toggle_Director_Camera");
        ckwm = lnj.ber("a_Director_Add_Keyframe");
        ckwn = lnj.ber("a_Director_Play_Pause");
        ckwo = lnj.ber("a_Director_Stop");
        ckwp = lnj.ber("a_Director_Roll_Left");
        ckwq = lnj.ber("a_Director_Roll_Right");
        bdui = lnj.ber("a_Toggle_Third_Person_View");
        bduj = lnj.ber("a_Toggle_Unsheathe_Object");
        bduk = lnj.ber("a_Trigger_Current_Item");
        bdul = lnj.ber("a_Ping_Waypoint");
        cxdw = lnj.ber("a_Ping_Commander_Waypoint");
        bdum = lnj.ber("a_Unsheathe_Object");
        bdun = lnj.ber("a_Crouch");
        bduo = lnj.ber("a_Move_Forward");
        bdup = lnj.ber("a_Move_Backward");
        bduq = lnj.ber("a_Move_Left");
        bdur = lnj.ber("a_Move_Right");
        bdus = lnj.ber("a_Move_Up");
        bdut = lnj.ber("a_Move_Down");
        bduu = lnj.ber("a_Move_Faster");
        bduv = lnj.ber("a_Move_Slower");
        bduw = lnj.ber("a_Toggle_AutoCrouch");
        bdux = lnj.ber("a_Toggle_AutoRun");
        bduy = lnj.ber("a_Toggle_AutoSprint");
        cxdx = lnj.ber("a_Side_Step");
        bduz = lnj.ber("a_Lean_Left");
        bdva = lnj.ber("a_Lean_Right");
        bdvb = lnj.ber("a_Rotate_Along_X_Axis");
        bdvc = lnj.ber("a_Rotate_Along_Y_Axis");
        bdvd = lnj.ber("a_Rotate_Along_Z_Axis");
        bdve = lnj.ber("a_Rotate_Up");
        bdvf = lnj.ber("a_Rotate_Down");
        bdvg = lnj.ber("a_Rotate_Left");
        bdvh = lnj.ber("a_Rotate_Right");
        bdvi = lnj.ber("a_Alternative_Use");
        bdvj = lnj.ber("a_Gank");
        bdvk = lnj.ber("a_Parry");
        bdvl = lnj.ber("a_Revive");
        bdvm = lnj.ber("a_Use");
        bdvn = lnj.ber("a_Rest");
        bdvo = lnj.ber("a_camp");
        bdvp = lnj.ber("a_Add_fixed_modifier");
        bdvq = lnj.ber("a_Add_random_modifier");
        bdvr = lnj.ber("a_Do_Camera_Front_View");
        bdvs = lnj.ber("a_Do_Camera_Back_View");
        bdvt = lnj.ber("a_Do_Camera_Left_View");
        bdvu = lnj.ber("a_Do_Camera_Right_View");
        bdvv = lnj.ber("a_TestAction1");
        bdvw = lnj.ber("a_TestAction2");
        bdvx = lnj.ber("a_TestAction3");
        bdvy = lnj.ber("a_TestAction4");
        bdvz = lnj.ber("a_Toggle_First_Person_Hands");
    }

    private static int ber(String string) {
        assert (string != null);
        int n = bdwa.arm(string);
        if (n <= 0) {
            return -1;
        }
        return n;
    }

    public static String[] qhp() {
        ArrayList arrayList = ner.rzj();
        lnj.aaa(bdwa.sgl(), arrayList);
        return arrayList.toArray(new String[arrayList.size()]);
    }

    public static void qhq() {
        List list = lll.qfw();
        boolean bl = false;
        int n = list.size();
        for (int i = 0; i < n; ++i) {
            int n2;
            if (!((lmi)list.get((int)i)).bdjx.startsWith("a_") || (n2 = bdwa.arm(((lmi)list.get((int)i)).bdjx)) > 0) continue;
            bl = true;
        }
        if (bl) assert (false);
    }

    private static void aaa(ngx ngx2, List list) {
        ngx ngx3 = bdwa.aag(ngx2);
        while (ngx3 != null) {
            list.add(ngx3.getName());
            lnj.aaa(ngx3, list);
            ngx3 = bdwa.aah(ngx3);
        }
    }

    static {
        bdwa = SFGamelogicInfo.sbu();
    }
}

