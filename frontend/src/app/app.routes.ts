import { Routes } from '@angular/router';
import { BeneficiosComponent } from './pages/beneficios/beneficios.component';

export const routes: Routes = [
  { path: '', component: BeneficiosComponent },
  { path: '**', redirectTo: '' }
];
