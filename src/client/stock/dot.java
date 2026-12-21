// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dot
extends cgf {
    private List xwb = null;
    private List xwc = null;
    private static final SFVector3 xwd = new SFVector3(0.0f, 0.0f, -1.0f);

    @Override
    public void initialize() {
        super.initialize();
        this.jcr();
    }

    public afk aaa(SFVector3 sFVector3, nir nir2, SFVector3 sFVector32, SFGUID sFGUID) {
        afk afk2;
        if (sFGUID == null) {
            return null;
        }
        cjc cjc2 = (cjc)this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (cjc2 == null) {
            return null;
        }
        Map map2 = afl.acb(cjc2.getFileName());
        if (map2 == null) {
            return null;
        }
        String string = this.aaa(sFVector3, nir2, sFVector32);
        if (string == null) {
            // empty if block
        }
        if ((afk2 = (afk)map2.get(string)) == null) {
            return null;
        }
        return afk2;
    }

    private String aaa(SFVector3 sFVector3, nir nir2, SFVector3 sFVector32) {
        if (sFVector3 == null || nir2 == null || sFVector32 == null) {
            return this.vlc();
        }
        SFVector3 sFVector33 = nir2.akc(xwd);
        SFVector3 sFVector34 = new SFVector3(sFVector3);
        sFVector34.subtract(sFVector32);
        sFVector34.y = 0.0f;
        sFVector34.normalize();
        float f = SFVector3.dot(sFVector33, sFVector34);
        if (f >= 0.0f) {
            return this.vlc();
        }
        if (this.xwc.isEmpty()) {
            return null;
        }
        int n = (int)(Math.random() * (double)this.xwc.size());
        if (n >= this.xwc.size()) {
            n = this.xwc.size() - 1;
        }
        return (String)this.xwc.get(n);
    }

    private String vlc() {
        if (this.xwb.isEmpty()) {
            return null;
        }
        int n = (int)(Math.random() * (double)this.xwb.size());
        if (n >= this.xwb.size()) {
            n = this.xwb.size() - 1;
        }
        return (String)this.xwb.get(n);
    }

    private void jcr() {
        int n;
        this.xwb = ner.rzj();
        this.xwc = ner.rzj();
        String[] stringArray = new String[]{"AttachPoint_Target Front 01", "AttachPoint_Target Front 02", "AttachPoint_Target Front 03", "AttachPoint_Target Front 04", "AttachPoint_Target Front 05", "AttachPoint_Target Front 06", "AttachPoint_Target Front 07", "AttachPoint_Target Front 08", "AttachPoint_Target Front 09", "AttachPoint_Target Front 10"};
        String[] stringArray2 = new String[]{"AttachPoint_Target Back 01", "AttachPoint_Target Back 02", "AttachPoint_Target Back 03", "AttachPoint_Target Back 04", "AttachPoint_Target Back 05", "AttachPoint_Target Back 06", "AttachPoint_Target Back 07", "AttachPoint_Target Back 08", "AttachPoint_Target Back 09", "AttachPoint_Target Back 10"};
        for (n = 0; n < stringArray.length; ++n) {
            this.xwb.add(stringArray[n]);
        }
        for (n = 0; n < stringArray2.length; ++n) {
            this.xwc.add(stringArray2[n]);
        }
    }
}

