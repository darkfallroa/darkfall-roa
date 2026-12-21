// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import spenefett.util.SFGUID;
import spenefett.util.persistencenosql.SFMongoDB;

public class amz {
    private SFGUID fid;

    private mba aea(String string) {
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection(string);
        String string2 = this.fid.toString();
        try {
            mongoCollection.deleteOne(Filters.eq((String)"_id", (Object)string2.toString()));
        }
        catch (Exception exception) {
            // empty catch block
        }
        mba mba2 = new mba();
        mba2.chy(3);
        mba2.cib(0);
        return mba2;
    }

    public mba aac(String string, int n) {
        MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection(string);
        mba mba2 = new mba();
        try {
            mongoCollection.deleteMany(Filters.eq((String)"object_space", (Object)n));
            mba2.cib(0);
        }
        catch (Exception exception) {
            nhv.brk(exception.getMessage());
        }
        return mba2;
    }

    public mba agx(SFGUID sFGUID) {
        this.fid = sFGUID;
        switch (sFGUID.getNodeID()) {
            case 55: {
                return this.aac("remote_character_backpack", sFGUID.getObjectSpaceGUID());
            }
            case 56: {
                return this.aac("remote_character_bank", sFGUID.getObjectSpaceGUID());
            }
            case 71: {
                return this.aac("remote_character_bank2", sFGUID.getObjectSpaceGUID());
            }
            case 57: {
                return this.aac("remote_clan_vault", sFGUID.getObjectSpaceGUID());
            }
            case 58: {
                return this.aac("remote_clan_vault2", sFGUID.getObjectSpaceGUID());
            }
            case 59: {
                return this.aac("remote_clan_vault3", sFGUID.getObjectSpaceGUID());
            }
            case 69: {
                return this.aac("remote_local_storage", sFGUID.getObjectSpaceGUID());
            }
        }
        nhv.aav(5, "SFPersistenceDeleteFromMongo", "deleteAllStorageObject() StorageObject not listed NodeID: " + sFGUID.getNodeID());
        mba mba2 = new mba();
        mba2.cib(14);
        return mba2;
    }

    public mba agy(SFGUID sFGUID) {
        this.fid = sFGUID;
        switch (sFGUID.getNodeID()) {
            case 50: {
                this.aea("character_harvested");
                this.aea("character_kills");
                this.aea("character_tracked_tasks");
                this.aea("character_use_skills");
                this.aea("character_annotations");
                this.aea("character_bestiary");
                return this.aea("pso");
            }
            case 51: {
                mba[] mbaArray = new mba[]{this.aea("clan_politics"), this.aea("clan_player_politics"), this.aea("clan_kos")};
                return mbaArray[0];
            }
            case 72: {
                return this.aea("alliance");
            }
            case 52: {
                return this.aea("clan");
            }
            case 53: {
                return this.aea("cities");
            }
            case 54: {
                this.aea("character_backpack");
                this.aea("character_bank");
                this.aea("character_bank2");
                this.aea("character_unclaimed_rewards");
                return this.aea("character_data");
            }
            case 55: {
                return this.aea("remote_character_backpack");
            }
            case 56: {
                return this.aea("remote_character_bank");
            }
            case 71: {
                return this.aea("remote_character_bank2");
            }
            case 57: {
                return this.aea("remote_clan_vault");
            }
            case 58: {
                return this.aea("remote_clan_vault2");
            }
            case 59: {
                return this.aea("remote_clan_vault3");
            }
            case 62: {
                return this.aea("spawnable_object_container");
            }
            case 63: {
                return this.aea("reimbursed");
            }
            case 64: {
                return this.aea("pso_titles");
            }
            case 65: {
                return this.aea("skill_extension_container");
            }
            case 66: {
                return this.aea("village");
            }
            case 67: {
                return this.aea("fortress_system");
            }
            case 68: {
                return this.aea("local_storage");
            }
            case 69: {
                return this.aea("remote_local_storage");
            }
            case 70: {
                return this.aea("clan_conquest_newest");
            }
            case 73: {
                return this.aea("obelisk_data");
            }
        }
        nhv.aav(5, "SFPersistenceDeleteFromMongo", "deleteStorageObject() StorageObject not listed NodeID: " + sFGUID.getNodeID());
        mba mba2 = new mba();
        mba2.cib(14);
        return mba2;
    }
}

