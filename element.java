package techstore;
public class element {
    private String referenceArticle;
    private String nomArticle;
    private double prixArticle;
    private int quantite;
    public element(String referenceArticle, String nomArticle,
                   double prixArticle, int quantite) {
        this.referenceArticle = referenceArticle;
        this.nomArticle = nomArticle;
        this.prixArticle = prixArticle;
        this.quantite = quantite;}
    public String getReferenceArticle() {
        return referenceArticle;}
    public void setReferenceArticle(String referenceArticle) {
        this.referenceArticle = referenceArticle;}
    public String getNomArticle() {
        return nomArticle;}
    public void setNomArticle(String nomArticle) {
        this.nomArticle = nomArticle;}
    public double getPrixArticle() {
        return prixArticle;}
    public void setPrixArticle(double prixArticle) {
        this.prixArticle = prixArticle;}
    public int getQuantite() {
        return quantite;}
    public void setQuantite(int quantite) {
        this.quantite = quantite;}
    @Override
    public String toString() {
        return "Référence : " + referenceArticle +
               " | Nom : " + nomArticle +
               " | Prix : " + prixArticle +
               " | Quantité : " + quantite;}}