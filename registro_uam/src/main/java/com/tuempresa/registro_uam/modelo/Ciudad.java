package com.tuempresa.registro_uam.modelo;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;
import org.openxava.annotations.Hidden;
import org.openxava.annotations.Required;

import javax.persistence.*;

@Entity
@Table(name="ciudades")
@Getter @Setter
public class Ciudad {
    @Id
    @Hidden
    @GeneratedValue(generator="system-uuid")
    @GenericGenerator(name="system-uuid", strategy = "uuid2")
    private String oid;

    @Column(name = "nombreCiudad", length = 60, nullable = false)
    @Required(message = "El nombre de la ciudad no puede quedar vacío")
    private String nombre;

    private int poblacion;
}
