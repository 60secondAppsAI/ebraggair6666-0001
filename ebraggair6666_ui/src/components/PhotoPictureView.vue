<template> 


    <div>
        <div class="row card-container">
            <div class="col photo-card" v-for="photo in photos" :key="photo.photoId">
                <div class="photo-info">
                
                         <div class="photo-image">
                            <img :src="require('@/assets/a01.png')" alt="Photo image" class="photo-img" />
                        </div>

        		<div class="photo-name"><a :href="'#photo/' +  photo.photoId"  target="_blank" class="photo-link">{{ photo.url }}</a></div>
		  	        		<div class="photo-detail">{{ photo.description }}</div>
	  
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
        photos: Array,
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

.photo-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.photo-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.photo-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.photo-info {
    margin-top: 0px;
}

.photo-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.photo-details p {
    margin-top: 0px;
    text-align: left;
}

.photo-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.photo-image {
	height: 200px;

}

.photo-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
