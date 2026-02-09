package org.example.bookmyshow1.models;

import com.fasterxml.jackson.databind.ser.Serializers;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class Theatre extends BaseModel {
    private String city;
    private String name;
    private List<Screen> screens;
}
