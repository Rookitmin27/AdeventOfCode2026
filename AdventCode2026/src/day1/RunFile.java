package day1;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import util.DataReader;
import util.LogWriter;

public class RunFile {

	public static void main(String[] args) {
		try {
			int[] data = new DataReader("C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\day1\\Data").genIntsPerLine().getInts();
			
			Map<Integer, Long> frequencies = IntStream.of(data).boxed()
					.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
			record temp (int id, long count) {};
			temp[] MaxPair = {new temp(0, 0), new temp(0, 0), new temp(0, 0)};
			for (Map.Entry<Integer, Long> entry : frequencies.entrySet()) {
				long currCount = entry.getValue().longValue();
				
				int smId = Arrays.stream(new temp[] {new temp(0, MaxPair[0].count), new temp(1, MaxPair[1].count), new temp(2, MaxPair[2].count)}).min((t1,t2) -> Long.compare(t1.count, t2.count)).get().id;
				
				if (currCount > MaxPair[smId].count()) {
					MaxPair[smId] = new temp(entry.getKey().intValue(), currCount);
				}
			}
			
			System.out.printf("a: %d%nb: %d%nc: %d%nAns:%d%n", MaxPair[0].id, MaxPair[1].id, MaxPair[2].id, MaxPair[0].id * MaxPair[1].id * MaxPair[2].id);
			
		} catch (IllegalStateException | IOException e) {
			e.printStackTrace();
			LogWriter.d1.write(e.toString());
		}
	LogWriter.closeAll();
	}
}
