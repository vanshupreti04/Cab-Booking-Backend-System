package CabBooking.BackendSystem.request;

public class StartRideRequest {

    private Integer otp;

    public StartRideRequest() {
    }

    public StartRideRequest(Integer otp) {
        this.otp = otp;
    }

    public Integer getOtp() {
        return otp;
    }

    public void setOtp(Integer otp) {
        this.otp = otp;
    }
}
