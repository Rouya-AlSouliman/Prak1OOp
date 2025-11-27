package fileCreatorsAlSouliman;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ConcreteCSVProduct extends ProductAlSouliman{

	
	private BufferedReader reader;
	
	
	public ConcreteCSVProduct() throws IOException {
		super();
		this.reader = new BufferedReader(new FileReader("Sportverein.csv"));
		
	}

	@Override
	public String[] leseAusDatei() throws IOException {
		// TODO Auto-generated method stub
		String [] zeile=reader.readLine().split(";");
		return zeile;
	}

	@Override
	public void schliessDatei() throws IOException {
		// TODO Auto-generated method stub
		reader.close();
	} 
	
	
	
	
	
	
	
	
}
