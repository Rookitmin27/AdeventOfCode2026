package day2;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import util.DataReader;
import util.InvalidValueException;
import util.LogWriter;
import util.Parts;

public class RunDay2 {
	public static final Parts PART_ID = Parts.part_2;
	record dualCol(ColourID first, ColourID second) {};
	private static dualCol[] Ordering = Stream.of(ColourID.values()).mapMulti((colr, cons) -> {
		for (ColourID currAdd : ColourID.values()) {
			cons.accept(new dualCol(colr, currAdd));
		}
	}).map(obj -> (dualCol) obj).filter(ducl -> ducl.first.getCountToNext(ducl.second) == ColourID.MAX_DISTANCE_DIFFERENCE - 1).toArray(dualCol[]::new);
	
	public static int getVal (char[] inputList) throws InvalidValueException {
		int distCount = ColourID.r.getCountToNext(inputList[0]);
		for (int i = 1; i < inputList.length; i++) {
			distCount += ColourID.getIfAvailiable(inputList[i-1]).getCountToNext(inputList[i]);
		}
		return distCount;
	}
	public static void main(String[] args) {
		try {
			char[] orders = new DataReader("day2\\Data.txt", true).genChars().getCharArr();
			if (PART_ID == Parts.part_2) orders = rearrangeChars(orders);
			System.out.println();
			System.out.println(getVal(orders));
		} catch (Exception e) {
			LogWriter.d2.write("Program Failed%n%s", Arrays.toString(e.getStackTrace()));
		}
	}
	public static char[] rearrangeChars(char[] cs) {
		record charCount (char character, int count) {};
		charCount[] counts = IntStream.range(0, cs.length).mapToObj(n -> Character.valueOf(cs[n]))
				.distinct().map(ch -> new charCount(ch.charValue(), 
						(int) IntStream.range(0, cs.length).mapToObj(csNum -> Character.valueOf(cs[csNum]))
							.filter(currCH -> currCH.charValue() == ch.charValue()).count()))
				.toArray(charCount[]::new);
		
		return null;
	}

}
