package cz.ctyrkaten.train.common.library;

import cz.ctyrkaten.train.common.entity.rollingStock.*;
import cz.ctyrkaten.train.common.spec.TrainSpec;
import train.common.api.AbstractTrains;

import java.util.HashMap;
import java.util.Map;

import static cz.ctyrkaten.train.common.spec.TrainSpec.*;

/**
 * All trains of the pack and their constants, one entry each. The builder methods are documented in {@link TrainSpec}.
 * <p>
 * To add a train: an entry here, one of the same name in Ctyrk4RenderEnum, an entity class and a line in the lang
 * file. Sounds are optional. In a development environment the numbers can be tuned in game with F9, which also writes
 * them back here, so please keep the {@code .name(value)} format.
 */
public enum Ctyrk4EnumTrains {

    LOCO_CD843(diesel("locoCD843", "CD 843", Ctyrk4EntityLocoDieselCD843.class)
            .item("minecartLocoCD843", "CD_843")
            .liveries("Blue")
            .power(816).maxSpeed(111).mass(1.4).accel(0.7).brake(0.9)
            .fuelUse(10).heating(100).tank(8000)
            .bogie(-5.2).coupling(0.8).rider(5.35, -0.15, -0.35).railcar()),
    LOCO_CD127(electric("locoElectricCD127", "Loco Electric CD 127", Ctyrk4EntityLocoElectricCD127.class)
            .item("minecartCD127", "CD_127_Loco")
            .liveries("Red", "Lime")
            .power(2978).maxSpeed(66).accel(0.9).brake(0.946)
            .fuelUse(15).heating(400)
            .bogie(-1).coupling(1.2).rider(1.05, 0, 0)),
    MOTOR_CD127(freight("CD127Motor", "CD 127 Motor", Ctyrk4EntityCD127Motor.class)
            .item("minecartCD127Motor", "CD_127_Motor")
            .liveries("Red", "Lime")
            .mass(0.5).cargo(27).coupling(1.1)),
    // Both this wagon and the Bdmteeo below used to be "CSD Bp 920", so worlds always loaded the Bdmteeo.
    // The Bdmteeo keeps the name, that way existing saves look the same as before.
    PASSENGER_CSDBP920(passenger("passengerCSDBP920", "CSD Bp920", Ctyrk4EntityPassengerCSDBP920.class)
            .item("minecartCSDBP920", "CSD_BP_920")
            .mass(1).coupling(3.1).rider(-0.5, 0.15)),
    PASSENGER_CDBDMTEEO(passenger("passengerCDBDMTEEO", "CSD Bp 920", Ctyrk4EntityPassengerCDBDMTEEO.class)
            .item("minecartCDBDMTEEO", "CD_Bdteeo")
            .liveries("Red", "LightBlue", "Blue")
            .mass(1).coupling(3.1).rider(-0.5, 0.15)),
    PASSENGER_CDA149(passenger("passengerCDA149", "Passenger CD A149", Ctyrk4EntityPassengerCDA149.class)
            .item("minecartCDA149", "CD_A149")
            .liveries("Blue", "Lime")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    PASSENGER_CDB249(passenger("passengerCDB249", "Passenger CD B249", Ctyrk4EntityPassengerCDB249.class)
            .item("minecartCDB249", "CD_B249")
            .liveries("Blue", "Green", "Lime")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    PASSENGER_CDBDS(passenger("passengerCDBDS", "Passenger CD BDs", Ctyrk4EntityPassengerCDBDS.class)
            .item("minecartCDBDS", "CD_BDs")
            .liveries("Blue", "Najbrt2")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    PASSENGER_CDDS(passenger("passengerCDDS", "Passenger CD Ds", Ctyrk4EntityFreightCDDS.class)
            .item("minecartCDDS", "CD_Ds")
            .liveries("Blue")
            .mass(1).cargo(36).coupling(3.955)),
    PASSENGER_CDWRMZ(passenger("passengerCDWRMZ", "Passenger CD WRMz", Ctyrk4EntityPassengerCDWRMZ.class)
            .item("minecartCDWRMZ", "CD_WRMz")
            .liveries("Blue", "Red")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    PROPAGANDA_CZECH(decorative("propagandaCzech", "Propaganda Czech", Ctyrk4EntityPropagandaCzech.class)
            .item("minecartPropagandaCzech", "Propag_Czech")
            .liveries("Flag", "Znojmo")
            .mass(0.1).coupling(3.7)),
    PASSENGER_CDBDTN(passenger("passengerCDBDTN", "CD Bdtn", Ctyrk4EntityPassengerCDBDTN.class)
            .item("minecartCDBDTN", "CD_Bdtn")
            .liveries("Blue", "Brown", "Red")
            .mass(3).coupling(3.5).rider(0, -0.1)),
    PROPAGANDA_CTYRK4(decorative("propagandaCtyrk4", "Propaganda Ctyrk4", Ctyrk4EntityPropaganda.class)
            .item("minecartPropagandaCtyrk4", "Propag_Ctyrk4")
            .liveries("White")
            .mass(0.1).coupling(3.7)),
    TENDER_CSD387(tender("tenderCSD387", "CSD 387 Tender", Ctyrk4EntityTenderCSD387.class)
            .item("minecartCSD387Tender", "CSD387Tender")
            .liveries("Black", "Green")
            .mass(0.5).tank(14000).coupling(2)),
    LOCO_CD742(diesel("locoDieselGP40", "Loco Diesel CD742", Ctyrk4EntityLocoDieselCD742.class)
            .item("minecartCD742", "CD_742")
            .liveries("Yellow", "White", "Blue", "Orange", "LightBlue", "Green", "Lime", "Red", "AWT_Yellow", "AWT_Orange")
            .power(1200).maxSpeed(91).accel(0.8).brake(0.966)
            .fuelUse(50).heating(250).tank(10000)
            .bogie(-2.5).coupling(0.6).rider(0.4, -0.25, -0.45).seats(at(0.4, -0.3, 0.45))),
    LOCO_CD751(diesel("locoDieselCD751", "Loco Diesel CD 751", Ctyrk4EntityLocoDieselCD751.class)
            .item("minecartCD751", "CD_751")
            .liveries("Red-CD", "Red-Cargo", "Blue-CD", "Blue-Cargo", "Grey", "KZC", "Yellow-CD", "Yellow-Cargo", "Green", "Pruhy", "ZSSK", "Army")
            .power(1985).maxSpeed(101).accel(0.8).brake(0.97)
            .fuelUse(40).heating(100).tank(12000)
            .bogie(-4.2).coupling(0.6).rider(4.3, 0.1, -0.3).seats(at(0, 0.1, 0.3))),
    LOCO_CD754(diesel("locoDieselCD754", "Loco Diesel CD 754", Ctyrk4EntityLocoDieselCD754.class)
            .item("minecartCD754", "CD_754")
            .liveries("Red", "Cyan", "Orange", "Green", "Yellow", "Jozko", "Lime", "Grey", "LightBlue", "CD-Cargo2", "Blue", "Bleskovka", "AWT", "Blue2")
            .power(1985).maxSpeed(101).accel(0.8).brake(0.97)
            .fuelUse(40).heating(100).tank(12000)
            .bogie(-4.2).coupling(0.6).rider(4.1, 0.1, -0.25).seats(at(0, 0.1, 0.25))),
    LOCO_CD720(diesel("locoDieselCD720", "Loco Diesel CD 720", Ctyrk4EntityLocoDieselCD720.class)
            .item("minecartCD720", "CD_720")
            .liveries("Red", "Green", "Blue")
            .power(750).maxSpeed(61).accel(0.8).brake(0.97)
            .fuelUse(40).heating(100).tank(12000)
            .bogie(-2.2).coupling(1.1).rider(-0.35, 0.05, -0.5).seats(at(-0.35, 0.05, 0.5))),
    LOCO_CD151(electric("locoElectricCD151", "Loco Electric CD151", Ctyrk4EntityLocoElectricCD151.class)
            .item("minecartLocoCD151", "CD_151")
            .liveries("Blue", "Yellow", "Red", "Green", "Cyan", "Brown", "Orange", "Purple", "White", "Magenta", "LightBlue")
            .power(5438).maxSpeed(161).accel(0.7).brake(0.965)
            .fuelUse(10).heating(170).tank(6850)
            .bogie(-4).coupling(0.475).rider(3.75, 0.3).seats(at(0, 0.3, 0.25))),
    LOCO_ARR845(diesel("ARR845", "Arriva 845", Ctyrk4EntityLocoDieselARR845.class)
            .item("minecartARR845", "ARR845")
            .liveries("Cyan", "LightBlue", "BR628.2", "PID")
            .power(286).maxSpeed(121).accel(0.85).brake(0.7)
            .fuelUse(10).heating(100).tank(15000)
            .bogie(-4.5).coupling(0.8).rider(4.95, -0.25, 0.3).railcar().seats(at(0.25, -0.25, 0.3), at(0.25, -0.25, -0.3), at(1.25, -0.25, 0.3), at(1.25, -0.25, -0.3),
                    at(2.25, -0.25, 0.3), at(2.25, -0.25, -0.3), at(3.25, -0.25, 0.3), at(3.25, -0.25, -0.3),
                    at(4.25, -0.25, 0.3), at(4.25, -0.25, -0.3), at(4.9, -0.05, -0.3))),
    LOCO_ZSSK350(electric("locoElectricZSSK350", "Loco Electric ZSSK 350", Ctyrk4EntityLocoElectricZSSK350.class)
            .item("minecartLocoZSSK350", "ZSSK_350")
            .liveries("Red", "Blue", "Brown")
            .power(5438).maxSpeed(161).accel(0.7).brake(0.965)
            .fuelUse(10).heating(170).tank(6850)
            .bogie(-4).coupling(0.475).rider(3.75, 0.25, -0.25).seats(at(0.2, 0.25, 0.25))),
    LOCO_ZSSK361(electric("locoElectricZSSK361", "Loco Electric ZSSK361", Ctyrk4EntityLocoElectricZSSK361.class)
            .item("minecartZSSK361", "ZSSK_361")
            .liveries("Red", "Blue")
            .power(4446).maxSpeed(161).accel(0.7).brake(0.965)
            .fuelUse(10).heating(170).tank(6850)
            .bogie(-4.25).coupling(0.475).rider(3.85, 0.25, -0.25).seats(at(0.3, 0.25, 0.25))),
    LOCO_ZSSK362(electric("locoElectricZSSK362", "Loco Electric ZSSK362", Ctyrk4EntityLocoElectricZSSK362.class)
            .item("minecartZSSK362", "ZSSK_362")
            .liveries("ZSSK")
            .power(4446).maxSpeed(141).accel(0.7).brake(0.965)
            .fuelUse(10).heating(170).tank(6850)
            .bogie(-4.25).coupling(0.475).rider(4.05, 0.1, -0.3).seats(at(0, 0.1, 0.3))),
    LOCO_ZSSK363(electric("locoElectricZSSK363", "Loco Electric ZSSK363", Ctyrk4EntityLocoElectricZSSK363.class)
            .item("minecartZSSK363", "ZSSK_363")
            .liveries("Blue")
            .power(4446).maxSpeed(121).accel(0.7).brake(0.965)
            .fuelUse(10).heating(170).tank(6850)
            .bogie(-4.25).coupling(0.475).rider(4, 0.25, -0.25).seats(at(0.35, 0.25, 0.25))),
    LOCO_CD363(electric("locoElectricCD363", "Loco Electric CD363", Ctyrk4EntityLocoElectricCD363.class)
            .item("minecartLocoCD363", "CD_363")
            .liveries("Blue", "Red", "LightBlue", "362", "tpanterka", "Cargo", "RunCzech")
            .power(4446).maxSpeed(121).accel(0.7).brake(0.965)
            .fuelUse(10).heating(170).tank(6850)
            .bogie(-4.25).coupling(0.475).rider(4.2, 0.1, -0.3).seats(at(0, 0.1, 0.3))),
    LOCO_CD230(electric("locoElectricCD230", "Loco Electric CD230", Ctyrk4EntityLocoElectricCD230.class)
            .item("minecartLocoCD230", "CD_230")
            .liveries("Red", "Blue", "Blue2")
            .power(4446).maxSpeed(121).accel(0.7).brake(0.965)
            .fuelUse(10).heating(170).tank(6850)
            .bogie(-5.25).coupling(0.475).rider(4.8, 0, -0.3)),
    LOCO_CD242(electric("locoCD242", "Loco Electric CD 242", Ctyrk4EntityLocoElectricCD242.class)
            .item("locoCD242", "CD_242")
            .liveries("Blue", "Grey", "Brown", "Green", "Red", "LightBlue")
            .power(4188).maxSpeed(121).accel(0.66).brake(0.96)
            .fuelUse(8).heating(170).tank(8000)
            .bogie(-3.8).coupling(1).rider(3.85, 0.1, -0.2).seats(at(-0.15, 0.1, 0.2))),
    LOCO_CD100(electric("locoCD100", "Loco Electric CD 100", Ctyrk4EntityLocoElectricCD100.class)
            .item("locoCD100", "CD_100")
            .liveries("Green")
            .power(4188).maxSpeed(51).accel(0.66).brake(0.96)
            .fuelUse(8).heating(170).tank(8000)
            .bogie(-3.8).coupling(1).rider(3.9, 0.1, -0.25).seats(at(-0.2, 0.1, 0.25))),
    LOCO_CD140(electric("locoCD140", "Loco Electric CD 140", Ctyrk4EntityLocoElectricCD140.class)
            .item("locoCD140", "CD_140")
            .liveries("Green", "Blue", "LightBlue")
            .power(4188).maxSpeed(121).accel(0.66).brake(0.96)
            .fuelUse(8).heating(170).tank(8000)
            .bogie(-3.8).coupling(1).rider(3.9, 0.1, -0.25).seats(at(-0.2, 0.1, 0.3))),
    LOCO_CD111(electric("locoCD111", "Loco Electric CD 111", Ctyrk4EntityLocoElectricCD111.class)
            .item("locoCD111", "CD_111")
            .liveries("Blue", "Orange", "Orange2", "Green", "Green2", "Red", "Yellow", "Najbrt", "Najbrt2", "Najbrt3", "CargoRed", "Army")
            .power(1186).maxSpeed(81).accel(0.66).brake(0.96)
            .fuelUse(8).heating(170).tank(8000)
            .bogie(-2.35).coupling(1).rider(1.4, 0, -0.2)),
    //LOCO_CD714(diesel("CD714", "CD 714", Ctyrk4EntityLocoDieselCD714.class)
    //        .item("minecartCD714", "CD_714")
    //        .liveries("Red")
    //        .power(816).maxSpeed(81).accel(0.87).brake(0.93)
    //        .fuelUse(45).heating(200).tank(16000)
    //        .bogie(2.5).coupling(1.2).rider(1.5, 0.3)),
    LOCO_RE420(electric("locoRE420", "Loco Electric RE 420", Ctyrk4EntityLocoElectricRE420.class)
            .item("minecartRE420", "RE_420")
            .liveries("Red")
            .power(6390).maxSpeed(141).accel(0.66).brake(0.96)
            .fuelUse(8).heating(170).tank(8000)
            .bogie(-3.8).coupling(1).rider(3.85, 0.1, -0.25).seats(at(-0.15, 0.1, 0.25))),
    LOCO_ZSSK131(electric("locoZSSK131", "Loco Electric ZSSK 131", Ctyrk4EntityLocoElectricZSSK131.class)
            .item("minecartZSSK131", "ZSSK_131")
            .liveries("Green")
            .power(3046).maxSpeed(101).accel(1.1).brake(0.956)
            .fuelUse(8).heating(400)
            .bogie(-2.3).coupling(0.6).rider(2.2, 0.1, -0.3)),
    LOCO_ZSSKC131(electric("locoZSSKC131", "Loco Electric ZSSKC 131", Ctyrk4EntityLocoElectricZSSKC131.class)
            .item("minecartZSSKC131", "ZSSK_131")
            .liveries("Green")
            .power(3046).maxSpeed(101).accel(1.1).brake(0.956)
            .fuelUse(8).heating(400)
            .bogie(-3.95).coupling(0.6).rider(4.05, -0.15, -0.3)),
    LOCO_CSD387(steam("locoSteamCSD387", "CSD 387", Ctyrk4EntityLocoSteamCSD387.class)
            .item("minecartCSD387", "CSD387")
            .liveries("Black", "Green")
            .power(2102).maxSpeed(111).accel(0.7).brake(0.97)
            .fuelUse(60).waterUse(180).heating(160).tank(10000)
            .bogie(-5.66).coupling(0.5).rider(0.15, 0.31, -0.5).seats(at(0.15, 0.31, 0.5))),
    LOCO_U57(steam("locoSteamU57", "Loco U57", Ctyrk4EntityLocoSteamU57.class)
            .item("minecartLocoSteamU57", "LocoU57Icon")
            .power(800).maxSpeed(31).accel(1).brake(0.968)
            .fuelUse(60).waterUse(160).heating(150).tank(5000)
            .bogie(-1.5).coupling(0.39).rider(-0.3, 0.3, -0.4).seats(at(-0.3, 0.3, 0.4))),
    TENDER_U57(tender("tenderU57", "Tender U57", Ctyrk4EntityTenderU57.class)
            .item("minecartTenderU57", "TenderU57Icon")
            .mass(0.5).tank(10000).coupling(1.85)),
    LOCO_M1(electric("locoElectricM1Motor", "Loco Electric M1 Motor", Ctyrk4EntityLocoElectricM1.class)
            .item("minecartM1Loco", "M1Loco")
            .liveries("Red")
            .power(770).maxSpeed(91).accel(1.4).brake(0.98)
            .fuelUse(3).heating(230)
            .bogie(-3.1).coupling(0.7).rider(3.9, -0.2, 0.1).railcar()),
    PASSENGER_M1(passenger("passengerM1Coach", "Passenger M1 Coach", Ctyrk4EntityPassengerM1Coach.class)
            .item("minecartM1Coach", "M1Coach")
            .liveries("Red")
            .mass(1).coupling(2.25).rider(0, 0)),
    CABOOSE_M1(passenger("cabooseM1Tail", "Passenger M1 Tail", Ctyrk4EntityCabooseM1Tail.class)
            .item("minecartM1Tail", "M1Tail")
            .liveries("Red")
            .mass(1).coupling(2.6).rider(0, 0)),
    LOCO_CD471(electric("CD471Motor", "Loco Electric CD471 Motor", Ctyrk4EntityLocoElectricCD471Motor.class)
            .item("minecartLocoCD471Motor", "CD_471")
            .liveries("White", "Blue", "Grey")
            .power(2719).maxSpeed(141).accel(1.4).brake(0.98)
            .fuelUse(3).heating(230)
            .bogie(-4).coupling(0.7).rider(4, -0.1, -0.05).railcar()),
    LOCO_CD971(electric("CD971Motor", "Loco Electric CD971 Motor", Ctyrk4EntityLocoElectricCD471Tail.class)
            .item("minecartCabooseCD471Tail", "CD_971")
            .liveries("White", "Blue", "Grey")
            .power(2719).maxSpeed(141).accel(1.4).brake(0.98)
            .fuelUse(3).heating(230)
            .bogie(-4).coupling(0.7).rider(4.2, 0).railcar()),
    PASSENGER_CD471(passenger("passengerCD471Coach", "Passenger CD471 Coach", Ctyrk4EntityPassengerCD471Coach.class)
            .item("minecartPassengerCD471Coach", "CD_071")
            .liveries("White", "Blue", "Grey")
            .mass(2).coupling(2.5).rider(0, 0.3)),
    LOCO_CD470(electric("locoElectricCD470Motor", "Loco Electric CD470 Motor", Ctyrk4EntityLocoElectricCD470Motor.class)
            .item("minecartLocoCD470Motor", "CD_470")
            .liveries("Red", "Blue")
            .power(2654).maxSpeed(121).accel(1.4).brake(0.98)
            .fuelUse(3).heating(230)
            .bogie(-3.6).coupling(0.7).rider(4.2, -0.1, -0.05).railcar()),
    PASSENGER_CD470(passenger("passengerCD470Coach", "Passenger CD470 Coach", Ctyrk4EntityPassengerCD470Coach.class)
            .item("minecartPassengerCD470Coach", "CD_070")
            .liveries("Red", "Blue")
            .mass(2).coupling(2.5).rider(0, 0.3)),
    LOCO_CD451(electric("locoCD451", "CD 451", Ctyrk4EntityLocoElectricCD451Motor.class)
            .item("minecartCD451", "CD_451")
            .power(1795).maxSpeed(101).accel(1.5).brake(0.98)
            .fuelUse(3).heating(200)
            .bogie(-3.6).coupling(0.7).rider(3.35, -0.2).railcar()),
    PASSENGER_CD451(passenger("passengerCD451Coach", "CD 451 Coach", Ctyrk4EntityPassengerCD451Coach.class)
            .item("minecartCD451Coach", "CD_051")
            .mass(2).coupling(2.5).rider(0, 0.3)),
    LOCO_CD812(diesel("locoCD812", "CD812 Driving Motor", Ctyrk4EntityLocoDieselCD812.class)
            .item("minecartCD812", "CD_812")
            .power(329).maxSpeed(81).accel(0.8).brake(0.97)
            .fuelUse(60).heating(200).tank(6000)
            .bogie(-2.4).coupling(1.3).rider(3.05, -0.1, 0).railcar()),
    LOCO_CD854(diesel("locoCD854", "CD854 Driving Motor", Ctyrk4EntityLocoDieselCD854.class)
            .item("minecartCD854", "CD_854")
            .liveries("Red", "Orange", "Orange2", "Blue")
            .power(810).maxSpeed(121).accel(0.8).brake(0.97)
            .fuelUse(60).heating(200).tank(6000)
            .bogie(-6.2).coupling(1.3).rider(6.35, -0.15, -0.2).railcar()),
    //LOCO_CD842(diesel("locoCD842", "CD842 Driving Motor", Ctyrk4EntityLocoDieselCD842.class)
    //        .item("minecartCD842", "CD_842")
    //        .liveries("Red")
    //        .power(810).maxSpeed(121).accel(0.8).brake(0.97)
    //        .fuelUse(60).heating(200).tank(6000)
    //        .bogie(-6.2).coupling(1.3).rider(6.4, -0.1).railcar()),
    LOCO_CD460(electric("locoCD460", "Loco 460", Ctyrk4EntityLocoElectricCD460.class)
            .item("minecartCD460", "CD_460")
            .liveries("Purple", "Green")
            .power(2719).maxSpeed(111).accel(1.4).brake(0.98)
            .fuelUse(35).heating(230)
            .bogie(-3.6).coupling(0.95).rider(4.1, -0.15, 0.35).railcar()),
    PASSENGER_CD460(passenger("passengerCD460", "Passenger 060", Ctyrk4EntityPassengerCD460Coach.class)
            .item("minecartCD060", "CD_060")
            .liveries("Red", "Lime")
            .mass(2).coupling(2.7).rider(0, 0)),
    LOCO_8171M(electric("loco8171M", "Loco 8171M Front", Ctyrk4EntityLocoElectric8171MLoco.class)
            .item("minecart8171Loco", "8171M-Loco")
            .liveries("White", "Red")
            .power(6500).maxSpeed(81).accel(1.4).brake(0.98)
            .fuelUse(35).heating(230)
            .bogie(-3.6).coupling(0.95).rider(4.1, -0.15, 0.4).railcar()),
    PASSENGER_8171M_MID(passenger("passenger8171Mid", "Passenger 8171M Mid", Ctyrk4EntityPassenger8171MMid.class)
            .item("minecart8171M_Middle", "8171M_Middle")
            .liveries("White", "Red")
            .mass(2).coupling(2.7).rider(0, 0)),
    PASSENGER_8171M_REAR(passenger("passenger8171Rear", "Passenger 8171M Rear", Ctyrk4EntityPassenger8171Tail.class)
            .item("minecart8171MTail", "8171M_Tail")
            .liveries("White", "Red")
            .mass(2).coupling(2.7).rider(0, 0)),
    LOCO_CD383(electric("CD383", "CD383", Ctyrk4EntityLocoElectricCD383.class)
            .item("minecartCD383", "CD_383")
            .liveries("Red", "Orange", "UniPetrol", "White", "Yellow", "Magenta", "Metrans", "PKPCargo", "PKPCargo_Red", "LightBlue", "Blue", "OBB", "Grey", "Cargo Modra", "Cargo Dual", "MRCE", "RunCzech", "BilyCD", "Cargo Red")
            .power(7885).maxSpeed(201).accel(0.9).brake(0.79)
            .fuelUse(10)
            .bogie(-3.7).coupling(1.2).rider(3.9, -0.05, 0.25).seats(at(-0.3, -0.05, -0.25))),
    LOCO_ZSSK383(electric("ZSSK383", "ZSSK383", Ctyrk4EntityLocoElectricZSSK383.class)
            .item("minecartZSSK383", "ZSSK_383")
            .liveries("Red", "Blue", "Purple")
            .power(7885).maxSpeed(201).accel(0.9).brake(0.79)
            .fuelUse(10)
            .bogie(-3.7).coupling(1.2).rider(3.9, -0.05, 0.25).seats(at(-0.25, -0.05, -0.25))),
    LOCO_CD814(diesel("locoCD814", "CD814 Driving Motor", Ctyrk4EntityLocoDieselCD814.class)
            .item("minecartCD814", "CD814")
            .liveries("Blue", "Yellow", "Pink", "Orange", "Najbrt", "PID")
            .power(329).maxSpeed(81).accel(0.8).brake(0.97)
            .fuelUse(10).heating(200).tank(6000)
            .bogie(-2).coupling(1.3).rider(2.65, -0.3).railcar()),
    LOCO_CD914(diesel("locoCD914", "CD914 Driving Motor", Ctyrk4EntityLocoDieselCD914.class)
            .item("minecartCD914", "CD914")
            .liveries("Blue", "Yellow", "Pink", "Orange", "Najbrt", "PID")
            .power(329).maxSpeed(81).accel(0.8).brake(0.97)
            .fuelUse(10).heating(200).tank(6000)
            .bogie(-2).coupling(1.3).rider(2.65, -0.1, 0).railcar()),
    PASSENGER_CD014(passenger("passengerCD014", "CD014 Trailer", Ctyrk4EntityPassengerCD014.class)
            .item("minecartCD014", "CD014")
            .liveries("Blue", "Yellow", "Pink")
            .mass(1).coupling(2.15).rider(0, -0.3)),
    LOCO_CD810(diesel("locoCD810", "CD810 Driving Motor", Ctyrk4EntityLocoDieselCD810.class)
            .item("minecartCD810", "CD810")
            .liveries("Blue", "Red", "Red2", "Yellow", "ODS", "Green", "Pink", "White", "Orange", "Grey", "Magenta", "LightGrey", "LightBlue", "Lime")
            .power(210).maxSpeed(81).accel(0.8).brake(0.97)
            .fuelUse(60).heating(200).tank(6000)
            .bogie(-2).coupling(1.3).rider(2.6, -0.3, -0.3).railcar()),
    PASSENGER_CD010(passenger("passengerCD010", "CD010 Trailer", Ctyrk4EntityPassengerCD010.class)
            .item("minecartCD010", "CD010")
            .liveries("Blue", "Red", "Yellow", "ODS", "Green", "Pink", "White", "Grey", "Orange")
            .mass(1).coupling(2.15).rider(0, -0.3)),
    LOCO_CD704(diesel("CD704", "CD704", Ctyrk4EntityLocoDieselCD704.class)
            .item("minecartCD704", "CD_704")
            .liveries("Red", "Blue", "Yellow")
            .power(340).maxSpeed(61).accel(0.87).brake(0.93)
            .fuelUse(45).heating(200).tank(16000)
            .bogie(-1.15).coupling(1.2).rider(0.15, 0, -0.4).seats(at(0.15, 0, 0.4))),
    //LOCO_CD708(diesel("CD708", "CD708", Ctyrk4EntityLocoDieselCD708.class)
    //        .item("minecartCD708", "CD_708")
    //        .liveries("Red", "RedCDC")
    //        .power(340).maxSpeed(61).accel(0.87).brake(0.93)
    //        .fuelUse(45).heating(200).tank(16000)
    //        .bogie(-1.15).coupling(1.2).rider(0.15, 0)),
    PASSENGER_CDBBDGMEE236(passenger("passengerCDBBDGMEE236", "CDBBDGMEE 236", Ctyrk4EntityPassengerCDBBDGMEE236.class)
            .item("minecartCDBBDGMEE236", "CD_Bbdgmee236")
            .liveries("Blue")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    PASSENGER_MVZSV2(work("passengerMVZSV2", "SZDC MVZSv2", Ctyrk4EntityPassengerMVZSV2.class)
            .item("minecartPassengerMVZSV2", "MVZSV2")
            .liveries("Yellow")
            .mass(1.5).coupling(3.87).rider(-0.1, 0)),
    FREIGHT_CDEAS11(freight("CDEAS11", "CD EAs 11", Ctyrk4EntityFreightCDEAS11.class)
            .item("minecartCDEAS11", "CD_EAS11")
            .liveries("Brown")
            .mass(3.5).cargo(36).coupling(1.56)),
    PASSENGER_CDAB349(passenger("passengerCDAB349", "CD AB349", Ctyrk4EntityPassengerCDAB349.class)
            .item("minecartCDAB349", "CD_AB")
            .liveries("Blue")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    PASSENGER_ZSSK012(passenger("passengerZSSK012", "ZSSK 012", Ctyrk4EntityPassengerZSSK012.class)
            .item("minecartZSSK012", "ZSSK_012")
            .liveries("Red")
            .mass(1).coupling(2.15).rider(0, -0.3)),
    LOCO_CD650(electric("CD650", "CD 650", Ctyrk4EntityLocoElectricCD650Loco.class)
            .item("minecartCD650", "CD_650")
            .liveries("Najbrt", "Red")
            .power(1849).maxSpeed(161).accel(0.9).brake(0.9)
            .fuelUse(10)
            .bogie(-4.5).coupling(0.75).rider(4.65, -0.1).railcar()),
    LOCO_CD651(electric("CD651", "CD 651", Ctyrk4EntityLocoElectricCD651Loco.class)
            .item("minecartCD651", "CD_652")
            .liveries("Najbrt", "Red")
            .power(1849).maxSpeed(161).accel(0.9).brake(0.9)
            .fuelUse(10)
            .bogie(-4.7).coupling(0.75).rider(4.85, -0.1).railcar()),
    PASSENGER_CD652(passenger("CD652", "CD 652", Ctyrk4EntityPassengerCD652.class)
            .item("minecartCD652", "CD_651")
            .liveries("Najbrt", "Red")
            .mass(1.5).coupling(3.3).rider(0, 0)),
    LOCO_ZSSK812(diesel("locoZSSK812", "ZSSK812 Driving Motor", Ctyrk4EntityLocoDieselZSSK812.class)
            .item("minecartZSSK812", "ZSSK_812")
            .liveries("Red")
            .power(349).maxSpeed(81).accel(0.8).brake(0.97)
            .fuelUse(60).heating(200).tank(6000)
            .bogie(-2).coupling(1.3).rider(2.6, -0.3, -0.3).railcar()),
    LOCO_CDBFHPVEE295(electric("CDBFHPVEE295", "CDBFHPVEE295", Ctyrk4EntityElectricCDBFHPVEE295.class)
            .item("minecartCDBFHPVEE295", "CD_Bfhpvee295")
            .liveries("Blue")
            .power(4446).maxSpeed(141).accel(0.7).brake(0.7)
            .fuelUse(60).heating(100).tank(1000)
            .bogie(-4.25).coupling(0.9).rider(4.8, -0.15).railcar()),
    PASSENGER_CDBDMTEE(passenger("CDBDMTEE", "CDBDMTEE", Ctyrk4EntityPassengerCDBDMTEE.class)
            .item("minecartCDBDMTEE", "CD_Bdmtee")
            .liveries("Blue", "Green")
            .mass(3).coupling(2.63).rider(0, -0.1)),
    LOCO_CD680(electric("locoElectricCD680", "CD680 Loco", Ctyrk4EntityLocoElectricCD680.class)
            .item("minecartCD680Loco", "CD_681")
            .liveries("Blue", "White")
            .power(6840).maxSpeed(230).accel(0.7).brake(0.8)
            .fuelUse(60).heating(100).tank(1000)
            .bogie(-5.1).coupling(0.85).rider(5.01, -0.24, 0.2).railcar().seats(at(0.05, -0.24, 0.3), at(0.05, -0.24, -0.3), at(1.05, -0.24, 0.3), at(1.05, -0.24, -0.3),
                    at(2.05, -0.24, 0.3), at(2.05, -0.24, -0.3), at(3.05, -0.24, 0.3), at(3.05, -0.24, -0.3),
                    at(4.05, -0.24, 0.3), at(4.05, -0.24, -0.3), at(4.85, -0.24, -0.3))),
    PASSENGER_CD680(passenger("passengerCD680Coach", "CD680 Coach", Ctyrk4EntityPassengerCD680Coach.class)
            .item("minecartCD680Coach", "CD_081")
            .liveries("Blue", "White")
            .mass(4).coupling(3.18).rider(0, -0.2)),
    CABOOSE_CD680(passenger("cabooseCD680Tail", "CD680 Tail", Ctyrk4EntityPassengerCD680Tail.class)
            .item("minecartCD680Tail", "CD_684")
            .liveries("Blue", "White")
            .mass(4).coupling(3.18).rider(0, -0.2)),
    LOCO_CD715(diesel("CD715", "CD 715", Ctyrk4EntityLocoDieselCD715.class)
            .item("minecartCD715", "CD_715")
            .power(1058).maxSpeed(60).accel(0.66).brake(0.96)
            .fuelUse(60).heating(170).tank(8000)
            .bogie(-1.5).coupling(1.3).rider(0.5, 0.45, -0.4).seats(at(0.5, 0.45, 0.4))),
    FREIGHT_CDZAS30(tank("CDZAS30", "Zas 30", Ctyrk4EntityCDZAS30.class)
            .item("minecartCDZAS30", "CD_Zas30")
            .liveries("Blue", "White")
            .mass(6).tank(50000).coupling(1.84)),
    FREIGHT_CDNP(freight("CDNP", "CD NP", Ctyrk4EntityCDNP.class)
            .item("minecartCDNP", "CD_NP")
            .liveries("Brown")
            .mass(5).cargo(36).coupling(1.84)),
    FREIGHT_CDKNS(freight("CDKNS", "CD KNS", Ctyrk4EntityCDKNS.class)
            .item("minecartCDKNS", "CD_KNS")
            .liveries("Red")
            .mass(4).cargo(45).coupling(1.84)),
    PASSENGER_NPPLEKS(passenger("NPP LEKS", "NPP LEKS", Ctyrk4EntityNPPLEKS.class)
            .item("minecartNPPLEKS", "CD_NP")
            .liveries("Brown")
            .tooltip("Can Carry Cars and Mobs")
            .mass(4).coupling(1.84)),
    FREIGHT_CDES11(freight("CDES11", "CD ES11", Ctyrk4EntityCDES11.class)
            .item("minecartCDES11", "CD_ES11")
            .liveries("Brown")
            .mass(3.5).cargo(45).coupling(1.84)),
    LOCO_CSD464(steam("CSD464", "Loco Steam CSD 387", Ctyrk4EntityCSD464.class)
            .item("minecartCSD464", "CSD_464")
            .liveries("Red")
            .power(1030).maxSpeed(97).accel(0.35).brake(0.975)
            .fuelUse(80).waterUse(100).heating(200).tank(16000)
            .bogie(-3).coupling(0.9).rider(0.5, 0.15, -0.55).seats(at(0.5, 0.15, 0.55))),
    LOCO_T4(electric("T4", "T4", Ctyrk4EntityElectricT4.class)
            .item("minecartT4", "T4")
            .liveries("Red", "Orange")
            .power(200).maxSpeed(70).accel(0.7).brake(0.8)
            .fuelUse(20).heating(100).tank(1000)
            .bogie(-2).coupling(1.3).rider(3.4, -0.1).railcar()),
    LOCO_CD954(diesel("locoCD954", "CD954 Driving Motor", Ctyrk4EntityLocoDieselCD954.class)
            .item("minecartCD954", "CD_954")
            .liveries("Red", "Najbrt")
            .power(810).maxSpeed(121).accel(0.8).brake(0.97)
            .fuelUse(60).heating(200).tank(6000)
            .bogie(-5.2).coupling(1.3).rider(5.8, -0.1).railcar()),
    LOCO_A16(steam("ClassA16", "A16", Ctyrk4EntityLocoSteamA16.class)
            .item("minecartA16Loco", "A16")
            .liveries("Black", "Brown", "Cyan", "Green", "Grey", "LightBlue", "Lime", "Magenta", "Pink", "Red", "White", "Skin16", "Skin17", "Skin18")
            .power(5000).maxSpeed(146).accel(0.7).brake(0.97)
            .fuelUse(60).waterUse(180).heating(160).tank(16000)
            .bogie(-8).coupling(0.5).rider(-0.8, 0.36)),
    TENDER_A16(tender("ClassA16tender", "A16 tender", Ctyrk4EntityTenderA16.class)
            .item("minecartA16Tender", "A16Tender")
            .liveries("Black")
            .mass(0.5).tank(25000).coupling(3.7)),
    FREIGHT_FLBOX(freight("FlBox", "FreeLance Box Cart", Ctyrk4EntityFreightFLBox.class)
            .item("minecartFLBox", "FlBox")
            .liveries("Brown")
            .mass(3.5).cargo(36).coupling(4)),
    LOCO_TITAN(steam("ClassTitan", "Titan", Ctyrk4EntityLocoSteamTitan.class)
            .item("minecartTitanLoco", "Class_Titan")
            .liveries("Black", "Grey", "LightGrey", "Red", "White", "White", "Yellow")
            .power(4200).maxSpeed(178).accel(0.7).brake(0.97)
            .fuelUse(60).waterUse(180).heating(160).tank(25000)
            .bogie(-6).coupling(0.5).rider(0, 0)),
    TENDER_TITAN(tender("ClassTitanTender", "Titan Tender", Ctyrk4EntityTenderTitan.class)
            .item("minecartTitanTender", "Titan_Tender")
            .liveries("Black")
            .mass(0.5).tank(30000).coupling(3.4)),
    LOCO_SF482(steam("SF482", "SF 4-8-2", Ctyrk4EntityLocoSteamSF482.class)
            .item("minecartSF482", "SF482")
            .liveries("Black", "Grey", "LightGrey")
            .power(2600).maxSpeed(161).accel(0.7).brake(0.97)
            .fuelUse(60).waterUse(180).heating(160).tank(20000)
            .bogie(-5.6).coupling(0.5).rider(0, 0)),
    TENDER_SF_LARGE(tender("SFLargeTender", "SF Large Tender", Ctyrk4EntityTenderSFLarge.class)
            .item("minecartSFTenderLarge", "SFTenderLarge")
            .liveries("Black", "Red")
            .mass(0.5).tank(30000).coupling(2.5)),
    LOCO_SDHIGH(diesel("SDHigh", "Early SD High Hood", Ctyrk4EntityLocoDieselSDHigh.class)
            .item("minecartSDHigh", "SDHigh")
            .liveries("Yellow", "Grey", "Southfield", "Union Pacific 448 1", "Union Pacific 448 2")
            .power(2400).maxSpeed(106).accel(0.8).brake(0.966)
            .fuelUse(50).heating(250).tank(10000)
            .bogie(-3.4).coupling(0.6).rider(2.5, 0.15)),
    LOCO_SDLOW(diesel("SDLOW", "Early SD LOW Hood", Ctyrk4EntityLocoDieselSDLow.class)
            .item("minecartSDLow", "SDLow")
            .liveries("Yellow", "Yellow2", "Yellow3", "Grey", "Guilford", "Santa Fe 1", "Santa Fe 2", "Santa Fe 3", "Santa Fe 4")
            .power(2400).maxSpeed(106).accel(0.8).brake(0.966)
            .fuelUse(50).heating(250).tank(10000)
            .bogie(-3.4).coupling(0.6).rider(2.5, 0.15)),
    LOCO_SDBUNIT(diesel("SDBUnit", "Early SD B-Unit", Ctyrk4EntityLocoDieselSDBUnit.class)
            .item("minecartSDBUnit", "SDBUnit")
            .liveries("Default", "Southfield")
            .power(2400).maxSpeed(106).accel(0.8).brake(0.966)
            .fuelUse(50).heating(250).tank(10000)
            .bogie(-3.4).coupling(0.6).rider(1.5, 0.1)),
    LOCO_SD(diesel("SD", "Early SD", Ctyrk4EntityLocoDieselSD.class)
            .item("minecartSD", "SD")
            .liveries("Default", "Canadian National", "Illinois Central 1", "Illinois Central 2", "Southfield 1", "Southfield 2")
            .power(3800).maxSpeed(114).accel(0.8).brake(0.966)
            .fuelUse(50).heating(250).tank(10000)
            .bogie(-4.9).coupling(0.6).rider(4.2, 0.15)),
    PASSENGER_CSDAA(passenger("passengerCSDAA", "Passenger CSD Aa", Ctyrk4EntityPassengerCSDAA.class)
            .item("minecartCSDAa", "CSD_Aa")
            .liveries("Green")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    PASSENGER_CSDABA(passenger("passengerCSDABA", "Passenger CSD ABa", Ctyrk4EntityPassengerCSDABA.class)
            .item("minecartCSDABa", "CSD_ABa")
            .liveries("Green")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    PASSENGER_CSDBA(passenger("passengerCSDBA", "Passenger CSD Ba", Ctyrk4EntityPassengerCSDBA.class)
            .item("minecartCSDBa", "CSD_Ba")
            .liveries("Green")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    PASSENGER_CSDBDA(passenger("passengerCSDBDA", "Passenger CSD Bda", Ctyrk4EntityPassengerCSDBDA.class)
            .item("minecartCSDBda", "CSD_BDa")
            .liveries("Green")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    PASSENGER_CSDWR(passenger("passengerCSDWR", "Passenger CSD WR", Ctyrk4EntityPassengerCSDWR.class)
            .item("minecartCSDWR", "CSD_WR")
            .liveries("Blue")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    LOCO_CD1216(electric("locoCD1216", "Loco CD 1216", Ctyrk4EntityLocoElectricCD1216.class)
            .item("locoCD1216", "CD_1216")
            .liveries("Najbrt", "Alex")
            .power(6400).maxSpeed(231).accel(0.9).brake(0.965)
            .fuelUse(6).heating(170)
            .bogie(-5).coupling(0.7).rider(4.6, 0.1, -0.3).seats(at(0.2, 0.1, 0.3))),
    PASSENGER_CDBMPZ1(passenger("passengerCDBmpz", "Passenger CD Bmpz", Ctyrk4EntityPassengerCDBmpz.class)
            .item("passengerCDBmpz", "CD_Bmpz")
            .liveries("Najbrt")
            .mass(3).coupling(3.05).rider(0, -0.15)),
    //PASSENGER_CDBMZ(passenger("passengerCDBmz", "Passenger CD Bmz", Ctyrk4EntityPassengerCDBmz.class)
    //        .item("passengerCDBmz", "CD_Bmpz")
    //        .liveries("Najbrt")
    //        .mass(3).coupling(3.05).rider(0, -0.15)),
    PASSENGER_CDARBMPZ(passenger("passengerCDARbmpz", "Passenger CD ARbmpz", Ctyrk4EntityPassengerCDARbmpz.class)
            .item("passengerCDARbmpz", "CD_ARbmpz")
            .liveries("Najbrt")
            .mass(3).coupling(3.05).rider(0, -0.15)),
    LOCO_CDAFMPZ(electric("locoCDAfmpz", "Loco CD Afmpz", Ctyrk4EntityLocoElectricCDAfmpz.class)
            .item("locoCDAfmpz", "CD_Afmpz")
            .liveries("Najbrt")
            .power(1438).maxSpeed(230).accel(0.7).brake(0.7)
            .fuelUse(60).heating(100).tank(1000)
            .bogie(-4).coupling(0.9).rider(4.32, -0.1, 0.3).railcar().seats(at(0, -0.15, 0.3), at(0, -0.15, -0.3), at(1, -0.15, 0.3), at(1, -0.15, -0.3),
                    at(2, -0.15, 0.3), at(2, -0.15, -0.3), at(3, -0.15, 0.3), at(3, -0.15, -0.3),
                    at(4, -0.15, 0.3))),
    PASSENGER_OBB(passenger("passengerOBB", "Passenger OBB", Ctyrk4EntityPassengerOBB.class)
            .item("minecartOBB", "OBB")
            .liveries("Red")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    LOCO_CD163(electric("locoElectricCD163", "Loco Electric CD163", Ctyrk4EntityLocoElectricCD163.class)
            .item("minecartLocoCD163", "CD_163")
            .liveries("Green", "E4993")
            .power(4446).maxSpeed(121).accel(0.7).brake(0.965)
            .fuelUse(10).heating(170).tank(6850)
            .bogie(-4.25).coupling(0.475).rider(4, 0.25, -0.25).seats(at(0.2, 0.25, 0.25))),
    LOCO_CD162(electric("locoElectricCD162", "Loco Electric CD162", Ctyrk4EntityLocoElectricCD162.class)
            .item("minecartLocoCD162", "ZSSK_363")
            .liveries("Najbrt")
            .power(4446).maxSpeed(121).accel(0.7).brake(0.965)
            .fuelUse(10).heating(170).tank(6850)
            .bogie(-4.25).coupling(0.475).rider(4.25, 0.1, -0.3).seats(at(0, 0.1, 0.3))),
    LOCO_CD162WTB(electric("locoElectricCD162WTB", "Loco Electric CD162 WTB", Ctyrk4EntityLocoElectricCD162WTB.class)
            .item("minecartLocoCD162WTB", "ZSSK_363")
            .liveries("Najbrt")
            .power(4446).maxSpeed(121).accel(0.7).brake(0.965)
            .fuelUse(10).heating(170).tank(6850)
            .bogie(-4.25).coupling(0.475).rider(4.25, 0.1, -0.3).seats(at(0, 0.1, 0.3))),
    LOCO_CD362(electric("locoElectricCD362", "Loco Electric CD362", Ctyrk4EntityLocoElectricCD362.class)
            .item("minecartLocoCD362", "CD_362")
            .liveries("Najbrt")
            .power(4446).maxSpeed(141).accel(0.7).brake(0.965)
            .fuelUse(10).heating(170).tank(6850)
            .bogie(-4.25).coupling(0.475).rider(4.25, 0.15, -0.35).seats(at(4.25, 0.15, 0.35), at(0, 0.15, 0.35), at(0, 0.15, -0.35))),
    LOCO_CD362WTB(electric("locoElectricCD362WTB", "Loco Electric CD362 WTB", Ctyrk4EntityLocoElectricCD362WTB.class)
            .item("minecartLocoCD362WTB", "CD_362")
            .liveries("Najbrt")
            .power(4446).maxSpeed(141).accel(0.7).brake(0.965)
            .fuelUse(10).heating(170).tank(6850)
            .bogie(-4.25).coupling(0.475).rider(4.25, 0.1, -0.3).seats(at(0, 0.1, 0.3))),
    LOCO_CD263(electric("locoElectricCD263", "Loco Electric CD263", Ctyrk4EntityLocoElectricCD263.class)
            .item("minecartLocoCD263", "CD_263")
            .liveries("Red")
            .power(4446).maxSpeed(121).accel(0.7).brake(0.965)
            .fuelUse(10).heating(170).tank(6850)
            .bogie(-4.25).coupling(0.475).rider(4.2, 0.1, -0.3).seats(at(0, 0.1, 0.3))),
    TANK_ERMEWA(tank("tankWagonErmewa", "Tank Ermewa", Ctyrk4EntityEntityWagonErmewa.class)
            .item("tankWagonErmewa", "Ermewa")
            .liveries("Ermewa")
            .mass(7.5).tank(90000).coupling(2.7)),
    PASSENGER_ZSSKB(passenger("passengerZSSKB", "Passenger ZSSK B", Ctyrk4EntityPassengerZSSKB.class)
            .item("minecartZSSKB", "ZSSK_B")
            .liveries("Red")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    LOCO_CSD477(steam("locoSteamCSD477", "CSD 477", Ctyrk4EntityLocoSteamCSD477.class)
            .item("minecartCSD477", "CSD477")
            .liveries("LightBlue")
            .power(2102).maxSpeed(101).accel(0.7).brake(0.97)
            .fuelUse(60).waterUse(180).heating(160).tank(10000)
            .bogie(-6.86).coupling(0.5).rider(1.5, 0.33, -0.38).seats(at(1.5, 0.33, 0.38))),
    LOCO_T478_1(diesel("locoDieselT478.1", "Loco Diesel T478.1", Ctyrk4EntityLocoDieselT478a1.class)
            .item("minecartT478a1", "T478a1")
            .liveries("Red")
            .power(1985).maxSpeed(101).accel(0.8).brake(0.97)
            .fuelUse(40).heating(100).tank(12000)
            .bogie(-4.2).coupling(0.6).rider(4.25, 0.1, -0.35).seats(at(0, 0.1, 0.35))),
    PASSENGER_CDBALM020(passenger("passengerCDBalm020", "Passenger CD Balm020", Ctyrk4EntityPassengerCDBalm020.class)
            .item("minecartCDBalm020", "CD_Balm020")
            .liveries("Red")
            .mass(1).coupling(3.3).rider(-0.3, 0)),
    PASSENGER_CDBTX763(passenger("passengerCDBtx763", "Passenger CD Btx763", Ctyrk4EntityPassengerCDBtx763.class)
            .item("minecartCDBtx763", "CD_Btx763")
            .liveries("Red")
            .mass(1).coupling(3.4).rider(-0.3, 0)),
    LOCO_CD850(diesel("locoCD850", "CD850 Driving Motor", Ctyrk4EntityLocoDieselCD850.class)
            .item("minecartCD850", "CD_850")
            .liveries("Red")
            .power(810).maxSpeed(111).accel(0.8).brake(0.97)
            .fuelUse(60).heating(200).tank(6000)
            .bogie(-6.2).coupling(1.3).rider(-0.3, -0.15, 0.3).railcar()),
    LOCO_CD820(diesel("locoCD820", "CD820 Driving Motor", Ctyrk4EntityLocoDieselCD820.class)
            .item("minecartCD820", "CD_820")
            .liveries("Red")
            .power(810).maxSpeed(71).accel(0.8).brake(0.97)
            .fuelUse(60).heating(200).tank(6000)
            .bogie(-4.7).coupling(1.3).rider(5.35, -0.2, -0.32).railcar()),
    PASSENGER_CDBDMPZ(passenger("passengerCDBDMPZ", "Passenger CD BDMPZ", Ctyrk4EntityPassengerCDBDMPZ.class)
            .item("minecartCDBDMPZ", "CD_Bdmpz")
            .liveries("Blue")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    PASSENGER_CDAMPZ(passenger("passengerCDAMPZ", "Passenger CD AMPZ", Ctyrk4EntityPassengerCDAMPZ.class)
            .item("minecartCDAMPZ", "CD_Ampz")
            .liveries("Najbrt")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    PASSENGER_CDBMPZ(passenger("passengerCDBMPZ", "Passenger CD BMPZ", Ctyrk4EntityPassengerCDBMPZ2.class)
            .item("minecartCDBMPZ", "CD_Bmpz2")
            .liveries("Blue")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    PASSENGER_CDBBMPZ(passenger("passengerCDBBMPZ", "Passenger CD BBMPZ", Ctyrk4EntityPassengerCDBBMPZ.class)
            .item("minecartCDBBMPZ", "CD_Bbmpz")
            .liveries("Blue")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    PASSENGER_APM1990(passenger("passengerAPM1990", "Passenger APM 1990", Ctyrk4EntityPassengerAPM1990.class)
            .item("minecartAPM1990", "APM_1990")
            .liveries("Red")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    PASSENGER_ORIENT(passenger("passengerORIENT", "Passenger ORIENT", Ctyrk4EntityPassengerOrient.class)
            .item("minecartORIENT", "ORIENT")
            .liveries("1", "2", "Food")
            .mass(1).coupling(3.94).rider(-0.3, 0)),
    LOCO_DUEWAG_GT6ZR(electric("DuewagGT6ZRLoco", "Kockov Tram", Ctyrk4EntityLocoElectricDuewagGT6ZR.class)
            .item("minecartLocoDuewagGT6ZR", "DuewagGT6ZR")
            .liveries("Kockov")
            .power(250).maxSpeed(70).accel(0.7).brake(0.8)
            .fuelUse(20).heating(100).tank(1000)
            .bogie(-1.95).coupling(0.65).rider(2.4, -0.1).railcar()),
    TAIL_DUEWAG_GT6ZR(passenger("DuewagGT6ZRTail", "Kockov Tram Tail", CtyrkEntityPassengerDuewagGT6ZRTail.class)
            .item("minecartTailDuewagGT6ZR", "DuewagGT6ZRTail")
            .liveries("Kockov")
            .mass(1).bogie(-1.35).coupling(1.35).rider(1.5, 0.15)),
    LOCO_SPAWN_TRAM(electric("LOCO_SPAWN_TRAM", "LOCO_SPAWN_TRAM", Ctyrk4EntityLocoElectricSpawnTram.class)
            .item("minecartLocoSpawnTram", "SpawnTram")
            .liveries("Red", "Red2")
            .power(300).maxSpeed(80).accel(0.7).brake(0.8)
            .fuelUse(60).heating(100).tank(1000)
            .bogie(-2.4).coupling(0.7).rider(3, -0.1, 0).railcar()),
    TAIL_SPAWN_TRAM(passenger("LOCO_SPAWN_TRAM2", "LOCO_SPAWN_TRAM2", Ctyrk4EntityPassengerSpawnTram.class)
            .item("minecartSpawnTram2", "SpawnTram2")
            .liveries("Red")
            .mass(3).bogie(-2.4).coupling(1.75).rider(1.8, -0.1)),
    LOCO_CD770(diesel("locoDieselCD770", "Loco Diesel CD770", Ctyrk4EntityLocoDieselCD770.class)
            .item("minecartCD770", "CD_770")
            .liveries("Green")
            .power(1331).maxSpeed(91).accel(0.8).brake(0.97)
            .fuelUse(40).heating(100).tank(12000)
            .bogie(-4.8).coupling(0.6).rider(1.45, 0.05, -0.4).seats(at(1.15, 0.05, 0.43))),
    LOCO_CD844(diesel("CD844", "CD844", Ctyrk4EntityLocoDieselCD844.class)
            .item("minecartCD844", "CD_844")
            .liveries("Najbrt_A", "Najbrt_B")
            .power(523).maxSpeed(121).accel(0.9).brake(0.79)
            .fuelUse(40).heating(100).tank(12000)
            .bogie(-4.85).coupling(0.7).rider(4.55, 0.1, 0).railcar()),
    LOCO_HP(steam("LOCO_HP", "LOCO_HP", Ctyrk4EntityLocoSteamHP.class)
            .item("minecartHPLoco", "HPLoco")
            .liveries("Red")
            .power(1950).maxSpeed(161).accel(0.7).brake(0.7)
            .fuelUse(10).waterUse(10).heating(100).tank(8000)
            .bogie(-4.1).coupling(0.4).rider(-0.45, 0.07, -0.55).seats(at(-0.45, 0.07, 0.55))),
    TENDER_HP(tender("TENDER_HP", "TENDER_HP", Ctyrk4EntityTenderHP.class)
            .item("minecartHPTender", "HPTender")
            .liveries("Red")
            .mass(0.6).tank(16000).coupling(1.58)),
    COACH_HP(passenger("COACH_HP", "COACH_HP", Ctyrk4EntityPassengerHPCoach.class)
            .item("minecartHPCoach", "HPCoach")
            .liveries("Red")
            .mass(3.5).coupling(2.7).rider(0, -0.1)),
    //LOCO_CD169(electric("CD169", "CD169", Ctyrk4EntityLocoElectricCD169.class)
    //        .item("minecartCD169", "CD_169")
    //        .liveries("Orange")
    //        .power(7885).maxSpeed(201).accel(0.9).brake(0.79)
    //        .fuelUse(10)
    //        .bogie(-3.7).coupling(1.2).rider(3.9, -0.05)),
    //LOCO_CSD534(steam("CSD534", "Loco Steam CSD 534", Ctyrk4EntityLocoSteamCSD534.class)
    //        .item("minecartCSD534", "CSD534")
    //        .liveries("Red")
    //        .power(1030).maxSpeed(97).accel(0.35).brake(0.975)
    //        .fuelUse(80).waterUse(100).heating(200).tank(16000)
    //        .bogie(-3).coupling(0.9).rider(-0.5, 0.36)),
    //LOCO_CSD555(steam("locoSteamCSD555U57", "Loco CSD555", Ctyrk4EntityLocoSteamCSD555.class)
    //        .item("minecartLocoSteamCSD555", "CSD_555")
    //        .liveries("Black")
    //        .power(800).maxSpeed(31).accel(1).brake(0.968)
    //        .fuelUse(60).waterUse(160).heating(150).tank(5000)
    //        .bogie(-4.9).coupling(0.39).rider(0, 0.36)),
    //TENDER_CSD555(tender("tenderCSD555", "Tender CSD555", Ctyrk4EntityTenderCSD555.class)
    //        .item("minecartTenderCSD555", "CSD_Tender_555")
    //        .liveries("Black")
    //        .mass(0.5).tank(10000).coupling(1.85)),
    ;

    private static final Map<Class<?>, TrainSpec> BY_ENTITY = new HashMap<Class<?>, TrainSpec>();

    static {
        for (Ctyrk4EnumTrains train : values()) {
            BY_ENTITY.put(train.spec.getEntityClass(), train.spec);
        }
    }

    private final TrainSpec spec;

    Ctyrk4EnumTrains(TrainSpec spec) {
        this.spec = spec;
    }

    public TrainSpec getSpec() {
        return spec;
    }

    /** Null for trains of other packs. */
    public static TrainSpec specOf(AbstractTrains train) {
        return BY_ENTITY.get(train.getClass());
    }
}
