// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo$TileRating;

public class dix
extends diw {
    private SFObjectSpaceManager ekq = null;

    @Override
    public void initialize() {
        super.initialize();
        this.ekq = this.MessageDelegator.kbw().kbs();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4623: {
                this.aaa((gqr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gqr gqr2) {
        SFObject sFObject = this.ekq.aad(gqr2.aom);
        if (sFObject == null) {
            return;
        }
        if (!(sFObject instanceof css)) {
            return;
        }
        css css2 = (css)sFObject;
        int n = css2.getResourceType();
        if (SFDarkfallConfig.saf() && gqr2.ajqx != null) {
            if (n == SFResourceConstants.udj) {
                return;
            }
            gqr2.ajqx.multiply(0.25f);
        } else {
            SFGUID sFGUID = css2 instanceof cuv ? azk.bui(((cuv)css2).hgm()) : null;
            int n2 = css2.gvx().adj(1296);
            boolean bl = css2.gvx().ada(1312);
            boolean bl2 = gqr2.aom.equalsWithoutNodeID(gqr2.hjk);
            azk azk2 = gqr2.CauseObjectDuelData;
            SFGUID sFGUID2 = azk2 == null ? null : azk2.evu(css2.getGUID().getObjectSpaceGUID());
            SFDarkfallConstants$PvpFlag sFDarkfallConstants$PvpFlag = SFDarkfallConstants$PvpFlag.getFlag(css2.gvx().adj(11104));
            if (!bl2) {
                SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo$TileRating.valueByOrdinal(css2.gvx().adj(9843));
                if (!SFDarkfallAlignmentRules.aab(gqr2.CauseObjectLawful, SFDarkfallAlignmentRules.aaa(bl, n2, sFDarkfallConstants$PvpFlag), bl, gqr2.hjl, n, sFGamelogicInfo$TileRating, sFGUID2, sFGUID)) {
                    return;
                }
            }
        }
        css2.haq().acw(gqr2.ajqx);
    }
}

