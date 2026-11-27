const base = '/api/pokemons'

export async function requestPokemon(method, id, pokemon, signal) {
  const response = await fetch(id == null ? base : `${base}/${id}`, {
    method, signal,
    headers: pokemon ? { 'Content-Type': 'application/json' } : undefined,
    body: pokemon ? JSON.stringify(pokemon) : undefined,
  })
  if (!response.ok) {
    const problem = await response.json().catch(() => ({}))
    throw new Error(problem.detail || `A API retornou o erro ${response.status}.`)
  }
  return response.status === 204 ? null : response.json()
}
