package pack1;

public class Article implements Produit{
	public String nom;
	public double prixAchat;
	public double prixVente;
	public float qteEnStock;
	
	public Article(String nom,double prixAchat,double prixVente,float qteEnStock)throws MauvaisCommercant{
		this.nom=nom;
		this.qteEnStock=qteEnStock;
		if(prixAchat>prixVente) {
			throw new MauvaisCommercant();
		}
		else {
			this.prixAchat=prixAchat;
			this.prixVente=prixVente;
		}
		
	}

	public void vendre(double qte) throws QteStockException, StockMinimalAtteint {
		if(qte>qteEnStock) {
			throw new QteStockException();//constructeur
		}
		qteEnStock-=qte;
		if(qteEnStock<qteminstock) {
			throw new StockMinimalAtteint();
		}

	}
}
