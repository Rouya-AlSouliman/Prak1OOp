package fileCreatorsAlSouliman;

import java.io.IOException;

public abstract class ProductAlSouliman {
	
	
	public abstract String []  leseAusDatei() throws IOException; 
	
	public abstract void schliessDatei() throws IOException;

}
