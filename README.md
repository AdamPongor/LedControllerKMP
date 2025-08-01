# Házi feladat specifikáció

Információk [itt](https://viaubxav084.github.io/laborok/hf/)

## Kotlin Multiplatform alapú szoftverfejlesztés 
### 04.27 - 2025 tavaszi félév
### Pongor Ádám - (HA9VZU)
### adam.pongor14@gmail.com
___

# Házi feladat dokumentáció

### LED Controller

<img src="./assets/ic_launcher.webp" width="160">

## Bemutatás

Az alkalmazás célja egy LED fénysoros hangulatvilágítás paraméterezhetővé tétele és egy könnyen kezelhető, felhasználóbarát UI-t biztosítása. Az ötlet onnan jött, hogy nagyon régóta szerettem vaolna kipróbálni az Arduino programozást, és úgy döntöttem, hogy belevágok egy hangulatvilágítás projektbe. A projekt kezdetleges verziója kész van, de mikor foglalkoztam vele, közel nem volt a mostani szinten az Android tudásom, ezért szeretném a projekt applikáció részét újraírni, illetve több új funkciót is implementálni szeretnék.

## Főbb funkciók

### Megvilágítási mód választása:

A felhasználó az alsó menü Effects gombjának megnyomásával érheti el a megvilágítási mód választó pop-up menüt. Itt RadioButtonökkel ellátott listában válszthatja ki a kívánt módot, majd választását leokézhatja, vagy elvetheti.

A módok:

- Sine Wave: Egy mozgó hullám függvény irányítható színnel, sebességgel, amplitúdóval és hullámhosszal.
- Solid Color: Egy egyszerű konstans szín.
- Pulse: Két fényerősség között pulzálás. Paraméterei: Szín, sebesség, amplitúdó.
- Fade: Színek sorozata között interpolál. Ez lehet random, előre definiált szivárvány átmenet, vagy egy felhasználó által beállított szekvencia. A szekvencia maximum 10 színből állhat. Állítható a pulzálás sebessége is.

### Extra megvilágítási mód választása:

Az extra megvilágítási módok az alap mód "fölött" futnak olyan értelemben, hogy nem a tejles fénysort vezérlik, csak például random egy-egy LEDet. Ezekből is egyszerre egy futhat a rendszeren. Kiválasztása a megvilágítási módéhoz hasonlóan történik, az Extras gomb megnyomására egy felugró ablakban.

Az extra módok:

- Lightning: Állítható sebességgel és hullámhosszal megjelenő egy-egy hullám. Állítható a megjelenés esélye is.
- Sparcle: Random felvillanó egyéni LEDek. Állítható a megjelenés sebessége, esélye és gyakorisága.
- Wave: A ledsoron mozgó állíthatő sebességű, hullámhosszú és csillapítású hullám.

Az alkalmazás az egyes vezérlő UI elemek módosításának befejeztével tölti fel a paraméterek új értékét a vezérlő szerverre.

### Beállítások használata:

A felhasználó az alsó menübar Setting gombjával éri el a beállításokat. Itt beírhatja a LED vezérlő Arduino IP címét, ahova az alkalmazás a HTTP requesteket küldheti. Beállítható továbbá a LEDek száma. Ezt a számot az alkalmazásban sliderek használhatják (pl.: hullámhossz maximum értéke). Beállíthatú továbbá, hogy a vezérlő milyen gyakran hívja meg a LEDeket frissítő ciklust.

A beállításokat a PreferenceStore segítségével tárolja az alkalmazás.

### Megvilágítási módok mentése és visszatöltése

A megvilágítási módok képernyőin a jobb felső sarokban levő szív gomb hozza elő a mentés pop-upot. Itt beírható a preset neve és meg is jelenít egy előnézetet a mentendő beállítás kártyájáról. Erre a mód ikonja és fő színe, valamint az extra mód ikonja és színe kerül fel, ha van. A beállítások az alkalmazást futtató eszközön kerülnek tárolásra egy adatbázisban.

A kedvencek képernyő az alsó menü Favorites gombjának nyomására kerül megjelenítésre. Itt a mentett beállítások kártyáinak listája található. A kártya megnyomására visszatöltődik a beállítás a fő képernyőn, és a szerverre is felmegy minden paraméter. A beállításokat a kártyákon található szemetes ikonnal lehet törölni.

Egy kedvenc betöltése után ha újból menteni akarunk, a felugró ablakon a korábban betöltött kedvenc neve jelenik meg. Ha az adott név már használatban van, azt egy piros üzenet jelzi vissza a TextField alatt, a mentés gombon pedig a "Modify" felirat jelenik meg.


## Felhasználói kézikönyv

Az alkalmazás fő képernyője a különböző megvilágítási módokból áll. Ezek különböző paraméterek módosítását teszik lehetővé csúszkák, színválasztók, és opciók segítségével. A módosítások hatására sz alkalmazás rögtön frissíti a ledeket vezérlő szerver állípotát így valós időben figyelhatőek meg a változások(Helyspórolás érdekében kettesével bemutatva)

### Megvilágítások

<p align="center">
<img src="./assets/SineWaveScreen_framed.png" width="250">
<img src="./assets/SolidScreenOff_framed.png" width="250">

1. ábra: (Balra) Szinusz hullám képernyő. Állítható a hullám színe, a sebesságe, az amplitúdója és a hullámhossza, amely max értéke a ledek hosszának kétszerese.

2. ábra: (Jobbra) Szimpla szín képernyő. Egyedül a szín állítható, de a leggyakoribb színeket egy rácsnézeten gyorsan elérhatővé teszi.

	Látható még a ki-be kapcsolás funkció is, amely pirossá teszi az ikont kikapcsolt állapotban.
</p>

<p align="center">
<img src="./assets/FadeScreen_framed.png" width="250">
<img src="./assets/PulseScreen_framed.png" width="250">

3. ábra: (Balra) Színátmenet képernyő. A csúszka az átmenet sebességét állítja, az alatta található opciók pedig lehetővé teszik random szekvencia, szivárvány átmenet, vagy egyénileg beállítható színlista beállítását. Ez 2-10 színt tartalmazhat. A határértékeken a képernyő letiltja a hozzáadás, vagy a törlés gombokat.

4. ábra: (Jobbra) Pulzálás képernyő. Egy szinusz hullámot valósít meg a ledsoron, amely minden ledre azonos értéket alkalmaz, tehát a ledsor a két amplitúdó érték között pulzál. Állítható a szín és a sebesség is.
</p>

### Extra megvilágítások

Az extra megvilágítások abban különböznek a szimpla megvilágításoktól, hogy nem írányítják a teljes ledsort, csak bizonyos ledeket rajta, így egy másik móddal párhuzamosan futhatnak. Jelenleg a ledsoron csak a "Sparkle" extra funkció van megvalósítva.

<p align="center">
<img src="./assets/EmptyScreen_framed.png" width="250">
<img src="./assets/SparkleScreen_framed.png" width="250">

5. ábra: (Balra) Üres extra képernyő. Nem tartozik hozzá megvilágítás, mert nem mindig szükséges egy extra funkció. A többi extra eléréséhaz biztosít gyorsabb elérési módot gombjaival.

6. ábra: (Jobbra) Csillogást imitáló extra megvilágítási mód. Random eséllyel random időtartammal villant meg random ledeket. Állítható a felvillanás esélye, a maximális felvillanások sáma, illetve a villanás minimális és maximális ideje.
</p>

A megvilágítások és extra megvilágítások a navigációs menü ikonjaival érhetőek el ezek egy-egy felugró ablakot hoznak elő, amelyen kiválasztható a kívánt mód.

<p align="center">
<img src="./assets/FunctionDialog_framed.png" width="250">
<img src="./assets/ExtraDialog_framed.png" width="250">

7. ábra: A megvilágítás dialógusok
</p>

### Beállítások

Az alkalmazás tartalmaz egy beállítások képernyőt, amelyen beállítható
- a ledeket vezérlő Arduino szerver IP címe, ahova az alkalmazás küldi a frissítéseket
- a ledek száma, amitől a UI-on néhány érték függ
- a szerveren futó vezérlési loop frissítési sebessége

Ezek az értékek perzisztensen tárolódnak, így elég egyszer megadni őket. Minden további indításnál megmaradnak.

<p align="center">
<img src="./assets/SettingsScreen_framed.png" width="250">

8. ábra: A beállítások képernyő. Animációval úszik be és tűnik el a navigációs ikon kattintására.
</p>

### Kedvencek mentése és visszatöltése funkció

Lehetőséget nyújt az alkalmazás kedvenc megvilágítások paramétereinek mentésére is. A mentés funkció a megvilágítások jobb felső sarkában található ikonnal érhető el. Kattintásra egy előugró ablakot jelenít meg, amely lehetőséget nyújt a beállítás elnevezésére és egy előnézetet is megjelenít a mentendő beállításról. Ha már használt nevet írunk be, figyelmezti a felhasználót, hogy felül fog írni egy beállítást.

<p align="center">
<img src="./assets/Save_framed.png" width="250">
<img src="./assets/SaveModify_framed.png" width="250">

9. ábra: A mentés dialógusok. Bal oldalon új név, jobb oldalon már korábban használt
</p>

A kedvencek képernyő a navigációs menü ikonjáról érhető el. Itt egy lista nézetben jelennek meg a mentett beállítások. A kártyákra kattintva az alkalmazás visszanavigál a megvilágítási képernyőre, betölti a megvilágítás paramétereit, és fel is küldi ezeket a szerverre. A mentett funkciók a szemetes ikonra kattintva törölhetőek.

<p align="center">
<img src="./assets/FavoriteScreen_framed.png" width="250">

10. ábra: A kedvencek képernyő
</p>

### UI nagyobb épernyőkön

Mivel az alkalmazás desktopon is fut, hasznos funkció, hogy egyszerre ne csak egy effekt képernyője jelenjen meg, ezért bizonyos képernyőméretek fölött átalakul a UI. Első lépcsőként az alső navigációs menü oldalsó sávvá alakul, helyet adva a vertikális kialakítású nézetnek, majd mégnagyobb képernyőméretnél a megvilágítás és az extra egyszerre jelenik meg egymás mellett.

<p align="center">
<img src="./assets/NavRail.png" width="250">

11. ábra: Megfelelő képernyőosztály esetén adaptívan oldalsó navigációs sávvá változik az alsó menü.
</p>

<p align="center">
<img src="./assets/SplitView.png" width="250">

12. ábra: Mégnagyobb képernyőn elfér egymás mellett a magvilágítás és az extra is. Ekkor a mentés ikon csak a jobb oldali nézeten látszódik a redundancia elkerülése végett.
</p>

<p align="center">
<img src="./assets/FavoriteGrid.png" width="250">

13. ábra: Nagy képernyőn a túlnyújtott felületek rosszul néznek ki, ezért ekkor a kedvencek oszlop helyett rácson helyezkednek el.
</p>

### Az Arduino szerverről

(Ez nem feltétlenül tartozik az alkalmazáshoz, de egy pár szót azért mondanék róla)

A ledek vezérlését egy Arduino UNO végzi a [FastLED](https://fastled.io/) csomag használatával, a webszervees elérhetőséget pedig egy lokális hálózatra csatlakoztatott ethernet shielddel oldottam meg. A szerver Get HTTP requesteket vár, amelyekben queryparaméterként küldött értékeket parse-ol és változókat frissítget ezek alapján, amiktól az implementált vezérlő függvények függenek. Mivel az arduino egymagos, a szervernek és a ledek vezérlésének nem szabad blokkolniuk egymást. Ennek érdekében a loopban az eltelt időt figyelem, és adott frissítési időközönként ellenőrzöm a beérkezett requesteket vagy egy-egy lépést hajtok végre a ledek frissítésében, szálkezelés illúzióját keltve.

(Kérésre szívesen feltöltöm, vagy bemutatom az Arduino kódot is)

## Felhasznált technológiák:

- [ColorPicker Compose](https://github.com/skydoves/colorpicker-compose) osztálykönyvtár a színválasztó UI elemekhez
- **ROOM** adatbázis a kedvencek tárolásához
- **DataStore** a kulcs-érték adatok tárolásához
- **Koin** a függőség injektáláshoz
- **Ktor** a szerverrel való kommunikációhoz
- Adaptív **NavigationSuiteScaffold** és **BoxWithConstraints** a nagyképernyős UI-hoz
- Az alkalmazás a **Modern App Architecture** elveit igyekszik követni
- **Material 3** támogatás
- **Jetpack Compose** UI :)


## Fontosabb technológiai megoldások

Az alkalmazás megvalósításában a **kedvencek funkció** volt messze a legnehezebb. A két UI/UX szempont, amiből ez adódott, az egyrészt a kedvencek közös képernyőn megjelenítése annak ellenére, hogy a bennük tárolt paraméterek eltérnek, másrészt hogy minden effektnek saját állapota és ezáltal viewmodelje van, tehát egy kedvenc mentéséhez és visszatöltéséhez egyszerre több helyről kell összegyűjteni, majd kiírni az adatokat.

A homogén látszat elérése érdekében viszonylag gyorsan meghoztam a döntést, hogy a kedvenceket egy közös adatbázisban fogom tárolni, az egyedi paramétereket pedig JSON formátumban fogom feltölteni ebbe. Ezzel igazából nem volt nagy probléma, de át kellett gondolni az adatkonverziókat.

A nehezebb része az adatok gyűjtése és betöltése volt. A megvilágítások választásáról a **ControlViewModel** gondoskodik, a megvílágítás és az extra megvilágítás pedig plusz egy-egy viewmodelben, tehát egyszerre 3 viewmodel állapotát kéne kezelni, és még el is kell dönteni, hogy melyikekről van szó... Azt a megoldást választottam, hogy létrehoztam a singleton **FavoriteStore** objektumot, ami a mentés kezdeményezésekor összegyűjti az aktuális képernyők paramétereit, így látható a preview a metés dialóguson, a mentés pillanatában pedig egyszerűen a **FavoriteStore** állapota kerül mentésre. Az adatok gyűjtéséről egy esemény gondoskodik, melynek **Flow**-jára minden megvilágítás viewmodelje feliratkozik, majd az eseményt a **ControlViewModel** bocsátja ki az aktuális képernyők azonosítására szolgáló ID-kkal, amiket a viewmodelek feldolgozva feltölthetik állapotukat. A betöltés hasonlóan működik, csak fordított sorrendben. Betöltésre az adatbázisból a **FavoriteStore**-ba töltődnek fel az adatok, és küldünk egy eseményt a viewmodeleknek, aminek hatására betölthetik a kedvencet saját állapotaikba.