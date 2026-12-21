// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Queue;
import spenefett.gamelogic.framework.stats.database.SFStatsDatabaseObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGamelogicInfo;

public class dzo
extends cgf
implements dzz {
    private boolean aarn = false;
    private dzr aaro = null;
    private eaa aarp = null;
    private eac aarq = null;
    private eae aarr = null;
    private int aars = 0;
    private Queue aart = ner.rzo();
    public static final int aaru = 12;
    public static final int aarv = 13;

    @Override
    public void cleanUp() {
        if (this.aaro != null) {
            this.MessageDelegator.aoi(this.aaro.getGUID());
        }
        if (this.aarp != null) {
            this.MessageDelegator.aoi(this.aarp.getGUID());
        }
        if (this.aarq != null) {
            this.MessageDelegator.aoi(this.aarq.getGUID());
        }
        if (this.aarr != null) {
            this.MessageDelegator.aoi(this.aarr.getGUID());
        }
        super.cleanUp();
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.getGUID().getNodeID() == 102) {
            this.aarn = true;
            this.aaro = new dzr(this);
            this.aaro.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.aaro);
            this.aarp = new eaa(this);
            this.aarp.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.aarp);
            this.aarq = new eac(this);
            this.aarq.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.aarq);
            this.aarr = new eae(this);
            this.aarr.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.aarr);
            this.kfj();
            this.kfk();
            dzn.aaa(this);
            this.kfl();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (!this.aarn) {
            return;
        }
        boolean bl = false;
        if (this.aaro.aao(sFMessageBase)) {
            this.aaro.receiveMessage(sFMessageBase);
            bl = true;
        }
        if (this.aarp.aao(sFMessageBase)) {
            this.aarp.receiveMessage(sFMessageBase);
            bl = true;
        }
        if (this.aarq.aao(sFMessageBase)) {
            this.aarq.receiveMessage(sFMessageBase);
            bl = true;
        }
        if (this.aarr.aao(sFMessageBase)) {
            this.aarr.receiveMessage(sFMessageBase);
            bl = true;
        }
        if (sFMessageBase.kor() == 8713) {
            bl = true;
        }
        if (!bl) {
            nhv.aav(5, this.getClass().getSimpleName(), "receiveMessage() : Unhandled Message Received!!!... Message = " + String.valueOf(sFMessageBase));
            super.receiveMessage(sFMessageBase);
            assert (false);
        }
    }

    private void kfj() {
        String string = SFStatsDatabaseObject.khc();
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "storeTileIDSNamesInDB() : Failed to generate SQL to delete all tile IDs entries!!!");
            assert (false);
            return;
        }
        this.aaa(new dzx(string));
        String[] stringArray = new String[SFGamelogicInfo.sdw().size()];
        String[] stringArray2 = new String[SFGamelogicInfo.sdw().size()];
        int n = 0;
        for (Map.Entry entry : SFGamelogicInfo.sdw().entrySet()) {
            stringArray[n] = (String)entry.getKey();
            stringArray2[n] = (String)entry.getValue();
            ++n;
        }
        string = SFStatsDatabaseObject.aaa(stringArray, stringArray2);
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "storeTileIDSNamesInDB() : Failed to generate SQL to insert all tile IDs entries!!!");
            assert (false);
            return;
        }
        this.aaa(new dzx(string));
    }

    private void kfk() {
        String string = SFStatsDatabaseObject.khb();
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "setAllPlayersToLoggedOut() : Failed to generate SQL to set all players' states to logged-out!!!");
            assert (false);
            return;
        }
        this.aaa(new dzx(string));
    }

    private void kfl() {
        String string = SFStatsDatabaseObject.khd();
        if (string == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "recreateHighscoreTables() : Failed to generate SQL to start the high-score management system!!!");
            assert (false);
            return;
        }
        this.aaa(new dzx(string));
    }

    public void aaa(dzw dzw2) {
        if (dzw2 == null) {
            return;
        }
        if (dzw2.getGUID() == null) {
            dzw2.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(dzw2);
        }
        dzw2.aaa(this);
        if (this.aars >= 10) {
            this.aart.add(dzw2);
        } else if (dzw2.kgs()) {
            ++this.aars;
        } else {
            nhv.aav(5, this.getClass().getSimpleName(), "handleNewDatabaseWorker() : Worker failed to start work!... Worker = " + String.valueOf(dzw2));
            assert (false);
        }
    }

    private void kfm() {
        dzw dzw2;
        if (this.aart.isEmpty()) {
            return;
        }
        while (this.aars < 10 && !this.aart.isEmpty() && (dzw2 = (dzw)this.aart.poll()) != null) {
            if (dzw2.kgs()) {
                ++this.aars;
                continue;
            }
            nhv.aav(5, this.getClass().getSimpleName(), "startPendingDatabaseWorker() : Worker failed to start work!... Worker = " + String.valueOf(dzw2));
            assert (false);
        }
    }

    @Override
    public void aab(dzw dzw2) {
        if (dzw2 == null) {
            return;
        }
        --this.aars;
        nhv.aav(5, this.getClass().getSimpleName(), "workFailed() : Database worker failed to complete its work!!!... Worker = " + String.valueOf(dzw2));
        assert (false);
        this.MessageDelegator.aoi(dzw2.getGUID());
        this.kfm();
    }

    @Override
    public void aac(dzw dzw2) {
        if (dzw2 == null) {
            return;
        }
        --this.aars;
        this.MessageDelegator.aoi(dzw2.getGUID());
        this.kfm();
    }
}

