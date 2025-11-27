package business;

import java.io.BufferedReader;

import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import fileCreatorsAlSouliman.ConcreteCSVCreator;
import fileCreatorsAlSouliman.ConcreteTXTCreator;

import fileCreatorsAlSouliman.CreatorAlSouliman;
import fileCreatorsAlSouliman.ProductAlSouliman;
import ownUtil.Observable;
import ownUtil.Observer;

public class SportvereinModel implements Observable  {
	
	
	ArrayList<Observer> liste= new ArrayList();
	
	
	private static SportvereinModel instanz;
	
	private SportvereinModel() {
		
	}
	 public static SportvereinModel getInstnace() {
		 
		 if(instanz ==null) {
			instanz= new SportvereinModel();
		 }
		 return instanz;
	 }
	
	
	private Sportverein sportverein;

	public Sportverein getSportverein() {
		return sportverein;
	}

	public void setSportverein(Sportverein sportverein) {
		this.sportverein = sportverein;
		notifyObservers();
	}
	
	
	 public void leseAusDatei(String typ) throws IOException{
		 
		 
		 CreatorAlSouliman creator=null;
		 if(typ.equals("csv")) {
			 creator= new ConcreteCSVCreator();
		 }
		 else {
			 creator=new ConcreteTXTCreator();
		 }
		 ProductAlSouliman product=creator.factoryMethode();
		 
	      			String[] zeile = product.leseAusDatei();
	      			this.sportverein = new Sportverein(zeile[0], 
	      				zeile[1], 
	      				Integer.parseInt(zeile[2]), 
	      				Integer.parseInt(zeile[3]), 
	      				zeile[4].split("_"));
	      				product.schliessDatei();
	      				 notifyObservers();
	      	  
		}
	 
			
		public void schreibeSportvereineInCsvDatei() throws IOException{
		
				BufferedWriter aus 
					= new BufferedWriter(new FileWriter("SportvereineAusgabe.csv", true));
				aus.write(sportverein.gibSportvereinZurueck(';'));
				aus.close();
				 
	   	
			
		}
		@Override
		public void addObserver(Observer obs) {
			liste.add(obs);
			
		}
		@Override
		public void removeObserver(Observer obs) {
			// TODO Auto-generated method stub
			liste.remove(obs);
			
		}
		@Override
		public void notifyObservers() {
			// TODO Auto-generated method stub
			for(Observer o: liste) {
				o.update();
			}
			
		}

		
	
	
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
