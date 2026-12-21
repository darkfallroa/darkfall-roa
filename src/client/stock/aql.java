// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class aql
extends amu {
    private int fxe;
    private mbq fxc;
    private SFGUID esz = null;
    private String fte;

    public aql() {
        super(SFPersistenceWorkerType.UPDATE_CLAN_VAULT_LIST);
    }

    public void aab(mbq mbq2, SFGUID sFGUID) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerUpdateClanVaultList", "setStorageClanAndClanGUID: Can't set while working");
            assert (false);
            return;
        }
        this.fxc = mbq2;
        this.esz = sFGUID;
    }

    @Override
    protected void bmk() {
        this.fxe = 0;
        this.fte = null;
    }

    @Override
    protected void bmj() {
        if (this.esz == null) {
            this.adx("ClanGUID is invalid");
            return;
        }
        if (this.fxc == null) {
            this.adx("StorageClan is null");
            return;
        }
        String string = "DELETE FROM clan_vault WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND ClanGUID=" + this.esz.getGUID();
        this.aaa(string, null, false);
        ++this.fxe;
        string = null;
        Map map2 = ner.rzk();
        if (this.fxc.bjbu != null) {
            Object object;
            Object object2;
            this.aaa(map2, this.fxc.bjbu);
            Map map3 = ner.rzk();
            for (mcc mcc2 : map2.values()) {
                object2 = mcc2.bjcx;
                if (((String)object2).equalsIgnoreCase("root_container")) continue;
                if (!map3.containsKey(object2)) {
                    object = new nhz(object2, mcc2.gjm);
                    map3.put(object2, object);
                    continue;
                }
                object = (nhz)map3.get(object2);
                ((nhz)object).bszw = (Integer)((nhz)object).bszw + mcc2.gjm;
                map3.put(object2, object);
            }
            nhz[] nhzArray = map3.values().toArray(new nhz[map3.size()]);
            for (int i = 0; i < nhzArray.length; ++i) {
                object2 = nhzArray[i];
                object = "'" + (String)((nhz)object2).bszv + "'";
                int n = (Integer)((nhz)object2).bszw;
                string = string == null ? "INSERT INTO clan_vault(`GameID`,`WorldID`,`ClanGUID`,`ResourceName`,`Quantity`) VALUES (" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.esz.getGUID() + "," + (String)object + "," + n + ")" : string + ",(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.esz.getGUID() + "," + (String)object + "," + n + ")";
                if ((i + 1) % 10 != 0) continue;
                ++this.fxe;
                this.aaa(string, null, false);
                string = null;
            }
            if (string != null) {
                ++this.fxe;
                this.aaa(string, null, false);
                string = null;
            }
        }
    }

    private void aaa(Map map2, mcc mcc2) {
        map2.put(mcc2.ili, mcc2);
        mcc[] mccArray = mcc2.bjda;
        if (mccArray != null) {
            for (mcc mcc3 : mccArray) {
                if (mcc3.ili == null) continue;
                this.aaa(map2, mcc3);
            }
        }
    }

    @Override
    protected void aaa(amw amw2, noo noo2) {
        if (noo2.lrj() != 0) {
            this.fte = "Got error code " + noo2.lrj() + " for ClanGUID " + String.valueOf(this.esz);
            nhv.aav(5, "SFPersistenceWorkerUpdateClanVaultList", "handleQueryResults: " + this.fte);
        }
        --this.fxe;
        if (this.fxe == 0) {
            this.adx(this.fte);
        }
    }
}

