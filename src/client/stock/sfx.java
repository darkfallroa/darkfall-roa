// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

public final class sfx {
    public final int cvib;
    public final String cvic;
    public final String cvid;
    public final String cvie;
    public final String btps;
    public final int cvif;
    public final int cvig;
    public final int cvih;
    public final List cvii = new ArrayList();
    public final Map cvij;

    sfx(String[] stringArray) {
        this.cvib = sfv.cbv(stringArray[1]);
        this.cvic = stringArray[2];
        this.cvid = stringArray[3];
        this.cvie = stringArray[4];
        this.btps = stringArray[5];
        this.cvif = sfv.cbv(stringArray[6]);
        this.cvig = sfv.cbv(stringArray[7]);
        this.cvih = sfv.cbv(stringArray[8]);
        this.cvij = stringArray.length > 10 ? rfx.cjd(stringArray[10]) : new LinkedHashMap();
        this.cvii.addAll(this.cvij.keySet());
    }

    public String displayName() {
        nlg nlg2 = SFResourceConstants.brs(this.cvib);
        String string = nlg2 != null ? nlg2.fjh() : String.valueOf(this.cvib);
        return this.cvic.isEmpty() ? string : string + " " + this.cvic;
    }
}

