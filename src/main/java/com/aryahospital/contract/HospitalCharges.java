/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aryahospital.contract;
import com.aryahospital.exception.InvalidTreatmentException;
/**
 *
 * @author acer
 */
public interface HospitalCharges {
    
    double TEST_CHARGE =  450.0;
    double REGISTRATION_FEE =  100.0;
    int MAX_DAYS = 60;
    int MAX_TESTS = 20;
    double INSURANCE_COVER = 0.7;
    
    double calculateBill() throws InvalidTreatmentException;
}
