package util;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;


public class DataReader {
	public static final String SRC_PATH = "C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\",
			NUM_PATH = "day%1d\\Data.txt";
	private String[] lineData;
	private int[] lineInts;
	private char[] Chars;
	
	public DataReader(Path dataFile, boolean includeSrcPath) throws IOException, FileNotFoundException {
		Path truePath = (includeSrcPath) ? Path.of(SRC_PATH + dataFile.toString()) : dataFile;
		lineData = Files.lines(truePath).toArray(String[]::new);
	}
	public DataReader(String dataPath, boolean includeSrcPath) throws FileNotFoundException, IOException {
		this(Path.of(dataPath), includeSrcPath);
	}
	public DataReader(String path) throws FileNotFoundException, IOException {
		this(path, false);
	}
	public DataReader(Path path) throws FileNotFoundException, IOException {
		this(path, false);
	}
	public DataReader(int dayId) throws FileNotFoundException, IOException {
		this(Path.of(SRC_PATH, NUM_PATH.formatted(((Math.abs(dayId) + 1) % 6) - 1)), false);
	}
	
	public DataReader genChars() {
		String fullData = lineData[0];
		for (int i = 1; i < lineData.length; i++) {
			fullData = "%s%s".formatted(fullData, lineData[i]);
		}
		Chars = fullData.toCharArray();
		return this;
	}
	//TODO check Looping for SubSolution
	public char[] getCharArr() {
		if (this.Chars == null) throw new IllegalStateException();
		return Chars;
	}
	
	public DataReader genIntsPerLine() {
		lineInts = new int[lineData.length];
		for (int i = 0; i < lineData.length; i++) {
			lineInts[i] = Integer.parseInt(lineData[i]);
		}
		return this;
	}
	
	public int[] getInts() throws IllegalStateException {
		if (this.lineInts == null) throw new IllegalStateException();
		return this.lineInts;
	}
	
	public String[] getLines() {
		return lineData;
	}
}
