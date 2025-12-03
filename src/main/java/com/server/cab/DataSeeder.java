package com.server.cab;

import com.server.cab.model.*;
import com.server.cab.repo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataSeeder implements CommandLineRunner {
    @Autowired
    private Userrepo userRepo;
    @Autowired
    private Orgrepo orgRepo;
    @Autowired
    private Rolerepo roleRepo;
    @Autowired
    private Cabrepo cabrepo;
    @Autowired
    private Stoprepo stoprepo;
    @Autowired
    private Rolerepo rolerepo;
    @Autowired
    private Routerepo routerepo;
    @Autowired
    private Dutyrepo dutyRepo;
    @Autowired
    private Passengerrepo passengerrepo;
    @Autowired
    private Riderepo riderepo;

    @Override
    public void run(String... args) throws Exception {
        Usermodel user = new Usermodel();
        user.setFullName("Arun Eshwar");
        user.setEmail("abc@abc");
        user.setPassword("123");
        user.setPhone("9999999999");
        userRepo.save(user);
        System.out.println("++++--->>>>>>>> User inserted successfully!  "+ user.toString());

        Usermodel driver = new Usermodel();
        driver.setFullName("veeramani");
        driver.setEmail("veeramani@example.com");
        driver.setPhone("9999999989");
        driver.setPassword("123");
        userRepo.save(driver);
        System.out.println("++++--->>>>>>>> User inserted successfully!  "+ driver.toString());

        // 2️⃣ Create Org With createdBy = user
        Orgmodel org = new Orgmodel();
        org.setOrgName("Arun Cab Services");
        org.setCreatedBy(user);
        orgRepo.save(org);
        System.out.println("++++--->>>>>>>> org inserted successfully!  "+ org.toString());

        Rolemodel rolemodel = new Rolemodel();
        rolemodel.setRoleName("ADMIN");
        rolemodel.setOrg(org);
        rolemodel.setUser(user);
        roleRepo.save(rolemodel);

        System.out.println("++++--->>>>>>>> UserOrgRole inserted successfully!  "+ rolemodel.toString() );

        Rolemodel rolemodel1 = new Rolemodel();
        rolemodel1.setRoleName("DRIVER");
        rolemodel1.setOrg(org);
        rolemodel1.setUser(driver);
        roleRepo.save(rolemodel1);

        System.out.println("++++--->>>>>>>> UserOrgRole inserted successfully!  "+ rolemodel1.toString() );

        Cabmodel cabmodel = new Cabmodel();
        cabmodel.setCabNumber("KA-01-AB-1234");
        cabmodel.setCapacity(7);
        cabmodel.setModel("Toyota Innova");
        cabmodel.setOrg(org);
        cabmodel.setCreatedBy(user);
        cabrepo.save(cabmodel);
        System.out.println("++++--->>>>>>>> Cab inserted successfully!  "+ cabmodel.toString() );

        Routemodel routemodel = new Routemodel();
        routemodel.setName("Route 1");
        routemodel.setOrg(org);
        routemodel.setCreatedBy(user);
        routemodel.setEndTime("18:00");
        routemodel.setStartTime("09:00");
        routemodel.setFromLocation("Point A");
        routemodel.setToLocation("Point B");
        routerepo.save(routemodel);

        System.out.println("++++--->>>>>>>> Route inserted successfully!  "+ routemodel.toString() );


        StopModel stopModel = new StopModel();
        stopModel.setStopName("Main bus stop");
        stopModel.setLatitude(12.9716);
        stopModel.setLongitude(77.5946);
        stopModel.setOrg(org);
        stopModel.setCreatedBy(user);
        stopModel.setRoute(routemodel);
        stopModel.setSequenceNo(1);
        stoprepo.save(stopModel);

        System.out.println("++++--->>>>>>>> Stop inserted successfully!  "+ stopModel.toString() );


        StopModel stopModel1 = new StopModel();
        stopModel1.setStopName("Main bus stop");
        stopModel1.setLatitude(12.9716);
        stopModel1.setLongitude(77.5946);
        stopModel1.setOrg(org);
        stopModel1.setCreatedBy(user);
        stopModel1.setRoute(routemodel);
        stopModel1.setSequenceNo(2);
        stoprepo.save(stopModel1);

        System.out.println("++++--->>>>>>>> Stop inserted successfully!  "+ stopModel.toString() );


        DutyModel duty = new DutyModel();
        duty.setOrg(org);
        duty.setCab(cabmodel);
        duty.setRoute(routemodel);
        duty.setDriver(driver); // No driver assigned yet
        duty.setStartTime(LocalDateTime.now());
        duty.setEndTime(LocalDateTime.now().plusHours(3));
        duty.setCreatedBy(user);

        dutyRepo.save(duty);
        System.out.println("+++ Duty Added = " + duty.toString());

        Passengermodel passenger = new Passengermodel();
        passenger.setOrg(org);
        passenger.setStop(stopModel); // or stopModel1
        passenger.setFullName("John Doe");
        passenger.setPhone("8888888888");
        passenger.setEmail("john.doe@example.com");
        passenger.setCreatedAt(LocalDateTime.now());
        passengerrepo.save(passenger);
        System.out.println("++++--->>>>>>>> Passenger inserted successfully: " + passenger);

// --- Seed a ride ---
        Ridemodel ride = new Ridemodel();
        ride.setOrg(org);
        ride.setRoute(routemodel);
        ride.setCab(cabmodel);
        ride.setDriver(driver); // using the user created above as driver
        ride.setRideDate(java.time.LocalDate.now());
        ride.setStartTime("09:00");
        ride.setEndTime("12:00");
        ride.setStatus("STARTED");
        ride.setCreatedAt(LocalDateTime.now());
        riderepo.save(ride);
        System.out.println("++++--->>>>>>>> Ride inserted successfully: " + ride);



    }
}
