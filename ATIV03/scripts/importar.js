// Executar dentro do mongosh, na raiz do projeto.
const { readFileSync } = require('node:fs')
const { resolve } = require('node:path')
const { lerCatalogo } = require(resolve('scripts/carga.cjs'))
const catalogo = lerCatalogo(readFileSync('Script_Pokedex.sql', 'utf8'))
const resultado = db.getSiblingDB('pokedex').getCollection('Pokemon').bulkWrite(catalogo.map(({ _id, ...dados }) => ({
  updateOne: { filter: { _id: NumberInt(_id) }, update: { $setOnInsert: dados }, upsert: true }
})))
print('Pokémon lidos: ' + catalogo.length + '. Inseridos: ' + resultado.upsertedCount)
