import { Component } from '@angular/core';
import { Auth } from '../auth';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { GoogleLoginProvider, GoogleSigninButtonModule } from "@abacritt/angularx-social-login";
import { SocialAuthService, SocialLoginModule } from '@abacritt/angularx-social-login';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [FormsModule, GoogleSigninButtonModule,SocialLoginModule],
  templateUrl: './login.html',
  styleUrls: ['./login.css'],
})
export class Login {
  email:string="";
  password:string="";
  constructor(
    private authService: SocialAuthService,
    private router: Router,
    private auth: Auth
  ) {}

  googleLogin(){
    this.authService.signIn(GoogleLoginProvider.PROVIDER_ID)
    .then((user)=>{
        console.log(user);
        this.router.navigate(['/products']);
    });
  }
  login(){
    const user={email:this.email, password:this.password};
    this.router.navigate(['/products']);
  }
}


