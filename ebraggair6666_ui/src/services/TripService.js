import http from "../http-common"; 

class TripService {
  getAllTrips(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/trip/trips`, searchDTO);
  }
 

  get(tripId) {
    return this.getRequest(`/trip/${tripId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/trip?field=${matchData}`, null);
  }

  addTrip(data) {
    return http.post("/trip/addTrip", data);
  }

  update(data) {
  	return http.post("/trip/updateTrip", data);
  }
  
  uploadImage(data,tripId) {
  	return http.postForm("/trip/uploadImage/"+tripId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new TripService();
