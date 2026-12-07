package br.com.leo.tarefamod19;

import java.lang.annotation.*;

/**
 * Anotação criada na tarefa do módulo 18.
 * RetentionPolicy.RUNTIME é o que permite ler o valor via reflection em tempo de execução.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Tabela {

    String value();
}
