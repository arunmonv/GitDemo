import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

public class Jstreamex {

	//public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	@Test
	public void Regular() {
			List<String> names = new ArrayList<String>();
			names.add("Arun");
			names.add("Liya");
			names.add("Adam");
			int count=0;
			for(int i=0;i<names.size();i++) {
				String name = names.get(i);
				if(name.startsWith("A")) {
					count++;
				}
			}
			System.out.println(count);
		}
	@Test
	public void Jstream() {
		List<String> names = new ArrayList<String>();
		names.add("Arun");
		names.add("Liya");
		names.add("Adam");
		Long finalCount = names.stream().filter(s->s.startsWith("A")).count();
		System.out.println(finalCount);
	}
}


//}
