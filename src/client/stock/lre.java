// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lre {
    private static String beku = "persistance.db";
    private static final String bekv = "BEGIN TRANSACTION; CREATE TABLE IF NOT EXISTS `Inventory` (`ID`               INTEGER     NOT NULL PRIMARY KEY AUTOINCREMENT UNIQUE, `PersistentID`    TEXT        NOT NULL, `NameOfRoot`      TEXT        NOT NULL, `ContainerID`     TEXT        NOT NULL, `Type`            INTEGER     NOT NULL, `ItemUID`         TEXT        NOT NULL, `Slot`            INTEGER     DEFAULT 0, `X`               INTEGER     DEFAULT 0, `Y`               INTEGER     DEFAULT 0); CREATE INDEX IF NOT EXISTS Inventory_PersistentID_NameOfRoot ON Inventory (PersistentID, NameOfRoot); CREATE TABLE IF NOT EXISTS Windows (`ID`           INTEGER     NOT NULL PRIMARY KEY AUTOINCREMENT UNIQUE,PersistentName CHAR        NOT NULL,PersistentID   CHAR        NOT NULL,Width          INTEGER,Height         INTEGER,X              INTEGER     NOT NULL,Y              INTEGER     NOT NULL,Opacity        CHAR        DEFAULT 1.0,Sticky         BOOLEAN     DEFAULT 0,Open           BOOLEAN     DEFAULT 0,Clutterable    BOOLEAN     DEFAULT 0,Resizable      BOOLEAN     DEFAULT 0); CREATE INDEX IF NOT EXISTS Windows_PName_PID ON Windows (PersistentName, PersistentID); CREATE TABLE IF NOT EXISTS ActiveSkins (\n    SkinResource STRING,\n    SkinTier     STRING,\n    SkinID       INTEGER,\n    UNIQUE (SkinResource,SkinTier));COMMIT; ";

    public static String qmm() {
        return beku;
    }

    public static String qmn() {
        return bekv;
    }
}

