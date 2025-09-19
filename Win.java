import javax.swing.*;

//Lembre-se de extender a classe JFrame
public abstract class Win extends  JFrame{

    //Construtor
    public  Win(int largura, int altura, int posX, int posY, String titulo){
        //Primeiro incializa a janela em si
        setupFrame(largura, altura, posX, posY, titulo);
        //Depois os components dela
        setupComponents();
        //E por fim os deixa visiveis
        setVisible(true);
    }

    //X, Y e GAP
    protected int x , y, gap;

    public void setupFrame(int largura, int altura, int posX, int posY, String titulo){
        setSize(largura, altura);
        setLocation(posX, posY);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle(titulo);

    }

    protected void setupComponents(){

    }
    
  

    public void addRow(JComponent... components){
        //altura do maior component da linha
        int h = 0; 
        //Para todo compenent dentro do array "components"
        for(JComponent component: components){
            component.setLocation(x, y);
            component.setSize(component.getPreferredSize());            
            add(component);
            
            //a posição x do proximo component sera a largura do component
            //atual + o gap
            x += component.getSize().width + gap;
            //se a altura do component for maior que H
            if (component.getSize().height > h){
                //H se tornara a latura desse component
                h = component.getSize().height;
            }
        }
        //X volta a ser gap ou seja o valor inicial 10
        x = gap;
        //Y sera ele mesmo + o H(altura do maior component) + o gap
        y += h + gap;

    }
}