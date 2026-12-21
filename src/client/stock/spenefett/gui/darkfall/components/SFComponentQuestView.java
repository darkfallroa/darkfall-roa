// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.components.SFComponentQuestView$OutcomeEnum;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class SFComponentQuestView
extends kpb {
    private final SFControlButton ashm;
    private final SFControlButton ashn;
    private final nfo asho = new nfo();
    private final ndk ashp = new ivr(this);
    private final ndk ashq = new ivs(this);
    private final ndn ashr = new ivt(this);
    private final ndn ashs = new ivu(this);
    public boolean Initialized;
    private SFComponentQuestView$OutcomeEnum asht;

    public SFComponentQuestView(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, cbi cbi2) {
        super((kbr)sFGuiDarkfall, string, sFPoint, SFSize.btwg, sFGuiDarkfall.axat);
        lfq lfq2 = sFGuiDarkfall.awyx;
        SFSize sFSize = new SFSize(81, 38);
        int n = 8;
        int n2 = 8;
        Object object = new SFSize(588, 401);
        Object object2 = new nkh(((SFSize)object).W, ((SFSize)object).H, "gui/quest_factions/qf_background.dds");
        SFComponent sFComponent = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(0, 0), (SFSize)object, (nkh)object2);
        this.aal(sFComponent);
        ((kuo)sFComponent).abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
        object = sFGuiDarkfall.awvt;
        object2 = cbi2.fiw().fjh();
        sFComponent = new SFComponentText(sFGuiDarkfall, null, new SFPoint(28, 15), new SFSize(350, 24), (kwy)object, (String)object2);
        this.aal(sFComponent);
        object = new SFSize(199, 283);
        object2 = cbi2.fja();
        sFComponent = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(385, 36), (SFSize)object, (nkh)object2);
        this.aal(sFComponent);
        ((kuo)sFComponent).abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
        object = new SFSize(359, 256);
        object2 = new SFPoint(18, 39);
        sFComponent = new lev(sFGuiDarkfall, null, (SFPoint)object2, (SFSize)object, sFGuiDarkfall.axaf, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.Always);
        this.aal(sFComponent);
        ivq ivq2 = new ivq(sFGuiDarkfall, null, ((SFSize)object).W - 38, cbi2);
        ((lev)sFComponent).pvk().ouf().aaa(ivq2);
        if (cbi2.fje() > 0) {
            object = nfb.bswc.aad(new nls(cbi2.fje())).fjh();
            object2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(105, 300), new SFSize(220, 16), sFGuiDarkfall.awwn, (String)object);
            this.aal((SFComponent)object2);
        }
        object = new SFPoint(400, 346);
        this.ashm = new lfp((kbr)sFGuiDarkfall, null, (SFPoint)object, sFSize, SFControlButton$Mode.Click, lfq2, nfb.bqlf.fjh());
        this.ashm.pti().aaa(true, this.ashp);
        this.aal(this.ashm);
        object = new SFPoint(400 + sFSize.W + n2, 346);
        this.ashn = new lfp((kbr)sFGuiDarkfall, null, (SFPoint)object, sFSize, SFControlButton$Mode.Click, lfq2, nfb.bqlg.fjh());
        this.ashn.pti().aaa(true, this.ashq);
        this.aal(this.ashn);
        this.aaa(sFGuiDarkfall, cbi2);
        this.aak(new SFSize(588, 401));
    }

    private void aaa(SFGuiDarkfall sFGuiDarkfall, cbi cbi2) {
        int n = 320;
        int n2 = 17;
        int n3 = 10;
        int n4 = 64;
        int n5 = 64;
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        int n9 = 0;
        int n10 = 8;
        int n11 = 18;
        int n12 = n + n5 - n11;
        int n13 = 40;
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        for (cbl cbl2 : cbi2.fcm()) {
            Comparable comparable = sFListItemTree.dxj(cbl2.ocf);
            hry hry2 = hry.cxk(((ngx)comparable).getType());
            comparable = hry2.miq();
            if (cbl2.ocg > 0) {
                comparable = new nlx(cbl2.ocg);
            }
            String string = ((nlg)comparable).fjh();
            SFSize sFSize = ((SFGuiItemClass)hry2).fja().btxx;
            if (sFSize.H > 60 || sFSize.W > 60) {
                sFSize = new SFSize(60, 60);
            }
            if (n8 > 4) {
                nhv.aav(5, this.getClass().getSimpleName(), "makeRewards() : Text = " + string + ".No more slots for rewards.");
                assert (false);
                return;
            }
            n7 = n + (n5 / 2 - sFSize.H / 2);
            n6 = n8 == 0 ? n2 + (n4 / 2 - sFSize.W / 2) : n2 + n8 * (n4 + n3) + n4 / 2 - sFSize.W / 2;
            SFPoint sFPoint = new SFPoint(n6, n7);
            iot iot2 = new iot(sFGuiDarkfall, null, sFPoint, sFSize, null, hry2, false, false, true);
            this.aal(iot2);
            if (cbl2.ocf != SFResourceConstants.ulm) {
                n9 = String.valueOf(cbl2.ocg).length();
                SFPoint sFPoint2 = null;
                n13 = n9 > 3 ? (n13 -= n10 * (n9 - 3)) : 40;
                sFPoint2 = n8 == 0 ? new SFPoint(n2 + n13, n12) : new SFPoint(n2 + n8 * (n4 + n3) + n13, n12);
                kyo kyo2 = new kyo(this.axfv, null, sFPoint2, new SFSize(n9 * n10, n11), sFGuiDarkfall.awvf, string);
                this.aal(kyo2);
            }
            ++n8;
        }
    }

    public final SFComponentQuestView$OutcomeEnum nnu() {
        return this.asht;
    }

    public final ndi nnv() {
        return this.asho;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        this.Initialized = false;
        super.cne();
    }

    public void aaa(SFComponentQuestView$OutcomeEnum sFComponentQuestView$OutcomeEnum) {
        assert (this.Initialized);
        assert (this.asht == null);
        this.asht = sFComponentQuestView$OutcomeEnum;
        this.asho.say();
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.ashr, 13, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.ashs, 27, SFKeyModifier.SetOfNone);
    }
}

