// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class apm
extends amn {
    private aqh fuh = null;
    private Map fui = ner.rzk();

    public apm() {
        super(SFPersistenceWorkerType.ANNOUNCEMENT_SCAN);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fuh = (aqh)this.aaj(new aqh());
    }

    @Override
    protected void bmj() {
        String string = "SELECT AnnouncementID, CharacterID, Created, Message FROM darkfall.announcement where Active=1 ORDER BY AnnouncementID DESC LIMIT 5";
        this.fuh.aaa(false, true, string);
        this.aaa(this.fuh);
    }

    @Override
    protected void aaa(amt amt2, boolean bl) {
        if (bl) {
            this.adx("Child Error");
            return;
        }
        if (this.fuh.bta() == null) {
            this.adx(null);
            return;
        }
        if (this.fuh.bta().lrj() != 0) {
            this.adx("Query error: " + this.fuh.bta().lrj());
            return;
        }
        ArrayList<afh> arrayList = new ArrayList<afh>();
        if (this.fuh.bta().sql() == null) {
            enw enw2 = (enw)this.MessageDelegator.aap(29697, this.GUID, net.bozb);
            enw2.afrq = new afh[0];
            this.MessageDelegator.abd(enw2);
            this.adx(null);
            return;
        }
        for (int i = 0; i < this.fuh.bta().sql().length; ++i) {
            int n = ((nom)this.fuh.bta().sql()[i].sqn()[0]).getValue();
            int n2 = ((nom)this.fuh.bta().sql()[i].sqn()[1]).getValue();
            String string = ((noq)this.fuh.bta().sql()[i].sqn()[2]).exk();
            String string2 = ((noq)this.fuh.bta().sql()[i].sqn()[3]).exk();
            nhv.aav(0, "SFPersistenceWorkerScanAnnouncementsTable(" + this.getClass().getSimpleName() + ")", "AnnouncementID: " + n + " CharacterID: " + n2 + " created: " + string + " Message: " + string2);
            afh afh2 = new afh();
            afh2.bgp = n;
            afh2.bgq = Timestamp.valueOf(string).getTime();
            afh2.ahu = string2;
            arrayList.add(afh2);
        }
        enw enw3 = (enw)this.MessageDelegator.aap(29697, this.GUID, net.bozb);
        enw3.afrq = arrayList.toArray(new afh[0]);
        this.MessageDelegator.abd(enw3);
        this.adx(null);
    }

    @Override
    protected void bmk() {
    }

    @Override
    public void cleanUp() {
        this.aai(this.fuh);
        super.cleanUp();
    }
}

