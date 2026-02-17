package cardgame.blackjack.strategy;

import cardgame.Player;

public interface State {
	public void handleState(Player player);
}
