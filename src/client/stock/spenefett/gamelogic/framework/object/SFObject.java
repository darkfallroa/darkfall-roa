// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object;

import spenefett.gamelogic.framework.object.SFObject$States;
import spenefett.util.SFGUID;

public class SFObject {
    public static final String DEFAULT_DESCRIPTIONFILENAME = "n/a";
    protected SFObject$States CurrentObjectState = SFObject$States.UNINITIALIZED;
    public boolean Initialized = false;
    protected boolean ScheduledForRemoval = false;
    public boolean CleanedUp = false;
    public SFGUID GUID = null;
    protected int ObjectType = 0;
    protected String ObjectDescriptionFilename = "n/a";
    protected boolean WorldbuilderSaveable = true;

    public final boolean isInitialized() {
        return this.Initialized;
    }

    public final boolean isScheduledForRemoval() {
        return this.ScheduledForRemoval;
    }

    public void setScheduledForRemoval() {
        this.ScheduledForRemoval = true;
    }

    public final SFGUID getGUID() {
        return this.GUID;
    }

    public final int hashCode() {
        if (this.GUID == null) {
            return super.hashCode();
        }
        return ~this.GUID.hashCode();
    }

    public final void setGUID(SFGUID sFGUID) {
        nfz.aaa(sFGUID, this);
        this.GUID = this.GUID == null ? sFGUID : sFGUID;
    }

    public final int getObjectType() {
        return this.ObjectType;
    }

    public final void setObjectType(int n) {
        this.ObjectType = n;
    }

    public final String getObjectDescriptionFilename() {
        return this.ObjectDescriptionFilename;
    }

    public final void setObjectDescriptionFilename(String string) {
        this.ObjectDescriptionFilename = string;
    }

    public void cleanUp() {
        this.CleanedUp = true;
    }

    public boolean equals(Object object) {
        if (object instanceof SFObject) {
            return ((SFObject)object).getGUID().equals(this.GUID);
        }
        return false;
    }

    public final String getObjectName() {
        return bbi.aqq(this.ObjectType);
    }

    public void initialize() {
        assert (this.GUID != null) : "You must set the GUID before calling Initialize() !";
        this.Initialized = true;
    }

    public void reset() {
        assert (this.ScheduledForRemoval);
        this.Initialized = false;
        this.GUID = null;
    }

    protected final SFGUID convertToLocalGUID(SFGUID sFGUID) {
        return net.acu(sFGUID, this.GUID.getNodeID());
    }

    public void copyValues(SFObject sFObject) {
        sFObject.setObjectType(this.ObjectType);
        sFObject.setObjectDescriptionFilename(this.ObjectDescriptionFilename);
    }

    public boolean isCleanedUp() {
        return this.CleanedUp;
    }

    public boolean isReadyToRun() {
        return true;
    }

    public boolean isRunning() {
        return true;
    }

    public boolean isWorldbuilderSaveable() {
        return this.WorldbuilderSaveable;
    }

    public void setWorldbuilderSaveable(boolean bl) {
        this.WorldbuilderSaveable = bl;
    }
}

