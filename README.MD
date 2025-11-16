Caminho Basicos

conectarBD() — Caminhos Básicos

N1 → N2 → N3

N1 → N2 → N4 → N3

verificarUsuario() — Caminhos Básicos

A1 → A2 → A3 → A4(true) → A5 → A7

A1 → A2 → A3 → A4(false) → A7

A1 → A2 → A3 → A6 → A7

---------------------------------------------------------------------

COMPLEXIDADE CICLOMÁTICA; M = E – N + 2 decisões (if, try/catch) + 1

Temos :

1 condição (if (rs.next()))

1 try/catch ( caminho alternativo)

Então:

M = 2 + 1 M = 3

Complexidade Ciclomática = 3

--------------------------------------------------------------------
Perguntas:
O código foi devidamente documentado?
Não, o código não foi devidamente documentado.
Ele não possui comentários explicando o que cada parte faz, não tem Javadoc nos métodos e não descreve o propósito da classe nem das variáveis. Tudo está sem explicação.

As variáveis e constantes possuem nomenclatura?
Sim, as variáveis possuem nomes, porém a nomenclatura não está adequada.
As variáveis existem mas não tem nomenclaturas claras 

Existem legibilidade e organização no código?
Não, o código não apresenta boa legibilidade nem boa organização.
o código até funciona se corrigido, mas do jeito que está escrito, não é organizado nem fácil de ler.

Todos os NullPointers foram tratados?
Não, os possíveis não foram tratados.

As conexões utilizadas foram fechadas?
As conexões não foram fechadas, o que pode causar consumo desnecessário de recursos e deixar o banco sobrecarregado.