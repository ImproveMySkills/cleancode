# TP Senior Java
# Refactoring d'un Système de Paiement Marketplace

---

# Contexte

Vous rejoignez une marketplace mettant en relation acheteurs et vendeurs.

L'application de paiement a été développée rapidement afin de répondre à une forte croissance de l'activité.

Au fil des années, de nombreuses fonctionnalités ont été ajoutées sans réelle conception architecturale :

- nouveaux moyens de paiement ;
- nouvelles règles de commission ;
- nouvelles obligations d'audit ;
- nouvelles notifications.

Aujourd'hui le système fonctionne encore mais devient difficile à maintenir.

Les équipes constatent régulièrement :

- des régressions ;
- des bugs lors de l'ajout d'un nouveau PSP ;
- des duplications de logique métier ;
- des difficultés à écrire des tests ;
- des méthodes de plusieurs centaines de lignes ;
- un couplage fort entre les composants.

Votre mission consiste à analyser l'existant puis à le refactorer progressivement afin de rendre l'application maintenable et extensible.

---

# Fonctionnement attendu

Lorsqu'un client effectue un achat :

1. Le paiement est validé.
2. Une commission marketplace est calculée.
3. Le vendeur est crédité.
4. Une notification est envoyée.
5. Une trace d'audit est enregistrée.

---

# Version Legacy

L'application repose actuellement sur une implémentation fortement couplée.

## Modèle existant

### PaymentProvider

```java
public enum PaymentProvider {
    STRIPE,
    PAYPAL
}
```

### SellerType

```java
public enum SellerType {
    STANDARD,
    PREMIUM,
    PARTNER
}
```

### Seller

```java
public class Seller {

    private Long id;
    private String name;
    private String type;

    public Seller(Long id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }
}
```

### Payment

```java
public class Payment {

    private Long id;
    private double amount;
    private String paymentProvider;
    private String customerEmail;
    private Seller seller;

    public Payment(
            Long id,
            double amount,
            String paymentProvider,
            String customerEmail,
            Seller seller) {

        this.id = id;
        this.amount = amount;
        this.paymentProvider = paymentProvider;
        this.customerEmail = customerEmail;
        this.seller = seller;
    }

    public Long getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentProvider() {
        return paymentProvider;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public Seller getSeller() {
        return seller;
    }
}
```

---

## Service Legacy

```java
@Service
public class PaymentService {

    public void processPayment(Payment payment) {

        if (payment.getAmount() <= 0) {
            throw new RuntimeException("Invalid amount");
        }

        double commission = 0;

        if ("STANDARD".equals(payment.getSeller().getType())) {
            commission = payment.getAmount() * 0.10;
        } else if ("PREMIUM".equals(payment.getSeller().getType())) {
            commission = payment.getAmount() * 0.05;
        } else if ("PARTNER".equals(payment.getSeller().getType())) {
            commission = payment.getAmount() * 0.02;
        }

        System.out.println("Commission = " + commission);

        if ("STRIPE".equals(payment.getPaymentProvider())) {

            System.out.println("Connecting to Stripe");

            if (payment.getAmount() > 10000) {
                System.out.println("Fraud control");
            }

            System.out.println("Charging Stripe");

            System.out.println("Audit : Stripe payment accepted");

        } else if ("PAYPAL".equals(payment.getPaymentProvider())) {

            System.out.println("Connecting to Paypal");

            if (payment.getAmount() > 10000) {
                System.out.println("Fraud control");
            }

            System.out.println("Charging Paypal");

            System.out.println("Audit : Paypal payment accepted");
        }

        System.out.println(
                "Sending email to "
                        + payment.getCustomerEmail());

        System.out.println(
                "Audit : Notification sent");
    }
}
```

---

## Point d'entrée

```java
@SpringBootApplication
public class MarketplaceApplication
        implements CommandLineRunner {

    private final PaymentService paymentService;

    public MarketplaceApplication(
            PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public static void main(String[] args) {
        SpringApplication.run(
                MarketplaceApplication.class,
                args);
    }

    @Override
    public void run(String... args) {

        Seller seller =
                new Seller(
                        1L,
                        "Tech Store",
                        "PREMIUM");

        Payment payment =
                new Payment(
                        1L,
                        1000,
                        "STRIPE",
                        "customer@mail.com",
                        seller);

        paymentService.processPayment(payment);
    }
}
```

---

# Évolution du besoin

La direction prévoit plusieurs évolutions.

## Nouveaux PSP

Le système devra supporter :

- Stripe
- Paypal
- Adyen
- Amazon Pay

---

## Règles de commission

| Type vendeur | Commission |
|--------------|------------|
| STANDARD | 10 % |
| PREMIUM | 5 % |
| PARTNER | 2 % |

---

## Notifications

Aujourd'hui :

- Email

Demain :

- SMS
- Push Notification

---

## Audit

Toutes les opérations doivent être historisées :

- paiement accepté ;
- paiement refusé ;
- commission calculée ;
- notification envoyée.

---

# Analyse de l'Existant

## Question 1

Identifier les violations de :

- SRP
- OCP
- DIP
- DRY
- KISS

---

## Question 2

Quels problèmes apparaîtront lors de l'ajout :

- d'Adyen ;
- d'Amazon Pay ;
- du SMS ;
- des notifications Push ?

---

## Question 3

Combien d'endroits doivent être modifiés pour :

- changer une commission ;
- remplacer Stripe ;
- modifier l'audit ;
- remplacer l'e-mail par du SMS ?

---

# Travail de Refactoring

## Étape 1

Refactorer le modèle métier.

Créer :

- Payment
- Seller
- Commission
- AuditLog

---

## Étape 2

Supprimer les String métiers.

Objectif :

- utiliser des Enum ;
- limiter les erreurs ;
- améliorer la lisibilité.

---

## Étape 3

Supprimer les if/else de calcul des commissions.

Objectif :

Ajouter un nouveau type de vendeur sans modifier le code existant.

---

## Étape 4

Supprimer les if/else liés aux PSP.

Objectif :

Ajouter un nouveau PSP sans modifier le cas d'usage.

---

## Étape 5

Introduire des Ports.

```java
public interface PaymentGateway {
    void process(Payment payment);
}

public interface NotificationPort {
    void notifyCustomer(String email);
}

public interface AuditPort {
    void save(AuditLog log);
}
```

---

## Étape 6

Créer les Adapters.

- StripeAdapter
- PaypalAdapter
- EmailAdapter
- AuditDatabaseAdapter

---

## Étape 7

Introduire un Factory Pattern.

Objectif :

Sélectionner dynamiquement le PSP.

---

## Étape 8

Introduire un Strategy Pattern.

Objectif :

Externaliser les règles de commission.

---

## Étape 9

Créer le cas d'usage.

```java
PaymentUseCase
```

Le cas d'usage ne doit connaître :

- ni Stripe ;
- ni Paypal ;
- ni Email ;
- ni JPA ;
- ni H2.

---

## Étape 10

Ajouter les tests.

### Tests unitaires

- calcul commission ;
- validation paiement ;
- sélection PSP ;
- notification.

### Tests d'intégration

- Spring Boot ;
- H2.

### Bonus

- Testcontainers.

---

# Questions d'Architecture

## 1

Pourquoi cette implémentation viole-t-elle SRP ?

---

## 2

Pourquoi l'ajout d'Adyen viole-t-il OCP ?

---

## 3

Pourquoi PaymentUseCase ne doit-il pas instancier StripeAdapter ?

---

## 4

Quelle dépendance faut-il inverser pour respecter DIP ?

---

## 5

Pourquoi les règles de commission appartiennent-elles au domaine ?

---

## 6

Quels tests doivent rester verts après l'ajout d'un nouveau PSP ?

---

# Objectif Final

À l'issue du refactoring, l'application devra respecter :

- SRP
- OCP
- LSP
- ISP
- DIP
- DRY
- KISS

et mettre en œuvre :

- Hexagonal Architecture
- Strategy Pattern
- Factory Pattern
- Adapter Pattern
- Spring Boot
- Spring Data JPA
- H2
- JUnit 5
- Mockito

avec une architecture comparable à :

```text
domain
├── model
├── service
├── strategy
├── factory

application
├── usecase

ports
├── out

adapters
├── payment
├── notification
├── persistence

infrastructure
├── config
```