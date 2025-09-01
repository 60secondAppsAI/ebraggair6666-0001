<template> 


    <div>
        <div class="row card-container">
            <div class="col hostResponse-card" v-for="hostResponse in hostResponses" :key="hostResponse.hostResponseId">
                <div class="hostResponse-info">
                
                         <div class="hostResponse-image">
                            <img :src="require('@/assets/a01.png')" alt="HostResponse image" class="hostResponse-img" />
                        </div>

        		<div class="hostResponse-name"><a :href="'#hostResponse/' +  hostResponse.hostResponseId"  target="_blank" class="hostResponse-link">{{ hostResponse.message }}</a></div>
		  	        		<div class="hostResponse-detail">{{ hostResponse.responseDate }}</div>
	  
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
        hostResponses: Array,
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

.hostResponse-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.hostResponse-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.hostResponse-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.hostResponse-info {
    margin-top: 0px;
}

.hostResponse-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.hostResponse-details p {
    margin-top: 0px;
    text-align: left;
}

.hostResponse-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.hostResponse-image {
	height: 200px;

}

.hostResponse-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
