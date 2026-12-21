// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGamelogicInfo;

public class afl {
    public static final String bhc = "AttachPoint_None";
    public static final String bhd = "AttachPoint_Engine";
    public static final String bhe = "AttachPoint_Cape";
    public static final String bhf = "AttachPoint_Hair";
    public static final String bhg = "AttachPoint_Helmet";
    public static final String bhh = "AttachPoint_Jaw";
    public static final String bhi = "AttachPoint_Left Armpad";
    public static final String bhj = "AttachPoint_Left Elbow";
    public static final String bhk = "AttachPoint_Left Eye";
    public static final String bhl = "AttachPoint_Left Foot";
    public static final String bhm = "AttachPoint_Left Girdle";
    public static final String bhn = "AttachPoint_Left Glove";
    public static final String bho = "AttachPoint_Left Greave";
    public static final String bhp = "AttachPoint_Left Shoe";
    public static final String bhq = "AttachPoint_Left Shoulderpad";
    public static final String bhr = "AttachPoint_Middle Girdle";
    public static final String bhs = "AttachPoint_Necklace";
    public static final String bht = "AttachPoint_Pants";
    public static final String bhu = "AttachPoint_PantsArmor";
    public static final String bhv = "AttachPoint_Pelvis Left";
    public static final String bhw = "AttachPoint_Pelvis Right";
    public static final String bhx = "AttachPoint_Quiver";
    public static final String bhy = "AttachPoint_Ribcage Back";
    public static final String bhz = "AttachPoint_Ribcage Back Staff";
    public static final String bia = "AttachPoint_Ribcage Back Bow";
    public static final String bib = "AttachPoint_Right Armpad";
    public static final String bic = "AttachPoint_Right Elbow";
    public static final String bid = "AttachPoint_Right Eye";
    public static final String bie = "AttachPoint_Right Foot";
    public static final String bif = "AttachPoint_Right Girdle";
    public static final String big = "AttachPoint_Right Glove";
    public static final String bih = "AttachPoint_Right Greave";
    public static final String bii = "AttachPoint_Right Shoe";
    public static final String bij = "AttachPoint_Right Shoulderpad";
    public static final String bik = "AttachPoint_Robe";
    public static final String bil = "AttachPoint_Shield";
    public static final String bim = "AttachPoint_Shirt";
    public static final String bin = "AttachPoint_Torso";
    public static final String bio = "AttachPoint_Weapon";
    public static final String bip = "AttachPoint_Weapon Left";
    public static final String vnr = "AttachPoint_Instrument Lute";
    public static final String vns = "AttachPoint_Instrument Flute";
    public static final String aaxf = "AttachPoint_Instrument Harp";
    public static final String acaq = "AttachPoint_Instrument Drum";
    public static final String biq = "AttachPoint_Weapon Bow";
    public static final String bir = "AttachPoint_Weapon Grenade";
    public static final String bis = "AttachPoint_Weapon Halberd";
    public static final String bit = "AttachPoint_Weapon TwoHanded";
    public static final String biu = "AttachPoint_Weapon Staff";
    public static final String biv = "AttachPoint_Weapon Arrow";
    private static final int biw = 35;
    public static final String bix = "AttachPoint_Mount_Horse_Tail";
    public static final String biy = "AttachPoint_Mount_Rider1";
    public static final String biz = "AttachPoint_Target Front 01";
    public static final String bja = "AttachPoint_Target Front 02";
    public static final String bjb = "AttachPoint_Target Front 03";
    public static final String bjc = "AttachPoint_Target Front 04";
    public static final String bjd = "AttachPoint_Target Front 05";
    public static final String bje = "AttachPoint_Target Front 06";
    public static final String bjf = "AttachPoint_Target Front 07";
    public static final String bjg = "AttachPoint_Target Front 08";
    public static final String bjh = "AttachPoint_Target Front 09";
    public static final String bji = "AttachPoint_Target Front 10";
    public static final int bjj = 10;
    public static final String bjk = "AttachPoint_Target Back 01";
    public static final String bjl = "AttachPoint_Target Back 02";
    public static final String bjm = "AttachPoint_Target Back 03";
    public static final String bjn = "AttachPoint_Target Back 04";
    public static final String bjo = "AttachPoint_Target Back 05";
    public static final String bjp = "AttachPoint_Target Back 06";
    public static final String bjq = "AttachPoint_Target Back 07";
    public static final String bjr = "AttachPoint_Target Back 08";
    public static final String bjs = "AttachPoint_Target Back 09";
    public static final String bjt = "AttachPoint_Target Back 10";
    public static final int bju = 10;
    public static final String bjv = "AttachPoints_Char Left Palm SFX";
    public static final String bjw = "AttachPoints_Char Right Palm SFX";
    public static final String bjx = "AttachPoints_Char Left Dagger Tip SFX";
    public static final String bjy = "AttachPoints_Char Right Dagger Tip SFX";
    public static final String bjz = "AttachPoints_Char Sword Tip SFX";
    public static final String bka = "AttachPoints_Char Sword 2Hand Tip SFX";
    public static final String bkb = "AttachPoints_Char Halberd Tip SFX";
    public static final String bkc = "AttachPoints_Char Club Tip SFX";
    public static final String bkd = "AttachPoints_Char Gank Impact 1";
    public static final String bke = "AttachPoints_Char Gank Impact 2";
    public static final String bkf = "AttachPoint_Vehicle Steering Wheel";
    public static final String bkg = "AttachPoint_Vehicle Steering Wheel Player";
    public static final String bkh = "AttachPoint_Vehicle Sail 01";
    public static final String bki = "AttachPoint_Vehicle Sail 02";
    public static final String bkj = "AttachPoint_Vehicle Sail 03";
    public static final String bkk = "AttachPoint_Vehicle Sail 04";
    public static final String bkl = "AttachPoint_Vehicle Sail 05";
    public static final String bkm = "AttachPoint_Vehicle Sail 06";
    public static final String bkn = "AttachPoint_Vehicle Sail 07";
    public static final String bko = "AttachPoint_Vehicle Sail 08";
    public static final String bkp = "AttachPoint_Vehicle Sail 09";
    public static final String bkq = "AttachPoint_Vehicle Sail 10";
    public static final int bkr = 10;
    public static final String bks = "AttachPoint_Vehicle Sail Type2 01";
    public static final String bkt = "AttachPoint_Vehicle Sail Type2 02";
    public static final String bku = "AttachPoint_Vehicle Sail Type2 03";
    public static final String bkv = "AttachPoint_Vehicle Sail Type2 04";
    public static final String bkw = "AttachPoint_Vehicle Sail Type2 05";
    public static final String bkx = "AttachPoint_Vehicle Sail Type2 06";
    public static final String bky = "AttachPoint_Vehicle Sail Type2 07";
    public static final String bkz = "AttachPoint_Vehicle Sail Type2 08";
    public static final String bla = "AttachPoint_Vehicle Sail Type2 09";
    public static final String blb = "AttachPoint_Vehicle Sail Type2 10";
    public static final int blc = 10;
    public static final String bld = "AttachPoint_Vehicle Sail Type3 01";
    public static final String ble = "AttachPoint_Vehicle Sail Type3 02";
    public static final String blf = "AttachPoint_Vehicle Sail Type3 03";
    public static final String blg = "AttachPoint_Vehicle Sail Type3 04";
    public static final String blh = "AttachPoint_Vehicle Sail Type3 05";
    public static final String bli = "AttachPoint_Vehicle Sail Type3 06";
    public static final String blj = "AttachPoint_Vehicle Sail Type3 07";
    public static final String blk = "AttachPoint_Vehicle Sail Type3 08";
    public static final String bll = "AttachPoint_Vehicle Sail Type3 09";
    public static final String blm = "AttachPoint_Vehicle Sail Type3 10";
    public static final int bln = 10;
    public static final String blo = "AttachPoint_Vehicle Sail Type4 01";
    public static final String blp = "AttachPoint_Vehicle Sail Type4 02";
    public static final String blq = "AttachPoint_Vehicle Sail Type4 03";
    public static final String blr = "AttachPoint_Vehicle Sail Type4 04";
    public static final String bls = "AttachPoint_Vehicle Sail Type4 05";
    public static final String blt = "AttachPoint_Vehicle Sail Type4 06";
    public static final String blu = "AttachPoint_Vehicle Sail Type4 07";
    public static final String blv = "AttachPoint_Vehicle Sail Type4 08";
    public static final String blw = "AttachPoint_Vehicle Sail Type4 09";
    public static final String blx = "AttachPoint_Vehicle Sail Type4 10";
    public static final int bly = 10;
    public static final String blz = "AttachPoint_Vehicle Gun 01";
    public static final String bma = "AttachPoint_Vehicle Gun 02";
    public static final String bmb = "AttachPoint_Vehicle Gun 03";
    public static final String bmc = "AttachPoint_Vehicle Gun 04";
    public static final String bmd = "AttachPoint_Vehicle Gun 05";
    public static final String bme = "AttachPoint_Vehicle Gun 06";
    public static final String bmf = "AttachPoint_Vehicle Gun 07";
    public static final String bmg = "AttachPoint_Vehicle Gun 08";
    public static final String bmh = "AttachPoint_Vehicle Gun 09";
    public static final String bmi = "AttachPoint_Vehicle Gun 10";
    public static final String bmj = "AttachPoint_Vehicle Gun 11";
    public static final String bmk = "AttachPoint_Vehicle Gun 12";
    public static final String bml = "AttachPoint_Vehicle Gun 13";
    public static final String bmm = "AttachPoint_Vehicle Gun 14";
    public static final String bmn = "AttachPoint_Vehicle Gun 15";
    public static final String bmo = "AttachPoint_Vehicle Gun 16";
    public static final String bmp = "AttachPoint_Vehicle Gun 17";
    public static final String bmq = "AttachPoint_Vehicle Gun 18";
    public static final String bmr = "AttachPoint_Vehicle Gun 19";
    public static final String bms = "AttachPoint_Vehicle Gun 20";
    public static final String bmt = "AttachPoint_Vehicle Gun 21";
    public static final String bmu = "AttachPoint_Vehicle Gun 22";
    public static final String bmv = "AttachPoint_Vehicle Gun 23";
    public static final String bmw = "AttachPoint_Vehicle Gun 24";
    public static final String bmx = "AttachPoint_Vehicle Gun 25";
    public static final String bmy = "AttachPoint_Vehicle Gun 26";
    public static final String bmz = "AttachPoint_Vehicle Gun 27";
    public static final String bna = "AttachPoint_Vehicle Gun 28";
    public static final String bnb = "AttachPoint_Vehicle Gun 29";
    public static final String bnc = "AttachPoint_Vehicle Gun 30";
    public static final String bnd = "AttachPoint_Vehicle Gun 31";
    public static final String bne = "AttachPoint_Vehicle Gun 32";
    public static final String bnf = "AttachPoint_Vehicle Gun 33";
    public static final String bng = "AttachPoint_Vehicle Gun 34";
    public static final String bnh = "AttachPoint_Vehicle Gun 35";
    public static final String bni = "AttachPoint_Vehicle Gun 36";
    public static final String bnj = "AttachPoint_Vehicle Gun 37";
    public static final String bnk = "AttachPoint_Vehicle Gun 38";
    public static final String bnl = "AttachPoint_Vehicle Gun 39";
    public static final String bnm = "AttachPoint_Vehicle Gun 40";
    public static final String bnn = "AttachPoint_Vehicle Gun 41";
    public static final String bno = "AttachPoint_Vehicle Gun 42";
    public static final String bnp = "AttachPoint_Vehicle Gun 43";
    public static final String bnq = "AttachPoint_Vehicle Gun 44";
    public static final String bnr = "AttachPoint_Vehicle Gun 45";
    public static final String bns = "AttachPoint_Vehicle Gun 46";
    public static final String bnt = "AttachPoint_Vehicle Gun 47";
    public static final String bnu = "AttachPoint_Vehicle Gun 48";
    public static final String bnv = "AttachPoint_Vehicle Gun 49";
    public static final String bnw = "AttachPoint_Vehicle Gun 50";
    public static final int bnx = 50;
    public static final String bny = "AttachPoint_Vehicle Gun 01 Player";
    public static final String bnz = "AttachPoint_Vehicle Gun 02 Player";
    public static final String boa = "AttachPoint_Vehicle Gun 03 Player";
    public static final String bob = "AttachPoint_Vehicle Gun 04 Player";
    public static final String boc = "AttachPoint_Vehicle Gun 05 Player";
    public static final String bod = "AttachPoint_Vehicle Gun 06 Player";
    public static final String boe = "AttachPoint_Vehicle Gun 07 Player";
    public static final String bof = "AttachPoint_Vehicle Gun 08 Player";
    public static final String bog = "AttachPoint_Vehicle Gun 09 Player";
    public static final String boh = "AttachPoint_Vehicle Gun 10 Player";
    public static final String boi = "AttachPoint_Vehicle Gun 11 Player";
    public static final String boj = "AttachPoint_Vehicle Gun 12 Player";
    public static final String bok = "AttachPoint_Vehicle Gun 13 Player";
    public static final String bol = "AttachPoint_Vehicle Gun 14 Player";
    public static final String bom = "AttachPoint_Vehicle Gun 15 Player";
    public static final String bon = "AttachPoint_Vehicle Gun 16 Player";
    public static final String boo = "AttachPoint_Vehicle Gun 17 Player";
    public static final String bop = "AttachPoint_Vehicle Gun 18 Player";
    public static final String boq = "AttachPoint_Vehicle Gun 19 Player";
    public static final String bor = "AttachPoint_Vehicle Gun 20 Player";
    public static final String bos = "AttachPoint_Vehicle Gun 21 Player";
    public static final String bot = "AttachPoint_Vehicle Gun 22 Player";
    public static final String bou = "AttachPoint_Vehicle Gun 23 Player";
    public static final String bov = "AttachPoint_Vehicle Gun 24 Player";
    public static final String bow = "AttachPoint_Vehicle Gun 25 Player";
    public static final String box = "AttachPoint_Vehicle Gun 26 Player";
    public static final String boy = "AttachPoint_Vehicle Gun 27 Player";
    public static final String boz = "AttachPoint_Vehicle Gun 28 Player";
    public static final String bpa = "AttachPoint_Vehicle Gun 29 Player";
    public static final String bpb = "AttachPoint_Vehicle Gun 30 Player";
    public static final String bpc = "AttachPoint_Vehicle Gun 31 Player";
    public static final String bpd = "AttachPoint_Vehicle Gun 32 Player";
    public static final String bpe = "AttachPoint_Vehicle Gun 33 Player";
    public static final String bpf = "AttachPoint_Vehicle Gun 34 Player";
    public static final String bpg = "AttachPoint_Vehicle Gun 35 Player";
    public static final String bph = "AttachPoint_Vehicle Gun 36 Player";
    public static final String bpi = "AttachPoint_Vehicle Gun 37 Player";
    public static final String bpj = "AttachPoint_Vehicle Gun 38 Player";
    public static final String bpk = "AttachPoint_Vehicle Gun 39 Player";
    public static final String bpl = "AttachPoint_Vehicle Gun 40 Player";
    public static final String bpm = "AttachPoint_Vehicle Gun 41 Player";
    public static final String bpn = "AttachPoint_Vehicle Gun 42 Player";
    public static final String bpo = "AttachPoint_Vehicle Gun 43 Player";
    public static final String bpp = "AttachPoint_Vehicle Gun 44 Player";
    public static final String bpq = "AttachPoint_Vehicle Gun 45 Player";
    public static final String bpr = "AttachPoint_Vehicle Gun 46 Player";
    public static final String bps = "AttachPoint_Vehicle Gun 47 Player";
    public static final String bpt = "AttachPoint_Vehicle Gun 48 Player";
    public static final String bpu = "AttachPoint_Vehicle Gun 49 Player";
    public static final String bpv = "AttachPoint_Vehicle Gun 50 Player";
    public static final String bpw = "AttachPoint_Vehicle Fishnet 01";
    public static final String bpx = "AttachPoint_Vehicle Fishnet 02";
    public static final String bpy = "AttachPoint_Vehicle Fishnet 03";
    public static final String bpz = "AttachPoint_Vehicle Fishnet 04";
    public static final String bqa = "AttachPoint_Vehicle Fishnet 05";
    public static final String bqb = "AttachPoint_Vehicle Fishnet 06";
    public static final String bqc = "AttachPoint_Vehicle Fishnet 07";
    public static final String bqd = "AttachPoint_Vehicle Fishnet 08";
    public static final String bqe = "AttachPoint_Vehicle Fishnet 09";
    public static final String bqf = "AttachPoint_Vehicle Fishnet 10";
    public static final int bqg = 10;
    public static final String bqh = "AttachPoint_Vehicle Damage 01";
    public static final String bqi = "AttachPoint_Vehicle Damage 02";
    public static final String bqj = "AttachPoint_Vehicle Damage 03";
    public static final String bqk = "AttachPoint_Vehicle Damage 04";
    public static final String bql = "AttachPoint_Vehicle Damage 05";
    public static final String bqm = "AttachPoint_Vehicle Damage 06";
    public static final String bqn = "AttachPoint_Vehicle Damage 07";
    public static final String bqo = "AttachPoint_Vehicle Damage 08";
    public static final String bqp = "AttachPoint_Vehicle Damage 09";
    public static final String bqq = "AttachPoint_Vehicle Damage 10";
    public static final String bqr = "AttachPoint_Vehicle Damage 11";
    public static final String bqs = "AttachPoint_Vehicle Damage 12";
    public static final String bqt = "AttachPoint_Vehicle Damage 13";
    public static final String bqu = "AttachPoint_Vehicle Damage 14";
    public static final String bqv = "AttachPoint_Vehicle Damage 15";
    public static final String bqw = "AttachPoint_Vehicle Damage 16";
    public static final String bqx = "AttachPoint_Vehicle Damage 17";
    public static final String bqy = "AttachPoint_Vehicle Damage 18";
    public static final String bqz = "AttachPoint_Vehicle Damage 19";
    public static final String bra = "AttachPoint_Vehicle Damage 20";
    public static final String brb = "AttachPoint_Vehicle Damage 21";
    public static final String brc = "AttachPoint_Vehicle Damage 22";
    public static final String brd = "AttachPoint_Vehicle Damage 23";
    public static final String bre = "AttachPoint_Vehicle Damage 24";
    public static final String brf = "AttachPoint_Vehicle Damage 25";
    public static final int brg = 25;
    public static final String brh = "AttachPoint_Gun Camera";
    public static final String bri = "AttachPoint_Gun Base Player";
    public static final String brj = "AttachPoint_Gun Base Gun";
    public static final String brk = "AttachPoint_Gun Shoot";
    public static final String brl = "AttachPoint_Gun Damage 01";
    public static final String brm = "AttachPoint_Gun Damage 02";
    public static final String brn = "AttachPoint_Gun Damage 03";
    public static final String bro = "AttachPoint_Gun Damage 04";
    public static final String brp = "AttachPoint_Gun Damage 05";
    public static final String brq = "AttachPoint_Gun Damage 06";
    public static final String brr = "AttachPoint_Gun Damage 07";
    public static final String brs = "AttachPoint_Gun Damage 08";
    public static final String brt = "AttachPoint_Gun Damage 09";
    public static final String bru = "AttachPoint_Gun Damage 10";
    public static final int brv = 10;
    public static final String brw = "AttachPoint_Mount_Rider1 BaseOffset";
    public static final String brx = "AttachPoint Mount Camera";
    public static final String bry = "AttachPoint Vehicle Camera";
    public static final String brz = "AttachPoint Mount Camera Distance";
    public static final String bsa = "AttachPoint Vehicle Camera Distance";
    public static final String bsb = "AttachPoint Character Eye Center";
    public static final String aowc = "AttachPoint Character Camera Center";
    public static final String bsc = "AttachPoint Character Crouch Eye Center";
    public static final String bsd = "AttachPoint Character Chest Center";
    public static final String bse = "AttachPoint Character Crouch Chest Center";
    public static final String bsf = "AttachPoint FP Hands Hum_f Arrow";
    public static final String bsg = "AttachPoint FP Hands Hum_f Grenade";
    public static final String bsh = "AttachPoint FP Hands Hum_f Bow";
    public static final String bsi = "AttachPoint FP Hands Hum_f Staff";
    public static final String bsj = "AttachPoint_Vehicle SFX 01";
    public static final String bsk = "AttachPoint_Vehicle SFX 02";
    public static final String bsl = "AttachPoint_Vehicle SFX 03";
    public static final String bsm = "AttachPoint_Vehicle SFX 04";
    public static final String bsn = "AttachPoint_Vehicle SFX 05";
    public static final String bso = "AttachPoint_Vehicle SFX 06";
    public static final String bsp = "AttachPoint_Vehicle SFX 07";
    public static final String bsq = "AttachPoint_Vehicle SFX 08";
    public static final String bsr = "AttachPoint_Vehicle SFX 09";
    public static final String bss = "AttachPoint_Vehicle SFX 10";
    public static final String bst = "AttachPoint_Vehicle SFX 11";
    public static final String bsu = "AttachPoint_Vehicle SFX 12";
    public static final String bsv = "AttachPoint_Vehicle SFX 13";
    public static final String bsw = "AttachPoint_Vehicle SFX 14";
    public static final String bsx = "AttachPoint_Vehicle SFX 15";
    public static final String bsy = "AttachPoint_Vehicle SFX 16";
    public static final String bsz = "AttachPoint_Vehicle SFX 17";
    public static final String bta = "AttachPoint_Vehicle SFX 18";
    public static final String btb = "AttachPoint_Vehicle SFX 19";
    public static final String btc = "AttachPoint_Vehicle SFX 20";
    public static final int btd = 20;
    public static final String bte = "AttachPoint_Structure Spawn Delta";
    public static final String btf = "AttachPoint_Structure Damage 01";
    public static final String btg = "AttachPoint_Structure Damage 02";
    public static final String bth = "AttachPoint_Structure Damage 03";
    public static final String bti = "AttachPoint_Structure Damage 04";
    public static final String btj = "AttachPoint_Structure Damage 05";
    public static final String btk = "AttachPoint_Structure Damage 06";
    public static final String btl = "AttachPoint_Structure Damage 07";
    public static final String btm = "AttachPoint_Structure Damage 08";
    public static final String btn = "AttachPoint_Structure Damage 09";
    public static final String bto = "AttachPoint_Structure Damage 10";
    public static final String btp = "AttachPoint_Structure Damage 11";
    public static final String btq = "AttachPoint_Structure Damage 12";
    public static final String btr = "AttachPoint_Structure Damage 13";
    public static final String bts = "AttachPoint_Structure Damage 14";
    public static final String btt = "AttachPoint_Structure Damage 15";
    public static final String btu = "AttachPoint_Structure Damage 16";
    public static final String btv = "AttachPoint_Structure Damage 17";
    public static final String btw = "AttachPoint_Structure Damage 18";
    public static final String btx = "AttachPoint_Structure Damage 19";
    public static final String bty = "AttachPoint_Structure Damage 20";
    public static final int btz = 20;
    public static final String bua = "AttachPoint_Structure SFX 01";
    public static final String bub = "AttachPoint_Structure SFX 02";
    public static final String buc = "AttachPoint_Structure SFX 03";
    public static final String bud = "AttachPoint_Structure SFX 04";
    public static final String bue = "AttachPoint_Structure SFX 05";
    public static final String buf = "AttachPoint_Structure SFX 06";
    public static final String bug = "AttachPoint_Structure SFX 07";
    public static final String buh = "AttachPoint_Structure SFX 08";
    public static final String bui = "AttachPoint_Structure SFX 09";
    public static final String buj = "AttachPoint_Structure SFX 10";
    public static final String buk = "AttachPoint_Structure SFX 11";
    public static final String bul = "AttachPoint_Structure SFX 12";
    public static final String bum = "AttachPoint_Structure SFX 13";
    public static final String bun = "AttachPoint_Structure SFX 14";
    public static final String buo = "AttachPoint_Structure SFX 15";
    public static final String bup = "AttachPoint_Structure SFX 16";
    public static final String buq = "AttachPoint_Structure SFX 17";
    public static final String bur = "AttachPoint_Structure SFX 18";
    public static final String bus = "AttachPoint_Structure SFX 19";
    public static final String but = "AttachPoint_Structure SFX 20";
    public static final int buu = 20;
    public static final String buv = "AttachPoint_Structure Kill 01";
    public static final String buw = "AttachPoint_Structure Kill 02";
    public static final String bux = "AttachPoint_Structure Kill 03";
    public static final String buy = "AttachPoint_Structure Kill 04";
    public static final String buz = "AttachPoint_Structure Kill 05";
    public static final String bva = "AttachPoint_Structure Kill 06";
    public static final String bvb = "AttachPoint_Structure Kill 07";
    public static final String bvc = "AttachPoint_Structure Kill 08";
    public static final String bvd = "AttachPoint_Structure Kill 09";
    public static final String bve = "AttachPoint_Structure Kill 10";
    public static final String bvf = "AttachPoint_Structure Kill 11";
    public static final String bvg = "AttachPoint_Structure Kill 12";
    public static final String bvh = "AttachPoint_Structure Kill 13";
    public static final String bvi = "AttachPoint_Structure Kill 14";
    public static final String bvj = "AttachPoint_Structure Kill 15";
    public static final String bvk = "AttachPoint_Structure Kill 16";
    public static final String bvl = "AttachPoint_Structure Kill 17";
    public static final String bvm = "AttachPoint_Structure Kill 18";
    public static final String bvn = "AttachPoint_Structure Kill 19";
    public static final String bvo = "AttachPoint_Structure Kill 20";
    public static final int bvp = 20;
    public static final String bvq = "AttachPoint_Structure Spawn 01";
    public static final String bvr = "AttachPoint_Structure Spawn 02";
    public static final String bvs = "AttachPoint_Structure Spawn 03";
    public static final String bvt = "AttachPoint_Structure Spawn 04";
    public static final String bvu = "AttachPoint_Structure Spawn 05";
    public static final String bvv = "AttachPoint_Structure Spawn 06";
    public static final String bvw = "AttachPoint_Structure Spawn 07";
    public static final String bvx = "AttachPoint_Structure Spawn 08";
    public static final String bvy = "AttachPoint_Structure Spawn 09";
    public static final String bvz = "AttachPoint_Structure Spawn 10";
    public static final String bwa = "AttachPoint_Structure Spawn 11";
    public static final String bwb = "AttachPoint_Structure Spawn 12";
    public static final String bwc = "AttachPoint_Structure Spawn 13";
    public static final String bwd = "AttachPoint_Structure Spawn 14";
    public static final String bwe = "AttachPoint_Structure Spawn 15";
    public static final String bwf = "AttachPoint_Structure Spawn 16";
    public static final String bwg = "AttachPoint_Structure Spawn 17";
    public static final String bwh = "AttachPoint_Structure Spawn 18";
    public static final String bwi = "AttachPoint_Structure Spawn 19";
    public static final String bwj = "AttachPoint_Structure Spawn 20";
    public static final int bwk = 20;
    public static final String bwl = "AttachPoint_Structure Big Spawn 01";
    public static final String bwm = "AttachPoint_Structure Big Spawn 02";
    public static final String bwn = "AttachPoint_Structure Big Spawn 03";
    public static final String bwo = "AttachPoint_Structure Big Spawn 04";
    public static final String bwp = "AttachPoint_Structure Big Spawn 05";
    public static final String bwq = "AttachPoint_Structure Big Spawn 06";
    public static final String bwr = "AttachPoint_Structure Big Spawn 07";
    public static final String bws = "AttachPoint_Structure Big Spawn 08";
    public static final String bwt = "AttachPoint_Structure Big Spawn 09";
    public static final String bwu = "AttachPoint_Structure Big Spawn 10";
    public static final int bwv = 10;
    public static final String bww = "AttachPoint_GuardTower Fire 01";
    public static final String bwx = "AttachPoint_Structure Vendor 01";
    public static final String bwy = "AttachPoint_Monster Fire 01";
    public static final String bwz = "AttachPoint_Vehicle Storage 01";
    public static final String bxa = "AttachPoint_Player_Spawn_Location";
    public static final String bxb = "AttachPoint Structure Gate Open";
    public static final String bxc = "AttachPoint Structure Gate Closed";
    public static final String bxd = "AttachPoint House Door Open";
    public static final String bxe = "AttachPoint House Door Closed";
    public static final String bxf = "AttachPoint House Flag";
    public static final String bxg = "AttachPoint House Crafting Station";
    public static final String bxh = "AttachPoint House Ridge Element";
    public static final String bxi = "AttachPoint House External Element";
    public static final String bxj = "AttachPoint House Herb Garden";
    public static final String bxk = "AttachPoint House Magical Element";
    public static final String bxl = "AttachPoint House Painting 1";
    public static final String bxm = "AttachPoint House Painting 2";
    public static final String bxn = "AttachPoint House Animal Head 1";
    public static final String bxo = "AttachPoint House Wall Tapestry 1";
    public static final String bxp = "AttachPoint House Wall Tapestry 2";
    public static final String bxq = "AttachPoint House Internal Misc 1";
    public static final String bxr = "AttachPoint House Internal Misc 2";
    public static final String bxs = "AttachPoint House Internal Misc 3";
    public static final String bxt = "AttachPoint House Internal Misc 4";
    public static final String bxu = "AttachPoint House Internal Misc 5";
    public static final String bxv = "AttachPoint House Internal Misc 6";
    public static final String bxw = "AttachPoint House Internal Misc 7";
    public static final String bxx = "AttachPoint House Internal Misc 8";
    public static final String bxy = "AttachPoint House Internal Misc 9";
    public static final String bxz = "AttachPoint House External Misc 1";
    public static final String bya = "AttachPoint House External Misc 2";
    public static final String byb = "AttachPoint House External Misc 3";
    public static final String byc = "AttachPoint House External Misc 4";
    public static final String byd = "AttachPoint House External Misc 5";
    public static final String bye = "AttachPoint House External Misc 6";
    public static final String byf = "AttachPoint House External Misc 7";
    public static final String byg = "AttachPoint House External Misc 8";
    public static final String byh = "AttachPoint House External Misc 9";
    public static final String byi = "AttachPoint House Bank 1";
    public static final String byj = "AttachPoint House Vendor 1";
    public static final String byk = "AttachPoint House Bed 1";
    public static final String byl = "AttachPoint House Slot Machine 1";
    public static final String bym = "AttachPoint Fortress Main";
    public static final String byn = "AttachPoint Fortress Gun 01";
    public static final String byo = "AttachPoint Fortress Gun 02";
    public static final String byp = "AttachPoint Fortress Gun 03";
    public static final String byq = "AttachPoint Fortress Gun 04";
    public static final String byr = "AttachPoint Fortress Gun 05";
    public static final String bys = "AttachPoint Fortress Gun 06";
    public static final String byt = "AttachPoint Fortress Gun 07";
    public static final String byu = "AttachPoint Fortress Gun 08";
    public static final String byv = "AttachPoint Fortress Gun 09";
    public static final String byw = "AttachPoint Fortress Gun 10";
    public static final int byx = 4;
    public static final int byy = 3;
    public static final String byz = "AttachPoint Fortress Gun 01 Player";
    public static final String bza = "AttachPoint Fortress Gun 02 Player";
    public static final String bzb = "AttachPoint Fortress Gun 03 Player";
    public static final String bzc = "AttachPoint Fortress Gun 04 Player";
    public static final String bzd = "AttachPoint Fortress Gun 05 Player";
    public static final String bze = "AttachPoint Fortress Gun 06 Player";
    public static final String bzf = "AttachPoint Fortress Gun 07 Player";
    public static final String bzg = "AttachPoint Fortress Gun 08 Player";
    public static final String bzh = "AttachPoint Fortress Gun 09 Player";
    public static final String bzi = "AttachPoint Fortress Gun 10 Player";
    public static final String bzj = "AttachPoint Player Backpack";
    public static final String bzk = "AttachPoint Object Owner Display";
    public static final String bzl = "AttachPoint TradeRoute Window Open";
    public static final String bzm = "AttachPoint TradeRoute Window Closed";
    public static final String bzn = "AttachPoint Player BloodCraft SFX";
    public static final String bzo = "AttachPoint Player ShadeCraft SFX";
    public static final String bzp = "AttachPoint Player NonBlock SFX";
    public static final String bzq = "AttachPoint Shovel";
    public static final String bzr = "AttachPoint_Depth Charger";
    public static final String bzs = "AttachPoint_Depth Charge 01";
    public static final String bzt = "AttachPoint_Depth Charge 02";
    public static final String bzu = "AttachPoint_Depth Charge 03";
    public static final String bzv = "AttachPoint_Depth Charge 04";
    public static final String bzw = "AttachPoint_Depth Charge 05";
    public static final String bzx = "AttachPoint_Depth Charge 06";
    public static final String bzy = "AttachPoint_Depth Charge 07";
    public static final String bzz = "AttachPoint_Depth Charge 08";
    public static final String caa = "AttachPoint_Depth Charge 09";
    public static final String cab = "AttachPoint_Depth Charge 10";
    public static final String cac = "AttachPoint_Depth Charge 11";
    public static final String cad = "AttachPoint_Depth Charge 12";
    public static final String cae = "AttachPoint_Depth Charge 13";
    public static final String caf = "AttachPoint_Depth Charge 14";
    public static final String cag = "AttachPoint_Depth Charge 15";
    public static final String cah = "AttachPoint_Depth Charge 16";
    public static final String cai = "AttachPoint_Depth Charge 17";
    public static final String caj = "AttachPoint_Depth Charge 18";
    public static final String cak = "AttachPoint_Depth Charge 19";
    public static final String cal = "AttachPoint_Depth Charge 20";
    public static final int cam = 20;
    private static final String[] can = new String[]{"AttachPoint_None", "AttachPoint_Engine", "AttachPoint_Cape", "AttachPoint_Hair", "AttachPoint_Helmet", "AttachPoint_Jaw", "AttachPoint_Left Armpad", "AttachPoint_Left Elbow", "AttachPoint_Left Eye", "AttachPoint_Left Foot", "AttachPoint_Left Girdle", "AttachPoint_Left Glove", "AttachPoint_Left Greave", "AttachPoint_Left Shoe", "AttachPoint_Left Shoulderpad", "AttachPoint_Middle Girdle", "AttachPoint_Necklace", "AttachPoint_Pants", "AttachPoint_PantsArmor", "AttachPoint_Pelvis Left", "AttachPoint_Pelvis Right", "AttachPoint_Quiver", "AttachPoint_Ribcage Back", "AttachPoint_Ribcage Back Staff", "AttachPoint_Ribcage Back Bow", "AttachPoint_Right Armpad", "AttachPoint_Right Elbow", "AttachPoint_Right Eye", "AttachPoint_Right Foot", "AttachPoint_Right Girdle", "AttachPoint_Right Glove", "AttachPoint_Right Greave", "AttachPoint_Right Shoe", "AttachPoint_Right Shoulderpad", "AttachPoint_Robe", "AttachPoint_Shield", "AttachPoint_Shirt", "AttachPoint_Torso", "AttachPoint_Weapon", "AttachPoint_Weapon Left", "AttachPoint_Weapon Bow", "AttachPoint_Weapon Grenade", "AttachPoint_Weapon Halberd", "AttachPoint_Weapon TwoHanded", "AttachPoint_Weapon Staff", "AttachPoint_Weapon Arrow", "AttachPoint_Mount_Rider1", "AttachPoint_Mount_Horse_Tail", "AttachPoint_Target Front 01", "AttachPoint_Target Front 02", "AttachPoint_Target Front 03", "AttachPoint_Target Front 04", "AttachPoint_Target Front 05", "AttachPoint_Target Front 06", "AttachPoint_Target Front 07", "AttachPoint_Target Front 08", "AttachPoint_Target Front 09", "AttachPoint_Target Front 10", "AttachPoint_Target Back 01", "AttachPoint_Target Back 02", "AttachPoint_Target Back 03", "AttachPoint_Target Back 04", "AttachPoint_Target Back 05", "AttachPoint_Target Back 06", "AttachPoint_Target Back 07", "AttachPoint_Target Back 08", "AttachPoint_Target Back 09", "AttachPoint_Target Back 10", "AttachPoints_Char Left Palm SFX", "AttachPoints_Char Right Palm SFX", "AttachPoints_Char Left Dagger Tip SFX", "AttachPoints_Char Right Dagger Tip SFX", "AttachPoints_Char Sword Tip SFX", "AttachPoints_Char Sword 2Hand Tip SFX", "AttachPoints_Char Halberd Tip SFX", "AttachPoints_Char Club Tip SFX", "AttachPoints_Char Gank Impact 1", "AttachPoints_Char Gank Impact 2", "AttachPoint_Vehicle Steering Wheel", "AttachPoint_Vehicle Steering Wheel Player", "AttachPoint_Vehicle Sail 01", "AttachPoint_Vehicle Sail 02", "AttachPoint_Vehicle Sail 03", "AttachPoint_Vehicle Sail 04", "AttachPoint_Vehicle Sail 05", "AttachPoint_Vehicle Sail 06", "AttachPoint_Vehicle Sail 07", "AttachPoint_Vehicle Sail 08", "AttachPoint_Vehicle Sail 09", "AttachPoint_Vehicle Sail 10", "AttachPoint_Vehicle Sail Type2 01", "AttachPoint_Vehicle Sail Type2 02", "AttachPoint_Vehicle Sail Type2 03", "AttachPoint_Vehicle Sail Type2 04", "AttachPoint_Vehicle Sail Type2 05", "AttachPoint_Vehicle Sail Type2 06", "AttachPoint_Vehicle Sail Type2 07", "AttachPoint_Vehicle Sail Type2 08", "AttachPoint_Vehicle Sail Type2 09", "AttachPoint_Vehicle Sail Type2 10", "AttachPoint_Vehicle Sail Type3 01", "AttachPoint_Vehicle Sail Type3 02", "AttachPoint_Vehicle Sail Type3 03", "AttachPoint_Vehicle Sail Type3 04", "AttachPoint_Vehicle Sail Type3 05", "AttachPoint_Vehicle Sail Type3 06", "AttachPoint_Vehicle Sail Type3 07", "AttachPoint_Vehicle Sail Type3 08", "AttachPoint_Vehicle Sail Type3 09", "AttachPoint_Vehicle Sail Type3 10", "AttachPoint_Vehicle Sail Type4 01", "AttachPoint_Vehicle Sail Type4 02", "AttachPoint_Vehicle Sail Type4 03", "AttachPoint_Vehicle Sail Type4 04", "AttachPoint_Vehicle Sail Type4 05", "AttachPoint_Vehicle Sail Type4 06", "AttachPoint_Vehicle Sail Type4 07", "AttachPoint_Vehicle Sail Type4 08", "AttachPoint_Vehicle Sail Type4 09", "AttachPoint_Vehicle Sail Type4 10", "AttachPoint_Vehicle Gun 01", "AttachPoint_Vehicle Gun 02", "AttachPoint_Vehicle Gun 03", "AttachPoint_Vehicle Gun 04", "AttachPoint_Vehicle Gun 05", "AttachPoint_Vehicle Gun 06", "AttachPoint_Vehicle Gun 07", "AttachPoint_Vehicle Gun 08", "AttachPoint_Vehicle Gun 09", "AttachPoint_Vehicle Gun 10", "AttachPoint_Vehicle Gun 11", "AttachPoint_Vehicle Gun 12", "AttachPoint_Vehicle Gun 13", "AttachPoint_Vehicle Gun 14", "AttachPoint_Vehicle Gun 15", "AttachPoint_Vehicle Gun 16", "AttachPoint_Vehicle Gun 17", "AttachPoint_Vehicle Gun 18", "AttachPoint_Vehicle Gun 19", "AttachPoint_Vehicle Gun 20", "AttachPoint_Vehicle Gun 21", "AttachPoint_Vehicle Gun 22", "AttachPoint_Vehicle Gun 23", "AttachPoint_Vehicle Gun 24", "AttachPoint_Vehicle Gun 25", "AttachPoint_Vehicle Gun 26", "AttachPoint_Vehicle Gun 27", "AttachPoint_Vehicle Gun 28", "AttachPoint_Vehicle Gun 29", "AttachPoint_Vehicle Gun 30", "AttachPoint_Vehicle Gun 31", "AttachPoint_Vehicle Gun 32", "AttachPoint_Vehicle Gun 33", "AttachPoint_Vehicle Gun 34", "AttachPoint_Vehicle Gun 35", "AttachPoint_Vehicle Gun 36", "AttachPoint_Vehicle Gun 37", "AttachPoint_Vehicle Gun 38", "AttachPoint_Vehicle Gun 39", "AttachPoint_Vehicle Gun 40", "AttachPoint_Vehicle Gun 41", "AttachPoint_Vehicle Gun 42", "AttachPoint_Vehicle Gun 43", "AttachPoint_Vehicle Gun 44", "AttachPoint_Vehicle Gun 45", "AttachPoint_Vehicle Gun 46", "AttachPoint_Vehicle Gun 47", "AttachPoint_Vehicle Gun 48", "AttachPoint_Vehicle Gun 49", "AttachPoint_Vehicle Gun 50", "AttachPoint_Vehicle Gun 01 Player", "AttachPoint_Vehicle Gun 02 Player", "AttachPoint_Vehicle Gun 03 Player", "AttachPoint_Vehicle Gun 04 Player", "AttachPoint_Vehicle Gun 05 Player", "AttachPoint_Vehicle Gun 06 Player", "AttachPoint_Vehicle Gun 07 Player", "AttachPoint_Vehicle Gun 08 Player", "AttachPoint_Vehicle Gun 09 Player", "AttachPoint_Vehicle Gun 10 Player", "AttachPoint_Vehicle Gun 11 Player", "AttachPoint_Vehicle Gun 12 Player", "AttachPoint_Vehicle Gun 13 Player", "AttachPoint_Vehicle Gun 14 Player", "AttachPoint_Vehicle Gun 15 Player", "AttachPoint_Vehicle Gun 16 Player", "AttachPoint_Vehicle Gun 17 Player", "AttachPoint_Vehicle Gun 18 Player", "AttachPoint_Vehicle Gun 19 Player", "AttachPoint_Vehicle Gun 20 Player", "AttachPoint_Vehicle Gun 21 Player", "AttachPoint_Vehicle Gun 22 Player", "AttachPoint_Vehicle Gun 23 Player", "AttachPoint_Vehicle Gun 24 Player", "AttachPoint_Vehicle Gun 25 Player", "AttachPoint_Vehicle Gun 26 Player", "AttachPoint_Vehicle Gun 27 Player", "AttachPoint_Vehicle Gun 28 Player", "AttachPoint_Vehicle Gun 29 Player", "AttachPoint_Vehicle Gun 30 Player", "AttachPoint_Vehicle Gun 31 Player", "AttachPoint_Vehicle Gun 32 Player", "AttachPoint_Vehicle Gun 33 Player", "AttachPoint_Vehicle Gun 34 Player", "AttachPoint_Vehicle Gun 35 Player", "AttachPoint_Vehicle Gun 36 Player", "AttachPoint_Vehicle Gun 37 Player", "AttachPoint_Vehicle Gun 38 Player", "AttachPoint_Vehicle Gun 39 Player", "AttachPoint_Vehicle Gun 40 Player", "AttachPoint_Vehicle Gun 41 Player", "AttachPoint_Vehicle Gun 42 Player", "AttachPoint_Vehicle Gun 43 Player", "AttachPoint_Vehicle Gun 44 Player", "AttachPoint_Vehicle Gun 45 Player", "AttachPoint_Vehicle Gun 46 Player", "AttachPoint_Vehicle Gun 47 Player", "AttachPoint_Vehicle Gun 48 Player", "AttachPoint_Vehicle Gun 49 Player", "AttachPoint_Vehicle Gun 50 Player", "AttachPoint_Vehicle Fishnet 01", "AttachPoint_Vehicle Fishnet 02", "AttachPoint_Vehicle Fishnet 03", "AttachPoint_Vehicle Fishnet 04", "AttachPoint_Vehicle Fishnet 05", "AttachPoint_Vehicle Fishnet 06", "AttachPoint_Vehicle Fishnet 07", "AttachPoint_Vehicle Fishnet 08", "AttachPoint_Vehicle Fishnet 09", "AttachPoint_Vehicle Fishnet 10", "AttachPoint_Vehicle Damage 01", "AttachPoint_Vehicle Damage 02", "AttachPoint_Vehicle Damage 03", "AttachPoint_Vehicle Damage 04", "AttachPoint_Vehicle Damage 05", "AttachPoint_Vehicle Damage 06", "AttachPoint_Vehicle Damage 07", "AttachPoint_Vehicle Damage 08", "AttachPoint_Vehicle Damage 09", "AttachPoint_Vehicle Damage 10", "AttachPoint_Vehicle Damage 11", "AttachPoint_Vehicle Damage 12", "AttachPoint_Vehicle Damage 13", "AttachPoint_Vehicle Damage 14", "AttachPoint_Vehicle Damage 15", "AttachPoint_Vehicle Damage 16", "AttachPoint_Vehicle Damage 17", "AttachPoint_Vehicle Damage 18", "AttachPoint_Vehicle Damage 19", "AttachPoint_Vehicle Damage 20", "AttachPoint_Vehicle Damage 21", "AttachPoint_Vehicle Damage 22", "AttachPoint_Vehicle Damage 23", "AttachPoint_Vehicle Damage 24", "AttachPoint_Vehicle Damage 25", "AttachPoint_Gun Camera", "AttachPoint_Gun Base Player", "AttachPoint_Gun Base Gun", "AttachPoint_Gun Shoot", "AttachPoint_Gun Damage 01", "AttachPoint_Gun Damage 02", "AttachPoint_Gun Damage 03", "AttachPoint_Gun Damage 04", "AttachPoint_Gun Damage 05", "AttachPoint_Gun Damage 06", "AttachPoint_Gun Damage 07", "AttachPoint_Gun Damage 08", "AttachPoint_Gun Damage 09", "AttachPoint_Gun Damage 10", "AttachPoint_Mount_Rider1 BaseOffset", "AttachPoint Mount Camera", "AttachPoint Vehicle Camera", "AttachPoint Mount Camera Distance", "AttachPoint Vehicle Camera Distance", "AttachPoint Character Eye Center", "AttachPoint Character Crouch Eye Center", "AttachPoint Character Chest Center", "AttachPoint Character Crouch Chest Center", "AttachPoint FP Hands Hum_f Arrow", "AttachPoint FP Hands Hum_f Grenade", "AttachPoint FP Hands Hum_f Bow", "AttachPoint FP Hands Hum_f Staff", "AttachPoint_Vehicle SFX 01", "AttachPoint_Vehicle SFX 02", "AttachPoint_Vehicle SFX 03", "AttachPoint_Vehicle SFX 04", "AttachPoint_Vehicle SFX 05", "AttachPoint_Vehicle SFX 06", "AttachPoint_Vehicle SFX 07", "AttachPoint_Vehicle SFX 08", "AttachPoint_Vehicle SFX 09", "AttachPoint_Vehicle SFX 10", "AttachPoint_Vehicle SFX 11", "AttachPoint_Vehicle SFX 12", "AttachPoint_Vehicle SFX 13", "AttachPoint_Vehicle SFX 14", "AttachPoint_Vehicle SFX 15", "AttachPoint_Vehicle SFX 16", "AttachPoint_Vehicle SFX 17", "AttachPoint_Vehicle SFX 18", "AttachPoint_Vehicle SFX 19", "AttachPoint_Vehicle SFX 20", "AttachPoint_Structure Spawn Delta", "AttachPoint_Structure Damage 01", "AttachPoint_Structure Damage 02", "AttachPoint_Structure Damage 03", "AttachPoint_Structure Damage 04", "AttachPoint_Structure Damage 05", "AttachPoint_Structure Damage 06", "AttachPoint_Structure Damage 07", "AttachPoint_Structure Damage 08", "AttachPoint_Structure Damage 09", "AttachPoint_Structure Damage 10", "AttachPoint_Structure Damage 11", "AttachPoint_Structure Damage 12", "AttachPoint_Structure Damage 13", "AttachPoint_Structure Damage 14", "AttachPoint_Structure Damage 15", "AttachPoint_Structure Damage 16", "AttachPoint_Structure Damage 17", "AttachPoint_Structure Damage 18", "AttachPoint_Structure Damage 19", "AttachPoint_Structure Damage 20", "AttachPoint_Structure SFX 01", "AttachPoint_Structure SFX 02", "AttachPoint_Structure SFX 03", "AttachPoint_Structure SFX 04", "AttachPoint_Structure SFX 05", "AttachPoint_Structure SFX 06", "AttachPoint_Structure SFX 07", "AttachPoint_Structure SFX 08", "AttachPoint_Structure SFX 09", "AttachPoint_Structure SFX 10", "AttachPoint_Structure SFX 11", "AttachPoint_Structure SFX 12", "AttachPoint_Structure SFX 13", "AttachPoint_Structure SFX 14", "AttachPoint_Structure SFX 15", "AttachPoint_Structure SFX 16", "AttachPoint_Structure SFX 17", "AttachPoint_Structure SFX 18", "AttachPoint_Structure SFX 19", "AttachPoint_Structure SFX 20", "AttachPoint_Structure Kill 01", "AttachPoint_Structure Kill 02", "AttachPoint_Structure Kill 03", "AttachPoint_Structure Kill 04", "AttachPoint_Structure Kill 05", "AttachPoint_Structure Kill 06", "AttachPoint_Structure Kill 07", "AttachPoint_Structure Kill 08", "AttachPoint_Structure Kill 09", "AttachPoint_Structure Kill 10", "AttachPoint_Structure Kill 11", "AttachPoint_Structure Kill 12", "AttachPoint_Structure Kill 13", "AttachPoint_Structure Kill 14", "AttachPoint_Structure Kill 15", "AttachPoint_Structure Kill 16", "AttachPoint_Structure Kill 17", "AttachPoint_Structure Kill 18", "AttachPoint_Structure Kill 19", "AttachPoint_Structure Kill 20", "AttachPoint_Structure Spawn 01", "AttachPoint_Structure Spawn 02", "AttachPoint_Structure Spawn 03", "AttachPoint_Structure Spawn 04", "AttachPoint_Structure Spawn 05", "AttachPoint_Structure Spawn 06", "AttachPoint_Structure Spawn 07", "AttachPoint_Structure Spawn 08", "AttachPoint_Structure Spawn 09", "AttachPoint_Structure Spawn 10", "AttachPoint_Structure Spawn 11", "AttachPoint_Structure Spawn 12", "AttachPoint_Structure Spawn 13", "AttachPoint_Structure Spawn 14", "AttachPoint_Structure Spawn 15", "AttachPoint_Structure Spawn 16", "AttachPoint_Structure Spawn 17", "AttachPoint_Structure Spawn 18", "AttachPoint_Structure Spawn 19", "AttachPoint_Structure Spawn 20", "AttachPoint_Structure Big Spawn 01", "AttachPoint_Structure Big Spawn 02", "AttachPoint_Structure Big Spawn 03", "AttachPoint_Structure Big Spawn 04", "AttachPoint_Structure Big Spawn 05", "AttachPoint_Structure Big Spawn 06", "AttachPoint_Structure Big Spawn 07", "AttachPoint_Structure Big Spawn 08", "AttachPoint_Structure Big Spawn 09", "AttachPoint_Structure Big Spawn 10", "AttachPoint_GuardTower Fire 01", "AttachPoint_Structure Vendor 01", "AttachPoint_Monster Fire 01", "AttachPoint_Vehicle Storage 01", "AttachPoint_Player_Spawn_Location", "AttachPoint Structure Gate Open", "AttachPoint Structure Gate Closed", "AttachPoint House Door Open", "AttachPoint House Door Closed", "AttachPoint House Flag", "AttachPoint House Crafting Station", "AttachPoint House Ridge Element", "AttachPoint House External Element", "AttachPoint House Herb Garden", "AttachPoint House Magical Element", "AttachPoint House Painting 1", "AttachPoint House Painting 2", "AttachPoint House Animal Head 1", "AttachPoint House Wall Tapestry 1", "AttachPoint House Wall Tapestry 2", "AttachPoint House Internal Misc 1", "AttachPoint House Internal Misc 2", "AttachPoint House Internal Misc 3", "AttachPoint House Internal Misc 4", "AttachPoint House Internal Misc 5", "AttachPoint House Internal Misc 6", "AttachPoint House Internal Misc 7", "AttachPoint House Internal Misc 8", "AttachPoint House Internal Misc 9", "AttachPoint House External Misc 1", "AttachPoint House External Misc 2", "AttachPoint House External Misc 3", "AttachPoint House External Misc 4", "AttachPoint House External Misc 5", "AttachPoint House External Misc 6", "AttachPoint House External Misc 7", "AttachPoint House External Misc 8", "AttachPoint House External Misc 9", "AttachPoint House Bank 1", "AttachPoint House Vendor 1", "AttachPoint House Bed 1", "AttachPoint House Slot Machine 1", "AttachPoint Fortress Main", "AttachPoint Fortress Gun 01", "AttachPoint Fortress Gun 02", "AttachPoint Fortress Gun 03", "AttachPoint Fortress Gun 04", "AttachPoint Fortress Gun 05", "AttachPoint Fortress Gun 06", "AttachPoint Fortress Gun 07", "AttachPoint Fortress Gun 08", "AttachPoint Fortress Gun 09", "AttachPoint Fortress Gun 10", "AttachPoint Fortress Gun 01 Player", "AttachPoint Fortress Gun 02 Player", "AttachPoint Fortress Gun 03 Player", "AttachPoint Fortress Gun 04 Player", "AttachPoint Fortress Gun 05 Player", "AttachPoint Fortress Gun 06 Player", "AttachPoint Fortress Gun 07 Player", "AttachPoint Fortress Gun 08 Player", "AttachPoint Fortress Gun 09 Player", "AttachPoint Fortress Gun 10 Player", "AttachPoint Player Backpack", "AttachPoint Object Owner Display", "AttachPoint TradeRoute Window Open", "AttachPoint TradeRoute Window Closed", "AttachPoint Player BloodCraft SFX", "AttachPoint Player ShadeCraft SFX", "AttachPoint Player NonBlock SFX", "AttachPoint Shovel", "AttachPoint_Depth Charger", "AttachPoint_Depth Charge 01", "AttachPoint_Depth Charge 02", "AttachPoint_Depth Charge 03", "AttachPoint_Depth Charge 04", "AttachPoint_Depth Charge 05", "AttachPoint_Depth Charge 06", "AttachPoint_Depth Charge 07", "AttachPoint_Depth Charge 08", "AttachPoint_Depth Charge 09", "AttachPoint_Depth Charge 10", "AttachPoint_Depth Charge 11", "AttachPoint_Depth Charge 12", "AttachPoint_Depth Charge 13", "AttachPoint_Depth Charge 14", "AttachPoint_Depth Charge 15", "AttachPoint_Depth Charge 16", "AttachPoint_Depth Charge 17", "AttachPoint_Depth Charge 18", "AttachPoint_Depth Charge 19", "AttachPoint_Depth Charge 20", "AttachPoint_Instrument Lute", "AttachPoint_Instrument Flute", "AttachPoint_Instrument Harp", "AttachPoint_Instrument Drum"};

    private afl() {
    }

    public static String[] anb() {
        String[] stringArray = new String[can.length];
        int n = stringArray.length;
        for (int i = 0; i < n; ++i) {
            stringArray[i] = can[i];
        }
        return stringArray;
    }

    public static String[] anc() {
        String[] stringArray = new String[35];
        int n = stringArray.length;
        for (int i = 1; i <= n; ++i) {
            stringArray[i - 1] = can[i];
        }
        return stringArray;
    }

    public static final String[] and() {
        return can;
    }

    public static boolean abz(String string) {
        int n = can.length;
        for (int i = 0; i < n; ++i) {
            if (!can[i].equals(string)) continue;
            return true;
        }
        return false;
    }

    public static int aca(String string) {
        for (int i = 0; i < can.length; ++i) {
            if (!can[i].equals(string)) continue;
            return i;
        }
        return -1;
    }

    public static boolean cci(String string) {
        return vnr.equals(string) || vns.equals(string) || aaxf.equals(string) || acaq.equals(string);
    }

    public static Map acb(String string) {
        if (string == null || string.trim().equals("")) {
            return null;
        }
        String string2 = afl.acc(string);
        return (Map)SFGamelogicInfo.scq().get(string2);
    }

    public static boolean aaa(String string, Map map2) {
        if (string == null || string.trim().equals("")) {
            return false;
        }
        if (map2 == null) {
            return false;
        }
        String string2 = afl.acc(string);
        if (SFGamelogicInfo.scq().containsKey(string2)) {
            return false;
        }
        SFGamelogicInfo.scq().put(string2, map2);
        return true;
    }

    private static String acc(String string) {
        assert (string != null);
        string = string.toLowerCase();
        string = string.replace("\\", "/");
        string = string.replace("//", "/");
        return string;
    }

    public static int aaa(String string, String string2, int n) {
        afk afk2;
        assert (string != null);
        assert (string2 != null);
        assert (n > 0);
        Map map2 = afl.acb(string);
        if (map2 == null) {
            return -1;
        }
        String[] stringArray = afl.and();
        int n2 = afl.aca(string2);
        if (n2 < 0) {
            return -1;
        }
        int n3 = 0;
        for (int i = 0; i < n && (afk2 = (afk)map2.get(stringArray[n2 + i])) != null; ++i) {
            n3 = i + 1;
        }
        return n3;
    }

    public static int aaa(String string, String string2, int n, int n2) {
        afk afk2;
        assert (string != null);
        assert (string2 != null);
        assert (n > 0);
        assert (n2 > 0);
        Map map2 = afl.acb(string);
        if (map2 == null) {
            return -1;
        }
        String[] stringArray = afl.and();
        int n3 = 0;
        for (int i = 0; i < n && (afk2 = (afk)map2.get(stringArray[n2 + i])) != null; ++i) {
            n3 = i + 1;
        }
        return n3;
    }
}

