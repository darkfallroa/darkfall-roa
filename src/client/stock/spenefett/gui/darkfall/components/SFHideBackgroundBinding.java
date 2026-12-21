// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gui.darkfall.SFDocumentOptionsGui$HideBackgroundWindow;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFHideBackgroundBinding$Mode;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.util.SFColorRGBA;

public final class SFHideBackgroundBinding {
    private final SFGuiDarkfall cvbm;
    public final npu cvbn;
    public final npu cvbo;
    private final List cvbp = new ArrayList();
    private final List cvbq = new ArrayList();
    private final Map cvbr = new HashMap();
    private final List cvbs = new ArrayList();
    private final ndk cvbt = new ses(this);
    private final sev cvbu = new set(this);
    private final boolean cvbv;

    public static void aaa(sev sev2, List list, List list2) {
        SFHideBackgroundBinding$Mode sFHideBackgroundBinding$Mode = sev2.ydd();
        for (SFHideBackgroundBinding$Mode sFHideBackgroundBinding$Mode2 : SFHideBackgroundBinding$Mode.values()) {
            if (sFHideBackgroundBinding$Mode2 == sFHideBackgroundBinding$Mode) continue;
            list.add(SFHideBackgroundBinding.aac(sFHideBackgroundBinding$Mode2));
            list2.add(new ser(sev2, sFHideBackgroundBinding$Mode2));
        }
    }

    private static String aac(SFHideBackgroundBinding$Mode sFHideBackgroundBinding$Mode) {
        switch (sFHideBackgroundBinding$Mode.ordinal()) {
            case 0: {
                return nfb.ckij.fjh();
            }
            case 1: {
                return nfb.ckii.fjh();
            }
        }
        return nfb.cydk.fjh();
    }

    public SFHideBackgroundBinding aaa(seu seu2) {
        this.cvbs.add(seu2);
        return this;
    }

    public SFHideBackgroundBinding(SFGuiDarkfall sFGuiDarkfall, SFDocumentOptionsGui$HideBackgroundWindow sFDocumentOptionsGui$HideBackgroundWindow) {
        this.cvbm = sFGuiDarkfall;
        this.cvbv = sFDocumentOptionsGui$HideBackgroundWindow.isAlwaysHidden();
        this.cvbn = sFGuiDarkfall.anvb.aad(sFDocumentOptionsGui$HideBackgroundWindow);
        this.cvbo = sFGuiDarkfall.anvb.aae(sFDocumentOptionsGui$HideBackgroundWindow);
    }

    public SFHideBackgroundBinding abz(SFComponent sFComponent) {
        if (sFComponent != null) {
            this.cvbp.add(sFComponent);
        }
        return this;
    }

    public SFHideBackgroundBinding aca(SFComponent sFComponent) {
        if (sFComponent != null) {
            this.cvbq.add(sFComponent);
        }
        return this;
    }

    public void bdb(boolean bl) {
        this.cvbn.sqw().aaa(bl, this.cvbt);
        this.cvbo.sqw().aaa(bl, this.cvbt);
        this.cvbm.mgb().aaa(bl, this.cvbt);
        if (bl) {
            this.xvr();
        }
    }

    public boolean ykd() {
        return this.cvbv || this.cvbo.sse() || this.cvbn.sse() && !this.cvbm.mgd();
    }

    private boolean yke() {
        return this.ykd() && !this.cvbm.mgd();
    }

    public void xvr() {
        boolean bl = this.ykd();
        SFColorRGBA sFColorRGBA = bl ? new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.0f) : null;
        for (Object object : this.cvbp) {
            if (!((SFComponent)object).ouu()) continue;
            if (object instanceof kvo) {
                Object object2 = (sew)this.cvbr.get(object);
                if (object2 == null) {
                    object2 = new sew(((kvo)object).pof());
                    this.cvbr.put(object, object2);
                }
                ((kvo)object).abw(sFColorRGBA != null ? sFColorRGBA : ((sew)object2).cvcb);
                continue;
            }
            if (!(object instanceof SFComponentBorder)) continue;
            ((SFComponentBorder)object).adf(sFColorRGBA != null ? sFColorRGBA : SFColorRGBA.COLORSHIFT_NEUTRAL);
        }
        boolean bl2 = this.yke();
        for (Object object2 : this.cvbq) {
            if (!((SFComponent)object2).ouu()) continue;
            ((SFComponent)object2).bew(bl2);
        }
        for (Object object2 : this.cvbs) {
            object2.byl(bl);
        }
    }

    public void aan(List list, List list2) {
        if (!this.cvbv) {
            SFHideBackgroundBinding.aaa(this.cvbu, list, list2);
        }
    }

    public void xrs() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.aan(arrayList, arrayList2);
        if (arrayList.isEmpty()) {
            return;
        }
        this.cvbm.aaa(arrayList.toArray(new String[arrayList.size()]), arrayList2.toArray(new ndk[arrayList2.size()]));
    }
}

