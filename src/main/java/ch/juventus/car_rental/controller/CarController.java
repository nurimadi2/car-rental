package ch.juventus.car_rental.controller;

import ch.juventus.car_rental.model.Car;
import ch.juventus.car_rental.model.Engine;
import ch.juventus.car_rental.model.Gear;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping ("/api/car")
public class CarController {

    @GetMapping
    public ResponseEntity<List<Car>> getAllCars() {
        List<Car> cars =  List.of(
                new Car(1, 100, "mercedes", "c200", Gear.MANUAL, 200, Engine.GASOLINE, 2000, 5)
        );
        System.out.println(cars);
        return ResponseEntity.ok(cars);
    }

@PostMapping
    public ResponseEntity<?> createCar(@RequestBody Car car) {
        try {
            // todo: persist car
            return  ResponseEntity.status(HttpStatus.CREATED).body(car);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
}

}
