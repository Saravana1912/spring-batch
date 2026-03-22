package com.example.demo.writter;

import com.example.demo.model.Payment;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.database.BeanPropertyItemSqlParameterSourceProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class PaymentWriter {

    @Bean
    public JdbcBatchItemWriter<Payment> writer(DataSource dataSource) {

        JdbcBatchItemWriter<Payment> writer = new JdbcBatchItemWriter<>();
        writer.setDataSource(dataSource);

        writer.setSql("INSERT INTO payments (transaction_id, account_number, amount, eligible_to_loan) " +
                "VALUES (:transactionId, :accountNumber, :amount, :eligibleToLoan)");

        writer.setItemSqlParameterSourceProvider(
                new BeanPropertyItemSqlParameterSourceProvider<>());

        return writer;
    }
}
