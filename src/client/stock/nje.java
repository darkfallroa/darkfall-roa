// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants$ItemTier;
import spenefett.util.SFGamelogicInfo;

public class nje
extends njb
implements Comparable {
    private String btps = "";
    private String ResourceName = "";
    private int ID = -1;
    public static Comparator btpt = new njf();
    public static Comparator btpu = new njg();

    public void aaa(noj[] nojArray) {
        this.avy(((nom)nojArray[0]).getValue());
        this.setName(((noq)nojArray[1]).exk());
        this.abg(((noq)nojArray[2]).exk());
        this.bqy(((noq)nojArray[3]).exk());
        this.ata(((noq)nojArray[4]).exk());
        this.aac(SFPaperdollConstants$LayerTypes.valueOf(((noq)nojArray[5]).exk()));
        this.bsu(((noq)nojArray[6]).exk());
        this.setResourceName(((noq)nojArray[7]).exk());
        this.setType(SFGamelogicInfo.sby().arm(this.getResourceName()));
        this.aaa(new nkh(64, 64, this.sav(), true, true));
    }

    public int eld() {
        return this.ID;
    }

    public void avy(int n) {
        this.ID = n;
    }

    public String sjo() {
        return this.btps;
    }

    public void bsu(String string) {
        this.btps = string;
    }

    public String getResourceName() {
        return this.ResourceName;
    }

    public void setResourceName(String string) {
        this.ResourceName = string;
    }

    public int aac(nje nje2) {
        SFResourceConstants$ItemTier sFResourceConstants$ItemTier = SFResourceConstants$ItemTier.valueOf(this.btps);
        SFResourceConstants$ItemTier sFResourceConstants$ItemTier2 = SFResourceConstants$ItemTier.valueOf(nje2.btps);
        return sFResourceConstants$ItemTier.compareTo(sFResourceConstants$ItemTier2);
    }
}

