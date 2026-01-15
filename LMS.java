import java.util.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;


class LMS
{
	JFrame f;
	JPanel loginpanel,userloginpanel,usersignuppanel,useroptionspanel,userupdateprofilepanel,userviewallbookpanel,usersearchbookpanel,userborrowbookpanel,userreturnbookpanel,adminloginpanel,adminoptionspanel,adminaddnewbookpanel,adminviewalluserspanel,adminviewormanagebookpanel,adminupdatetemppanel,adminborrowedrecordspanel;
	BgImagePanel bgimagepanel;
	
	JButton userbtn,adminbtn,userloginbtn,adminloginbtn,usersignuppanelbtn,usersignupbtn,backbtn,userlogininsignupbtn,usersearchbookbtn,userviewallbookbtn,userborrowbookbtn,userborrowedbookbtn,userreturnbookbtn,userprofilebtn,userprofileupdatebtn,usersearchbookbtn2,usersearchbookinborrowbookbtn,userlogoutbtn,userborrowfordaysbtn,userreturnselectedbookbtn,adminaddnewbookbtn,adminviewormanagebookbtn,adminviewusersbtn,adminborrowedrecordsbtn,adminlogoutbtn,adminaddbookbtn,adminsearchuserbynamebtn,adminsearchuserbyphonenobtn,adminsearchbookbytitleorauthorbtn,adminupdatebookbtn,admindeletebookbtn,adminsearchbyusernamebtn,adminsearchbybooktitlebtn;
	
	JLabel emailloginlbl,passwdloginlbl,noaccountlbl,usernamesignuplbl,emailsignuplbl,passwordsignuplbl,confirmpasswordsignuplbl,phonenosignuplbl,alreadyaccountlbl,welcomeuserlbl,usersearchbooklbl,usersearchbookgenrelbl,userborrowbookgenrelbl,userviewallbookgenrelbl,userborrowbooklbl,userselectedbooklbl,userselectedbookidlbl,userselectedbooktitlelbl,userselectedbookavllbl,userborrowcopieslbl,userborrowfordayslbl,userselectedbookcopieslbl,userborrowdatelbl,userduedatelbl,adminbooktitlelbl,adminbookauthorlbl,adminbooktotalcopieslbl,adminbookgenrelbl,adminsearchuserbynamelbl,adminsearchuserbyphonenolbl,adminsearchbookbytitleorauthorlbl,adminsearchbookbygenrelbl,adminsearchbyusernamelbl,adminsearchbybooktitlelbl;
	
	JTextField emaillogintxt,usernamesignuptxt,emailsignuptxt,phonenosignuptxt,usersearchbooktxt,userborrowbooktxt,userselectedbookidtxt,userselectedbooktitletxt,userselectedbookavltxt,userborrowcopiestxt,userborrowfordaystxt,userselectedbookcopiestxt,userborrowdatetxt,userduedatetxt,adminbooktitletxt,adminbookauthortxt,adminbooktotalcopiestxt,adminsearchusertxt,adminsearchuserbynametxt,adminsearchuserbyphonenotxt,adminsearchbookbytitleorauthortxt,adminsearchbyusernametxt,adminsearchbybooktitletxt;
	
	JPasswordField passwdlogintxt,passwordsignuptxt,confirmpasswordsignuptxt;
	
	Font boldfont,typingfont;
	String welcomeuserdetails[]=new String[5];
	String details[]=new String[10];
	JComboBox <String>userviewallbookcbox=new JComboBox<String>();
	JComboBox <String>usersearchbookcbox=new JComboBox<String>();
	JComboBox <String>userborrowbookcbox=new JComboBox<String>();
	JComboBox <String>adminbookgenrecbox=new JComboBox<String>();
	JComboBox <String>adminsearchbookbygenrecbox=new JComboBox<String>();
	JTable table=null;
	JScrollPane userviewallbookscrollpane,usersearchbookscrollpane,userborrowbookscrollpane,userreturnbookscrollpane,adminviewallusersscrollpane,adminviewormanagebookscrollpane,adminborrowedrecordsscrollpane;
	LMSBackend backend=new LMSBackend();;
	
	LMS()
	{
		f=new JFrame("Library Management System");
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setExtendedState(JFrame.MAXIMIZED_BOTH);
		f.setResizable(false);
		f.setLayout(null);
			
		boldfont=new Font("Arial",Font.BOLD,30);
		typingfont=new Font("Arial",Font.BOLD,20);
		
		userviewallbookcbox.addItem("All");
		userviewallbookcbox.addItem("Science");
		userviewallbookcbox.addItem("Fiction");
		userviewallbookcbox.addItem("Self-help");
		userviewallbookcbox.addItem("History");
		
		usersearchbookcbox.addItem("All");
		usersearchbookcbox.addItem("Science");
		usersearchbookcbox.addItem("Fiction");
		usersearchbookcbox.addItem("Self-help");
		usersearchbookcbox.addItem("History");
		
		userborrowbookcbox.addItem("All");
		userborrowbookcbox.addItem("Science");
		userborrowbookcbox.addItem("Fiction");
		userborrowbookcbox.addItem("Self-help");
		userborrowbookcbox.addItem("History");
		
		adminbookgenrecbox.addItem("-");
		adminbookgenrecbox.addItem("Science");
		adminbookgenrecbox.addItem("Fiction");
		adminbookgenrecbox.addItem("Self-help");
		adminbookgenrecbox.addItem("History");
		
		adminsearchbookbygenrecbox.addItem("All");
		adminsearchbookbygenrecbox.addItem("Science");
		adminsearchbookbygenrecbox.addItem("Fiction");
		adminsearchbookbygenrecbox.addItem("Self-help");
		adminsearchbookbygenrecbox.addItem("History");
		
		loadMainScreen();
		loadAdminButton();
		loadUserButton();
			
		f.setVisible(true);
	}
	
	void loadMainScreen()
	{
		bgimagepanel=new BgImagePanel();
		bgimagepanel.setLayout(null);
		f.setContentPane(bgimagepanel);
		f.validate();
		f.repaint();
		
		loginpanel=new JPanel();
		loginpanel.setLayout(null);
		loginpanel.setBounds(500,200,500,400);
		loginpanel.setBackground(Color.WHITE);
		loginpanel.setVisible(true);
			
		bgimagepanel.add(loginpanel);
			
		LMSHeadingPanel lmsheadingpanel=new LMSHeadingPanel();
		lmsheadingpanel.setLayout(null);
		lmsheadingpanel.setBounds(10,10,470,150);
		lmsheadingpanel.setOpaque(false);
		loginpanel.add(lmsheadingpanel);
		
		bgimagepanel.validate();
		bgimagepanel.repaint();
	}
	
	void loadAdminButton()
	{
		AdminImagePanel adminimagepanel=new AdminImagePanel();
		adminimagepanel.setLayout(null);
		adminimagepanel.setBounds(70,190,140,90);
		adminimagepanel.setOpaque(false);
		loginpanel.add(adminimagepanel);
			
		adminbtn=new JButton("Admin");
		adminbtn.setBounds(70,290,140,50);
		adminbtn.setFont(boldfont);
		adminbtn.setBackground(new Color(245,200,150));
		loginpanel.add(adminbtn);
		
		adminbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				showAdminLoginScreen();
				loadAdminLoginComponents();
			}
		});
	}
	
	void loadUserButton()
	{
		UserImagePanel userimagepanel=new UserImagePanel();
		userimagepanel.setLayout(null);
		userimagepanel.setBounds(300,190,110,80);
		userimagepanel.setOpaque(false);
		loginpanel.add(userimagepanel);
			
		userbtn=new JButton("User");
		userbtn.setBounds(290,290,140,50);
		userbtn.setFont(boldfont);
		userbtn.setBackground(new Color(245,200,150));
		loginpanel.add(userbtn);
		
		userbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				showUserLoginScreen();
				loadUserLoginComponents();
			}
		});
	}
	
	void showAdminLoginScreen()
	{
		loginpanel.setVisible(false);

		adminloginpanel=new JPanel();
		adminloginpanel.setLayout(null);
		adminloginpanel.setBounds(500,200,500,400);
		adminloginpanel.setBackground(Color.WHITE);
		adminloginpanel.setVisible(true);
			
		bgimagepanel.add(adminloginpanel);
			
		LMSHeadingPanel lmsheadingpanel=new LMSHeadingPanel();
		lmsheadingpanel.setLayout(null);
		lmsheadingpanel.setBounds(10,10,470,150);
		lmsheadingpanel.setOpaque(false);
		adminloginpanel.add(lmsheadingpanel);
	}
	
	void loadAdminLoginComponents()
	{
		try
		{
			emailloginlbl=new JLabel("Email");
			emailloginlbl.setBounds(70,150,200,100);
			emailloginlbl.setFont(boldfont);
			adminloginpanel.add(emailloginlbl);
					
			emaillogintxt=new JTextField();
			emaillogintxt.setBounds(250,175,200,50);
			emaillogintxt.setFont(typingfont);
			adminloginpanel.add(emaillogintxt);
					
			passwdloginlbl=new JLabel("Password");
			passwdloginlbl.setBounds(70,230,200,100);
			passwdloginlbl.setFont(boldfont);
			adminloginpanel.add(passwdloginlbl);
					
			passwdlogintxt=new JPasswordField();
			passwdlogintxt.setBounds(250,255,200,50);
			passwdlogintxt.setFont(typingfont);
			adminloginpanel.add(passwdlogintxt);
					
			adminloginbtn=new JButton("Login");
			adminloginbtn.setBounds(190,320,140,50);
			adminloginbtn.setFont(boldfont);
			adminloginbtn.setBackground(new Color(245,200,150));
			adminloginpanel.add(adminloginbtn);
			
			adminloginbtn.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent ae)
				{
					validateAdminLogin();
				}
			});
					
			backbtn=new JButton("Back");
			backbtn.setBounds(10,165,70,20);
			backbtn.setBackground(new Color(245,200,150));
			adminloginpanel.add(backbtn);
							
			backbtn.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent ae)
				{
					adminloginpanel.setVisible(false);
					loginpanel.setVisible(true);
				}
			});
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void showUserLoginScreen()
	{
		loginpanel.setVisible(false);

		userloginpanel=new JPanel();
		userloginpanel.setLayout(null);
		userloginpanel.setBounds(500,200,500,400);
		userloginpanel.setBackground(Color.WHITE);
		userloginpanel.setVisible(true);
			
		bgimagepanel.add(userloginpanel);
			
		LMSHeadingPanel lmsheadingpanel=new LMSHeadingPanel();
		lmsheadingpanel.setLayout(null);
		lmsheadingpanel.setBounds(10,10,470,150);
		lmsheadingpanel.setOpaque(false);
		userloginpanel.add(lmsheadingpanel);
	}
	
	void loadUserLoginComponents()
	{
		try
		{
			emailloginlbl=new JLabel("Email");
			emailloginlbl.setBounds(70,150,200,100);
			emailloginlbl.setFont(boldfont);
			userloginpanel.add(emailloginlbl);
					
			emaillogintxt=new JTextField();
			emaillogintxt.setBounds(250,175,200,50);
			emaillogintxt.setFont(typingfont);
			userloginpanel.add(emaillogintxt);
					
			passwdloginlbl=new JLabel("Password");
			passwdloginlbl.setBounds(70,230,200,100);
			passwdloginlbl.setFont(boldfont);
			userloginpanel.add(passwdloginlbl);
					
			passwdlogintxt=new JPasswordField();
			passwdlogintxt.setBounds(250,255,200,50);
			passwdlogintxt.setFont(typingfont);
			userloginpanel.add(passwdlogintxt);
					
			userloginbtn=new JButton("Login");
			userloginbtn.setBounds(190,320,140,50);
			userloginbtn.setFont(boldfont);
			userloginbtn.setBackground(new Color(245,200,150));
			userloginpanel.add(userloginbtn);
			
			userloginbtn.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent ae)
				{
					validateUserLogin();
				}
			});
					
			noaccountlbl=new JLabel("Don't have an account?");
			noaccountlbl.setBounds(170,370,300,20);
			userloginpanel.add(noaccountlbl);
					
			usersignuppanelbtn=new JButton("Signup");
			usersignuppanelbtn.setBounds(280,370,100,20);
			usersignuppanelbtn.setOpaque(false);
			usersignuppanelbtn.setContentAreaFilled(false);
			usersignuppanelbtn.setBorderPainted(false);
			userloginpanel.add(usersignuppanelbtn);
			
			usersignuppanelbtn.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent ae)
				{
					loadUserSignupComponents();
				}
			});
					
			backbtn=new JButton("Back");
			backbtn.setBounds(10,165,70,20);
			backbtn.setBackground(new Color(245,200,150));
			userloginpanel.add(backbtn);
							
			backbtn.addActionListener(new ActionListener()
			{
				public void actionPerformed(ActionEvent ae)
				{
					userloginpanel.setVisible(false);
					loginpanel.setVisible(true);
				}
			});
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void validateAdminLogin()
	{
		try
		{
			String email=emaillogintxt.getText();
			String password=new String(passwdlogintxt.getPassword());

			if(email.isEmpty()||password.isEmpty())
			{
				JOptionPane.showMessageDialog(f, "Please fill all the fields");
				return;
			}
			
			
			backend.adminLogin(email,password);
			if(backend.success)
			{
				JOptionPane.showMessageDialog(f,"Login successful");
				loadAdminOptions();
			}
			
			else
			{
				JOptionPane.showMessageDialog(f,"Invalid email or password");
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void validateUserLogin()
	{
		try
		{
			String email=emaillogintxt.getText();
			String password=new String(passwdlogintxt.getPassword());

			if(email.isEmpty()||password.isEmpty())
			{
				JOptionPane.showMessageDialog(f, "Please fill all the fields");
				return;
			}
			
			
			welcomeuserdetails=backend.userLogin(email,password);
			if(backend.success)
			{
				JOptionPane.showMessageDialog(f,"Login successful");
				loadUserOptions();
			}
			
			else
			{
				JOptionPane.showMessageDialog(f,"Invalid email or password");
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void loadAdminOptions()
	{
		adminloginpanel.setVisible(false);
		
		adminoptionspanel=new JPanel();
		adminoptionspanel.setLayout(null);
		adminoptionspanel.setBounds(400,90,750,580);
		adminoptionspanel.setBackground(Color.WHITE);
		adminoptionspanel.setVisible(true);
			
		bgimagepanel.add(adminoptionspanel);
			
		LMSHeadingPanel lmsheadingpanel=new LMSHeadingPanel();
		lmsheadingpanel.setLayout(null);
		lmsheadingpanel.setBounds(80,10,540,160);
		lmsheadingpanel.setOpaque(false);
		adminoptionspanel.add(lmsheadingpanel);
		
		adminaddnewbookbtn=new JButton("Add New Book");
		adminaddnewbookbtn.setBounds(30,220,330,60);
		adminaddnewbookbtn.setFont(boldfont);
		adminaddnewbookbtn.setBackground(new  Color(245,200,150));
		adminoptionspanel.add(adminaddnewbookbtn);
		
		adminaddnewbookbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				adminaddnewbookfn();
			}
		});
		
		adminviewormanagebookbtn=new JButton("View/Manage Books");
		adminviewormanagebookbtn.setBounds(395,220,330,60);
		adminviewormanagebookbtn.setFont(boldfont);
		adminviewormanagebookbtn.setBackground(new Color(245,200,150));
		adminoptionspanel.add(adminviewormanagebookbtn);
		
		adminviewormanagebookbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				adminviewormanagebookfn();
			}
		});
		
		adminviewusersbtn=new JButton("View Users");
		adminviewusersbtn.setBounds(30,330,330,60);
		adminviewusersbtn.setFont(boldfont);
		adminviewusersbtn.setBackground(new Color(245,200,150));
		adminoptionspanel.add(adminviewusersbtn);
		
		adminviewusersbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				adminviewallusersfn();
			}
		});
		
		adminborrowedrecordsbtn=new JButton("Borrowed Records");
		adminborrowedrecordsbtn.setBounds(395,330,330,60);
		adminborrowedrecordsbtn.setFont(boldfont);
		adminborrowedrecordsbtn.setBackground(new Color(245,200,150));
		adminoptionspanel.add(adminborrowedrecordsbtn);
		
		adminborrowedrecordsbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				adminborrowedrecordsfn();
			}
		});
		
		adminlogoutbtn=new JButton("Logout");
		adminlogoutbtn.setBounds(395,440,330,60);
		adminlogoutbtn.setFont(boldfont);
		adminlogoutbtn.setBackground(new Color(245,200,150));
		adminoptionspanel.add(adminlogoutbtn);
		
		adminlogoutbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				adminoptionspanel.setVisible(false);
				adminloginpanel.setVisible(true);
				emaillogintxt.setText("");
				passwdlogintxt.setText("");
			}
		});
		
		bgimagepanel.validate();
		bgimagepanel.repaint();
	}
	
	void adminaddnewbookfn()
	{
		adminoptionspanel.setVisible(false);
		
		adminaddnewbookpanel=new JPanel();
		adminaddnewbookpanel.setLayout(null);
		adminaddnewbookpanel.setBounds(400,90,720,630);
		adminaddnewbookpanel.setBackground(Color.WHITE);
		adminaddnewbookpanel.setVisible(true);
			
		bgimagepanel.add(adminaddnewbookpanel);
			
		LMSHeadingPanel lmsheadingpanel=new LMSHeadingPanel();
		lmsheadingpanel.setLayout(null);
		lmsheadingpanel.setBounds(80,10,540,160);
		lmsheadingpanel.setOpaque(false);
		adminaddnewbookpanel.add(lmsheadingpanel);
		
		JLabel headinglbl=new JLabel("Add New Book");
		headinglbl.setBounds(250,170,330,60);
		headinglbl.setFont(boldfont);
		adminaddnewbookpanel.add(headinglbl);
		
		adminbooktitlelbl=new JLabel("Title:");
		adminbooktitlelbl.setBounds(100,240,330,60);
		adminbooktitlelbl.setFont(boldfont);
		adminaddnewbookpanel.add(adminbooktitlelbl);
		
		adminbooktitletxt=new JTextField();
		adminbooktitletxt.setBounds(335,240,330,60);
		adminbooktitletxt.setFont(typingfont);
		adminaddnewbookpanel.add(adminbooktitletxt);
		
		adminbookauthorlbl=new JLabel("Author:");
		adminbookauthorlbl.setBounds(100,320,330,60);
		adminbookauthorlbl.setFont(boldfont);
		adminaddnewbookpanel.add(adminbookauthorlbl);
		
		adminbookauthortxt=new JTextField();
		adminbookauthortxt.setBounds(335,320,330,60);
		adminbookauthortxt.setFont(typingfont);
		adminaddnewbookpanel.add(adminbookauthortxt);
		
		adminbookgenrelbl=new JLabel("Genre:");
		adminbookgenrelbl.setBounds(100,400,330,60);
		adminbookgenrelbl.setFont(boldfont);
		adminaddnewbookpanel.add(adminbookgenrelbl);
		
		adminbookgenrecbox.setBounds(335,400,170,60);
		adminbookgenrecbox.setFont(typingfont);
		adminaddnewbookpanel.add(adminbookgenrecbox);
		
		adminbooktotalcopieslbl=new JLabel("Total Copies:");
		adminbooktotalcopieslbl.setBounds(100,480,330,60);
		adminbooktotalcopieslbl.setFont(boldfont);
		adminaddnewbookpanel.add(adminbooktotalcopieslbl);
		
		adminbooktotalcopiestxt=new JTextField();
		adminbooktotalcopiestxt.setBounds(335,480,330,60);
		adminbooktotalcopiestxt.setFont(typingfont);
		adminaddnewbookpanel.add(adminbooktotalcopiestxt);
		
		adminaddbookbtn=new JButton("Add Book");
		adminaddbookbtn.setBounds(250,580,200,40);
		adminaddbookbtn.setFont(boldfont);
		adminaddbookbtn.setBackground(new Color(245,200,150));
		adminaddnewbookpanel.add(adminaddbookbtn);
		
		adminaddbookbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				if(adminbooktitletxt.getText().isEmpty() || adminbookauthortxt.getText().isEmpty() || adminbookgenrecbox.getSelectedItem().equals("-") || adminbooktotalcopiestxt.getText().isEmpty())
				{
					JOptionPane.showMessageDialog(f,"Please fill all the fields");
					return;
				}
				try
				{
					int adminbooktotalcopiestemp=Integer.parseInt(adminbooktotalcopiestxt.getText());
				}
				catch(Exception e)
				{
					JOptionPane.showMessageDialog(f,"Please fill a number in copies field");
					return;
				}
				
				backend.addNewBook(adminbooktitletxt.getText(),adminbookauthortxt.getText(),((String)adminbookgenrecbox.getSelectedItem()),Integer.parseInt(adminbooktotalcopiestxt.getText()));
				
				if(backend.bookExists)
				{
					JOptionPane.showMessageDialog(f,"Book already exists");
					return;
				}
				
				else if(backend.success)
				{
					JOptionPane.showMessageDialog(f,"Book added successfully");
					adminbooktitletxt.setText("");
					adminbookauthortxt.setText("");
					adminbookgenrecbox.setSelectedItem("-");
					adminbooktotalcopiestxt.setText("");
				}
				else
				{
					JOptionPane.showMessageDialog(f,"Adding book failed");
				}
			}
		});
		
		backbtn=new JButton("Back");
		backbtn.setBounds(10,165,70,20);
		backbtn.setBackground(new Color(245,200,150));
		adminaddnewbookpanel.add(backbtn);
						
		backbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				adminaddnewbookpanel.setVisible(false);
				adminoptionspanel.setVisible(true);
			}
		});
		
		bgimagepanel.validate();
		bgimagepanel.repaint();
	}
	
	void adminviewallusersfn()
	{
		adminoptionspanel.setVisible(false);
		
		adminviewalluserspanel=new JPanel();
		adminviewalluserspanel.setLayout(null);
		adminviewalluserspanel.setBounds(120,30,1300,800);
		adminviewalluserspanel.setBackground(Color.WHITE);
		adminviewalluserspanel.setVisible(true);
			
		bgimagepanel.add(adminviewalluserspanel);
			
		LMSHeadingPanel lmsheadingpanel=new LMSHeadingPanel();
		lmsheadingpanel.setLayout(null);
		lmsheadingpanel.setBounds(80,10,1000,140);
		lmsheadingpanel.setOpaque(false);
		adminviewalluserspanel.add(lmsheadingpanel);
		
		JLabel headinglbl=new JLabel("View Users");
		headinglbl.setBounds(560,140,300,70);
		headinglbl.setFont(boldfont);
		adminviewalluserspanel.add(headinglbl);
		
		adminviewallusersscrollpane=new JScrollPane();
		adminviewallusersscrollpane.setBounds(30,320,1250,800);
		adminviewalluserspanel.add(adminviewallusersscrollpane);
		
		adminsearchuserbynamelbl=new JLabel("Search By Name:");
		adminsearchuserbynamelbl.setBounds(230,180,400,70);
		adminsearchuserbynamelbl.setFont(boldfont);
		adminviewalluserspanel.add(adminsearchuserbynamelbl);
		
		adminsearchuserbynametxt=new JTextField();
		adminsearchuserbynametxt.setBounds(600,200,340,30);
		adminsearchuserbynametxt.setFont(typingfont);
		adminviewalluserspanel.add(adminsearchuserbynametxt);
		
		adminsearchuserbynamebtn=new JButton("Search");
		adminsearchuserbynamebtn.setBounds(970,200,170,30);
		adminsearchuserbynamebtn.setFont(boldfont);
		adminsearchuserbynamebtn.setBackground(new Color(245,200,150));
		adminviewalluserspanel.add(adminsearchuserbynamebtn);
		
		adminsearchuserbyphonenolbl=new JLabel("Search By Phone No:");
		adminsearchuserbyphonenolbl.setBounds(230,260,400,70);
		adminsearchuserbyphonenolbl.setFont(boldfont);
		adminviewalluserspanel.add(adminsearchuserbyphonenolbl);
		
		adminsearchuserbyphonenotxt=new JTextField();
		adminsearchuserbyphonenotxt.setBounds(600,280,340,30);
		adminsearchuserbyphonenotxt.setFont(typingfont);
		adminviewalluserspanel.add(adminsearchuserbyphonenotxt);
		
		adminsearchuserbyphonenobtn=new JButton("Search");
		adminsearchuserbyphonenobtn.setBounds(970,280,170,30);
		adminsearchuserbyphonenobtn.setFont(boldfont);
		adminsearchuserbyphonenobtn.setBackground(new Color(245,200,150));
		adminviewalluserspanel.add(adminsearchuserbyphonenobtn);
		
		ActionListener loadTable=new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				String name=adminsearchuserbynametxt.getText();
				String phoneno=adminsearchuserbyphonenotxt.getText();
				JScrollPane pane=backend.adminViewUsersTable(name,phoneno);
				
				adminviewalluserspanel.remove(adminviewallusersscrollpane);
				adminviewallusersscrollpane=pane;
				
				adminviewallusersscrollpane.setBounds(30,320,1250,800);
				adminviewalluserspanel.add(adminviewallusersscrollpane);
				
				adminviewalluserspanel.validate();
				adminviewalluserspanel.repaint();
			}
		};
		
		adminsearchuserbynamebtn.addActionListener(loadTable);
		adminsearchuserbyphonenobtn.addActionListener(loadTable);
		
		backbtn=new JButton("Back");
		backbtn.setBounds(10,165,70,20);
		backbtn.setBackground(new Color(245,200,150));
		adminviewalluserspanel.add(backbtn);
						
		backbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				adminviewalluserspanel.setVisible(false);
				adminoptionspanel.setVisible(true);
			}
		});
		
		loadTable.actionPerformed(null);
		
		bgimagepanel.validate();
		bgimagepanel.repaint();
	}
	
	void adminviewormanagebookfn()
	{
		adminoptionspanel.setVisible(false);
		
		adminviewormanagebookpanel=new JPanel();
		adminviewormanagebookpanel.setLayout(null);
		adminviewormanagebookpanel.setBounds(120,30,1300,800);
		adminviewormanagebookpanel.setBackground(Color.WHITE);
		adminviewormanagebookpanel.setVisible(true);
			
		bgimagepanel.add(adminviewormanagebookpanel);
			
		LMSHeadingPanel lmsheadingpanel=new LMSHeadingPanel();
		lmsheadingpanel.setLayout(null);
		lmsheadingpanel.setBounds(80,10,1000,140);
		lmsheadingpanel.setOpaque(false);
		adminviewormanagebookpanel.add(lmsheadingpanel);
		
		JLabel headinglbl=new JLabel("View/Manage Books");
		headinglbl.setBounds(490,140,350,70);
		headinglbl.setFont(boldfont);
		adminviewormanagebookpanel.add(headinglbl);
		
		adminviewormanagebookscrollpane=new JScrollPane();
		adminviewormanagebookscrollpane.setBounds(30,380,1250,350);
		adminviewormanagebookpanel.add(adminviewormanagebookscrollpane);
		
		adminsearchbookbytitleorauthorlbl=new JLabel("Search By Title or Author:");
		adminsearchbookbytitleorauthorlbl.setBounds(200,190,400,70);
		adminsearchbookbytitleorauthorlbl.setFont(boldfont);
		adminviewormanagebookpanel.add(adminsearchbookbytitleorauthorlbl);
		
		adminsearchbookbytitleorauthortxt=new JTextField();
		adminsearchbookbytitleorauthortxt.setBounds(600,210,340,30);
		adminsearchbookbytitleorauthortxt.setFont(typingfont);
		adminviewormanagebookpanel.add(adminsearchbookbytitleorauthortxt);
		
		adminsearchbookbytitleorauthorbtn=new JButton("Search");
		adminsearchbookbytitleorauthorbtn.setBounds(970,210,170,30);
		adminsearchbookbytitleorauthorbtn.setFont(boldfont);
		adminsearchbookbytitleorauthorbtn.setBackground(new Color(245,200,150));
		adminviewormanagebookpanel.add(adminsearchbookbytitleorauthorbtn);
		
		adminsearchbookbygenrelbl=new JLabel("Search By Genre:");
		adminsearchbookbygenrelbl.setBounds(200,270,400,40);
		adminsearchbookbygenrelbl.setFont(boldfont);
		adminviewormanagebookpanel.add(adminsearchbookbygenrelbl);
		
		adminsearchbookbygenrecbox.setBounds(600,270,250,30);
		adminsearchbookbygenrecbox.setFont(typingfont);
		adminviewormanagebookpanel.add(adminsearchbookbygenrecbox);
		
		adminupdatebookbtn=new JButton("Update Book");
		adminupdatebookbtn.setBounds(350,750,250,30);
		adminupdatebookbtn.setFont(boldfont);
		adminupdatebookbtn.setBackground(new Color(245,200,150));
		adminviewormanagebookpanel.add(adminupdatebookbtn);
		
		admindeletebookbtn=new JButton("Delete Book");
		admindeletebookbtn.setBounds(700,750,250,30);
		admindeletebookbtn.setFont(boldfont);
		admindeletebookbtn.setBackground(new Color(245,200,150));
		adminviewormanagebookpanel.add(admindeletebookbtn);
		
		ActionListener loadTable=new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				String keyword=adminsearchbookbytitleorauthortxt.getText();
				String genrechoice=(String)adminsearchbookbygenrecbox.getSelectedItem();
				JScrollPane pane=backend.userSearchBook(keyword,genrechoice);
				
				adminviewormanagebookpanel.remove(adminviewormanagebookscrollpane);
				adminviewormanagebookscrollpane=pane;
				
				adminviewormanagebookscrollpane.setBounds(30,350,1250,350);
				adminviewormanagebookpanel.add(adminviewormanagebookscrollpane);
				
				JViewport viewport=adminviewormanagebookscrollpane.getViewport();
				table=(JTable)viewport.getView();
				table.setRowSelectionAllowed(true);
				table.setColumnSelectionAllowed(false);
				table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			}
		};
		
		adminupdatebookbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				try
				{
					if(table==null)
					{
						JOptionPane.showMessageDialog(f,"No table loaded");
						return;
					}
					int row=table.getSelectedRow();
					if(row==-1)
					{
						JOptionPane.showMessageDialog(f,"Please select a row");
						return;
					}
					String adminselectedbookid=table.getValueAt(row,0).toString();
					String adminselectedbooktitle=table.getValueAt(row,1).toString();
					String adminselectedbookauthor=table.getValueAt(row,2).toString();
					String adminselectedbookgenre=table.getValueAt(row,3).toString();
					String adminselectedbooktotalcopies=table.getValueAt(row,4).toString();
					
					adminupdatetemppanel=new JPanel();
					adminupdatetemppanel.setLayout(null);
					adminupdatetemppanel.setBounds(590,220,400,400);
					adminupdatetemppanel.setBackground(Color.WHITE);
					
					adminviewormanagebookpanel.setVisible(false);
					adminupdatetemppanel.setVisible(true);
					
					JLabel tempbookidlbl=new JLabel("Book id:");
					tempbookidlbl.setBounds(20,20,120,30);
					adminupdatetemppanel.add(tempbookidlbl);
					
					JTextField tempbookidtxt=new JTextField();
					tempbookidtxt.setBounds(150,20,200,30);
					tempbookidtxt.setText(adminselectedbookid);
					tempbookidtxt.setEditable(false);
					adminupdatetemppanel.add(tempbookidtxt);
					
					JLabel tempbooktitlelbl=new JLabel("Title:");
					tempbooktitlelbl.setBounds(20,70,120,30);
					adminupdatetemppanel.add(tempbooktitlelbl);
					
					JTextField tempbooktitletxt=new JTextField();
					tempbooktitletxt.setBounds(150,70,200,30);
					tempbooktitletxt.setText(adminselectedbooktitle);
					adminupdatetemppanel.add(tempbooktitletxt);
					
					JLabel tempbookauthorlbl=new JLabel("Author:");
					tempbookauthorlbl.setBounds(20,120,120,30);
					adminupdatetemppanel.add(tempbookauthorlbl);
					
					JTextField tempbookauthortxt=new JTextField();
					tempbookauthortxt.setBounds(150,120,200,30);
					tempbookauthortxt.setText(adminselectedbookauthor);
					adminupdatetemppanel.add(tempbookauthortxt);
					
					JLabel tempbookgenrelbl=new JLabel("Genre:");
					tempbookgenrelbl.setBounds(20,170,120,30);
					adminupdatetemppanel.add(tempbookgenrelbl);
					
					JComboBox <String> tempbookgenrecbox=new JComboBox<String>();
					tempbookgenrecbox.addItem("Science");
					tempbookgenrecbox.addItem("Fiction");
					tempbookgenrecbox.addItem("Self-help");
					tempbookgenrecbox.addItem("History");
					tempbookgenrecbox.setBounds(150,170,200,30);
					tempbookgenrecbox.setSelectedItem(adminselectedbookgenre);
					adminupdatetemppanel.add(tempbookgenrecbox);
					
					JLabel tempbooktotalcopieslbl=new JLabel("Total Copies:");
					tempbooktotalcopieslbl.setBounds(20,220,120,30);
					adminupdatetemppanel.add(tempbooktotalcopieslbl);
					
					JTextField tempbooktotalcopiestxt=new JTextField();
					tempbooktotalcopiestxt.setBounds(150,220,200,30);
					tempbooktotalcopiestxt.setText(adminselectedbooktotalcopies);
					adminupdatetemppanel.add(tempbooktotalcopiestxt);
					
					JButton adminupdatebookdetailsbtn=new JButton("Update");
					adminupdatebookdetailsbtn.setBounds(110,300,180,50);
					adminupdatebookdetailsbtn.setFont(boldfont);
					adminupdatebookdetailsbtn.setBackground(new Color(245,200,150));
					adminupdatetemppanel.add(adminupdatebookdetailsbtn);
					
					adminupdatebookdetailsbtn.addActionListener(new ActionListener()
					{
						public void actionPerformed(ActionEvent ae)
						{
							try
							{
								if(tempbookidtxt.getText().isEmpty() || tempbooktitletxt.getText().isEmpty() || tempbookauthortxt.getText().isEmpty() || tempbooktotalcopiestxt.getText().isEmpty())
								{
									JOptionPane.showMessageDialog(f,"Please fill all the fields");
									return;
								}
								
								if(Integer.parseInt(tempbooktotalcopiestxt.getText())<=0)
								{
									JOptionPane.showMessageDialog(f,"Total copies should be greater than 0");
									return;
								}
			
								backend.updateBookDetails(Integer.parseInt(tempbookidtxt.getText()),tempbooktitletxt.getText(),tempbookauthortxt.getText(),(String)tempbookgenrecbox.getSelectedItem(),Integer.parseInt(tempbooktotalcopiestxt.getText()));
								
								if(backend.success)
								{
									JOptionPane.showMessageDialog(f,"Updated book details successfully");
									adminupdatetemppanel.setVisible(false);
									adminviewormanagebookpanel.setVisible(true);
									adminsearchbookbytitleorauthorbtn.doClick();
								}
								
								else
								{
									JOptionPane.showMessageDialog(f,"Updation failed");
								}
							}
							catch(Exception e)
							{
								JOptionPane.showMessageDialog(f,"Invalid values");
							}
							
						}
					});
					
					bgimagepanel.add(adminupdatetemppanel);
					
					
					bgimagepanel.validate();
					bgimagepanel.repaint();
				}
				catch(Exception e)
				{
					JOptionPane.showMessageDialog(f,"Please select a valid row");
				}
			}
		});
		
		admindeletebookbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				try
				{
					if(table==null)
					{
						JOptionPane.showMessageDialog(f,"No table loaded");
						return;
					}
					int row=table.getSelectedRow();
					if(row==-1)
					{
						JOptionPane.showMessageDialog(f,"Please select a row");
						return;
					}
					String adminselectedbookid=table.getValueAt(row,0).toString();
					
					int confirm=JOptionPane.showConfirmDialog(f,"Are you sure you want to delete this book?","Delete Book",JOptionPane.YES_NO_OPTION);
					
					if(confirm==JOptionPane.YES_OPTION)
					{
						backend.deleteBook(Integer.parseInt(adminselectedbookid));
						if(backend.success)
						{
							JOptionPane.showMessageDialog(f,"Book Deleted Successfully");
							loadTable.actionPerformed(null);
						}
						else
						{
							JOptionPane.showMessageDialog(f,"Book Deletion is blocked");
						}
					}
				}
				catch(Exception e)
				{
					JOptionPane.showMessageDialog(f,"Please select a valid row");
					return;
				}
			}
		});
		
		
		adminsearchbookbytitleorauthorbtn.addActionListener(loadTable);
		adminsearchbookbygenrecbox.addActionListener(loadTable);
		
		backbtn=new JButton("Back");
		backbtn.setBounds(10,165,70,20);
		backbtn.setBackground(new Color(245,200,150));
		adminviewormanagebookpanel.add(backbtn);
						
		backbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				adminviewormanagebookpanel.setVisible(false);
				adminoptionspanel.setVisible(true);
			}
		});
		
		bgimagepanel.validate();
		bgimagepanel.repaint();
	}
	
	void adminborrowedrecordsfn()
	{
		adminoptionspanel.setVisible(false);
		
		adminborrowedrecordspanel=new JPanel();
		adminborrowedrecordspanel.setLayout(null);
		adminborrowedrecordspanel.setBounds(120,30,1300,800);
		adminborrowedrecordspanel.setBackground(Color.WHITE);
		adminborrowedrecordspanel.setVisible(true);
			
		bgimagepanel.add(adminborrowedrecordspanel);
			
		LMSHeadingPanel lmsheadingpanel=new LMSHeadingPanel();
		lmsheadingpanel.setLayout(null);
		lmsheadingpanel.setBounds(80,10,1000,140);
		lmsheadingpanel.setOpaque(false);
		adminborrowedrecordspanel.add(lmsheadingpanel);
		
		JLabel headinglbl=new JLabel("Borrowed Records");
		headinglbl.setBounds(520,150,350,70);
		headinglbl.setFont(boldfont);
		adminborrowedrecordspanel.add(headinglbl);
		
		adminborrowedrecordsscrollpane=new JScrollPane();
		adminborrowedrecordsscrollpane.setBounds(30,380,1250,350);
		adminborrowedrecordspanel.add(adminborrowedrecordsscrollpane);
		
		adminsearchbyusernamelbl=new JLabel("Search By Username:");
		adminsearchbyusernamelbl.setBounds(230,190,400,70);
		adminsearchbyusernamelbl.setFont(boldfont);
		adminborrowedrecordspanel.add(adminsearchbyusernamelbl);
		
		adminsearchbyusernametxt=new JTextField();
		adminsearchbyusernametxt.setBounds(600,210,340,30);
		adminsearchbyusernametxt.setFont(typingfont);
		adminborrowedrecordspanel.add(adminsearchbyusernametxt);
		
		adminsearchbyusernamebtn=new JButton("Search");
		adminsearchbyusernamebtn.setBounds(970,210,170,30);
		adminsearchbyusernamebtn.setFont(boldfont);
		adminsearchbyusernamebtn.setBackground(new Color(245,200,150));
		adminborrowedrecordspanel.add(adminsearchbyusernamebtn);
		
		adminsearchbybooktitlelbl=new JLabel("Search By Book Title:");
		adminsearchbybooktitlelbl.setBounds(230,270,400,70);
		adminsearchbybooktitlelbl.setFont(boldfont);
		adminborrowedrecordspanel.add(adminsearchbybooktitlelbl);
		
		adminsearchbybooktitletxt=new JTextField();
		adminsearchbybooktitletxt.setBounds(600,290,340,30);
		adminsearchbybooktitletxt.setFont(typingfont);
		adminborrowedrecordspanel.add(adminsearchbybooktitletxt);
		
		adminsearchbybooktitlebtn=new JButton("Search");
		adminsearchbybooktitlebtn.setBounds(970,290,170,30);
		adminsearchbybooktitlebtn.setFont(boldfont);
		adminsearchbybooktitlebtn.setBackground(new Color(245,200,150));
		adminborrowedrecordspanel.add(adminsearchbybooktitlebtn);
		
		ActionListener loadTable=new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				String name=adminsearchbyusernametxt.getText();
				String title=adminsearchbybooktitletxt.getText();
				JScrollPane pane=backend.adminViewBorrowedRecordsTable(name,title);
				
				adminborrowedrecordspanel.remove(adminborrowedrecordsscrollpane);
				adminborrowedrecordsscrollpane=pane;
				
				adminborrowedrecordsscrollpane.setBounds(30,380,1250,800);
				adminborrowedrecordspanel.add(adminborrowedrecordsscrollpane);
				
				adminborrowedrecordspanel.validate();
				adminborrowedrecordspanel.repaint();
			}
		};
		
		adminsearchbyusernamebtn.addActionListener(loadTable);
		adminsearchbybooktitlebtn.addActionListener(loadTable);
		
		backbtn=new JButton("Back");
		backbtn.setBounds(10,165,70,20);
		backbtn.setBackground(new Color(245,200,150));
		adminborrowedrecordspanel.add(backbtn);
						
		backbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				adminborrowedrecordspanel.setVisible(false);
				adminoptionspanel.setVisible(true);
			}
		});
		
		loadTable.actionPerformed(null);
		
		bgimagepanel.validate();
		bgimagepanel.repaint();
	}
	
	void loadUserOptions()
	{
		userloginpanel.setVisible(false);
		
		useroptionspanel=new JPanel();
		useroptionspanel.setLayout(null);
		useroptionspanel.setBounds(400,90,750,580);
		useroptionspanel.setBackground(Color.WHITE);
		useroptionspanel.setVisible(true);
			
		bgimagepanel.add(useroptionspanel);
			
		LMSHeadingPanel lmsheadingpanel=new LMSHeadingPanel();
		lmsheadingpanel.setLayout(null);
		lmsheadingpanel.setBounds(80,10,540,160);
		lmsheadingpanel.setOpaque(false);
		useroptionspanel.add(lmsheadingpanel);
		
		welcomeuserlbl=new JLabel("Welcome,"+welcomeuserdetails[0]+"!");
		welcomeuserlbl.setBounds(250,170,330,60);
		welcomeuserlbl.setFont(boldfont);
		useroptionspanel.add(welcomeuserlbl);
		
		usersearchbookbtn=new JButton("Search Books");
		usersearchbookbtn.setBounds(30,250,330,60);
		usersearchbookbtn.setFont(boldfont);
		usersearchbookbtn.setBackground(new Color(245,200,150));
		useroptionspanel.add(usersearchbookbtn);
		
		usersearchbookbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				userSearchBookfn();
			}
		});
		
		userviewallbookbtn=new JButton("View All Books");
		userviewallbookbtn.setBounds(395,250,330,60);
		userviewallbookbtn.setFont(boldfont);
		userviewallbookbtn.setBackground(new Color(245,200,150));
		useroptionspanel.add(userviewallbookbtn);
		
		userviewallbookbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				userViewAllBookfn();
			}
		});
		
		userborrowbookbtn=new JButton("Borrow Book");
		userborrowbookbtn.setBounds(30,360,330,60);
		userborrowbookbtn.setFont(boldfont);
		userborrowbookbtn.setBackground(new Color(245,200,150));
		useroptionspanel.add(userborrowbookbtn);
		
		userborrowbookbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				userBorrowBookfn();
			}
		});
		
		userborrowedbookbtn=new JButton("Return Book");
		userborrowedbookbtn.setBounds(395,360,330,60);
		userborrowedbookbtn.setFont(boldfont);
		userborrowedbookbtn.setBackground(new Color(245,200,150));
		useroptionspanel.add(userborrowedbookbtn);
		
		userborrowedbookbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				if(!backend.userHasBorrowedBooks(welcomeuserdetails[2]))
				{
					JOptionPane.showMessageDialog(f,"You have not borrowed any books");
					return;
				}
				userreturnbookfn();
			}
		});
		
		userprofilebtn=new JButton("My Profile");
		userprofilebtn.setBounds(30,470,330,60);
		userprofilebtn.setFont(boldfont);
		userprofilebtn.setBackground(new Color(245,200,150));
		useroptionspanel.add(userprofilebtn);
		
		userprofilebtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				userUpdateProfilefn();
			}
		});
		
		userlogoutbtn=new JButton("Logout");
		userlogoutbtn.setBounds(395,470,330,60);
		userlogoutbtn.setFont(boldfont);
		userlogoutbtn.setBackground(new Color(245,200,150));
		useroptionspanel.add(userlogoutbtn);
		
		userlogoutbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				userlogoutfn();
			}
		});
		
		bgimagepanel.validate();
		bgimagepanel.repaint();
	}
	
	void loadUserSignupComponents()
	{
		userloginpanel.setVisible(false);
		
		usersignuppanel=new JPanel();
		usersignuppanel.setLayout(null);
		usersignuppanel.setBounds(470,90,570,690);
		usersignuppanel.setBackground(Color.WHITE);
		usersignuppanel.setVisible(true);
			
		bgimagepanel.add(usersignuppanel);
			
		LMSHeadingPanel lmsheadingpanel=new LMSHeadingPanel();
		lmsheadingpanel.setLayout(null);
		lmsheadingpanel.setBounds(80,10,450,160);
		lmsheadingpanel.setOpaque(false);
		usersignuppanel.add(lmsheadingpanel);
	
		usernamesignuplbl=new JLabel("Username");
		usernamesignuplbl.setBounds(45,160,200,100);
		usernamesignuplbl.setFont(boldfont);
		usersignuppanel.add(usernamesignuplbl);
	
		usernamesignuptxt=new JTextField();
		usernamesignuptxt.setBounds(320,180,200,50);
		usernamesignuptxt.setFont(typingfont);
		usersignuppanel.add(usernamesignuptxt);
		
		passwordsignuplbl=new JLabel("Password");
		passwordsignuplbl.setBounds(45,240,200,100);
		passwordsignuplbl.setFont(boldfont);
		usersignuppanel.add(passwordsignuplbl);
	
		passwordsignuptxt=new JPasswordField();
		passwordsignuptxt.setBounds(320,260,200,50);
		passwordsignuptxt.setFont(typingfont);
		usersignuppanel.add(passwordsignuptxt);
		
		confirmpasswordsignuplbl=new JLabel("Confirm Password");
		confirmpasswordsignuplbl.setBounds(45,320,300,100);
		confirmpasswordsignuplbl.setFont(boldfont);
		usersignuppanel.add(confirmpasswordsignuplbl);
	
		confirmpasswordsignuptxt=new JPasswordField();
		confirmpasswordsignuptxt.setBounds(320,340,200,50);
		confirmpasswordsignuptxt.setFont(typingfont);
		usersignuppanel.add(confirmpasswordsignuptxt);
		
		emailsignuplbl=new JLabel("Email");
		emailsignuplbl.setBounds(45,400,200,100);
		emailsignuplbl.setFont(boldfont);
		usersignuppanel.add(emailsignuplbl);
		
		emailsignuptxt=new JTextField();
		emailsignuptxt.setBounds(320,420,200,50);
		emailsignuptxt.setFont(typingfont);
		usersignuppanel.add(emailsignuptxt);
		
		phonenosignuplbl=new JLabel("Phone");
		phonenosignuplbl.setBounds(45,480,200,100);
		phonenosignuplbl.setFont(boldfont);
		usersignuppanel.add(phonenosignuplbl);
		
		phonenosignuptxt=new JTextField();
		phonenosignuptxt.setBounds(320,500,200,50);
		phonenosignuptxt.setFont(typingfont);
		usersignuppanel.add(phonenosignuptxt);
		
		usersignupbtn=new JButton("Signup");
		usersignupbtn.setBounds(190,570,170,50);
		usersignupbtn.setFont(boldfont);
		usersignupbtn.setBackground(new Color(245,200,150));
		usersignuppanel.add(usersignupbtn);
		
		usersignupbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				String username=usernamesignuptxt.getText();
				String password=new String(passwordsignuptxt.getPassword());
				String emailid=emailsignuptxt.getText();
				String phoneno=phonenosignuptxt.getText();
				if(validateUserSignup())
					addNewUser(username,password,emailid,phoneno);
			}
		});
		
		alreadyaccountlbl=new JLabel("Already have an account?");
		alreadyaccountlbl.setBounds(180,630,300,20);
		usersignuppanel.add(alreadyaccountlbl);
					
		userlogininsignupbtn=new JButton("Login");
		userlogininsignupbtn.setBounds(300,630,100,20);
		userlogininsignupbtn.setOpaque(false);
		userlogininsignupbtn.setContentAreaFilled(false);
		userlogininsignupbtn.setBorderPainted(false);
		usersignuppanel.add(userlogininsignupbtn);
		
		userlogininsignupbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				usersignuppanel.setVisible(false);
				userloginpanel.setVisible(true);
			}
		});
	
		backbtn=new JButton("Back");
		backbtn.setBounds(10,170,70,20);
		backbtn.setBackground(new Color(245,200,150));
		usersignuppanel.add(backbtn);
							
		backbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				usersignuppanel.setVisible(false);
				userloginpanel.setVisible(true);
			}
		});
	
		bgimagepanel.validate();
		bgimagepanel.repaint();
	}
	
	boolean validateUserSignup()
	{
		try
		{
			String username=usernamesignuptxt.getText();
			String password=new String(passwordsignuptxt.getPassword());
			String password2=new String(confirmpasswordsignuptxt.getPassword());
			String emailid=emailsignuptxt.getText();
			String phoneno=phonenosignuptxt.getText();
			
			if(username.equals("") || password.equals("") || password2.equals("") || emailid.equals("") || phoneno.equals(""))
			{
				JOptionPane.showMessageDialog(f,"Please fill all the fields");
				return false;
			}

			else
			{
				if(password.length()<8)
				{
					JOptionPane.showMessageDialog(f,"Password must contain atleast 8 characters");
					return false;
				}
										 
				boolean hasUpper=false;
				boolean hasLower=false;
				boolean hasDigit=false;
				boolean hasSpecial=false;
				 
				for(int i=0;i<password.length();i++)
				{
					char c=password.charAt(i);
					if(Character.isUpperCase(c))
					{
						hasUpper=true;
					}
					else if(Character.isLowerCase(c))
					{
						hasLower=true;
					}
					else if(Character.isDigit(c))
					{
						hasDigit=true;
					} 
					else if(!Character.isLetterOrDigit(c))
					{
						hasSpecial=true;
					}
				}
				
				if(hasDigit!=true)
				{
					JOptionPane.showMessageDialog(f,"Password must contain atleast one digit");
					return false;
				}

				if(hasUpper!=true)
				{
					JOptionPane.showMessageDialog(f,"Password must contain atleast one uppercase character");
					return false;
				}

				if(hasLower!=true)
				{
					JOptionPane.showMessageDialog(f,"Password must contain atleast one lowercase character");
					return false;
				}

				if(hasSpecial!=true)
				{
					JOptionPane.showMessageDialog(f,"Password must contain atleast one special character");
					return false;
				}

				else
				{
					if(!password.equals(password2))
					{
						JOptionPane.showMessageDialog(f,"Passwords do not match");
						return false;
					}
				}
				
				if (!emailid.endsWith("@gmail.com"))
				{
					JOptionPane.showMessageDialog(f, "Invalid email id");
					return false;
				}

				char ch='@';

				if(emailid.indexOf(ch)!=emailid.lastIndexOf(ch))
				{
					JOptionPane.showMessageDialog(f, "Invalid email id");
					return false; 
				}

				if(emailid.contains(" ") || emailid.contains("..") || emailid.contains("-"))
				{
					JOptionPane.showMessageDialog(f, "Invalid email id");
					return false;
				}

				char firstch=emailid.charAt(0);

				if(!Character.isLetter(firstch) && !Character.isDigit(firstch))
				{
					JOptionPane.showMessageDialog(f, "Invalid email id");
					return false; 
				}

				if(phoneno.length()==10)
				{
					Long phoneno2=Long.parseLong(phoneno);
					char pn=phoneno.charAt(0);
					if(pn=='0' || pn=='1' || pn=='2' || pn=='3' || pn=='4' || pn=='5')
					{
						JOptionPane.showMessageDialog(f,"Please fill valid phone number");
						return false;
					}
				}
				
				else
				{
					JOptionPane.showMessageDialog(f,"Please fill valid phone number");
					return false;
				}
			}
			return true;
		}
		catch(Exception e)
		{
			JOptionPane.showMessageDialog(f,"Please fill valid details");
			e.printStackTrace();
			return false;
		}
	}
	
	void addNewUser(String username,String password,String emailid,String phoneno)
	{
		
		backend.userSignup(username,password,emailid,phoneno);
		
		if(backend.userExists)
		{
			JOptionPane.showMessageDialog(f,"User already exists");
			return;
		}
		
		else if(backend.success)
		{
			JOptionPane.showMessageDialog(f,"Registration successful");
			usersignuppanel.setVisible(false);
			emaillogintxt.setText("");
			passwdlogintxt.setText("");
			userloginpanel.setVisible(true);
		}
		else
		{
			JOptionPane.showMessageDialog(f,"Database error");
		}
	}
	
	void userUpdateProfilefn()
	{
		useroptionspanel.setVisible(false);
		
		userupdateprofilepanel=new JPanel();
		userupdateprofilepanel.setLayout(null);
		userupdateprofilepanel.setBounds(470,90,570,690);
		userupdateprofilepanel.setBackground(Color.WHITE);
		userupdateprofilepanel.setVisible(true);
			
		bgimagepanel.add(userupdateprofilepanel);
			
		LMSHeadingPanel lmsheadingpanel=new LMSHeadingPanel();
		lmsheadingpanel.setLayout(null);
		lmsheadingpanel.setBounds(80,10,450,160);
		lmsheadingpanel.setOpaque(false);
		userupdateprofilepanel.add(lmsheadingpanel);
		
		JLabel headinglbl=new JLabel("My Profile");
		headinglbl.setBounds(200,160,200,70);
		headinglbl.setFont(boldfont);
		userupdateprofilepanel.add(headinglbl);
		
		usernamesignuplbl=new JLabel("Username");
		usernamesignuplbl.setBounds(45,200,200,100);
		usernamesignuplbl.setFont(boldfont);
		userupdateprofilepanel.add(usernamesignuplbl);
	
		usernamesignuptxt=new JTextField();
		usernamesignuptxt.setBounds(320,220,200,50);
		usernamesignuptxt.setFont(typingfont);
		usernamesignuptxt.setText(welcomeuserdetails[0]);
		userupdateprofilepanel.add(usernamesignuptxt);
		
		passwordsignuplbl=new JLabel("Password");
		passwordsignuplbl.setBounds(45,280,200,100);
		passwordsignuplbl.setFont(boldfont);
		userupdateprofilepanel.add(passwordsignuplbl);
	
		passwordsignuptxt=new JPasswordField();
		passwordsignuptxt.setBounds(320,300,200,50);
		passwordsignuptxt.setFont(typingfont);
		passwordsignuptxt.setText(welcomeuserdetails[1]);
		userupdateprofilepanel.add(passwordsignuptxt);
		
		confirmpasswordsignuplbl=new JLabel("Confirm Password");
		confirmpasswordsignuplbl.setBounds(45,360,300,100);
		confirmpasswordsignuplbl.setFont(boldfont);
		userupdateprofilepanel.add(confirmpasswordsignuplbl);
	
		confirmpasswordsignuptxt=new JPasswordField();
		confirmpasswordsignuptxt.setBounds(320,380,200,50);
		confirmpasswordsignuptxt.setFont(typingfont);
		confirmpasswordsignuptxt.setText(welcomeuserdetails[1]);
		userupdateprofilepanel.add(confirmpasswordsignuptxt);
		
		emailsignuplbl=new JLabel("Email");
		emailsignuplbl.setBounds(45,440,200,100);
		emailsignuplbl.setFont(boldfont);
		userupdateprofilepanel.add(emailsignuplbl);
		
		emailsignuptxt=new JTextField();
		emailsignuptxt.setBounds(320,460,200,50);
		emailsignuptxt.setFont(typingfont);
		emailsignuptxt.setText(welcomeuserdetails[2]);
		userupdateprofilepanel.add(emailsignuptxt);
		
		phonenosignuplbl=new JLabel("Phone");
		phonenosignuplbl.setBounds(45,520,200,100);
		phonenosignuplbl.setFont(boldfont);
		userupdateprofilepanel.add(phonenosignuplbl);
		
		phonenosignuptxt=new JTextField();
		phonenosignuptxt.setBounds(320,550,200,50);
		phonenosignuptxt.setFont(typingfont);
		phonenosignuptxt.setText(welcomeuserdetails[3]);
		userupdateprofilepanel.add(phonenosignuptxt);
		
		userprofileupdatebtn=new JButton("Update");
		userprofileupdatebtn.setBounds(190,610,170,50);
		userprofileupdatebtn.setFont(boldfont);
		userprofileupdatebtn.setBackground(new Color(245,200,150));
		userupdateprofilepanel.add(userprofileupdatebtn);
		
		userprofileupdatebtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				try
				{
					if(validateUserSignup())
					{
						
						backend.userProfileUpdate(usernamesignuptxt.getText(),new String(passwordsignuptxt.getPassword()),emailsignuptxt.getText(),phonenosignuptxt.getText(),welcomeuserdetails[2]);

						if(backend.success)
						{
							JOptionPane.showMessageDialog(f,"Updated details successfully");
							userupdateprofilepanel.setVisible(false);
							emaillogintxt.setText("");
							passwdlogintxt.setText("");
							userloginpanel.setVisible(true);
						}
						
						else
						{
							JOptionPane.showMessageDialog(f,"Error in updating details");
						}
					}
				}
				catch(Exception e)
				{
					JOptionPane.showMessageDialog(f,"Error in updating");
					e.printStackTrace();
				}
			}
		});
		
		backbtn=new JButton("Back");
		backbtn.setBounds(10,170,70,20);
		backbtn.setBackground(new Color(245,200,150));
		userupdateprofilepanel.add(backbtn);
							
		backbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				userupdateprofilepanel.setVisible(false);
				useroptionspanel.setVisible(true);
			}
		});
		
		bgimagepanel.validate();
		bgimagepanel.repaint();
	}
	
	void userViewAllBookfn()
	{
		useroptionspanel.setVisible(false);
		
		userviewallbookpanel=new JPanel();
		userviewallbookpanel.setLayout(null);
		userviewallbookpanel.setBounds(120,30,1300,800);
		userviewallbookpanel.setBackground(Color.WHITE);
		userviewallbookpanel.setVisible(true);
			
		bgimagepanel.add(userviewallbookpanel);
			
		LMSHeadingPanel lmsheadingpanel=new LMSHeadingPanel();
		lmsheadingpanel.setLayout(null);
		lmsheadingpanel.setBounds(80,10,1000,140);
		lmsheadingpanel.setOpaque(false);
		userviewallbookpanel.add(lmsheadingpanel);
		
		JLabel headinglbl=new JLabel("View Books");
		headinglbl.setBounds(550,140,200,70);
		headinglbl.setFont(boldfont);
		userviewallbookpanel.add(headinglbl);
		
		userviewallbookgenrelbl=new JLabel("Genre");
		userviewallbookgenrelbl.setBounds(480,180,400,70);
		userviewallbookgenrelbl.setFont(boldfont);
		userviewallbookpanel.add(userviewallbookgenrelbl);
		
		userviewallbookcbox.setBounds(620,200,200,30);
		userviewallbookcbox.setFont(typingfont);
		userviewallbookpanel.add(userviewallbookcbox);
		
		String genrechoice=(String)userviewallbookcbox.getSelectedItem();
		userviewallbookscrollpane=backend.userViewAllBook(genrechoice);
		userviewallbookscrollpane.setBounds(30,280,1250,800);
		userviewallbookpanel.add(userviewallbookscrollpane);
		
		
		userviewallbookcbox.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				String choice=(String)userviewallbookcbox.getSelectedItem();
				JScrollPane pane=backend.userViewAllBook(choice);
				
				userviewallbookpanel.remove(userviewallbookscrollpane);
				userviewallbookscrollpane=pane;
				
				pane.setBounds(30,280,1250,800);
				userviewallbookpanel.add(pane);
				
				userviewallbookpanel.validate();
				userviewallbookpanel.repaint();
			}
		});
		
		backbtn=new JButton("Back");
		backbtn.setBounds(10,170,70,20);
		backbtn.setBackground(new Color(245,200,150));
		userviewallbookpanel.add(backbtn);
							
		backbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				userviewallbookpanel.setVisible(false);
				useroptionspanel.setVisible(true);
			}
		});
		
		bgimagepanel.validate();
		bgimagepanel.repaint();
	}
	
	void userSearchBookfn()
	{
		useroptionspanel.setVisible(false);
		
		usersearchbookpanel=new JPanel();
		usersearchbookpanel.setLayout(null);
		usersearchbookpanel.setBounds(120,30,1300,800);
		usersearchbookpanel.setBackground(Color.WHITE);
		usersearchbookpanel.setVisible(true);
			
		bgimagepanel.add(usersearchbookpanel);
			
		LMSHeadingPanel lmsheadingpanel=new LMSHeadingPanel();
		lmsheadingpanel.setLayout(null);
		lmsheadingpanel.setBounds(80,10,1000,140);
		lmsheadingpanel.setOpaque(false);
		usersearchbookpanel.add(lmsheadingpanel);
		
		JLabel headinglbl=new JLabel("Search Book");
		headinglbl.setBounds(550,130,300,70);
		headinglbl.setFont(boldfont);
		usersearchbookpanel.add(headinglbl);
		
		usersearchbookscrollpane=new JScrollPane();
		usersearchbookscrollpane.setBounds(30,280,1250,800);
		usersearchbookpanel.add(usersearchbookscrollpane);
		
		usersearchbooklbl=new JLabel("Search by Title/Author");
		usersearchbooklbl.setBounds(230,170,400,70);
		usersearchbooklbl.setFont(boldfont);
		usersearchbookpanel.add(usersearchbooklbl);
		
		usersearchbooktxt=new JTextField();
		usersearchbooktxt.setBounds(600,190,340,30);
		usersearchbooktxt.setFont(typingfont);
		usersearchbookpanel.add(usersearchbooktxt);
		
		usersearchbookbtn2=new JButton("Search");
		usersearchbookbtn2.setBounds(970,190,170,30);
		usersearchbookbtn2.setFont(boldfont);
		usersearchbookpanel.add(usersearchbookbtn2);
		
		usersearchbookpanel.validate();
		usersearchbookpanel.repaint();
		
		usersearchbookbtn2.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				String keyword=usersearchbooktxt.getText();
				String genrechoice=(String)usersearchbookcbox.getSelectedItem();
				JScrollPane pane=backend.userSearchBook(keyword,genrechoice);
				
				usersearchbookpanel.remove(usersearchbookscrollpane);
				usersearchbookscrollpane=pane;
				
				usersearchbookscrollpane.setBounds(30,280,1250,800);
				usersearchbookpanel.add(usersearchbookscrollpane);
				
				usersearchbookpanel.validate();
				usersearchbookpanel.repaint();
			}
		});
		
		usersearchbookgenrelbl=new JLabel("Genre");
		usersearchbookgenrelbl.setBounds(230,220,400,70);
		usersearchbookgenrelbl.setFont(boldfont);
		usersearchbookpanel.add(usersearchbookgenrelbl);
		
		usersearchbookcbox.setBounds(600,240,200,30);
		usersearchbookcbox.setFont(typingfont);
		usersearchbookpanel.add(usersearchbookcbox);
		
		usersearchbookcbox.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				String keyword=usersearchbooktxt.getText();
				String genrechoice=(String)usersearchbookcbox.getSelectedItem();
				usersearchbookcbox.setSelectedIndex(0);
				JScrollPane pane=backend.userSearchBook(keyword,genrechoice);
				
				usersearchbookpanel.remove(usersearchbookscrollpane);
				usersearchbookscrollpane=pane;
				
				usersearchbookscrollpane.setBounds(30,280,1250,800);
				usersearchbookpanel.add(usersearchbookscrollpane);
				
				usersearchbookpanel.validate();
				usersearchbookpanel.repaint();
			}
		});
		
		backbtn=new JButton("Back");
		backbtn.setBounds(10,170,70,20);
		backbtn.setBackground(new Color(245,200,150));
		usersearchbookpanel.add(backbtn);
							
		backbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				usersearchbookpanel.setVisible(false);
				useroptionspanel.setVisible(true);
			}
		});
	}
	
	void userBorrowBookfn()
	{
		useroptionspanel.setVisible(false);
		
		userborrowbookpanel=new JPanel();
		userborrowbookpanel.setLayout(null);
		userborrowbookpanel.setBounds(120,30,1300,800);
		userborrowbookpanel.setBackground(Color.WHITE);
		userborrowbookpanel.setVisible(true);
			
		bgimagepanel.add(userborrowbookpanel);
			
		LMSHeadingPanel lmsheadingpanel=new LMSHeadingPanel();
		lmsheadingpanel.setLayout(null);
		lmsheadingpanel.setBounds(80,10,1000,140);
		lmsheadingpanel.setOpaque(false);
		userborrowbookpanel.add(lmsheadingpanel);
		
		userborrowbookscrollpane=new JScrollPane();
		userborrowbookscrollpane.setBounds(30,300,1250,320);
		userborrowbookpanel.add(userborrowbookscrollpane);
		
		JLabel headinglbl=new JLabel("Borrow Book");
		headinglbl.setBounds(550,130,300,70);
		headinglbl.setFont(boldfont);
		userborrowbookpanel.add(headinglbl);
		
		userborrowbooklbl=new JLabel("Search by Title/Author");
		userborrowbooklbl.setBounds(230,190,400,70);
		userborrowbooklbl.setFont(boldfont);
		userborrowbookpanel.add(userborrowbooklbl);
		
		userborrowbooktxt=new JTextField();
		userborrowbooktxt.setBounds(600,210,340,30);
		userborrowbooktxt.setFont(typingfont);
		userborrowbookpanel.add(userborrowbooktxt);
		
		usersearchbookinborrowbookbtn=new JButton("Search");
		usersearchbookinborrowbookbtn.setBounds(970,210,170,30);
		usersearchbookinborrowbookbtn.setFont(boldfont);
		userborrowbookpanel.add(usersearchbookinborrowbookbtn);
		
		userselectedbooklbl=new JLabel("Selected Book:");
		userselectedbooklbl.setBounds(60,620,220,100);
		userselectedbooklbl.setFont(boldfont);
		userborrowbookpanel.add(userselectedbooklbl);
		
		userselectedbookidlbl=new JLabel("ID:");
		userselectedbookidlbl.setBounds(320,620,50,100);
		userselectedbookidlbl.setFont(boldfont);
		userborrowbookpanel.add(userselectedbookidlbl);
		
		userselectedbookidtxt=new JTextField();
		userselectedbookidtxt.setBounds(375,655,60,30);
		userselectedbookidtxt.setFont(typingfont);
		userselectedbookidtxt.setEditable(false);
		userborrowbookpanel.add(userselectedbookidtxt);
		
		userselectedbooktitlelbl=new JLabel("Title:");
		userselectedbooktitlelbl.setBounds(460,620,150,100);
		userselectedbooktitlelbl.setFont(boldfont);
		userborrowbookpanel.add(userselectedbooktitlelbl);
		
		userselectedbooktitletxt=new JTextField();
		userselectedbooktitletxt.setBounds(550,655,200,30);
		userselectedbooktitletxt.setFont(typingfont);
		userselectedbooktitletxt.setEditable(false);
		userborrowbookpanel.add(userselectedbooktitletxt);
		
		userselectedbookavllbl=new JLabel("Available:");
		userselectedbookavllbl.setBounds(770,620,150,100);
		userselectedbookavllbl.setFont(boldfont);
		userborrowbookpanel.add(userselectedbookavllbl);
		
		userselectedbookavltxt=new JTextField();
		userselectedbookavltxt.setBounds(950,655,200,30);
		userselectedbookavltxt.setFont(typingfont);
		userselectedbookavltxt.setEditable(false);
		userborrowbookpanel.add(userselectedbookavltxt);
		
		userborrowfordayslbl=new JLabel("Borrow for Days:");
		userborrowfordayslbl.setBounds(60,700,270,100);
		userborrowfordayslbl.setFont(boldfont);
		userborrowbookpanel.add(userborrowfordayslbl);
		
		userborrowfordaystxt=new JTextField();
		userborrowfordaystxt.setBounds(330,735,60,30);
		userborrowfordaystxt.setFont(typingfont);
		userborrowbookpanel.add(userborrowfordaystxt);
		
		userborrowcopieslbl=new JLabel("No of copies needed:");
		userborrowcopieslbl.setBounds(420,700,350,100);
		userborrowcopieslbl.setFont(boldfont);
		userborrowbookpanel.add(userborrowcopieslbl);
		
		userborrowcopiestxt=new JTextField();
		userborrowcopiestxt.setBounds(740,735,60,30);
		userborrowcopiestxt.setFont(typingfont);
		userborrowbookpanel.add(userborrowcopiestxt);
		
		userborrowfordaysbtn=new JButton("Borrow Book");
		userborrowfordaysbtn.setBounds(840,735,230,30);
		userborrowfordaysbtn.setFont(boldfont);
		userborrowbookpanel.add(userborrowfordaysbtn);
		
		ActionListener loadTable=new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				String keyword=userborrowbooktxt.getText();
				String genrechoice=(String)userborrowbookcbox.getSelectedItem();
				JScrollPane pane=backend.userSearchBook(keyword,genrechoice);
				
				userborrowbookpanel.remove(userborrowbookscrollpane);
				userborrowbookscrollpane=pane;
				
				userborrowbookscrollpane.setBounds(30,300,1250,320);
				userborrowbookpanel.add(userborrowbookscrollpane);
				
				JViewport viewport=userborrowbookscrollpane.getViewport();
				JTable table=(JTable)viewport.getView();
				table.setRowSelectionAllowed(true);
				table.setColumnSelectionAllowed(false);
				table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

				
				if(table!=null)
				{
					for(MouseListener ml:table.getMouseListeners()) 
					{
						table.removeMouseListener(ml);
					}
					table.addMouseListener(new MouseAdapter()
					{
						public void mouseClicked(MouseEvent me)
						{
							try
							{
								int row=table.getSelectedRow();
								
								if(row==-1)
								{
									JOptionPane.showMessageDialog(f,"Please select the row properly");
									return;
								}
								
								String userselectedbookid=table.getValueAt(row,0).toString();
								String userselectedbooktitle=table.getValueAt(row,1).toString();
								String userselectedbookavl=table.getValueAt(row,5).toString();
								
								if(userselectedbookid==null || userselectedbooktitle==null || userselectedbookavl==null)
								{
									JOptionPane.showMessageDialog(f,"Please select the row properly");
									return;
								}
								
								userselectedbookidtxt.setText(userselectedbookid);
								userselectedbooktitletxt.setText(userselectedbooktitle);
								userselectedbookavltxt.setText(userselectedbookavl);
								
								userborrowbookpanel.validate();
								userborrowbookpanel.repaint();
							}
							catch(Exception e)
							{
								JOptionPane.showMessageDialog(f,"Please select a valid row");
								return;
							}
						}
					});
				}
			}
		};
		
		userborrowbookgenrelbl=new JLabel("Genre");
		userborrowbookgenrelbl.setBounds(230,230,400,70);
		userborrowbookgenrelbl.setFont(boldfont);
		userborrowbookpanel.add(userborrowbookgenrelbl);
		
		userborrowbookcbox.setBounds(600,250,200,30);
		userborrowbookcbox.setFont(typingfont);
		userborrowbookpanel.add(userborrowbookcbox);
		
		userborrowbookpanel.validate();
		userborrowbookpanel.repaint();
		
		usersearchbookinborrowbookbtn.addActionListener(loadTable);
		userborrowbookcbox.addActionListener(loadTable);
		
		userborrowfordaysbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				if(userselectedbookidtxt.getText().isEmpty() || userselectedbooktitletxt.getText().isEmpty() || userselectedbookavltxt.getText().isEmpty())
				{
					JOptionPane.showMessageDialog(f,"Please select the row properly");
					return;
				}
				
				if(userborrowcopiestxt.getText().isEmpty())
				{
					JOptionPane.showMessageDialog(f,"Enter how many copies you want to borrow.");
					return;
				}
				
				if(userborrowfordaystxt.getText().isEmpty())
				{
					JOptionPane.showMessageDialog(f,"Enter how many days you want to borrow.");
					return;
				}
				
				try
				{
					int available=Integer.parseInt(userselectedbookavltxt.getText());
					int requested=Integer.parseInt(userborrowcopiestxt.getText());

					if(requested<=0)
					{
						JOptionPane.showMessageDialog(f,"Invalid number of copies.");
						return;
					}
					
					if(requested>available)
					{
						JOptionPane.showMessageDialog(f,"Not enough copies available.");
						return;
					}
					
					if(Integer.parseInt(userborrowfordaystxt.getText())<=0)
					{
						JOptionPane.showMessageDialog(f,"Enter valid no of days to borrow.");
						return;
					}
					
					if(Integer.parseInt(userborrowfordaystxt.getText())>7)
					{
						JOptionPane.showMessageDialog(f,"Maximium duration is 7 days.");
						return;
					}
					
					backend.userBorrowBook(welcomeuserdetails,Integer.parseInt(userselectedbookidtxt.getText()),requested,Integer.parseInt(userborrowfordaystxt.getText()));
					if(backend.success1 && backend.success2)
					{
						JOptionPane.showMessageDialog(f,"Thank you");
						userselectedbookidtxt.setText("");
						userselectedbookavltxt.setText("");
						userselectedbooktitletxt.setText("");
						userborrowcopiestxt.setText("");
						userborrowcopiestxt.setText("");
						userborrowfordaystxt.setText("");
						
						usersearchbookinborrowbookbtn.doClick();
					}						
					
					else
					{
						JOptionPane.showMessageDialog(f,"Either the entered no of copies is invalid or not enough copies available");
						return;
					}
				}
				catch(Exception e)
				{
					JOptionPane.showMessageDialog(f,"Enter only numbers");
				}
			}
		});
		
		backbtn=new JButton("Back");
		backbtn.setBounds(10,170,70,20);
		backbtn.setBackground(new Color(245,200,150));
		userborrowbookpanel.add(backbtn);
							
		backbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				userborrowbookpanel.setVisible(false);
				useroptionspanel.setVisible(true);
			}
		});
		
		userborrowbookpanel.validate();
		userborrowbookpanel.repaint();
	}
	
	void userreturnbookfn()
	{
		useroptionspanel.setVisible(false);
		
		userreturnbookpanel=new JPanel();
		userreturnbookpanel.setLayout(null);
		userreturnbookpanel.setBounds(120,30,1300,800);
		userreturnbookpanel.setBackground(Color.WHITE);
		userreturnbookpanel.setVisible(true);
			
		bgimagepanel.add(userreturnbookpanel);
			
		LMSHeadingPanel lmsheadingpanel=new LMSHeadingPanel();
		lmsheadingpanel.setLayout(null);
		lmsheadingpanel.setBounds(80,10,1000,140);
		lmsheadingpanel.setOpaque(false);
		userreturnbookpanel.add(lmsheadingpanel);
		
		JLabel headinglbl=new JLabel("Return Book");
		headinglbl.setBounds(550,150,200,70);
		headinglbl.setFont(boldfont);
		userreturnbookpanel.add(headinglbl);
		
		userreturnbookscrollpane=new JScrollPane();
		userreturnbookscrollpane.setBounds(30,280,1250,350);
		userreturnbookpanel.add(userreturnbookscrollpane);
		
		usersearchbooklbl=new JLabel("Search by Title/Author");
		usersearchbooklbl.setBounds(230,190,400,70);
		usersearchbooklbl.setFont(boldfont);
		userreturnbookpanel.add(usersearchbooklbl);
		
		usersearchbooktxt=new JTextField();
		usersearchbooktxt.setBounds(600,210,340,30);
		usersearchbooktxt.setFont(typingfont);
		userreturnbookpanel.add(usersearchbooktxt);
		
		usersearchbookbtn2=new JButton("Search");
		usersearchbookbtn2.setBounds(970,210,170,30);
		usersearchbookbtn2.setFont(boldfont);
		userreturnbookpanel.add(usersearchbookbtn2);
		
		ActionListener loadTable=new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				String keyword=usersearchbooktxt.getText();
				BorrowedBooksResult result=backend.borrowedBookstableCreation(welcomeuserdetails,keyword);
				
				JScrollPane newPane = result.scrollPane;
				details = result.userBorrowDetails; 
				
				userreturnbookpanel.remove(userreturnbookscrollpane);
				userreturnbookscrollpane=newPane;
				
				userreturnbookscrollpane.setBounds(30,280,1250,350);
				userreturnbookpanel.add(userreturnbookscrollpane);
				
				JViewport viewport=userreturnbookscrollpane.getViewport();
				JTable table=(JTable)viewport.getView();
				table.setRowSelectionAllowed(true);
				table.setColumnSelectionAllowed(false);
				table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

				
				if(table!=null)
				{
					for(MouseListener ml:table.getMouseListeners()) 
					{
						table.removeMouseListener(ml);
					}
					table.addMouseListener(new MouseAdapter()
					{
						public void mouseClicked(MouseEvent me)
						{
							try
							{
								int row=table.getSelectedRow();
								
								if(row==-1)
								{
									JOptionPane.showMessageDialog(f,"Please select the row properly");
									return;
								}
								
								String borrowId=table.getValueAt(row,0).toString();
								String bookId=table.getValueAt(row,1).toString();
								String title=table.getValueAt(row,2).toString();
								String borrowDate=table.getValueAt(row,3).toString();
								String dueDate=table.getValueAt(row,4).toString();
								String copies=table.getValueAt(row,5).toString();
								
								userselectedbookidtxt.setText(bookId);
								userselectedbooktitletxt.setText(title);
								userselectedbookcopiestxt.setText(copies);
								userborrowdatetxt.setText(borrowDate);
								userduedatetxt.setText(dueDate);
								
								details[0] = borrowId; 
								details[2] = bookId;   
								details[4] = dueDate;  
								details[5] = copies; 
								
								userreturnbookpanel.validate();
								userreturnbookpanel.repaint();
							}
							catch(Exception e)
							{
								JOptionPane.showMessageDialog(f,"Please select a valid row");
								return;
							}
						}
					});
				}
			}
		};
		
		usersearchbookbtn2.addActionListener(loadTable);
		
		userselectedbooklbl=new JLabel("Selected Book:");
		userselectedbooklbl.setBounds(60,620,220,100);
		userselectedbooklbl.setFont(boldfont);
		userreturnbookpanel.add(userselectedbooklbl);
		
		userselectedbookidlbl=new JLabel("ID:");
		userselectedbookidlbl.setBounds(320,620,50,100);
		userselectedbookidlbl.setFont(boldfont);
		userreturnbookpanel.add(userselectedbookidlbl);
		
		userselectedbookidtxt=new JTextField();
		userselectedbookidtxt.setBounds(375,655,60,30);
		userselectedbookidtxt.setFont(typingfont);
		userselectedbookidtxt.setEditable(false);
		userreturnbookpanel.add(userselectedbookidtxt);
		
		userselectedbooktitlelbl=new JLabel("Title:");
		userselectedbooktitlelbl.setBounds(460,620,150,100);
		userselectedbooktitlelbl.setFont(boldfont);
		userreturnbookpanel.add(userselectedbooktitlelbl);
		
		userselectedbooktitletxt=new JTextField();
		userselectedbooktitletxt.setBounds(550,655,200,30);
		userselectedbooktitletxt.setFont(typingfont);
		userselectedbooktitletxt.setEditable(false);
		userreturnbookpanel.add(userselectedbooktitletxt);
		
		userselectedbookcopieslbl=new JLabel("Copies:");
		userselectedbookcopieslbl.setBounds(770,620,150,100);
		userselectedbookcopieslbl.setFont(boldfont);
		userreturnbookpanel.add(userselectedbookcopieslbl);
		
		userselectedbookcopiestxt=new JTextField();
		userselectedbookcopiestxt.setBounds(950,655,200,30);
		userselectedbookcopiestxt.setFont(typingfont);
		userselectedbookcopiestxt.setEditable(false);
		userreturnbookpanel.add(userselectedbookcopiestxt);
		
		userborrowdatelbl=new JLabel("Borrow Date:");
		userborrowdatelbl.setBounds(60,700,270,100);
		userborrowdatelbl.setFont(boldfont);
		userreturnbookpanel.add(userborrowdatelbl);
		
		userborrowdatetxt=new JTextField();
		userborrowdatetxt.setBounds(270,735,140,30);
		userborrowdatetxt.setFont(typingfont);
		userreturnbookpanel.add(userborrowdatetxt);
		
		userduedatelbl=new JLabel("Due Date:");
		userduedatelbl.setBounds(420,700,350,100);
		userduedatelbl.setFont(boldfont);
		userreturnbookpanel.add(userduedatelbl);
		
		userduedatetxt=new JTextField();
		userduedatetxt.setBounds(630,735,140,30);
		userduedatetxt.setFont(typingfont);
		userreturnbookpanel.add(userduedatetxt);
		
		userreturnselectedbookbtn=new JButton("Return Selected Book");
		userreturnselectedbookbtn.setBounds(870,735,380,30);
		userreturnselectedbookbtn.setFont(boldfont);
		userreturnbookpanel.add(userreturnselectedbookbtn);
		
		userreturnselectedbookbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				try
				{
					if(userselectedbookidtxt.getText().isEmpty() || userselectedbooktitletxt.getText().isEmpty() || userselectedbookcopiestxt.getText().isEmpty() || userborrowdatetxt.getText().isEmpty() || userduedatetxt.getText().isEmpty())
					{
						JOptionPane.showMessageDialog(f,"Please select a book to return");
						return;
					}
					
					backend.userReturnBook(details,welcomeuserdetails);
					
					if(backend.success)
					{
						if(backend.fineAmount>0)
						{
							JOptionPane.showMessageDialog(f,"Books returned successfully\nFine applied: ₹" + backend.fineAmount);
						}
						else
						{
							JOptionPane.showMessageDialog(f,"Books returned successfully");
						}
						boolean stillHasBooks = backend.userHasBorrowedBooks(welcomeuserdetails[2]);

						if(stillHasBooks)
						{
							usersearchbookbtn2.doClick();
						}
						else
						{
							userreturnbookpanel.setVisible(false);
							useroptionspanel.setVisible(true);
						}
					}
					else
					{
						JOptionPane.showMessageDialog(f,"Books returned failed");
					}
					
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
			}
		});
		
		backbtn=new JButton("Back");
		backbtn.setBounds(10,170,70,20);
		backbtn.setBackground(new Color(245,200,150));
		userreturnbookpanel.add(backbtn);
							
		backbtn.addActionListener(new ActionListener()
		{
			public void actionPerformed(ActionEvent ae)
			{
				userreturnbookpanel.setVisible(false);
				useroptionspanel.setVisible(true);
			}
		});
		
		userreturnbookpanel.validate();
		userreturnbookpanel.repaint();
	}
	
	void userlogoutfn()
	{
		useroptionspanel.setVisible(false);
		userloginpanel.setVisible(true);
		emaillogintxt.setText("");
		passwdlogintxt.setText("");
	}
	
	public static void main(String args[])
	{
		new LMS();
	}
}

class LMSBackend
{
	String userprofilearr[]=new String[5];
	double fineAmount=0.0;
	boolean success=false;
	boolean userExists=false;
	boolean bookExists=false;
	
	boolean userviewallbook,usersearchbook,success1,success2;
	Connection con=null;
	PreparedStatement userloginpstmt=null;
	PreparedStatement adminloginpstmt=null;
	PreparedStatement duplicateusersignuppstmt=null;
	PreparedStatement usersignuppstmt=null;
	PreparedStatement userupdateprofilepstmt=null;
	PreparedStatement userviewallbookpstmt=null;
	PreparedStatement usersearchbookpstmt=null;
	PreparedStatement userborrowbookpstmt=null;
	PreparedStatement userextractuseridpstmt=null;
	PreparedStatement userinsertintoborrowedbookspstmt=null;
	PreparedStatement userextractbooktitlepstmt=null;
	PreparedStatement userextractbookidpstmt=null;
	PreparedStatement userborrowedbookorreturnpstmt=null;
	PreparedStatement userextractbooktitlepstmt2=null; 
	PreparedStatement userextractduedatepstmt=null;
	PreparedStatement userupdatefinepstmt=null;
	PreparedStatement userreturnbookupdatepstmt=null;
	PreparedStatement userextractborrowidpstmt=null;
	PreparedStatement userextractcopiesborrowedpstmt=null;
	PreparedStatement userreturnbookupdatepstmt2=null;
	PreparedStatement admincheckbookalreadyexistspstmt=null;
	PreparedStatement adminviewalluserstablepstmt=null;
	PreparedStatement admininsertbookpstmt=null;
	PreparedStatement admincheckborrowedbookpstmt=null;
	PreparedStatement adminextracttotalcopiespstmt=null;
	PreparedStatement adminextractavailcopiespstmt=null;
	PreparedStatement adminupdatebookpstmt=null;
	PreparedStatement adminborrowedrecordstablepstmt=null;
	PreparedStatement checkactiveorinactivepstmt=null;
	PreparedStatement softdeletepstmt=null;
	PreparedStatement admindeletebookpstmt=null;
	PreparedStatement borrowedinfopstmt=null;
	PreparedStatement usernameextractpstmt=null;
	PreparedStatement booktitleextractpstmt=null;
	PreparedStatement userextractidpstmt=null;
	PreparedStatement usercheckborrowpstmt=null;
	
	ResultSet userloginrs=null;
	ResultSet adminloginrs=null;
	ResultSet duplicateusersignuprs=null;
	ResultSet usersignuprs=null;
	ResultSet userviewallbookrs=null;
	ResultSet usersearchbookrs=null;
	ResultSet userextractuseridrs=null;
	ResultSet userextractbookidrs=null;
	ResultSet userextractbooktitlers=null;
	ResultSet userborrowedbookorreturnrs=null;
	ResultSet userextractbooktitlers2=null;
	ResultSet userextractduedaters=null;
	ResultSet userextractborrowidrs=null;
	ResultSet userextractcopiesborrowedrs=null;
	ResultSet admincheckbookalreadyexistsrs=null;
	ResultSet adminviewalluserstablers=null;
	ResultSet admincheckborrowedbookrs=null;
	ResultSet adminextracttotalcopiesrs=null;
	ResultSet adminextractavailcopiesrs=null;
	ResultSet adminborrowedrecordstablers=null;
	ResultSet checkactiveorinactivers=null;
	ResultSet borrowedinfors=null;
	ResultSet usernameextractrs=null;
	ResultSet booktitleextractrs=null;
	ResultSet userextractidrs=null;
	ResultSet usercheckborrowrs=null;
	
	
	public Connection getDatabaseConnection() throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		return DriverManager.getConnection("jdbc:mysql://localhost:3306/library", "root", "RootPassword");
	}
	
	public void adminLogin(String email,String password)
	{
		success=false;
		try
		{
			con=getDatabaseConnection();
			String adminloginquery="Select * from adminDetails where admin_email=? and admin_password=?";
			adminloginpstmt=con.prepareStatement(adminloginquery);
			adminloginpstmt.setString(1,email);
			adminloginpstmt.setString(2,password);
			
			adminloginrs=adminloginpstmt.executeQuery();
			
			if(adminloginrs.next())
			{
				success=true;
			}
		}
		catch(Exception e)
		{
			success=false;
			e.printStackTrace();
		}
	}
	
	public void addNewBook(String booktitle,String bookauthor,String bookgenre,int bookcopies)
	{
		success=false;
		bookExists=false;
		try
		{
			con=getDatabaseConnection();
			
			String originalbooktitle=booktitle.trim();
			String originalbookauthor=bookauthor.trim();
			
			booktitle=normalize(booktitle);
			bookauthor=normalize(bookauthor);
			
			String admincheckbookalreadyexistsquery="Select title,author from bookDetails where LOWER(title)=LOWER(?) and LOWER(author)=LOWER(?) and is_active=TRUE";
			admincheckbookalreadyexistspstmt=con.prepareStatement(admincheckbookalreadyexistsquery);
			admincheckbookalreadyexistspstmt.setString(1,booktitle);
			admincheckbookalreadyexistspstmt.setString(2,bookauthor);
			admincheckbookalreadyexistsrs=admincheckbookalreadyexistspstmt.executeQuery();
			
			if(admincheckbookalreadyexistsrs.next())
			{
				bookExists=true;
				return;
			}
			
			String admininsertbookquery="Insert into bookDetails (title,author,genre,total_copies,available_copies) values (?,?,?,?,?)";
			admininsertbookpstmt=con.prepareStatement(admininsertbookquery);
			admininsertbookpstmt.setString(1,originalbooktitle);
			admininsertbookpstmt.setString(2,originalbookauthor);
			admininsertbookpstmt.setString(3,bookgenre);
			admininsertbookpstmt.setInt(4,bookcopies);
			admininsertbookpstmt.setInt(5,bookcopies);
			
			int rowsInserted=admininsertbookpstmt.executeUpdate();
			
			if(rowsInserted>0)
			{
				success=true;
			}
		}
		catch(Exception e)
		{
			success=false;
			e.printStackTrace();
		}
	}
	
	public JScrollPane adminViewUsersTable(String name,String phoneno)
	{
		String adminviewalluserstablequery="";
		JScrollPane adminviewallusersscrollpane=null;
		try
		{
			con=getDatabaseConnection();
			String columnsarray[]={"USER_ID","USERNAME","EMAIL","PHONE NO"};
			Object dataarray[][]=new Object[100][4];
			int i=0;
			
			if(name.isEmpty() && phoneno.isEmpty())
			{
				adminviewalluserstablequery="Select user_id,username,email,phoneno from userDetails";
				adminviewalluserstablepstmt=con.prepareStatement(adminviewalluserstablequery);
			}
			else if(!name.isEmpty() && phoneno.isEmpty())
			{
				adminviewalluserstablequery="Select user_id,username,email,phoneno from userDetails where username like ?";
				adminviewalluserstablepstmt=con.prepareStatement(adminviewalluserstablequery);
				adminviewalluserstablepstmt.setString(1,"%"+name+"%");
			}
			else if(name.isEmpty() && !phoneno.isEmpty())
			{
				adminviewalluserstablequery="Select user_id,username,email,phoneno from userDetails where phoneno like ?";
				adminviewalluserstablepstmt=con.prepareStatement(adminviewalluserstablequery);
				adminviewalluserstablepstmt.setString(1,"%"+phoneno+"%");
			}
			else if(!name.isEmpty() && !phoneno.isEmpty())
			{
				adminviewalluserstablequery="Select user_id,username,email,phoneno from userDetails where username like ? or phoneno like ?";
				adminviewalluserstablepstmt=con.prepareStatement(adminviewalluserstablequery);
				adminviewalluserstablepstmt.setString(1,"%"+name+"%");
				adminviewalluserstablepstmt.setString(2,"%"+phoneno+"%");
			}
			
			adminviewalluserstablers=adminviewalluserstablepstmt.executeQuery();
			
			while(adminviewalluserstablers.next())
			{
				dataarray[i][0]=adminviewalluserstablers.getInt("user_id");
				dataarray[i][1]=adminviewalluserstablers.getString("username");
				dataarray[i][2]=adminviewalluserstablers.getString("email");
				dataarray[i][3]=adminviewalluserstablers.getString("phoneno");
				i++;
			}
			JTable adminviewalluserstable=new JTable(dataarray,columnsarray);
			adminviewalluserstable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 20));
			adminviewalluserstable.setDefaultEditor(Object.class, null);
			adminviewallusersscrollpane=new JScrollPane(adminviewalluserstable);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return adminviewallusersscrollpane;
	}
	
	public JScrollPane adminViewBorrowedRecordsTable(String name,String title)
	{
		int bid=0;
		int uid=0;
		int bookid=0;
		String bdate="";
		String ddate="";
		String stat="";
		
		String adminviewborrowedrecordstablequery="";
		JScrollPane adminborrowedrecordsscrollpane=null;
		try
		{
			con=getDatabaseConnection();
			String columnsarray[]={"BORROW_ID","USERNAME","TITLE","BORROW_DATE","DUE_DATE","STATUS"};
			Object dataarray[][]=new Object[100][6];
			int i=0;
			
			String borrowedinfoquery="Select borrow_id,user_id,book_id,borrow_date,due_date,status from borrowedBooks where status=?";
			borrowedinfopstmt=con.prepareStatement(borrowedinfoquery);
			borrowedinfopstmt.setString(1,"Borrowed");
			borrowedinfors=borrowedinfopstmt.executeQuery();
			while(borrowedinfors.next())
			{
				dataarray[i][0]=borrowedinfors.getInt("BORROW_ID");
				uid=borrowedinfors.getInt("USER_ID");
				bookid=borrowedinfors.getInt("BOOK_ID");
				dataarray[i][3]=borrowedinfors.getString("BORROW_DATE");
				dataarray[i][4]=borrowedinfors.getString("DUE_DATE");
				dataarray[i][5]=borrowedinfors.getString("STATUS");
			
			
				String usernameextractquery="Select username from userDetails where user_id=?";
				usernameextractpstmt=con.prepareStatement(usernameextractquery);
				usernameextractpstmt.setInt(1,uid);
				usernameextractrs=usernameextractpstmt.executeQuery();
				if(usernameextractrs.next())
				{
					dataarray[i][1]=usernameextractrs.getString("USERNAME");
				}
				
				String booktitleextractquery="Select title from bookDetails where book_id=? and is_active=TRUE";
				booktitleextractpstmt=con.prepareStatement(booktitleextractquery);
				booktitleextractpstmt.setInt(1,bookid);
				booktitleextractrs=booktitleextractpstmt.executeQuery();
				if(booktitleextractrs.next())
				{
					dataarray[i][2]=booktitleextractrs.getString("TITLE");
				}
				i++;
			}
			
			if(!name.isEmpty() || !title.isEmpty())
			{
				Object temp[][]=new Object[100][6];
				int newIndex = 0;
				for(int r=0; r<i; r++)
				{
					String uname = "";
					String tname = "";
					

					if(dataarray[r][1] != null)
					{
						uname = dataarray[r][1].toString();
					}
					if(dataarray[r][2] != null)
					{
						tname = dataarray[r][2].toString();
					}

					boolean namematch = true;
					boolean titlematch = true;

					if(!name.isEmpty())
					{
						if(!uname.toLowerCase().contains(name.toLowerCase()))
						{
							namematch = false;
						}
					}

					if(!title.isEmpty())
					{
						if(!tname.toLowerCase().contains(title.toLowerCase()))
						{
							titlematch = false;
						}
					}

					// If any mismatch → clear the row
					if(namematch && titlematch)
					{
						temp[newIndex][0]=dataarray[r][0];
						temp[newIndex][1]=dataarray[r][1];
						temp[newIndex][2]=dataarray[r][2];
						temp[newIndex][3]=dataarray[r][3];
						temp[newIndex][4]=dataarray[r][4];
						temp[newIndex][5]=dataarray[r][5];
						newIndex++;
					}
				}
				dataarray=temp;
			}
			
			
			JTable adminborrowedrecordstable=new JTable(dataarray,columnsarray);
			adminborrowedrecordstable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 20));
			adminborrowedrecordstable.setDefaultEditor(Object.class, null);
			adminborrowedrecordsscrollpane=new JScrollPane(adminborrowedrecordstable);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return adminborrowedrecordsscrollpane;
	}
	
	public void deleteBook(int bookid)
	{
		success=false;
		String checkactiveorinactivequery="SELECT COUNT(*) FROM borrowedBooks WHERE book_id = ?";
			
		String softdeletequery="UPDATE bookDetails SET is_active=FALSE WHERE book_id=?";
		try
		{
			con=getDatabaseConnection();
			
			checkactiveorinactivepstmt=con.prepareStatement(checkactiveorinactivequery);
			checkactiveorinactivepstmt.setInt(1,bookid);
			
			checkactiveorinactivers=checkactiveorinactivepstmt.executeQuery();
			
			if(checkactiveorinactivers.next() && checkactiveorinactivers.getInt(1)>0)
			{
				softdeletepstmt=con.prepareStatement(softdeletequery);
				softdeletepstmt.setInt(1,bookid);
				
				int rows=softdeletepstmt.executeUpdate();
				
				if(rows>0)
				{
					success=true;
				}
			}
			else
			{
				admindeletebookpstmt=con.prepareStatement("DELETE FROM bookDetails WHERE book_id = ?");
				admindeletebookpstmt.setInt(1,bookid);
				
				int rows=admindeletebookpstmt.executeUpdate();
				
				if(rows>0)
				{
					success=true;
				}
			}	
		}
		catch(Exception e)
		{
			success=false;
			e.printStackTrace();
		}
	}
	
	public void updateBookDetails(int bookid,String booktitle,String bookauthor,String bookgenre,int totalcopies)
	{
		success=false;
		int totalcopiesintable=0;
		int avlcopiesintable=0;
		try
		{
			con=getDatabaseConnection();
			String adminextracttotalcopiesquery="Select total_copies from bookDetails where book_id=? and is_active=TRUE";
			adminextracttotalcopiespstmt=con.prepareStatement(adminextracttotalcopiesquery);
			adminextracttotalcopiespstmt.setInt(1,bookid);
			
			adminextracttotalcopiesrs=adminextracttotalcopiespstmt.executeQuery();
			
			if(adminextracttotalcopiesrs.next())
			{
				totalcopiesintable=adminextracttotalcopiesrs.getInt("total_copies");
			}
			
			String adminextractavailcopiesquery="Select available_copies from bookDetails where book_id=? and is_active=TRUE";
			adminextractavailcopiespstmt=con.prepareStatement(adminextractavailcopiesquery);
			adminextractavailcopiespstmt.setInt(1,bookid);
			
			adminextractavailcopiesrs=adminextractavailcopiespstmt.executeQuery();
			
			if(adminextractavailcopiesrs.next())
			{
				avlcopiesintable=adminextractavailcopiesrs.getInt("available_copies");
			}
			
			int borrowedcopies=totalcopiesintable-avlcopiesintable;
			
			if(totalcopies<borrowedcopies)
			{
				JOptionPane.showMessageDialog(null,"Total copies cannot be less than number of books currently borrowed.");
				return;
			}
			
			int newavlcopies=totalcopies-borrowedcopies;
			
			String adminupdatebookquery="Update bookDetails set title=?,author=?,genre=?,total_copies=?,available_copies=? where book_id=?";
			adminupdatebookpstmt=con.prepareStatement(adminupdatebookquery);
			adminupdatebookpstmt.setString(1,booktitle);
			adminupdatebookpstmt.setString(2,bookauthor);
			adminupdatebookpstmt.setString(3,bookgenre);
			adminupdatebookpstmt.setInt(4,totalcopies);
			adminupdatebookpstmt.setInt(5,newavlcopies);
			adminupdatebookpstmt.setInt(6,bookid);
			
			int rowsUpdated=adminupdatebookpstmt.executeUpdate();
			if(rowsUpdated>0)
			{
				success=true;
			}
		}
		catch(Exception e)
		{
			success=false;
			e.printStackTrace();
		}
	}
	
	public String[] userLogin(String email,String password)
	{
		success=false;
		try
		{
			con=getDatabaseConnection();
			String userloginquery="Select * from userDetails where email=? and password=?";
			userloginpstmt=con.prepareStatement(userloginquery);
			userloginpstmt.setString(1,email);
			userloginpstmt.setString(2,password);
			
			userloginrs=userloginpstmt.executeQuery();
			
			if(userloginrs.next())
			{
				success=true;
				userprofilearr[0]=userloginrs.getString("username");
				userprofilearr[1]=userloginrs.getString("password");
				userprofilearr[2]=userloginrs.getString("email");
				userprofilearr[3]=userloginrs.getString("phoneno");
				return userprofilearr;
			}
		}
		catch(Exception e)
		{
			success=false;
			e.printStackTrace();
		}
		return null;
	}
	
	public void userSignup(String username,String password,String emailid,String phoneno)
	{
		userExists=false;
		success=false;
		try
		{
			con=getDatabaseConnection();
			String duplicateusersignupquery="Select * from userDetails where email=?";
			duplicateusersignuppstmt=con.prepareStatement(duplicateusersignupquery);
			duplicateusersignuppstmt.setString(1,emailid);
			
			duplicateusersignuprs=duplicateusersignuppstmt.executeQuery();
			if(duplicateusersignuprs.next())
			{
				userExists=true;
				return;
			}
			
			String usersignupquery="Insert into userDetails (username,email,password,phoneno) values (?,?,?,?)";
			usersignuppstmt=con.prepareStatement(usersignupquery);
			
			usersignuppstmt.setString(1,username);
			usersignuppstmt.setString(2,emailid);
			usersignuppstmt.setString(3,password);
			usersignuppstmt.setString(4,phoneno);
			
			int rowsInserted=usersignuppstmt.executeUpdate();
			if(rowsInserted>0)
			{
				success=true;
			}
			
		}
		catch(Exception e)
		{
			success=false;
		}
	}
	
	public void userProfileUpdate(String username,String password,String emailid,String phoneno,String oldemail)
	{
		success=false;
		try
		{
			con=getDatabaseConnection();
			String updateuserprofilequery="Update userDetails set username=?,password=?,email=?,phoneno=? where email=?";
			userupdateprofilepstmt=con.prepareStatement(updateuserprofilequery);
			
			userupdateprofilepstmt.setString(1,username);
			userupdateprofilepstmt.setString(2,password);
			userupdateprofilepstmt.setString(3,emailid);
			userupdateprofilepstmt.setString(4,phoneno);
			userupdateprofilepstmt.setString(5,oldemail);
			
			int rowsUpdated=userupdateprofilepstmt.executeUpdate();
			if(rowsUpdated>0)
			{
				success=true;
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
			success=false;
		}
	}
	
	public JScrollPane userViewAllBook(String genrechoice)
	{
		JScrollPane userviewallbookscrollpane=null;
		userviewallbook=false;
		int i=0;
		String userviewallbooktablequery="";
		try
		{
			con=getDatabaseConnection();
			
			if(genrechoice.equals("All"))
			{
				userviewallbooktablequery="Select * from bookDetails where is_active=TRUE";
			}
			
			else
			{
				userviewallbooktablequery="Select * from bookDetails where genre=? and is_active=TRUE";
			}
			
			userviewallbookpstmt=con.prepareStatement(userviewallbooktablequery);
			
			if(!genrechoice.equals("All"))
			{
				userviewallbookpstmt.setString(1,genrechoice);
			}
			userviewallbook=true;
			userviewallbookrs=userviewallbookpstmt.executeQuery();
			
			userviewallbookscrollpane=tableCreation(userviewallbook,userviewallbookrs);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return userviewallbookscrollpane;
	}
	
	public JScrollPane userSearchBook(String keyword,String genrechoice)
	{
		JScrollPane usersearchbookscrollpane=null;
		usersearchbook=false;
		int i=0;
		String usersearchbooktablequery="";
		try
		{
			con=getDatabaseConnection();
			
			if (genrechoice == null) genrechoice = "All";
			if (keyword == null) keyword = "";
			
			
			
			if(genrechoice.equals("All"))
			{
				usersearchbooktablequery="Select * from bookDetails where is_active=TRUE and (title like ? or author like ?)";
			}
			
			else
			{
				usersearchbooktablequery="Select * from bookDetails where genre=? and is_active=TRUE and (title like ? or author like ?)";
			}
			
			usersearchbookpstmt=con.prepareStatement(usersearchbooktablequery);
			
			if(genrechoice.equals("All"))
			{
				usersearchbookpstmt.setString(1,"%"+keyword+"%");
				usersearchbookpstmt.setString(2,"%"+keyword+"%");
			}
				
			else
			{
				usersearchbookpstmt.setString(1,genrechoice);
				usersearchbookpstmt.setString(2,"%"+keyword+"%");
				usersearchbookpstmt.setString(3,"%"+keyword+"%");
			}	
			usersearchbook=true;
			usersearchbookrs=usersearchbookpstmt.executeQuery();
			
			usersearchbookscrollpane=tableCreation(usersearchbook,usersearchbookrs);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return usersearchbookscrollpane;
	}
	
	public JScrollPane tableCreation(boolean vieworsearchbook,ResultSet uservieworsearchbookrs)
	{
		JScrollPane uservieworsearchbookscrollpane=null;
		try
		{
			String columnsarray[]={"BOOK_ID","TITLE","AUTHOR","GENRE","TOTAL_COPIES","AVAILABLE_COPIES"};
			Object dataarray[][]=new Object[100][6];
			int i=0;
			while(uservieworsearchbookrs.next())
			{
				dataarray[i][0]=uservieworsearchbookrs.getInt("BOOK_ID");
				dataarray[i][1]=uservieworsearchbookrs.getString("TITLE");
				dataarray[i][2]=uservieworsearchbookrs.getString("AUTHOR");
				dataarray[i][3]=uservieworsearchbookrs.getString("GENRE");
				dataarray[i][4]=uservieworsearchbookrs.getInt("TOTAL_COPIES");
				dataarray[i][5]=uservieworsearchbookrs.getInt("AVAILABLE_COPIES");
				i++;
			}
			
			JTable uservieworsearchbooktable=new JTable(dataarray,columnsarray);
			uservieworsearchbooktable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 20));
			uservieworsearchbooktable.setDefaultEditor(Object.class, null);
			uservieworsearchbookscrollpane=new JScrollPane(uservieworsearchbooktable);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return uservieworsearchbookscrollpane;
	}
	
	public BorrowedBooksResult borrowedBookstableCreation(String welcomeuserdetails[], String keyword)
	{
		JScrollPane userreturnbookscrollpane=null;

		String userextractuseridquery="";
		String userborrowedbookorreturnquery="";
		String userextractbooktitlequery="";
		String userborrowdetailsarr[]=new String[10];
		int userId = 0;

		try
		{
			if (keyword == null) keyword = "";

			userextractuseridquery="Select user_id from userDetails where email=?";
			userextractuseridpstmt=con.prepareStatement(userextractuseridquery);
			userextractuseridpstmt.setString(1,welcomeuserdetails[2]);
			userextractuseridrs =userextractuseridpstmt.executeQuery();

			if (userextractuseridrs.next())
				userId = userextractuseridrs.getInt("user_id");

			userborrowedbookorreturnquery="Select borrow_id, book_id, borrow_date, due_date, " +"copies_borrowed, status, fine_amount " +"from borrowedBooks where user_id=? and status=?";

			String columnsarray[]={"BORROW_ID", "BOOK_ID", "TITLE","BORROW_DATE", "DUE_DATE","COPIES", "STATUS", "FINE_AMOUNT"};

			Object dataarray[][] = new Object[100][8];
			int i = 0;

			userborrowedbookorreturnpstmt=con.prepareStatement(userborrowedbookorreturnquery);
			userborrowedbookorreturnpstmt.setInt(1, userId);
			userborrowedbookorreturnpstmt.setString(2, "borrowed");
			userborrowedbookorreturnrs=userborrowedbookorreturnpstmt.executeQuery();

			while(userborrowedbookorreturnrs.next())
			{
				int bid=userborrowedbookorreturnrs.getInt("book_id");
				userextractbooktitlequery="Select title from bookDetails where book_id=? and is_active=TRUE";
				userextractbooktitlepstmt=con.prepareStatement(userextractbooktitlequery);
				userextractbooktitlepstmt.setInt(1, bid);
				userextractbooktitlers=userextractbooktitlepstmt.executeQuery();

				String title="";
				if (userextractbooktitlers.next())
					title = userextractbooktitlers.getString("title");

				dataarray[i][0]=userborrowedbookorreturnrs.getInt("borrow_id");
				dataarray[i][1]=bid;
				dataarray[i][2]=title;
				dataarray[i][3]=userborrowedbookorreturnrs.getDate("borrow_date");
				dataarray[i][4]=userborrowedbookorreturnrs.getDate("due_date");
				dataarray[i][5]=userborrowedbookorreturnrs.getInt("copies_borrowed");
				dataarray[i][6]=userborrowedbookorreturnrs.getString("status");
				dataarray[i][7]=userborrowedbookorreturnrs.getDouble("fine_amount");
				i++;
			}

			JTable userborrowedbookorreturntable=new JTable(dataarray, columnsarray);
			userborrowedbookorreturntable.setDefaultEditor(Object.class, null);

			userborrowedbookorreturntable.getColumnModel().getColumn(0).setMinWidth(0);
			userborrowedbookorreturntable.getColumnModel().getColumn(0).setMaxWidth(0);

			userreturnbookscrollpane=new JScrollPane(userborrowedbookorreturntable);
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}

		return new BorrowedBooksResult(userreturnbookscrollpane,userborrowdetailsarr);
	}

	
	public void userBorrowBook(String welcomeuserdetails[],int bookid,int userborrowcopies,int duedays)
	{
		int userId=0;
		success1=false;
		success2=false;
		try
		{
			con=getDatabaseConnection();
			
			String userborrowbookquery="Update bookDetails set available_copies=available_copies-? where book_id=?";
			userborrowbookpstmt=con.prepareStatement(userborrowbookquery);
			
			userborrowbookpstmt.setInt(1,userborrowcopies);
			userborrowbookpstmt.setInt(2,bookid);
			
			int rowsUpdated=userborrowbookpstmt.executeUpdate();
			if(rowsUpdated>0)
			{
				success1=true;
			}
			
			String userextractuseridquery="Select user_id from userDetails where email=?";
			userextractuseridpstmt=con.prepareStatement(userextractuseridquery);
			
			userextractuseridpstmt.setString(1,welcomeuserdetails[2]);
			userextractuseridrs=userextractuseridpstmt.executeQuery();
			
			if(userextractuseridrs.next())
			{
					userId=Integer.parseInt(userextractuseridrs.getString("user_id"));
			}
			
			LocalDate borrowDate=LocalDate.now();
			LocalDate dueDate=borrowDate.plusDays(duedays);
			String status="borrowed";
			
			String userinsertintoborrowedbooksquery="Insert into borrowedBooks (user_id,book_id,copies_borrowed,borrow_date,due_date,status) values (?,?,?,?,?,?)";
			userinsertintoborrowedbookspstmt=con.prepareStatement(userinsertintoborrowedbooksquery);
			
			userinsertintoborrowedbookspstmt.setInt(1,userId);
			userinsertintoborrowedbookspstmt.setInt(2,bookid);
			userinsertintoborrowedbookspstmt.setInt(3,userborrowcopies);
			userinsertintoborrowedbookspstmt.setString(4,borrowDate.toString());
			userinsertintoborrowedbookspstmt.setString(5,dueDate.toString());
			userinsertintoborrowedbookspstmt.setString(6,status);
			
			int rowsInserted=userinsertintoborrowedbookspstmt.executeUpdate();
			
			if(rowsInserted>0)
			{
				success2=true;
			}
			
		}
		catch(Exception e)
		{
			success1=false;
			success2=false;
			e.printStackTrace();
		}
	}
	
	public void userReturnBook(String userborrowdetailsarr[],String welcomeuserdetails[])
	{
		String userreturnbookupdatequery="";
		String userreturnbookupdatequery2="";

		try
		{
			con = getDatabaseConnection();
			con.setAutoCommit(false);

			int borrowId=Integer.parseInt(userborrowdetailsarr[0]);
			int bookId=Integer.parseInt(userborrowdetailsarr[2]);
			int copiesborrowed=Integer.parseInt(userborrowdetailsarr[5]);
			LocalDate dueDate=LocalDate.parse(userborrowdetailsarr[4]);
			LocalDate todayDate=LocalDate.now();

			int daysLate = 0;
			fineAmount = 0.0;

			if (todayDate.isAfter(dueDate))
			{
				daysLate=(int) ChronoUnit.DAYS.between(dueDate, todayDate);

				if (daysLate==1) fineAmount = 5;
				else if (daysLate==2) fineAmount = 10;
				else if (daysLate==3) fineAmount = 15;
				else if (daysLate==4) fineAmount = 20;
				else if (daysLate==5) fineAmount = 25;
				else fineAmount=40;
			}
			
			userreturnbookupdatequery="Update borrowedBooks set " +"return_date=?, days_late=?, status=?, fine_amount=? " +"where borrow_id=? and status=?";

			userreturnbookupdatepstmt=con.prepareStatement(userreturnbookupdatequery);
			userreturnbookupdatepstmt.setDate(1,java.sql.Date.valueOf(todayDate));
			userreturnbookupdatepstmt.setInt(2, daysLate);
			userreturnbookupdatepstmt.setString(3, "returned");
			userreturnbookupdatepstmt.setDouble(4, fineAmount);
			userreturnbookupdatepstmt.setInt(5, borrowId);
			userreturnbookupdatepstmt.setString(6, "borrowed");

			int rowsUpdated1=userreturnbookupdatepstmt.executeUpdate();

			if (rowsUpdated1==0)
			{
				JOptionPane.showMessageDialog(null,"Book already returned");
				con.rollback();
				return;
			}

			userreturnbookupdatequery2="Update bookDetails set "+"available_copies = available_copies + ? " +"where book_id=?";
			userreturnbookupdatepstmt2=	con.prepareStatement(userreturnbookupdatequery2);
			userreturnbookupdatepstmt2.setInt(1, copiesborrowed);
			userreturnbookupdatepstmt2.setInt(2, bookId);
			userreturnbookupdatepstmt2.executeUpdate();

			con.commit();
			success = true;
		}
		catch (Exception e)
		{
			try 
			{ 
				con.rollback(); 
			} 
			catch (Exception ex) {}
			e.printStackTrace();
			success = false;
		}
	}


	public boolean userHasBorrowedBooks(String email)
	{
		boolean hasBorrowed = false;
		try
		{
			con = getDatabaseConnection();

			String q1 = "Select user_id from userDetails where email=?";
			userextractidpstmt = con.prepareStatement(q1);
			userextractidpstmt.setString(1, email);
			userextractidrs = userextractidpstmt.executeQuery();

			int uid = 0;
			if(userextractidrs.next())
			{
				uid = userextractidrs.getInt("user_id");
			}
			else
			{
				return false;
			}

			String q2 = "Select borrow_id from borrowedBooks where user_id=? and status='borrowed'";
			usercheckborrowpstmt = con.prepareStatement(q2);
			usercheckborrowpstmt.setInt(1, uid);
			usercheckborrowrs = usercheckborrowpstmt.executeQuery();

			if(usercheckborrowrs.next())
			{
				hasBorrowed = true;
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return hasBorrowed;
	}

	public boolean checkIfUserHasBorrowedBooks(String welcomeuserdetails[]) 
	{
		boolean hasBooks = false;
		try 
		{
			con = getDatabaseConnection();
			String email = welcomeuserdetails[2];

			String q ="SELECT COUNT(*) FROM borrowedBooks WHERE user_id = "+ "(SELECT user_id FROM userDetails WHERE email = ?) "+ "AND status='borrowed'";

			PreparedStatement ps=con.prepareStatement(q);
			ps.setString(1, email);

			ResultSet rs=ps.executeQuery();
			if (rs.next()) 
			{
				hasBooks=rs.getInt(1) > 0;
			}

		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return hasBooks;
	}

	public String normalize(String s)
	{
		String s1="";
		if (s == null) return "";
		s=s.trim();
		s = s.replaceAll("\\s*\\.\\s*", ".");
		s = s.replaceAll("\\s+", " ");
		s = s.toLowerCase();
		return s;
	}

}

class BorrowedBooksResult
{
    JScrollPane scrollPane;
    String userBorrowDetails[];

    BorrowedBooksResult(JScrollPane userreturnbookscrollpane, String userBorrowDetails[])
    {
        this.scrollPane = userreturnbookscrollpane;
        this.userBorrowDetails = userBorrowDetails;
    }
}


class BgImagePanel extends JPanel
{
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		ImageIcon bgImage=new ImageIcon("E:\\JAVA Programs\\LMS project\\LMS bgimage.jpeg");
		g.drawImage(bgImage.getImage(),0,0,getWidth(),getHeight(),null);
	}
}

class LMSHeadingPanel extends JPanel
{
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		ImageIcon headingImage=new ImageIcon("E:\\JAVA Programs\\LMS project\\LMS heading.png");
		g.drawImage(headingImage.getImage(),0,0,getWidth(),getHeight(),null);
	}
}

class AdminImagePanel extends JPanel
{
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		ImageIcon adminImage=new ImageIcon("E:\\JAVA Programs\\LMS project\\LMS admin .png");
		g.drawImage(adminImage.getImage(),0,0,getWidth(),getHeight(),null);
	}
}

class UserImagePanel extends JPanel
{
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		ImageIcon userImage=new ImageIcon("E:\\JAVA Programs\\LMS project\\LMS user.png");
		g.drawImage(userImage.getImage(),0,0,getWidth(),getHeight(),null);
	}
}