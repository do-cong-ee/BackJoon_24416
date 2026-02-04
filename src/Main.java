import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.reflect.Array;
import java.util.*;

class Dynamic_Programing
{
	
	BufferedReader br;
	BufferedWriter bw;
	int[][][] array;
	
	public Dynamic_Programing() throws IOException
	{
		br = new BufferedReader(new InputStreamReader(System.in));
		bw = new BufferedWriter(new OutputStreamWriter(System.out));
		array = new int[21][21][21];
		for(int i=0;i<21;i++)
		{
			for(int k=0;k<21;k++)
			{
				Arrays.fill(array[i][k], -1);
			}
		}
	
		array[1][1][1] = 2;
		array[2][2][2] = 4;
		array[0][0][0] = 1;
		array[1][0][0] = 1;
		array[0][1][0] = 1;
		array[0][0][1] = 1;
		array[0][1][1] = 1;
		array[1][0][1] = 1;
		array[1][1][0] = 1;
		array[20][20][20] = 1048576;
		array[10][4][6] = 523;
		
	}
	
	public void Action_Function() throws IOException
	{
		StringTokenizer st;
		int a,b,c;
		while(true)
		{
			st = new StringTokenizer(br.readLine());
			a = Integer.parseInt(st.nextToken());
			b = Integer.parseInt(st.nextToken());
			c = Integer.parseInt(st.nextToken());
			if (a == -1 && b == -1 && c== -1)
			{
				break;
			}
			else 
			{
				
				bw.append("w("+a+", "+b+", "+c+") = "+Integer.toString(Calc(a,b,c))+'\n');
				bw.flush();
			}
		}
		
		return;
	}
	
	private int Calc(int a,int b,int c)
	{
		if(a<=0 || b<=0 || c<=0)
		{
			return 1;
		}
		else if(a>20||b>20||c>20)
		{
			a=b=c=20;
		}
		
		
		if(array[a][b][c] != -1)
		{
			return array[a][b][c];
		}
		else
		{
			
			if (a<b && b<c)
			{
				array[a][b][c] = Calc(a, b, c-1) + Calc(a, b-1, c-1) - Calc(a, b-1, c);
				return array[a][b][c];
				
			}
			else
			{
				array[a][b][c] = Calc(a-1,b,c)+Calc(a-1,b-1,c)+Calc(a-1,b,c-1)-Calc(a-1,b-1,c-1);
				return array[a][b][c];
			}
		}
	}
	
}

public class Main {
	public static void main(String[] args) throws IOException
	{
		Dynamic_Programing dp = new Dynamic_Programing();
		dp.Action_Function();
		return;
	}
}
