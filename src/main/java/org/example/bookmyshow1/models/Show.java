package org.example.bookmyshow1.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Setter
@Getter
public class Show extends BaseModel {
    private Movie movie;
    private Screen screen;
    private Date startDate;
    private Date endDate;
    private List<Feature> features;
}
