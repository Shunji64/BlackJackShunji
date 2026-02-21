package kwing.awt;

import kwing.FlowLayout;

/**
 * AWTバージョンのフローレイアウト
 * 
 * @author Tsuyoshi Iwasaki
 * @author Hiroki Tanaka
 * @author Shinji Saito
 * 
 */
public class AWFlowLayout extends FlowLayout {
	private java.awt.FlowLayout layout;

	@Override
	public Object getLayout() {
		return layout;
	}

	public AWFlowLayout() {
		layout = new java.awt.FlowLayout();
	}

}
