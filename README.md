## Service Pattern - Circuit Breaker
### products-api-cb conecta em [ evaluations-api-cb ]

Exemplifica a busca da lista de avaliações pelo ID do produto, se a api de avaliações estiver fora,
lista as avaliações que foram salvas anteriormente no cache.