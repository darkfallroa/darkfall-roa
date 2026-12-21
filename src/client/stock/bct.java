// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bct {
    public static void aaa(nfj[] nfjArray, SFGUID sFGUID, ekm ekm2, SFGUID sFGUID2) {
        nfj[] nfjArray2 = new nfj[nfjArray.length];
        for (int i = 0; i < nfjArray2.length; ++i) {
            nfjArray2[i] = new nfj();
            nfjArray2[i].Direction = new SFVector3(nfjArray[i].Direction);
            nfjArray2[i].jrv = nfjArray[i].jrv;
            nfjArray2[i].Position = new SFVector3(nfjArray[i].Position);
            nfjArray2[i].Speed = nfjArray[i].Speed;
        }
        grh grh2 = (grh)ekm2.aap(4617, sFGUID2, sFGUID);
        grh2.ConfigType = 64;
        grh2.mfo = nfjArray2;
        grh2.SkillType = SFSkillConstants.vyl;
        ekm2.abd(grh2);
    }

    public static void aaa(SFGUID sFGUID, ekm ekm2, SFGUID sFGUID2) {
        grj grj2 = (grj)ekm2.aap(4618, sFGUID2, sFGUID);
        grj2.SkillType = SFSkillConstants.vyl;
        ekm2.abd(grj2);
    }
}

