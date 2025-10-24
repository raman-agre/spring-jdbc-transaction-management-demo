package com.spring.dev.transaction.management.demo.repository;

import com.spring.dev.transaction.management.demo.model.Account;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;


@Repository
public class AccountRepository {

    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public AccountRepository(NamedParameterJdbcTemplate namedParameterJdbcTemplate){
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    public int update(Account account){
        String sql = "UPDATE BUSINESS_DATA.ACCOUNT SET balance = :updatedBalance WHERE accountNumber = :accountNumber";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("accountNumber", account.getAccountNumber())
                .addValue("updatedBalance", account.getBalance());
        return namedParameterJdbcTemplate.update(sql, params);
    }

    public Account findByAccountNumber(int accountNumber){
        String sql = "SELECT * FROM BUSINESS_DATA.ACCOUNT WHERE accountNumber = :accountNumber";
        MapSqlParameterSource params = new MapSqlParameterSource("accountNumber", accountNumber);
        return namedParameterJdbcTemplate.queryForObject(sql, params, new BeanPropertyRowMapper<>(Account.class));
    }



}
