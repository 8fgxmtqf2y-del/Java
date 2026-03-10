package Math;

public class RandomTest {
	// 隨機產生怪物血量
	private int monsterblood = (int) (Math.random() * (100 - 50 + 1)) + 50;
	// 隨機產生玩家攻擊的傷害
	private double attack = (int) (Math.random() * (10 - 1 + 1) + 1);
	// 攻擊力
	private int power;
	// 玩家血量
	private int playerHp = 80; 
	// 怪物攻擊
	private int monsterAttk = 65;
	// 造成傷害
	private int damage;
	// 設置造成傷害
	public void setDamage(int damage) {
		this.damage = damage;
	}
	// 取得怪物攻擊
	public int getMonsterAttk() {
		return monsterAttk;
	}
	// 取得玩家血量
	public int getPlayerHp() {
		return playerHp;
	}
	// 取得造成傷害
	public int getDamage() {
		return damage;
	}
	// 取得玩家攻擊傷害
	public double getAttack() {
		return attack;
	}
	// 設定角色的 power 數值
	public RandomTest(int power) {
		super();	
		this.power = power;
	}
	
	public RandomTest() {
		super();	
	}
	// 取得攻擊力
	public int getPower() {
		return power;
	}
	//設置攻擊力
	public void setPower(int power) {
		this.power = power;
	}
	// 設置角色隨機攻擊力
	public RandomTest(double attack) {
		super();
		this.attack = attack;
	}
	// 取得怪物血量
	public int getMonsterBlood() {
		return monsterblood;
	}

	
}
