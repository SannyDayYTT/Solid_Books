package cs.shoots.library.ui.components.admin;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.MatteBorder;


public class AdminControlPanel extends JPanel {

	public AdminControlPanel()
	{
		final JButton updateBooks, addSections, checkInventory,
				addBooks, removeSection, checkSales, removeBooks,
				searchBooks, generateReport;

		// Separating Lines
		final JSeparator line = new JSeparator();
		final JSeparator line2 = new JSeparator();

		final GroupLayout layout = new GroupLayout(this);
		
		// Define button texts
		updateBooks    = new JButton("Update Books");
		addSections    = new JButton("Add Section");
		checkInventory = new JButton("Check Inventory");
		addBooks       = new JButton("Add Books");
		removeSection  = new JButton("Remove Section");
		checkSales     = new JButton("Check Sales");
		removeBooks    = new JButton("Remove Books");
		searchBooks    = new JButton("Search Books");
		generateReport = new JButton("Generate Report");


		layout.setAutoCreateGaps(true);
		layout.setAutoCreateContainerGaps(true);
		
		GroupLayout.ParallelGroup vGroup   = layout.createParallelGroup();
		GroupLayout.SequentialGroup hGroup = layout.createSequentialGroup();

		vGroup.addGroup( layout.createSequentialGroup()
			.addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
				.addComponent(updateBooks    ,10 ,20 ,50)
				.addComponent(addSections    ,10 ,20 ,50)
				.addComponent(checkInventory ,10 ,20 ,50)
			)
			.addComponent(line)
			.addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
				.addComponent(addBooks       ,10  ,20 ,50)
				.addComponent(removeSection  ,10  ,20 ,50)
				.addComponent(checkSales     ,10  ,20 ,50)
			)
			.addComponent(line2)
			.addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
				.addComponent(removeBooks    ,10 ,20 ,50)
				.addComponent(searchBooks    ,10 ,20 ,50)
				.addComponent(generateReport ,10 ,20 ,50)
			)
		);
		
		hGroup.addGroup( layout.createParallelGroup()
			.addGroup(layout.createSequentialGroup()
				.addComponent(updateBooks    ,20 ,150 ,300)
				.addComponent(addSections    ,20 ,150 ,300)
				.addComponent(checkInventory ,20 ,150 ,300)
			)
			.addComponent(line)
			.addGroup(layout.createSequentialGroup()
				.addComponent(addBooks       ,20 ,150 ,300)
				.addComponent(removeSection  ,20 ,150 ,300)
				.addComponent(checkSales     ,20 ,150 ,300)
			)
			.addComponent(line2)
			.addGroup(layout.createSequentialGroup()
				.addComponent(removeBooks    ,20 ,150 ,300)
				.addComponent(searchBooks    ,20 ,150 ,300)
				.addComponent(generateReport ,20 ,150 ,300)
			)
		);
		
		layout.setHorizontalGroup(hGroup);
		layout.setVerticalGroup(vGroup);
		this.setLayout(layout);
	}
}
