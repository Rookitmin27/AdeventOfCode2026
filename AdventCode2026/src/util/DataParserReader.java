package util;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;

public class DataParserReader {
	
	public static boolean[][] getBooleanGrid(DataReader reader, char trueVal, char falseVal) throws FileNotFoundException, IOException, InvalidValueException {
		return Arrays.stream(reader.getLines()).map(str -> str.toCharArray()).map(chArry -> {
			boolean[] hold = new boolean[chArry.length], isValid = new boolean[chArry.length];
			int count = 0;
			for (int i = 0; i < chArry.length; i++) {
				hold[i] = (chArry[i] == trueVal);
				isValid[i] = (chArry[i] == trueVal || chArry[i] == falseVal);
				count += (isValid[i]) ? 1 : 0;
			}
			if (count != isValid.length) {
				boolean[] tempHold = new boolean[count];
				for (int i = 0, adj = 0; i < tempHold.length && adj + i < isValid.length; i++) {
					while (adj + i < isValid.length && !isValid[i+adj]) adj++;
					tempHold[i] = hold[i+adj];
				}
				hold = tempHold;
			}
			return hold;
		}).map(obj -> (boolean[]) obj).toArray(boolean[][]::new);
	}
	public static boolean[][] getBooleanGrid(String path, char trueVal, char falseVal) throws FileNotFoundException, IOException, InvalidValueException {
		return getBooleanGrid(new DataReader(path), trueVal, falseVal);
	}
	public static boolean[][] getBooleanGrid(String path, boolean addSRCpath, char trueVal, char falseVal) throws FileNotFoundException, IOException, InvalidValueException {
		return getBooleanGrid(new DataReader(path, addSRCpath), trueVal, falseVal);
	}
	public static boolean[][] getBooleanGrid(Path path, char trueVal, char falseVal) throws FileNotFoundException, IOException, InvalidValueException {
		return getBooleanGrid(new DataReader(path), trueVal, falseVal);
	}
	public static boolean[][] getBooleanGrid(Path path, boolean addSRCpath, char trueVal, char falseVal) throws FileNotFoundException, IOException, InvalidValueException {
		return getBooleanGrid(new DataReader(path, addSRCpath), trueVal, falseVal);
	}
	public static boolean[][] getBooleanGrid(int dayNum, char trueVal, char falseVal) throws FileNotFoundException, IOException, InvalidValueException {
		return getBooleanGrid(new DataReader(dayNum), trueVal, falseVal);
	}
}
