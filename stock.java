package techstore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
public class stock {
    private ArrayList<element> articleList;
    public stock() {
        articleList = new ArrayList<element>();}
    public stock(ArrayList<element> articleList) {
        this.articleList = articleList;}
    public ArrayList<element> getArticleList() {
        return articleList;}
    public void setArticleList(ArrayList<element> articleList) {
        this.articleList = articleList;}
    public int getArticleNb() {
        return articleList.size();}
    public element trouverArticle(String reference) {
        for (element e : articleList) {
            if (e.getReferenceArticle().equalsIgnoreCase(reference)) {
                return e;}}
        return null;}
    public boolean ajouterArticle(element e) {
        if (e == null || trouverArticle(e.getReferenceArticle()) != null) {
            return false;}
        articleList.add(e);
        return true;}
    public boolean supprimerArticle(String reference) {
        element e = trouverArticle(reference);
        if (e != null) {
            articleList.remove(e);
            return true;}
        return false;}
    public String toString(element[] articleTable) {
        String articleDescription = "";
        for (int i = 0; i < articleTable.length; i++) {
            articleDescription += articleTable[i].toString() + "\n";}
        return articleDescription;}
    public element[] filtrerPrix() {
        element[] articleTable =
            articleList.toArray(new element[0]);
        Arrays.sort(articleTable, new SortbyPrice());
        return articleTable;}
    public void afficherCroissant() {
        element[] articleTable = filtrerPrix();
        System.out.println(toString(articleTable));}
    public void afficherDecroissant() {
        element[] articleTable = filtrerPrix();
        Arrays.sort(
            articleTable,
            Collections.reverseOrder(new SortbyPrice()));
        System.out.println(toString(articleTable));}
    public void afficherStock() {
        for (element e : articleList) {
            System.out.println(e);}}}