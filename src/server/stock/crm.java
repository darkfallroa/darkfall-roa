// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;

public class crm {
    public static int dWw;
    public static int dWx;
    public static int dWy;
    public static int dWz;
    public static int dWA;
    public static int dWB;
    public static int dWC;
    public static int dWD;
    public static int dWE;
    public static int dWF;
    public static int dWG;
    public static int dWH;
    public static int dWI;
    public static int dWJ;
    public static int dWK;
    public static int dWL;
    public static int dWM;
    public static int dWN;
    public static int dWO;
    public static int dWP;
    public static int dWQ;
    public static int dWR;
    public static int dWS;
    public static int dWT;
    public static int dWU;
    public static int dWV;
    public static int dWW;
    public static int dWX;
    public static int dWY;
    public static int dWZ;
    public static int dXa;
    public static int dXb;
    public static int dXc;
    public static int dXd;
    public static int dXe;
    public static int dXf;
    public static int dXg;
    public static int dXh;
    public static int dXi;
    public static int dXj;
    public static int dXk;
    public static int dXl;
    public static int dXm;
    public static int dXn;
    public static int dXo;
    public static int lFH;
    public static int dXp;
    public static int dXq;
    public static int dXr;
    public static int dXs;
    public static int dXt;
    public static int dXu;
    public static int dXv;
    public static int dXw;
    public static int dXx;
    public static int dXy;
    public static int dXz;
    private static dux dXA;

    private crm() {
    }

    public static final void iu() {
        dWw = crm.fE("a_CoordinatorActions");
        dWx = crm.fE("a_MovementActions");
        dWy = crm.fE("a_RotationActions");
        dWz = crm.fE("a_TestActions");
        dWA = crm.fE("a_Request_EngineData");
        dWB = crm.fE("a_Screenshot");
        dWC = crm.fE("a_Select_Default_Skill");
        dWD = crm.fE("a_Select_Gank_Skill");
        dWE = crm.fE("a_Select_Previous_Skill");
        dWF = crm.fE("a_Select_Revive_Skill");
        dWG = crm.fE("a_Set_Camera_Speed");
        dWH = crm.fE("a_Toggle_Camera_Relation");
        dWI = crm.fE("a_Toggle_Camera_View");
        dWJ = crm.fE("a_Toggle_Enable_Alternative_Attack");
        dWK = crm.fE("a_Toggle_Invert_Mouse");
        dWL = crm.fE("a_Toggle_Move_Camera");
        dWM = crm.fE("a_Toggle_Third_Person_View");
        dWN = crm.fE("a_Toggle_Unsheathe_Object");
        dWO = crm.fE("a_Trigger_Current_Item");
        dWP = crm.fE("a_Unsheathe_Object");
        dWQ = crm.fE("a_Crouch");
        dWR = crm.fE("a_Move_Forward");
        dWS = crm.fE("a_Move_Backward");
        dWT = crm.fE("a_Move_Left");
        dWU = crm.fE("a_Move_Right");
        dWV = crm.fE("a_Move_Up");
        dWW = crm.fE("a_Move_Down");
        dWX = crm.fE("a_Move_Faster");
        dWY = crm.fE("a_Move_Slower");
        dWZ = crm.fE("a_Toggle_AutoCrouch");
        dXa = crm.fE("a_Toggle_AutoRun");
        dXb = crm.fE("a_Lean_Left");
        dXc = crm.fE("a_Lean_Right");
        dXd = crm.fE("a_Rotate_Along_X_Axis");
        dXe = crm.fE("a_Rotate_Along_Y_Axis");
        dXf = crm.fE("a_Rotate_Along_Z_Axis");
        dXg = crm.fE("a_Rotate_Up");
        dXh = crm.fE("a_Rotate_Down");
        dXi = crm.fE("a_Rotate_Left");
        dXj = crm.fE("a_Rotate_Right");
        dXk = crm.fE("a_Alternative_Use");
        dXl = crm.fE("a_Gank");
        dXm = crm.fE("a_Parry");
        dXn = crm.fE("a_Revive");
        dXo = crm.fE("a_Use");
        lFH = crm.fE("a_Rest");
        dXp = crm.fE("a_Add_fixed_modifier");
        dXq = crm.fE("a_Add_random_modifier");
        dXr = crm.fE("a_Do_Camera_Front_View");
        dXs = crm.fE("a_Do_Camera_Back_View");
        dXt = crm.fE("a_Do_Camera_Left_View");
        dXu = crm.fE("a_Do_Camera_Right_View");
        dXv = crm.fE("a_TestAction1");
        dXw = crm.fE("a_TestAction2");
        dXx = crm.fE("a_TestAction3");
        dXy = crm.fE("a_TestAction4");
        dXz = crm.fE("a_Toggle_First_Person_Hands");
    }

    private static int fE(String string) {
        assert (string != null);
        int n2 = dXA.getType(string);
        if (n2 <= 0) {
            return -1;
        }
        return n2;
    }

    public static String[] aiV() {
        ArrayList arrayList = kvs.cgy();
        crm.a(dXA.awh(), arrayList);
        return arrayList.toArray(new String[arrayList.size()]);
    }

    public static void aiW() {
        List list = fti.aWv();
        boolean bl2 = false;
        int n2 = list.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3;
            if (!((bet)list.get((int)i2)).Name.startsWith("a_") || (n3 = dXA.getType(((bet)list.get((int)i2)).Name)) > 0) continue;
            bl2 = true;
        }
        if (bl2) assert (false);
    }

    private static void a(fcv fcv2, List list) {
        fcv fcv3 = dXA.d(fcv2);
        while (fcv3 != null) {
            list.add(fcv3.getName());
            crm.a(fcv3, list);
            fcv3 = dXA.e(fcv3);
        }
    }

    static {
        dXA = hsj.bvF();
    }
}

