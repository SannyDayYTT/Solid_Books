package cs.shoots.library.ui.components.admin;

import javax.swing.*;

public class AdminControlPanel extends JPanel {

	public AdminControlPanel()
	{
		final JButton bookCatalog, addSection, removeSection,
			languages, publishers, sales;

        // Separating Lines
        final JSeparator line = new JSeparator();
        final JSeparator line2 = new JSeparator();

		final GroupLayout layout = new GroupLayout(this);
		
		// Define button texts
		bookCatalog    = new JButton("Books Catalog");
		addSection     = new JButton("Add Section");
		removeSection  = new JButton("Remove Section");
		publishers     = new JButton("Publishers Menu");
		sales          = new JButton("Sales Report");

        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);


        GroupLayout.ParallelGroup verticalGroup = layout.createParallelGroup();
        GroupLayout.SequentialGroup horizontalGroup = layout.createSequentialGroup();

		
		verticalGroup.addGroup( layout.createSequentialGroup()
			.addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
				.addComponent(bookCatalog    ,10 ,20 ,50)
				.addComponent(addSection     ,10 ,20 ,50)
				.addComponent(removeSection  ,10 ,20 ,50)
			)
			.addComponent(line)
			.addGroup(layout.createParallelGroup(GroupLayout.Alignment.CENTER)
				.addComponent(publishers ,10 ,20 ,50)
				.addComponent(sales      ,10 ,20 ,50)
			)
			.addComponent(line2)
		);
		
		horizontalGroup.addGroup( layout.createParallelGroup()
			.addGroup(layout.createSequentialGroup()
				.addComponent(bookCatalog   ,20 ,150 ,300)
				.addComponent(addSection    ,20 ,150 ,300)
				.addComponent(removeSection ,20 ,150 ,300)
			)
			.addComponent(line)
			.addGroup(layout.createSequentialGroup()
				.addComponent(publishers ,20 ,150 ,300)
				.addComponent(sales ,20 ,150 ,300)
			)
			.addComponent(line2)
		);
		
		layout.setHorizontalGroup(horizontalGroup);
		layout.setVerticalGroup(verticalGroup);
		this.setLayout(layout);
	}
}
