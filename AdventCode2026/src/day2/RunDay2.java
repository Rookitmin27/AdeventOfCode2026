package day2;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import util.DataReader;
import util.InvalidValueException;
import util.LogWriter;
import util.Parts;

public class RunDay2 {
	public static final Parts PART_ID = Parts.part_2;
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
			System.out.println(getVal(orders));
		} catch (Exception e) {
			LogWriter.d2.write("Program Failed%n%s", Arrays.toString(e.getStackTrace()));
		}
	}
	private static ColourID[] reverseOrder = {
			ColourID.r,
			ColourID.v,
			ColourID.b,
			ColourID.g,
			ColourID.y,
			ColourID.o
	};
	public static char[] rearrangeChars(char[] cs) {
		record charCount (char character, int count) {};
		charCount[] counts = IntStream.range(0, cs.length).mapToObj(n -> Character.valueOf(cs[n]))
				.distinct().map(ch -> new charCount(ch.charValue(), 
						(int) IntStream.range(0, cs.length).mapToObj(csNum -> Character.valueOf(cs[csNum]))
							.filter(currCH -> currCH.charValue() == ch.charValue()).count()))
				.toArray(charCount[]::new);
		String out = "";
		for (int i = 0; i < reverseOrder.length; i++) {
			char curr = reverseOrder[i].toString().charAt(0);
			
			out = out.concat(IntStream.range(0, 
					Arrays.stream(counts).mapMultiToInt((chrCnt, cons) -> {
						if (chrCnt.character == curr) cons.accept(chrCnt.count);
					}).max().orElse(0)
				).mapToObj(n -> String.valueOf(curr)).collect(Collectors.joining()));
		}
		return out.toCharArray();
	}

}
