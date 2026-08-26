package utility;

import java.util.Random;

public class JavaUtil {

	public int randomNumber(int i) {
		Random ran = new Random();
		int ranNum = ran.nextInt(i);
		return ranNum;
	}

}
