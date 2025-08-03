package com.example.week7_day1.Controller;

import com.example.week7_day1.API.ApiResponce;
import com.example.week7_day1.Model.User;
import com.example.week7_day1.Serviace.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {




    private final UserService userService;

    @GetMapping("/getAllUser")
    public ResponseEntity<?> getUser()
    {
        return ResponseEntity.status(200).body(userService.getAllUser());
    }
//
//
//    @GetMapping("/balance/{userId}")
//    public ResponseEntity<?> getBalance(@PathVariable String userId) {
//        Double balance = userService.getUserBalance(userId);
//
//        if (balance == null) {
//            return ResponseEntity.status(404).body(new ApiResponce("User not found"));
//        }
//
//        return ResponseEntity.ok("User balance: " + balance);
//    }
//

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user , Errors errors)
    {
        if(errors.hasErrors())
        {
            return ResponseEntity.status(400).body(new ApiResponce(errors.getFieldError().getDefaultMessage()));

        }


            userService.addUser(user);

            return ResponseEntity.status(200).body(new ApiResponce("The User is add successfully"));

}

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id , @Valid @RequestBody User user , Errors errors)
    {
        if(errors.hasErrors())
        {
            return ResponseEntity.status(400).body(new ApiResponce(errors.getFieldError().getDefaultMessage()));

        }

        boolean isUpdate = userService.updateUser(id ,user);

        if(isUpdate)
        {
            return ResponseEntity.status(200).body(new ApiResponce("The User is update successfully"));


        }
        return ResponseEntity.status(400).body(new ApiResponce("The User Not found"));


    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id)
    {
        boolean isDelete = userService.deleteUser(id);

        if(isDelete)
        {
            return ResponseEntity.status(200).body(new ApiResponce("The User is delete successfully"));


        }
        return ResponseEntity.status(400).body(new ApiResponce("The User Not found"));



    }



    // Logic

    @PutMapping("/buy/{productId}/{merchantId}/{userId}")
    public ResponseEntity<ApiResponce> buyProduct(@PathVariable Integer productId,
                                                  @PathVariable Integer merchantId,
                                                  @PathVariable Integer userId) {
        String result = userService.buyProduct(productId, merchantId, userId);
        if (result.startsWith("Purchase successful")) {
            return ResponseEntity.ok(new ApiResponce(result));
        }
        return ResponseEntity.badRequest().body(new ApiResponce(result));
    }

    @PutMapping("/return/{productId}/{userId}")
    public ResponseEntity<ApiResponce> returnProduct(@PathVariable Integer productId,
                                                     @PathVariable Integer userId) {
        String result = userService.returnProduct(productId, userId);
        if (result.startsWith("Return successful")) {
            return ResponseEntity.ok(new ApiResponce(result));
        }
        return ResponseEntity.badRequest().body(new ApiResponce(result));
    }

    @GetMapping("/check/gift/{userId}")
    public ResponseEntity<ApiResponce> checkGift(@PathVariable Integer userId) {
        return ResponseEntity.ok(new ApiResponce(userService.checkGift(userId)));
    }

    @GetMapping("/check/discount/{userId}")
    public ResponseEntity<ApiResponce> checkDiscount(@PathVariable Integer userId) {
        return ResponseEntity.ok(new ApiResponce(userService.checkFirstTimeDiscount(userId)));
    }
}
