package br.com.leo.tarefamod19;

/**
 * Tarefa do módulo 19: lê a anotação @Tabela em tempo de execução
 * usando reflection e imprime o nome da tabela no console.
 */
public class App {

    public static void main(String[] args) {
        Class<ClasseComAnotacao> classe = ClasseComAnotacao.class;

        if (classe.isAnnotationPresent(Tabela.class)) {
            Tabela tabela = classe.getAnnotation(Tabela.class);
            System.out.println("Nome da tabela: " + tabela.value());
        } else {
            System.out.println("A classe " + classe.getSimpleName() + " não possui a anotação @Tabela");
        }
    }
}
