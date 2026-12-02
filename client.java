package techstore;
import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
public class client extends personne {
    private ArrayList<element> panier;
    private static int idFacture = 0;
    public client(String nom, int age, String telephone,
                  ArrayList<element> panier) {
        super(nom, age, telephone);
        this.panier = panier;}
    public client(String nom, int age, String telephone) {
        super(nom, age, telephone);
        panier = new ArrayList<element>();}
    public ArrayList<element> getPanier() {
        return panier;}
    public void setPanier(ArrayList<element> panier) {
        this.panier = panier;}
    public element trouverArticle(String reference) {
        for (element e : panier) {
            if (e.getReferenceArticle().equalsIgnoreCase(reference)) {
                return e;}}
        return null;}
    public boolean ajouterAuPanier(stock stock, String reference,
                                   int quantite) {
        element article = stock.trouverArticle(reference);
        if (article == null || quantite <= 0) {
            return false;}
        element articlePanier = trouverArticle(reference);
        int quantiteDejaAjoutee = 0;
        if (articlePanier != null) {
            quantiteDejaAjoutee = articlePanier.getQuantite();}
        if (quantiteDejaAjoutee + quantite > article.getQuantite()) {
            return false; }
        if (articlePanier != null) {
            articlePanier.setQuantite(
                articlePanier.getQuantite() + quantite);}
        else {
            panier.add(new element(
                article.getReferenceArticle(),
                article.getNomArticle(),
                article.getPrixArticle(),
                quantite));}
        return true;}
    public boolean mettreAjourQuantite(String reference,
                                       int nouvelleQuantite) {
        element e = trouverArticle(reference);
        if (e == null || nouvelleQuantite <= 0) {
            return false;}
        e.setQuantite(nouvelleQuantite);
        return true;}
    public boolean supprimerArticle(String reference) {
        element e = trouverArticle(reference);
        if (e != null) {
            panier.remove(e);
            return true;}
        return false;}
    public void annulerCommande() {
        panier.clear();}
    @Override
    public String toString() {
        String resultat = super.toString() + "\nMon panier :\n";
        for (element e : panier) {
            resultat += e.toString() + "\n";}
        return resultat;}
    public void afficherMonPanier() {
        System.out.println(toString());}
    public void afficherStockCroissant(stock stock) {
        stock.afficherCroissant();}
    public void afficherStockDecroissant(stock stock) {
        stock.afficherDecroissant();}
    public double genererFacture() {
        double total = 0;
        String facture =
            "Article\tQuantite\tPrix unitaire\n";
        String path = "factures/";
        String file = path + "Facture_" + idFacture + ".txt";
        try {
            Files.createDirectories(Paths.get(path));
            for (element e : panier) {
                total += e.getPrixArticle() * e.getQuantite();
                facture += e.getReferenceArticle()
                        + "\t" + e.getQuantite()
                        + "\t" + e.getPrixArticle() + "\n";}
            facture += "\n--------------------------\n";
            facture += "Total : " + total;
            BufferedWriter br =
                new BufferedWriter(new FileWriter(file));
            br.write(facture);
            br.close();
            System.out.println("Facture créée : " + file);
            idFacture++;
        } catch (IOException e) {
            System.out.println("Erreur lors de la création de la facture.");
            e.printStackTrace();}
        return total;
    }
    public boolean finaliserCommande(stock stock) {
        if (panier.isEmpty()) {
            System.out.println("Votre panier est vide.");
            return false;}
        for (element e : panier) {
            element articleStock =
                stock.trouverArticle(e.getReferenceArticle());
            if (articleStock == null ||
                articleStock.getQuantite() < e.getQuantite()) {
                System.out.println("Stock insuffisant : "
                                   + e.getReferenceArticle());
                return false;}}
        double total = genererFacture();
        for (element e : panier) {
            element articleStock =
                stock.trouverArticle(e.getReferenceArticle());
            articleStock.setQuantite(
                articleStock.getQuantite() - e.getQuantite());
            if (articleStock.getQuantite() == 0) {
                stock.supprimerArticle(e.getReferenceArticle());}}
        panier.clear();
        System.out.println("Total de votre achat : " + total);
        System.out.println("Commande finalisée avec succès.");
        return true;}}