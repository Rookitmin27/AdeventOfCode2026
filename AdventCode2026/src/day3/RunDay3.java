package day3;

import java.io.IOException;
import java.util.Arrays;
import java.util.stream.IntStream;

import util.DataParserReader;
import util.InvalidValueException;
import util.LogWriter;

public class RunDay3 {

	public static void main(String[] args) {
		try {
			boolean[][] dataGrid = DataParserReader.getBooleanGrid(3, '#', '.');
			record position(int x, int y) {};
			record distance (position pos, int xDiff) {
				int x1() {
					return pos.x;
				}
				int x2() {
					return pos.x + xDiff;
				}
				int y1() {
					return pos.y;
				}
				int y2() {
					return pos.y + xDiff;
				}
			};
			distance[] rectList = IntStream.range(0, dataGrid.length)
					.mapToObj(n -> 
						IntStream.range(0, dataGrid[n].length)
							.mapToObj(m -> new position(n,m))
							.filter(pos -> dataGrid[pos.x][pos.y]).toArray(position[]::new))
					.filter(pArr -> pArr.length != 0)
					.mapMulti((posArr, cons) -> {
						for (int x = 0, y = 1; x < posArr.length && y < posArr.length; x+= ((y = (y+1 < posArr.length) ? y + 1 : x+2) == x+2) ? 1 : 0) {
							cons.accept(new distance(posArr[x], posArr[y].x - posArr[x].x));
						}
					}).toArray(distance[]::new);
			boolean[] hasSqr = new boolean[rectList.length];
			for (int i = 0; i < rectList.length; i++) {
				distance curr = rectList[i];
				hasSqr[i] = (dataGrid[curr.x1()][curr.y1()] && dataGrid[curr.x1()][curr.y2()] && dataGrid[curr.x2()][curr.y1()] && dataGrid[curr.x2()][curr.y2()]);
			}
			System.out.print(IntStream.range(0, hasSqr.length).filter(n -> hasSqr[n]).count());
		} catch (IOException | InvalidValueException e) {
			e.printStackTrace();
			LogWriter.d3.write("Program Failed%n%s", Arrays.toString(e.getStackTrace()));
		}
	}

}
