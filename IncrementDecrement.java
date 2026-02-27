package logicaloperator;

public class IncrementDecrement {
	public static void main(String[] args) {
		int i = 90;
		i++; 
		int j = i + 9; 
		System.out.println(i++); // 91
		--j;
		System.out.println(j*i); // 9108
		i++;
		--i;
		System.out.println(--i); // 91
		++i;
		System.out.println(j+3); // 102
		j--;
		++j;
		System.out.println(j+7); // 106
		j--;
		i++;
		--i;
		System.out.println(i+j); // 190
		System.out.println(i);  // 92
		System.out.println(j);  // 98
	}

}
