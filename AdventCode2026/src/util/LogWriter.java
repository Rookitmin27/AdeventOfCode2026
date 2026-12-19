package util;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public class LogWriter {// C:\Users\Rookitmin\git\AdeventOfCode2026\AdventCode2026\src
	private static int[] logCount = {0,0,0,0,0,0};
	static {
		try {
			String[] utilLines = Files.lines(Path.of("C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\util\\LogUtil.txt")).toArray(String[]::new);
			logCount = Arrays.stream(utilLines[0].split(",")).mapToInt(st -> Integer.valueOf(st)).toArray();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static LogWriter d1 = new LogWriter("C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\day1\\logs", logCount[0]), 
			d2 = new LogWriter("C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\day2\\logs", logCount[1]), 
			d3 = new LogWriter("C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\day3\\logs", logCount[2]), 
			d4 = new LogWriter("C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\day4\\logs", logCount[3]), 
			d5 = new LogWriter("C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\day5\\logs", logCount[4]), 
			d6 = new LogWriter("C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\day6\\logs", logCount[5]);
	public static void closeAll() {
		d1.close();
		d2.close();
		d3.close();
		d4.close();
		d5.close();
		d6.close();
	}
	private BufferedWriter writer;
	private Path selfPath;
	private boolean written = false;
	
	public LogWriter(String folderPath) {
		this(folderPath, 0);
	}
	public LogWriter(int fileId) {
		this("", fileId);
	}
	public LogWriter() {
		this("", 0);
	}
	public LogWriter(String folderPath, int fileId) {
		try {
			String trueFolderPath = (folderPath.toLowerCase().endsWith("logs")) ? 
					folderPath : 
					(folderPath.endsWith(".txt")) ? 
							folderPath.substring(0, folderPath.lastIndexOf("\\")) : 
							String.format("%s\\logs", folderPath);
			if (Files.notExists(Paths.get(trueFolderPath))) Files.createDirectory(Paths.get(trueFolderPath));
			selfPath = Paths.get(String.format("%s\\log%03d.txt", trueFolderPath, fileId));
			writer = Files.newBufferedWriter(selfPath);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void write(String main, Object... args) {
		String toWrite = main.formatted(args);
		written = true;
		try {
			writer.write(toWrite);
		} catch (Exception e) {
			System.err.printf("Attempted Write Failed.%n%4sReason:%n%s%n%4sContents:%n%s", "", e.toString(), "", toWrite);
		}
	}
	
	public void close() {
		try {
			writer.close();
			if (!written) Files.delete(selfPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
