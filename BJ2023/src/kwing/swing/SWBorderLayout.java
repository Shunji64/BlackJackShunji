package kwing.swing;

import kwing.BorderLayout;

/**
 * Swingバージョンのボーダーレイアウト
 * 
 * @author Tsuyoshi Iwasaki
 * @author Hiroki Tanaka
 * @author Shinji Saito
 * 
 */
public class SWBorderLayout extends BorderLayout {
	private java.awt.BorderLayout layout;

	@Override
	public Object getLayout() {
		return layout;
	}

	public SWBorderLayout() {
		layout = new java.awt.BorderLayout();
	}
}
