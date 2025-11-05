//importacoes
import javax.swing.*; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener;
import java.util.ArrayList; 

public class App {
    
    
    JFrame janela;  // criar janela
    JTextField tarefa; // criar textbox pra por a tarefa 
    JTextArea lista;  // criar a lista pra janela
 
    ArrayList<String> tarefas = new ArrayList<>();  // lista
    
    public App() {
        janela = new JFrame("lista de tarefas"); // criar janela e o titulo
        janela.setSize(400, 450);  // tamanho
        janela.setLayout(null); // centralizar

        tarefa = new JTextField();  // criar textbox
        tarefa.setBounds(10, 10, 360, 25); // tamanho
        janela.add(tarefa); // colocar na janela

        JButton botao = new JButton("adicionar tarefa"); // botao
        botao.setBounds(10, 45, 360, 30); //tamanho botao
        janela.add(botao); // colocar botao na janela

        lista = new JTextArea(); // colocar lista

        JScrollPane scroll = new JScrollPane(lista); // container e colocar scroll pra caso vc teste muito
        scroll.setBounds(10, 85, 360, 300); 
        janela.add(scroll);


        botao.addActionListener(new ActionListener() { // acao do botao
            public void actionPerformed(ActionEvent e) {
                adicionart(); // adicionar a lista
            }
        });
        
        janela.setVisible(true); // auto explicativo
    }
    
    // funcao de adicionar
    private void adicionart() { 
        String nova = tarefa.getText().trim(); // string que vai pegar a textbox
        
        if (nova.length() > 0) { // se nao estiver vazio
            tarefas.add(nova); // adiciona
            aplista(); // funcao pra aparecer na lista
        } 
    }

    
    private void aplista() {  // aparecer na lista
        String texto = ""; // vazio
        
        // constrói o texto da lista
        for (int i = 0; i < tarefas.size(); i++) {
            texto += (i + 1) + ". " + tarefas.get(i) + "\n";
        } 
        
        lista.setText(texto); // inserido na string texto
    }
        
    public static void main(String[] args) { // é a main recomendada para window-swing (nao sei pq mas aprendi no projeto passado com IA)
        SwingUtilities.invokeLater(() -> new App());
    }
}