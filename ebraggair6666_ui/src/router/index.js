import Vue from "vue";
import VueRouter from "vue-router";
import DefaultLayout from "@/layouts/DefaultLayout.vue";
import MyDashboard from  '@/pages/MyDashboard.vue';
import Propertys from  '@/pages/Propertys.vue';
import PropertyDetail from  '@/pages/PropertyDetail.vue';
import Users from  '@/pages/Users.vue';
import UserDetail from  '@/pages/UserDetail.vue';
import Bookings from  '@/pages/Bookings.vue';
import BookingDetail from  '@/pages/BookingDetail.vue';
import Reviews from  '@/pages/Reviews.vue';
import ReviewDetail from  '@/pages/ReviewDetail.vue';
import Payments from  '@/pages/Payments.vue';
import PaymentDetail from  '@/pages/PaymentDetail.vue';
import Messages from  '@/pages/Messages.vue';
import MessageDetail from  '@/pages/MessageDetail.vue';
import Amenitys from  '@/pages/Amenitys.vue';
import AmenityDetail from  '@/pages/AmenityDetail.vue';
import HostResponses from  '@/pages/HostResponses.vue';
import HostResponseDetail from  '@/pages/HostResponseDetail.vue';
import Citys from  '@/pages/Citys.vue';
import CityDetail from  '@/pages/CityDetail.vue';
import Countrys from  '@/pages/Countrys.vue';
import CountryDetail from  '@/pages/CountryDetail.vue';
import Notifications from  '@/pages/Notifications.vue';
import NotificationDetail from  '@/pages/NotificationDetail.vue';
import Photos from  '@/pages/Photos.vue';
import PhotoDetail from  '@/pages/PhotoDetail.vue';
import Calendars from  '@/pages/Calendars.vue';
import CalendarDetail from  '@/pages/CalendarDetail.vue';
import Discounts from  '@/pages/Discounts.vue';
import DiscountDetail from  '@/pages/DiscountDetail.vue';
import Complaints from  '@/pages/Complaints.vue';
import ComplaintDetail from  '@/pages/ComplaintDetail.vue';
import Experiences from  '@/pages/Experiences.vue';
import ExperienceDetail from  '@/pages/ExperienceDetail.vue';
import Wishlists from  '@/pages/Wishlists.vue';
import WishlistDetail from  '@/pages/WishlistDetail.vue';
import Trips from  '@/pages/Trips.vue';
import TripDetail from  '@/pages/TripDetail.vue';
import Reports from  '@/pages/Reports.vue';
import ReportDetail from  '@/pages/ReportDetail.vue';
import Transactions from  '@/pages/Transactions.vue';
import TransactionDetail from  '@/pages/TransactionDetail.vue';

Vue.use(VueRouter);

const routes = [
  {
    path: "/",
    name: "home",
    component: () => import("../views/HomeView.vue"),
			redirect: '/propertys',
																				  },
  
  {
    path: '/mydashboard',
    name: 'MyDashboard',
    layout: DefaultLayout,
    component: MyDashboard,
    meta: { hideHeader: false },
  },
 

	{
		path: '/propertys',
		name: 'Propertys',
		layout: DefaultLayout,
		component: Propertys,
	},
	{
	    path: '/property/:propertyId', 
	    name: 'PropertyDetail',
		layout: DefaultLayout,
	    component: PropertyDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/users',
		name: 'Users',
		layout: DefaultLayout,
		component: Users,
	},
	{
	    path: '/user/:userId', 
	    name: 'UserDetail',
		layout: DefaultLayout,
	    component: UserDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/bookings',
		name: 'Bookings',
		layout: DefaultLayout,
		component: Bookings,
	},
	{
	    path: '/booking/:bookingId', 
	    name: 'BookingDetail',
		layout: DefaultLayout,
	    component: BookingDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/reviews',
		name: 'Reviews',
		layout: DefaultLayout,
		component: Reviews,
	},
	{
	    path: '/review/:reviewId', 
	    name: 'ReviewDetail',
		layout: DefaultLayout,
	    component: ReviewDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/payments',
		name: 'Payments',
		layout: DefaultLayout,
		component: Payments,
	},
	{
	    path: '/payment/:paymentId', 
	    name: 'PaymentDetail',
		layout: DefaultLayout,
	    component: PaymentDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/messages',
		name: 'Messages',
		layout: DefaultLayout,
		component: Messages,
	},
	{
	    path: '/message/:messageId', 
	    name: 'MessageDetail',
		layout: DefaultLayout,
	    component: MessageDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/amenitys',
		name: 'Amenitys',
		layout: DefaultLayout,
		component: Amenitys,
	},
	{
	    path: '/amenity/:amenityId', 
	    name: 'AmenityDetail',
		layout: DefaultLayout,
	    component: AmenityDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/hostResponses',
		name: 'HostResponses',
		layout: DefaultLayout,
		component: HostResponses,
	},
	{
	    path: '/hostResponse/:hostResponseId', 
	    name: 'HostResponseDetail',
		layout: DefaultLayout,
	    component: HostResponseDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/citys',
		name: 'Citys',
		layout: DefaultLayout,
		component: Citys,
	},
	{
	    path: '/city/:cityId', 
	    name: 'CityDetail',
		layout: DefaultLayout,
	    component: CityDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/countrys',
		name: 'Countrys',
		layout: DefaultLayout,
		component: Countrys,
	},
	{
	    path: '/country/:countryId', 
	    name: 'CountryDetail',
		layout: DefaultLayout,
	    component: CountryDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/notifications',
		name: 'Notifications',
		layout: DefaultLayout,
		component: Notifications,
	},
	{
	    path: '/notification/:notificationId', 
	    name: 'NotificationDetail',
		layout: DefaultLayout,
	    component: NotificationDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/photos',
		name: 'Photos',
		layout: DefaultLayout,
		component: Photos,
	},
	{
	    path: '/photo/:photoId', 
	    name: 'PhotoDetail',
		layout: DefaultLayout,
	    component: PhotoDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/calendars',
		name: 'Calendars',
		layout: DefaultLayout,
		component: Calendars,
	},
	{
	    path: '/calendar/:calendarId', 
	    name: 'CalendarDetail',
		layout: DefaultLayout,
	    component: CalendarDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/discounts',
		name: 'Discounts',
		layout: DefaultLayout,
		component: Discounts,
	},
	{
	    path: '/discount/:discountId', 
	    name: 'DiscountDetail',
		layout: DefaultLayout,
	    component: DiscountDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/complaints',
		name: 'Complaints',
		layout: DefaultLayout,
		component: Complaints,
	},
	{
	    path: '/complaint/:complaintId', 
	    name: 'ComplaintDetail',
		layout: DefaultLayout,
	    component: ComplaintDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/experiences',
		name: 'Experiences',
		layout: DefaultLayout,
		component: Experiences,
	},
	{
	    path: '/experience/:experienceId', 
	    name: 'ExperienceDetail',
		layout: DefaultLayout,
	    component: ExperienceDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/wishlists',
		name: 'Wishlists',
		layout: DefaultLayout,
		component: Wishlists,
	},
	{
	    path: '/wishlist/:wishlistId', 
	    name: 'WishlistDetail',
		layout: DefaultLayout,
	    component: WishlistDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/trips',
		name: 'Trips',
		layout: DefaultLayout,
		component: Trips,
	},
	{
	    path: '/trip/:tripId', 
	    name: 'TripDetail',
		layout: DefaultLayout,
	    component: TripDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/reports',
		name: 'Reports',
		layout: DefaultLayout,
		component: Reports,
	},
	{
	    path: '/report/:reportId', 
	    name: 'ReportDetail',
		layout: DefaultLayout,
	    component: ReportDetail,
	    props: true // Pass route params as props to the component
  	},
	{
		path: '/transactions',
		name: 'Transactions',
		layout: DefaultLayout,
		component: Transactions,
	},
	{
	    path: '/transaction/:transactionId', 
	    name: 'TransactionDetail',
		layout: DefaultLayout,
	    component: TransactionDetail,
	    props: true // Pass route params as props to the component
  	},
];

const router = new VueRouter({
  mode: "hash",
  base: process.env.BASE_URL,
  routes,
});

export default router;
