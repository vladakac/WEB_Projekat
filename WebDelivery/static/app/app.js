const HomePage = { template: '<home-page></home-page>' }
const LoginPage = { template: '<login-page></login-page>'}
const RegistrationPage = { template: '<registration-page></registration-page>'}
const RestaurantsPage = {template: '<restaurants-page></restaurants-page>'}
const RestaurantAddPage = {template: '<add-restaurant></add-restaurant>'}
const RestaurantEditPage = {template: '<restaurant-edit></restaurant-edit>'}

const router = new VueRouter({
	  mode: 'hash',
	  routes: [
	    { path: '/', component: HomePage},
		{ path: '/login', component: LoginPage},
		{ path: '/registration', component: RegistrationPage},
		{ path: '/restaurants', component: RestaurantsPage},
		{ path: '/restaurants/:id', component: RestaurantAddPage},
		{ path: '/restaurants/about', component: RestaurantEditPage}
	  ]
});

var app = new Vue({
	router,
	el: '#webDelivery'
});

