## Backtracking og cyklusdetektion

Afleveringsdato: 4. december 2026 kl. 12.00.

I portfolio 1 ledte jeg efter den korteste vej mellem byer. I labyrinten er det nok at finde en vej fra start til mål. Med autopiloten går jeg også fra rum til rum, men der vil jeg finde ud af, om jeg kommer tilbage til et rum, jeg allerede har været i.

## Backtracking i labyrinten

Jeg bruger labyrinten på 6 × 6 felter fra opgaven. Jeg starter i `(0,0)` og har sat et `3`-tal på målet ved `(5,5)`. Et `1`-tal i labyrinten betyder, at jeg kan gå der, og et `0` betyder mur. Jeg har et separat array, `path`, hvor et `1`-tal viser, at feltet er med på den sti, jeg er i gang med at prøve.

Ved hvert rekursive kald tjekker jeg grænsen, feltet og om det allerede er med i `path`. Derefter markerer jeg feltet og prøver ned, højre, op og venstre i den rækkefølge. Ved `(3,2)` prøver jeg højre til `(3,3)`, hvor jeg ender i en blindgyde. Når kaldet går tilbage, nulstiller jeg feltet i `path`, og fra `(3,2)` kan jeg prøve videre til venstre.

I konsollen ender jeg med 13 markerede felter, inklusive start og mål. Det giver 12 skridt, og blindgyden ved `(3,3)` står som `0`. Rækkefølgen betyder noget, fordi jeg stopper ved den første rute, der når målet. Hvis jeg bytter om på retningerne, kan jeg få en anden rute gennem samme labyrint.

## Floyds to markører

På rumstationen har hvert rum en `next`-reference. Jeg sætter begge markører i A og flytter den langsomme ét rum og den hurtige to rum ad gangen. Efter første omgang står de i B og C. Efter tredje omgang står begge i D. Jeg sammenligner selve noderne, så to forskellige rum godt kan hedde A uden at tælle som et møde.

Jeg flytter den langsomme markør tilbage til A og lader den hurtige blive i D. Nu går de begge ét rum ad gangen. Først står de i B og E, og derefter mødes de i C, hvor ringen starter. Det tog to skridt fra A, så halen har længde 2. Når jeg går en omgang fra D tilbage til D, tæller jeg tre skridt, så ringen har længde 3.

![Konsoludskriften viser mødet i D efter tre iterationer og ringens start i C efter yderligere to skridt.](/images/portfolio/floyd-cycle-console.png)

## Når der er en udgang

Jeg ændrer forbindelsen fra E, så den går videre til F. Efter to iterationer står den hurtige markør i E. Den går videre gennem F, rammer `null`, og programmet melder, at der ingen cyklus er. Med fire rum sker det samme. Med fem rum stopper den hurtige markør i det sidste rum, fordi der ikke er en næste forbindelse.

Jeg prøver også med en tom rute, hvor begge markører starter ved `null`. Der er ingen trin at tage. Med ét rum, der peger på sig selv, mødes markørerne efter første iteration. Så er ringens længde 1 og halens længde 0. På ruten fra indgangen gennem to rum med navnet A viser tabellen A i begge kolonner efter første trin. Markørerne står i hver sit rum, og ruten slutter ved det andet A.

## Logbog eller to markører?

I logbogsversionen lægger jeg hvert rum i et `HashSet`. Første gang et rum allerede findes i sættet, er jeg kommet tilbage til starten af ringen. På ruten med en million rum finder begge versioner en hale på 750.000 og en ring på 250.000. Jeg måler med `System.nanoTime()` og bruger medianen af fem kørsler efter to opvarmninger. Jeg opretter ruten før målingen og slår trinvis udskrift fra.

I én kørsel fik jeg 36,63 ms med Floyd og 128,99 ms med logbogen. Tiderne kan svinge fra kørsel til kørsel. Begge bruger O(n) tid, når opslag og indsættelse i sættet i gennemsnit tager konstant tid. Floyd bruger O(1) ekstra plads, fordi antallet af referencer er fast. Logbogen bruger O(n) ekstra plads og gemmer alle en million rum, før den møder et af dem igen.

## Hvad hvis B har to døre?

Med en dør til både C og F bliver jeg nødt til at beslutte, hvilken dør markøren skal tage i B. Floyd regner med, at der er én fast efterfølger fra hvert rum, så markørerne følger samme rute med forskellig fart. Hvis jeg altid vælger døren til C, undersøger jeg kun den rute, mit valg giver. Jeg kan stadig komme ud gennem F, hvis jeg vælger den anden dør.
