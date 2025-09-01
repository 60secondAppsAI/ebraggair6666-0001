<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <trip-table
            v-if="trips && trips.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:trips="trips"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-trips="getAllTrips"
             >

            </trip-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import TripTable from "@/components/TripTable";
import TripService from "../services/TripService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    TripTable,
  },
  data() {
    return {
      trips: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllTrips(sortBy='tripId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await TripService.getAllTrips(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.trips.length) {
					this.trips = response.data.trips;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching trips:", error);
        }
        
      } catch (error) {
        console.error("Error fetching trip details:", error);
      }
    },
  },
  mounted() {
    this.getAllTrips();
  },
  created() {
    this.$root.$on('searchQueryForTripsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllTrips();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllTrips('tripId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
