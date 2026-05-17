package pack1;

public interface Produit {
	public double qteminstock=15;
	public void vendre (double qte)throws QteStockException,StockMinimalAtteint;
}
