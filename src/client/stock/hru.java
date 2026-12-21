// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGUID;

public class hru {
    public static final hhq aobk = hhq.akxy;
    private final SFGuiDarkfall aobl;
    private boolean amkw;
    private final HashMap aobm = new HashMap();
    private final Map aobn = Collections.emptyMap();

    public hru(SFGuiDarkfall sFGuiDarkfall) {
        this.aobl = sFGuiDarkfall;
        this.amkw = true;
        this.bal(true);
        this.mhq();
    }

    public final void mhr() {
        assert (this.amkw);
        this.aau(this.aobn);
        this.bal(false);
        this.amkw = false;
    }

    private void mhq() {
        this.aau(this.aobl.mfz().aogl.omv());
    }

    private jxf aab(SFGUID sFGUID, nlg nlg2) {
        int n = -1;
        List list = this.aobl.mga();
        for (int i = 0; i < list.size(); ++i) {
            jxf jxf2 = (jxf)list.get(i);
            if (jxf2.osg() == null) {
                if (n != -1) continue;
                n = i;
                continue;
            }
            if (this.aobm.containsKey(jxf2.osg().aooe)) {
                assert (this.aobm.get(jxf2.osg().aooe) == jxf2);
                continue;
            }
            if (jxf2.osg().moa().equals(sFGUID)) {
                return jxf2;
            }
            if (!jxf2.osg().aooe.aal(nlg2)) continue;
            return jxf2;
        }
        if (n == -1) {
            return null;
        }
        return (jxf)list.get(n);
    }

    private void aau(Map map2) {
        Object object;
        assert (map2.size() <= 15);
        for (nlg nlg2 : map2.keySet()) {
            if (this.aobm.containsKey(nlg2)) continue;
            object = (hue)map2.get(nlg2);
            assert (((hue)object).aooe.aal(nlg2));
            jxf jxf2 = this.aab(((hue)object).moa(), ((hue)object).aooe);
            jxf2.aac((hue)object);
            this.aobm.put(((hue)object).aooe, jxf2);
            jxf2.mfo();
        }
        Iterator iterator = this.aobm.keySet().iterator();
        while (iterator.hasNext()) {
            nlg nlg2;
            nlg2 = (nlg)iterator.next();
            if (map2.containsKey(nlg2)) continue;
            object = (jxf)this.aobm.get(nlg2);
            ((hpd)object).mfp();
            ((jxf)object).aac((hue)null);
            iterator.remove();
        }
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

