package frame1;

import javax.swing.*;
import javax.xml.transform.Source;

import java.util.*;
import java.awt.*;
import java.sql.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NewRegister {
	void newreg() {

		JFrame f2 = new JFrame("registration");
		f2.setLayout(null);
		f2.setSize(1500, 900);
		f2.getContentPane().setBackground(new Color(156, 198, 219));
		f2.setVisible(true);

		JLabel name = new JLabel("NAME");
		name.setBounds(300, 200, 80, 30);
		name.setForeground(Color.BLACK);
		name.setBackground(Color.WHITE);
		name.setFont(new Font("calibir", Font.CENTER_BASELINE, 20));
		name.setOpaque(true);
		f2.add(name);

		JLabel phone = new JLabel("PHONE");
		phone.setBounds(300, 250, 80, 30);
		phone.setForeground(Color.BLACK);
		phone.setBackground(Color.WHITE);
		phone.setFont(new Font("calibir", Font.CENTER_BASELINE, 20));
		phone.setOpaque(true);
		f2.add(phone);

		JLabel address = new JLabel("ADDRESS");
		address.setBounds(300, 300, 120, 30);
		address.setForeground(Color.BLACK);
		address.setBackground(Color.WHITE);
		address.setFont(new Font("calibir", Font.CENTER_BASELINE, 20));
		address.setOpaque(true);
		f2.add(address);

		JLabel email = new JLabel("EMAIL");
		email.setBounds(300, 350, 80, 30);
		email.setForeground(Color.BLACK);
		email.setBackground(Color.WHITE);
		email.setFont(new Font("calibir", Font.CENTER_BASELINE, 20));
		email.setOpaque(true);
		f2.add(email);

		JLabel dob = new JLabel("DOB");
		dob.setBounds(300, 400, 80, 30);
		dob.setForeground(Color.BLACK);
		dob.setBackground(Color.WHITE);
		dob.setFont(new Font("calibir", Font.CENTER_BASELINE, 20));
		dob.setOpaque(true);
		f2.add(dob);

		JLabel course = new JLabel("COURSE");
		course.setBounds(300, 450, 100, 30);
		course.setForeground(Color.BLACK);
		course.setBackground(Color.WHITE);
		course.setFont(new Font("calibir", Font.CENTER_BASELINE, 20));
		course.setOpaque(true);
		f2.add(course);

		JLabel duration = new JLabel("DURATION");
		duration.setBounds(300, 500, 120, 30);
		duration.setForeground(Color.BLACK);
		duration.setBackground(Color.WHITE);
		duration.setFont(new Font("calibir", Font.CENTER_BASELINE, 20));
		duration.setOpaque(true);
		f2.add(duration);

		JTextField nametext = new JTextField();
		nametext.setBounds(500, 200, 200, 30);
		nametext.setForeground(Color.BLACK);
		nametext.setBackground(Color.WHITE);
		nametext.setFont(new Font("calibir", Font.CENTER_BASELINE, 15));
		nametext.setOpaque(true);
		f2.add(nametext);

		JTextField phonetext = new JTextField();
		phonetext.setBounds(500, 250, 200, 30);
		phonetext.setForeground(Color.BLACK);
		phonetext.setBackground(Color.WHITE);
		phonetext.setFont(new Font("calibir", Font.CENTER_BASELINE, 15));
		phonetext.setOpaque(true);
		f2.add(phonetext);

		JTextField addresstext = new JTextField();
		addresstext.setBounds(500, 300, 200, 30);
		addresstext.setForeground(Color.BLACK);
		addresstext.setBackground(Color.WHITE);
		addresstext.setFont(new Font("calibir", Font.CENTER_BASELINE, 15));
		addresstext.setOpaque(true);
		f2.add(addresstext);

		JTextField emailtext = new JTextField();
		emailtext.setBounds(500, 350, 200, 30);
		emailtext.setForeground(Color.BLACK);
		emailtext.setBackground(Color.WHITE);
		emailtext.setFont(new Font("calibir", Font.CENTER_BASELINE, 15));
		emailtext.setOpaque(true);
		f2.add(emailtext);

		JTextField dobtext = new JTextField();
		dobtext.setBounds(500, 400, 200, 30);
		dobtext.setForeground(Color.BLACK);
		dobtext.setBackground(Color.WHITE);
		dobtext.setFont(new Font("calibir", Font.CENTER_BASELINE, 15));
		dobtext.setOpaque(true);
		f2.add(dobtext);

		JTextField coursetext = new JTextField();
		coursetext.setBounds(500, 450, 200, 30);
		coursetext.setForeground(Color.BLACK);
		coursetext.setBackground(Color.WHITE);
		coursetext.setFont(new Font("calibir", Font.CENTER_BASELINE, 15));
		coursetext.setOpaque(true);
		f2.add(coursetext);

		String[] jcb = { "9am-12pm", "12pm-3pm", "3pm-6pm" };

		JComboBox durationtext = new JComboBox(jcb);

		durationtext.setBounds(500, 500, 200, 30);
		durationtext.setForeground(Color.BLACK);
		durationtext.setBackground(Color.WHITE);
		durationtext.setFont(new Font("calibir", Font.CENTER_BASELINE, 20));
		durationtext.setOpaque(true);
		f2.add(durationtext);

		JButton submit = new JButton("SUBMIT");
		submit.setBounds(400, 600, 120, 30);
		submit.setForeground(Color.BLACK);
		submit.setBackground(Color.WHITE);
		submit.setFont(new Font("calibir", Font.CENTER_BASELINE, 20));
		submit.setOpaque(true);
		f2.add(submit);

		submit.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent u) {

				try {
					Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "1234");

					String sql = "INSERT INTO NEW_REGISTRATION(NAME,PHONE,ADDRESS,EMAIL,DOB,COURSE,DURATION)"
							+ "VALUE(?,?,?,?,?,?,?)";

					String l = phonetext.getText();
					
					Long lp = Long.parseLong(l);

					String te = (String) durationtext.getSelectedItem();

					PreparedStatement ps = con.prepareStatement(sql);
					ps.setString(1, nametext.getText());
					ps.setLong(2, lp);
					ps.setString(3, addresstext.getText());
					ps.setString(4, emailtext.getText());
					ps.setString(5, dobtext.getText());
					ps.setString(6, coursetext.getText());
					ps.setString(7, te);

					ps.executeUpdate();

					JOptionPane.showMessageDialog(f2, "Registered Successfully", "information",
							JOptionPane.INFORMATION_MESSAGE);

				}

				catch (Exception q) {
					q.printStackTrace();
				}

			}

		});
	}

	void newlogin() {
		JFrame f3 = new JFrame("LOG IN");
		f3.setLayout(null);
		f3.setVisible(true);
		f3.setSize(1500, 900);
		f3.getContentPane().setBackground(new Color(156, 198, 219));

		JLabel emailid = new JLabel("EMAIL ID");
		emailid.setBounds(400, 200, 120, 30);
		emailid.setForeground(Color.BLACK);
		emailid.setBackground(Color.WHITE);
		emailid.setFont(new Font("calibir", Font.CENTER_BASELINE, 20));
		emailid.setOpaque(true);
		f3.add(emailid);

		JTextField emailidtext = new JTextField();
		emailidtext.setBounds(550, 200, 250, 30);
		emailidtext.setForeground(Color.BLACK);
		emailidtext.setBackground(Color.WHITE);
		emailidtext.setOpaque(true);
		emailidtext.setFont(new Font("calibir", Font.CENTER_BASELINE, 15));
		f3.add(emailidtext);

		JLabel phoneno = new JLabel("PHONE NO");
		phoneno.setBounds(400, 250, 120, 30);
		phoneno.setBackground(Color.WHITE);
		phoneno.setForeground(Color.BLACK);
		phoneno.setFont(new Font("calibir", Font.CENTER_BASELINE, 20));
		phoneno.setOpaque(true);
		f3.add(phoneno);

		JTextField pht = new JTextField();
		pht.setBounds(550, 250, 250, 30);
		pht.setForeground(Color.BLACK);
		pht.setBackground(Color.WHITE);
		pht.setOpaque(true);
		pht.setFont(new Font("calibir", Font.CENTER_BASELINE, 15));
		f3.add(pht);

		JButton submit = new JButton("SUBMIT");
		submit.setBounds(600, 300, 120, 30);
		submit.setForeground(Color.BLACK);
		submit.setBackground(Color.WHITE);
		submit.setFont(new Font("calibir", Font.CENTER_BASELINE, 20));
		submit.setOpaque(true);
		f3.add(submit);

		submit.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

//					JOptionPane.showMessageDialog(f3, "log in Successfully","information",JOptionPane.INFORMATION_MESSAGE);
//					
				try {
					Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/student", "root", "1234");

					String em = emailidtext.getText();
					String pt = pht.getText();

					long ph = Long.parseLong(pt);

					String sql = "SELECT * FROM NEW_REGISTRATION";
					PreparedStatement pst = con.prepareStatement(sql);
					ResultSet rs = pst.executeQuery(sql);

					while (rs.next()) {
						// System.out.println(rs.getLong(2)+"\t"+rs.getString(4));

						if (rs.getLong(2) == ph && rs.getString(4).equals(em))
						{
							System.out.println("login success");
							JOptionPane.showMessageDialog(f3, "Login Successfully", "information",
									JOptionPane.INFORMATION_MESSAGE);
							break;

						}
						

						
							
							

						}

					}

				

				catch (Exception t) {
					t.printStackTrace();
				}

			}

		});

	}

	public static void main(String[] args) {
		JFrame f1 = new JFrame("home");
		f1.setLayout(null);
		f1.setSize(1500, 900);
		f1.getContentPane().setBackground(new Color(156, 198, 219));
		f1.setVisible(true);

		JButton login = new JButton("LOG IN");
		login.setBounds(600, 350, 150, 30);
		login.setForeground(Color.black);
		login.setFont(new Font("calibir", Font.CENTER_BASELINE, 20));
		login.setBackground(Color.white);
		login.setOpaque(true);
		f1.add(login);

		JButton reg = new JButton("REGISTER");
		reg.setBounds(600, 300, 150, 30);
		reg.setForeground(Color.black);
		reg.setFont(new Font("calibir", Font.CENTER_BASELINE, 20));
		reg.setBackground(Color.white);
		reg.setOpaque(true);
		f1.add(reg);

		reg.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				NewRegister nr = new NewRegister();
				nr.newreg();
			}
		});

		login.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {

				NewRegister nr = new NewRegister();
				nr.newlogin();

			}
		});

	}

}
