package techstore;
public class administrateur extends personne {
    private stock stock;
    public administrateur(String nom, int age, String telephone) {
        super(nom, age, telephone);
        stock = new stock();}
    public administrateur(String nom, int age,
                          String telephone, stock stock) {
        super(nom, age, telephone);
        this.stock = stock;}
    public stock getStock() {
        return stock;}
    public void setStock(stock stock) {
        this.stock = stock;}
    public boolean ajouterArticle(String reference, String nom,
                                  double prix, int quantite) {
        if (prix <= 0 || quantite <= 0) {
            return false;}
        element e = new element(reference, nom, prix, quantite);
        return stock.ajouterArticle(e);}
    public boolean modifierArticle(String reference, String nom,
                                   double prix, int quantite) {
        element e = stock.trouverArticle(reference);
        if (e == null || prix <= 0 || quantite < 0) {
            return false;}
        e.setNomArticle(nom);
        e.setPrixArticle(prix);
        e.setQuantite(quantite);
        return true;}
    public boolean supprimerArticle(String reference) {
        return stock.supprimerArticle(reference);}
    public void afficherStock() {
        stock.afficherStock();}
    @Override
    public String toString() {
        return super.toString() +
               "\nStock :\n" + stock.toString(stock.filtrerPrix());
    }
}
