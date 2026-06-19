package generic_utility;

import java.util.Random;

public class Java_utility {

	public long getRandomNumber() {
		Random random = new Random();
		long randomcount = random.nextLong(1000);
		return randomcount;

	}

}
