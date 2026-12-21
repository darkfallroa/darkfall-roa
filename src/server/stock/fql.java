// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public class fql {
    private int ano = 1024;
    private jvn cwX = new jvn();
    private Random gmU = new Random();

    public String aSV() {
        int n2 = this.gmU.nextInt(6) + 1;
        int n3 = this.gmU.nextInt(1) + 1;
        String string = this.cwX.aa(igs.Cq(n2), igs.Cy(n3));
        String string2 = "<CharacterSheet><FirstName>" + string + "</FirstName>" + "<LastName>QuickStart</LastName>" + "<Race>" + n2 + "</Race>" + "<Gender>" + n3 + "</Gender>" + "<Features>" + " <Feature>" + "  <Name>r_hair_01</Name>" + "</Feature>" + "</Features>" + "<BindstoneName>DFLauncherBindstone</BindstoneName>" + "<SkinToneValue>0.0</SkinToneValue>" + "<HairColorValue>0.0</HairColorValue>" + "</CharacterSheet>";
        return string2;
    }

    public int aSW() {
        ++this.ano;
        return this.ano;
    }

    public cyr bc(int n2, int n3) {
        cyr cyr2 = new cyr(SFPlayerAccessLevelType.PLAYER);
        cyr2.NodeID = n3;
        cyr2.gP = 18;
        cyr2.M = n2;
        cyr2.gS = "Ricki";
        cyr2.gR = "Ricki";
        return cyr2;
    }
}

