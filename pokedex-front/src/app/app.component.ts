
import { Component } from '@angular/core';
import { PokemonService } from './pokemon.service';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  busqueda = '';
  pokemon: any = null;
  errorMsg = '';
  cargando = false;
  mostrarModal = false;

  constructor(private pokemonService: PokemonService) {}

  buscar(): void {
    const valor = this.busqueda.trim();
    if (!valor) {
      this.errorMsg = 'Escribe el nombre o ID del Pokémon para buscar.';
      this.pokemon = null;
      return;
    }

    this.cargando = true;
    this.errorMsg = '';

    this.pokemonService.obtenerPorParam(valor).subscribe({
      next: (data) => {
        this.pokemon = data;
        this.cargando = false;
      },
      error: () => {
        this.pokemon = null;
        this.cargando = false;
        this.errorMsg = 'No se encontró el Pokémon o falló la conexión con el backend.';
      }
    });
  }

  buscarAleatorio(): void {
    this.cargando = true;
    this.errorMsg = '';

    this.pokemonService.obtenerAleatorio().subscribe({
      next: (data) => {
        this.pokemon = data;
        this.busqueda = String(data?.id ?? '');
        this.cargando = false;
      },
      error: () => {
        this.pokemon = null;
        this.cargando = false;
        this.errorMsg = 'Error al obtener un Pokémon aleatorio (1 - 150).';
      }
    });
  }

  cambiarId(delta: number): void {
    if (!this.pokemon?.id) return;
    const nuevoId = Number(this.pokemon.id) + delta;
    if (nuevoId < 1) return;

    this.cargando = true;
    this.errorMsg = '';

    this.pokemonService.obtenerPorParam(String(nuevoId)).subscribe({
      next: (data) => {
        this.pokemon = data;
        this.busqueda = String(data?.id ?? '');
        this.cargando = false;
      },
      error: () => {
        this.cargando = false;
        this.errorMsg = `No se pudo cargar el Pokémon #${nuevoId}.`;
      }
    });
  }

  limpiarBusqueda(): void {
    this.busqueda = '';
    this.errorMsg = '';
  }

  get imagenUrl(): string {
    return (
      this.pokemon?.sprites?.other?.['official-artwork']?.front_default ||
      this.pokemon?.sprites?.other?.home?.front_default ||
      this.pokemon?.sprites?.front_default ||
      'https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/25.png'
    );
  }

  get experienciaBase(): any {
    return this.pokemon?.base_experience ?? this.pokemon?.baseExperience ?? '-';
  }

  get tipoPrincipal(): string {
    return this.pokemon?.types?.[0]?.type?.name || 'normal';
  }

  getStatValor(stat: any): number {
    const val = Number(stat?.base_stat ?? stat?.baseStat ?? 0);
    return isNaN(val) ? 0 : val;
  }

  getStatPorcentaje(stat: any): number {
    const val = this.getStatValor(stat);
    return Math.min(100, Math.round((val / 180) * 100));
  }

  abrirModal(): void {
    if (this.pokemon) {
      this.mostrarModal = true;
    }
  }

  cerrarModal(): void {
    this.mostrarModal = false;
  }
}