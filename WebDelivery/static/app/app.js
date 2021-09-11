const HomePage = { template: '<home-page></home-page>' }
const LoginPage = { template: '<login-page></login-page>'}
const RegistrationPage = { template: '<registration-page></registration-page>'}
const Profile = {template: '<profile-view></profile-view>'}
const UsersView = {template: '<users-view></users-view>'}
const RestaurantsPage = {template: '<restaurants-page></restaurants-page>'}
const RestaurantAddPage = {template: '<add-restaurant></add-restaurant>'}
const RestaurantEditPage = {template: '<edit-restaurant></edit-restaurant>'}
const RestaurantInfoPage = {template: '<restaurant-info></restaurant-info>'}
const ordersCustomers = {template: '<orders-customers></orders-customers>'}
const OrdersManagers = {template: '<orders-managers></orders-managers>'}
const ArticleEditPage = {template: '<edit-article></edit-article>'}
const CommentPage = {template: '<comment></comment>'}



const router = new VueRouter({
	  mode: 'hash',
	  routes: [
	    { path: '/', component: HomePage},
		{ path: '/login', component: LoginPage},
		{ path: '/registration', component: RegistrationPage},
		{ path: '/profile/:username', component: Profile},
		{ path: '/viewUsers', component: UsersView},
		{ path: '/restaurants', component: RestaurantsPage},
		{ path: '/restaurants/addForm', component: RestaurantAddPage},
		{ path: '/edit_restaurant', component: RestaurantEditPage},
		{ path: '/restaurant_info', component: RestaurantInfoPage},
		{ path: '/ordersCustomers', component: ordersCustomers},
		{ path: '/edit_article', component: ArticleEditPage},
		{ path: '/comment', component: CommentPage},
		{ path: '/ordersManagers', component: OrdersManagers}
	  ]
});

var app = new Vue({
	router,
	el: '#webDelivery'
});

