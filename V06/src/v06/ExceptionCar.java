/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package v06;

/**
 * V06 - Car Showroom
 *
 * @author QUYENTTTCE200993
 */
public class ExceptionCar extends Exception {

    /**
     * Custom exception class for handling car-related errors.
     *
     * @param message The error message to be displayed when the exception is
     * thrown.
     */
    public ExceptionCar(String message) {
        super(message);
    }

}
