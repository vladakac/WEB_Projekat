const HomePage = { template: '<home-page></home-page>' }
const LoginPage = { template: '<login-page></login-page>'}
const RegistrationPage = { template: '<registration-page></registration-page>'}
const Profile = {template: '<profile-view></profile-view>'}

const router = new VueRouter({
	  mode: 'hash',
	  routes: [
	    { path: '/', component: HomePage},
		{ path: '/login', component: LoginPage},
		{ path: '/registration', component: RegistrationPage},
		{ path: '/profile/:username', component: Profile}
	  ]
});

var app = new Vue({
	router,
	el: '#webDelivery'
});

