Der er brugt en container af en art til at gemme referencerne til de forskellige strategi instanser.
De instanser (af strategi klasserne) (der oprettes og gemmes i Springs IoC-container i forbindelse med Constructor Dependency Injection), bliver også gemt en reference til i et hashmap i ValidationStrategyContainer.

Måden det blev gjort på krævede en constant (final String) og ville ikke umiddelbart fungere med Enum, så listen i drop down er endt med at blive "hardcoded", da en liste af Enums ikke kunne hentes.

Jeg kunne ikke finde ud af hvordan man fik den globale exceptionhandler til at returnere error.html filen og bliver derfor kun brugt ved forkerte sidekald (i.e. localhost:8080/woeijfieujfo).

Jeg fik desværre ikke lavet UnitTests, jeg kunne dog ikke lige overskue hvordan jeg ville oprette instanser (af service og strategier) i -Test klasserne med måden jeg har sat Dependency Injection på.
Jeg ved heller ikke lige hvordan man tester void metoder, jeg har stødt på en klasse/dependency kaldet Mockito, men jeg ved ikke om man må bruge den?
