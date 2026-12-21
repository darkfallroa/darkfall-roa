// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;

class coc
implements aps {
    final /* synthetic */ jmd dQV;

    coc(jmd jmd2) {
        this.dQV = jmd2;
    }

    public void a(lwf lwf2) {
        Set set = jmd.a(this.dQV).keySet();
        String[] stringArray = new String[set.size()];
        set.toArray(stringArray);
        ejm ejm2 = (ejm)jmd.a(this.dQV, 2320, lwf2.cC());
        ejm2.fcl = stringArray;
        jmd.a(this.dQV, ejm2);
    }
}

