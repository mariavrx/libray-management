# Library Management – Deployment Guide

Το project είναι μια  εφαρμογή σε **Spring Boot (Java 21)** 
με βάση δεδομένων **PostgreSQL**, η οποία γίνεται deploy μέσω **Docker Compose**.
Για το frontend χρησιμοποιείται το Thymeleaf.
---

## Τεχνολογίες
- Java 21
- Spring Boot
- Maven
- PostgreSQL
- Docker & Docker Compose

---

## Προαπαιτούμενα
Για να τρέξει η εφαρμογή απαιτούνται:
- Docker
- Docker Compose (v2)

Έλεγχος εγκατάστασης:
```bash
docker --version
docker compose version
```

---

## Βήματα Ανάπτυξης
1. Κλωνοποίηση του αποθετηρίου:
       ```bash
       git clone <repository_url>
       cd library-management
       ```
   
2. Docker Compose:
   - Βεβαιωθείτε ότι το αρχείο `docker-compose.yml` βρσκεται στον φάκελο της εργασίας.
   - Τρέξτε την εντολή για να ξεκινήσετε την εφαρμογή:
     ```bash
     docker compose up -d --build
     ```

3. Πρόσβαση στην Εφαρμογή:
   - Η εφαρμογή θα είναι προσβάσιμη στο: `http://localhost:8085`
   - Υπαρχούν 3 προκαθορισμένοι χρήστες:
     - Admin: `admin` / `admin123` (για διαχείριση βιβλίων και συγγραφέων)
     - Librarian: `librarian` / `librarian123` (παρόμοιες δικαιοδοσίες με τον Admin)
     - Member: `user` / `user123` (δυνατότητα για προβολή βιβλίων και συγγραφέων)
        

4. Τερματισμός της Εφαρμογής:
    - Για να σταματήσετε την εφαρμογή, εκτελέστε:
      ```bash
      docker compose down
      ```
    - Αυτό θα τερματίσει τα κοντέινερ, αλλά θα διατηρήσει τα δεδομένα της βάσης.
      Αν θέλετε να ξεκινήσετε ξανά την εφαρμογή, απλά εκτελέστε ξανά την εντολή:
      ```bash
      docker compose up -d
        ```

5. Καθαρισμός Δεδομένων:
    - Για να αφαιρέσετε όλα τα δεδομένα της βάσης μαζί με τον τερματισμό της εφαρμογής, εκτελέστε:
      ```bash
      docker compose down -v
      ```
    - Σε αυτή την περίπτωση, αν θέλετε να ξεκινήσετε ξανά την εφαρμογή, θα χρειαστεί να δημιουργηθούν εκ νέου οι πίνακες και τα δεδομένα.
    - Αυτό μπορεί να γίνει με την εκτέλεση της εντολής:
      ```bash
      docker compose up -d --build
      ```


      


