package com.student.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name="sce_vehicle_registration", schema="sce_fleet_mgmt")
public class VehicleRegistrationEntity {
	
	@Id
	@Column(name="vehicle_reg_id")
	private int vehicleRegId;
	
	@Column(name="vehicle_rc_no")
	private String vehicleRcNo;
	
	@Column(name="seating_capacity")
	private int seatingCapacity;
	
	@Column(name="standing_capacity")
	private int standingCapacity;
	
	@Column(name="model_year")
	private String modelYear;
	
	@Column(name="no_of_tyres")
	private int noOfTyres;
	
	@Column(name="engine_no")
	private String engineNo;
	
	@Column(name="chassis_no")
	private String chassisNo;
	
	@Column(name="maintained_by_id")
	private int maintainedById;
	
	@Column(name="purchased_by_id")
	private int purchasedById;
	
	private int warranty;
	
	@Column(name="salvage_amount")
	private int salvageAmount;
	
	@Column(name="specifications")
	private String specifications;
	
	@Column(name="po_no")
	private String poNo;
	
	@Column(name="registration_date")
	private Date registrationDate;
	
	@Column(name="purchase_date")
	private Date purchaseDate;
	
	@Column(name="scapped_date")
	private Date scappedDate;
	
	@Column(name="total_km")
	private String totalKm;
	
	@Column(name="makers_class")
	private String makersClass;
	
	@Column(name="purchase_cost")
	private int purchaseCost;
	
	private String remarks;
	
	@Column(name="is_active")
	private int isActive;
	
	@ManyToOne
	@JoinColumn(name="colour_id", referencedColumnName="vehicle_colour_id")
	private VehicleColourEntity vehicleColour;
	
	@ManyToOne
	@JoinColumn(name="make_id")
	private MakeEntity makeEntity;
	
	@ManyToOne
	@JoinColumn(name="purpose_id")
	private VehiclePurposeEntity vehiclePurpose;
	
	@ManyToOne
	@JoinColumn(name="status_id")
	private TransportStatusEntity transportStatus;
	
	@ManyToOne
	@JoinColumn(name="tyre_size_id")
	private TyreSizeEntity tyreSize;
	
	@OneToOne
	@JoinColumn(name="user_by_id", referencedColumnName="cmps_id")
	private CampusEntity campus;
	
	@ManyToOne
	@JoinColumn(name="vehicle_type_id")
	private VehicleTypeEntity vehicleType;
	
	
	
}
