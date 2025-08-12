import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, FormsModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('CrudVeterinaria');

  constructor(private router:Router){}

  listarCliente(){
    this.router.navigate(['listarCliente']);
  }

  listarVeterinaria(){
    this.router.navigate(['listarVeterinaria']);
  }

  listarResponsable(){
    this.router.navigate(['listarResponsable']);
  }

  listarMascota(){
    this.router.navigate(['listarMascota']);
  }

}
