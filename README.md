# TP 5 – Activité 5-1 : Service de conversion de devise (Java RMI)

**Matière :** Développement d'Applications Réparties — LSI 3 — FSS 2026/2027
**Étudiant(e) :** _NomPrénom_  
**Enseignante des TPs :** Zeineb DAOUD

---

## 1. Objectif

Concevoir une application répartie client/serveur avec **Java RMI** : le serveur expose un service distant qui convertit un montant en **euros** vers le **dinar tunisien**, et le client l'invoque à distance.

## 2. Structure du dépôt

```
votreNomPrenom_LSI3_DevAppReparties/
├── conversionClient.jar          ← JAR exporté (interface IConversion uniquement)
├── RMIConversion_Server/
│   └── src/
│       ├── rmiService/
│       │   ├── IConversion.java       (interface distante)
│       │   └── ConversionImpl.java    (implémentation)
│       └── rmiServer/
│           └── ConversionServer.java  (annuaire + publication)
├── RMIConversion_Client/
│   ├── lib/conversionClient.jar  (ajouté au Classpath)
│   └── src/rmiClient/
│       └── ConversionClient.java      (lookup + invocation)
└── captures/                     (captures d'écran)
```

Les deux dossiers sont des projets Eclipse (`.project`, `.classpath`) : **File → Import → Existing Projects into Workspace**.

---

## 3. Étapes réalisées

### Étape 1 – Préparation de l'espace de travail
Création du répertoire `votreNomPrenom_LSI3_DevAppReparties` contenant les deux projets.

### Étape 2 – Développement du serveur (`RMIConversion_Server`)

| Élément | Rôle |
|---|---|
| `rmiService.IConversion` | Interface distante qui hérite de `java.rmi.Remote` ; `double convertirMontant(double mt) throws RemoteException` |
| `rmiService.ConversionImpl` | Hérite de `UnicastRemoteObject` (exportation automatique de l'objet) ; taux utilisé : **1 EUR = 3.40 TND** |
| `rmiServer.ConversionServer` | i. `LocateRegistry.createRegistry(1099)` · ii. `new ConversionImpl()` · iii. `Naming.rebind("rmi://localhost:1099/CONV", od)` |

![Structure du serveur](captures/01_structure_serveur.png)

### Étape 3 – Développement du client (`RMIConversion_Client`)

1. Export depuis le serveur du package `rmiService` **avec seulement `IConversion`** (sans `ConversionImpl`) → `conversionClient.jar`.
2. Ajout du JAR au Classpath du client : *Properties → Java Build Path → Libraries → Classpath → Add External JARs…* (le JAR est aussi copié dans `lib/` pour que le projet s'importe directement).
3. `rmiClient.ConversionClient` : `Naming.lookup("rmi://localhost:1099/CONV")` puis `convertirMontant(500)`.

![Contenu du JAR client](captures/03_jar_client.png)
![Structure du client](captures/02_structure_client.png)

### Étape 4 – Exécution

1. Lancer `ConversionServer` (Run As → Java Application).
2. Lancer `ConversionClient`.

**Console du serveur :**

![Exécution serveur](captures/04_execution_serveur.png)

**Console du client :** 500 EUR = 1700.0 TND

![Exécution client](captures/05_execution_client.png)

### Étape 5 – Dépôt
Projet poussé sur GitHub ; lien déposé sur la plateforme ENT.

```bash
git init
git add .
git commit -m "TP5 Activité 5-1 : service de conversion RMI"
git branch -M main
git remote add origin https://github.com/<utilisateur>/<depot>.git
git push -u origin main
```

---

## 4. Exécution en ligne de commande (sans IDE)

```bash
# Serveur
javac -d RMIConversion_Server/bin $(find RMIConversion_Server/src -name "*.java")
java -cp RMIConversion_Server/bin rmiServer.ConversionServer

# Client (dans un autre terminal)
javac -cp conversionClient.jar -d RMIConversion_Client/bin RMIConversion_Client/src/rmiClient/ConversionClient.java
java -cp RMIConversion_Client/bin:conversionClient.jar rmiClient.ConversionClient
# (Windows : remplacer ':' par ';')
```

---

## 5. Synthèse

- **RMI** permet d'appeler une méthode d'un objet situé dans une autre JVM comme s'il était local. Le client ne manipule qu'un **stub** (proxy) qui sérialise les paramètres, les envoie au serveur et récupère le résultat.
- Le cycle de vie d'un service distant suit quatre étapes : **définition de l'interface** (`extends Remote`, méthodes `throws RemoteException`), **implémentation** (`UnicastRemoteObject`), **enregistrement** dans l'annuaire **RMIRegistry** (`createRegistry` + `Naming.rebind`) et **invocation** par le client (`Naming.lookup`).
- Le client ne dépend que de l'**interface** : c'est pourquoi le JAR exporté ne contient pas `ConversionImpl`. Le code métier reste sur le serveur et peut évoluer sans modifier le client.
- Le serveur doit être démarré **avant** le client, sinon le `lookup` échoue (`ConnectException` / `NotBoundException`).
