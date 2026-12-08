# TP Senior Java - Marketplace de Paiement

## Contexte

Vous rejoignez l'équipe technique d'une marketplace mettant en relation
des vendeurs et des acheteurs.

Lorsqu'un client effectue un achat, plusieurs traitements doivent être exécutés :

1. Validation du paiement
2. Calcul de la commission de la marketplace
3. Crédit du vendeur
4. Envoi d'une notification au client
5. Journalisation de l'opération pour audit

La première version de l'application a été développée rapidement.

Aujourd'hui, le système est devenu difficile à maintenir :

- méthode de plusieurs centaines de lignes ;
- duplication de code ;
- dépendances fortes ;
- absence de tests ;
- ajout complexe de nouveaux moyens de paiement.

---

## Nouvelles exigences

### Moyens de paiement

Le système doit supporter :

- Stripe
- PayPal

À court terme :

- Adyen
- Amazon Pay

---

### Commission

La commission dépend du type de vendeur.

| Type | Commission |
|--------|--------|
| STANDARD | 10% |
| PREMIUM | 5% |
| PARTNER | 2% |

---

### Notification

Après validation du paiement :

- email envoyé au client ;
- possibilité future d'ajouter SMS ou Push Notification.

---

### Audit

Toutes les opérations doivent être historisées.

Exemples :

- paiement accepté ;
- paiement refusé ;
- commission calculée ;
- notification envoyée.

---

## Travail demandé

### Étape 1

Identifier les violations :

- SRP
- OCP
- DIP
- DRY
- KISS

---

### Étape 2

Concevoir une architecture respectant :

- SOLID
- Hexagonal Architecture
- Testabilité
- Extensibilité

---

### Étape 3

Implémenter les composants suivants.

#### Domaine

- Payment
- Seller
- Commission

#### Application

- PaymentUseCase

#### Ports

- PaymentGateway
- NotificationPort
- AuditPort

#### Adapters

- StripeAdapter
- PaypalAdapter
- EmailAdapter
- AuditDatabaseAdapter

---

### Étape 4

Ajouter les tests :

- unitaires
- intégration Spring Boot

---

## Architecture cible

```text
domain
├── Payment
├── Seller
├── Commission

application
├── PaymentUseCase

ports
├── PaymentGateway
├── NotificationPort
├── AuditPort

adapters
├── StripeAdapter
├── PaypalAdapter
├── EmailAdapter
├── AuditDatabaseAdapter
```

---

## Notions visées

### SOLID

- SRP
- OCP
- LSP
- ISP
- DIP

### Design Patterns

- Strategy
- Factory
- Adapter

### Architecture

- Hexagonal Architecture
- Domain Services

### Spring

- Spring Boot
- Spring Data JPA
- H2

### Qualité

- JUnit 5
- Mockito
- Testcontainers (bonus)

---

## Questions

1. Comment ajouter Adyen sans modifier le Cas d'Usage ?
2. Où doit se trouver la règle de calcul des commissions ?
3. Pourquoi PaymentUseCase ne doit-il pas connaître Stripe ?
4. Que se passe-t-il si demain l'e-mail est remplacé par une notification Push ?
5. Quels tests doivent rester valides après ajout d'un nouveau PSP ?

# Arborescence du projet Marketplace

```text
src/main/java/com/company/marketplace
│
├── MarketplaceApplication.java
│
├── domain
│   │
│   ├── model
│   │   ├── Payment.java
│   │   ├── Seller.java
│   │   ├── SellerType.java
│   │   ├── Commission.java
│   │   ├── PaymentProvider.java
│   │   └── AuditLog.java
│   │
│   ├── service
│   │   └── CommissionCalculator.java
│   │
│   ├── strategy
│   │   ├── CommissionStrategy.java
│   │   ├── StandardCommissionStrategy.java
│   │   ├── PremiumCommissionStrategy.java
│   │   └── PartnerCommissionStrategy.java
│   │
│   └── factory
│       └── CommissionStrategyFactory.java
│
├── application
│   │
│   └── usecase
│       └── PaymentUseCase.java
│
├── ports
│   │
│   └── out
│       ├── AuditPort.java
│       ├── NotificationPort.java
│       └── PaymentGateway.java
│
├── adapters
│   │
│   └── out
│       │
│       ├── payment
│       │   ├── PaypalAdapter.java
│       │   ├── StripeAdapter.java
│       │   └── PaymentGatewayFactory.java
│       │
│       ├── notification
│       │   └── EmailAdapter.java
│       │
│       └── persistence
│           │
│           └── audit
│               ├── AuditEntity.java
│               ├── AuditMapper.java
│               ├── AuditRepository.java
│               └── AuditDatabaseAdapter.java
│
└── infrastructure
    │
    └── config
        └── MarketplaceConfiguration.java
```

## Couche Domain

### Modèles métier

- `Payment` : paiement effectué par un acheteur.
- `Seller` : vendeur recevant le paiement.
- `SellerType` : STANDARD, PREMIUM, PARTNER.
- `Commission` : montant pré