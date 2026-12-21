// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.warpgate.clan.SFWarpGateClanManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class ebb
extends cgf
implements cgj {
    private SFWarpGateClanManager aaxr = null;
    private ebp aaxs = null;

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.aaxr = new SFWarpGateClanManager();
            this.aaxr.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.aaxr);
            this.aaxs = new ebp();
            this.aaxs.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.aaxs);
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 261: {
                break;
            }
            case 260: {
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11053: {
                this.aaa((gvq)sFMessageBase);
                break;
            }
            case 11054: {
                this.aaa((gvr)sFMessageBase);
                break;
            }
            case 13831: 
            case 13949: 
            case 13956: 
            case 13958: 
            case 18702: {
                this.aaxr.receiveMessage(sFMessageBase);
                break;
            }
            case 30209: {
                this.aaxs.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.MessageDelegator.bel(this.aaxr.getGUID());
    }

    private void aaa(gvq gvq2) {
        String string = gvq2.dfh;
        SFGUID sFGUID = gvq2.dbz;
    }

    private void aaa(gvr gvr2) {
        SFGUID sFGUID = gvr2.dbz;
    }
}

