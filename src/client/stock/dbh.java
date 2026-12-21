// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dbh
extends cgf
implements dbi {
    public static final String tdy = dbh.class.getSimpleName();
    private Set tdz = ner.rzl();
    private List tea = new ArrayList();
    private final SFRaceAlliance teb;

    public dbh(SFRaceAlliance sFRaceAlliance) {
        this.teb = sFRaceAlliance;
    }

    @Override
    public void initialize() {
        super.initialize();
        dbj dbj2 = new dbj(this);
        dbj2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(dbj2);
    }

    @Override
    public void aap(Set set2) {
        SFGUID sFGUID = (SFGUID)net.bpaw.get((Object)this.teb);
        for (Cloneable cloneable : set2) {
            this.tdz.add(new SFGUID(cloneable.getNodeID(), sFGUID.getObjectSpaceGUID(), sFGUID.getObjectGUID()));
        }
        for (Cloneable cloneable : this.tea) {
            this.aba((SFMessageBase)cloneable);
        }
        this.tea = null;
    }

    public void aba(SFMessageBase sFMessageBase) {
        if (this.tdz.isEmpty()) {
            this.tea.add(sFMessageBase);
            return;
        }
        for (SFGUID sFGUID : this.tdz) {
            SFMessageBase sFMessageBase2 = (SFMessageBase)sFMessageBase.clone();
            sFMessageBase2.bfa(sFGUID);
            this.MessageDelegator.abd(sFMessageBase2);
        }
    }
}

