package fileCreatorsAlSouliman;

import java.io.IOException;

public class ConcreteTXTCreator extends CreatorAlSouliman{

	@Override
	public ProductAlSouliman factoryMethode() throws IOException {
		// TODO Auto-generated method stub
		return new ConcreteTXTProduct();
	}

}
