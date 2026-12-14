package cz.ctyrkaten.train.client.render;

import cz.ctyrkaten.train.client.render.models.*;
import cz.ctyrkaten.train.common.library.Ctyrk4EnumTrains;

import static cz.ctyrkaten.train.client.render.RenderSpec.at;
import static cz.ctyrkaten.train.client.render.RenderSpec.model;

/**
 * Models and textures. Every entry belongs to the Ctyrk4EnumTrains entry of the same name.
 * The builder methods are documented in {@link RenderSpec}, the numbers can be tuned in game with F9.
 */
public enum Ctyrk4RenderEnum {

    LOCO_CD843(model(new ModelCD843(), "CD843_*").offset(-2.8, -0.5, 0).rotate(0, 180, 180).scale(0.8, 0.8, 0.8)
            .smoke("smoke", 3)),
    LOCO_CD127(model(new ModelCD127(), "CD_127_*").offset(0, 0.15, 0).rotate(0, 180, 180)),
    MOTOR_CD127(model(new ModelCD127Motor(), "CD_127_Motor_*").offset(0, 0, 0).rotate(0, 180, 180)),
    PASSENGER_CSDBP920(model(new train.client.render.models.ModelGS4Passenger(), "BP920").offset(0, 0.03, 0).rotate(0, 180, 180).scale(0.8, 1, 0.8)),
    PASSENGER_CDBDMTEEO(model(new train.client.render.models.ModelGS4Passenger(), "CD_Bdmteeo_*").offset(0, 0.03, 0).rotate(0, 180, 180).scale(0.8, 1, 0.8)),
    PASSENGER_CDA149(model(new ModelCDA149(), "CD_A149_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_CDB249(model(new ModelCDB249(), "CD_B249_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_CDBDS(model(new ModelCDBDS(), "CD_BDs_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_CDDS(model(new ModelCDDS(), "CD_Ds_*").offset(-1, 0.15, -0.05).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_CDWRMZ(model(new ModelCDWRMZ(), "CD_WRMz_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PROPAGANDA_CZECH(model(new train.client.render.models.ModelPropagandaCar(), "propaganda_Czech_*").offset(1.1, 0.2, -0.1).rotate(0, 180, 180)),
    PASSENGER_CDBDTN(model(new train.client.render.models.ModelBR_MK2F_Coach(), "CD_Bdtn_*").offset(0.5, 0, 0).rotate(0, 180, 180).scale(1.4, 1, 1)),
    PROPAGANDA_CTYRK4(model(new train.client.render.models.ModelPropagandaCar(), "propaganda_Ctyrk4_*").offset(1.1, 0.2, -0.1).rotate(0, 180, 180)),
    TENDER_CSD387(model(new ModelCSD387Tender(), "CSD387_tender_*").offset(0, -0.42, 0)),
    LOCO_CD742(model(new ModelGP40(), "cd742_*").offset(-0.8, 0.75, 0).rotate(180, 180, 0).scale(0.8, 0.8, 0.8)
            .smoke("smoke", 5, at(1.25, 1.15, 0))),
    LOCO_CD751(model(new ModelCD751(), "CD_751_*").offset(-3.1, 0.15, 0).rotate(0, 180, 180)
            .smoke("smoke", 5, at(1.42, 1.45, 0))),
    LOCO_CD754(model(new ModelCD754(), "CD_754_*").offset(-3.1, 0.15, 0).rotate(0, 180, 180)
            .smoke("smoke", 5, at(1.42, 1.45, 0))),
    LOCO_CD720(model(new ModelCD720(), "CD720_*").offset(-1.1, 0.15, 0).rotate(0, 180, 180)
            .smoke("smoke", 4, at(1.9, 1.45, -0.16), at(1.9, 1.45, 0.16))),
    LOCO_CD151(model(new ModelLocoCD151(), "CD151_*").offset(-2, 0.18, 0).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_ARR845(model(new train.client.render.models.ModelClass175(), "ARR845_*").offset(-2.25, -0.127, 0).rotate(0, 180, 180)
            .smoke("smoke", 1)),
    LOCO_ZSSK350(model(new ModelZSSK350(), "ZSSK350_*").offset(-2, 0.18, 0).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_ZSSK361(model(new ModelZSSK362(), "ZSSK361_*").offset(-2.125, 0.18, 0).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_ZSSK362(model(new ModelCD363(), "ZSSK362_*").offset(-2.125, 0.18, 0).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_ZSSK363(model(new ModelZSSK363(), "ZSSK363_*").offset(-2.125, 0.18, 0).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_CD363(model(new ModelCD363(), "CD363_*").offset(-2.125, 0.18, 0).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_CD230(model(new ModelCD230(), "CD230_*").offset(-2.625, 0, 0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_CD242(model(new ModelCD242(), "CD_242_*").offset(-1.7, 0.05, 0).rotate(0, 0, 180).scale(0.9, 0.9, 0.9)),
    LOCO_CD100(model(new ModelCD100(), "CD_100_*").offset(-1.7, 0.05, 0).rotate(0, 0, 180).scale(0.9, 0.9, 0.9)),
    LOCO_CD140(model(new ModelCD140(), "CD_140_*").offset(-1.7, 0.05, 0).rotate(0, 0, 180).scale(0.9, 0.9, 0.9)),
    LOCO_CD111(model(new ModelCD111(), "CD_111_*").offset(-1.3, 0.1, 0).rotate(0, 0, 180).scale(0.9, 0.9, 0.7)),
    //LOCO_CD714(model(new ModelCD714(), "CD714_*").offset(-0.9, 0.15, 0).rotate(0, 180, 180).scale(1.5, 1.5, 1)
    //        .smoke("smoke", 4, at(1.1, 1.3, 0.15))),
    LOCO_RE420(model(new ModelRE420(), "RE420_*").offset(-1.7, 0.05, 0).rotate(0, 0, 180).scale(0.9, 0.9, 0.9)),
    LOCO_ZSSK131(model(new ModelZSSK131(), "ZSSK131_*").offset(-1.2, -0.47, 0)),
    LOCO_ZSSKC131(model(new ModelZSSKC131(), "ZSSKC131_*").offset(-1.95, 0.05, 0).rotate(180, 0, 0).scale(0.9, 0.9, 0.9)),
    LOCO_CSD387(model(new ModelCSD387Locomotive(), "CSD387_engine_*").offset(0, -0.44, 0)
            .smoke("largesmoke", 3, at(5, 1.75, 0)).explosion("explode", 2, at(5.2, -0.2, 0.8))),
    LOCO_U57(model(new ModelLocoU57(), "locoU57").offset(0, -0.5, 0).rotate(180, 270, 180).scale(0.9, 0.9, 0.9)
            .smoke("largesmoke", 3, at(3.55, 1.5, 0)).smokeOnSlopes().explosion("explode", 2, at(3.2, -0.5, 0.6))),
    TENDER_U57(model(new U57TenderModel(), "tenderU57").offset(0, -0.5, 0).rotate(0, 90, 0).scale(0.9, 0.9, 0.9)),
    LOCO_M1(model(new ModelM1end(), "M1_*").offset(-1.9, 0.15, 0).rotate(0, 180, 180)),
    PASSENGER_M1(model(new ModelM1middle(), "M1_*").offset(-0.3, 0.15, 0).rotate(0, 180, 180)),
    CABOOSE_M1(model(new ModelM1end(), "M1_*").offset(0, 0.15, 0).rotate(0, 0, 180)),
    LOCO_CD471(model(new ModelCD471Loco(), "CD471_loco_*").offset(-1.7, 0.1, 0).rotate(0, 0, 180)),
    LOCO_CD971(model(new ModelCD471Tail(), "CD471_passenger_*").offset(-1.7, 0.1, 0).rotate(0, 0, 180)),
    PASSENGER_CD471(model(new ModelCD471Coach(), "CD471_passenger_*").offset(0, 0.1, 0).rotate(0, 180, 180)),
    LOCO_CD470(model(new ModelCD470Loco(), "CD470_loco_*").offset(-1.9, 0.1, 0).rotate(0, 0, 180)),
    PASSENGER_CD470(model(new ModelCD470Coach(), "CD470_passenger_*").offset(0, 0.1, 0).rotate(0, 180, 180)),
    LOCO_CD451(model(new ModelCD451(), "CD451").offset(-1.65, 0.1, 0.05).rotate(0, 180, 180)),
    PASSENGER_CD451(model(new ModelCD451Coach(), "CD451Coach").offset(-0.4, 0.1, 0.02).rotate(0, 180, 180)),
    LOCO_CD812(model(new ModelCD812(), "CD812").offset(0.2, 0.15, 0).rotate(0, 180, 180)),
    LOCO_CD854(model(new ModelCD854(), "CD854_*").offset(-1.6, 0.15, -0.68).rotate(0, 180, 180)),
    //LOCO_CD842(model(new ModelCD842(), "CD842_*").offset(-1.6, 0.15, -0.68).rotate(0, 180, 180)),
    LOCO_CD460(model(new ModelCD460_Loco(), "CD_460_*").offset(-1.9, 0.1, 0).rotate(0, 180, 180)),
    PASSENGER_CD460(model(new ModelCD460_Coach(), "CD_460_*").offset(0, 0.1, 0).rotate(0, 180, 180)),
    LOCO_8171M(model(new Model8171MLoco(), "8171M_*").offset(-1.9, 0.1, 0).rotate(0, 180, 180)),
    PASSENGER_8171M_MID(model(new Model8171MCoach(), "8171M_*").offset(0, 0.1, 0).rotate(0, 180, 180)),
    PASSENGER_8171M_REAR(model(new Model8171MTail(), "8171M_*").offset(0, 0.1, 0).rotate(0, 0, 180)),
    LOCO_CD383(model(new train.client.render.models.ModelNMBS_HLE_18(), "CD383_*").offset(-1.5, 0.05, 0).rotate(0, 180, 180)),
    LOCO_ZSSK383(model(new ModelZSSK383(), "ZSSK383_*").offset(-1.5, 0.05, 0).rotate(0, 180, 180)),
    LOCO_CD814(model(new ModelCD814(), "cd814_*").offset(-0.8, 0.15, 0).rotate(0, 180, 180)),
    LOCO_CD914(model(new ModelCD914(), "cd_914_*").offset(-0.8, 0.15, 0).rotate(0, 180, 180)),
    PASSENGER_CD014(model(new ModelCD014(), "cd014_*").offset(0, 0.15, 0).rotate(0, 180, 180)),
    LOCO_CD810(model(new ModelCD810(), "cd810_*").offset(-0.8, 0.15, 0).rotate(0, 180, 180)),
    PASSENGER_CD010(model(new ModelCD010(), "cd010_*").offset(0, 0.15, 0).rotate(0, 180, 180)),
    LOCO_CD704(model(new ModelCD704(), "CD704_*").offset(-0.5, 0.15, 0).rotate(0, 180, 180)
            .smoke("smoke", 2, at(0.55, 1, 0))),
    //LOCO_CD708(model(new ModelCD708(), "CD708_*").offset(-0.5, 0.15, 0).rotate(0, 180, 180)),
    PASSENGER_CDBBDGMEE236(model(new ModelCDBBDGMEE236(), "CD_Bbdgmee236_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_MVZSV2(model(new train.client.render.models.ModelRheingoldPassenger_Dining2(), "MVZSV2_*").offset(0.05, 0.15, 0).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    FREIGHT_CDEAS11(model(new ModelCDEAS11(), "CDEAs11_*").offset(0, -0.47, 0)),
    PASSENGER_CDAB349(model(new ModelCDAB349(), "CDAB349_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_ZSSK012(model(new ModelZSSK012(), "ZSSK012_*").offset(0, 0.15, 0).rotate(0, 180, 180)),
    LOCO_CD650(model(new ModelCD650(), "CD650_*").offset(-3.5, 0.3, 0).rotate(0, 180, 180).scale(1.2, 1.1, 1.1)),
    LOCO_CD651(model(new ModelCD651(), "CD651_*").offset(-3.7, 0.3, 0).rotate(0, 180, 180).scale(1.2, 1.1, 1.1)),
    PASSENGER_CD652(model(new ModelCD652(), "CD652_*").offset(-1.3, 0.3, 0).rotate(0, 180, 180).scale(1.2, 1.1, 1.1)),
    LOCO_ZSSK812(model(new ModelZSSK812(), "ZSSK812_*").offset(-0.8, 0.15, 0).rotate(0, 180, 180)),
    LOCO_CDBFHPVEE295(model(new train.client.render.models.ModelClass321(), "CDBfhpvee295_*").offset(-1.5, -0.45, 0).rotate(0, 180, 180)),
    PASSENGER_CDBDMTEE(model(new train.client.render.models.ModelClass321Coach(), "Bdmtee_*").offset(0.6, -0.455, 0).rotate(0, 180, 180)),
    LOCO_CD680(model(new train.client.render.models.ModelClass390Front(), "CD680_loco_*").offset(-2.3, 0, 0).rotate(0, 180, 180)),
    PASSENGER_CD680(model(new train.client.render.models.ModelClass390Coach(), "CD680_coach_*").offset(0, 0, 0).rotate(0, 180, 180)),
    CABOOSE_CD680(model(new train.client.render.models.ModelClass390Panto(), "CD680_tail_*").offset(0, 0, 0).rotate(0, 180, 180)),
    LOCO_CD715(model(new ModelCD715(), "CD715").offset(-0.75, -0.44, 0)
            .smoke("smoke", 4, at(0.75, 1.7, 0))),
    FREIGHT_CDZAS30(model(new ModelCDZAS30(), "CD_ZAS30_*").offset(0, -0.44, 0)),
    FREIGHT_CDNP(model(new ModelCDNP(), "CDNP_*").offset(0, -0.44, 0)),
    FREIGHT_CDKNS(model(new ModelCDKNS(), "CDKNS_*").offset(0, -0.44, 0)),
    PASSENGER_NPPLEKS(model(new ModelNPPLEKS(), "NPPLEKS_*").offset(0, -0.44, 0)),
    FREIGHT_CDES11(model(new ModelCDES11(), "CDES11_*").offset(0, -0.44, 0)),
    LOCO_CSD464(model(new ModelCSD464(), "CSD464_*").offset(-1.5, 0.2, 0).rotate(0, 180, 180)
            .smoke("largesmoke", 5, at(3.05, 1.25, 0)).smokeOnSlopes().explosion("explode", 3, at(2.9, 0, 0.75))),
    LOCO_T4(model(new ModelT4(), "T4_*").offset(-1.25, 0.2, 0).rotate(0, 180, 180)),
    LOCO_CD954(model(new ModelCD954(), "CD954_*").offset(-1, 0.15, -0.68).rotate(0, 180, 180)),
    LOCO_A16(model(new ModelA16Loco(), "A16_*").offset(-4, 0.1, 0).rotate(180, 180, 0)
            .smoke("largesmoke", 3, at(7.2, 1.75, 0)).explosion("explode", 2, at(7.4, -0.2, 0.8))),
    TENDER_A16(model(new ModelA16Tender(), "A16_Tender_*").offset(0, 0.1, 0).rotate(180, 0, 0)),
    FREIGHT_FLBOX(model(new ModelFLBox(), "FLBox_*").offset(0, 0.1, 0).rotate(180, 0, 0).scale(1.3, 1.1, 0.9)),
    LOCO_TITAN(model(new ModelClassTitan(), "Titan_*").offset(-3, 0, 0).rotate(180, 180, 0)
            .smoke("largesmoke", 3, at(5.68, 1.2, 0)).explosion("explode", 2, at(4.4, -0.2, 0.8))),
    TENDER_TITAN(model(new ModelClassTitanTender(), "Titan_Tender_*").offset(0, 0, 0).rotate(180, 0, 0)),
    LOCO_SF482(model(new ModelSF482(), "SF_4-8-2_*").offset(-3, 0, 0).rotate(180, 180, 0)
            .smoke("largesmoke", 3, at(5.35, 1.2, 0)).explosion("explode", 2, at(4.4, -0.2, 0.8))),
    TENDER_SF_LARGE(model(new ModelSFTenderLarge(), "SFTenderLarge_*").offset(0, 0, 0).rotate(180, 0, 0)),
    LOCO_SDHIGH(model(new ModelSDHigh(), "SDHigh_*").offset(-1.65, 0, 0).rotate(180, 180, 0)
            .smoke("smoke", 5, at(1.1, 1.3, 0))),
    LOCO_SDLOW(model(new ModelSDLow(), "SDLow_*").offset(-1.65, 0, 0).rotate(180, 180, 0)
            .smoke("smoke", 5, at(1.1, 1.3, 0))),
    LOCO_SDBUNIT(model(new ModelSDBUnit(), "SDBUnit_*").offset(-1.65, 0, 0).rotate(180, 180, 0)
            .smoke("smoke", 5, at(1.1, 1.3, 0))),
    LOCO_SD(model(new ModelSD(), "SD_*").offset(-2.35, 0, 0).rotate(180, 180, 0)
            .smoke("smoke", 5, at(1.9, 1.3, 0))),
    PASSENGER_CSDAA(model(new ModelCDB249(), "CSD_Aa_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_CSDABA(model(new ModelCDB249(), "CSD_ABa_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_CSDBA(model(new ModelCDB249(), "CSD_Ba_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_CSDBDA(model(new ModelCDB249(), "CSD_Bda_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_CSDWR(model(new ModelCDB249(), "CSD_WR_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_CD1216(model(new train.client.render.models.BR185_EngineModel(), "CD1216_Loco_*").offset(-2, 0.1, 0).rotate(0, 180, 180)),
    PASSENGER_CDBMPZ1(model(new train.client.render.models.ModelBR_MK4_Coach(), "CD_Bmpz_*").offset(0.2, 0, 0).rotate(0, 180, 180)),
    PASSENGER_CDARBMPZ(model(new train.client.render.models.ModelBR_MK4_Buffet(), "CD_ARbmpz_*").offset(0.22, 0, 0).rotate(0, 180, 180)),
    LOCO_CDAFMPZ(model(new train.client.render.models.ModelClass321(), "CD_Afmpz_*").offset(-1.2, -0.455, 0).rotate(0, 180, 180)),
    PASSENGER_OBB(model(new ModelCDB249(), "OBB_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_CD163(model(new ModelLocoCD151(), "CD163_*").offset(-2.125, 0.18, 0).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_CD162(model(new ModelCD362(), "CD162_*").offset(-2.125, 0.18, 0).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_CD162WTB(model(new ModelCD362WTB(), "CD162WTB_*").offset(-2.125, 0.18, 0).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_CD362(model(new ModelCD362(), "CD362_*").offset(-2.125, 0.18, 0).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_CD362WTB(model(new ModelCD362WTB(), "CD362WTB_*").offset(-2.125, 0.18, 0).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_CD263(model(new ModelCD363(), "CD263_*").offset(-2.125, 0.18, 0).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    TANK_ERMEWA(model(new train.client.render.models.ModelTankWagonThreeDome(), "Tank_*").offset(0, 0.17, 0).rotate(0, 180, 180)),
    PASSENGER_ZSSKB(model(new ModelCDB249(), "ZSSK_B_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_CSD477(model(new ModelCSD477(), "CSD477_*").offset(-6.7, 1.25, 0.63).rotate(0, 180, 180).scale(1.2, 1.125, 0.92)
            .smoke("largesmoke", 3, at(6.5, 1.75, 0)).explosion("explode", 2, at(6, -0.2, 0.8))),
    LOCO_T478_1(model(new ModelT478a1(), "T478-1_*").offset(-3.1, 0.15, 0).rotate(0, 180, 180)
            .smoke("smoke", 5, at(1.42, 1.45, 0))),
    PASSENGER_CDBALM020(model(new ModelBalm020(), "CDBalm020_*").offset(1, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_CDBTX763(model(new ModelBtx763(), "CDBtx763_*").offset(1, 0.15, -0.6).rotate(0, 180, 180).scale(0.8, 1, 0.9)),
    LOCO_CD850(model(new ModelCD850(), "CD850_*").offset(-1.6, 0.15, -0.68).rotate(0, 180, 180)),
    LOCO_CD820(model(new ModelCD820(), "CD820_*").offset(-1.4, 0.15, -0.68).rotate(0, 180, 180)
            .smoke("smoke", 5, at(4.6, 1, -0.45))),
    PASSENGER_CDBDMPZ(model(new ModelComfortJet(), "CD_BDMPZ_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_CDAMPZ(model(new ModelComfortJet(), "CD_AMPZ_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_CDBMPZ(model(new ModelComfortJet(), "CD_BMPZ_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_CDBBMPZ(model(new ModelComfortJet(), "CD_BBMPZ_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_APM1990(model(new ModelCDB249(), "APM1990_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    PASSENGER_ORIENT(model(new ModelCDB249(), "ORIENT_*").offset(1.55, 0.15, -0.6).rotate(0, 180, 180).scale(0.9, 1, 0.9)),
    LOCO_DUEWAG_GT6ZR(model(new train.client.render.models.ModelDuewagGT6ZRLoco(), "Duewag_GT6_*").offset(-0.85, 0.2, 0).rotate(0, 180, 180)),
    TAIL_DUEWAG_GT6ZR(model(new train.client.render.models.ModelDuewagGT6ZRTail(), "Duewag_GT6_*").offset(-0.85, 0.2, 0).rotate(0, 180, 180)),
    LOCO_SPAWN_TRAM(model(new train.client.render.models.ModelB80C_A(), "SpawnTram_*").offset(-1.25, 0.15, 0).rotate(0, 180, 180)),
    TAIL_SPAWN_TRAM(model(new train.client.render.models.ModelB80C_B(), "SpawnTram2_*").offset(-1.25, 0.15, 0).rotate(0, 180, 180)),
    LOCO_CD770(model(new ModelCD770(), "CD770_*").offset(-2.4, 0.1, 0).rotate(0, 180, 180).scale(0.8, 1, 0.9)
            .smoke("smoke", 5, at(1.4, 1.3, 0))),
    LOCO_CD844(model(new ModelCD844(), "CD844_*").offset(-2.5, -0.1, 0.03).rotate(0, 180, 180)),
    LOCO_HP(model(new train.client.render.models.ModelBR_Britannia_Class(), "HP_LOCO_*").offset(-2.3, -0.05, 0).rotate(0, 180, 180)
            .smoke("largesmoke", 3, at(3.78, 1.4, 0)).smokeOnSlopes().explosion("explode", 2, at(4.1, 0.05, 0.65))),
    TENDER_HP(model(new train.client.render.models.ModelBR1_Tender(), "HP_TENDER_*").offset(0, -0.01, 0).rotate(0, 180, 180)),
    COACH_HP(model(new train.client.render.models.ModelBR_Mk1_TSO(), "HP_COACH_*").offset(0, 0, 0).rotate(0, 180, 180)),
    //LOCO_CD169(model(new ModelCD169(), "CD169_*").offset(-1.5, 0.05, 0).rotate(0, 180, 180)),
    //LOCO_CSD534(model(new ModelCSD534(), "CSD534_*").offset(-3.5, 1.05, 0.69).rotate(0, 180, 180)
    //        .smoke("largesmoke", 10, at(3, 1.5, 0)).smokeOnSlopes().explosion("explode", 3, at(2.9, -0.25, 0.75))),
    //LOCO_CSD555(model(new ModelCSD555(), "CSD555_*").offset(-4.75, 1.05, 0.69).rotate(0, 180, 180)
    //        .smoke("largesmoke", 3, at(4.25, 1.5, 0)).smokeOnSlopes().explosion("explode", 3, at(4, -0.2, 0.75))),
    //TENDER_CSD555(model(new ModelTenderCSD555(), "CSDTender555_*").offset(-6, 1.05, 0.69).rotate(0, 180, 180)),
    ;

    private final RenderSpec spec;

    Ctyrk4RenderEnum(RenderSpec spec) {
        this.spec = spec.forEntity(Ctyrk4EnumTrains.valueOf(name()).getSpec().getEntityClass());
    }

    public RenderSpec getSpec() {
        return spec;
    }
}
