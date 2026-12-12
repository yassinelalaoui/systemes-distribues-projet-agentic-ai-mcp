import { Routes } from '@angular/router';
import { AccountsPage } from './pages/accounts.page';
import { BotPage } from './pages/bot.page';
import { CustomersPage } from './pages/customers.page';

export const routes: Routes = [
  { path: '', pathMatch: 'full', redirectTo: 'accounts' },
  { path: 'accounts', component: AccountsPage },
  { path: 'customers', component: CustomersPage },
  { path: 'bot', component: BotPage },
  { path: '**', redirectTo: 'accounts' },
];
