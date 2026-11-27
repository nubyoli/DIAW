import { readFileSync } from 'node:fs'
import { lerCatalogo } from './carga.cjs'

const api = 'http://127.0.0.1:8080/api/pokemons'

async function importar() {
  const sql = readFileSync(new URL('../Script_Pokedex.sql', import.meta.url), 'utf8')
  const catalogo = lerCatalogo(sql)
  let inseridos = 0
  for (const { _id, ...dados } of catalogo) {
    const resposta = await fetch(api, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ id: _id, ...dados }),
    })
    await resposta.text()
    if (resposta.status === 409) continue
    if (resposta.status !== 201) throw new Error(`Pokémon #${_id}: HTTP ${resposta.status}.`)
    inseridos++
  }
  console.log(`Carga concluída. Inseridos: ${inseridos}. Já cadastrados: ${catalogo.length - inseridos}.`)
}

importar().catch(erro => {
  console.error(erro.cause?.code ? `Falha ao acessar ${api}: ${erro.cause.code}` : erro.message)
  process.exitCode = 1
})
