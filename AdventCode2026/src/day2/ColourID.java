package day2;


import java.util.HashMap;
import java.util.Map;

public enum ColourID {
	r,
	o,
	y,
	g,
	b,
	v;
	public static HashMap<ColourID, Integer> positionIdMap = new HashMap<ColourID, Integer>(Map.of(
			r, Integer.valueOf(1),
			o, Integer.valueOf(2),
			y, Integer.valueOf(3),
			g, Integer.valueOf(4),
			b, Integer.valueOf(5),
			v, Integer.valueOf(6)
			));
	public static HashMap<Character, ColourID> LetterId = new HashMap<Character,ColourID>(Map.of(
			'r', r, 
			'o', o,
			'y', y,
			'g', g,
			'b', b,
			'v', v
			));
	
	public int getCountToNext(ColourID nextId) {
		int th = positionIdMap.get(this).intValue(), nxt = positionIdMap.get(nextId).intValue();
		return (nxt-th) + ((th < nxt) ? 0 : 6);
	}
	public int getCountToNext(char charId) {
		return getCountToNext(LetterId.get(Character.valueOf(charId)));
	}
}
