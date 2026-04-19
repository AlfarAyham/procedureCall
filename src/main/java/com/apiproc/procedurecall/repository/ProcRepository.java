package com.apiproc.procedurecall.repository;

import com.apiproc.procedurecall.enity.Proc;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.hibernate.dialect.OracleTypes;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Date;
import java.sql.Types;
import java.util.List;
import java.util.Map;

@Repository
@Data
public class ProcRepository {
    private final SimpleJdbcCall jdbcCall;
    public ProcRepository (DataSource dataSource){
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

        this.jdbcCall = new SimpleJdbcCall(jdbcTemplate)
                .withSchemaName("AALFAR")
                .withProcedureName("TRN_Ayham_LISTPATIENTS")
                .withoutProcedureColumnMetaDataAccess()   // ← ADD THIS
                .declareParameters(                        // ← ADD THIS BLOCK
                        new SqlParameter("P_COMPANY_ID", Types.NUMERIC),
                        new SqlOutParameter("P_CURSOR", OracleTypes.CURSOR, (rs, rowNum) -> {
                            Proc p = new Proc();
                            p.setPatientId(rs.getLong("PATIENT_ID"));
                            p.setAdmissionNo(rs.getString("ADMISSION_NO"));
                            p.setFirstName(rs.getString("FIRST_NAME"));
                            p.setLastName(rs.getString("LAST_NAME"));

                            Date bd = rs.getDate("BIRTH_DATE");
                            p.setBirthDate(bd != null ? bd.toLocalDate() : null);

                            p.setGender(rs.getString("GENDER"));
                            p.setCompanyId(rs.getLong("COMPANY_ID"));
                            p.setPatientCode(rs.getString("PATIENT_CODE"));
                            return p;
                        })
                );
    }

    @SuppressWarnings("unchecked")
    public List<Proc> listPatients(Long companyId) {
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("P_COMPANY_ID", companyId);

        Map<String, Object> result = jdbcCall.execute(params);
        return (List<Proc>) result.get("P_CURSOR");
    }
}


