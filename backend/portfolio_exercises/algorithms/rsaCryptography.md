# Portfolioopgave: RSA Encryption in Action

## Formål

I undervisningen har vi arbejdet med RSA, asymmetrisk kryptering, generering af nøgler og de algoritmer, der ligger bag kryptering og dekryptering.
I denne portfolioopgave skal I anvende jeres eksisterende RSA-implementation til at udvikle en mindre, interaktiv og visuel applikation.

Formålet er at omsætte teori og algoritmer til en konkret løsning, hvor brugeren kan interagere med programmet og få en bedre forståelse af, hvordan RSA fungerer.

I skal vælge **EN af følgende to opgaver**.

---

# OPGAVE 1: RSA Secret Messenger

## Case

Alice og Bob ønsker at kommunikere med hinanden uden risiko for, at Eva kan læse deres hemmelige beskeder.

Jeres opgave er at udvikle en applikation, der simulerer denne kommunikation ved hjælp af RSA.

Applikationen skal visualisere, hvordan en besked bevæger sig fra afsender til modtager, og hvad der sker med beskeden undervejs.

## Funktionelle krav

### 1. Generering af nøgler

Bob skal kunne generere et nøglepar bestående af:
- Public key.
- Private key.

Brugeren skal kunne se de værdier, der indgår i genereringen af nøglerne, herunder p, q, n, φ(n), e og d.

### 2. Afsendelse af besked

Alice skal kunne:
- Skrive en hemmelig besked.
- Modtage Bobs public key.
- Kryptere beskeden med Bobs public key.
- Sende den krypterede besked til Bob.

### 3. Eva opsnapper beskeden

Eva skal kunne se den krypterede besked, der sendes mellem Alice og Bob.
Hun har adgang til Bobs public key, men ikke hans private key.
Visualisér forskellen mellem den oprindelige besked og den krypterede besked, som Eva opsnapper.

### 4. Modtagelse og dekryptering

Bob skal kunne:
- Modtage den krypterede besked.
- Dekryptere beskeden med sin private key.
- Se den oprindelige besked.

### 5. Visualisering

Udvikl en brugergrænseflade, hvor Alice, Bob og Eva er visuelt repræsenteret.
Brugeren skal kunne følge processen fra generering af nøgler til modtagelse af den dekrypterede besked.

**PS: I må gerne bruge en LLM til at vibe-code brugergrænsefladen**.

## Ekstra udfordringer (FRIVILLIGT)

- Gør det muligt for både Alice og Bob at sende og modtage beskeder.
- Tilføj animationer, der visualiserer beskedens bevægelse.
- Tilføj en historik over sendte og modtagne beskeder.
- Demonstrér, hvad der sker, hvis Bob forsøger at dekryptere med en forkert privat nøgle.
- Tilføj en trinvis visning af beregningerne bag RSA.

---

# OPGAVE 2: RSA Escape Room

## Case

I er fanget i et digitalt escape room. For at komme ud skal I løse en række udfordringer og finde en hemmelig adgangskode.
Den eneste ledetråd er, at alle udfordringer er relateret til RSA.

Jeres opgave er at udvikle et mindre interaktivt spil, hvor spilleren gennem forskellige niveauer lærer og anvender principperne bag RSA.

## Funktionelle krav

### Level 1: Find the Prime Numbers

Spilleren præsenteres for en række tal og skal vælge to forskellige primtal, p og q.
Programmet skal kontrollere, om de valgte tal er gyldige.
Når spilleren har valgt korrekt, låses næste niveau op.

### Level 2: Generate the Public Key

Spilleren skal nu anvende de valgte primtal til at bestemme:

- n = p × q
- φ(n) = (p − 1) × (q − 1)
- En gyldig værdi for e.

Programmet skal kontrollere, at e opfylder kravene til RSA.
Spilleren skal herefter kunne generere sin public key.

### Level 3: Find the Private Key

Spilleren skal finde værdien d ved hjælp af den modulære inverse.

Programmet skal kontrollere, at:
(e × d) mod φ(n) = 1

Spilleren kan eventuelt få et hint eller anvende en hjælpefunktion til beregningen.
Når den korrekte private key er fundet, låses næste niveau op.

### Level 4: Decrypt the Secret Message

Spilleren modtager en hemmelig besked, som er krypteret med den public key, der blev genereret tidligere.
Ved hjælp af sin private key og jeres RSA-implementation skal spilleren dekryptere beskeden.
Den dekrypterede besked indeholder adgangskoden til det sidste niveau.

### Level 5: Escape the Room

Spilleren skal indtaste den fundne adgangskode.
Hvis adgangskoden er korrekt, åbnes døren, og spillet er gennemført.

## Visualisering

Spillet skal have en visuel brugergrænseflade, hvor spilleren kan:
- Se sit nuværende niveau.
- Interagere med de forskellige udfordringer.
- Modtage feedback på sine svar.
- Se sin progression gennem spillet.
- Se, hvilke niveauer der er låst eller gennemført.
I bestemmer selv spillets visuelle udtryk, tema og fortælling.

**PS: I må gerne bruge en LLM til at vibe-code brugergrænsefladen**.

## Ekstra udfordringer (frivilligt)
- Tilføj et pointsystem.
- Tilføj en timer.
- Tilføj hints til de enkelte niveauer.
- Tilføj forskellige sværhedsgrader.
- Generér nye udfordringer, hver gang spillet startes.
- Tilføj animationer, lyde eller andre spilelementer.

---

# Fælles tekniske krav

Uanset hvilken opgave I vælger, skal følgende krav være opfyldt:
- Genbrug eller videreudvikl jeres eksisterende RSA-implementation i Java.
- Anvend jeres egne algoritmer til de centrale RSA-beregninger.
- Hold algoritmer og brugergrænseflade adskilt.
- Udvikl en visuel og interaktiv brugergrænseflade.
- Test applikationens centrale funktionaliteter.

I bestemmer selv, hvilken teknologi I vil anvende til brugergrænsefladen, eksempelvis en webbaseret løsning.
I må gerne anvende små primtal for at gøre beregningerne overskuelige. Formålet er at demonstrere RSA som algoritme, ikke at udvikle et produktionsklart kryptografisk system.
