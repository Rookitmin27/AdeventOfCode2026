package Tests;


import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Map.Entry;
import java.util.Set;

import day2.*;
import util.InvalidValueException;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class Day2Tests {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	@Test
	void testGetIfAvailiable() {
		Set<Entry<Character, ColourID>> ColourIDSet = ColourID.LetterId.entrySet();
		
		assertAll("Confirm Matches",
				ColourIDSet.stream().map((ent) -> (() -> assertEquals(ent.getValue(), ColourID.getIfAvailiable(ent.getKey()))))
				);
		assertThrows(InvalidValueException.class, () -> ColourID.getIfAvailiable('n'));
		
	}

	@Test
	void testGetCountToNextColourID() {
		ColourID[] cols = ColourID.values();
		record dualId (ColourID a, ColourID b) {};
		dualId[] allComp = Arrays.stream(cols).mapMulti((c, cons) -> Arrays.stream(cols).map(nwcol -> new dualId(c, nwcol))).toArray(dualId[]::new);
		assertAll("Confirm all Ranges", Arrays.stream(allComp).map(did -> (() -> assertTrue(did.a.compareTo(did.b) > 0 && did.a.compareTo(did.b) <= 6))));
		assertAll("Confirm accurate counts", Arrays.stream(allComp).mapMulti((dualCol, cons) -> {
			int aVal = ColourID.positionIdMap.get(dualCol.a), bVal = ColourID.positionIdMap.get(dualCol.b);
			cons.accept(() -> assertEquals(dualCol.a.getCountToNext(dualCol.b), 
				bVal - aVal + ((aVal < bVal) ? 0 : 6)));
			}));
		assertEquals(1, ColourID.r.getCountToNext(ColourID.o));
		
	}

	
	@Test
	void testAccurateCount() {
			assertAll(
					() -> assertEquals(16, RunDay2.getVal("obbvb".toCharArray())),
					() -> assertEquals(11, RunDay2.getVal("roygbv".toCharArray())),
					() -> assertEquals(30, RunDay2.getVal("vbgyor".toCharArray())),
					() -> assertEquals(35, RunDay2.getVal("vvvvvv".toCharArray()))
					);
	}
}
