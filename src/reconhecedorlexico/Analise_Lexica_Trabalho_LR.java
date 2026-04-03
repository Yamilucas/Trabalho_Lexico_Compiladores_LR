package reconhecedorlexico;

public class Analise_Lexica_Trabalho_LR { // Analisador lexico baseado no AFD para validar tokens conforme as regras da linguagem

    private String s;        // String do token a ser analisado
    private int i;           // Indice para percorrer o token caractere por caractere
    private String caminho;  // Caminho dos estados percorridos no AFD (ex: q0->q1->q2)
    private String mensagemErro; // Mensagem de erro caso o token seja invalido

    // Estados do Automato Finito Deterministico (AFD)
    private String Q0 = "q0";
    private String Q1 = "q1"; 
    private String Q2 = "q2"; 
    private String Q3 = "q3"; 
    private String Q4 = "q4"; 
    private String Q5 = "q5"; 
    private String Q6 = "q6"; 
    private String Q7 = "q7"; 
    private String Q8 = "q8"; 
    private String Q9 = "q9"; 
    private String Q10 = "q10"; 
    private String Q11 = "q11";

    public Analise_Lexica_Trabalho_LR(String s) { // Inicializa o analisador com o token a ser verificado
        this.s = s;
        this.i = 0;
        this.caminho = Q0; // O caminho sempre comeca no estado q0
        this.mensagemErro = ""; // Mensagem vazia ate que um erro seja encontrado
    }

    public char cabecote() { // Retorna o caractere atual ou '?' se o token terminou
        if ((i < s.length()) && (s.length() > 0)) {
            return s.charAt(i);
        }
        else return '?';
    }

    public Boolean analisador() { // Metodo principal que verifica se o token eh valido (true) ou invalido (false)
        char c;               // Caractere atual sendo analisado
        String estadoAtual = Q0; // Estado inicial do AFD eh sempre Q0

        c = cabecote(); // Le o primeiro caractere do token
        i++;            // Avanca para o proximo caractere

        // Analise baseada no caractere inicial
        if (Character.isLetter(c)) { // Se o caractere inicial for uma letra
            estadoAtual = Q1; // Estado Q1 
            caminho += "->" + estadoAtual;
            
            // Permite letras, digitos ou underline em loop (estado final)
            while ((i < s.length()) && (Character.isLetter(cabecote()) || Character.isDigit(cabecote()) || cabecote() == '_')) {
                c = cabecote();
                i++;
                caminho += "->" + estadoAtual; 
            }
            
            if (i >= s.length()) { // Verifica se o token terminou
                return true; // Token valido
            } else {
                mensagemErro = "Caractere invalido em identificador: '" + cabecote() + "' (deve ser letra, numero ou _)";
                return false; // Token invalido
            }
        }
        else if (Character.isDigit(c)) { // Se o caractere inicial for um numero
            estadoAtual = Q2; // Estado Q2 (
            caminho += "->" + estadoAtual;
            
            while ((i < s.length()) && Character.isDigit(cabecote())) { // Loop para digitos no Estado Finsl Q2
                c = cabecote();
                i++;
                caminho += "->" + estadoAtual;
            }
            
            if (i < s.length() && cabecote() == '.') { // Verifica ponto após sair do(s) numero(s) do Q2. 
                estadoAtual = Q3; // Estado Q3 
                caminho += "->" + estadoAtual; 
                i++;
                
                if (i < s.length() && Character.isDigit(cabecote())) { // Verifica se há numero apos o ponto do Q3
                    estadoAtual = Q4; // Estado Q4 
                    caminho += "->" + estadoAtual;
                    c = cabecote();
                    i++;
                    
                    while ((i < s.length()) && Character.isDigit(cabecote())) { // Loop para digitos apos o ponto no estado final Q4
                        c = cabecote();
                        i++;
                        caminho += "->" + estadoAtual;
                    }
                    
                    if (i >= s.length()) { // Token terminou corretamente
                        return true; 
                    } else {
                        mensagemErro = "Caractere invalido em: '" + cabecote() + "' (deve ser numero)";
                        return false;
                    }
                } else {
                    mensagemErro = "Faltam digitos apos o ponto";
                    return false;
                }
            }
            else if (i >= s.length()) { // Token terminou com numero 
                return true;
            } else {
                mensagemErro = "Caractere invalido em : '" + cabecote() + "' (deve ser numero ou .)";
                return false;
            }
        }
        else if (c == '_') { // Se o caractere inicial for underline
            estadoAtual = Q5; // Estado Q5 
            caminho += "->" + estadoAtual;
            
            if (i < s.length() && Character.isDigit(cabecote())) { // Verifica se underline eh seguido por digito
                estadoAtual = Q2; // Estado Q2 
                caminho += "->" + estadoAtual;
                c = cabecote();
                i++;
                
                while ((i < s.length()) && Character.isDigit(cabecote())) { // Loop para numeros no estado final Q2
                    c = cabecote();
                    i++;
                    caminho += "->" + estadoAtual;
                }
                
                if (i < s.length() && cabecote() == '.') { // Verifica ponto após sair do(s) numero(s) do Q2. 
                    estadoAtual = Q3; // Estado Q3
                    caminho += "->" + estadoAtual;
                    i++;
                    
                    if (i < s.length() && Character.isDigit(cabecote())) { // Verifica se há numeros apos o ponto do Q3
                        estadoAtual = Q4; // Estado Q4 
                        caminho += "->" + estadoAtual;
                        c = cabecote();
                        i++;
                        
                        while ((i < s.length()) && Character.isDigit(cabecote())) { // Loop para numeros apos o ponto
                            c = cabecote();
                            i++;
                            caminho += "->" + estadoAtual;
                        }
                        
                        if (i >= s.length()) { // Token terminou corretamente
                            return true;
                        } else {
                            mensagemErro = "Caractere invalido : '" + cabecote() + "' (deve ser numero)";
                            return false;
                        }
                    } else {
                        mensagemErro = "Faltam numeros apos o ponto";
                        return false;
                    }
                }
                else if (i >= s.length()) { // Token terminou como numero inteiro com underline
                    return true;
                } else {
                    mensagemErro = "Caractere invalido apos underline: '" + cabecote() + "' (deve ser numero ou .)";
                    return false;
                }
            } else {
                mensagemErro = "Underline deve ser seguido por numeros";
                return false;
            }
        }
        else if (c == '\'') { // Se o token comecar com aspas simples
            estadoAtual = Q6; // Estado Q6 
            caminho += "->" + estadoAtual;
            
            while ((i < s.length()) && (cabecote() != '\'')) { // Aceita qualquer caractere ate fechar aspas
                c = cabecote();
                i++;
                caminho += "->" + estadoAtual;
            }
            
            if (i < s.length() && cabecote() == '\'') { // Verifica fechamento das aspas
                estadoAtual = Q7; // Estado Q7 
                caminho += "->" + estadoAtual;
                i++;
                if (i >= s.length()) { // Nada pode vir apos o fechamento das aspas
                    return true;
                } else {
                    mensagemErro = "Nao pode haver caracteres apos as aspas simples";
                    return false;
                }
            } else {
                mensagemErro = "Aspas simples nao fechadas";
                return false;
            }
        }
        else if (c == '/') { // Se o token comecar com barra
            estadoAtual = Q8; // Estado Q8 
            caminho += "->" + estadoAtual;
            
            if (i < s.length() && cabecote() == '/') { // Verifica se eh comentario (//)
                estadoAtual = Q9; // Estado Q9 
                caminho += "->" + estadoAtual;
                i++;
                
                while ((i < s.length()) && (cabecote() != '\n')) { // Aceita qualquer caractere ate o fim da linha depois do (//)
                    c = cabecote();
                    i++;
                    caminho += "->" + estadoAtual;
                }
                return true; // Comentario valido
            } else {
                mensagemErro = "Barra unica invalida (use // para comentario)";
                return false;
            }
        }
        else if (c == '{') { // Se o token comecar com chave
            estadoAtual = Q10; // Estado Q10 
            caminho += "->" + estadoAtual;
            
            while ((i < s.length()) && (cabecote() != '}')) { // Aceita qualquer caractere ate fechar chave
                c = cabecote();
                i++;
                caminho += "->" + estadoAtual;
            }
            
            if (i < s.length() && cabecote() == '}') { // Verifica fechamento da chave
                estadoAtual = Q11; // Estado Q11
                caminho += "->" + estadoAtual;
                i++;
                if (i >= s.length()) { // Nada pode vir apos o fechamento das chaves 
                    return true;
                } else {
                    mensagemErro = "Nao pode haver caracteres apos o fechamento da chave";
                    return false;
                }
            } else {
                mensagemErro = "Chave nao fechada";
                return false;
            }
        }
        else { // Caractere inicial nao reconhecido
            mensagemErro = "Caractere inicial nao aceito na linguagem: '" + c + "'";
            return false;
        }
    }

    public String getCaminho() { // Retorna o caminho de estados percorridos
        return caminho;
    }

    public String getMensagemErro() { // Retorna a mensagem de erro (se houver)
        return mensagemErro;
    }
}