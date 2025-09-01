<template> 


    <div>
        <div class="row card-container">
            <div class="col experience-card" v-for="experience in experiences" :key="experience.experienceId">
                <div class="experience-info">
                
                         <div class="experience-image">
                            <img :src="require('@/assets/a01.png')" alt="Experience image" class="experience-img" />
                        </div>

        		<div class="experience-name"><a :href="'#experience/' +  experience.experienceId"  target="_blank" class="experience-link">{{ experience.name }}</a></div>
		  	        		<div class="experience-detail">{{ experience.description }}</div>
	        		<div class="experience-detail">{{ experience.location }}</div>
	        		<div class="experience-detail">{{ experience.pricePerPerson }}</div>
	  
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
        experiences: Array,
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

.experience-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.experience-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.experience-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.experience-info {
    margin-top: 0px;
}

.experience-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.experience-details p {
    margin-top: 0px;
    text-align: left;
}

.experience-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.experience-image {
	height: 200px;

}

.experience-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
