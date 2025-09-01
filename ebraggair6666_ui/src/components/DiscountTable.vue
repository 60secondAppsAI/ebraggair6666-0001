
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Discounts</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalDiscounts = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalDiscounts">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add Discount</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="DiscountId" type="text" placeholder="Enter DiscountId" v-model="discountToAdd.discountId"></base-input>
  <base-input label="Percentage" type="text" placeholder="Enter Percentage" v-model="discountToAdd.percentage"></base-input>
  <base-input label="ValidFrom" type="text" placeholder="Enter ValidFrom" v-model="discountToAdd.validFrom"></base-input>
  <base-input label="ValidUntil" type="text" placeholder="Enter ValidUntil" v-model="discountToAdd.validUntil"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">Discounts</span>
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
            <a-table :columns="columnsBound" :data-source="discounts" :row-key="record => record.DiscountId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="discountId" slot-scope="dataIndex">
	              	<router-link  :to="`/discount/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <DiscountPictureView :discounts="discounts" />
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
import DiscountService from "../services/DiscountService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import DiscountPictureView from './DiscountPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const discountsColumns = [
  "discountId",
  "discountId"
]

export default {
  props: {
    discounts: {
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
    DiscountPictureView
  },

  data() {
    return {
      modalDiscounts: false,
        isTableView: false,

      columns: [
        {
          title: 'Discount Id',
		dataIndex: 'discountId',
          visible: true,
          scopedSlots: { customRender: 'discountId' },
          sorter: true
          //sorter: (a, b) => a.discountId - b.discountId,
          //sorter: (a, b) => a.discountId.localeCompare(b.discountId),
        },
        {
          title: 'Percentage',
		dataIndex: 'percentage',
          visible: true,
          scopedSlots: { customRender: 'percentage' },
          sorter: true
          //sorter: (a, b) => a.percentage - b.percentage,
          //sorter: (a, b) => a.percentage.localeCompare(b.percentage),
        },
        {
          title: 'Valid From',
		dataIndex: 'validFrom',
          visible: true,
          scopedSlots: { customRender: 'validFrom' },
          sorter: true
          //sorter: (a, b) => a.validFrom - b.validFrom,
          //sorter: (a, b) => a.validFrom.localeCompare(b.validFrom),
        },
        {
          title: 'Valid Until',
		dataIndex: 'validUntil',
          visible: true,
          scopedSlots: { customRender: 'validUntil' },
          sorter: true
          //sorter: (a, b) => a.validUntil - b.validUntil,
          //sorter: (a, b) => a.validUntil.localeCompare(b.validUntil),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} discounts`,
			},

			discounts: [],
			discountToAdd: {},

			discountsTable: {
				columns: [...discountsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'discountId',           // Column to sort by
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
			this.$root.$emit('searchQueryForDiscountsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderDiscountsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let discountsTableData = [];
			for (let i = 0; i < this.discounts.length; i++) {
				discountsTableData.push({
					id: i,
					discountId: this.discounts[i].discountId,
					discountId: this.discounts[i].discountId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-discounts', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalDiscounts = false;
	
	      const currentDate = new Date().getTime();
	      this.discountToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.discountToAdd);
	      console.log(jsonData);
	      
	      const res = await DiscountService.addDiscount(jsonData);
	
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
	    this.renderDiscountsTable();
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

.discount-link {
	color: #11ba81;
}

</style>
