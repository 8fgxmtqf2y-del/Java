package Math;

import org.junit.jupiter.api.Test;

class MathTest {

	@Test
	void Test1() {
		// 建立怪物血量的物件
		RandomTest monsterblood = new RandomTest();
		// 建立隨機攻擊力的物件
		RandomTest att = new RandomTest();
		// 建立玩家A的物件
		RandomTest playerA = new RandomTest();
		// 建立玩家B的物件
		RandomTest playerB = new RandomTest();
		// 建立玩家血量的物件
		RandomTest playerHp = new RandomTest();
		// 建立受到傷害的物件
		RandomTest damage = new RandomTest();
		// 建立玩家物件
		RandomTest player = new RandomTest();
		
		
		System.out.println(Math.floor(att.getAttack()));
		System.out.println(Math.ceil(att.getAttack()));
		System.out.println(Math.round(att.getAttack()));
		//設置玩家 A、B 的攻擊力
		playerA.setPower(87);
		playerB.setPower(92);
		
		if (playerA.getPower() > playerB.getPower()) {
		    System.out.println("玩家A 攻擊力較高：" + playerA.getPower());
		} else if (playerA.getPower() < playerB.getPower()) {
		    System.out.println("玩家B 攻擊力較高：" + playerB.getPower());
		} else {
		    System.out.println("兩位玩家攻擊力相同：" + playerA.getPower());
		}
		
		player.setDamage(Math.abs(player.getPlayerHp() - player.getMonsterAttk()));
		System.out.println("玩家這次受到了 " + player.getDamage() + " 點傷害!");
	}

}
