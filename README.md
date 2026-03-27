Der er brugt en container af en art til at gemme referencerne til de forskellige strategi instanser.
De instanser (af strategi klasserne) (der oprettes og gemmes i Springs IoC-container i forbindelse med Constructor Dependency Injection), bliver også gemt en reference til i et hashmap i ValidationStrategyContainer.

Måden det blev gjort på krævede en constant (final String) og ville ikke umiddelbart fungere med Enum, så listen i drop down er endt med at blive "hardcoded", da en liste af Enums ikke kunne hentes.
