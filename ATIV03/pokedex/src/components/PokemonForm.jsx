import { useEffect, useRef, useState } from 'react'
import { STAT_LABELS } from '../utils/pokemon'

export default function PokemonForm({ pokemon, onSave, onClose }) {
  const dialog = useRef(null)
  const [error, setError] = useState('')
  const [saving, setSaving] = useState(false)

  useEffect(() => {
    const element = dialog.current
    element.showModal()
    return () => element.close()
  }, [])

  async function submit(event) {
    event.preventDefault()
    const fields = new FormData(event.currentTarget)
    const payload = {
      id: Number(fields.get('id')), name: fields.get('name').trim(),
      types: fields.get('types').split(',').map(value => value.trim()).filter(Boolean),
    }
    for (const key of Object.keys(STAT_LABELS)) payload[key] = Number(fields.get(key))
    setSaving(true)
    setError('')
    try {
      await onSave(payload)
    } catch (err) {
      setError(err.message)
      setSaving(false)
    }
  }

  return <dialog ref={dialog} className="pokemon-dialog editor" aria-labelledby="editor-title"
    onCancel={event => { event.preventDefault(); if (!saving) onClose() }}>
    <form onSubmit={submit}>
      <h2 id="editor-title">{pokemon ? 'Editar Pokémon' : 'Cadastrar Pokémon'}</h2>
      <label>Número da Pokédex<input required name="id" type="number" min="1" max="2147483647" readOnly={!!pokemon} defaultValue={pokemon?.id} /></label>
      <label>Nome<input required name="name" defaultValue={pokemon?.name} /></label>
      <label>Tipos (separados por vírgula)<input name="types" placeholder="Grass, Poison" defaultValue={pokemon?.types.map(t => t.name).join(', ')} /></label>
      <div className="editor-stats">{Object.entries(STAT_LABELS).map(([key, label]) =>
        <label key={key}>{label}<input required type="number" min="0" max="2147483647" name={key} defaultValue={pokemon?.stats[key]} /></label>)}</div>
      {error && <p role="alert">{error}</p>}
      <div className="view-controls"><button type="button" disabled={saving} onClick={onClose}>Cancelar</button>
        <button className="primary-button" disabled={saving}>{saving ? 'Salvando…' : 'Salvar'}</button></div>
    </form>
  </dialog>
}
