package day1;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import util.DataReader;
import util.LogWriter;
import util.Parts;

public class RunFile {
	
	public static final Parts CURRENT_RUNNING_PART = Parts.part_2;
	public static void main(String[] args) {
		try {
			int[] data = new DataReader("C:\\Users\\Rookitmin\\git\\AdeventOfCode2026\\AdventCode2026\\src\\day1\\Data").genIntsPerLine().getInts();
			
			Map<Integer, Long> frequencies = IntStream.of(data).boxed()
					.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
			record temp (int id, long count) {};
			temp currOrdering;
			switch (CURRENT_RUNNING_PART) {
				case part_1: 
					currOrdering = new temp(1, 0);
					
					break;
				case part_2:
					currOrdering = new temp(-1, 10);
					break;
				default:
					currOrdering = new temp(-0, -0);
			}
			temp[] MaxPair = {currOrdering, currOrdering, currOrdering};
			for (Map.Entry<Integer, Long> entry : frequencies.entrySet()) {
				long currCount = entry.getValue().longValue();
				
				int smId = Arrays.stream(new temp[] {new temp(0, MaxPair[0].count), new temp(1, MaxPair[1].count), new temp(2, MaxPair[2].count)})
						.min((t1,t2) -> currOrdering.id * Long.compare(t1.count, t2.count)).get().id;
				
				if (currOrdering.id * currCount >  currOrdering.id * MaxPair[smId].count()) {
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
