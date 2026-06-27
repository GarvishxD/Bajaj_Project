package com.example.BajajProject.service;

import com.example.BajajProject.dto.RequestDTO;
import com.example.BajajProject.dto.ResponseDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BFHLServiceImpl implements BFHLService {

    @Override
    public ResponseDTO process(RequestDTO request) {

        List<String> evenNumbers = new ArrayList<>();
        List<String> oddNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        long sum = 0;

        StringBuilder allLetters = new StringBuilder();

        for (String item : request.getData()) {

            if (item.matches("\\d+")) {

                long num = Long.parseLong(item);

                sum += num;

                if (num % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }

            }

            else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                allLetters.append(item);

            }

            else {

                specialCharacters.add(item);

            }
        }

        String concatString = buildConcatString(allLetters.toString());

        ResponseDTO response = new ResponseDTO();

        response.setIs_success(true);

        // Replace with your own details
        response.setUser_id("garvish_dhamija_2310990257");
        response.setEmail("garvishdhamija7@gmail.com");
        response.setRoll_number("2310990257");

        response.setEven_numbers(evenNumbers);
        response.setOdd_numbers(oddNumbers);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(specialCharacters);

        response.setSum(String.valueOf(sum));

        response.setConcat_string(concatString);

        return response;
    }

    private String buildConcatString(String str) {

        StringBuilder reverse = new StringBuilder(str).reverse();

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < reverse.length(); i++) {

            char ch = reverse.charAt(i);

            if (i % 2 == 0) {
                ans.append(Character.toUpperCase(ch));
            } else {
                ans.append(Character.toLowerCase(ch));
            }
        }

        return ans.toString();
    }
}