package petradiobutton;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PetRadioButton extends JFrame implements ActionListener {

    private JRadioButton bird, cat, dog, rabbit, pig;
    private JLabel imageLabel;
    private ButtonGroup group;

    public PetRadioButton() {
        setTitle("Pet RadioButton Demo");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10)); // spacing

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new GridLayout(5, 1, 5, 5)); 
        leftPanel.setBackground(new Color(200, 255, 200)); 

        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        bird.setBackground(new Color(200, 255, 200));
        cat.setBackground(new Color(200, 255, 200));
        dog.setBackground(new Color(200, 255, 200));
        rabbit.setBackground(new Color(200, 255, 200));
        pig.setBackground(new Color(200, 255, 200));

        group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        leftPanel.add(bird);
        leftPanel.add(cat);
        leftPanel.add(dog);
        leftPanel.add(rabbit);
        leftPanel.add(pig);

        add(leftPanel, BorderLayout.WEST);

        JPanel centerPanel = new JPanel();
        centerPanel.setBackground(new Color(255, 230, 200)); 
        centerPanel.setLayout(new BorderLayout());

        imageLabel = new JLabel("Your pet image will appear here");
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        imageLabel.setVerticalAlignment(JLabel.CENTER);
        imageLabel.setOpaque(true); 
        imageLabel.setBackground(new Color(220, 220, 255));
        imageLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2)); 
        imageLabel.setFont(new Font("Arial", Font.BOLD, 16));

        centerPanel.add(imageLabel, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String selectedPet = e.getActionCommand();

        JOptionPane.showMessageDialog(this, "You selected: " + selectedPet);

       
        ImageIcon icon = new ImageIcon(selectedPet.toLowerCase() + ".jpg");
        imageLabel.setText(""); 
        imageLabel.setIcon(icon);
    }

    public static void main(String[] args) {
        new PetRadioButton();
    }
}