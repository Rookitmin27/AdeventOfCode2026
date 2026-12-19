package day2;


import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import util.InvalidValueException;
import util.LogWriter;


public enum ColourID {
	r,
	o,
	y,
	g,
	b,
	v;
	public static final EnumMap<ColourID, Integer> positionIdMap = new EnumMap<ColourID, Integer>(Map.of(
			r, 1,
			o, 2,
			y, 3,
			g, 4,
			b, 5,
			v, 6
			));
	public static final HashMap<Character, ColourID> LetterId = new HashMap<Character,ColourID>(Map.of(
			'r', r, 
			'o', o,
			'y', y,
			'g', g,
			'b', b,
			'v', v
			));
	public static final int MAX_DISTANCE_DIFFERENCE = ColourID.values().length;
	public static ColourID getIfAvailiable (char characterId) throws InvalidValueException {
		if (!LetterId.containsKey(characterId)) {
			throw new InvalidValueException(
				"Expected: {%1$s} %n%3$3sRecieved: %2$s".formatted(
						LetterId.keySet().stream().collect(
								StringBuilder::new, 
								(a, b) -> a.append(", ").append(b), 
								(a, b) -> a.append(", ").append(b)),
						Character.toString(characterId), 
						"")
				);
		}
		return LetterId.get(characterId);
	}
	
	public int getCountToNext(ColourID nextId) {
		// gets numerical positions in cycle
		int thisPos = positionIdMap.get(this).intValue(), nextPos = positionIdMap.get(nextId).intValue();
		// gets the difference between positions and add 6 to keep solution positive.
		return (nextPos-thisPos) + ((thisPos < nextPos) ? 0 : 6);
	}
	public int getCountToNext(char charId) {
		ColourID testId;
		try {
			testId = getIfAvailiable(charId);
			return getCountToNext(testId);
		} catch (InvalidValueException e) {
			LogWriter.d2.write("Program Failed%n%s", Arrays.toString(e.getStackTrace()));
			return 0;
		}
	}
}
