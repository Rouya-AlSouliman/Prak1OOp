package fileCreatorsAlSouliman;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteTXTProduct extends ProductAlSouliman{
	
	
private BufferedReader reader;
	
	
	public ConcreteTXTProduct() throws IOException {
	super();
	this.reader = new BufferedReader(new FileReader("Sportverein.txt"));
	
}


	@Override
	public String[] leseAusDatei() throws IOException {
		// TODO Auto-generated method stub
		
		
		String [] ergebniszeile=new String [5];
		String zeile=reader.readLine();
		int i=0;
		while(i < ergebniszeile.length ) {
			ergebniszeile[i]=zeile;
			zeile=reader.readLine();
			i++;
		}
		return ergebniszeile;
	}

	@Override
	public void schliessDatei() throws IOException {
		// TODO Auto-generated method stub
		reader.close();
	}
	
	
	
	
	
	
	
	

}
