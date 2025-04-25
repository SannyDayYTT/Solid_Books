package cs.shoots.library.ui.panels;
//import cs.shoots.library.controllers.AdminController;

import cs.shoots.library.AppContext;
import cs.shoots.library.utils.AppPanel;

import javax.swing.*;


public class AdminPanel extends AppPanel
{
	
	@Override
	public void onCreate(AppContext context)
	{
		final JButton updateBooks, addSections, checkInventory,
				addBooks, removeSection, checkSales, removeBooks,
				searchBooks, generateReport;

		// TODO: Figure out how to separate within the groups
		final JSeparator line = new JSeparator();

		//final AppContext context = AppContext.getContext(); 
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
		
		GroupLayout.ParallelGroup vGroup = layout.createParallelGroup();
		GroupLayout.SequentialGroup hGroup = layout.createSequentialGroup();

		// TODO: Parallel Groups fail to accept Alignment value
		hGroup.addGroup( layout.createSequentialGroup()
							.addGroup(layout.createParallelGroup()
								.addComponent(updateBooks)
								.addComponent(addBooks)
								.addComponent(removeBooks)
							)
							.addGroup(layout.createParallelGroup()
								.addComponent(addSections)
								.addComponent(removeSection)
								.addComponent(searchBooks)
							)
							.addGroup(layout.createParallelGroup()
								.addComponent(checkInventory)
								.addComponent(checkSales)
								.addComponent(generateReport)
							));
		
		vGroup.addGroup( layout.createParallelGroup()
						.addGroup(layout.createSequentialGroup()
							.addComponent(updateBooks)
							.addComponent(addBooks)
							.addComponent(removeBooks)
						)
						.addGroup(layout.createSequentialGroup()
							.addComponent(addSections)
							.addComponent(removeSection)
							.addComponent(searchBooks)
						)
						.addGroup(layout.createSequentialGroup()
							.addComponent(checkInventory)
							.addComponent(checkSales)
							.addComponent(generateReport)
						));
		
		layout.setHorizontalGroup(hGroup);
		layout.setVerticalGroup(vGroup);
		this.setLayout(layout);
		
		super.onCreate(context);
	}
}
