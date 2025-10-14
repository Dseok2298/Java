import java.util.*;

public class NumberExectptionGame {
	private static Scanner scanner=new Scanner(System.in);
	private static Player players[];
	private static String s[];
	private static Player losers[];
	private static int ranArr[] = new int [15];


	public static void inputPlayer() {
		System.out.print("게임에 참여할 선수들 이름>> ");
		String participants = scanner.nextLine();
		s=participants.split(" ");
		
		players= new Player[s.length];
		for(int i = 0;i<players.length;i++) {
			players[i]=new Player(s[i]);
		}
	}
	public static void selectNum() {
		int number;
		for(int i =0;i<players.length;i++) { //각 플레이어들의 점수를 0으로 초기화
			players[i].setScore(0);
		}
		for(int i=0;i<players.length;i++) {
			System.out.print("["+players[i].getName()+"] 정수선택(1~10)>>");
			try{
			number=Integer.parseInt(scanner.nextLine());
			} catch(NumberFormatException e){
				System.out.println("숫자만 입력하시오.");
				scanner.nextLine(); //버퍼 제거
				i--;
				continue;
			}
			
			if(number<=0||number>10) {
				System.out.println("(1~10) 범위의 수를 입력하세요");
				i--;
				continue;
			}
			players[i].setNum(number);
		}
		enter();
	}
	public static void makeRan() {
		ranArr=new int[15];
		for(int i = 0;i<ranArr.length;i++ ) {
			ranArr[i]=(int)(Math.random()*10+1);
		}
		for(int k:ranArr) {
			System.out.print(k+" ");
		}
		System.out.println();
	}
	
	public static void calculateScores() {
		for(int i = 0 ; i<players.length;i++) {
			int cnt=0;
			for(int k:ranArr) {
				if(players[i].getNum()==k) {
					cnt++;
				}
			}
			players[i].setScore(cnt);
		}
	}
	public static void printScore() {
		for(int i =0;i<players.length;i++) {
			System.out.println("["+players[i].getName()+"] 맞춘개수: "+players[i].getScore());
		}
	}
	public static boolean findWinner() {
		int min = players[0].getScore();
		int loserCnt=0;
	
		for(int i = 0;i<players.length;i++) {//가장 낮은 점수 추출하기 위함
			if(players[i].getScore()<min) {
				min=players[i].getScore();
			}
		}
		for(int i =0;i<players.length;i++) {
			if(players[i].getScore()==min)
				loserCnt++;
		}
		losers = new Player[loserCnt];
		int loseridx=0;
		System.out.print("현재 패자들 : ");
		for(int i = 0;i<players.length;i++) {
			if(players[i].getScore()==min) {
				losers[loseridx]=players[i];
				System.out.print(losers[loseridx].getName()+" ");
				loseridx++;
			}
		}
		System.out.println();
		if(loserCnt==1) {
			for(int i = 0;i<losers.length;i++) {
				if(min==losers[i].getScore()) {
					System.out.println();
					System.out.println("최종 패자는 "+losers[i].getName()+"입니다.");
					return true;
				}		
			}
		}
		enter();
		players=losers;
		return false;
	}
	public static void enter() {
		System.out.print("Enter키 입력>>");
		scanner.nextLine();
	}
	public static void run() {
		inputPlayer();
		selectNum();
		
		while(true) {
			makeRan();
			calculateScores();
			printScore();
			if(findWinner()) {
				scanner.close();
				return;
			}
		}
	}
	public static void main(String[] args) {
		run();

	}


}
//dsaddasijdsajd
