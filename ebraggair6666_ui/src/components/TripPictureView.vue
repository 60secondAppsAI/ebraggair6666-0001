<template> 


    <div>
        <div class="row card-container">
            <div class="col trip-card" v-for="trip in trips" :key="trip.tripId">
                <div class="trip-info">
                
                         <div class="trip-image">
                            <img :src="require('@/assets/a01.png')" alt="Trip image" class="trip-img" />
                        </div>

        		<div class="trip-name"><a :href="'#trip/' +  trip.tripId"  target="_blank" class="trip-link">{{ trip.destination }}</a></div>
		  	        		<div class="trip-detail">{{ trip.tripStartDate }}</div>
	        		<div class="trip-detail">{{ trip.tripEndDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        trips: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.trip-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.trip-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.trip-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.trip-info {
    margin-top: 0px;
}

.trip-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.trip-details p {
    margin-top: 0px;
    text-align: left;
}

.trip-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.trip-image {
	height: 200px;

}

.trip-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
