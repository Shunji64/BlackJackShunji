package cardgame.blackjack.strategy;

import cardgame.Player;  
public class HandleStrategy implements Strategy{

	private static HandleStrategy handle = new HandleStrategy();
	public static HandleStrategy getInstance() {
		return handle;
	}
	
	private Strategy bullStrategy;
	private Strategy bearStrategy;
	private Strategy basicStrategy;
	private Strategy originalStrategy;
	private Strategy strategy;
	
	public HandleStrategy() {
		this.bullStrategy = new BullStrategy();
		this.bearStrategy = new BearStrategy();
		this.basicStrategy = new BasicStrategy();
		this.originalStrategy = new OriginalStrategy();
		this.strategy = basicStrategy;
	}
	
	public int decideBetChipsValue(Player player) {
		System.out.println("HandleStrategy");
		System.out.println("所持チップ:"+player.getChipsValue());
		System.out.println("使用中のStrategy:"+strategy.getClass().getName());
		handleState(player);
		System.out.println("変化後のStrategy:"+strategy.getClass().getName());
		
		return strategy.decideBetChipsValue(player);
	}
	
	public boolean isGettingHit(Player player) {
		return strategy.isGettingHit(player);
	}
	
	public void handleState(Player player) {
		strategy.handleState(player);
	}
	
	public void setStrategy(Strategy strategy) {
		this.strategy = strategy;
	}
	public Strategy getBearStrategy() {
		return bearStrategy;
	}
	public Strategy getBullStrategy() {
		return bullStrategy;
	}
	
	public Strategy getOriginalStrategy() {
		return originalStrategy;
	}
}

