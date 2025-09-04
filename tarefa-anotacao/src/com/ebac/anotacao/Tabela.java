package com.ebac.anotacao; // Ajuste este pacote para o seu pacote principal

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Anotação customizada para associar um nome de tabela a uma classe.
 * <p>
 * A anotação {@code @Retention(RetentionPolicy.RUNTIME)} garante que
 * as informações da anotação estarão disponíveis em tempo de execução,
 * permitindo que outras partes do código (como Reflection) as leiam.
 * <p>
 * A anotação {@code @Target(ElementType.TYPE)} restringe o uso desta
 * anotação apenas para classes, interfaces ou enums, que são os
 * elementos que tipicamente representam tabelas em um banco de dados.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Tabela {
    
    /**
     * O valor desta anotação define o nome da tabela associada.
     * Como é o único membro da anotação, ela pode ser declarada de forma
     * concisa: {@code @Tabela("nome_da_tabela")}.
     *
     * @return O nome da tabela como uma {@code String}.
     */
    String value();
}