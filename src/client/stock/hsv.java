// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.gui.SFMessageGuiPersist;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFPersistentStore$Direction;

public class hsv
implements ndf {
    static final /* synthetic */ boolean crks;
    final /* synthetic */ SFGuiManagerDarkfall chjf;

    public hsv(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.chjf = sFGuiManagerDarkfall;
    }

    public void aaa(SFMessageGuiPersist sFMessageGuiPersist) {
        SFPersistentStore$Direction sFPersistentStore$Direction;
        switch (sFMessageGuiPersist.ahyi) {
            case LOAD: {
                sFPersistentStore$Direction = SFPersistentStore$Direction.INPUT;
                break;
            }
            case SAVE: {
                sFPersistentStore$Direction = SFPersistentStore$Direction.OUTPUT;
                break;
            }
            default: {
                if (!crks) {
                    throw new AssertionError();
                }
                return;
            }
        }
        if (sFPersistentStore$Direction == SFPersistentStore$Direction.OUTPUT) {
            this.chjf.vkd();
        } else {
            this.chjf.aac(sFPersistentStore$Direction);
            if (this.chjf.aois != null) {
                this.chjf.aois.aad(sFPersistentStore$Direction);
            }
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((SFMessageGuiPersist)object);
    }

    static {
        crks = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

