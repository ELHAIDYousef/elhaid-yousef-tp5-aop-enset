# TP5 — Programmation orientée aspect (AspectJ + Spring AOP)

Activité pratique N°5 — ENSET, GLSID, Pr. Mohamed YOUSSFI. Auteur : Yousef ELHAID.

Le sujet demande un rapport sur la programmation orientée aspect avec **AspectJ** et **Spring AOP**. Ce dépôt reproduit, dans l'ordre, les exemples des 3 vidéos du professeur :

| Vidéo | Contenu | Module |
|---|---|---|
| Part 3 — Implementation with AspectJ | `FirstAspect` (syntaxe `.aj`), `SecondAspect` (syntaxe classe), `before` / `after` puis `around` | `aop-aspectj` |
| Part 4 — AspectJ User case | application bancaire, journalisation, patch de retrait, sécurité | `aop-aspectj` |
| Part 5 — Spring AOP | proxy dynamique, `@Log`, `SecurityContext`, `@SecuredByAspect`, `MyConfig` | `aop-spring` |

## Structure

```
pom.xml                    parent (modules aop-aspectj, aop-spring)
aop-aspectj/               tissage à la compilation (ajc via aspectj-maven-plugin)
  ma.enset.test            Application (démo main), BanqueApplication (banque console)
  ma.enset.util            Clavier (un seul Scanner partagé)
  ma.enset.metier          Compte, IMetierBanque, MetierBanqueImpl
  ma.enset.aspects         FirstAspect.aj, SecondAspect, LoggingAspect, PatchRetraitAspect, SecurityAspect
aop-spring/                tissage à l'exécution (proxy)
  ma.enset                 Application
  ma.enset.config          MyConfig
  ma.enset.service         IMetier, MetierImpl, SecurityContext
  ma.enset.aspects         LogAspect, Log, SecuredByAspect, AuthorizationAspect
```

## Aspects

| Aspect | Advice | Pointcut | Rôle |
|---|---|---|---|
| `FirstAspect` (.aj) | `around` + `proceed()` | `execution(* ma.enset.test.Application.main(..))` | entoure `main` (syntaxe AspectJ) |
| `SecondAspect` | `@Around` | même pointcut | entoure `main` (syntaxe classe) ; à l'extérieur de `FirstAspect` |
| `LoggingAspect` | `@Around` | `execution(* ma.enset.metier.MetierBanqueImpl.*(..))` | journalise appels, exceptions et durée dans `log.xml` |
| `PatchRetraitAspect` | `@Around` | `execution(* ...MetierBanqueImpl.retirer(..)) && args(code, montant)` | refuse un retrait si le solde est insuffisant |
| `SecurityAspect` | `@Around` | `execution(* ma.enset.test.BanqueApplication.start(..))` | login (`root` / `1234`) avant le démarrage |
| `LogAspect` (Spring) | `@Around` | `@annotation(ma.enset.aspects.Log)` | journalise et mesure la durée (`@Order(2)`) |
| `AuthorizationAspect` (Spring) | `@Around` | `@annotation(securedByAspect)` | contrôle les rôles de `@SecuredByAspect` (`@Order(1)`) |

## Vidéo → ce projet

| Vidéo (2020) | Ce projet | Pourquoi |
|---|---|---|
| Java 8, AspectJ 1.9.6 | Java 21, AspectJ 1.9.22.1 | JDK utilisé ; versions déjà éprouvées |
| IntelliJ : facette AspectJ + `ajc` réglé à la main | plugin Maven `dev.aspectj:aspectj-maven-plugin` | tissage à chaque `mvn compile` |
| Deux projets séparés | un dépôt, parent Maven + 2 modules | une seule fenêtre IntelliJ |
| Spring 5 | Spring 6.2.12 (`spring-context`, `spring-aspects`) | autres modules par dépendance transitive |
| `@EnableAspectJAutoProxy` sur chaque aspect | une seule fois, sur la configuration | une fois suffit |
| Ordre des aspects non fixé | `@DeclarePrecedence`, `@Order` | sortie stable |
| Deux `Scanner` sur `System.in` | un seul `Scanner` partagé (`Clavier`) | la saisie ne se perd pas si l'entrée est redirigée |
| `log.xml` parfois sans `</log>` | handler fermé à l'arrêt de la JVM | XML complet |
| Messages en anglais | messages en français | règle du projet |

## Diagrammes

Partie A — deux aspects autour de `main` :
```mermaid
flowchart LR
    S[SecondAspect avant] --> F[FirstAspect avant] --> M[main] --> F2[FirstAspect après] --> S2[SecondAspect après]
```

Partie B — banque :
```mermaid
flowchart LR
    U[BanqueApplication.start] --> SEC[SecurityAspect login]
    SEC --> APP[menu v / r]
    APP --> LOG[LoggingAspect] --> PAT[PatchRetraitAspect] --> M[MetierBanqueImpl]
```

Partie C — Spring AOP :
```mermaid
flowchart LR
    A[Application] --> P[Proxy JDK]
    P --> AUTH[AuthorizationAspect] --> LOG[LogAspect] --> M[MetierImpl]
```

## Lancer

Toujours avec Maven, depuis la racine (le bouton Run d'IntelliJ compile avec `javac` et ne tisse pas les aspects).

| Programme | Commande |
|---|---|
| Démo des 2 syntaxes | `mvn -q -pl aop-aspectj compile exec:java -Dexec.mainClass=ma.enset.test.Application` |
| Banque | `mvn -q -pl aop-aspectj compile exec:java -Dexec.mainClass=ma.enset.test.BanqueApplication` |
| Spring AOP | `mvn -q -pl aop-spring compile exec:java -Dexec.mainClass=ma.enset.Application -Dexec.args="root 1234 USER ADMIN"` |

Saisie de la banque, dans l'ordre : `root`, `1234`, `1`, `9000`, `v`, `1000`, `r`, `20000`, `r`, `4000`, `quitter`.
Résultat : solde 10000.0, retrait de 20000 refusé (« Solde insuffisant »), retrait de 4000 → 6000.0. Le journal est écrit dans `log.xml`.

Jeux d'arguments Spring : `"root 1234 USER ADMIN"` (tout passe), `"root 1234 USER"` (`compute()` refusée, 403), `"root 1234 ADMIN"` (tout passe), `"toto 0000"` (authentification refusée).
