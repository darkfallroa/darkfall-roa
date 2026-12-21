// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.managers;

import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.darkfall.managers.SFManagerForTerritoryControl$LAWLESS_SETTINGS;
import spenefett.gui.darkfall.managers.SFManagerForTerritoryControl$SESSIONSTATE;
import spenefett.util.SFGUID;

public class SFManagerForTerritoryControl {
    public static final nhw avmq = hhq.akxy;
    private final njj avmr;
    private final SFManagerForCharacter avms;
    private final nfo avmt = new nfo();
    private SFManagerForTerritoryControl$SESSIONSTATE avmu = SFManagerForTerritoryControl$SESSIONSTATE.INACTIVE;
    private SFManagerForTerritoryControl$LAWLESS_SETTINGS avmv = SFManagerForTerritoryControl$LAWLESS_SETTINGS.LAWFUL_LAWFUL;
    public boolean agfy = false;
    public int lem = 0;
    public boolean agkv = false;
    public boolean agku = false;
    public long kvj = 0L;
    private double avmw = 0.0;
    public SFGUID esz = null;
    public SFGUID lms = null;
    private final ndf avmx = new jqj(this);

    public SFManagerForTerritoryControl(njj njj2, SFManagerForCharacter sFManagerForCharacter) {
        this.avmr = njj2;
        this.avms = sFManagerForCharacter;
        this.bal(true);
    }

    public final ndi oob() {
        return this.avmt;
    }

    public SFManagerForTerritoryControl$SESSIONSTATE ooc() {
        return this.avmu;
    }

    public SFManagerForTerritoryControl$LAWLESS_SETTINGS ood() {
        return this.avmv;
    }

    public long dxe() {
        return this.kvj;
    }

    public double ooe() {
        return this.avmw;
    }

    public int eff() {
        return this.lem;
    }

    public void ogb() {
        assert (this.avmu != SFManagerForTerritoryControl$SESSIONSTATE.INACTIVE);
        this.avmu = SFManagerForTerritoryControl$SESSIONSTATE.INACTIVE;
        this.avmt.say();
    }

    public void aab(boolean bl, boolean bl2, boolean bl3) {
        this.avmr.btqb.aah(ext.aaa(this.avmr.btqa, this.esz, bl, bl2, this.lms, bl3));
    }

    public boolean oof() {
        return this.agku;
    }

    public boolean oog() {
        return this.agkv;
    }

    public void dispose() {
        this.bal(false);
    }

    private void bal(boolean bl) {
        this.avmr.btpz.aab(bl, exv.class, this.avmx);
    }

    public void initialize() {
        if (this.agfy) {
            this.avmu = SFManagerForTerritoryControl$SESSIONSTATE.EVIL;
            this.avmv = SFManagerForTerritoryControl$LAWLESS_SETTINGS.LAWLESS;
        } else {
            this.avmu = SFManagerForTerritoryControl$SESSIONSTATE.GOOD;
            this.avmv = this.agkv && this.agku ? SFManagerForTerritoryControl$LAWLESS_SETTINGS.LAWLESS : (!this.agkv && this.agku ? SFManagerForTerritoryControl$LAWLESS_SETTINGS.LAWFUL_LAWLESS : SFManagerForTerritoryControl$LAWLESS_SETTINGS.LAWFUL_LAWFUL);
        }
        this.avmt.say();
    }
}

