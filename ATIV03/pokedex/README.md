# Pokédex 

Atividade 03 de Desenvolvimento e Integração de Aplicações Web. Aplicação React + Vite para explorar os 151 Pokémon de Kanto e os 12 treinadores do arquivo fornecido na atividade.

## Executar

Requer Node.js 20.19+ da linha 20 ou Node.js 22.12+ e npm, conforme os requisitos do Vite instalado.

No terminal, entre na pasta da aplicação:

```powershell
cd pokedex
```

```bash
npm install
npm run dev
```

## Dados e imagens

O catálogo e os detalhes são consultados na API Spring Boot em `/api/pokemons`. O frontend envia os cadastros, edições e exclusões à mesma API. Consulte as [instruções do projeto](../README.md) para configurar o MongoDB, importar os dados e iniciar o backend antes de abrir a interface.

A aba de treinadores utiliza os dados estáticos da Atividade 03. As imagens continuam usando os sprites da PokéAPI com uma imagem local de substituição quando o sprite não está disponível.

## Organização

```text
src/
  components/
    HoloCard.jsx         # React Bits adaptado para conteúdo React e clique no modal
    HoloCard.css         # Estilos do efeito holográfico
    PokemonCard.jsx      # Card com atributos
    PokemonDetails.jsx   # Modal com detalhes e treinadores
    PokemonForm.jsx      # Cadastro e edição pela API
    PokemonImage.jsx     # Imagem com alternativa local
    SearchBar.jsx        # Pesquisa, filtro e ordenação
    StatList.jsx         # Atributos compactos ou em barras
    TrainerList.jsx      # Treinadores e equipes
    TypeBadges.jsx       # Identificação visual dos tipos
  data/
    trainers.json
    pokemon-type-colors.js
  services/catalog.js     # Requisições ao backend Spring Boot
  services/pokeapi.js     # Consulta opcional e cache de imagens
  utils/pokemon.js        # Catálogo, pesquisa e ordenação
  App.jsx                # Estados, navegação e paginação
  App.css                # Interface e responsividade
  index.css              # Estilos globais e Tailwind
  main.jsx               # Entrada React com StrictMode
public/                  # Ícone e imagem alternativa locais
docs/screenshots/        # Capturas da aplicação
```

## Capturas da aplicação

### Pokédex

Busca, filtros e cards com sprites em pixel art, cores por tipo e efeito holográfico.

![Pokédex com busca, filtros e cards dos Pokémon](docs/screenshots/pokedex.png)

### Treinadores

Lista de treinadores com suas insígnias e equipes de Pokémon.

![Treinadores e suas equipes de Pokémon](docs/screenshots/treinadores.png)
