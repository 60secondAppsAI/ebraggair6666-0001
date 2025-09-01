
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Propertys</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalPropertys = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalPropertys">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Property</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="PropertyId" type="text" placeholder="Enter PropertyId" v-model="propertyToAdd.propertyId"></base-input>
  <base-input label="Name" type="text" placeholder="Enter Name" v-model="propertyToAdd.name"></base-input>
  <base-input label="Description" type="text" placeholder="Enter Description" v-model="propertyToAdd.description"></base-input>
  <base-input label="Location" type="text" placeholder="Enter Location" v-model="propertyToAdd.location"></base-input>
  <base-input label="PricePerNight" type="text" placeholder="Enter PricePerNight" v-model="propertyToAdd.pricePerNight"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Propertys</span>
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
            <a-table :columns="columnsBound" :data-source="propertys" :row-key="record => record.PropertyId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="propertyId" slot-scope="dataIndex">
	              	<router-link  :to="`/property/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <PropertyPictureView :propertys="propertys" />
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
import PropertyService from "../services/PropertyService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import PropertyPictureView from './PropertyPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const propertysColumns = [
  "propertyId",
  "propertyId"
]

export default {
  props: {
    propertys: {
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
    PropertyPictureView
  },

  data() {
    return {
      modalPropertys: false,
        isTableView: false,

      columns: [
        {
          title: 'Property Id',
		dataIndex: 'propertyId',
          visible: true,
          scopedSlots: { customRender: 'propertyId' },
          sorter: true
          //sorter: (a, b) => a.propertyId - b.propertyId,
          //sorter: (a, b) => a.propertyId.localeCompare(b.propertyId),
        },
        {
          title: 'Name',
		dataIndex: 'name',
          visible: true,
          scopedSlots: { customRender: 'name' },
          sorter: true
          //sorter: (a, b) => a.name - b.name,
          //sorter: (a, b) => a.name.localeCompare(b.name),
        },
        {
          title: 'Description',
		dataIndex: 'description',
          visible: true,
          scopedSlots: { customRender: 'description' },
          sorter: true
          //sorter: (a, b) => a.description - b.description,
          //sorter: (a, b) => a.description.localeCompare(b.description),
        },
        {
          title: 'Location',
		dataIndex: 'location',
          visible: true,
          scopedSlots: { customRender: 'location' },
          sorter: true
          //sorter: (a, b) => a.location - b.location,
          //sorter: (a, b) => a.location.localeCompare(b.location),
        },
        {
          title: 'Price Per Night',
		dataIndex: 'pricePerNight',
          visible: true,
          scopedSlots: { customRender: 'pricePerNight' },
          sorter: true
          //sorter: (a, b) => a.pricePerNight - b.pricePerNight,
          //sorter: (a, b) => a.pricePerNight.localeCompare(b.pricePerNight),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} propertys`,
			},

			propertys: [],
			propertyToAdd: {},

			propertysTable: {
				columns: [...propertysColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'propertyId',           // Column to sort by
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
			this.$root.$emit('searchQueryForPropertysChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderPropertysTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let propertysTableData = [];
			for (let i = 0; i < this.propertys.length; i++) {
				propertysTableData.push({
					id: i,
					propertyId: this.propertys[i].propertyId,
					propertyId: this.propertys[i].propertyId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-propertys', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalPropertys = false;
	
	      const currentDate = new Date().getTime();
	      this.propertyToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.propertyToAdd);
	      console.log(jsonData);
	      
	      const res = await PropertyService.addProperty(jsonData);
	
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
	    this.renderPropertysTable();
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

.property-link {
	color: #11ba81;
}

</style>
