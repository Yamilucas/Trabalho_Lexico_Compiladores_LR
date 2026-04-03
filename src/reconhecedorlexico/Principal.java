package reconhecedorlexico;

import java.util.Scanner;

public class Principal { // Classe principal que executa a análise léxica baseada no AFD definido, verificando a validade dos tokens na linguagem.

    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in); // Scanner para entrada de dados do usuário
        String token; // Armazena a String do token que será analisado
        Analise_Lexica_Trabalho_LR al; // Objeto responsável pela análise léxica conforme as regras do AFD
        
        System.out.print("Digite o token a ser analisado: ");
        token = ler.nextLine(); // Lê o token digitado pelo usuário
        
        al = new Analise_Lexica_Trabalho_LR(token); // Inicializa o analisador léxico com o token fornecido
        Boolean saida = al.analisador(); // Executa a análise e armazena o resultado (true/false)
        
        System.out.println("\nCaminho percorrido: " + al.getCaminho()); // Exibe a sequência de estados percorridos no AFD (ex: q0->q1)
        
        // Exibe o resultado da análise
        if (saida) {
            System.out.println("O token foi aceito na linguagem!"); // Mensagem para token válido
        } else {
            System.out.println("O token nao foi aceito na linguagem!"); // Mensagem para token inválido
            System.out.println("Motivo: " + al.getMensagemErro()); // Exibe o erro específico que causou a rejeição do token
        }
    }
}