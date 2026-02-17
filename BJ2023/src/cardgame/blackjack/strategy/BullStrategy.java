package cardgame.blackjack.strategy;

import cardgame.Hand;
import cardgame.Player;
import cardgame.blackjack.BlackJackRule;

/**
 * 強気な戦略
 * 
 * @author Shinji Saito
 * 
 * @version 2.0, 2007/12/05
 */
public class BullStrategy implements Strategy {

	private HandleStrategy handleStrategy;

	@Override
	public int decideBetChipsValue(Player player) {
		int chipsValue = player.getChipsValue();
		int betChips = chipsValue / 4;
		if (betChips == 0 && chipsValue > 0) {
			betChips = chipsValue;
		}

		return betChips;
	}

	@Override
	public boolean isGettingHit(Player player) {
		boolean isHit = false;
		Hand hand = player.getTable().getHand(player.getSeatNumber());

		if (BlackJackRule.totalHand(hand) < 18) {
			isHit = true;
		}

		return isHit;
	}
	
	public int getChipsValue(Player player) {
		return player.getChipsValue();
	}
	
	public void handleState(Player player) {
		handleStrategy = HandleStrategy.getInstance();
		if(player.getChipsValue() >= 1500) {
			handleStrategy.setStrategy(handleStrategy.getBearStrategy());
		}else if(200 < player.getChipsValue() && player.getChipsValue() < 1500) {
			handleStrategy.setStrategy(handleStrategy.getBullStrategy());
		}else if(player.getChipsValue() <= 200) {
			handleStrategy.setStrategy(handleStrategy.getBullStrategy());
		}
	}

}
