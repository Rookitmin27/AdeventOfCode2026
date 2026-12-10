package util;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class DataReader {
	private String[] lineData;
	private int[] lineInts;
	
	
	public DataReader(Path dataFile) throws IOException, FileNotFoundException {
		lineData = Files.lines(dataFile).toArray(String[]::new);
	}
	public DataReader(String dataPath) throws FileNotFoundException, IOException {
		this(Path.of(dataPath));
	}
	
	public char[] getCharArr() {
		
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
}
