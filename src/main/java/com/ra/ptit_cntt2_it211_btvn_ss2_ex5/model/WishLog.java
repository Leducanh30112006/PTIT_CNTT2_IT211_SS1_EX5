package com.ra.ptit_cntt2_it211_btvn_ss2_ex5.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class WishLog {
    @Id
    private Long id;
    private String type;
    private String detail;
    private String status;
    private String note;
    private String timestamp;

    public WishLog(String postJob, String job, String rejected, String viPhạmĐạoĐức) {
    }
}