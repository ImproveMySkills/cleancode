## Code Smells à identifier

Le code présenté fonctionne, mais il accumule plusieurs défauts de conception qui augmentent la dette technique. Ces problèmes sont appelés **Code Smells** : ils ne sont pas forcément des bugs, mais ils rendent le code plus difficile à comprendre, tester et faire évoluer.

| Code Smell | Description | Impact |
|------------|-------------|---------|
| **Nested Ifs** | Multiples niveaux de conditions imbriquées (`if` dans des `if`). | Augmente la complexité cyclomatique, réduit la lisibilité et complique les tests. |
| **Duplication** | Le calcul de la remise, l'affichage des informations et l'envoi d'e-mail sont dupliqués dans plusieurs branches. | Toute évolution nécessite plusieurs modifications avec un risque d'incohérence. |
| **Magic Numbers** | Les valeurs `0.20` et `0.05` sont utilisées directement dans le code. | Les règles métier sont cachées et difficiles à maintenir. |
| **Violation du SRP** | La même classe gère la validation, le calcul métier, l'affichage et la notification. | La classe possède plusieurs responsabilités et plusieurs raisons de changer. |
| **Mauvaise testabilité** | Utilisation directe de `System.out.println()`. | Les tests unitaires deviennent difficiles à écrire et à automatiser. |
| **Null Checking excessif** | Vérifications répétées de valeurs nulles à plusieurs niveaux. | Le code est verbeux, difficile à lire et masque l'intention métier. |
| **Règles métier codées en dur** | Les pourcentages de remise sont directement intégrés dans l'algorithme. | Les changements métier nécessitent des modifications dans le code source. |
| **Couplage fort** | Le traitement et la notification sont fortement liés. | L'évolution du système de notification impacte directement la logique métier. |
| **Faible réutilisabilité** | Les calculs de remise ne sont pas isolés dans des composants spécialisés. | Le code ne peut pas être facilement réutilisé dans d'autres contextes. |

### Questions d'analyse

1. Quels sont les problèmes les plus critiques dans ce code ?
2. Quels risques apparaissent si une nouvelle catégorie de client est ajoutée ?
3. Que faudrait-il modifier si les taux de remise changeaient tous les mois ?
4. Cette classe respecte-t-elle le principe de responsabilité unique (SRP) ?
5. Comment rendre ce code plus simple à tester ?
6. Quelles parties pourraient être extraites dans des services dédiés ?
7. Comment l'IA (ChatGPT ou Copilot) pourrait-elle aider au refactoring ?
8. Les propositions de refactoring générées par l'IA sont-elles toujours pertinentes ?

### Objectif du refactoring

À l'issue de l'exercice, le code devra être :

- Plus lisible
- Plus maintenable
- Plus facilement testable
- Conforme aux principes SOLID
- Dépourvu de duplication
- Explicite dans ses règles métier
- Plus simple à faire évoluer

> Rappel : un développeur senior ne se contente pas de faire fonctionner le code. Il cherche à réduire le coût futur de maintenance et à préserver la qualité du logiciel à long terme.