// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.gui;

import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class SFGuiMarkerRequestMessage
extends fpu {
    public boolean gnr;
    public int ID = -1;
    public SFGuiMarkerRequestMessage$OPERATION ahxr;
    public nlg ahxs;
    public nkh Texture;
    public SFVector3 ahxt;
    public SFGUID lkt;
    public float Rotation;
    public SFVector2 qsc;
    public int ResourceType;
    public int aigi = 0;
    public String[] ahxu = null;
    public int[] afnv = null;
    public int dnv = 0;
    public dea[] pkk;
    public SFVector3[] dns;
    public String dnm;
    public int afsf;
    public nlg ahxv;
    public nlg[] ahxw;
    public int cquh = 0;

    public static SFGuiMarkerRequestMessage aaa(ndj ndj2, SFGUID sFGUID, SFGUID sFGUID2, nlg nlg2, nkh nkh2, SFVector3 sFVector3, float f, SFVector2 sFVector2, String string, int n) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)ndj2.atl(2571);
        sFGuiMarkerRequestMessage.bfa(sFGUID);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = sFGUID2;
        sFGuiMarkerRequestMessage.ahxs = nlg2;
        sFGuiMarkerRequestMessage.Texture = nkh2;
        sFGuiMarkerRequestMessage.ahxt = new SFVector3(sFVector3);
        sFGuiMarkerRequestMessage.Rotation = f;
        sFGuiMarkerRequestMessage.qsc = sFVector2;
        if (string != null || !string.isEmpty()) {
            sFGuiMarkerRequestMessage.dnm = string;
        } else if (n != SFRaceAlliance.UNKNOWN.ordinal()) {
            sFGuiMarkerRequestMessage.afsf = n;
        }
        return sFGuiMarkerRequestMessage;
    }

    public static SFGuiMarkerRequestMessage aab(ndj ndj2, SFGUID sFGUID, SFGUID sFGUID2) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)ndj2.atl(2571);
        sFGuiMarkerRequestMessage.bfa(sFGUID);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = sFGUID2;
        return sFGuiMarkerRequestMessage;
    }

    public static SFGuiMarkerRequestMessage aaa(ndj ndj2, SFGUID sFGUID, SFGUID sFGUID2, nlg nlg2, nkh nkh2, SFVector3 sFVector3, float f, SFVector2 sFVector2) {
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)ndj2.atl(2571);
        sFGuiMarkerRequestMessage.bfa(sFGUID);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.MODIFY;
        sFGuiMarkerRequestMessage.lkt = sFGUID2;
        sFGuiMarkerRequestMessage.ahxs = nlg2;
        sFGuiMarkerRequestMessage.Texture = nkh2;
        sFGuiMarkerRequestMessage.ahxt = new SFVector3(sFVector3);
        sFGuiMarkerRequestMessage.Rotation = f;
        sFGuiMarkerRequestMessage.qsc = sFVector2;
        return sFGuiMarkerRequestMessage;
    }

    public SFGuiMarkerRequestMessage() {
        super(2571);
    }
}

