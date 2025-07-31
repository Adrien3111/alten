import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router'; 

@Component({
  selector: 'app-contact',
  templateUrl: './contact.component.html',
  styleUrls: ['./contact.component.scss'],
  standalone: true,
  imports: [FormsModule, RouterModule]
})
export class ContactComponent {
  email = '';
  message = '';
  sent = false;
  messageError = '';
  mailError = '';

  onSubmit(form: any) {
    this.mailError = '';
    this.messageError = '';
    this.sent = false;
    if (!this.email) {
      this.mailError = 'L\'email est obligatoire.';
      return;
    }
    const emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!this.email || !emailRegex.test(this.email)) {
      this.mailError = 'Veuillez entrer un email valide.';
      return;
    }
    if (!this.message) {
      this.messageError = 'Le message est obligatoire.';
      return;
    }
    if (this.message.length > 300) {
      this.messageError = 'Le message doit faire moins de 300 caractères.';
      return;
    }
    this.sent = true;
    form.resetForm();
    this.message = '';
    this.email = '';
    setTimeout(() => this.sent = false, 3000);
  }
}