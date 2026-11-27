package com.demacia.cysigns.data

/**
 * Overall outline of a sign. Used as a fallback when a [SignFamily] has too few
 * members to fill all the wrong answers in a quiz question.
 */
enum class SignShape {
    Triangle,
    Circle,
    Special,
    Rectangle,
    Marking,
    Gesture,
}

/**
 * Groups of signs that look alike, so that wrong answers in a quiz can be
 * picked from signs that are easy to confuse with the right one.
 */
enum class SignFamily(val shape: SignShape) {
    /** Red-bordered triangles warning of a hazard ahead. */
    Warning(SignShape.Triangle),

    /** Red circles that forbid or limit something. */
    Prohibition(SignShape.Circle),

    /** Blue circles that require something. */
    Mandatory(SignShape.Circle),

    /** Stop, give way, priority road and right-of-way signs. */
    Priority(SignShape.Special),

    /** Blue or white rectangles that inform about the road. */
    Information(SignShape.Rectangle),

    /** Direction boards and confirmation signs. */
    Direction(SignShape.Rectangle),

    /** Roadside services: fuel, food, lodging, facilities. */
    Service(SignShape.Rectangle),

    /** Small plates shown under another sign. */
    Supplementary(SignShape.Rectangle),

    /** Lines and markings painted on the road. */
    RoadMarking(SignShape.Marking),

    /** Traffic police hand signals. */
    PoliceSignal(SignShape.Gesture),
}

/** Exhaustive on purpose: a new sign will not compile until it is given a family. */
val Signs.family: SignFamily
    get() = when (this) {
        Signs.Trafficsignalsahead,
        Signs.Crossroads,
        Signs.Tjunction,
        Signs.Sideroad,
        Signs.Staggeredjunction,
        Signs.Trafficmergesfromtheleft,
        Signs.Trafficmergesontothemaincarriageway,
        Signs.Roundaboutwarning,
        Signs.Bendtorightleftifreversed,
        Signs.Doublebendfirsttotheleftrightifreversed,
        Signs.Junctiononabendoutsidemaybereversed,
        Signs.Junctiononabendinsidemaybereversed,
        Signs.Roadnarrowsonbothsides,
        Signs.Roadnarrowsontherightleftifreversed,
        Signs.Endofdualcarriageway,
        Signs.Twowaytraffic,
        Signs.Twowaytrafficonroutecrossingahead,
        Signs.Steepdescent,
        Signs.Steepascent,
        Signs.Openingorswingbridge,
        Signs.Riverbankorquayside,
        Signs.Watercoursealongsideroad,
        Signs.Softvergesleft,
        Signs.Softvergesright,
        Signs.Tunnel,
        Signs.Humpbridge,
        Signs.Unevenroad,
        Signs.Slipperyroad,
        Signs.Sidewinds,
        Signs.Lowflyingaircraftorsuddennoise,
        Signs.Lowflyinghelicoptersorsuddennoise,
        Signs.Fallingorfallenrocks,
        Signs.Trafficqueueslikelyahead,
        Signs.Slowmovingmilitaryvehicleslikelyahead,
        Signs.Slowmovingvehicles,
        Signs.Iceorsnowdrifts,
        Signs.Otherdangersmustbeusedtoindicatethehazard,
        Signs.Zebracrossing,
        Signs.Pedestriansahead,
        Signs.Frailblinddisabledpedestrianslikelycrossing,
        Signs.Childrengoingtoorfromschool,
        Signs.Horsedrawnvehicleslikelyahead,
        Signs.Accompaniedhorsesorponieslikelyaheadorcrossing,
        Signs.Wildhorsesorponies,
        Signs.Wildanimals,
        Signs.Cattle,
        Signs.Tramway,
        Signs.Givewayahead,
        Signs.Stopahead,
        Signs.Distancetolevelcrossing,
        Signs.Obstacle,
        Signs.Obstacleleft,
        Signs.Obstacleright,
        Signs.Curvingroadsurfacethespeedlimitisset,
        Signs.Humpedcrossing,
        Signs.Humpedpelicancrossing,
        Signs.School,
        Signs.Roadhumpsleft,
        Signs.Roadhumpsright,
        Signs.Roadhumps,
        Signs.Vehicleexit,
        Signs.Roadwithspecialmeasuresforcyclists,
        Signs.Electrifiedoverheadcableahead,
        Signs.Roadworks,
        Signs.Loosechippings,
        Signs.Nobarrierlevelcrossingnearby,
        Signs.Levelcrossingwithbarrierorgate,
        Signs.Levelcrossingwithoutbarrierorgate,
        Signs.Riskofgrounding,
        -> SignFamily.Warning

        Signs.Nohandvehicles,
        Signs.Nomotorcycles,
        Signs.Nomopeds,
        Signs.Nomotorvehicles,
        Signs.Noagriclevehicles,
        Signs.Noanimaldrawnvehicles,
        Signs.Tollpost,
        Signs.Nohorn,
        Signs.Customs,
        Signs.Minimumdistance,
        Signs.Nomotorvehiclesbothcarandmotorcycle,
        Signs.Novehicles,
        Signs.Novehiclesexceedingwidthonthesign,
        Signs.Novehiclesexceedingheightonthesign,
        Signs.Noheavyvehiclesexceedingweightonthesign,
        Signs.Noheavyvehicles,
        Signs.Notowedcaravans,
        Signs.Noentry,
        Signs.Norightturn,
        Signs.Noleftturn,
        Signs.Maximumspeedlimit,
        Signs.Endofmaximumspeedlimit,
        Signs.Noovertaking,
        Signs.Endofnoovertaking,
        Signs.Noovertakingbyheavyvehicles,
        Signs.Maximumsingleweight,
        Signs.Endofalllocalbansonmovingvehicles,
        Signs.Maximumlength,
        Signs.Nocarryingmaterialsthatpollutewater,
        Signs.Maximumheavy,
        Signs.Carryingexplosivesprohibitedsuchasfireworks,
        Signs.Nouturns,
        Signs.Police,
        Signs.Noparking,
        Signs.Nostopping,
        Signs.Noparkingonodddays,
        Signs.Noparkingonevendays,
        Signs.Noparkingzone,
        Signs.Endofnoparkingzone,
        Signs.Nobicyclesallowed,
        -> SignFamily.Prohibition

        Signs.Gostraightaheadonly,
        Signs.Turnleft,
        Signs.Turnright,
        Signs.Turnleftahead,
        Signs.Turnrightahead,
        Signs.Gostraightorturnleftahead,
        Signs.Gostraightorturnrightahead,
        Signs.Turnleftorrightahead,
        Signs.Keepleft,
        Signs.Keepright,
        Signs.Passoneitherside,
        Signs.Roundaboutmandatory,
        Signs.Minimumspeedlimit,
        Signs.Endofminimumspeedlimit,
        Signs.Snowchainsmandatory,
        Signs.Horsestreetmandatory,
        Signs.Pedestrianroadmandatory,
        Signs.Cyclelane,
        Signs.Cyclepathseparatedfrompedestrianpath,
        Signs.Cyclepathseparatedfrompedestrianpathalternative,
        Signs.Roadsharedbycyclistsandpedestrians,
        Signs.Roadsharedbybicyclesandbuses,
        -> SignFamily.Mandatory

        Signs.Priorityovervehiclesfromtheoppositedirection,
        Signs.Priorityofvehiclesfromtheoppositedirection,
        Signs.Stopsign,
        Signs.Priorityroad,
        Signs.Endofpriorityroad,
        Signs.Stopcrossroadsbychildren,
        Signs.Goaheadformanualtrafficcontrol,
        Signs.Giveway,
        -> SignFamily.Priority

        Signs.Onewaytraffic,
        Signs.Onewayroadlateral,
        Signs.Busstop,
        Signs.Pedestriancrossing,
        Signs.Parking,
        Signs.Deadendstraightahead,
        Signs.Deadendleft,
        Signs.Deadendright,
        Signs.Emergencyphone,
        Signs.Expressroad,
        Signs.Endofexpressway,
        Signs.Openroadonlyforvehicleswithsnowchains,
        Signs.Warningfordrivingontheleft,
        Signs.Generalspeedlimits,
        Signs.Enteringaresidentialareathespeedislimited,
        Signs.Highway,
        Signs.Highwayexitwarning,
        Signs.Motorwayexit,
        Signs.Speedcamera,
        Signs.Stopturkishoccupiedarea,
        -> SignFamily.Information

        Signs.Confirmationsignwithhighway,
        Signs.Directionsignataroadcrossing,
        Signs.Directionsignwhite,
        Signs.Directionsignblue,
        Signs.Directionsignataroundabout,
        Signs.Confirmationsign,
        Signs.Roundabouttopopulationcentresandturkishoccupiedareas,
        Signs.Roundabout2lanesdirections,
        Signs.Roundabout3lanesdirections,
        Signs.Directionsonroundabout,
        -> SignFamily.Direction

        Signs.Firstaid,
        Signs.Repairs,
        Signs.Telephone,
        Signs.Petrolstation,
        Signs.Hotelormotel,
        Signs.Restaurant,
        Signs.Refreshments,
        Signs.Picnicsite,
        Signs.Hikingtrail,
        Signs.Campingsite,
        Signs.Caravansite,
        Signs.Campingandcaravansite,
        Signs.Youthcenter,
        Signs.Information,
        Signs.Toilet,
        Signs.Airport,
        Signs.Helicopter,
        Signs.Pedestrianoverpass,
        Signs.Pedestrianunderpass,
        Signs.Pedestrianramp,
        -> SignFamily.Service

        Signs.Allowedonlyfordisabledvehicles,
        Signs.Nostopandparkingperpendiculartothestreet,
        Signs.Repetitionofnostopandparkingperpendiculartothestreet,
        Signs.Endofnostopandparkingplacedperpendiculartothestreet,
        Signs.Distancefromthesigntothesignedarea,
        Signs.Lengthofthehazardoussectionofprohibitionorrestrictionarea,
        Signs.Anostopandparkingsignfromthepositionofthesignplacedparalleltothestreet,
        Signs.Reminderofanostopandparkingsignplacedparalleltothestreet,
        Signs.Icyroad,
        Signs.Directionofpriorityroad,
        -> SignFamily.Supplementary

        Signs.Boxjunctiondonotstopexceptwaitingforarightturn,
        Signs.Singlelinenoparkingorovertaking,
        Signs.Doublelinenoparkingorovertaking,
        Signs.Overtakingallowedfromright,
        Signs.Overtakingisallowed,
        Signs.Noparkingorwaitingorovertaking,
        Signs.Oncarriagewaysidenoparking,
        Signs.Oncarriagewaysidenoparkingorstopping,
        Signs.Givewaytotrafficonmainroad,
        Signs.Stopandgiveway,
        -> SignFamily.RoadMarking

        Signs.Stopfortrafficfromthefront,
        Signs.Stopfortrafficfrombothfrontandbehind,
        Signs.Stopfortrafficfrombehind,
        Signs.Proceedtotrafficfromthefront,
        Signs.Proceedtotrafficfromtheside,
        Signs.Proceedtotrafficfromthebehind,
        -> SignFamily.PoliceSignal

    }
