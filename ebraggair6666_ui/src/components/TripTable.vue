
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Trips</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalTrips = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalTrips">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Trip</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="TripId" type="text" placeholder="Enter TripId" v-model="tripToAdd.tripId"></base-input>
  <base-input label="Destination" type="text" placeholder="Enter Destination" v-model="tripToAdd.destination"></base-input>
  <base-input label="TripStartDate" type="text" placeholder="Enter TripStartDate" v-model="tripToAdd.tripStartDate"></base-input>
  <base-input label="TripEndDate" type="text" placeholder="Enter TripEndDate" v-model="tripToAdd.tripEndDate"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Trips</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="trips" :row-key="record => record.TripId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="tripId" slot-scope="dataIndex">
	              	<router-link  :to="`/trip/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <TripPictureView :trips="trips" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import TripService from "../services/TripService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import TripPictureView from './TripPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const tripsColumns = [
  "tripId",
  "tripId"
]

export default {
  props: {
    trips: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    TripPictureView
  },

  data() {
    return {
      modalTrips: false,
        isTableView: false,

      columns: [
        {
          title: 'Trip Id',
		dataIndex: 'tripId',
          visible: true,
          scopedSlots: { customRender: 'tripId' },
          sorter: true
          //sorter: (a, b) => a.tripId - b.tripId,
          //sorter: (a, b) => a.tripId.localeCompare(b.tripId),
        },
        {
          title: 'Destination',
		dataIndex: 'destination',
          visible: true,
          scopedSlots: { customRender: 'destination' },
          sorter: true
          //sorter: (a, b) => a.destination - b.destination,
          //sorter: (a, b) => a.destination.localeCompare(b.destination),
        },
        {
          title: 'Trip Start Date',
		dataIndex: 'tripStartDate',
          visible: true,
          scopedSlots: { customRender: 'tripStartDate' },
          sorter: true
          //sorter: (a, b) => a.tripStartDate - b.tripStartDate,
          //sorter: (a, b) => a.tripStartDate.localeCompare(b.tripStartDate),
        },
        {
          title: 'Trip End Date',
		dataIndex: 'tripEndDate',
          visible: true,
          scopedSlots: { customRender: 'tripEndDate' },
          sorter: true
          //sorter: (a, b) => a.tripEndDate - b.tripEndDate,
          //sorter: (a, b) => a.tripEndDate.localeCompare(b.tripEndDate),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} trips`,
			},

			trips: [],
			tripToAdd: {},

			tripsTable: {
				columns: [...tripsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'tripId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForTripsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderTripsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let tripsTableData = [];
			for (let i = 0; i < this.trips.length; i++) {
				tripsTableData.push({
					id: i,
					tripId: this.trips[i].tripId,
					tripId: this.trips[i].tripId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-trips', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToPropertyDetail(id) {
	      this.$router.push({ name: 'PropertyDetail', params: { propertyId: id.toString() }})
	    },
	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToBookingDetail(id) {
	      this.$router.push({ name: 'BookingDetail', params: { bookingId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToAmenityDetail(id) {
	      this.$router.push({ name: 'AmenityDetail', params: { amenityId: id.toString() }})
	    },
	    routingToHostResponseDetail(id) {
	      this.$router.push({ name: 'HostResponseDetail', params: { hostResponseId: id.toString() }})
	    },
	    routingToCityDetail(id) {
	      this.$router.push({ name: 'CityDetail', params: { cityId: id.toString() }})
	    },
	    routingToCountryDetail(id) {
	      this.$router.push({ name: 'CountryDetail', params: { countryId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToPhotoDetail(id) {
	      this.$router.push({ name: 'PhotoDetail', params: { photoId: id.toString() }})
	    },
	    routingToCalendarDetail(id) {
	      this.$router.push({ name: 'CalendarDetail', params: { calendarId: id.toString() }})
	    },
	    routingToDiscountDetail(id) {
	      this.$router.push({ name: 'DiscountDetail', params: { discountId: id.toString() }})
	    },
	    routingToComplaintDetail(id) {
	      this.$router.push({ name: 'ComplaintDetail', params: { complaintId: id.toString() }})
	    },
	    routingToExperienceDetail(id) {
	      this.$router.push({ name: 'ExperienceDetail', params: { experienceId: id.toString() }})
	    },
	    routingToWishlistDetail(id) {
	      this.$router.push({ name: 'WishlistDetail', params: { wishlistId: id.toString() }})
	    },
	    routingToTripDetail(id) {
	      this.$router.push({ name: 'TripDetail', params: { tripId: id.toString() }})
	    },
	    routingToReportDetail(id) {
	      this.$router.push({ name: 'ReportDetail', params: { reportId: id.toString() }})
	    },
	    routingToTransactionDetail(id) {
	      this.$router.push({ name: 'TransactionDetail', params: { transactionId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalTrips = false;
	
	      const currentDate = new Date().getTime();
	      this.tripToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.tripToAdd);
	      console.log(jsonData);
	      
	      const res = await TripService.addTrip(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderTripsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.trip-link {
	color: #11ba81;
}

</style>
