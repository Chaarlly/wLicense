package com.br.wplugins.wlicense.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "plugins")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Plugin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private String version;

    @OneToMany(mappedBy = "plugin", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<License> licenses;

}
