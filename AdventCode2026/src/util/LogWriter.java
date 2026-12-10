package util;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class LogWriter {// C:\Users\Rookitmin\git\AdeventOfCode2026\AdventCode2026\src
	public static LogWriter d1 = new LogWriter("C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\day1\\logs"), 
			d2 = new LogWriter("C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\day2\\logs"), 
			d3 = new LogWriter("C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\day3\\logs"), 
			d4 = new LogWriter("C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\day4\\logs"), 
			d5 = new LogWriter("C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\day5\\logs"), 
			d6 = new LogWriter("C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\day6\\logs");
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
	private long initSize;
	
	public LogWriter(String folderPath) {
		this(folderPath, -1);
	}
	public LogWriter(int fileId) {
		this("", fileId);
	}
	public LogWriter() {
		this("", -1);
	}
	public LogWriter(String folderPath, int fileId) {
		try {
			String trueFolderPath = (folderPath.toLowerCase().endsWith("logs")) ? 
					folderPath : 
					(folderPath.endsWith(".txt")) ? 
							folderPath.substring(0, folderPath.lastIndexOf("\\")) : 
							String.format("%s\\logs", folderPath);
			if (Files.notExists(Paths.get(trueFolderPath))) Files.createDirectory(Paths.get(trueFolderPath));
			int idActual = (fileId >= 0) ? 
					fileId : 
					Files.list(Paths.get(trueFolderPath))
							.map(flpth -> flpth.getFileName().toString()).filter(str -> !str.equals(".gitignore"))
							.mapToInt(stpth -> Integer.parseInt(stpth.substring(stpth.length() - 5, stpth.length() - 2)))
								.max().orElse(-1) + 1;
			selfPath = Paths.get(String.format("%s\\log%03d.txt", trueFolderPath, idActual));
			writer = Files.newBufferedWriter(selfPath);
			initSize = selfPath.toFile().getTotalSpace();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void write(String main, Object... args) {
		String toWrite = main.formatted(args);
		try {
			writer.write(toWrite);
		} catch (Exception e) {
			System.err.printf("Attempted Write Failed.%n%4sReason:%n%s%n%4sContents:%n%s", "", e.toString(), "", toWrite);
		}
	}
	
	public void close() {
		try {
			writer.close();
			if (selfPath.toFile().getTotalSpace() == initSize) Files.delete(selfPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
