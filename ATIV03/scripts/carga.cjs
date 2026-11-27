// Execute com mongosh a partir da raiz do repositório.

function lerCatalogo(sql) {
  function linhas(tabela, formato) {
    const bloco = sql.match(new RegExp('INSERT INTO ' + tabela + '\\s*\\([^;]+?\\)\\s*VALUES\\s*([^;]+);', 'i'))
    if (!bloco) throw new Error('Bloco ausente no SQL: ' + tabela)
    return bloco[1].trim().split(/\s*,\s*(?=\()/).map(linha => {
      const campos = linha.trim().match(formato)
      if (!campos) throw new Error('Registro inválido em ' + tabela + ': ' + linha)
      return campos.slice(1)
    })
  }

  const tipos = new Map(linhas('Types', /^\((\d+),\s*'([^']+)'\)$/))
  const documentos = new Map()
  for (const [id, nome, hp, ataque, defesa, ataqueEspecial, defesaEspecial, velocidade] of
    linhas('Pokemon', /^\((\d+),\s*'((?:[^']|'')+)',\s*(\d+),\s*(\d+),\s*(\d+),\s*(\d+),\s*(\d+),\s*(\d+)\)$/)) {
    documentos.set(id, { _id: Number(id), name: nome.replaceAll("''", "'"), hp: Number(hp),
      attack: Number(ataque), defense: Number(defesa), specialAttack: Number(ataqueEspecial),
      specialDefense: Number(defesaEspecial), speed: Number(velocidade), types: [] })
  }
  for (const [pokemon, tipo] of linhas('Rel_Pokemon_Type', /^\((\d+),\s*(\d+)\)$/)) {
    if (!documentos.has(pokemon) || !tipos.has(tipo)) throw new Error('Associação inválida: ' + pokemon + ', ' + tipo)
    documentos.get(pokemon).types.push(tipos.get(tipo))
  }
  return [...documentos.values()]
}

module.exports = { lerCatalogo }
