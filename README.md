# Sistema Distribuidora
Repositório destinado ao projeto da disciplina de Programação Orientada a Objetos
---
## ideias
**classe estoque**:

poderia ter um sistema em que mostra os produtos que cada fornecedor fornece a empresa, exemplo:

***[fornecedor: produto, produto, produto]***

um dicionário mesmo.

como também uma variável que dita o valor máximo do estoque. ter algum limite ali que quando chegar nele, a classe de alertas emitir um sinal. exmplo:

EstoqMax = 5000

if(EstoqMax > 4000 && EstoqMax < 5000) -> emitia um alerta de estoque quase cheio, algo assim.

---
**classe de controles**

essa parte poderia juntar junto com o atributo de quantidade dos protutos. primeiramente pensei em colocar esse atributo como manual, mas vi que ia ficar muito cansativo. então a medida que os produtos forem chegando, ou seja, no ContEntrada, a quantidade vai aumentao lá e dinamicamente na classe produto também.

também seria legal colocar, sla, fazer tipo um registro das entrada e saídas com o nome do fornecedor, a quantidade de produtos e quais produtos.

e também a parte de alertas de estoque max e min vão ficar justamente nessa classe, como vai ser relcionado a entrada e saída de produtos, ou seja, quantidades, tá totalmente relacionado com isso, colocar aqui vai quebrar menos a cabeça e facilitar mais o processo.