import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RadioButtonDemo extends JFrame implements ActionListener {

    JRadioButton bird, cat, dog, rabbit, pig;
    JLabel imageLabel;

    public RadioButtonDemo() {

        setTitle("Radio Button Demo");
        setSize(600,400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig");

        ButtonGroup group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        JPanel left = new JPanel(new GridLayout(5,1));
        left.add(bird);
        left.add(cat);
        left.add(dog);
        left.add(rabbit);
        left.add(pig);

        imageLabel = new JLabel();

        add(left);
        add(imageLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String pet = "";
        String image = "";

        if(bird.isSelected()){
            pet = "Bird";
            image = "images/bird.jpg";
        }
        else if(cat.isSelected()){
            pet = "Cat";
            image = "images/cat.jpg";
        }
        else if(dog.isSelected()){
            pet = "Dog";
            image = "images/dog.jpg";
        }
        else if(rabbit.isSelected()){
            pet = "Rabbit";
            image = "images/rabbit.jpg";
        }
        else if(pig.isSelected()){
            pet = "Pig";
            image = "images/pig.jpg";
        }

        imageLabel.setIcon(new ImageIcon(image));

        JOptionPane.showMessageDialog(this,
                "You selected: " + pet);
    }

    public static void main(String[] args) {
        new RadioButtonDemo();
    }
}