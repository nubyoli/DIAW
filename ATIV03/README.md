# Atividade 04 · Pokédex com Spring Boot e MongoDB

A Pokédex permite pesquisar Pokémon por nome ou número, filtrar por tipo, consultar os seis atributos e cadastrar, editar ou excluir registros. A interface React + Vite da Atividade 03 consulta uma API REST em Spring Boot. Os dados ficam na coleção `Pokemon` do banco `pokedex`.

## Telas da aplicação

### Catálogo

A listagem reúne a busca por nome ou número, o filtro por tipo e a ordenação. O botão **Cadastrar Pokémon** abre o formulário de inclusão.

![Catálogo da Atividade 04 com os cards e o botão Cadastrar Pokémon acima da lista](./pokedex/docs/screenshots/atividade04-catalogo.png)

### Cadastro de Pokémon

Informe um número livre na Pokédex, o nome, os tipos separados por vírgula e os seis atributos. Ao clicar em **Salvar**, a aplicação envia o cadastro à API. A captura mostra o preenchimento de exemplo para Chikorita, número 152, antes do envio.

![Formulário de cadastro preenchido com Chikorita, número 152, tipo Grass e seis atributos](./pokedex/docs/screenshots/atividade04-cadastro.png)

### Detalhes, edição e exclusão

Ao selecionar um card, a tela de detalhes exibe os atributos e os tipos do Pokémon. Nela, **Editar** abre o formulário com os valores atuais e **Excluir** solicita confirmação.

![Detalhes de Bulbasaur com os tipos Grass e Poison, atributos base e botões Editar e Excluir](./pokedex/docs/screenshots/atividade04-detalhes.png)

## Como executar

Use o JDK 25, Node.js 20.19+ da linha 20 ou 22.12+, npm e, para a importação direta opcional, MongoDB Shell (`mongosh`). Os comandos abaixo partem da raiz do projeto e usam PowerShell.

### 1. Configurar o MongoDB

**Com um cluster existente no Atlas**, abra o cluster, clique em **Connect → Drivers** e copie a URI. Use as credenciais de um usuário do banco com acesso de leitura e escrita ao banco `pokedex`, substitua os campos indicados na URI e confira se o seu IP está autorizado em **Network Access**. Se a senha contiver caracteres reservados na URI, use a versão codificada desses caracteres.

Na pasta `pokedex-backend`, crie ou abra `application-local.properties`. Escreva uma linha começando com `spring.mongodb.uri=` e cole o endereço completo do Atlas depois do sinal de igual. Salve o arquivo. Esse arquivo é privado e está no `.gitignore` do backend. Se você já definiu uma variável de conexão em um terminal anterior, abra um novo terminal para iniciar o projeto.

### 2. Iniciar o backend

Abra um terminal na raiz do projeto:

```powershell
cd pokedex-backend
.\mvnw.cmd spring-boot:run
```

Mantenha o Spring Boot em execução. Para conferir a conexão, abra [a listagem de Pokémon](http://localhost:8080/api/pokemons). Antes da carga inicial, uma coleção vazia retorna `[]`.

### 3. Carregar os 151 Pokémon

Abra outro terminal na raiz do projeto e execute:

```powershell
node ./scripts/importar-pela-api.mjs
```

O script envia os registros à mesma API usada pela interface. Ao aparecer **Carga concluída**, abra [o Pokémon de número 25](http://localhost:8080/api/pokemons/25) e confira se a resposta contém o nome **Pikachu**. No Atlas, os documentos ficam em **Data Explorer → pokedex → Pokemon**.

Como alternativa, para importar diretamente com o MongoDB Shell, execute na raiz:

```powershell
$linha = Get-Content ./pokedex-backend/application-local.properties | Where-Object { $_ -match '^spring\.mongodb\.uri=' }
$endereco = ($linha -split '=', 2)[1].Trim()
mongosh "$endereco" --file scripts/importar.js
```

Para uma instância local, use `mongodb://localhost:27017/pokedex` como endereço.

A carga lê os Pokémon, os atributos e as associações de tipos do [Script_Pokedex.sql](./Script_Pokedex.sql). Em uma coleção vazia, insere **151 documentos**. Cada documento usa o número do Pokémon como `_id` e armazena os nomes dos tipos em uma lista. Mew aparece com a lista vazia porque o script não fornece uma associação de tipo para ele.

Execute a carga uma vez na preparação do banco. Ela preserva registros existentes com o mesmo número. Reexecutá-la insere novamente os Pokémon do script que tiverem sido excluídos. Reiniciar o backend não executa a carga.

### 4. Iniciar o frontend

Abra outro terminal na raiz do projeto:

```powershell
cd pokedex
npm ci
npm run dev
```

Acesse a [Pokédex](http://localhost:5173). O Vite encaminha as chamadas a `/api` para o backend na porta 8080. A pesquisa, o filtro e a ordenação são aplicados sobre a lista retornada pela API.

## Operações da API

| Método | Rota | Operação | Sucesso |
| --- | --- | --- | --- |
| GET | `/api/pokemons` | Listar o catálogo | 200 |
| GET | `/api/pokemons/{id}` | Consultar os detalhes | 200 |
| POST | `/api/pokemons` | Cadastrar com um número livre | 201 |
| PUT | `/api/pokemons/{id}` | Atualizar os dados mantendo o número | 200 |
| DELETE | `/api/pokemons/{id}` | Excluir o registro | 204 |

Exemplo de corpo JSON para cadastrar um registro de teste:

```json
{
  "id": 1001,
  "name": "Pokémon de teste",
  "hp": 45,
  "attack": 49,
  "defense": 49,
  "specialAttack": 65,
  "specialDefense": 65,
  "speed": 45,
  "types": ["Grass", "Poison"]
}
```

Um cadastro com número já utilizado retorna `409`. Consultar, editar ou excluir um número inexistente retorna `404`.

## Como verificar na interface

1. Pesquise Pikachu, aplique o filtro Electric e abra o card para consultar seus atributos.
2. Clique em **Cadastrar Pokémon**, informe um número livre, preencha os dados e salve.
3. Abra os detalhes do novo Pokémon, clique em **Editar**, altere um atributo e salve. Recarregue a página e confira o novo valor.
4. Clique em **Excluir** nos detalhes, confirme e recarregue a página para verificar a remoção.

