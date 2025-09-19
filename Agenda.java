import javax.swing.*;

public class Agenda extends Win{

    public Agenda(){
        super(500, 300, 400, 400, "AGENDA");
    }
    //Definindo os components
    private JLabel labelNome, labelId, labelSexo, labelTelefone;
    private JTextField id, nome, telefone;
    private JRadioButton pessoa, empresa;
    private JComboBox sexo;
    private JCheckBox amigo, cliente;
    private JButton ok, cancelar;



    @Override
    protected void setupComponents(){
        setLayout(null);
        //Implementando os components

        //Labels
        labelNome = new JLabel("Nome");
        labelId = new JLabel("ID");
        labelSexo = new JLabel("Sexo");
        labelTelefone = new JLabel("Telefone");

        //Text Fields
        id = new JTextField(5);
        nome = new JTextField(20);
        telefone = new JTextField(11);

        //Radio Button
        pessoa = new JRadioButton("Pessoa");
        empresa = new JRadioButton("Amigo");
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(pessoa);
        grupo.add(empresa);

        //Combo Box
        sexo = new JComboBox(
            new String[]{
                "Masculino", "Femenino"
            }
        );

        //Check Box
        amigo = new JCheckBox("Amigo");
        cliente = new JCheckBox("Cliente");

        //Buttons
        ok = new JButton("OK");
        cancelar = new JButton("CANCELAR");

        //Usando o método ADD ROW para adicionar os components
        //em sequencia

        //Valores inciais para X, Y e GAP
        x = y = gap = 10;       

        addRow(labelNome, nome, labelId, id);
        addRow(labelSexo, sexo, labelTelefone, telefone);
        addRow(amigo);
        addRow(cliente);
        addRow(ok, cancelar);

        

        

    }
}