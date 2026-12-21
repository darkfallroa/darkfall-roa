// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class ezk {
    public static final String fJx = "AttachPoint_None";
    public static final String fJy = "AttachPoint_Engine";
    public static final String fJz = "AttachPoint_Cape";
    public static final String fJA = "AttachPoint_Hair";
    public static final String fJB = "AttachPoint_Helmet";
    public static final String fJC = "AttachPoint_Jaw";
    public static final String fJD = "AttachPoint_Left Armpad";
    public static final String fJE = "AttachPoint_Left Elbow";
    public static final String fJF = "AttachPoint_Left Eye";
    public static final String fJG = "AttachPoint_Left Foot";
    public static final String fJH = "AttachPoint_Left Girdle";
    public static final String fJI = "AttachPoint_Left Glove";
    public static final String fJJ = "AttachPoint_Left Greave";
    public static final String fJK = "AttachPoint_Left Shoe";
    public static final String fJL = "AttachPoint_Left Shoulderpad";
    public static final String fJM = "AttachPoint_Middle Girdle";
    public static final String fJN = "AttachPoint_Necklace";
    public static final String fJO = "AttachPoint_Pants";
    public static final String fJP = "AttachPoint_PantsArmor";
    public static final String fJQ = "AttachPoint_Pelvis Left";
    public static final String fJR = "AttachPoint_Pelvis Right";
    public static final String fJS = "AttachPoint_Quiver";
    public static final String fJT = "AttachPoint_Ribcage Back";
    public static final String fJU = "AttachPoint_Ribcage Back Staff";
    public static final String fJV = "AttachPoint_Ribcage Back Bow";
    public static final String fJW = "AttachPoint_Right Armpad";
    public static final String fJX = "AttachPoint_Right Elbow";
    public static final String fJY = "AttachPoint_Right Eye";
    public static final String fJZ = "AttachPoint_Right Foot";
    public static final String fKa = "AttachPoint_Right Girdle";
    public static final String fKb = "AttachPoint_Right Glove";
    public static final String fKc = "AttachPoint_Right Greave";
    public static final String fKd = "AttachPoint_Right Shoe";
    public static final String fKe = "AttachPoint_Right Shoulderpad";
    public static final String fKf = "AttachPoint_Robe";
    public static final String fKg = "AttachPoint_Shield";
    public static final String fKh = "AttachPoint_Shirt";
    public static final String fKi = "AttachPoint_Torso";
    public static final String fKj = "AttachPoint_Weapon";
    public static final String fKk = "AttachPoint_Weapon Left";
    public static final String fKl = "AttachPoint_Weapon Bow";
    public static final String fKm = "AttachPoint_Weapon Grenade";
    public static final String fKn = "AttachPoint_Weapon Halberd";
    public static final String fKo = "AttachPoint_Weapon TwoHanded";
    public static final String fKp = "AttachPoint_Weapon Staff";
    public static final String fKq = "AttachPoint_Weapon Arrow";
    private static final int fKr = 35;
    public static final String fKs = "AttachPoint_Mount_Horse_Tail";
    public static final String fKt = "AttachPoint_Mount_Rider1";
    public static final String fKu = "AttachPoint_Target Front 01";
    public static final String fKv = "AttachPoint_Target Front 02";
    public static final String fKw = "AttachPoint_Target Front 03";
    public static final String fKx = "AttachPoint_Target Front 04";
    public static final String fKy = "AttachPoint_Target Front 05";
    public static final String fKz = "AttachPoint_Target Front 06";
    public static final String fKA = "AttachPoint_Target Front 07";
    public static final String fKB = "AttachPoint_Target Front 08";
    public static final String fKC = "AttachPoint_Target Front 09";
    public static final String fKD = "AttachPoint_Target Front 10";
    public static final int fKE = 10;
    public static final String fKF = "AttachPoint_Target Back 01";
    public static final String fKG = "AttachPoint_Target Back 02";
    public static final String fKH = "AttachPoint_Target Back 03";
    public static final String fKI = "AttachPoint_Target Back 04";
    public static final String fKJ = "AttachPoint_Target Back 05";
    public static final String fKK = "AttachPoint_Target Back 06";
    public static final String fKL = "AttachPoint_Target Back 07";
    public static final String fKM = "AttachPoint_Target Back 08";
    public static final String fKN = "AttachPoint_Target Back 09";
    public static final String fKO = "AttachPoint_Target Back 10";
    public static final int fKP = 10;
    public static final String fKQ = "AttachPoints_Char Left Palm SFX";
    public static final String fKR = "AttachPoints_Char Right Palm SFX";
    public static final String fKS = "AttachPoints_Char Left Dagger Tip SFX";
    public static final String fKT = "AttachPoints_Char Right Dagger Tip SFX";
    public static final String fKU = "AttachPoints_Char Sword Tip SFX";
    public static final String fKV = "AttachPoints_Char Sword 2Hand Tip SFX";
    public static final String fKW = "AttachPoints_Char Halberd Tip SFX";
    public static final String fKX = "AttachPoints_Char Club Tip SFX";
    public static final String fKY = "AttachPoints_Char Gank Impact 1";
    public static final String fKZ = "AttachPoints_Char Gank Impact 2";
    public static final String fLa = "AttachPoint_Vehicle Steering Wheel";
    public static final String fLb = "AttachPoint_Vehicle Steering Wheel Player";
    public static final String fLc = "AttachPoint_Vehicle Sail 01";
    public static final String fLd = "AttachPoint_Vehicle Sail 02";
    public static final String fLe = "AttachPoint_Vehicle Sail 03";
    public static final String fLf = "AttachPoint_Vehicle Sail 04";
    public static final String fLg = "AttachPoint_Vehicle Sail 05";
    public static final String fLh = "AttachPoint_Vehicle Sail 06";
    public static final String fLi = "AttachPoint_Vehicle Sail 07";
    public static final String fLj = "AttachPoint_Vehicle Sail 08";
    public static final String fLk = "AttachPoint_Vehicle Sail 09";
    public static final String fLl = "AttachPoint_Vehicle Sail 10";
    public static final int fLm = 10;
    public static final String fLn = "AttachPoint_Vehicle Sail Type2 01";
    public static final String fLo = "AttachPoint_Vehicle Sail Type2 02";
    public static final String fLp = "AttachPoint_Vehicle Sail Type2 03";
    public static final String fLq = "AttachPoint_Vehicle Sail Type2 04";
    public static final String fLr = "AttachPoint_Vehicle Sail Type2 05";
    public static final String fLs = "AttachPoint_Vehicle Sail Type2 06";
    public static final String fLt = "AttachPoint_Vehicle Sail Type2 07";
    public static final String fLu = "AttachPoint_Vehicle Sail Type2 08";
    public static final String fLv = "AttachPoint_Vehicle Sail Type2 09";
    public static final String fLw = "AttachPoint_Vehicle Sail Type2 10";
    public static final int fLx = 10;
    public static final String fLy = "AttachPoint_Vehicle Sail Type3 01";
    public static final String fLz = "AttachPoint_Vehicle Sail Type3 02";
    public static final String fLA = "AttachPoint_Vehicle Sail Type3 03";
    public static final String fLB = "AttachPoint_Vehicle Sail Type3 04";
    public static final String fLC = "AttachPoint_Vehicle Sail Type3 05";
    public static final String fLD = "AttachPoint_Vehicle Sail Type3 06";
    public static final String fLE = "AttachPoint_Vehicle Sail Type3 07";
    public static final String fLF = "AttachPoint_Vehicle Sail Type3 08";
    public static final String fLG = "AttachPoint_Vehicle Sail Type3 09";
    public static final String fLH = "AttachPoint_Vehicle Sail Type3 10";
    public static final int fLI = 10;
    public static final String fLJ = "AttachPoint_Vehicle Sail Type4 01";
    public static final String fLK = "AttachPoint_Vehicle Sail Type4 02";
    public static final String fLL = "AttachPoint_Vehicle Sail Type4 03";
    public static final String fLM = "AttachPoint_Vehicle Sail Type4 04";
    public static final String fLN = "AttachPoint_Vehicle Sail Type4 05";
    public static final String fLO = "AttachPoint_Vehicle Sail Type4 06";
    public static final String fLP = "AttachPoint_Vehicle Sail Type4 07";
    public static final String fLQ = "AttachPoint_Vehicle Sail Type4 08";
    public static final String fLR = "AttachPoint_Vehicle Sail Type4 09";
    public static final String fLS = "AttachPoint_Vehicle Sail Type4 10";
    public static final int fLT = 10;
    public static final String fLU = "AttachPoint_Vehicle Gun 01";
    public static final String fLV = "AttachPoint_Vehicle Gun 02";
    public static final String fLW = "AttachPoint_Vehicle Gun 03";
    public static final String fLX = "AttachPoint_Vehicle Gun 04";
    public static final String fLY = "AttachPoint_Vehicle Gun 05";
    public static final String fLZ = "AttachPoint_Vehicle Gun 06";
    public static final String fMa = "AttachPoint_Vehicle Gun 07";
    public static final String fMb = "AttachPoint_Vehicle Gun 08";
    public static final String fMc = "AttachPoint_Vehicle Gun 09";
    public static final String fMd = "AttachPoint_Vehicle Gun 10";
    public static final String fMe = "AttachPoint_Vehicle Gun 11";
    public static final String fMf = "AttachPoint_Vehicle Gun 12";
    public static final String fMg = "AttachPoint_Vehicle Gun 13";
    public static final String fMh = "AttachPoint_Vehicle Gun 14";
    public static final String fMi = "AttachPoint_Vehicle Gun 15";
    public static final String fMj = "AttachPoint_Vehicle Gun 16";
    public static final String fMk = "AttachPoint_Vehicle Gun 17";
    public static final String fMl = "AttachPoint_Vehicle Gun 18";
    public static final String fMm = "AttachPoint_Vehicle Gun 19";
    public static final String fMn = "AttachPoint_Vehicle Gun 20";
    public static final String fMo = "AttachPoint_Vehicle Gun 21";
    public static final String fMp = "AttachPoint_Vehicle Gun 22";
    public static final String fMq = "AttachPoint_Vehicle Gun 23";
    public static final String fMr = "AttachPoint_Vehicle Gun 24";
    public static final String fMs = "AttachPoint_Vehicle Gun 25";
    public static final String fMt = "AttachPoint_Vehicle Gun 26";
    public static final String fMu = "AttachPoint_Vehicle Gun 27";
    public static final String fMv = "AttachPoint_Vehicle Gun 28";
    public static final String fMw = "AttachPoint_Vehicle Gun 29";
    public static final String fMx = "AttachPoint_Vehicle Gun 30";
    public static final String fMy = "AttachPoint_Vehicle Gun 31";
    public static final String fMz = "AttachPoint_Vehicle Gun 32";
    public static final String fMA = "AttachPoint_Vehicle Gun 33";
    public static final String fMB = "AttachPoint_Vehicle Gun 34";
    public static final String fMC = "AttachPoint_Vehicle Gun 35";
    public static final String fMD = "AttachPoint_Vehicle Gun 36";
    public static final String fME = "AttachPoint_Vehicle Gun 37";
    public static final String fMF = "AttachPoint_Vehicle Gun 38";
    public static final String fMG = "AttachPoint_Vehicle Gun 39";
    public static final String fMH = "AttachPoint_Vehicle Gun 40";
    public static final String fMI = "AttachPoint_Vehicle Gun 41";
    public static final String fMJ = "AttachPoint_Vehicle Gun 42";
    public static final String fMK = "AttachPoint_Vehicle Gun 43";
    public static final String fML = "AttachPoint_Vehicle Gun 44";
    public static final String fMM = "AttachPoint_Vehicle Gun 45";
    public static final String fMN = "AttachPoint_Vehicle Gun 46";
    public static final String fMO = "AttachPoint_Vehicle Gun 47";
    public static final String fMP = "AttachPoint_Vehicle Gun 48";
    public static final String fMQ = "AttachPoint_Vehicle Gun 49";
    public static final String fMR = "AttachPoint_Vehicle Gun 50";
    public static final int fMS = 50;
    public static final String fMT = "AttachPoint_Vehicle Gun 01 Player";
    public static final String fMU = "AttachPoint_Vehicle Gun 02 Player";
    public static final String fMV = "AttachPoint_Vehicle Gun 03 Player";
    public static final String fMW = "AttachPoint_Vehicle Gun 04 Player";
    public static final String fMX = "AttachPoint_Vehicle Gun 05 Player";
    public static final String fMY = "AttachPoint_Vehicle Gun 06 Player";
    public static final String fMZ = "AttachPoint_Vehicle Gun 07 Player";
    public static final String fNa = "AttachPoint_Vehicle Gun 08 Player";
    public static final String fNb = "AttachPoint_Vehicle Gun 09 Player";
    public static final String fNc = "AttachPoint_Vehicle Gun 10 Player";
    public static final String fNd = "AttachPoint_Vehicle Gun 11 Player";
    public static final String fNe = "AttachPoint_Vehicle Gun 12 Player";
    public static final String fNf = "AttachPoint_Vehicle Gun 13 Player";
    public static final String fNg = "AttachPoint_Vehicle Gun 14 Player";
    public static final String fNh = "AttachPoint_Vehicle Gun 15 Player";
    public static final String fNi = "AttachPoint_Vehicle Gun 16 Player";
    public static final String fNj = "AttachPoint_Vehicle Gun 17 Player";
    public static final String fNk = "AttachPoint_Vehicle Gun 18 Player";
    public static final String fNl = "AttachPoint_Vehicle Gun 19 Player";
    public static final String fNm = "AttachPoint_Vehicle Gun 20 Player";
    public static final String fNn = "AttachPoint_Vehicle Gun 21 Player";
    public static final String fNo = "AttachPoint_Vehicle Gun 22 Player";
    public static final String fNp = "AttachPoint_Vehicle Gun 23 Player";
    public static final String fNq = "AttachPoint_Vehicle Gun 24 Player";
    public static final String fNr = "AttachPoint_Vehicle Gun 25 Player";
    public static final String fNs = "AttachPoint_Vehicle Gun 26 Player";
    public static final String fNt = "AttachPoint_Vehicle Gun 27 Player";
    public static final String fNu = "AttachPoint_Vehicle Gun 28 Player";
    public static final String fNv = "AttachPoint_Vehicle Gun 29 Player";
    public static final String fNw = "AttachPoint_Vehicle Gun 30 Player";
    public static final String fNx = "AttachPoint_Vehicle Gun 31 Player";
    public static final String fNy = "AttachPoint_Vehicle Gun 32 Player";
    public static final String fNz = "AttachPoint_Vehicle Gun 33 Player";
    public static final String fNA = "AttachPoint_Vehicle Gun 34 Player";
    public static final String fNB = "AttachPoint_Vehicle Gun 35 Player";
    public static final String fNC = "AttachPoint_Vehicle Gun 36 Player";
    public static final String fND = "AttachPoint_Vehicle Gun 37 Player";
    public static final String fNE = "AttachPoint_Vehicle Gun 38 Player";
    public static final String fNF = "AttachPoint_Vehicle Gun 39 Player";
    public static final String fNG = "AttachPoint_Vehicle Gun 40 Player";
    public static final String fNH = "AttachPoint_Vehicle Gun 41 Player";
    public static final String fNI = "AttachPoint_Vehicle Gun 42 Player";
    public static final String fNJ = "AttachPoint_Vehicle Gun 43 Player";
    public static final String fNK = "AttachPoint_Vehicle Gun 44 Player";
    public static final String fNL = "AttachPoint_Vehicle Gun 45 Player";
    public static final String fNM = "AttachPoint_Vehicle Gun 46 Player";
    public static final String fNN = "AttachPoint_Vehicle Gun 47 Player";
    public static final String fNO = "AttachPoint_Vehicle Gun 48 Player";
    public static final String fNP = "AttachPoint_Vehicle Gun 49 Player";
    public static final String fNQ = "AttachPoint_Vehicle Gun 50 Player";
    public static final String fNR = "AttachPoint_Vehicle Fishnet 01";
    public static final String fNS = "AttachPoint_Vehicle Fishnet 02";
    public static final String fNT = "AttachPoint_Vehicle Fishnet 03";
    public static final String fNU = "AttachPoint_Vehicle Fishnet 04";
    public static final String fNV = "AttachPoint_Vehicle Fishnet 05";
    public static final String fNW = "AttachPoint_Vehicle Fishnet 06";
    public static final String fNX = "AttachPoint_Vehicle Fishnet 07";
    public static final String fNY = "AttachPoint_Vehicle Fishnet 08";
    public static final String fNZ = "AttachPoint_Vehicle Fishnet 09";
    public static final String fOa = "AttachPoint_Vehicle Fishnet 10";
    public static final int fOb = 10;
    public static final String fOc = "AttachPoint_Vehicle Damage 01";
    public static final String fOd = "AttachPoint_Vehicle Damage 02";
    public static final String fOe = "AttachPoint_Vehicle Damage 03";
    public static final String fOf = "AttachPoint_Vehicle Damage 04";
    public static final String fOg = "AttachPoint_Vehicle Damage 05";
    public static final String fOh = "AttachPoint_Vehicle Damage 06";
    public static final String fOi = "AttachPoint_Vehicle Damage 07";
    public static final String fOj = "AttachPoint_Vehicle Damage 08";
    public static final String fOk = "AttachPoint_Vehicle Damage 09";
    public static final String fOl = "AttachPoint_Vehicle Damage 10";
    public static final String fOm = "AttachPoint_Vehicle Damage 11";
    public static final String fOn = "AttachPoint_Vehicle Damage 12";
    public static final String fOo = "AttachPoint_Vehicle Damage 13";
    public static final String fOp = "AttachPoint_Vehicle Damage 14";
    public static final String fOq = "AttachPoint_Vehicle Damage 15";
    public static final String fOr = "AttachPoint_Vehicle Damage 16";
    public static final String fOs = "AttachPoint_Vehicle Damage 17";
    public static final String fOt = "AttachPoint_Vehicle Damage 18";
    public static final String fOu = "AttachPoint_Vehicle Damage 19";
    public static final String fOv = "AttachPoint_Vehicle Damage 20";
    public static final String fOw = "AttachPoint_Vehicle Damage 21";
    public static final String fOx = "AttachPoint_Vehicle Damage 22";
    public static final String fOy = "AttachPoint_Vehicle Damage 23";
    public static final String fOz = "AttachPoint_Vehicle Damage 24";
    public static final String fOA = "AttachPoint_Vehicle Damage 25";
    public static final int fOB = 25;
    public static final String fOC = "AttachPoint_Gun Camera";
    public static final String fOD = "AttachPoint_Gun Base Player";
    public static final String fOE = "AttachPoint_Gun Base Gun";
    public static final String fOF = "AttachPoint_Gun Shoot";
    public static final String fOG = "AttachPoint_Gun Damage 01";
    public static final String fOH = "AttachPoint_Gun Damage 02";
    public static final String fOI = "AttachPoint_Gun Damage 03";
    public static final String fOJ = "AttachPoint_Gun Damage 04";
    public static final String fOK = "AttachPoint_Gun Damage 05";
    public static final String fOL = "AttachPoint_Gun Damage 06";
    public static final String fOM = "AttachPoint_Gun Damage 07";
    public static final String fON = "AttachPoint_Gun Damage 08";
    public static final String fOO = "AttachPoint_Gun Damage 09";
    public static final String fOP = "AttachPoint_Gun Damage 10";
    public static final int fOQ = 10;
    public static final String fOR = "AttachPoint_Mount_Rider1 BaseOffset";
    public static final String fOS = "AttachPoint Mount Camera";
    public static final String fOT = "AttachPoint Vehicle Camera";
    public static final String fOU = "AttachPoint Mount Camera Distance";
    public static final String fOV = "AttachPoint Vehicle Camera Distance";
    public static final String fOW = "AttachPoint Character Eye Center";
    public static final String fOX = "AttachPoint Character Crouch Eye Center";
    public static final String fOY = "AttachPoint Character Chest Center";
    public static final String fOZ = "AttachPoint Character Crouch Chest Center";
    public static final String fPa = "AttachPoint FP Hands Hum_f Arrow";
    public static final String fPb = "AttachPoint FP Hands Hum_f Grenade";
    public static final String fPc = "AttachPoint FP Hands Hum_f Bow";
    public static final String fPd = "AttachPoint FP Hands Hum_f Staff";
    public static final String fPe = "AttachPoint_Vehicle SFX 01";
    public static final String fPf = "AttachPoint_Vehicle SFX 02";
    public static final String fPg = "AttachPoint_Vehicle SFX 03";
    public static final String fPh = "AttachPoint_Vehicle SFX 04";
    public static final String fPi = "AttachPoint_Vehicle SFX 05";
    public static final String fPj = "AttachPoint_Vehicle SFX 06";
    public static final String fPk = "AttachPoint_Vehicle SFX 07";
    public static final String fPl = "AttachPoint_Vehicle SFX 08";
    public static final String fPm = "AttachPoint_Vehicle SFX 09";
    public static final String fPn = "AttachPoint_Vehicle SFX 10";
    public static final String fPo = "AttachPoint_Vehicle SFX 11";
    public static final String fPp = "AttachPoint_Vehicle SFX 12";
    public static final String fPq = "AttachPoint_Vehicle SFX 13";
    public static final String fPr = "AttachPoint_Vehicle SFX 14";
    public static final String fPs = "AttachPoint_Vehicle SFX 15";
    public static final String fPt = "AttachPoint_Vehicle SFX 16";
    public static final String fPu = "AttachPoint_Vehicle SFX 17";
    public static final String fPv = "AttachPoint_Vehicle SFX 18";
    public static final String fPw = "AttachPoint_Vehicle SFX 19";
    public static final String fPx = "AttachPoint_Vehicle SFX 20";
    public static final int fPy = 20;
    public static final String fPz = "AttachPoint_Structure Spawn Delta";
    public static final String fPA = "AttachPoint_Structure Damage 01";
    public static final String fPB = "AttachPoint_Structure Damage 02";
    public static final String fPC = "AttachPoint_Structure Damage 03";
    public static final String fPD = "AttachPoint_Structure Damage 04";
    public static final String fPE = "AttachPoint_Structure Damage 05";
    public static final String fPF = "AttachPoint_Structure Damage 06";
    public static final String fPG = "AttachPoint_Structure Damage 07";
    public static final String fPH = "AttachPoint_Structure Damage 08";
    public static final String fPI = "AttachPoint_Structure Damage 09";
    public static final String fPJ = "AttachPoint_Structure Damage 10";
    public static final String fPK = "AttachPoint_Structure Damage 11";
    public static final String fPL = "AttachPoint_Structure Damage 12";
    public static final String fPM = "AttachPoint_Structure Damage 13";
    public static final String fPN = "AttachPoint_Structure Damage 14";
    public static final String fPO = "AttachPoint_Structure Damage 15";
    public static final String fPP = "AttachPoint_Structure Damage 16";
    public static final String fPQ = "AttachPoint_Structure Damage 17";
    public static final String fPR = "AttachPoint_Structure Damage 18";
    public static final String fPS = "AttachPoint_Structure Damage 19";
    public static final String fPT = "AttachPoint_Structure Damage 20";
    public static final int fPU = 20;
    public static final String fPV = "AttachPoint_Structure SFX 01";
    public static final String fPW = "AttachPoint_Structure SFX 02";
    public static final String fPX = "AttachPoint_Structure SFX 03";
    public static final String fPY = "AttachPoint_Structure SFX 04";
    public static final String fPZ = "AttachPoint_Structure SFX 05";
    public static final String fQa = "AttachPoint_Structure SFX 06";
    public static final String fQb = "AttachPoint_Structure SFX 07";
    public static final String fQc = "AttachPoint_Structure SFX 08";
    public static final String fQd = "AttachPoint_Structure SFX 09";
    public static final String fQe = "AttachPoint_Structure SFX 10";
    public static final String fQf = "AttachPoint_Structure SFX 11";
    public static final String fQg = "AttachPoint_Structure SFX 12";
    public static final String fQh = "AttachPoint_Structure SFX 13";
    public static final String fQi = "AttachPoint_Structure SFX 14";
    public static final String fQj = "AttachPoint_Structure SFX 15";
    public static final String fQk = "AttachPoint_Structure SFX 16";
    public static final String fQl = "AttachPoint_Structure SFX 17";
    public static final String fQm = "AttachPoint_Structure SFX 18";
    public static final String fQn = "AttachPoint_Structure SFX 19";
    public static final String fQo = "AttachPoint_Structure SFX 20";
    public static final int fQp = 20;
    public static final String fQq = "AttachPoint_Structure Kill 01";
    public static final String fQr = "AttachPoint_Structure Kill 02";
    public static final String fQs = "AttachPoint_Structure Kill 03";
    public static final String fQt = "AttachPoint_Structure Kill 04";
    public static final String fQu = "AttachPoint_Structure Kill 05";
    public static final String fQv = "AttachPoint_Structure Kill 06";
    public static final String fQw = "AttachPoint_Structure Kill 07";
    public static final String fQx = "AttachPoint_Structure Kill 08";
    public static final String fQy = "AttachPoint_Structure Kill 09";
    public static final String fQz = "AttachPoint_Structure Kill 10";
    public static final String fQA = "AttachPoint_Structure Kill 11";
    public static final String fQB = "AttachPoint_Structure Kill 12";
    public static final String fQC = "AttachPoint_Structure Kill 13";
    public static final String fQD = "AttachPoint_Structure Kill 14";
    public static final String fQE = "AttachPoint_Structure Kill 15";
    public static final String fQF = "AttachPoint_Structure Kill 16";
    public static final String fQG = "AttachPoint_Structure Kill 17";
    public static final String fQH = "AttachPoint_Structure Kill 18";
    public static final String fQI = "AttachPoint_Structure Kill 19";
    public static final String fQJ = "AttachPoint_Structure Kill 20";
    public static final int fQK = 20;
    public static final String fQL = "AttachPoint_Structure Spawn 01";
    public static final String fQM = "AttachPoint_Structure Spawn 02";
    public static final String fQN = "AttachPoint_Structure Spawn 03";
    public static final String fQO = "AttachPoint_Structure Spawn 04";
    public static final String fQP = "AttachPoint_Structure Spawn 05";
    public static final String fQQ = "AttachPoint_Structure Spawn 06";
    public static final String fQR = "AttachPoint_Structure Spawn 07";
    public static final String fQS = "AttachPoint_Structure Spawn 08";
    public static final String fQT = "AttachPoint_Structure Spawn 09";
    public static final String fQU = "AttachPoint_Structure Spawn 10";
    public static final String fQV = "AttachPoint_Structure Spawn 11";
    public static final String fQW = "AttachPoint_Structure Spawn 12";
    public static final String fQX = "AttachPoint_Structure Spawn 13";
    public static final String fQY = "AttachPoint_Structure Spawn 14";
    public static final String fQZ = "AttachPoint_Structure Spawn 15";
    public static final String fRa = "AttachPoint_Structure Spawn 16";
    public static final String fRb = "AttachPoint_Structure Spawn 17";
    public static final String fRc = "AttachPoint_Structure Spawn 18";
    public static final String fRd = "AttachPoint_Structure Spawn 19";
    public static final String fRe = "AttachPoint_Structure Spawn 20";
    public static final int fRf = 20;
    public static final String fRg = "AttachPoint_Structure Big Spawn 01";
    public static final String fRh = "AttachPoint_Structure Big Spawn 02";
    public static final String fRi = "AttachPoint_Structure Big Spawn 03";
    public static final String fRj = "AttachPoint_Structure Big Spawn 04";
    public static final String fRk = "AttachPoint_Structure Big Spawn 05";
    public static final String fRl = "AttachPoint_Structure Big Spawn 06";
    public static final String fRm = "AttachPoint_Structure Big Spawn 07";
    public static final String fRn = "AttachPoint_Structure Big Spawn 08";
    public static final String fRo = "AttachPoint_Structure Big Spawn 09";
    public static final String fRp = "AttachPoint_Structure Big Spawn 10";
    public static final int fRq = 10;
    public static final String fRr = "AttachPoint_GuardTower Fire 01";
    public static final String fRs = "AttachPoint_Structure Vendor 01";
    public static final String fRt = "AttachPoint_Monster Fire 01";
    public static final String fRu = "AttachPoint_Vehicle Storage 01";
    public static final String fRv = "AttachPoint_Player_Spawn_Location";
    public static final String fRw = "AttachPoint Structure Gate Open";
    public static final String fRx = "AttachPoint Structure Gate Closed";
    public static final String fRy = "AttachPoint House Door Open";
    public static final String fRz = "AttachPoint House Door Closed";
    public static final String fRA = "AttachPoint House Flag";
    public static final String fRB = "AttachPoint House Crafting Station";
    public static final String fRC = "AttachPoint House Ridge Element";
    public static final String fRD = "AttachPoint House External Element";
    public static final String fRE = "AttachPoint House Herb Garden";
    public static final String fRF = "AttachPoint House Magical Element";
    public static final String fRG = "AttachPoint House Painting 1";
    public static final String fRH = "AttachPoint House Painting 2";
    public static final String fRI = "AttachPoint House Animal Head 1";
    public static final String fRJ = "AttachPoint House Wall Tapestry 1";
    public static final String fRK = "AttachPoint House Wall Tapestry 2";
    public static final String fRL = "AttachPoint House Internal Misc 1";
    public static final String fRM = "AttachPoint House Internal Misc 2";
    public static final String fRN = "AttachPoint House Internal Misc 3";
    public static final String fRO = "AttachPoint House Internal Misc 4";
    public static final String fRP = "AttachPoint House Internal Misc 5";
    public static final String fRQ = "AttachPoint House Internal Misc 6";
    public static final String fRR = "AttachPoint House Internal Misc 7";
    public static final String fRS = "AttachPoint House Internal Misc 8";
    public static final String fRT = "AttachPoint House Internal Misc 9";
    public static final String fRU = "AttachPoint House External Misc 1";
    public static final String fRV = "AttachPoint House External Misc 2";
    public static final String fRW = "AttachPoint House External Misc 3";
    public static final String fRX = "AttachPoint House External Misc 4";
    public static final String fRY = "AttachPoint House External Misc 5";
    public static final String fRZ = "AttachPoint House External Misc 6";
    public static final String fSa = "AttachPoint House External Misc 7";
    public static final String fSb = "AttachPoint House External Misc 8";
    public static final String fSc = "AttachPoint House External Misc 9";
    public static final String fSd = "AttachPoint House Bank 1";
    public static final String fSe = "AttachPoint House Vendor 1";
    public static final String fSf = "AttachPoint House Bed 1";
    public static final String fSg = "AttachPoint House Slot Machine 1";
    public static final String fSh = "AttachPoint Fortress Main";
    public static final String fSi = "AttachPoint Fortress Gun 01";
    public static final String fSj = "AttachPoint Fortress Gun 02";
    public static final String fSk = "AttachPoint Fortress Gun 03";
    public static final String fSl = "AttachPoint Fortress Gun 04";
    public static final String fSm = "AttachPoint Fortress Gun 05";
    public static final String fSn = "AttachPoint Fortress Gun 06";
    public static final String fSo = "AttachPoint Fortress Gun 07";
    public static final String fSp = "AttachPoint Fortress Gun 08";
    public static final String fSq = "AttachPoint Fortress Gun 09";
    public static final String fSr = "AttachPoint Fortress Gun 10";
    public static final int fSs = 10;
    public static final String fSt = "AttachPoint Fortress Gun 01 Player";
    public static final String fSu = "AttachPoint Fortress Gun 02 Player";
    public static final String fSv = "AttachPoint Fortress Gun 03 Player";
    public static final String fSw = "AttachPoint Fortress Gun 04 Player";
    public static final String fSx = "AttachPoint Fortress Gun 05 Player";
    public static final String fSy = "AttachPoint Fortress Gun 06 Player";
    public static final String fSz = "AttachPoint Fortress Gun 07 Player";
    public static final String fSA = "AttachPoint Fortress Gun 08 Player";
    public static final String fSB = "AttachPoint Fortress Gun 09 Player";
    public static final String fSC = "AttachPoint Fortress Gun 10 Player";
    public static final String fSD = "AttachPoint Player Backpack";
    public static final String fSE = "AttachPoint Object Owner Display";
    public static final String fSF = "AttachPoint TradeRoute Window Open";
    public static final String fSG = "AttachPoint TradeRoute Window Closed";
    public static final String fSH = "AttachPoint Player BloodCraft SFX";
    public static final String fSI = "AttachPoint Player ShadeCraft SFX";
    public static final String fSJ = "AttachPoint Player NonBlock SFX";
    public static final String fSK = "AttachPoint Shovel";
    public static final String lIs = "AttachPoint_Depth Charger";
    public static final String lIt = "AttachPoint_Depth Charge 01";
    public static final String lIu = "AttachPoint_Depth Charge 02";
    public static final String lIv = "AttachPoint_Depth Charge 03";
    public static final String lIw = "AttachPoint_Depth Charge 04";
    public static final String lIx = "AttachPoint_Depth Charge 05";
    public static final String lIy = "AttachPoint_Depth Charge 06";
    public static final String lIz = "AttachPoint_Depth Charge 07";
    public static final String lIA = "AttachPoint_Depth Charge 08";
    public static final String lIB = "AttachPoint_Depth Charge 09";
    public static final String lIC = "AttachPoint_Depth Charge 10";
    public static final String lID = "AttachPoint_Depth Charge 11";
    public static final String lIE = "AttachPoint_Depth Charge 12";
    public static final String lIF = "AttachPoint_Depth Charge 13";
    public static final String lIG = "AttachPoint_Depth Charge 14";
    public static final String lIH = "AttachPoint_Depth Charge 15";
    public static final String lII = "AttachPoint_Depth Charge 16";
    public static final String lIJ = "AttachPoint_Depth Charge 17";
    public static final String lIK = "AttachPoint_Depth Charge 18";
    public static final String lIL = "AttachPoint_Depth Charge 19";
    public static final String lIM = "AttachPoint_Depth Charge 20";
    public static final int lIN = 20;
    private static final String[] fSL = new String[]{"AttachPoint_None", "AttachPoint_Engine", "AttachPoint_Cape", "AttachPoint_Hair", "AttachPoint_Helmet", "AttachPoint_Jaw", "AttachPoint_Left Armpad", "AttachPoint_Left Elbow", "AttachPoint_Left Eye", "AttachPoint_Left Foot", "AttachPoint_Left Girdle", "AttachPoint_Left Glove", "AttachPoint_Left Greave", "AttachPoint_Left Shoe", "AttachPoint_Left Shoulderpad", "AttachPoint_Middle Girdle", "AttachPoint_Necklace", "AttachPoint_Pants", "AttachPoint_PantsArmor", "AttachPoint_Pelvis Left", "AttachPoint_Pelvis Right", "AttachPoint_Quiver", "AttachPoint_Ribcage Back", "AttachPoint_Ribcage Back Staff", "AttachPoint_Ribcage Back Bow", "AttachPoint_Right Armpad", "AttachPoint_Right Elbow", "AttachPoint_Right Eye", "AttachPoint_Right Foot", "AttachPoint_Right Girdle", "AttachPoint_Right Glove", "AttachPoint_Right Greave", "AttachPoint_Right Shoe", "AttachPoint_Right Shoulderpad", "AttachPoint_Robe", "AttachPoint_Shield", "AttachPoint_Shirt", "AttachPoint_Torso", "AttachPoint_Weapon", "AttachPoint_Weapon Left", "AttachPoint_Weapon Bow", "AttachPoint_Weapon Grenade", "AttachPoint_Weapon Halberd", "AttachPoint_Weapon TwoHanded", "AttachPoint_Weapon Staff", "AttachPoint_Weapon Arrow", "AttachPoint_Mount_Rider1", "AttachPoint_Mount_Horse_Tail", "AttachPoint_Target Front 01", "AttachPoint_Target Front 02", "AttachPoint_Target Front 03", "AttachPoint_Target Front 04", "AttachPoint_Target Front 05", "AttachPoint_Target Front 06", "AttachPoint_Target Front 07", "AttachPoint_Target Front 08", "AttachPoint_Target Front 09", "AttachPoint_Target Front 10", "AttachPoint_Target Back 01", "AttachPoint_Target Back 02", "AttachPoint_Target Back 03", "AttachPoint_Target Back 04", "AttachPoint_Target Back 05", "AttachPoint_Target Back 06", "AttachPoint_Target Back 07", "AttachPoint_Target Back 08", "AttachPoint_Target Back 09", "AttachPoint_Target Back 10", "AttachPoints_Char Left Palm SFX", "AttachPoints_Char Right Palm SFX", "AttachPoints_Char Left Dagger Tip SFX", "AttachPoints_Char Right Dagger Tip SFX", "AttachPoints_Char Sword Tip SFX", "AttachPoints_Char Sword 2Hand Tip SFX", "AttachPoints_Char Halberd Tip SFX", "AttachPoints_Char Club Tip SFX", "AttachPoints_Char Gank Impact 1", "AttachPoints_Char Gank Impact 2", "AttachPoint_Vehicle Steering Wheel", "AttachPoint_Vehicle Steering Wheel Player", "AttachPoint_Vehicle Sail 01", "AttachPoint_Vehicle Sail 02", "AttachPoint_Vehicle Sail 03", "AttachPoint_Vehicle Sail 04", "AttachPoint_Vehicle Sail 05", "AttachPoint_Vehicle Sail 06", "AttachPoint_Vehicle Sail 07", "AttachPoint_Vehicle Sail 08", "AttachPoint_Vehicle Sail 09", "AttachPoint_Vehicle Sail 10", "AttachPoint_Vehicle Sail Type2 01", "AttachPoint_Vehicle Sail Type2 02", "AttachPoint_Vehicle Sail Type2 03", "AttachPoint_Vehicle Sail Type2 04", "AttachPoint_Vehicle Sail Type2 05", "AttachPoint_Vehicle Sail Type2 06", "AttachPoint_Vehicle Sail Type2 07", "AttachPoint_Vehicle Sail Type2 08", "AttachPoint_Vehicle Sail Type2 09", "AttachPoint_Vehicle Sail Type2 10", "AttachPoint_Vehicle Sail Type3 01", "AttachPoint_Vehicle Sail Type3 02", "AttachPoint_Vehicle Sail Type3 03", "AttachPoint_Vehicle Sail Type3 04", "AttachPoint_Vehicle Sail Type3 05", "AttachPoint_Vehicle Sail Type3 06", "AttachPoint_Vehicle Sail Type3 07", "AttachPoint_Vehicle Sail Type3 08", "AttachPoint_Vehicle Sail Type3 09", "AttachPoint_Vehicle Sail Type3 10", "AttachPoint_Vehicle Sail Type4 01", "AttachPoint_Vehicle Sail Type4 02", "AttachPoint_Vehicle Sail Type4 03", "AttachPoint_Vehicle Sail Type4 04", "AttachPoint_Vehicle Sail Type4 05", "AttachPoint_Vehicle Sail Type4 06", "AttachPoint_Vehicle Sail Type4 07", "AttachPoint_Vehicle Sail Type4 08", "AttachPoint_Vehicle Sail Type4 09", "AttachPoint_Vehicle Sail Type4 10", "AttachPoint_Vehicle Gun 01", "AttachPoint_Vehicle Gun 02", "AttachPoint_Vehicle Gun 03", "AttachPoint_Vehicle Gun 04", "AttachPoint_Vehicle Gun 05", "AttachPoint_Vehicle Gun 06", "AttachPoint_Vehicle Gun 07", "AttachPoint_Vehicle Gun 08", "AttachPoint_Vehicle Gun 09", "AttachPoint_Vehicle Gun 10", "AttachPoint_Vehicle Gun 11", "AttachPoint_Vehicle Gun 12", "AttachPoint_Vehicle Gun 13", "AttachPoint_Vehicle Gun 14", "AttachPoint_Vehicle Gun 15", "AttachPoint_Vehicle Gun 16", "AttachPoint_Vehicle Gun 17", "AttachPoint_Vehicle Gun 18", "AttachPoint_Vehicle Gun 19", "AttachPoint_Vehicle Gun 20", "AttachPoint_Vehicle Gun 21", "AttachPoint_Vehicle Gun 22", "AttachPoint_Vehicle Gun 23", "AttachPoint_Vehicle Gun 24", "AttachPoint_Vehicle Gun 25", "AttachPoint_Vehicle Gun 26", "AttachPoint_Vehicle Gun 27", "AttachPoint_Vehicle Gun 28", "AttachPoint_Vehicle Gun 29", "AttachPoint_Vehicle Gun 30", "AttachPoint_Vehicle Gun 31", "AttachPoint_Vehicle Gun 32", "AttachPoint_Vehicle Gun 33", "AttachPoint_Vehicle Gun 34", "AttachPoint_Vehicle Gun 35", "AttachPoint_Vehicle Gun 36", "AttachPoint_Vehicle Gun 37", "AttachPoint_Vehicle Gun 38", "AttachPoint_Vehicle Gun 39", "AttachPoint_Vehicle Gun 40", "AttachPoint_Vehicle Gun 41", "AttachPoint_Vehicle Gun 42", "AttachPoint_Vehicle Gun 43", "AttachPoint_Vehicle Gun 44", "AttachPoint_Vehicle Gun 45", "AttachPoint_Vehicle Gun 46", "AttachPoint_Vehicle Gun 47", "AttachPoint_Vehicle Gun 48", "AttachPoint_Vehicle Gun 49", "AttachPoint_Vehicle Gun 50", "AttachPoint_Vehicle Gun 01 Player", "AttachPoint_Vehicle Gun 02 Player", "AttachPoint_Vehicle Gun 03 Player", "AttachPoint_Vehicle Gun 04 Player", "AttachPoint_Vehicle Gun 05 Player", "AttachPoint_Vehicle Gun 06 Player", "AttachPoint_Vehicle Gun 07 Player", "AttachPoint_Vehicle Gun 08 Player", "AttachPoint_Vehicle Gun 09 Player", "AttachPoint_Vehicle Gun 10 Player", "AttachPoint_Vehicle Gun 11 Player", "AttachPoint_Vehicle Gun 12 Player", "AttachPoint_Vehicle Gun 13 Player", "AttachPoint_Vehicle Gun 14 Player", "AttachPoint_Vehicle Gun 15 Player", "AttachPoint_Vehicle Gun 16 Player", "AttachPoint_Vehicle Gun 17 Player", "AttachPoint_Vehicle Gun 18 Player", "AttachPoint_Vehicle Gun 19 Player", "AttachPoint_Vehicle Gun 20 Player", "AttachPoint_Vehicle Gun 21 Player", "AttachPoint_Vehicle Gun 22 Player", "AttachPoint_Vehicle Gun 23 Player", "AttachPoint_Vehicle Gun 24 Player", "AttachPoint_Vehicle Gun 25 Player", "AttachPoint_Vehicle Gun 26 Player", "AttachPoint_Vehicle Gun 27 Player", "AttachPoint_Vehicle Gun 28 Player", "AttachPoint_Vehicle Gun 29 Player", "AttachPoint_Vehicle Gun 30 Player", "AttachPoint_Vehicle Gun 31 Player", "AttachPoint_Vehicle Gun 32 Player", "AttachPoint_Vehicle Gun 33 Player", "AttachPoint_Vehicle Gun 34 Player", "AttachPoint_Vehicle Gun 35 Player", "AttachPoint_Vehicle Gun 36 Player", "AttachPoint_Vehicle Gun 37 Player", "AttachPoint_Vehicle Gun 38 Player", "AttachPoint_Vehicle Gun 39 Player", "AttachPoint_Vehicle Gun 40 Player", "AttachPoint_Vehicle Gun 41 Player", "AttachPoint_Vehicle Gun 42 Player", "AttachPoint_Vehicle Gun 43 Player", "AttachPoint_Vehicle Gun 44 Player", "AttachPoint_Vehicle Gun 45 Player", "AttachPoint_Vehicle Gun 46 Player", "AttachPoint_Vehicle Gun 47 Player", "AttachPoint_Vehicle Gun 48 Player", "AttachPoint_Vehicle Gun 49 Player", "AttachPoint_Vehicle Gun 50 Player", "AttachPoint_Vehicle Fishnet 01", "AttachPoint_Vehicle Fishnet 02", "AttachPoint_Vehicle Fishnet 03", "AttachPoint_Vehicle Fishnet 04", "AttachPoint_Vehicle Fishnet 05", "AttachPoint_Vehicle Fishnet 06", "AttachPoint_Vehicle Fishnet 07", "AttachPoint_Vehicle Fishnet 08", "AttachPoint_Vehicle Fishnet 09", "AttachPoint_Vehicle Fishnet 10", "AttachPoint_Vehicle Damage 01", "AttachPoint_Vehicle Damage 02", "AttachPoint_Vehicle Damage 03", "AttachPoint_Vehicle Damage 04", "AttachPoint_Vehicle Damage 05", "AttachPoint_Vehicle Damage 06", "AttachPoint_Vehicle Damage 07", "AttachPoint_Vehicle Damage 08", "AttachPoint_Vehicle Damage 09", "AttachPoint_Vehicle Damage 10", "AttachPoint_Vehicle Damage 11", "AttachPoint_Vehicle Damage 12", "AttachPoint_Vehicle Damage 13", "AttachPoint_Vehicle Damage 14", "AttachPoint_Vehicle Damage 15", "AttachPoint_Vehicle Damage 16", "AttachPoint_Vehicle Damage 17", "AttachPoint_Vehicle Damage 18", "AttachPoint_Vehicle Damage 19", "AttachPoint_Vehicle Damage 20", "AttachPoint_Vehicle Damage 21", "AttachPoint_Vehicle Damage 22", "AttachPoint_Vehicle Damage 23", "AttachPoint_Vehicle Damage 24", "AttachPoint_Vehicle Damage 25", "AttachPoint_Gun Camera", "AttachPoint_Gun Base Player", "AttachPoint_Gun Base Gun", "AttachPoint_Gun Shoot", "AttachPoint_Gun Damage 01", "AttachPoint_Gun Damage 02", "AttachPoint_Gun Damage 03", "AttachPoint_Gun Damage 04", "AttachPoint_Gun Damage 05", "AttachPoint_Gun Damage 06", "AttachPoint_Gun Damage 07", "AttachPoint_Gun Damage 08", "AttachPoint_Gun Damage 09", "AttachPoint_Gun Damage 10", "AttachPoint_Mount_Rider1 BaseOffset", "AttachPoint Mount Camera", "AttachPoint Vehicle Camera", "AttachPoint Mount Camera Distance", "AttachPoint Vehicle Camera Distance", "AttachPoint Character Eye Center", "AttachPoint Character Crouch Eye Center", "AttachPoint Character Chest Center", "AttachPoint Character Crouch Chest Center", "AttachPoint FP Hands Hum_f Arrow", "AttachPoint FP Hands Hum_f Grenade", "AttachPoint FP Hands Hum_f Bow", "AttachPoint FP Hands Hum_f Staff", "AttachPoint_Vehicle SFX 01", "AttachPoint_Vehicle SFX 02", "AttachPoint_Vehicle SFX 03", "AttachPoint_Vehicle SFX 04", "AttachPoint_Vehicle SFX 05", "AttachPoint_Vehicle SFX 06", "AttachPoint_Vehicle SFX 07", "AttachPoint_Vehicle SFX 08", "AttachPoint_Vehicle SFX 09", "AttachPoint_Vehicle SFX 10", "AttachPoint_Vehicle SFX 11", "AttachPoint_Vehicle SFX 12", "AttachPoint_Vehicle SFX 13", "AttachPoint_Vehicle SFX 14", "AttachPoint_Vehicle SFX 15", "AttachPoint_Vehicle SFX 16", "AttachPoint_Vehicle SFX 17", "AttachPoint_Vehicle SFX 18", "AttachPoint_Vehicle SFX 19", "AttachPoint_Vehicle SFX 20", "AttachPoint_Structure Spawn Delta", "AttachPoint_Structure Damage 01", "AttachPoint_Structure Damage 02", "AttachPoint_Structure Damage 03", "AttachPoint_Structure Damage 04", "AttachPoint_Structure Damage 05", "AttachPoint_Structure Damage 06", "AttachPoint_Structure Damage 07", "AttachPoint_Structure Damage 08", "AttachPoint_Structure Damage 09", "AttachPoint_Structure Damage 10", "AttachPoint_Structure Damage 11", "AttachPoint_Structure Damage 12", "AttachPoint_Structure Damage 13", "AttachPoint_Structure Damage 14", "AttachPoint_Structure Damage 15", "AttachPoint_Structure Damage 16", "AttachPoint_Structure Damage 17", "AttachPoint_Structure Damage 18", "AttachPoint_Structure Damage 19", "AttachPoint_Structure Damage 20", "AttachPoint_Structure SFX 01", "AttachPoint_Structure SFX 02", "AttachPoint_Structure SFX 03", "AttachPoint_Structure SFX 04", "AttachPoint_Structure SFX 05", "AttachPoint_Structure SFX 06", "AttachPoint_Structure SFX 07", "AttachPoint_Structure SFX 08", "AttachPoint_Structure SFX 09", "AttachPoint_Structure SFX 10", "AttachPoint_Structure SFX 11", "AttachPoint_Structure SFX 12", "AttachPoint_Structure SFX 13", "AttachPoint_Structure SFX 14", "AttachPoint_Structure SFX 15", "AttachPoint_Structure SFX 16", "AttachPoint_Structure SFX 17", "AttachPoint_Structure SFX 18", "AttachPoint_Structure SFX 19", "AttachPoint_Structure SFX 20", "AttachPoint_Structure Kill 01", "AttachPoint_Structure Kill 02", "AttachPoint_Structure Kill 03", "AttachPoint_Structure Kill 04", "AttachPoint_Structure Kill 05", "AttachPoint_Structure Kill 06", "AttachPoint_Structure Kill 07", "AttachPoint_Structure Kill 08", "AttachPoint_Structure Kill 09", "AttachPoint_Structure Kill 10", "AttachPoint_Structure Kill 11", "AttachPoint_Structure Kill 12", "AttachPoint_Structure Kill 13", "AttachPoint_Structure Kill 14", "AttachPoint_Structure Kill 15", "AttachPoint_Structure Kill 16", "AttachPoint_Structure Kill 17", "AttachPoint_Structure Kill 18", "AttachPoint_Structure Kill 19", "AttachPoint_Structure Kill 20", "AttachPoint_Structure Spawn 01", "AttachPoint_Structure Spawn 02", "AttachPoint_Structure Spawn 03", "AttachPoint_Structure Spawn 04", "AttachPoint_Structure Spawn 05", "AttachPoint_Structure Spawn 06", "AttachPoint_Structure Spawn 07", "AttachPoint_Structure Spawn 08", "AttachPoint_Structure Spawn 09", "AttachPoint_Structure Spawn 10", "AttachPoint_Structure Spawn 11", "AttachPoint_Structure Spawn 12", "AttachPoint_Structure Spawn 13", "AttachPoint_Structure Spawn 14", "AttachPoint_Structure Spawn 15", "AttachPoint_Structure Spawn 16", "AttachPoint_Structure Spawn 17", "AttachPoint_Structure Spawn 18", "AttachPoint_Structure Spawn 19", "AttachPoint_Structure Spawn 20", "AttachPoint_Structure Big Spawn 01", "AttachPoint_Structure Big Spawn 02", "AttachPoint_Structure Big Spawn 03", "AttachPoint_Structure Big Spawn 04", "AttachPoint_Structure Big Spawn 05", "AttachPoint_Structure Big Spawn 06", "AttachPoint_Structure Big Spawn 07", "AttachPoint_Structure Big Spawn 08", "AttachPoint_Structure Big Spawn 09", "AttachPoint_Structure Big Spawn 10", "AttachPoint_GuardTower Fire 01", "AttachPoint_Structure Vendor 01", "AttachPoint_Monster Fire 01", "AttachPoint_Vehicle Storage 01", "AttachPoint_Player_Spawn_Location", "AttachPoint Structure Gate Open", "AttachPoint Structure Gate Closed", "AttachPoint House Door Open", "AttachPoint House Door Closed", "AttachPoint House Flag", "AttachPoint House Crafting Station", "AttachPoint House Ridge Element", "AttachPoint House External Element", "AttachPoint House Herb Garden", "AttachPoint House Magical Element", "AttachPoint House Painting 1", "AttachPoint House Painting 2", "AttachPoint House Animal Head 1", "AttachPoint House Wall Tapestry 1", "AttachPoint House Wall Tapestry 2", "AttachPoint House Internal Misc 1", "AttachPoint House Internal Misc 2", "AttachPoint House Internal Misc 3", "AttachPoint House Internal Misc 4", "AttachPoint House Internal Misc 5", "AttachPoint House Internal Misc 6", "AttachPoint House Internal Misc 7", "AttachPoint House Internal Misc 8", "AttachPoint House Internal Misc 9", "AttachPoint House External Misc 1", "AttachPoint House External Misc 2", "AttachPoint House External Misc 3", "AttachPoint House External Misc 4", "AttachPoint House External Misc 5", "AttachPoint House External Misc 6", "AttachPoint House External Misc 7", "AttachPoint House External Misc 8", "AttachPoint House External Misc 9", "AttachPoint House Bank 1", "AttachPoint House Vendor 1", "AttachPoint House Bed 1", "AttachPoint House Slot Machine 1", "AttachPoint Fortress Main", "AttachPoint Fortress Gun 01", "AttachPoint Fortress Gun 02", "AttachPoint Fortress Gun 03", "AttachPoint Fortress Gun 04", "AttachPoint Fortress Gun 05", "AttachPoint Fortress Gun 06", "AttachPoint Fortress Gun 07", "AttachPoint Fortress Gun 08", "AttachPoint Fortress Gun 09", "AttachPoint Fortress Gun 10", "AttachPoint Fortress Gun 01 Player", "AttachPoint Fortress Gun 02 Player", "AttachPoint Fortress Gun 03 Player", "AttachPoint Fortress Gun 04 Player", "AttachPoint Fortress Gun 05 Player", "AttachPoint Fortress Gun 06 Player", "AttachPoint Fortress Gun 07 Player", "AttachPoint Fortress Gun 08 Player", "AttachPoint Fortress Gun 09 Player", "AttachPoint Fortress Gun 10 Player", "AttachPoint Player Backpack", "AttachPoint Object Owner Display", "AttachPoint TradeRoute Window Open", "AttachPoint TradeRoute Window Closed", "AttachPoint Player BloodCraft SFX", "AttachPoint Player ShadeCraft SFX", "AttachPoint Player NonBlock SFX", "AttachPoint Shovel", "AttachPoint_Depth Charger", "AttachPoint_Depth Charge 01", "AttachPoint_Depth Charge 02", "AttachPoint_Depth Charge 03", "AttachPoint_Depth Charge 04", "AttachPoint_Depth Charge 05", "AttachPoint_Depth Charge 06", "AttachPoint_Depth Charge 07", "AttachPoint_Depth Charge 08", "AttachPoint_Depth Charge 09", "AttachPoint_Depth Charge 10", "AttachPoint_Depth Charge 11", "AttachPoint_Depth Charge 12", "AttachPoint_Depth Charge 13", "AttachPoint_Depth Charge 14", "AttachPoint_Depth Charge 15", "AttachPoint_Depth Charge 16", "AttachPoint_Depth Charge 17", "AttachPoint_Depth Charge 18", "AttachPoint_Depth Charge 19", "AttachPoint_Depth Charge 20"};

    private ezk() {
    }

    public static String[] aKZ() {
        String[] stringArray = new String[fSL.length];
        int n2 = stringArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringArray[i2] = fSL[i2];
        }
        return stringArray;
    }

    public static String[] aLa() {
        String[] stringArray = new String[35];
        int n2 = stringArray.length;
        for (int i2 = 1; i2 <= n2; ++i2) {
            stringArray[i2 - 1] = fSL[i2];
        }
        return stringArray;
    }

    public static final String[] aLb() {
        return fSL;
    }

    public static boolean iE(String string) {
        int n2 = fSL.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!fSL[i2].equals(string)) continue;
            return true;
        }
        return false;
    }

    public static int iF(String string) {
        for (int i2 = 0; i2 < fSL.length; ++i2) {
            if (!fSL[i2].equals(string)) continue;
            return i2;
        }
        return -1;
    }

    public static Map iG(String string) {
        if (string == null || string.trim().equals("")) {
            return null;
        }
        String string2 = ezk.iH(string);
        return (Map)hsj.bwc().get(string2);
    }

    public static boolean c(String string, Map map2) {
        if (string == null || string.trim().equals("")) {
            return false;
        }
        if (map2 == null) {
            return false;
        }
        String string2 = ezk.iH(string);
        if (hsj.bwc().containsKey(string2)) {
            return false;
        }
        hsj.bwc().put(string2, map2);
        return true;
    }

    private static String iH(String string) {
        assert (string != null);
        string = string.toLowerCase();
        string = string.replace("\\", "/");
        string = string.replace("//", "/");
        return string;
    }

    public static int d(String string, String string2, int n2) {
        dqc dqc2;
        assert (string != null);
        assert (string2 != null);
        assert (n2 > 0);
        Map map2 = ezk.iG(string);
        if (map2 == null) {
            return -1;
        }
        String[] stringArray = ezk.aLb();
        int n3 = ezk.iF(string2);
        if (n3 < 0) {
            return -1;
        }
        int n4 = 0;
        for (int i2 = 0; i2 < n2 && (dqc2 = (dqc)map2.get(stringArray[n3 + i2])) != null; ++i2) {
            n4 = i2 + 1;
        }
        return n4;
    }

    public static int b(String string, String string2, int n2, int n3) {
        dqc dqc2;
        assert (string != null);
        assert (string2 != null);
        assert (n2 > 0);
        assert (n3 > 0);
        Map map2 = ezk.iG(string);
        if (map2 == null) {
            return -1;
        }
        String[] stringArray = ezk.aLb();
        int n4 = 0;
        for (int i2 = 0; i2 < n2 && (dqc2 = (dqc)map2.get(stringArray[n3 + i2])) != null; ++i2) {
            n4 = i2 + 1;
        }
        return n4;
    }
}

