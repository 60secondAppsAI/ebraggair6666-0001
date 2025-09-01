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
            <photo-table
            v-if="photos && photos.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:photos="photos"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-photos="getAllPhotos"
             >

            </photo-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import PhotoTable from "@/components/PhotoTable";
import PhotoService from "../services/PhotoService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    PhotoTable,
  },
  data() {
    return {
      photos: [],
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
    async getAllPhotos(sortBy='photoId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await PhotoService.getAllPhotos(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.photos.length) {
					this.photos = response.data.photos;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching photos:", error);
        }
        
      } catch (error) {
        console.error("Error fetching photo details:", error);
      }
    },
  },
  mounted() {
    this.getAllPhotos();
  },
  created() {
    this.$root.$on('searchQueryForPhotosChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllPhotos();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllPhotos('photoId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
