package techstore;
import java.util.Scanner;
public class Test {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        stock stock = new stock();
        administrateur gerant =
            new administrateur("Amine", 35, "22111222", stock);
        client client =
            new client("Sami", 22, "55111222");
        stock.ajouterArticle(
            new element("A01", "PC Dell", 1999, 5)
        );
        stock.ajouterArticle(
            new element("A02", "Ecouteur JBL", 129, 10)
        );
        stock.ajouterArticle(
            new element("A03", "Smartphone", 439, 8)
        );
        int choixPrincipal;
        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("0 : Gérant");
            System.out.println("1 : Client");
            System.out.println("2 : Quitter");
            System.out.print("Votre choix : ");
            choixPrincipal = sc.nextInt();
            switch (choixPrincipal) {
                case 0:
                    menuGerant(gerant);
                    break;
                case 1:
                    menuClient(client, stock);
                    break;

                case 2:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        } while (choixPrincipal != 2);
    }
    public static void menuGerant(administrateur gerant) {
        int choix;
        do {
            System.out.println("\n===== MENU GERANT =====");
            System.out.println("0 : Ajouter un article");
            System.out.println("1 : Modifier un article");
            System.out.println("2 : Supprimer un article");
            System.out.println("3 : Afficher le stock");
            System.out.println("4 : Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            switch (choix) {
                case 0:
                    System.out.print("Référence : ");
                    String ref = sc.next();
                    System.out.print("Nom : ");
                    String nom = sc.next();
                    System.out.print("Prix : ");
                    double prix = sc.nextDouble();
                    System.out.print("Quantité : ");
                    int qte = sc.nextInt();
                    if (gerant.ajouterArticle(ref, nom, prix, qte)) {
                        System.out.println("Article ajouté.");
                    } else {
                        System.out.println("Ajout impossible.");
                    }
                    break;
                case 1:
                    System.out.print("Référence : ");
                    ref = sc.next();
                    System.out.print("Nouveau nom : ");
                    nom = sc.next();
                    System.out.print("Nouveau prix : ");
                    prix = sc.nextDouble();
                    System.out.print("Nouvelle quantité : ");
                    qte = sc.nextInt();
                    if (gerant.modifierArticle(ref, nom, prix, qte)) {
                        System.out.println("Article modifié.");
                    } else {
                        System.out.println("Article introuvable ou valeurs invalides.");}
                    break;
                case 2:
                    System.out.print("Référence à supprimer : ");
                    ref = sc.next();
                    if (gerant.supprimerArticle(ref)) {
                        System.out.println("Article supprimé.");
                    } else {
                        System.out.println("Article introuvable.");
                    }
                    break;
                case 3:
                    gerant.afficherStock();
                    break;
                case 4:
                    System.out.println("Retour au menu principal.");
                    break;
                default:
                    System.out.println("Choix invalide.");
            }
        } while (choix != 4);
    }
    public static void menuClient(client client,stock stock) {
        int choix;
        System.out.println("\nBonjour cher/chère client(e)");
        do {
            System.out.println("\n===== MENU CLIENT =====");
            System.out.println("0 : Ajouter un article au panier");
            System.out.println("1 : Consulter mon panier");
            System.out.println("2 : Consulter les articles en stock");
            System.out.println("3 : Mettre à jour la quantité");
            System.out.println("4 : Supprimer un article du panier");
            System.out.println("5 : Finaliser la commande");
            System.out.println("6 : Annuler la commande");
            System.out.println("7 : Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            switch (choix) {
                case 0:
                    System.out.print("Référence : ");
                    String ref = sc.next();
                    System.out.print("Quantité souhaitée : ");
                    int qte = sc.nextInt();
                    if (client.ajouterAuPanier(stock, ref, qte)) {
                        System.out.println("Article ajouté au panier.");
                    } else {
                        System.out.println("Article indisponible ou quantité insuffisante.");}
                    break;
                case 1:
                    client.afficherMonPanier();
                    break;
                case 2:
                    stock.afficherStock();
                    break;
                case 3:
                    System.out.print("Référence : ");
                    ref = sc.next();
                    System.out.print("Nouvelle quantité : ");
                    qte = sc.nextInt();
                    if (client.mettreAjourQuantite(ref, qte)) {
                        System.out.println("Quantité modifiée.");
                    } else {
                        System.out.println("Modification impossible.");}
                    
                    break;
                case 4:
                    System.out.print("Référence : ");
                    ref = sc.next();
                    if (client.supprimerArticle(ref)) {
                        System.out.println("Article supprimé du panier.");
                    } else {
                        System.out.println("Article introuvable.");}
                    
                    break;
                case 5:
                    client.finaliserCommande(stock);
                    break;
                case 6:
                    client.annulerCommande();
                    System.out.println("Panier annulé.");
                    break;
                case 7:
                    System.out.println("Retour au menu principal.");
                    break;
                default:
                    System.out.println("Choix invalide.");}
        } while (choix != 7);}}