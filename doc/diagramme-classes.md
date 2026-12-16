# Diagramme de classes

```mermaid
classDiagram
    namespace bowling {
        class PartieMonoJoueur {
            +enregistreLancer(nombreDeQuillesAbattues int) boolean
            +score() int
            +estTerminee() boolean
            +numeroTourCourant() int
            +numeroProchainLancer() int
        }
        class Tour {
            +int numero
            +int boulesLancees
            #int quillesAbattuesLancer1
            #int quillesAbattuesLancer2
            +Tour(numero int, suivant Tour)
            +enregistreLancer(nombreDeQuillesAbattues int) boolean
            +estTermine() boolean
            +estUnStrike() boolean
            +estUnSpare() boolean
            +bonusPourStrike() int
            +bonusPourSpare() int
            +scoreCumule() int
            +toString() String
        }
        class DernierTour {
            #int quillesAbattuesLancer3
            +DernierTour()
        }
    }
    PartieMonoJoueur --> "1" Tour : -tourCourant
    PartieMonoJoueur --> "1" Tour : -premierTour
    PartieMonoJoueur *--> "9" Tour
    PartieMonoJoueur *--> "1" DernierTour
    Tour --> "0..1" Tour : -suivant
    Tour <|-- DernierTour
```
