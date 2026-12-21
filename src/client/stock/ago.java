// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class ago {
    private int dcl = 1024;
    private niv dcm = new niv();
    private Random dcn = new Random();

    public String ary() {
        int n = this.dcn.nextInt(6) + 1;
        int n2 = this.dcn.nextInt(1) + 1;
        String string = this.dcm.adb(SFDarkfallConstants.aal(n), SFDarkfallConstants.aau(n2));
        String string2 = "<CharacterSheet><FirstName>" + string + "</FirstName><LastName>QuickStart</LastName><Race>" + n + "</Race><Gender>" + n2 + "</Gender><Features> <Feature>  <Name>r_hair_01</Name></Feature></Features><BindstoneName>DFLauncherBindstone</BindstoneName><SkinToneValue>0.0</SkinToneValue><HairColorValue>0.0</HairColorValue></CharacterSheet>";
        return string2;
    }

    public int arz() {
        ++this.dcl;
        return this.dcl;
    }

    public agw aap(int n, int n2) {
        agw agw2 = new agw(SFPlayerAccessLevelType.PLAYER);
        agw2.NodeID = n2;
        agw2.aol = 18;
        agw2.dfe = n;
        agw2.aoo = "Ricki";
        agw2.aon = "Ricki";
        return agw2;
    }
}

