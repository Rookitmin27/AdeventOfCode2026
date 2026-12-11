package day2;

import java.util.Arrays;

import util.DataReader;
import util.LogWriter;

public class RunDay2 {

	public static void main(String[] args) {
		try {
			char[] orders = new DataReader("day2\\Data.txt", true).genChars().getCharArr();
			
		} catch (Exception e) {
			LogWriter.d2.write("Program Failed%n%s", Arrays.toString(e.getStackTrace()));
		}
	}

}
