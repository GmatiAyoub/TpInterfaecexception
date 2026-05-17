package pack1;

public class ClassPrincipale {
	public static void main(String args[]) {
		try {
			Article Pc=new Article("DELL",950,1200,5);
			Pc.vendre(9);
		}
		catch(MauvaisCommercant m) {
			m.attention();
		}
		catch(QteStockException q) {
			q.message();
		}
		catch(StockMinimalAtteint s) {
			s.alerte();
		}
	}
}
