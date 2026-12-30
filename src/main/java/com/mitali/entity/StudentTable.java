package com.mitali.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor

@TableGenerator(
        name = "student_table_generator",
        table = "id_generator",
        pkColumnName = "gen_name",
        valueColumnName = "gen_value",
        pkColumnValue = "student_id",
        initialValue = 0,
        allocationSize = 1
)
public class StudentTable {
    @Id
    @GeneratedValue(
            strategy= GenerationType.TABLE,
            generator = "student_table_generator"
    )
    private Integer sid;
    private String sname;
    private Integer age;
}
//keygenerationType