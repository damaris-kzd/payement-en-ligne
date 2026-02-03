package org.example;

import java.time.LocalDate;
import java.time.LocalDateTime;

enum  statutFacture{
    NON_PAYE, PARTIRLLE, PAYER
};
enum  statutPayement {
    INITIER, EN_ATTENTE, TERMINER, ECHEC
}
//1) ceation de classe
class  etudiant {
    //2 creation des attributs
    private static int numeroOdre;
    private static String matricule;
    private static String nomComplet;
    private static String numeroTelephone;
    private static String promotion;
    private static String filiere;

// 3 creation du constructeur

    public etudiant(int numeroOdre, String matricule, String numeroTelephone, String nomComplet, String promotion, String filiere) {
        etudiant.filiere = filiere;
        etudiant.nomComplet = nomComplet;
        etudiant.matricule = matricule;
        etudiant.numeroOdre = numeroOdre;
        etudiant.promotion = promotion;
        etudiant.numeroTelephone = numeroTelephone;
    }
    //4 creation du getter et setter
    int getNumeroOdre() {
        return numeroOdre;
    }
    public  void setNumeroOdre(int numeroOdre) {
        etudiant.numeroOdre = numeroOdre;
    }
    String getMatricule() {
        return matricule;
    }
    public void setMatricule(String matricule) {
        etudiant.matricule = matricule;
    }
    String getNomComplet() {
        return nomComplet;
    }
    public void setNomComplet(String nomComplet) {
        etudiant.nomComplet = nomComplet;
    }
    String getNumeroTelephone() {
        return numeroTelephone;
    }
    public void setNumeroTelephone(String numeroTelephone) {
        etudiant.numeroTelephone = numeroTelephone;
    }
    String getPromotion() {
        return promotion;
    }
    public  void setPromotion(String  promotion) {
        etudiant.promotion = promotion;
    }
    String getFiliere() {
        return filiere;
    }
    public  void  setFiliere(String filiere) {
        etudiant.filiere = filiere;
    }


}

class  Facture {
    private static String etudiantId;
    private static String periode;
    private static double montantPayer;
    private static double montantTotal;
   private  static  String id;
   private  static  statutFacture statut;



    public Facture (String etiudiantId, String periode, String id, double montantPayer, double montantTotal,  statutFacture statut ) {
        etudiantId = etiudiantId;
        Facture.periode = periode;
        Facture.montantPayer = montantPayer;
        Facture.montantTotal = montantTotal;
        Facture.statut = statutFacture.NON_PAYE;

        Facture.id =id;
    }

    String getEudiantId() {
        return etudiantId;
    }
    public  void setEudiantId(String  etudiantId) {
        Facture.etudiantId = etudiantId;
    }



    String getPeriode() {
        return periode;
    }
    public  void setPeriode(String periode) {
        Facture.periode = periode;
    }
    double getMontantPayer() {
        return montantPayer;
    }
    public  void setMontantPayer(double montantPayer) {
        etudiantId= etudiantId;
    }
    double getMontantTotal() {
        return montantTotal;
    }
    public  void setMontantTotal(double montantTotal) {
        Facture.montantTotal = montantTotal;
    }
    String getId() {
        return id;
    }
    public  void setId(String id ) {
        Facture.id = id;
    }
    statutFacture getStatut() {
        return statut;
    }
    public  void setStatut(statutFacture statut) {
        Facture.statut = statut;
    }
    public void  appliquerPayement( double montant) {
        montantPayer += montant;
        if (montant <= 0) {
            statut = statutFacture.NON_PAYE;
        }
        else if (montant< montantTotal) {
            statut = statutFacture.PARTIRLLE;
        }
        else {
            statut = statutFacture.PAYER;
        }

    }
}
    class  payement {
        private static String id;
        private  static LocalDateTime date;
        private  static  double montant;
        private  static  String methode;
        private  static   statutPayement statut;
        private  static  String  referencePorvide;
        private static String factureId;

        public  payement( String id, double  montant,  LocalDateTime  date, String methode, String statutFacture, String referencePorvide, String factureId , statutPayement statut   ) {
            payement.id = id;
            payement.montant = montant;
            payement.date = date;
            payement.factureId = factureId;
            payement.referencePorvide = referencePorvide;
            payement.methode = methode;
            payement.statut = statutPayement.INITIER;
        }

        public static double getMontant() {
            return montant;
        }

        public static void setMontant(double montant) {
            payement.montant = montant;
        }

        public static statutPayement getStatut() {
            return statut;
        }

        public static void setStatut(statutPayement statut) {
            payement.statut = statut;
        }

        public static String getReferencePorvide() {
            return referencePorvide;
        }

        public static void setReferencePorvide(String referencePorvide) {
            payement.referencePorvide = referencePorvide;
        }

        public static String getFactureId() {
            return factureId;
        }

        public static void setFactureId(String factureId) {
            payement.factureId = factureId;
        }

        public static String getMethode() {
            return methode;
        }

        public static void setMethode(String methode) {
            payement.methode = methode;
        }

        public static String getId() {
            return id;
        }

        public static void setId(String id) {
            payement.id = id;
        }

        public static LocalDateTime getDate() {
            return date;
        }

        public static void setDate(LocalDateTime date) {
            payement.date = date;
        }
    }
    class payementResquest {
        private static String paimentId;
        private static double montant;
        private static String compte;
         public  payementResquest(String paimentId, double montant, String compte) {
             payementResquest.compte = compte;
             payementResquest.montant = montant;
             payementResquest.paimentId = paimentId;
         }

        public static String getPaimentId() {
            return paimentId;
        }

        public static void setPaimentId(String paimentId) {
            payementResquest.paimentId = paimentId;
        }

        public static double getMontant() {
            return montant;
        }

        public static void setMontant(double montant) {
            payementResquest.montant = montant;
        }

        public static String getCompte() {
            return compte;
        }

        public static void setCompte(String compte) {
            payementResquest.compte = compte;
        }
    }
class payementResultat{
    private  static  statutPayement statut;
    private static  String reference;

    public  payementResultat(statutPayement statut, String reference) {
        payementResultat.reference = reference;
        payementResultat.statut = statutPayement.INITIER;
    }

    public static statutPayement getStatut() {
        return statut;
    }

    public static void setStatut(statutPayement statut) {
        payementResultat.statut = statut;
    }

    public static String getReference() {
        return reference;
    }

    public static void setReference(String reference) {
        payementResultat.reference = reference;
    }
}
public class Main {
    static void main() {

        }
    }
}
