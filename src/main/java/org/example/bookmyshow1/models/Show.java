package org.example.bookmyshow1.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Setter
@Getter
@Entity(name = "shows")
public class Show extends BaseModel { //show is movie + time + screen
    @ManyToOne
    private Movie movie;
    @ManyToOne
    private Screen screen;
    private Date startDate;
    private Date endDate;
    @Enumerated(EnumType.ORDINAL)
    @ElementCollection
    private List<Feature> features;
}
