package ar.com.milesight.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class MileSightDTO {
    @JsonProperty("event_type")
    @SerializedName("event_type")
    public String eventType;

    @JsonProperty("device_name")
    @SerializedName("device_name")
    public String deviceSerialNumber;
    
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss.SSS", timezone = "America/Argentina/Buenos_Aires")
    public Date time;

    @JsonProperty("license_plate")
    @SerializedName("license_plate")
    public String licensePlate;
    
    @JsonProperty("plate_confidence")
    @SerializedName("plate_confidence")
    public Double plateConfidence;

    
    @JsonProperty("license_plate_snapshot")
    @SerializedName("license_plate_snapshot")
    public String licensePlateImg;
    
    
    @JsonProperty("violation_snapshot_1")
    @SerializedName("violation_snapshot_1")
    public String violationImg1;

    @JsonProperty("violation_snapshot_2")
    @SerializedName("violation_snapshot_2")
    public String violationImg2;
    
    @JsonProperty("violation_snapshot_3")
    @SerializedName("violation_snapshot_3")
    public String violationImg3;

    @JsonProperty("violation_snapshot_4")
    @SerializedName("violation_snapshot_4")
    public String violationImg4;

    
    @JsonProperty("delay_on_red_light")
    @SerializedName("delay_on_red_light")
    public String delayOnRedLight;
    
    @JsonProperty("red_light_duration")
    @SerializedName("red_light_duration")
    public String redLightDuration;

    private String infractionCode;

    @JsonProperty("vehicle_type")
    @SerializedName("vehicle_type")
    @JsonInclude(value = Include.NON_NULL, content = Include.NON_EMPTY)
    public String vehicleType;
}
