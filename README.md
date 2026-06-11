# Megoldás

A feladat során az értelmezés, ötletelés, implementálás, hibajavítás és összefoglalás összesen kb. 3 órát vett igénybe. 


## Probléma összefoglalása


Egy csapat hőst kell olyan sorrendbe állítani, hogy megküzdjön az megadott támadásokkal.


Minden ellenség csapat először a hősök első és utolsó szereplőjét megtámadja egy-egy ellenféllel. Az győz, akinek az ereje magasabb. Ez után a hős és az ellenség csapat kettéválik a megadott sorrend elülső és hátulsó felére, majd a két-két csapat megküzd. Az győz, amelyik csapat együttes ereje magasabb.


Harc után a hős csapat újra egyesül a korábbi sorrendbe és megismétlődik a folyamat a többi ellenségcsapattal is.


Cél egy olyan sorrend meghatározása, ami maximalizálja a hősök győzelmének esélyét.


## Probléma megoldása


A probléma két részre bontható.


Első körben az első és utolsó hősők küzdenek meg. Ennek megoldására célszerű ebbe a két pozícióba a legerősebb hősöket állítani.


Második körben hős csoport első és második fele kettéválik és megküzd két egymással azonos erejű elleségcsoporttal. Ennek megoldására célszerű a két hős csoportot úgy alakítani, hogy minél egyenletesebb legyen azok ereje. Ha az egyik csoport erősebb, kötelezően a másik csoport gyengébb lesz, ami hamarabb elbukik a csatában, és elbukják a küldetést. Tehát valóban az optimális megoldás, ha a két csoport közti különbség a lehető legkisebb.


Csoport jelölése:

a1, a2, ... , an


A két megoldást egyesítem. Először megkeresem a két legerősebb hőst, ezek fognak a1 és an helyen. Ha a hősök száma páratlan, akkor a középső elem véletlenszerűen lesz besorolva. Ha középen nagy elem szerepel, akkor potenciálisan nagy egyenlőtlenség léphet fel. Az optimális, ha ez a változás minél kisebb, így páratlan elemszám esetén a leggyengébb hőst kiemelem, ez fog középen állni. A maradék hősöket pedig két egyenlő méretű csoportra bontom, hogy a két összérték közti különbség minél közelebb legyen az |a1 - an| értékhez.


## Algoritmus


A kezdeti tömb erősség szerinti sorbarendezése valamelyik rendezési algoritmussal.
A két legerősebb és a páratlan elemszám esetén a leggyengébb hősök kiemelése.
Két közel egyenlő tömböt hozok létre úgy, hogy a rendezett tömb végéről egy-egy elemet rakok a két tömbbe, amíg el nem fogynak.


#### Futásidő

rendezés: O(n^2)

kiválasztás: O(konstans)

válogatás: O(n)


együttes futásidő: O(n^2)


Ez az algoritmus közelítő, vagyis nem minden esetben ad ideális megoldást.

#### Példa:

Az 1, 2, 3, 4 bemenetre adhat 3, 1, 2, 4 kimenetet, holott az ideális megoldás 3, 2, 1, 4 vagy 4, 1, 2, 3.



#### Javító algoritmus:

Amikor szétválogatjuk az elemeket, ha a két tömbben épp azonos elemszám van, akkor a következő legnagyobb elem oda megy, ahol legkisebb az összérték.


#### Előső példa:

Az 1, 2, 3, 4 bemenet így már mindenképpen ideális kimenetet ad.


Viszont ez sem ad minden esetben ideális megoldást.

#### Példa:

Az 1, 1, 1, 5, 6, 7, 100, 1000 esetben a kimenete 100, 7, 5, 1, 1, 1, 6, 1000 lenne, holott az ideális megoldás 100, 7, 6, 5, 1, 1, 1, 1000 lenne.



#### Ideális algoritmus:

Ha elfogadjuk, hogy az két legnagyobb és esetenként az egy legkisebb elem kiemelése ideális megoldáshoz vezet, már csak a kettéosztást kell ideálissá tenni.


Nem túl alacsony futásidejű, de cserébe biztosan ideális megoldás lesz, ha a maradék n elemet (n alatt n/2) különböző kombinációra megvizsgáljuk.



Az első algoritmus már teljesítette a teszteket, csak ezt implementáltam.


## Továbbgondolás


Alapvetőnek vettük, hogy miután az első és az utolsó hősöknek egyedül is teljesíteniük kell, ide kerüljenek a legerősebbek. De vajon egyáltanál ez biztos kiindulópont lehet?


#### Példa:

A hős csapat 2, 2, 2, 6, 50, 50, 50, 50, 100, 100 és az ellenség csapat 41 darab 10-es erejű ork (együttesen 410, kettéoszlás után 205).

Az algoritmusunk által kapott 100, 50, 50, 6, 2, 2, 2, 50, 50, 100 sorrendben a második csoport 2, 2, 50, 50, 100 (együttesen 204) elveszítené a harcot az orkokkal. 
Viszont egy másik felállásban, ahol nem a legerősebb van hátul 100, 100, 2, 2, 2, 6, 50, 50, 50, 50 a második csoport 6, 50, 50, 50, 50 (együttesen 206) és az első csoport 100, 100, 2, 2, 2 (együttesen 206) már nyerne pedig nem az erősek álltak a két végen.

Ha esetleg azt gondolnánk, hogy akkor a második lehetőség lesz az ideális megoldás, és tovább kell keresni a megfelelő algoritmust, jelzem, hogy 5 darab 80-as erejű ork esetén már a második sorrend elbukna, míg az első itt sikert aratna.


Konklúzióként kimondható, hogy az ellenség sereg paramétereinek ismeretének hiányában, csupán egy hős tömböt megkapva, nem adható meg az abszolút megoldás a problémára. A feltételezés, hogy legyenek a két szélen az erősek, az esetek többségében működő, viszont inkább csak intuícióra alapuló megoldás lesz.
