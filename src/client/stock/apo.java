// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class apo
extends amn {
    private aqh ful = null;
    private Map fum = ner.rzk();

    public apo() {
        super(SFPersistenceWorkerType.MICROTRANSACION_SCAN);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.ful = (aqh)this.aaj(new aqh());
    }

    @Override
    protected void bmj() {
        String string = "SELECT t1.TransactionID, t1.AccountID, t1.ProductName, t1.Quantity, t1.Received, t2.CharacterID from accounts.microtransaction t1, darkfall.login_characters t2 WHERE t1.AccountID = t2.AccountID";
        this.ful.aaa(false, true, string);
        this.aaa(this.ful);
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.adx("Child Error");
            return;
        }
        if (this.ful.bta() == null) {
            this.adx(null);
            return;
        }
        if (this.ful.bta().lrj() != 0) {
            this.adx("Query error: " + this.ful.bta().lrj());
            return;
        }
        for (int i = 0; i < this.ful.bta().sql().length; ++i) {
            int n = ((nom)this.ful.bta().sql()[i].sqn()[0]).getValue();
            int n2 = ((nom)this.ful.bta().sql()[i].sqn()[1]).getValue();
            String string = ((noq)this.ful.bta().sql()[i].sqn()[2]).exk();
            int n3 = ((nom)this.ful.bta().sql()[i].sqn()[3]).getValue();
            int n4 = ((nom)this.ful.bta().sql()[i].sqn()[4]).getValue();
            int n5 = ((nom)this.ful.bta().sql()[i].sqn()[5]).getValue();
            SFGUID sFGUID = net.dwn(n5);
            gur gur2 = (gur)this.MessageDelegator.aap(28417, this.GUID, sFGUID);
            gur2.aaut = n;
            gur2.aol = n2;
            gur2.ProductName = string;
            gur2.gjm = n3;
            gur2.ajwy = n4 == 1;
            gur2.dfe = n5;
            this.MessageDelegator.abd(gur2);
        }
        this.adx(null);
    }

    @Override
    protected void bmk() {
    }

    @Override
    public void cleanUp() {
        this.aai(this.ful);
        super.cleanUp();
    }
}

